# Übungsaufgaben Virtualisierung und Cloud Computing

> Sammlung zum Vertiefen, vor allem für Aufgabe 1 (Kurzfragen) und 2 (Virtualisierung). Der **Aufbau der echten Klausur** ist in der [Probeklausur](Probeklausur_Cloud.md) nachgestellt.

**Modul:** Virtualisation & Cloud Computing (Prof. Dr. Martin Hüfner / Michael Brokmann)
**Bearbeitungszeit:** 120 Minuten
**Punkte:** 120 (Faustregel: 1 Punkt ≈ 1 Minute)
**Hilfsmittel:** ein Blatt (laut Vorlesung), z. B. der [Weinkeller-Spickzettel](Weinkeller_Spickzettel.pdf); Taschenrechner
**Hinweise:**
- Stichpunkte genügen, wenn sie begründet sind.
- Wo nach AWS-Diensten gefragt ist, sind gleichwertige Dienste anderer Anbieter ebenfalls richtig.
- Teil F bezieht sich auf die eigene Cloud-Native-App aus dem Semester; die Vorlesung kündigt Fragen dazu an.
- Die Musterlösung steht in [`Uebungsaufgaben_Cloud_Loesung.md`](Uebungsaufgaben_Cloud_Loesung.md).

| Teil | Thema | Punkte |
|---|---|---|
| A | Virtualisierung | 22 |
| B | Container, Docker, Kubernetes | 18 |
| C | Cloud-Grundlagen und Architektur | 24 |
| D | Infrastruktur, Netzwerk, Sicherheit, Betrieb | 32 |
| E | Compliance und digitale Souveränität | 14 |
| F | Eigene Cloud-Native-App | 10 |
| | **Summe** | **120** |

**Hilfswerte:** 1 Jahr = 8 760 h. Verfügbarkeit serieller Komponenten: A = A₁ · A₂ · … Verfügbarkeit paralleler (redundanter) Komponenten: A = 1 − (1 − A₁)(1 − A₂)…

---

## Teil A – Virtualisierung (22 Punkte)

### Aufgabe A1 – Hypervisor (7 Punkte)

a) Was ist ein Hypervisor, und was tut er? Erklären Sie dabei, wie aus physischen Ressourcen virtuelle Ressourcen werden. *(2 P.)*

b) Grenzen Sie Hypervisor Typ 1 und Typ 2 ab. Nennen Sie je zwei Produkte und erklären Sie, warum KVM nicht eindeutig einem Typ zuzuordnen ist. *(3 P.)*

c) Nennen Sie drei Vorteile der Server-Virtualisierung speziell im Rechenzentrum und zwei Nachteile. *(2 P.)*

### Aufgabe A2 – Over-Commitment (5 Punkte)

Ein Virtual Host hat 32 physische Kerne und 512 GB RAM. Darauf laufen:
- 10 VMs mit je 4 vCPUs und 32 GB RAM
- 6 VMs mit je 8 vCPUs und 64 GB RAM

a) Berechnen Sie das Over-Commitment-Verhältnis für CPU und für RAM. *(2 P.)*

b) Warum wird Over-Commitment eingesetzt? Was passiert, wenn es übertrieben wird? *(1 P.)*

c) Ein zweiter, identisch belegter Host bildet mit dem ersten einen HA-Cluster. Fällt ein Host aus, startet HA dessen VMs auf dem anderen. Berechnen Sie das RAM-Over-Commitment nach dem Ausfall. Bewerten Sie es, wenn die IT-Leitung höchstens 1,5 : 1 zulässt, und nennen Sie zwei Abhilfen. *(2 P.)*

### Aufgabe A3 – Paravirtualisierung (3 Punkte)

Erklären Sie, welches Problem die Paravirtualisierung löst und wie sie funktioniert. Nennen Sie je einen Vor- und Nachteil.

### Aufgabe A4 – VMs im Netzwerk (3 Punkte)

Welchen Netzwerkmodus (Internal, Host-Only, NAT, Bridged) wählen Sie? Begründen Sie kurz.
1. Zwei Test-VMs sollen nur miteinander kommunizieren, auch nicht mit dem Host.
2. Eine VM soll Updates aus dem Internet laden, aber aus dem Firmennetz nicht als eigener Teilnehmer erreichbar sein.
3. Ein Webserver in einer VM soll im Firmen-LAN mit eigener IP-Adresse erreichbar sein.
4. Ein Entwickler will von seinem Laptop (Host) auf eine Datenbank-VM zugreifen. Sonst soll die VM isoliert bleiben.

### Aufgabe A5 – Konsolidierung und Speicher (4 Punkte)

a) Ein Altserver soll als VM auf einen Virtual Host. Beschreiben Sie den Weg „zu Fuß“ und den automatisierten Weg (je ein Werkzeug). Welchen Vorteil hat der Weg „zu Fuß“? *(2 P.)*

b) Was unterscheidet Thin Provisioning von Thick Provisioning bei virtuellen Festplatten? Nennen Sie ein Risiko von Thin Provisioning. *(1 P.)*

c) Ein Kollege sagt: „Wir brauchen kein Backup, wir machen jede Nacht einen Snapshot der VM.“ Nehmen Sie Stellung. *(1 P.)*

---

## Teil B – Container, Docker, Kubernetes (18 Punkte)

### Aufgabe B1 – Container vs. VM (4 Punkte)

a) Was ist ein Container? Grenzen Sie ihn von einer VM ab: Isolation, Ressourcenbedarf, Betriebssystem. *(2 P.)*

b) Welche Aussage ist korrekt? Begründen Sie. *(1 P.)*
- (i) „Windows- und Linux-Anwendungen laufen überall, solange Docker installiert ist.“
- (ii) „Windows-Apps laufen nur mit Docker auf Windows, Linux-Apps nur mit Docker auf Linux.“

c) Warum werden Container bevorzugt für zustandslose Anwendungen eingesetzt? Welche der folgenden Begründungen ist richtig? *(1 P.)*
- (i) Zustandslose Anwendungen sind üblicherweise weniger wichtig.
- (ii) Zustandslose Anwendungen sind tendenziell einfacher.
- (iii) Docker und Kubernetes unterstützen nur zustandslose Apps.

### Aufgabe B2 – Namespaces und cgroups (6 Punkte)

a) Erklären Sie den folgenden Befehl. Was zeigt `ps` innerhalb der neuen Shell, und welche Rechte hat der Nutzer dort? *(2 P.)*

```bash
unshare --user --pid --map-root-user --mount-proc --fork bash
```

b) Ein Testprozess soll auf 50 % CPU und ein zweiter auf 100 MB RAM begrenzt werden. Welcher Kernel-Mechanismus leistet das? Was passiert mit dem zweiten Prozess, wenn er weiter Speicher anfordert? *(2 P.)*

c) Warum braucht man für Container beide Mechanismen, Namespaces und cgroups? *(1 P.)*

d) Warum müssen die Rechte eines Containers kontrolliert werden, und worauf? *(1 P.)*

### Aufgabe B3 – Docker (5 Punkte)

a) Erklären Sie jeden Teil des Befehls. *(1,5 P.)*

```bash
docker container run -d --name web -p 8000:8080 profhuef/gsd:ctr2023
```

b) Beschreiben Sie den Lebenszyklus eines Containers mit den passenden Befehlen. Was passiert bei `docker container start web` nach `docker container rm web`? *(1 P.)*

c) Erklären Sie, was `docker compose up --detach` mit dieser Datei anlegt. Was bewirkt `docker compose down --volumes`, und warum ist das in Produktion gefährlich? *(1,5 P.)*

```yaml
networks:
  counter-net:
volumes:
  counter-vol:
services:
  web-fe:
    build: .
    command: python app.py
    ports:
      - target: 8080
        published: 5001
    networks:
      - counter-net
    volumes:
      - type: volume
        source: counter-vol
        target: /app
  redis:
    image: "redis:alpine"
    networks:
      counter-net:
```

d) Wozu dient eine Container Registry, und was standardisiert die OCI? *(1 P.)*

### Aufgabe B4 – Kubernetes (3 Punkte)

a) Was beschreibt am besten, warum man Orchestrierungswerkzeuge braucht? *(0,5 P.)*
- (A) Anwendungen können nicht manuell in Public Clouds deployt werden.
- (B) Orchestrierungswerkzeuge beinhalten automatisches Backup und Restore.
- (C) Orchestrierungswerkzeuge bieten Standard-APIs.
- (D) Komplexe Anwendungen in großer Skalierung lassen sich von Hand kaum verwalten.

b) Grenzen Sie Kubernetes von Docker und von Docker Compose ab. *(1,5 P.)*

c) Warum soll die Anzahl der Control-Plane-Knoten in einem HA-Cluster ungerade sein? Wie viele Knotenausfälle verkraften 3, 4 und 5 Knoten? *(1 P.)*

---

## Teil C – Cloud-Grundlagen und Architektur (24 Punkte)

### Aufgabe C1 – Definitionen (6 Punkte)

a) Nennen und erklären Sie die fünf Eigenschaften von Cloud Computing nach NIST. Geben Sie zu jeder ein Beispiel. *(2,5 P.)*

b) Definieren Sie in je einem Satz: Public Cloud, Private Cloud, Hybrid Cloud, Multi-Cloud, Community Cloud. Was unterscheidet On-Premises von Off-Premises? *(2,5 P.)*

c) „Eine Private Cloud ist einfach ein On-Prem-Rechenzentrum mit VMs.“ Stimmt das? *(1 P.)*

### Aufgabe C2 – Einordnung und Servicemodelle (6 Punkte)

a) Die Vorlesung ordnet Cloud-Buzzwords nach drei W's. Nennen Sie die drei W's und ordnen Sie zu: SaaS, Cloud Broker, Distributed Cloud, IaaS, Community Cloud, Cloud Auditor, FaaS, Off-Premises, Cloud Consumer. Was ist eine Distributed Cloud, und welche Ziele verfolgt sie? *(3 P.)*

b) Beantworten Sie: *(2 P.)*
- Ist die Zuordnung von Amazon EKS zu PaaS uneingeschränkt richtig?
- Grenzen Sie Lambda, Fargate und Elastic Beanstalk ab. Welcher Dienst ist nicht serverlos?
- Warum gilt der Begriff „serverless“ als irreführend?

c) Welcher der folgenden Punkte ist **nicht** notwendigerweise ein Vorteil von SaaS? Begründen Sie. Wie verändert der Wechsel zu SaaS das Geschäftsmodell eines klassischen Softwareherstellers? *(1 P.)*
- schnellere Bereitstellung
- einfachere Integration mit On-Prem-Anwendungen
- einfachere Upgrades
- weniger eigene On-Prem-Ressourcen

### Aufgabe C3 – Cloud-native (6 Punkte)

a) Nennen Sie die Kernmerkmale einer Cloud-nativen Anwendung nach Kratzke. *(1,5 P.)*

b) Richtig oder falsch? Begründen Sie kurz. *(2 P.)*
1. Eine Microservice-Architektur ist automatisch cloud-native.
2. Cloud-native bedeutet zwingend Kubernetes.
3. Nach den 12-Factor-Prinzipien gehören URLs, Zugangsdaten und Feature Flags getrennt vom Code in die Umgebung; sensible Werte kommen über Secret-Mechanismen.
4. „Cloud-enabled“ und „cloud-native“ sind dasselbe.

c) Erklären Sie „Pets vs. Cattle“ mit je einem typischen Verhalten bei einem Serverausfall. *(1 P.)*

d) Grenzen Sie Scale-up von Scale-out sowie Elastizität von Skalierbarkeit ab. *(1,5 P.)*

### Aufgabe C4 – Cloud Placement (6 Punkte)

Ein mittelständischer Versicherer plant fünf Workloads. Wählen Sie jeweils eine Zielumgebung (Public, Private, Hybrid, souverän, On-Prem …) und begründen Sie die Wahl. Nennen Sie zusätzlich die Leitfragen, die Sie dabei verwenden.
1. Öffentliches Kundenportal mit starken Lastspitzen bei Unwettern
2. Datenbank mit Gesundheitsdaten der Versicherten
3. KI-Experimentierplattform für das Data-Science-Team
4. Bestehendes ERP-System (Legacy, monolithisch, Lizenz an Hardware gebunden)
5. Backup und Langzeitarchivierung (Aufbewahrungsfrist 10 Jahre)

---

## Teil D – Infrastruktur, Netzwerk, Sicherheit, Betrieb (32 Punkte)

### Aufgabe D1 – Verfügbarkeit, HA und DR (8 Punkte)

a) Grenzen Sie High Availability und Disaster Recovery ab. Definieren Sie RTO und RPO. *(1,5 P.)*

b) Eine Datenbank wird täglich um 02:00 Uhr gesichert. Am Tag X fällt sie um 14:30 Uhr irreparabel aus. Die Wiederherstellung aus dem Backup dauert 3 Stunden. Gefordert sind RPO ≤ 1 h und RTO ≤ 4 h. Wird die Anforderung erfüllt? Schlagen Sie eine Verbesserung vor. *(1,5 P.)*

c) Ein Webshop läuft über einen Load Balancer (angenommene Verfügbarkeit 99,99 %), zwei Anwendungsserver in verschiedenen AZs (je 99,5 %) und eine Datenbank (99,95 %). Berechnen Sie die Gesamtverfügbarkeit und die erwartete Ausfallzeit pro Jahr. Vergleichen Sie mit einer Variante mit nur einem Anwendungsserver. *(3 P.)*

d) Was kennzeichnet eine Zero-Footprint-DR-Strategie, und für welche Workloads passt sie? Was ändert der Standby-Ansatz? *(1 P.)*

e) Wie unterscheiden sich Canary- und Blue/Green-Deployment? *(1 P.)*

### Aufgabe D2 – Cloud Networking (8 Punkte)

Gegeben ist eine VPC `10.0.0.0/16` in `eu-central-1` mit vier Subnetzen:

| Subnetz | CIDR | AZ |
|---|---|---|
| public-a | 10.0.1.0/24 | eu-central-1a |
| public-b | 10.0.2.0/24 | eu-central-1b |
| private-a | 10.0.11.0/24 | eu-central-1a |
| private-b | 10.0.12.0/24 | eu-central-1b |

a) Wie viele IP-Adressen umfasst die VPC? Wie viele davon kann man in einem /24-Subnetz bei AWS tatsächlich nutzen, und warum? *(1 P.)*

b) Geben Sie die Route Tables für die öffentlichen und die privaten Subnetze an (Ziel → Target). Was bedeutet `0.0.0.0/0 → igw`? *(2 P.)*

c) „Private Subnet heißt: niemals Internetzugang.“ Nehmen Sie Stellung. In welchem Subnetz liegt das NAT Gateway? *(1,5 P.)*

d) Vor den Anwendungsservern soll ein Load Balancer mit pfadbasiertem Routing (`/api/*`, `/shop/*`) stehen. Welcher Typ ist geeignet, und auf welcher OSI-Schicht arbeitet er? Warum verlangt AWS dafür mindestens zwei AZs, obwohl die Backends in einer AZ stehen dürften? *(1 P.)*

e) Das Firmennetz `192.168.10.0/24` soll verschlüsselt an die VPC angebunden werden. Welche Lösung wählen Sie, und welcher Routeneintrag kommt in die Route Table der privaten Subnetze? Welches Problem entstünde, wenn das Firmennetz ebenfalls `10.0.0.0/16` nutzen würde? *(1,5 P.)*

f) Später sollen 12 VPCs untereinander und mit dem Firmennetz verbunden werden. Wie viele Verbindungen braucht ein vollständiges Mesh aus VPC-Peerings? Welches Problem löst ein Transit Gateway, und welches Architekturmodell nutzt es? *(1 P.)*

### Aufgabe D3 – Shared Responsibility und IAM (8 Punkte)

a) Warum lässt sich die Aufgabenteilung im Shared-Responsibility-Modell nicht pauschal für „die Cloud“ festlegen? *(1 P.)*

b) Ordnen Sie Provider oder Kunde zu und begründen Sie. *(2,5 P.)*
- (a) Patchen des Gastbetriebssystems einer EC2-VM
- (b) Patchen der Datenbank-Engine eines Managed-Database-Service (z. B. RDS)
- (c) Vergabe von Zugriffsrechten auf einen S3-Bucket
- (d) physische Zutrittskontrolle zum Rechenzentrum
- (e) Klassifizierung personenbezogener Daten

c) Was bleibt bei SaaS in der Verantwortung des Kunden, obwohl er weder Infrastruktur noch Anwendung betreibt? *(1 P.)*

d) Welche vier Fragen beantwortet ein IAM-System bei jeder Zugriffsentscheidung? *(1 P.)*

e) Grenzen Sie Authentifizierung und Autorisierung ab. Warum kann ein angemeldeter Benutzer trotzdem nichts tun? *(1 P.)*

f) Was unterscheidet einen IAM-Benutzer von einer IAM-Rolle? Grenzen Sie Identity Federation von Single Sign-On ab. *(1,5 P.)*

### Aufgabe D4 – Verschlüsselung und Schlüsselverwaltung (5 Punkte)

a) Nennen Sie die drei Datenzustände und die passende Schutzmaßnahme. Welche Bedrohung motiviert den Schutz von Data in Use? *(2 P.)*

b) „Unsere Daten sind verschlüsselt, also sind sie sicher.“ Warum ist die Aussage unvollständig? *(1 P.)*

c) Definieren Sie BYOK, KYOK und HYOK. Erklären Sie am Vergleich BYOK gegenüber KYOK den Unterschied zwischen operationaler und technischer Sicherheit. Was ist ein HSM? *(2 P.)*

### Aufgabe D5 – Infrastructure as Code und GitOps (3 Punkte)

a) Worin unterscheidet sich ein deklarativer von einem imperativen IaC-Ansatz? Nennen Sie die vier Kernkonzepte von Terraform. *(1,5 P.)*

b) Was bedeutet Idempotenz bei Terraform? Was passiert beim zweiten `terraform apply` mit unverändertem Code? *(0,5 P.)*

c) Was ist GitOps? Wie zeigt sich „Drift“, wenn jemand trotzdem manuell in der Konsole etwas ändert? *(1 P.)*

---

## Teil E – Compliance und digitale Souveränität (14 Punkte)

**Fall:** Eine gesetzliche Krankenkasse in Deutschland will ihr Versichertenportal samt Gesundheitsdaten in die Region Frankfurt eines US-Hyperscalers verlagern. Der Vertriebsmitarbeiter des Anbieters sagt: *„Die Daten liegen ausschließlich in Frankfurt, wir sind DSGVO-konform und ISO-27001-zertifiziert. Ein Zugriff von US-Behörden ist damit ausgeschlossen. Um den Rest kümmern wir uns.“*

### Aufgabe E1 – Begriffe und Regelwerke (5 Punkte)

a) Grenzen Sie Cloud Compliance und digitale Souveränität ab. Nennen Sie je die Leitfrage und die Art des Nachweises. *(2 P.)*

b) Ordnen Sie zu, was das jeweilige Regelwerk regelt und ob es Gesetz bzw. Rechtsakt oder Standard bzw. Prüfkatalog ist: DSGVO, BSI C5, ISO 27001, SOC 2, NIS2, DORA, EU AI Act. *(3 P.)*

### Aufgabe E2 – Rechtliche Bewertung (7 Punkte)

c) Bewerten Sie die Aussage des Vertriebsmitarbeiters. Gehen Sie auf den US CLOUD Act, FISA Section 702, das Schrems-II-Urteil und das Data Privacy Framework ein. *(4 P.)*

d) Welche Verträge bzw. Nachweise braucht die Krankenkasse nach DSGVO (mit Artikel)? Warum reichen die Zertifikate des Providers allein nicht? Nennen Sie fünf Dinge, die die Krankenkasse selbst nachweisen muss. *(3 P.)*

### Aufgabe E3 – Souveräne Cloud (2 Punkte)

e) Was unterscheidet Data Residency von Data Boundary? Welche Stufe einer „Sovereign Cloud“ und welche Schlüsselverwaltung empfehlen Sie der Krankenkasse? Ist die AWS European Sovereign Cloud eine europäische Cloud? *(2 P.)*

---

## Teil F – Eigene Cloud-Native-App (10 Punkte)

Beziehen Sie sich auf die Cloud-Native-App, die Sie im Semester entwickelt oder konzipiert haben (z. B. „Weinkeller“).

a) Skizzieren Sie die Architektur: Komponenten und Datenfluss einer typischen Anfrage. Ordnen Sie jede Komponente einem Servicemodell zu (IaaS, PaaS, CaaS, FaaS, SaaS). *(3 P.)*

b) Zeigen Sie an zwei 12-Factor-Prinzipien konkret, wie Ihre App sie umsetzt. *(2 P.)*

c) Wo liegt in Ihrer App der Zustand? Warum sind die Compute-Komponenten zustandslos, und wie skaliert die App bei Last? *(2 P.)*

d) Welche Teile Ihrer App binden Sie an einen Anbieter (Vendor Lock-in)? Wie aufwendig wäre ein Wechsel zu einem europäischen Anbieter? Nennen Sie zwei Maßnahmen, die die Exit-Fähigkeit verbessern. *(3 P.)*
