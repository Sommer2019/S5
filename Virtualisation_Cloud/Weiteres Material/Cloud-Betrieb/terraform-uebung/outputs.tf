output "bucket_name" {
  description = "Name des erzeugten S3-Buckets."
  value       = aws_s3_bucket.uebung.bucket
}

output "bucket_arn" {
  description = "ARN des Buckets (aendert sich nicht bei In-Place-Updates)."
  value       = aws_s3_bucket.uebung.arn
}

output "region" {
  description = "Region, in der der Bucket liegt."
  value       = var.aws_region
}
