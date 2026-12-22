# Terraform-Übung für Studierende
## Modul 5.6 – Cloud Betrieb (und Development)

Ziel der Übung: Sie beschreiben einen S3-Bucket deklarativ in HCL, führen den vollständigen Terraform-Workflow `init → plan → apply → destroy` aus und beobachten dabei selbst, was Idempotenz und State bedeuten. Die Übung nutzt genau das Beispiel aus den Folien (S3-Bucket mit Tags und Versionierung).

Zeitbedarf: Setup ca. 20–30 Minuten (einmalig), Übung ca. 30 Minuten.

Kosten: Ein leerer S3-Bucket kostet praktisch nichts. Es entstehen erst Kosten durch gespeicherte Daten und Requests. Trotzdem gilt: **am Ende `terraform destroy` ausführen.**

---

# Teil A – Voraussetzungen auf dem eigenen Rechner

Sie benötigen drei Dinge: Terraform, die AWS CLI und gültige AWS-Zugangsdaten.

## A1 – Terraform installieren

Terraform ist ein einzelnes Binary. Wählen Sie den Weg für Ihr Betriebssystem.

### macOS (empfohlen: Homebrew)
```bash
brew tap hashicorp/tap
brew install hashicorp/tap/terraform
```
Ohne Homebrew: das ZIP für `darwin_arm64` (Apple Silicon) bzw. `darwin_amd64` (Intel) von der [Terraform-Download-Seite](https://developer.hashicorp.com/terraform/install) laden, entpacken und das Binary nach `/usr/local/bin` verschieben.

### Windows (empfohlen: winget)
```powershell
winget install --id HashiCorp.Terraform -e
```
Alternativ mit Chocolatey: `choco install terraform`.
Manuell: ZIP für `windows_amd64` laden, nach `C:\terraform` entpacken und diesen Ordner in der Umgebungsvariablen `Path` ergänzen (Systemeigenschaften → Umgebungsvariablen). Danach PowerShell neu öffnen.

### Linux (Ubuntu/Debian)
```bash
sudo apt-get update && sudo apt-get install -y gnupg software-properties-common curl
curl -fsSL https://apt.releases.hashicorp.com/gpg | sudo gpg --dearmor -o /usr/share/keyrings/hashicorp-archive-keyring.gpg
echo "deb [signed-by=/usr/share/keyrings/hashicorp-archive-keyring.gpg] https://apt.releases.hashicorp.com $(lsb_release -cs) main" | sudo tee /etc/apt/sources.list.d/hashicorp.list
sudo apt-get update && sudo apt-get install -y terraform
```

### Installation prüfen
```bash
terraform version
```
Erwartete Ausgabe: `Terraform v1.x.x` (mindestens 1.5).

## A2 – AWS CLI installieren

Die AWS CLI wird für die Übung nicht zwingend von Terraform benötigt, aber sie ist der einfachste Weg, Zugangsdaten zu hinterlegen und das Ergebnis zu überprüfen.

### macOS
```bash
brew install awscli
```
Oder das offizielle Paket: [AWS CLI v2 für macOS](https://docs.aws.amazon.com/cli/latest/userguide/getting-started-install.html).

### Windows
```powershell
winget install --id Amazon.AWSCLI -e
```
Alternativ den MSI-Installer von der [AWS-CLI-Installationsseite](https://docs.aws.amazon.com/cli/latest/userguide/getting-started-install.html) verwenden.

### Linux
```bash
curl "https://awscli.amazonaws.com/awscli-exe-linux-x86_64.zip" -o "awscliv2.zip"
unzip awscliv2.zip
sudo ./aws/install
```

### Installation prüfen
```bash
aws --version
```
Erwartete Ausgabe: `aws-cli/2.x.x ...`. Version 1 bitte nicht verwenden.

## A3 – AWS-Zugangsdaten besorgen

Sie benötigen einen Access Key. **Nicht den Root-Account des AWS-Kontos verwenden**, sondern einen IAM-Benutzer oder eine IAM-Identity-Center-Anmeldung.

### Variante 1: IAM-Benutzer mit Access Key (einfachster Weg für die Übung)
1. In der AWS-Konsole zu **IAM → Benutzer → Benutzer erstellen** gehen.
2. Namen vergeben, z. B. `terraform-uebung`.
3. Berechtigungen: für diese Übung genügt die AWS-managed Policy **`AmazonS3FullAccess`** (Least Privilege — kein `AdministratorAccess`).
4. Nach dem Anlegen: Benutzer öffnen → Reiter **Sicherheitsanmeldeinformationen** → **Zugriffsschlüssel erstellen** → Anwendungsfall „Command Line Interface (CLI)".
5. Access Key ID und Secret Access Key notieren. **Der Secret Key wird nur einmal angezeigt.**

Der Secret Access Key ist ein Passwort. Er gehört nie in Code, nie in Git, nie in eine Chat-Nachricht.

### Variante 2: AWS IAM Identity Center (SSO), falls von der Hochschule bereitgestellt
```bash
aws configure sso
```
Der Assistent fragt nach der Start-URL und der Region und öffnet den Browser zur Anmeldung. Danach vor jeder Arbeitssitzung:
```bash
aws sso login --profile <profilname>
export AWS_PROFILE=<profilname>     # Windows PowerShell: $env:AWS_PROFILE="<profilname>"
```

## A4 – AWS CLI konfigurieren

Mit Access Key (Variante 1):
```bash
aws configure
```
Die vier Abfragen beantworten:

| Abfrage | Eingabe |
|---|---|
| `AWS Access Key ID` | Ihre Access Key ID |
| `AWS Secret Access Key` | Ihr Secret Access Key |
| `Default region name` | `eu-central-1` |
| `Default output format` | `json` |

Die Werte landen in `~/.aws/credentials` und `~/.aws/config` (Windows: `%USERPROFILE%\.aws\`). Terraform liest genau diese Dateien automatisch — es ist keine weitere Konfiguration im Code nötig.

Optional mit benanntem Profil, falls Sie mehrere Konten nutzen:
```bash
aws configure --profile vorlesung
export AWS_PROFILE=vorlesung          # Windows PowerShell: $env:AWS_PROFILE="vorlesung"
```

## A5 – Zugang verifizieren (wichtig, bevor Sie Terraform starten)

```bash
aws sts get-caller-identity
```
Erwartete Ausgabe (Beispiel):
```json
{
    "UserId": "AIDA...",
    "Account": "123456789012",
    "Arn": "arn:aws:iam::123456789012:user/terraform-uebung"
}
```
Wenn hier eine Account-Nummer und ein ARN erscheinen, funktioniert die Authentifizierung. Zusätzlich prüfen, ob S3 erreichbar ist:
```bash
aws s3 ls
```
Eine leere Ausgabe ist in Ordnung — sie bedeutet nur, dass noch keine Buckets existieren. Eine Fehlermeldung dagegen nicht.

---

# Teil B – Die Übung

## B0 – Projekt vorbereiten
Ordner `terraform-uebung` entpacken bzw. herunterladen, hineinwechseln und die Variablendatei anlegen:
```bash
cd terraform-uebung
cp terraform.tfvars.example terraform.tfvars
```
In `terraform.tfvars` die eigene `kennung` eintragen (nur Kleinbuchstaben, Ziffern, Bindestriche — z. B. `mustermann42`). Der Bucket-Name muss **weltweit eindeutig** sein; die Kennung sorgt dafür.

Enthaltene Dateien:

| Datei | Inhalt |
|---|---|
| `versions.tf` | Terraform- und Provider-Version, Provider-Konfiguration |
| `variables.tf` | Eingabevariablen `aws_region` und `kennung` |
| `main.tf` | der zu bearbeitende Code, mit `TODO`-Markierungen |
| `outputs.tf` | Rückgabewerte (Bucket-Name, ARN, Region) |
| `terraform.tfvars.example` | Vorlage für Ihre Variablenwerte |
| `loesung/main.tf` | Musterlösung – erst nach der Bearbeitung ansehen |

## Aufgabe 1 – Initialisieren und den Plan lesen
```bash
terraform init
terraform plan
```

Beantworten Sie schriftlich:
- Was hat `init` getan, und welcher Ordner ist neu entstanden?
- Wie viele Ressourcen will Terraform anlegen, und wie lautet die Zusammenfassungszeile am Ende des Plans?
- Wurde in AWS durch `plan` etwas verändert? Woran erkennen Sie das?

**Erwartung:** `init` lädt den AWS-Provider in den Ordner `.terraform/` und erzeugt die Lock-Datei `.terraform.lock.hcl`. Der Plan endet mit `Plan: 1 to add, 0 to change, 0 to destroy.` und verändert nichts — es ist eine reine Vorschau.

## Aufgabe 2 – Anwenden und Idempotenz nachweisen
```bash
terraform apply
```
Mit `yes` bestätigen. Danach das Ergebnis unabhängig von Terraform prüfen:
```bash
aws s3 ls
terraform output bucket_name
```

Jetzt der entscheidende Schritt — `plan` erneut ausführen, **ohne** irgendetwas zu ändern:
```bash
terraform plan
```
**Erwartung:** `No changes. Your infrastructure matches the configuration.`

Notieren Sie: Warum entsteht beim zweiten Lauf kein zweiter Bucket? Welche Datei ist nach dem `apply` neu im Ordner, und welche Rolle spielt sie dabei?

## Aufgabe 3 – In-Place-Update: ein Tag ergänzen
Fügen Sie im `tags`-Block der Ressource `aws_s3_bucket.uebung` ein Tag `Owner` mit Ihrer Kennung hinzu (siehe `TODO Aufgabe 3` in `main.tf`). Dann:
```bash
terraform plan
```
**Erwartung:** Der Plan zeigt `~ resource "aws_s3_bucket" "uebung"` und `1 to change`. Das Tilde-Zeichen bedeutet: die Ressource wird an der bestehenden Infrastruktur geändert, nicht neu erstellt.

```bash
terraform apply
terraform output bucket_arn
```
Vergleichen Sie den ARN mit dem Wert von vorher. Er ist identisch — der Bucket wurde nicht neu gebaut. Notieren Sie, wie Sie das begründen.

## Aufgabe 4 – Zweite Ressource und automatische Abhängigkeit
Entkommentieren Sie den Block `aws_s3_bucket_versioning` (siehe `TODO Aufgabe 4`) und führen Sie aus:
```bash
terraform plan
terraform apply
```
Prüfen anschließend über die CLI:
```bash
aws s3api get-bucket-versioning --bucket $(terraform output -raw bucket_name)
```
**Erwartung:** `{"Status": "Enabled"}`.

Beantworten Sie: Woher weiß Terraform, dass der Bucket **vor** der Versionierungs-Ressource angelegt werden muss? Sie haben keine Reihenfolge programmiert.

**Erwartung:** Aus der Referenz `aws_s3_bucket.uebung.id`. Terraform baut daraus automatisch einen Abhängigkeitsgraphen.

## Aufgabe 5 (Kür) – Öffentlichen Zugriff blockieren
Entkommentieren Sie den Block `aws_s3_bucket_public_access_block` und wenden Sie ihn an. Überlegen Sie: Warum ist das in der Praxis eine Standardmaßnahme, und wie hängt es mit „Policy as Code" aus dem Kapitel Cloud Betrieb zusammen?

## Aufgabe 6 – Drift erzeugen und sichtbar machen
Ändern Sie das Tag jetzt **manuell** in der AWS-Konsole (S3 → Bucket → Eigenschaften → Tags → `Owner` auf einen anderen Wert setzen). Dann:
```bash
terraform plan
```
**Erwartung:** Terraform meldet eine Abweichung und würde Ihren manuellen Wert wieder auf den Wert aus dem Code zurücksetzen. Das ist genau der „Drift" aus dem GitOps-Abschnitt der Vorlesung. Notieren Sie in einem Satz, warum manuelle Konsolenänderungen in einer GitOps-Welt problematisch sind.

## Aufgabe 7 – Aufräumen (Pflicht)
```bash
terraform destroy
```
Mit `yes` bestätigen und anschließend kontrollieren:
```bash
aws s3 ls
```
Der Bucket darf nicht mehr erscheinen. Beantworten Sie: Warum ist `destroy` konzeptionell derselbe Mechanismus wie `plan`/`apply`?

**Erwartung:** Terraform vergleicht den State mit einer leeren Zielkonfiguration und leitet daraus die Lösch-Aktionen ab — derselbe deklarative Abgleich, nur mit leerem Ziel.

---

# Teil C – Abgabe / Ergebnissicherung

Reichen Sie ein (oder halten Sie für die Besprechung bereit):
1. Ihre fertige `main.tf`
2. die Plan-Ausgabe aus Aufgabe 3 (der `~`-Diff)
3. die schriftlichen Antworten zu den Fragen der Aufgaben 1, 2, 4, 6 und 7

---

# Teil D – Häufige Fehler und ihre Ursache

| Meldung | Ursache und Lösung |
|---|---|
| `Error: configuring Terraform AWS Provider: no valid credential sources found` | Keine Zugangsdaten hinterlegt. `aws configure` ausführen bzw. bei SSO `aws sso login`, dann mit `aws sts get-caller-identity` prüfen. |
| `BucketAlreadyExists` | S3-Bucket-Namen sind global eindeutig. Eine andere, spezifischere `kennung` in `terraform.tfvars` wählen. |
| `InvalidBucketName` | Nur Kleinbuchstaben, Ziffern, Bindestriche; 3–63 Zeichen; keine Unterstriche und keine Großbuchstaben. |
| `AccessDenied` bei `apply` | Der IAM-Benutzer hat keine S3-Rechte. Policy `AmazonS3FullAccess` zuweisen. |
| `Error acquiring the state lock` | Ein vorheriger Lauf wurde hart abgebrochen. Warten oder — nur lokal, mit Bedacht — `terraform force-unlock <ID>`. |
| Terraform fragt interaktiv nach `kennung` | `terraform.tfvars` fehlt oder ist leer. Datei aus der `.example`-Vorlage anlegen. |
| `terraform: command not found` | Binary nicht im `PATH`. Terminal neu öffnen bzw. Pfad in den Umgebungsvariablen ergänzen. |
| `BucketNotEmpty` bei `destroy` | Es liegen Objekte im Bucket. Für diese Übung nichts hochladen; sonst vorher `aws s3 rm s3://<bucket> --recursive`. |

# Teil E – Sicherheitshinweise

- Der Secret Access Key gehört **nie** in eine `.tf`-Datei und nie in Git. Der Provider liest ihn aus `~/.aws/credentials`.
- Die State-Datei `terraform.tfstate` kann sensible Werte im Klartext enthalten und wird deshalb nie eingecheckt. Die mitgelieferte `.gitignore` deckt das ab.
- In echten Projekten liegt der State in einem Remote-Backend (z. B. S3 mit Versionierung plus DynamoDB-Lock), damit ein Team gemeinsam arbeiten kann und der State nicht verloren geht.
- Access Keys nach der Übung deaktivieren oder löschen (IAM → Benutzer → Sicherheitsanmeldeinformationen).

# Quellen und Vertiefung

- [Terraform installieren – HashiCorp](https://developer.hashicorp.com/terraform/install)
- [Terraform CLI: plan](https://developer.hashicorp.com/terraform/cli/commands/plan)
- [Terraform State – Purpose & Concepts](https://developer.hashicorp.com/terraform/language/state/purpose)
- [AWS Provider: aws_s3_bucket](https://registry.terraform.io/providers/hashicorp/aws/latest/docs/resources/s3_bucket)
- [AWS Provider: aws_s3_bucket_versioning](https://registry.terraform.io/providers/hashicorp/aws/latest/docs/resources/s3_bucket_versioning)
- [AWS CLI v2 installieren](https://docs.aws.amazon.com/cli/latest/userguide/getting-started-install.html)
- [AWS CLI konfigurieren (aws configure)](https://docs.aws.amazon.com/cli/latest/userguide/cli-configure-files.html)
- [IAM: Access Keys verwalten](https://docs.aws.amazon.com/IAM/latest/UserGuide/id_credentials_access-keys.html)
