##############################################################################
# Musterloesung der Terraform-Uebung
# Diese Datei ersetzt die main.tf im uebergeordneten Ordner.
##############################################################################

resource "aws_s3_bucket" "uebung" {
  bucket = "cloud-vorlesung-${var.kennung}"

  tags = {
    Environment = "Lehre"
    ManagedBy   = "Terraform"
    Owner       = var.kennung
  }
}

resource "aws_s3_bucket_versioning" "uebung" {
  bucket = aws_s3_bucket.uebung.id

  versioning_configuration {
    status = "Enabled"
  }
}

resource "aws_s3_bucket_public_access_block" "uebung" {
  bucket = aws_s3_bucket.uebung.id

  block_public_acls       = true
  block_public_policy     = true
  ignore_public_acls      = true
  restrict_public_buckets = true
}
