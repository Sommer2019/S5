variable "aws_region" {
  description = "AWS-Region, in der die Uebungsressourcen entstehen."
  type        = string
  default     = "eu-central-1"
}

variable "kennung" {
  description = "Eigene Kennung (z. B. Matrikelnummer oder Nachname, nur Kleinbuchstaben und Ziffern). Sorgt dafuer, dass der Bucket-Name weltweit eindeutig ist."
  type        = string

  validation {
    condition     = can(regex("^[a-z0-9-]{3,20}$", var.kennung))
    error_message = "kennung darf nur Kleinbuchstaben, Ziffern und Bindestriche enthalten (3-20 Zeichen)."
  }
}
