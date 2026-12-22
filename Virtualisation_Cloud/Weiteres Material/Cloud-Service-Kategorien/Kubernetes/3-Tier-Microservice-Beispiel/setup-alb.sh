#!/bin/bash
set -e

# ==========================================
# 1. BITTE ANPASSEN
# ==========================================
CLUSTER_NAME="vorlesung-ekscluster"
AWS_REGION="eu-central-1"
VPC_ID="vpc-02bb5d9dcf7e6634f"
# ==========================================

echo ">>> 1. Prüfe IAM-Permissions der EKS Cluster Role..."
CLUSTER_ROLE_ARN=$(aws eks describe-cluster --name "$CLUSTER_NAME" --region "$AWS_REGION" --query "cluster.roleArn" --output text)
CLUSTER_ROLE_NAME=$(basename "$CLUSTER_ROLE_ARN")

echo "Gefundene Cluster Role: $CLUSTER_ROLE_NAME"
aws iam attach-role-policy \
    --role-name "$CLUSTER_ROLE_NAME" \
    --policy-arn "arn:aws:iam::aws:policy/AmazonEKSLoadBalancingPolicy"

echo ">>> 2. Setze Subnet-Tags in der VPC ($VPC_ID)..."
ALL_SUBNETS=$(aws ec2 describe-subnets --filters "Name=vpc-id,Values=$VPC_ID" --query "Subnets[*].SubnetId" --output text --region "$AWS_REGION")
aws ec2 create-tags --resources $ALL_SUBNETS --tags "Key=kubernetes.io/cluster/$CLUSTER_NAME,Value=shared" --region "$AWS_REGION"

# Public Subnets zuverlässig über Routen zu einem Internet Gateway (igw-) ermitteln
IGW_RTB_IDS=$(aws ec2 describe-route-tables \
    --filters "Name=vpc-id,Values=$VPC_ID" "Name=route.gateway-id,Values=igw-*" \
    --query "RouteTables[*].RouteTableId" --output text --region "$AWS_REGION")

PUBLIC_SUBNETS=""
for RTB in $IGW_RTB_IDS; do
    SUBS=$(aws ec2 describe-route-tables \
        --route-table-ids "$RTB" \
        --query "RouteTables[*].Associations[*].SubnetId" --output text --region "$AWS_REGION")
    PUBLIC_SUBNETS="$PUBLIC_SUBNETS $SUBS"
done
PUBLIC_SUBNETS=$(echo "$PUBLIC_SUBNETS" | xargs -n1 | sort -u | xargs)

PRIVATE_SUBNETS=""
for SUB in $ALL_SUBNETS; do
    if [[ ! " $PUBLIC_SUBNETS " =~ " $SUB " ]]; then
        PRIVATE_SUBNETS="$PRIVATE_SUBNETS $SUB"
    fi
done
PRIVATE_SUBNETS=$(echo "$PRIVATE_SUBNETS" | xargs)

if [ -n "$PUBLIC_SUBNETS" ]; then
    echo "Tagge Public Subnets: $PUBLIC_SUBNETS"
    aws ec2 create-tags --resources $PUBLIC_SUBNETS --tags "Key=kubernetes.io/role/elb,Value=1" --region "$AWS_REGION"
fi

if [ -n "$PRIVATE_SUBNETS" ]; then
    echo "Tagge Private Subnets: $PRIVATE_SUBNETS"
    aws ec2 create-tags --resources $PRIVATE_SUBNETS --tags "Key=kubernetes.io/role/internal-elb,Value=1" --region "$AWS_REGION"
fi

echo ">>> 3. Erstelle Standard-IngressClass für EKS Auto Mode..."
cat <<'EOF' | kubectl apply -f -
apiVersion: eks.amazonaws.com/v1
kind: IngressClassParams
metadata:
  name: alb
spec:
  scheme: internet-facing
---
apiVersion: networking.k8s.io/v1
kind: IngressClass
metadata:
  name: alb
  annotations:
    ingressclass.kubernetes.io/is-default-class: "true"
spec:
  controller: eks.amazonaws.com/alb
  parameters:
    apiGroup: eks.amazonaws.com
    kind: IngressClassParams
    name: alb
EOF

echo ">>> FERTIG! Auto Mode Load Balancing ist jetzt sauber konfiguriert."
