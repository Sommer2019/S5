##############################################################################
# Terraform-Uebung: S3-Bucket deklarativ beschreiben
#
# Bearbeiten Sie die mit "TODO" markierten Stellen.
# Die Musterloesung liegt im Unterordner loesung/.
##############################################################################

resource "aws_s3_bucket" "uebung" {
  bucket = "cloud-vorlesung-${var.kennung}"

  tags = {
    Environment = "Lehre"
    ManagedBy   = "Terraform"
    # TODO Aufgabe 3: Fuegen Sie hier ein Tag Owner mit Ihrer Kennung hinzu.
    #                 Beispiel: Owner = var.kennung
  }
}

# TODO Aufgabe 4: Aktivieren Sie die Versionierung des Buckets.
#                 Entkommentieren Sie dazu den folgenden Block.
#                 Beachten Sie die Referenz aws_s3_bucket.uebung.id -
#                 Terraform erkennt daran automatisch die Abhaengigkeit.
#
# resource "aws_s3_bucket_versioning" "uebung" {
#   bucket = aws_s3_bucket.uebung.id
#
#   versioning_configuration {
#     status = "Enabled"
#   }
# }

# TODO Aufgabe 5 (optional, Kuer): Blockieren Sie jeden oeffentlichen Zugriff.
#
# resource "aws_s3_bucket_public_access_block" "uebung" {
#   bucket = aws_s3_bucket.uebung.id
#
#   block_public_acls       = true
#   block_public_policy     = true
#   ignore_public_acls      = true
#   restrict_public_buckets = true
# }
