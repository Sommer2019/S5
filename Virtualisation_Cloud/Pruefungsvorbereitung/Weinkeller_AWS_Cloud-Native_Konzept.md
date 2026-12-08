# Weinkeller – Cloud-Native-Umsetzungskonzept auf AWS

**Modul:** Cloud Computing, Rheinische Hochschule Köln (Prof. Dr. Martin Hüfner, Michael Brokmann)
**Gegenstand:** Serverless-Backend für die Android-App „Weinkeller“ (private Bestandsverwaltung, genau eine Person)
**Status:** Umsetzungskonzept. Es wird nichts deployt und kein Code geschrieben.
**Stand der Recherche:** Dezember 2026

## Lesehinweise

| Kennzeichnung | Bedeutung |
|---|---|
| **[Annahme]** | Bewusst getroffene Annahme, z. B. zum Nutzungsprofil oder Wechselkurs. |
| **[veränderlich]** | Preis, Free-Tier-Grenze, Quota oder API-Kondition. Recherchiert, kann sich aber ändern. Vor dem Deploy auf der genannten Seite prüfen. |
| **[Lab]** | Gilt nur im AWS Academy Learner Lab. |
| **[Account]** | Gilt nur in einem regulären AWS-Account. |
| `weinkeller-<stage>-…` | Namensschema. `<stage>` ist immer `dev` oder `prod`. Es gibt keine weiteren Werte. |

Geldbeträge stehen in US-Dollar, so wie AWS abrechnet. Für Euro gilt **[Annahme]** 1 USD = 0,86 EUR.

**Bezug zur bestehenden App:** Die heutige Android-/Windows-App liegt im Repository `Sommer2019/weinkeller`. Sie speichert in einer Excel-Datei auf einem NAS (SMB) und sucht über Open Food Facts und UPCitemdb. Das Backend würde dort unter `backend/` entstehen. Das Konzept übernimmt ihre fachlichen Erkenntnisse:

- Ein Wein ist **EAN + Jahrgang**, weil Erzeuger dieselbe EAN oft über mehrere Jahrgänge benutzen.
- Es gibt auch Weine **ohne EAN**.
- Eine Entnahme ohne Preis bedeutet Eigenverbrauch oder Geschenk.
- Der Gewinn wird nach **FIFO** berechnet.

Das Konzept ersetzt die NAS-/Excel-Speicherung durch ein Cloud-Backend.

## Inhaltsverzeichnis

1. [Executive Summary](#1-executive-summary)
2. [Cloud-Native-Grundlagen und Einordnung](#2-cloud-native-grundlagen-und-einordnung)
3. [Architekturübersicht](#3-architekturübersicht)
4. [Datenmodell (DynamoDB)](#4-datenmodell-dynamodb)
5. [API-Design](#5-api-design)
6. [Lambda-Funktionen (Compute)](#6-lambda-funktionen-compute)
7. [Event-getriebene Abläufe](#7-event-getriebene-abläufe)
8. [Storage (S3)](#8-storage-s3)
9. [Security](#9-security)
10. [Infrastructure as Code](#10-infrastructure-as-code)
11. [CI/CD](#11-cicd)
12. [Observability](#12-observability)
13. [Skalierung, Verfügbarkeit, Resilienz](#13-skalierung-verfügbarkeit-resilienz)
14. [Kostenabschätzung](#14-kostenabschätzung)
15. [Grenzen und Weiterentwicklung](#15-grenzen-und-weiterentwicklung)
16. [Klausurvorbereitung](#16-klausurvorbereitung)
17. [Spickzettel (1 Blatt)](#17-spickzettel-1-blatt)
18. [Quellen](#quellen)

---

## 1. Executive Summary

„Weinkeller“ ist ein Serverless-Backend auf AWS, mit dem eine Person ihren privaten Weinbestand von einer Android-App aus verwaltet.

Die App scannt den EAN-13-Barcode einer Flasche. Das Backend recherchiert dazu Name, Weingut, Rebsorte, Region und, wenn eindeutig, den Jahrgang bei kostenlosen Quellen (Open Food Facts, UPCitemdb). Das Ergebnis wird in DynamoDB gecacht.

Bestandsänderungen werden als **unveränderliche Buchungen** gespeichert: Einkauf, Verkauf oder Entnahme, jeweils mit Preis und Datum. Ein materialisierter Zähler wird **atomar in derselben DynamoDB-Transaktion** gepflegt und verhindert so negative Bestände. Nichts wird automatisch gelöscht. Korrekturen sind Storno- bzw. Korrekturbuchungen. Auswertungen wie FIFO-Bestandswert, realisierter Gewinn und Filter sowie der CSV-Export werden bei Bedarf aus diesem Event-Log berechnet.

Die Architektur besteht aus:

- **API Gateway HTTP API** mit **Cognito-JWT-Authorizer**
- fünf **Lambda-Funktionen** (Python 3.13, arm64), gegliedert nach Fachbereich und Berechtigungsbedarf
- einer **DynamoDB-Tabelle** im Single-Table-Design (On-Demand, PITR)
- einem privaten **S3-Bucket** für Etikettfotos, mit optionaler **Textract**-Texterkennung über S3-Event
- **CloudWatch** und **X-Ray** für Betrieb und Fehlersuche

Die Lösung ist Cloud-Native: Sie besteht nur aus Managed Services, skaliert automatisch und horizontal, kostet im Leerlauf nichts (Scale-to-Zero) und ist komplett als **AWS SAM**-Template reproduzierbar. Beim angenommenen Profil (1 Nutzer, ca. 50 Requests/Tag) liegen die Kosten **unter 0,05 USD im Monat**. Dieselbe App auf EC2 plus RDS kostet etwa 28 USD im Monat, auch wenn sie ungenutzt ist.

---

## 2. Cloud-Native-Grundlagen und Einordnung

### 2.1 Definition Cloud-Native (CNCF) und Abgrenzung

**CNCF Cloud Native Definition v1.0 (2018), sinngemäß:** Cloud-native Technologien ermöglichen es, skalierbare Anwendungen in dynamischen Umgebungen (Public, Private, Hybrid Cloud) zu bauen und zu betreiben. Typische Bausteine sind Container, Service Meshes, Microservices, Immutable Infrastructure und deklarative APIs. Daraus entstehen **lose gekoppelte Systeme, die resilient, gut verwaltbar und beobachtbar** sind. Zusammen mit **robuster Automatisierung** lassen sich wirkungsvolle Änderungen **häufig und vorhersehbar mit wenig Aufwand** ausrollen.

Die CNCF nennt Container als Beispiel, nicht als Pflicht. Serverless (FaaS + BaaS) erfüllt dieselben Ziele noch konsequenter: Das Betriebsmodell ist komplett vom Anbieter verwaltet. Die CNCF Serverless Working Group ordnet Serverless deshalb als Cloud-Native-Ausprägung ein.

| Stufe | Beschreibung | Wie sähe das beim Weinkeller aus? |
|---|---|---|
| **Cloud-Hosted / Lift-and-Shift (Rehost)** | Die Anwendung wird unverändert auf VMs in der Cloud betrieben. Sie nutzt die Cloud wie ein fremdes Rechenzentrum. | Die heutige Excel-Datei liegt auf einer EC2-Instanz mit Samba-Freigabe statt auf dem NAS. Patchen, Backup und Skalierung bleiben manuell. Es fallen 24/7 Kosten an. |
| **Cloud-Optimized (Replatform)** | Einzelne Teile werden durch Managed Services ersetzt, die Architektur bleibt gleich. | Ein klassisches REST-Backend als Monolith auf EC2 oder Elastic Beanstalk, Daten in RDS statt Excel. |
| **Cloud-Native (Refactor/Re-architect)** | Die Architektur wird auf Cloud-Eigenschaften ausgelegt: elastisch, verwaltet, automatisiert, beobachtbar, ereignisgetrieben. | **Dieses Konzept:** Funktionen statt Server, DynamoDB statt Datei, Events statt Polling, IaC statt Klickarbeit, Pay-per-Use. |

Die Migrationsstrategien heißen bei AWS „7 Rs“: Rehost, Relocate, Replatform, Refactor, Repurchase, Retire, Retain. Der Weinkeller ist ein **Refactor**.

### 2.2 Die 12-Factor-App, gemappt auf den Weinkeller

| # | Faktor | Bedeutung | Umsetzung im Weinkeller |
|---|---|---|---|
| I | **Codebase** | Eine versionierte Codebasis, viele Deploys. | Ein Git-Repository (`Sommer2019/weinkeller`), Backend unter `backend/`. Aus demselben Commit entstehen die Stacks `weinkeller-dev` und `weinkeller-prod`. |
| II | **Dependencies** | Abhängigkeiten explizit deklarieren und isolieren. | `requirements.txt` je Funktion, mit `pip-compile --generate-hashes` exakt gepinnt, inklusive `boto3`. Es gibt keine Abhängigkeit vom zufälligen boto3-Stand der Runtime. `sam build` paketiert isoliert. |
| III | **Config** | Konfiguration in der Umgebung, nicht im Code. | Umgebungsvariablen (`TABLE_NAME`, `MEDIA_BUCKET`, `BUSINESS_TIMEZONE` …) setzt das SAM-Template aus Parametern. Geheimnisse kommen aus SSM Parameter Store. Die App erhält API-URL und Cognito-IDs pro Build-Flavor (`dev`/`prod`) aus den Stack-Outputs. |
| IV | **Backing Services** | Datenbanken und APIs sind angehängte Ressourcen, über Konfiguration austauschbar. | DynamoDB, S3, Cognito, Textract, Open Food Facts und UPCitemdb werden nur über Namen bzw. URLs aus der Konfiguration angesprochen. Eine wiederhergestellte Tabelle lässt sich per Parameter `TableNameOverride` einhängen (Abschnitt 13). |
| V | **Build, Release, Run** | Strikte Trennung der Phasen, unveränderliche Releases. | Build = `sam build` (Artefakt). Release = `sam package` + Parameter → CloudFormation-Change-Set + neue Lambda-Version. Run = Alias `live`. Dasselbe Artefakt geht erst nach dev, dann nach prod. |
| VI | **Processes** | Zustandslose Prozesse, Zustand in Backing Services. | Lambda-Ausführungsumgebungen sind zustandslos. Zustand liegt in DynamoDB und S3. Im Speicher stehen nur Caches (SDK-Clients, Circuit-Breaker-Zähler), deren Verlust keine Fachlogik bricht. |
| VII | **Port Binding** | Der Dienst exportiert sich selbst über einen Port. | Bei FaaS nicht wörtlich anwendbar: Die Funktion bindet keinen Port. Den Vertrag bilden die Lambda Runtime API und der HTTP-Endpunkt der HTTP API. Sinngemäß erfüllt, denn der Dienst ist eigenständig über HTTPS erreichbar und braucht keinen externen Webserver. |
| VIII | **Concurrency** | Skalieren über das Prozessmodell (horizontal). | Lambda startet pro gleichzeitigem Request eine Ausführungsumgebung. Verschiedene „Prozesstypen“ sind getrennte Funktionen: API-Funktionen synchron, OCR-Worker asynchron. |
| IX | **Disposability** | Schneller Start, robustes Beenden. | Python-Cold-Start deutlich unter 1 s. Umgebungen können jederzeit eingefroren oder beendet werden. Deshalb sind alle Schreibvorgänge idempotent (Idempotency-Key, Conditional Writes) und es gibt keine Shutdown-Hooks. |
| X | **Dev/Prod Parity** | Entwicklung und Produktion möglichst gleich. | Dasselbe Template für dev und prod, gleiche Services. Es gibt keinen lokalen SQLite-Ersatz. `sam local invoke` dient für schnelle Tests, Integrationstests laufen gegen den echten dev-Stack. Continuous Deployment hält den Zeitabstand zwischen dev und prod klein. |
| XI | **Logs** | Logs sind Event-Streams nach stdout. | JSON-Logs nach stdout, Lambda leitet sie nach CloudWatch Logs. Es gibt keine Logdateien. Auswertung mit Logs Insights, Aufbewahrung per Retention. |
| XII | **Admin Processes** | Einmalaufgaben als Code in derselben Umgebung. | Nutzer anlegen, Excel-Altbestand importieren und Restore sind versionierte Skripte unter `backend/scripts/`. Sie laufen mit derselben Konfiguration (Stack-Outputs) und nicht als Konsolenklicks. |

### 2.3 Servicemodelle IaaS / PaaS / FaaS / SaaS

| Modell | Kunde verwaltet | Beispiel AWS | Im Weinkeller genutzt? |
|---|---|---|---|
| **IaaS** | OS, Runtime, App, Daten | EC2, EBS, VPC | **Nein.** Bewusst vermieden (Patchen, 24/7-Kosten, siehe 3.3). |
| **PaaS** | App, Daten | Elastic Beanstalk, App Runner | **Nein.** Die Instanzen laufen dauerhaft und skalieren nicht auf null. |
| **FaaS** | nur Funktionscode und Konfiguration | **AWS Lambda** | **Ja.** Die gesamte Geschäftslogik. |
| **BaaS** (Backend as a Service, oft der PaaS-Familie zugerechnet) | nur Konfiguration und Daten | **DynamoDB, S3, Cognito, API Gateway, Textract** | **Ja.** Persistenz, Auth, API, OCR. |
| **SaaS** | nur Nutzung | Open Food Facts (Daten-API), GitHub Actions | **Ja, extern.** Produktdaten und CI. |

**Serverless = FaaS + BaaS.** Merkmale: keine Serververwaltung, automatische Skalierung inklusive Scale-to-Zero, Abrechnung pro Nutzung, eingebaute Hochverfügbarkeit.

**Bezug zur Vorlesung:** Die Folien ordnen Lambda, API Gateway, DynamoDB, SQS und Step Functions als **PaaS** ein und Fargate als **CaaS/Serverless**. FaaS und BaaS sind feinere Unterformen von PaaS. Beide Sichtweisen sind korrekt. In der Klausur am besten beide Begriffe nennen: „Lambda ist FaaS, eine Form von PaaS.“

### 2.4 NIST-Merkmale (SP 800-145) mit Bezug zur App

| Merkmal | Definition (NIST) | Bezug Weinkeller |
|---|---|---|
| **On-demand Self-Service** | Ressourcen ohne menschliche Interaktion des Anbieters beziehen. | `sam deploy` legt Tabelle, Funktionen, API und User Pool selbst an, ohne Ticket. |
| **Broad Network Access** | Zugriff über Standardmechanismen und das Netz, von heterogenen Clients. | Die Android-App greift per HTTPS/JSON zu, aus dem WLAN oder Mobilfunk. Eine spätere Web-App könnte dieselbe API nutzen. |
| **Resource Pooling** | Mandantenfähige Ressourcenpools, der Kunde kennt den physischen Ort nicht. | Lambda-Umgebungen laufen auf geteilten Firecracker-MicroVMs, DynamoDB-Partitionen auf geteilter Infrastruktur. Der Kunde wählt nur die Region. |
| **Rapid Elasticity** | Schnelles, oft automatisches Hoch- und Herunterskalieren, scheinbar unbegrenzt. | Lambda skaliert pro Request von 0 auf n Umgebungen und zurück auf 0. DynamoDB On-Demand passt den Durchsatz automatisch an. |
| **Measured Service** | Nutzung wird gemessen, überwacht und abgerechnet. | Abrechnung pro Request, GB-Sekunde, Read/Write Request Unit und Textract-Seite. CloudWatch misst, AWS Budgets überwacht die Kosten. |

Das Bereitstellungsmodell ist eine **Public Cloud** (AWS).

### 2.5 Monolith vs. Microservices vs. Serverless

| Kriterium | Monolith (z. B. Spring Boot auf EC2) | Microservices (z. B. ECS, je Service eigene DB) | **Serverless (gewählt)** |
|---|---|---|---|
| Deploy-Einheit | eine | viele, unabhängig | Funktionen, gemeinsam per Stack |
| Betrieb | Server, OS, Runtime | Cluster, Service Discovery, Netz | keiner (Managed) |
| Skalierung | ganze App, vertikal oder horizontal | je Service | je Funktion, automatisch, bis null |
| Kosten im Leerlauf | voll | voll (pro Service) | **0** |
| Konsistenz | lokale DB-Transaktionen | verteilt (Sagas) | DynamoDB-Transaktionen innerhalb einer Tabelle |
| Passend für 1 Person, 1 Fachdomäne | eher ja | **nein** (Overengineering) | **ja** |

**Einordnung:** Der Weinkeller ist eine **modulare Serverless-Anwendung**, also kein Microservice-System im strengen Sinn. Die fünf Funktionen teilen sich bewusst **eine** Tabelle und widersprechen damit dem Prinzip „Database per Service“. Begründung:

1. Es gibt nur **einen Bounded Context** (Weinbestand) und **ein Team** (eine Person). Microservices lösen vor allem organisatorische Skalierungsprobleme, und die gibt es hier nicht.
2. Wein und Buchung müssen **atomar** gemeinsam geändert werden (Bestandszähler plus Buchung). In einer Tabelle reicht dafür `TransactWriteItems`. Getrennte Services bräuchten eine Saga mit Kompensation.
3. Die Aufteilung in fünf Funktionen folgt dem **Berechtigungs- und Laufzeitprofil**, nicht der Teamstruktur: Least Privilege, eigene Timeouts und die externe Abhängigkeit als Bulkhead.

**Verworfene Alternative „Lambdalith“** (eine Funktion für alle Routen): weniger Cold Starts, aber eine Rolle mit der Vereinigungsmenge aller Rechte und ein gemeinsamer Timeout. Das ist schlechter für Least Privilege und Fehlerisolation.
**Verworfene Alternative „eine Funktion pro Route“** (19 Funktionen): maximale Isolation, aber 19 Rollen, Log Groups und Cold-Start-Pools. Das ist Overengineering.

**BFF-Abgrenzung (Vorlesung):** Es gibt nur einen Client, die Android-App. Die API ist deshalb von vornherein auf die Bildschirme der App zugeschnitten. Beispiel: `GET /v1/lookup/{ean}` liefert Recherche-Vorschlag **und** vorhandene Jahrgänge in einem Round Trip. Damit erfüllt die API die Aufgabe eines Backend for Frontend, ohne eine eigene BFF-Schicht. Das **API Gateway** ist dabei nur die technische „Frontdoor“ (Routing, TLS, Auth, Throttling) und **kein** BFF. Ein separater BFF wäre erst bei einem zweiten Client (Web, Desktop) sinnvoll.

### 2.6 Einordnung in das 7-Stufen-Modell der Vorlesung

Die Vorlesung ordnet Architekturarbeit von abstrakt nach konkret: Business-Anforderungen → Qualitätsziele → Architekturprinzipien → Patterns → 12-Factor → Referenzarchitektur → konkrete Services. Für den Weinkeller:

| Stufe | Inhalt im Weinkeller |
|---|---|
| 1. Business-Anforderungen | Weinbestand per Scan erfassen, Ein-/Verkauf mit Preis, Gewinn auswerten, **keine laufenden Kosten**, eine Person |
| 2. Qualitätsziele / NFR | Kosten ≈ 0, keine Datenverluste (Nachvollziehbarkeit), Sicherheit, Wartbarkeit durch eine Person, Reproduzierbarkeit |
| 3. Architekturprinzipien | Managed Services first, Design for Failure, lose Kopplung, Automatisierung (IaC, CI/CD), Security by Design, Observability, API First |
| 4. Patterns | Serverless, Cache-Aside (EAN-Cache), Circuit Breaker und Retry mit Backoff (externe APIs), Bulkhead (eigene Lookup-Funktion), Event-driven (S3-Event → OCR), Idempotent Receiver, Event-Log mit materialisierter Sicht (Bestandszähler), Valet Key (Presigned URL) |
| 5. 12-Factor | Tabelle in 2.2 |
| 6. Referenzarchitektur | AWS „Serverless Web/Mobile Backend“ (API Gateway + Lambda + DynamoDB + Cognito) |
| 7. Konkrete Services | API Gateway HTTP API, Lambda, DynamoDB, S3, Cognito, Textract, CloudWatch, X-Ray, SNS, SQS, Budgets |

Die Zuordnung „Qualitätsziel → Prinzip → Pattern → 12-Factor“ nach dem Schema der Vorlesung, konkret für diese App:

| Qualitätsziel | Architekturprinzip | Pattern im Weinkeller | 12-Factor |
|---|---|---|---|
| Skalierbarkeit | Elastizität | Lambda-Autoscaling, DynamoDB On-Demand | VIII Concurrency, VI Processes |
| Verfügbarkeit und Resilienz | Design for Failure | Circuit Breaker, Retry + Backoff, Serve-Stale-Cache, DLQ | IX Disposability |
| Sicherheit | Security by Design | API Gateway + JWT-Authorizer, Least Privilege, Presigned URLs | III Config |
| Performance | Caching | Cache-Aside für EAN-Ergebnisse | IV Backing Services |
| Wartbarkeit | Lose Kopplung | Funktionen je Fachbereich, S3-Event statt Direktaufruf | I Codebase |
| Kosten | Managed Services | Serverless, Pay-per-Use, Scale-to-Zero | IV Backing Services |
| Erweiterbarkeit | API First | versionierte REST-API `/v1`, Event-driven OCR | VII Port Binding |
| Betrieb | Observability | strukturierte Logs, EMF-Metriken, Tracing, Alarme | XI Logs |

**AWS Well-Architected Framework, 6 Säulen, kurz bewertet:**

| Säule | Umsetzung |
|---|---|
| Operational Excellence | IaC (SAM), CI/CD, Runbooks als Skripte, Dashboard und Alarme |
| Security | Cognito/JWT, Least Privilege je Funktion, Verschlüsselung at rest und in transit, Block Public Access |
| Reliability | Multi-AZ-Managed-Services, PITR, Idempotenz, Retries, DLQ |
| Performance Efficiency | Serverless, arm64, Cache, Single-Table-Zugriffe ohne Scans |
| Cost Optimization | Pay-per-Use, keine VPC/NAT, keine Leerlaufkosten, Budgets |
| Sustainability | Scale-to-Zero (keine Leerlast), Graviton/arm64 (energieeffizienter), keine überdimensionierten Ressourcen |

---

## 3. Architekturübersicht

### 3.1 Architekturdiagramm

```mermaid
flowchart LR
    subgraph Client["Client"]
        APP["Android-App<br/>Kotlin, CameraX + ML Kit Barcode<br/>AppAuth (OAuth 2.0 + PKCE)"]
    end

    subgraph Auth["Identität"]
        COG["Amazon Cognito User Pool<br/>weinkeller-prod-users<br/>Managed Login, 1 Nutzer"]
    end

    subgraph Edge["API-Schicht"]
        APIGW["API Gateway HTTP API<br/>weinkeller-prod-api<br/>JWT-Authorizer, Throttling, Access Logs"]
    end

    subgraph Compute["Compute: AWS Lambda, Python 3.13, arm64"]
        LLOOK["lookup<br/>GET /v1/lookup/{ean}"]
        LWINE["wines<br/>Weine, Buchungen"]
        LREP["reports<br/>Auswertung, CSV"]
        LMED["media<br/>Upload-URLs, Fotos"]
        LOCR["label-ocr (optional)<br/>S3-Event, async"]
    end

    subgraph Data["Daten"]
        DDB[("DynamoDB<br/>weinkeller-prod<br/>Single Table + GSI1<br/>On-Demand, PITR 35 Tage")]
        S3[("S3 Bucket<br/>weinkeller-prod-media-…<br/>uploads/ (7 Tage), photos/")]
    end

    subgraph External["Extern, kostenlos"]
        OFF["Open Food Facts API<br/>ODbL"]
        UPC["UPCitemdb Trial API<br/>100 Requests/Tag"]
    end

    subgraph AI["AWS AI (optional)"]
        TXT["Amazon Textract<br/>DetectDocumentText"]
    end

    subgraph Ops["Betrieb"]
        CW["CloudWatch<br/>Logs, Metrics (EMF), Alarme, Dashboard"]
        XR["AWS X-Ray<br/>Traces"]
        SNS["SNS Topic<br/>weinkeller-prod-alarms"]
        DLQ["SQS DLQ<br/>weinkeller-prod-ocr-dlq"]
        BUD["AWS Budgets<br/>5 USD/Monat"]
    end

    MAIL["E-Mail des Betreibers"]

    APP -- "1: Login (Authorization Code + PKCE)" --> COG
    COG -- "Access/ID/Refresh Token" --> APP
    APP -- "2: HTTPS + Bearer JWT" --> APIGW
    APIGW -. "JWKS, Signatur/iss/aud/exp prüfen" .-> COG
    APIGW --> LLOOK
    APIGW --> LWINE
    APIGW --> LREP
    APIGW --> LMED
    LLOOK -- "Query/Put EAN#" --> DDB
    LLOOK -- "HTTPS GET, Timeout 2,5 s" --> OFF
    LLOOK -- "Fallback" --> UPC
    LWINE -- "TransactWriteItems" --> DDB
    LWINE -- "Presigned GET photos/" --> S3
    LREP -- "Query GSI1" --> DDB
    LMED -- "Presigned POST uploads/, Copy nach photos/" --> S3
    LMED --> DDB
    APP -- "3: Upload direkt (Presigned POST)" --> S3
    S3 -- "ObjectCreated uploads/*.jpg" --> LOCR
    LOCR --> TXT
    LOCR -- "UpdateItem UPLOAD#" --> DDB
    LOCR -. "nach 2 Retries" .-> DLQ
    LLOOK & LWINE & LREP & LMED & LOCR -. "Logs, EMF-Metriken" .-> CW
    LLOOK & LWINE & LREP & LMED & LOCR -. "Traces" .-> XR
    APIGW -. "Access Logs, Metriken" .-> CW
    CW -- "Alarm" --> SNS
    BUD -- "Kostenwarnung" --> SNS
    SNS --> MAIL
```

**Bewusst nicht enthalten:** VPC/NAT Gateway, CloudFront, WAF, EventBridge, SQS im Request-Pfad, Step Functions, ElastiCache, Secrets Manager, KMS Customer Managed Keys, Route 53/Custom Domain. Die Begründungen stehen in der Tabelle 3.2 und in Abschnitt 15.

### 3.2 Komponententabelle

| Komponente | AWS-Service | Aufgabe | Begründung | Verworfene Alternative und warum |
|---|---|---|---|---|
| Identität | **Cognito User Pool** (Essentials-Tier, Managed Login) | Login, Ausgabe kurzlebiger JWTs | Standard-OAuth 2.0/OIDC, kein eigenes Security-Coding, bis 10 000 MAU kostenlos **[veränderlich]** | API Key (keine Authentifizierung, statisch in der APK), IAM/SigV4 (AWS-Credentials auf dem Handy), siehe 3.3.4 |
| API | **API Gateway HTTP API** | Routing, JWT-Prüfung, Throttling, TLS | Natives JWT, mehr als 70 % günstiger als REST API, wenig Konfiguration | REST API (teurer, Features nicht nötig), Function URL (kein Routing, kein JWT, siehe 3.3.3) |
| EAN-Recherche | **Lambda `lookup`** | Cache prüfen, externe APIs abfragen, Ergebnis normalisieren | Eigene Funktion als **Bulkhead**: Ein langsamer externer Dienst blockiert keine Buchungen. Eigener Timeout (10 s). | Recherche in `wines` (gemeinsamer Timeout und gemeinsame Rechte), Step Functions (Overengineering bei 2 Quellen) |
| Bestand und Buchungen | **Lambda `wines`** | CRUD Weine, Ein- und Verkauf, Storno, Korrektur | Kernlogik mit Transaktionen. Darf **nie** `DeleteItem` auf Bestandsdaten (IAM, Abschnitt 9). | ein Lambda je Route (19 Rollen, Overengineering) |
| Auswertung und Export | **Lambda `reports`** | FIFO-Bewertung, Gewinn, Filter, CSV | Nur Leserechte, mehr Speicher (512 MB) für die Berechnung | vorberechnete Aggregate per DynamoDB Streams (zusätzliche Komplexität ohne Nutzen bei rund 2 000 Buchungen) |
| Medien | **Lambda `media`** | Presigned POST, Upload-Status, Foto übernehmen | Der Client lädt **direkt** nach S3 hoch (kein Base64 durch die API, kein 10-MB-Limit, keine Lambda-Laufzeit) | Upload über API Gateway (Payload-Limit, Kosten, Latenz) |
| OCR (optional) | **Lambda `label-ocr`** + **Textract** | Etikett-Text erkennen, Jahrgangskandidaten | Event-getrieben (S3-Event), asynchron, mit DLQ | Rekognition DetectText (für Szenentext gedacht, max. 100 Wörter), On-Device ML Kit (kostenlos, die App nutzt es heute schon, deshalb ist Textract nur **optional**) |
| Datenhaltung | **DynamoDB** (1 Tabelle, 1 GSI, On-Demand) | Weine, Buchungen, Cache, Uploads | Serverless-nativ, Pay-per-Request, HTTP-API ohne Connection-Pool, Transaktionen, 25 GB Always Free **[veränderlich]** | RDS/Aurora Serverless v2 (VPC nötig, Mindestkosten, siehe 3.3.2) |
| Dateien | **S3** (1 Bucket) | Etikettfotos | 11 Nines Haltbarkeit, Presigned URLs, Lifecycle für temporäre Uploads | Fotos in DynamoDB (Item-Limit 400 KB, teuer), EFS (VPC nötig, Mindestkosten) |
| Fehlerablage | **SQS** (DLQ) | Fehlgeschlagene OCR-Events nach 2 Retries | Asynchrone Fehler gehen nicht verloren, Alarm bei Tiefe > 0 | keine DLQ (Fehler wären still), EventBridge-Archiv (unnötig) |
| Beobachtbarkeit | **CloudWatch** Logs/Metrics/Alarms/Dashboard, **X-Ray** | Logs, Metriken, Alarmierung, Tracing | Integriert, Free Tier reicht aus | Datadog/Grafana Cloud (externe Kosten, Datenabfluss) |
| Benachrichtigung | **SNS** (E-Mail) | Alarme und Budget-Warnungen zustellen | 1 000 E-Mails/Monat kostenlos **[veränderlich]** | SES (Domain-Verifizierung nötig), Chat-Webhooks (zusätzliche Lambda) |
| Kostenschutz | **AWS Budgets** | Warnung ab 1 USD Ist und 5 USD Prognose | Budgets ohne Actions kosten nichts **[veränderlich]** | nur Billing-Alarm (nur us-east-1, weniger flexibel) |
| IaC | **AWS SAM** | Gesamter Stack als Code | Serverless-Kurzsyntax, läuft im Learner Lab | CDK (Bootstrap legt IAM-Rollen an, im Lab verboten), Terraform (State-Backend), siehe 10.1 |
| CI/CD | **GitHub Actions** | Lint, Test, Scan, Build, Deploy | Repo und Android-Pipeline liegen schon auf GitHub, keine AWS-Kosten | CodePipeline/CodeBuild (Kosten, im Lab ohne eigene Service-Rollen schwierig) |

### 3.3 Pflichtabwägungen

#### 3.3.1 Lambda vs. EC2 vs. ECS/Fargate

| | **Lambda (gewählt)** | EC2 (t4g.micro) | ECS auf Fargate |
|---|---|---|---|
| **Pro** | Scale-to-Zero, Abrechnung pro ms, kein OS-Patching, Multi-AZ automatisch, 1 Mio. Requests und 400 000 GB-s/Monat Always Free **[veränderlich]**, native Event-Quellen (S3, API GW) | volle Kontrolle, keine Laufzeitgrenze, kein Cold Start, beliebige Software | Container-Portabilität, keine Laufzeitgrenze, kein OS-Patching |
| **Contra** | Cold Starts, max. 15 min Laufzeit, Vendor-Lock-in, Paketgrößen-Limits, verteiltes Debugging | 24/7-Kosten (ca. 7 USD/Monat + 3,65 USD öffentliche IPv4 + EBS), OS-Patching, Single-AZ ohne Zusatzaufwand, manuelles Skalieren | Ein Task läuft dauerhaft (Fargate skaliert nicht request-getrieben von 0), ALB zusätzlich ca. 16–20 USD/Monat, mehr Konfiguration (Task Definition, Service, Netz) |
| **Fazit** | passt: kurze, seltene, request-getriebene Arbeit | verworfen: Leerlaufkosten und Betriebsaufwand | verworfen: Leerlaufkosten, Overengineering |

#### 3.3.2 DynamoDB vs. RDS / Aurora Serverless v2

| | **DynamoDB (gewählt)** | RDS PostgreSQL (db.t4g.micro) | Aurora Serverless v2 |
|---|---|---|---|
| **Pro** | Serverless, On-Demand pro Request, Zugriff per HTTPS-API (keine VPC, kein Connection-Pool), Transaktionen, Conditional Writes, PITR, 25 GB Always Free | SQL, Joins, Aggregationen und Window Functions (FIFO direkt in SQL), bekanntes Modell | skaliert bis 0 ACU (Auto-Pause), SQL, Data API ohne VPC-Zugriff aus Lambda |
| **Contra** | Access Patterns vorab entwerfen, keine Joins und Ad-hoc-Abfragen, Aggregation im Code | ca. 14 USD/Monat Instanz + Storage, auch im Leerlauf, VPC-Pflicht. Lambda in der VPC bräuchte für die externen APIs ein **NAT Gateway (ca. 35–40 USD/Monat)**. Connection-Management (RDS Proxy kostet extra) | Resume aus der Pause dauert Sekunden (spürbar als „Cold Start“ der DB), Storage- und I/O-Kosten, VPC-/Netzwerkkonfiguration, deutlich komplexer |
| **Fazit** | passt: wenige, bekannte Access Patterns, tiny Datenmenge | verworfen: Leerlaufkosten, VPC/NAT | verworfen: Komplexität, Resume-Latenz |

Das relationale Modell wäre fachlich für Auswertungen eleganter. Bei rund 2 000 Buchungen ist die Aggregation im Lambda-Code (unter 100 ms) aber kein Nachteil.

#### 3.3.3 API Gateway REST API vs. HTTP API vs. Lambda Function URL

| | REST API | **HTTP API (gewählt)** | Function URL |
|---|---|---|---|
| **Pro** | Request-Validierung per JSON Schema, API Keys/Usage Plans, WAF, X-Ray am Gateway, Caching, Private Endpoints, Mapping Templates | **natives JWT-Authorizer (Cognito)**, ca. 1,00 USD statt 3,50 USD pro Mio. Requests (us-east-1) **[veränderlich]**, geringere Latenz, Auto-Deploy-Stage, Routen-Throttling | kostenlos, minimal |
| **Contra** | teurer, mehr Konfiguration, JWT nur über Lambda-Authorizer | keine Request-Validierung (macht die Lambda), kein WAF, kein X-Ray am Gateway (Trace beginnt in der Lambda), max. 30 s Integration-Timeout | **eine URL pro Funktion** (kein Routing, erzwingt Lambdalith), Auth nur `AWS_IAM` oder `NONE` (JWT-Prüfung müsste selbst gebaut werden), kein Gateway-Throttling, keine Access Logs |
| **Fazit** | Features nicht benötigt | passt | verworfen: unsichere bzw. selbstgebaute Auth |

#### 3.3.4 Cognito vs. API Key vs. IAM-Auth

| | **Cognito User Pool + JWT (gewählt)** | API Key (REST API) | IAM-Auth (SigV4) |
|---|---|---|---|
| **Pro** | echte Benutzer-Authentifizierung, kurzlebige Tokens (60 min), Refresh Token widerrufbar, MFA (TOTP), Passkeys möglich, Login über System-Browser (RFC 8252), Gateway prüft das Token ohne eigenen Code, 10 000 MAU kostenlos | trivial einzurichten | starke Signatur pro Request, feingranular per IAM-Policy |
| **Contra** | 3 zusätzliche Ressourcen (Pool, Domain, App Client), Login-Flow in der App (AppAuth-Bibliothek) | **AWS: API Keys sind kein Auth-Mechanismus**, sondern für Usage Plans gedacht. Statisches Geheimnis, aus der APK extrahierbar, keine Ablaufzeit, nur REST API | braucht AWS-Credentials auf dem Gerät: entweder langlebige IAM-User-Keys (unsicher, Rotation) oder Cognito Identity Pool (dann doch Cognito plus IAM-Rolle für Identitäten, **im Lab nicht anlegbar**) |
| **Fazit** | angemessen, **kein** Overengineering: einfachste *sichere* Variante | verworfen | verworfen |

**Bezug zur Vorlesung:** Das entspricht **Szenario c) „Eigene App mit Cloud-IdP“**. Der Cognito User Pool ist der eigene IdP (OIDC/OAuth 2.0), und das API Gateway prüft das JWT mit dem Authorizer. Die App sieht das Passwort nie, weil der Login im System-Browser bei Cognito stattfindet.

**Ein Nutzer, trotzdem Cognito?** Ja. Self-Sign-up ist deaktiviert, es gibt genau einen per CLI angelegten Nutzer. Gruppen, Identity Pools, Social Login und Custom Scopes werden bewusst **nicht** genutzt. Damit bleibt Cognito minimal.

**[Lab]-Fallback**, falls Cognito-Domain oder User Pool im Lab nicht verfügbar ist: Ein Lambda-Authorizer vergleicht einen 256-Bit-Bearer-Token zeitkonstant mit einem SSM-SecureString. Diese Variante ist ausdrücklich nur eine Notlösung (statisches Geheimnis, keine Ablaufzeit).

#### 3.3.5 Synchrone vs. asynchrone EAN-Recherche

| Variante | Ablauf | Pro | Contra | Entscheidung |
|---|---|---|---|---|
| **Synchron direkt (gewählt)** | App → API → `lookup` → Cache/OFF/UPC → Antwort | Der Nutzer wartet ohnehin auf das Ergebnis (interaktiver Scan), einfachste Lösung, eine Anfrage | Latenz der externen API landet beim Nutzer, Timeout-Disziplin nötig | **gewählt**, mit Timeouts 2,5 s/Quelle, Gesamtbudget 8 s, Cache und Fallback auf manuelle Eingabe |
| SQS + Worker | API schreibt Job, Worker recherchiert, App pollt | Entkopplung, Retries und DLQ eingebaut | Polling oder Push nötig, 2 zusätzliche Ressourcen, schlechtere UX | verworfen: Entkopplung bringt bei einem interaktiven Einzelnutzer keinen Vorteil |
| EventBridge | Event „EanScanned“ → Regel → Lambda | Fan-out an mehrere Konsumenten | Es gibt nur **einen** Konsumenten, Antwort trotzdem asynchron | verworfen |
| Step Functions (Express) | Workflow: Cache → OFF → UPC mit Retry/Catch | visuelle Orchestrierung, deklarative Retries | zusätzliche Ressource und Rolle (im Lab nur LabRole), Kosten pro Zustandsübergang, Overengineering bei 2 Quellen | verworfen, Option bei mehr als 4 Quellen (Abschnitt 15) |

**Asynchron wird dort eingesetzt, wo es natürlich passt:** bei der OCR-Verarbeitung nach dem Foto-Upload (S3-Event → Lambda, asynchroner Aufruf mit Retries und DLQ, Abschnitt 7.2).

### 3.4 Zielumgebungen: Learner Lab vs. regulärer AWS-Account

| Thema | [Lab] AWS Academy Learner Lab | [Account] Regulärer Account |
|---|---|---|
| Region | nur `us-east-1` oder `us-west-2` **[veränderlich]**, gewählt: `us-east-1` | `eu-central-1` (Frankfurt): EU-Datenresidenz, ca. 10–15 ms von Köln. Datenresidenz ist aber **nicht** dasselbe wie Souveränität: AWS unterliegt als US-Anbieter dem CLOUD Act. Für private Weindaten ist das akzeptabel. Die AWS European Sovereign Cloud wäre hier unnötig. |
| IAM | keine eigenen Rollen, Nutzer oder OIDC-Provider; alle Funktionen nutzen die vorhandene **LabRole** | eine Rolle pro Funktion mit Least Privilege (Abschnitt 9.2) |
| Sitzung | Sitzung ca. 4 h, danach laufen die CLI-Credentials ab. Serverless-Ressourcen bleiben bestehen (es laufen keine Instanzen, die gestoppt würden). | dauerhaft |
| Budget | einmaliges Guthaben (häufig 100 USD) **[veränderlich]** | Free Tier: Always-Free-Kontingente; neue Accounts seit 15.07.2025 mit Credits (bis 200 USD, 6 Monate) statt 12-Monats-Free-Tier **[veränderlich]** |
| IaC | SAM/CloudFormation funktioniert. **CDK-Bootstrap scheitert** (legt IAM-Rollen an). | alle Werkzeuge möglich |
| Deployment | `AllAtOnce`, weil CodeDeploy eine Service-Rolle bräuchte | `AllAtOnce` als Standard, Canary optional (Abschnitt 11.3) |
| CI-Zugang | temporäre Lab-Credentials als GitHub-Secrets, nach jeder Sitzung erneuern | GitHub OIDC → IAM-Rolle, keine langlebigen Keys |
| Lambda-Concurrency | möglicherweise niedrig (neue Accounts teils 10) **[Annahme]** → keine Reserved Concurrency | Standard 1 000 pro Region, neue Accounts anfangs reduziert **[veränderlich]** |
| Budgets / Cost Explorer | ggf. nicht freigeschaltet → Ressource per Condition nur im Account | AWS Budgets aktiv |
| Cognito, Textract | laut Service-Listen der Academy verfügbar, im eigenen Kurs-Lab prüfen **[Annahme]** | verfügbar |

Im SAM-Template steuert der Parameter **`DeploymentTarget`** (`account` | `learnerlab`) über CloudFormation-Conditions, welche Variante entsteht (Abschnitt 10).

---

## 4. Datenmodell (DynamoDB)

### 4.1 Single-Table vs. Multi-Table

| | **Single-Table (gewählt)** | Multi-Table (je Entität eine Tabelle) |
|---|---|---|
| **Pro** | `TransactWriteItems` über Wein, Buchung und EAN-Zeiger ohne tabellenübergreifende Rechte. **Item Collections**: Wein und alle Buchungen kommen mit einem Query. Eine Ressource für PITR, Alarme und IAM. Nur **ein GSI** nötig. | intuitiver für relationales Denken, Tabellen einzeln konfigurierbar |
| **Contra** | Key-Design ist anspruchsvoller (überladene Attribute `PK`/`SK`/`GSI1PK`/`GSI1SK`) und schlecht ad hoc abfragbar | 4–5 Tabellen mit eigenen Alarmen und Backups. Transaktionen über mehrere Tabellen sind zwar möglich, aber es gibt keine Item Collections und mehr Requests pro Bildschirm. |

**Entscheidung:** Single-Table `weinkeller-<stage>`. Die Access Patterns sind vollständig bekannt (4.4) und klein. Die Konsistenz zwischen Wein und Buchung ist die zentrale fachliche Invariante.

### 4.2 Tabellen- und Index-Definition

| Eigenschaft | Wert |
|---|---|
| Tabellenname | `weinkeller-dev` bzw. `weinkeller-prod` |
| Partition Key | `PK` (String) |
| Sort Key | `SK` (String) |
| GSI | `GSI1`: Partition Key `GSI1PK` (String), Sort Key `GSI1SK` (String), Projection `ALL` |
| LSI | keine (würde das 10-GB-Limit pro Item Collection einführen und lässt sich nicht nachträglich anlegen) |
| Billing Mode | `PAY_PER_REQUEST` (On-Demand) |
| On-Demand-Höchstdurchsatz | `MaxReadRequestUnits = 1000`, `MaxWriteRequestUnits = 100` (Kostendeckel gegen Endlosschleifen) |
| Table Class | `STANDARD` |
| Verschlüsselung | SSE mit **AWS owned key** (Standard, kostenlos) |
| PITR | aktiviert, `RecoveryPeriodInDays = 35` |
| Deletion Protection | `true` (prod), `false` (dev) |
| TTL | **deaktiviert** |
| Streams | **deaktiviert** |
| CloudFormation | `DeletionPolicy: Retain`, `UpdateReplacePolicy: Retain` |

### 4.3 Entitäten, Key-Patterns und Attribute

Konventionen:
- IDs sind **ULIDs** (26 Zeichen, Crockford-Base32, zeitlich sortierbar), z. B. `01JF0Q8Z3K4M5N6P7Q8R9S0T1V`. Der **Client** erzeugt sie (Idempotenz, 5.4).
- Geld wird als Ganzzahl in **Cent** gespeichert (`N`), Währung fest `EUR`. Das vermeidet Rundungsfehler von Gleitkommazahlen.
- Zeitstempel sind ISO-8601 in UTC mit Millisekunden (`2026-12-08T18:42:11.123Z`). Fachliche Daten sind ISO-Datumsangaben (`2026-12-08`).
- Typen nach DynamoDB: `S` String, `N` Number, `BOOL`, `L` Liste, `M` Map.

#### Übersicht der Key-Patterns

| Entität | PK | SK | GSI1PK | GSI1SK |
|---|---|---|---|---|
| Wein (aktiv) | `WINE#<wineId>` | `META` | `WINE` | `<nameSort>#<vintage\|0000>#<wineId>` |
| Wein (archiviert) | `WINE#<wineId>` | `META` | `WINE#ARCHIVED` | `<nameSort>#<vintage\|0000>#<wineId>` |
| Wein-Revision | `WINE#<wineId>` | `REV#<version 6-stellig>` | – | – |
| Buchung | `WINE#<wineId>` | `TX#<txId>` | `TX` | `<bookingDate>#<txId>` |
| EAN-Cache | `EAN#<ean>` | `LOOKUP` | – | – |
| EAN-Jahrgangs-Zeiger | `EAN#<ean>` | `VINTAGE#<jahr\|NV>` | – | – |
| Upload/Etikett-Scan | `UPLOAD#<uploadId>` | `META` | – | – |

Eine eigene **Nutzer-Entität** gibt es nicht. Die einzige Identität verwaltet Cognito (`sub`, E-Mail). Eine Kopie in DynamoDB wäre redundant und müsste synchron gehalten werden. Zur Erweiterung auf mehrere Nutzer siehe Abschnitt 15.

Beispiel einer **Item Collection** für einen Wein (ein `Query PK = WINE#01JF0Q8Z…` liefert alles):

| PK | SK | Inhalt |
|---|---|---|
| `WINE#01JF0Q8Z3K4M5N6P7Q8R9S0T1V` | `META` | Stammdaten, `stockQty = 10`, `version = 3` |
| `WINE#01JF0Q8Z3K4M5N6P7Q8R9S0T1V` | `REV#000001` | Stand vor Änderung 1 |
| `WINE#01JF0Q8Z3K4M5N6P7Q8R9S0T1V` | `REV#000002` | Stand vor Änderung 2 |
| `WINE#01JF0Q8Z3K4M5N6P7Q8R9S0T1V` | `TX#01JNB3D5…` | Einkauf 6 × 12,90 € am 2025-03-14 |
| `WINE#01JF0Q8Z3K4M5N6P7Q8R9S0T1V` | `TX#01JF0Q9A…` | Einkauf 6 × 13,50 € am 2026-01-10 |
| `WINE#01JF0Q8Z3K4M5N6P7Q8R9S0T1V` | `TX#01JF7X2M…` | Verkauf 2 × 19,50 € am 2026-12-08 |

Die ULIDs sortieren nach **Erfassungszeit**. Das fachliche Buchungsdatum steht in `bookingDate` und im GSI1SK. FIFO sortiert nach `bookingDate`, dann nach `txId`.

#### Entität Wein (`entityType = "WINE"`)

| Attribut | Typ | Pflicht | Beispiel | Bedeutung |
|---|---|---|---|---|
| `PK` | S | ja | `WINE#01JF0Q8Z3K4M5N6P7Q8R9S0T1V` | |
| `SK` | S | ja | `META` | |
| `GSI1PK` | S | ja | `WINE` | `WINE#ARCHIVED` nach dem Archivieren |
| `GSI1SK` | S | ja | `riesling kabinett trocken#2021#01JF0Q8Z3K4M5N6P7Q8R9S0T1V` | Sortierung nach Name, dann Jahrgang |
| `entityType` | S | ja | `WINE` | |
| `wineId` | S | ja | `01JF0Q8Z3K4M5N6P7Q8R9S0T1V` | ULID |
| `ean` | S | nein | `4260123456788` | fehlt bei Weinen ohne Barcode |
| `vintage` | N | nein | `2021` | fehlt bei `nonVintage = true` |
| `nonVintage` | BOOL | ja | `false` | „ohne Jahrgang“ (NV), z. B. Schaumwein |
| `name` | S | ja | `Riesling Kabinett trocken` | max. 200 Zeichen |
| `nameSort` | S | ja | `riesling kabinett trocken` | klein geschrieben, ASCII-gefaltet (ä→ae), für die Sortierung |
| `producer` | S | nein | `Weingut Sonnenhang` | Weingut oder Hersteller |
| `grapes` | L (S) | nein | `["Riesling"]` | Werte aus einer kontrollierten Liste, mehrere für Cuvées |
| `region` | S | nein | `Mosel` | |
| `country` | S | nein | `DE` | ISO 3166-1 alpha-2 |
| `color` | S | nein | `WHITE` | `RED`, `WHITE`, `ROSE`, `SPARKLING`, `SWEET`, `OTHER` |
| `volumeMl` | N | ja | `750` | Standard 750 |
| `alcoholPct` | N | nein | `11.5` | |
| `source` | S | ja | `OPEN_FOOD_FACTS` | `OPEN_FOOD_FACTS`, `UPCITEMDB`, `OCR`, `MANUAL` |
| `sourceUrl` | S | nein | `https://world.openfoodfacts.org/product/4260123456788` | Quellenangabe (ODbL-Attribution) |
| `imageUrl` | S | nein | `https://images.openfoodfacts.org/images/products/426/012/345/6788/front_de.3.400.jpg` | externes Produktbild, nur angezeigt |
| `photos` | L (M) | nein | `[{"photoId":"01JF8A4D…","s3Key":"photos/01JF0Q8Z…/01JF8A4D….jpg","createdAt":"…"}]` | eigene Etikettfotos |
| `rating` | S | nein | `Falstaff 91, eigene ★★★★` | frei |
| `notes` | S | nein | `Zu Spargel` | max. 2 000 Zeichen |
| `stockQty` | N | ja | `10` | **materialisierter Bestand**, ≥ 0 |
| `purchasedQtyTotal` | N | ja | `12` | Summe aller aktiven Einkäufe |
| `soldQtyTotal` | N | ja | `2` | Summe aller aktiven Verkäufe |
| `withdrawnQtyTotal` | N | ja | `0` | Summe aller aktiven Entnahmen |
| `version` | N | ja | `3` | optimistisches Locking (ETag) |
| `createdAt` | S | ja | `2025-03-14T17:02:45.120Z` | |
| `updatedAt` | S | ja | `2026-12-08T18:42:11.123Z` | |
| `archivedAt` | S | nein | `2027-02-01T09:00:00.000Z` | Soft Delete |
| `requestHash` | S | ja | `sha256:9f2c…` | Hash des Create-Requests (Idempotenzprüfung) |

Größe ca. 1–1,5 KB.

#### Entität Wein-Revision (`entityType = "WINE_REV"`)

| Attribut | Typ | Pflicht | Beispiel | Bedeutung |
|---|---|---|---|---|
| `PK` / `SK` | S | ja | `WINE#01JF0Q8Z…` / `REV#000002` | Versionsnummer, die überschrieben wurde |
| `entityType` | S | ja | `WINE_REV` | |
| `replacedVersion` | N | ja | `2` | |
| `changedAt` | S | ja | `2026-02-11T20:15:00.000Z` | |
| `changedFields` | L (S) | ja | `["region","grapes"]` | |
| `before` | M | ja | `{"region":"Mittelmosel","grapes":["Riesling"]}` | alte Werte **nur** der geänderten Felder |
| `after` | M | ja | `{"region":"Mosel","grapes":["Riesling"]}` | neue Werte |

Damit gilt „nie überschreiben ohne Spur“ auch für Stammdaten. Eine bewusste Änderung durch den Nutzer ist erlaubt, der alte Wert bleibt aber nachvollziehbar.

#### Entität Buchung (`entityType = "TX"`)

| Attribut | Typ | Pflicht | Beispiel | Bedeutung |
|---|---|---|---|---|
| `PK` | S | ja | `WINE#01JF0Q8Z3K4M5N6P7Q8R9S0T1V` | |
| `SK` | S | ja | `TX#01JF7X2M4N6P8R0S2T4V6W8X0Y` | |
| `GSI1PK` | S | ja | `TX` | |
| `GSI1SK` | S | ja | `2026-12-08#01JF7X2M4N6P8R0S2T4V6W8X0Y` | Zeitraumabfragen über alle Weine |
| `entityType` | S | ja | `TX` | |
| `txId` | S | ja | `01JF7X2M4N6P8R0S2T4V6W8X0Y` | = Idempotency-Key des Clients |
| `wineId` | S | ja | `01JF0Q8Z3K4M5N6P7Q8R9S0T1V` | |
| `type` | S | ja | `SALE` | `PURCHASE` (Einkauf), `SALE` (Verkauf), `WITHDRAWAL` (Entnahme ohne Erlös: Eigenverbrauch, Geschenk, Bruch) |
| `quantity` | N | ja | `2` | 1–1 000 |
| `unitPriceCents` | N | bei PURCHASE/SALE | `1950` | Preis je Flasche. Fehlt bei WITHDRAWAL. |
| `currency` | S | ja | `EUR` | |
| `bookingDate` | S | ja | `2026-12-08` | Standard: heute (Europe/Berlin), editierbar, nicht in der Zukunft |
| `counterparty` | S | nein | `Kleinanzeigen` | Händler oder Käufer, max. 200 Zeichen |
| `note` | S | nein | `Probierpaket` | max. 1 000 Zeichen |
| `status` | S | ja | `ACTIVE` | `ACTIVE` oder `VOIDED` |
| `voidedAt` | S | nein | `2026-12-09T08:00:00.000Z` | |
| `voidReason` | S | nein | `Tippfehler Preis` | |
| `supersedes` | S | nein | `01JF7X2M…` | bei einer Korrekturbuchung: die ersetzte Buchung |
| `supersededBy` | S | nein | `01JF9C2E…` | an der stornierten Buchung |
| `createdAt` | S | ja | `2026-12-08T18:42:11.123Z` | |
| `requestHash` | S | ja | `sha256:41ab…` | Idempotenzprüfung |

Größe ca. 0,4 KB. **Buchungen werden nie gelöscht und fachlich nie überschrieben.** Erlaubt sind nur die Statusfelder (`status`, `voidedAt`, `voidReason`, `supersededBy`), und zwar einmalig.

#### Entität EAN-Cache (`entityType = "EAN_LOOKUP"`)

| Attribut | Typ | Pflicht | Beispiel | Bedeutung |
|---|---|---|---|---|
| `PK` / `SK` | S | ja | `EAN#4260123456788` / `LOOKUP` | |
| `ean` | S | ja | `4260123456788` | normalisiert auf 13 Stellen |
| `status` | S | ja | `FOUND` | `FOUND` oder `NOT_FOUND`. Fehler werden **nicht** gecacht. |
| `fetchedAt` | S | ja | `2026-12-08T18:40:02.551Z` | |
| `refreshAfter` | S | ja | `2027-06-06T18:40:02.551Z` | FOUND + 180 Tage, NOT_FOUND + 7 Tage. **Kein TTL**, nur Anwendungslogik. |
| `sourceUsed` | S | nein | `OPEN_FOOD_FACTS` | |
| `sourceUrl` | S | nein | `https://world.openfoodfacts.org/product/4260123456788` | |
| `attribution` | S | nein | `Daten: Open Food Facts, ODbL 1.0` | |
| `suggestion` | M | nein | `{"name":"Riesling Kabinett trocken 2021","producer":"Weingut Sonnenhang","grapes":["Riesling"],"region":"Mosel","country":"DE","color":"WHITE","vintage":2021,"vintageCandidates":[2021],"vintageCertain":true,"volumeMl":750,"alcoholPct":11.5,"imageUrl":"…"}` | normalisierter Vorschlag |
| `sourceAttempts` | L (M) | ja | `[{"source":"OPEN_FOOD_FACTS","result":"FOUND","httpStatus":200,"latencyMs":412}]` | Nachvollziehbarkeit |
| `raw` | M | nein | `{"product_name":"…","brands":"…","categories_tags":["en:wines","en:white-wines"]}` | gekürzte Rohdaten, max. 8 KB |

Der Cache ist **abgeleitete, reproduzierbare Fremddaten und keine Nutzerdaten**. Er darf beim Refresh überschrieben werden. Anforderung 5 bleibt trotzdem erfüllt: Ein Wein **kopiert** den Vorschlag beim Anlegen in seine eigenen Attribute. Ein späterer Cache-Refresh ändert deshalb nie Nutzerdaten.

#### Entität EAN-Jahrgangs-Zeiger (`entityType = "EAN_VINTAGE"`)

| Attribut | Typ | Pflicht | Beispiel | Bedeutung |
|---|---|---|---|---|
| `PK` / `SK` | S | ja | `EAN#4260123456788` / `VINTAGE#2021` | `VINTAGE#NV` für „ohne Jahrgang“ |
| `wineId` | S | ja | `01JF0Q8Z3K4M5N6P7Q8R9S0T1V` | |
| `createdAt` | S | ja | `2025-03-14T17:02:45.120Z` | |

Zweck: (1) **Eindeutigkeit von EAN + Jahrgang** erzwingen. Das geht mit einem GSI nicht, wohl aber mit `attribute_not_exists(PK)` in derselben Transaktion wie das Wein-Item. (2) Beim Scan liefert **ein** Query auf `PK = EAN#…` den Cache-Eintrag und alle eigenen Jahrgänge zugleich. Ein zweiter GSI für die EAN entfällt damit.

#### Entität Upload / Etikett-Scan (`entityType = "UPLOAD"`)

| Attribut | Typ | Pflicht | Beispiel | Bedeutung |
|---|---|---|---|---|
| `PK` / `SK` | S | ja | `UPLOAD#01JF8A3C5E7G9J1K3M5N7P9Q1R` / `META` | |
| `uploadId` | S | ja | `01JF8A3C5E7G9J1K3M5N7P9Q1R` | |
| `s3Key` | S | ja | `uploads/01JF8A3C5E7G9J1K3M5N7P9Q1R.jpg` | |
| `contentType` | S | ja | `image/jpeg` | nur `image/jpeg` erlaubt |
| `status` | S | ja | `DONE` | `PENDING_UPLOAD`, `PROCESSING`, `DONE`, `FAILED`, `OCR_DISABLED` |
| `createdAt` / `updatedAt` | S | ja | `2026-12-08T18:45:00.000Z` | |
| `ocr` | M | nein | `{"engine":"textract:DetectDocumentText","lineCount":14,"lines":["WEINGUT SONNENHANG","2021","Riesling Kabinett trocken","Mosel"],"vintageCandidates":[2021],"nameCandidate":"Riesling Kabinett trocken","producerCandidate":"WEINGUT SONNENHANG","avgConfidence":97.4}` | max. 100 Zeilen |
| `error` | S | nein | `UNSUPPORTED_DOCUMENT` | |
| `attachedToWineId` | S | nein | `01JF0Q8Z3K4M5N6P7Q8R9S0T1V` | gesetzt, sobald das Foto übernommen wurde |
| `photoId` | S | nein | `01JF8A4D6F8H0K2M4N6P8R0S2T` | |

Upload-Items bleiben bestehen (wenige KB, ca. 100 pro Jahr). So bleibt die OCR-Historie nachvollziehbar und es braucht keinen TTL.

### 4.4 Access Patterns

| # | Access Pattern | Operation | Key-Bedingung | Index |
|---|---|---|---|---|
| AP1 | Wein per ID laden | `GetItem` | `PK = WINE#<id>`, `SK = META` | Tabelle |
| AP2 | Wein mit allen Buchungen und Revisionen | `Query` | `PK = WINE#<id>` | Tabelle |
| AP3 | Buchungen eines Weins | `Query` | `PK = WINE#<id> AND begins_with(SK, "TX#")` | Tabelle |
| AP4 | Revisionen eines Weins | `Query` | `PK = WINE#<id> AND begins_with(SK, "REV#")` | Tabelle |
| AP5 | Alle aktiven Weine, nach Name sortiert | `Query` | `GSI1PK = WINE` | GSI1 |
| AP6 | Weine filtern nach Rebsorte, Region, Jahrgang, Farbe, Erzeuger, „auf Lager“ | `Query` + `FilterExpression` | `GSI1PK = WINE`, Filter z. B. `contains(grapes, :g) AND region = :r AND vintage = :v AND stockQty > :zero` | GSI1 |
| AP7 | Archivierte Weine | `Query` | `GSI1PK = WINE#ARCHIVED` | GSI1 |
| AP8 | Scan: Cache und eigene Jahrgänge zu einer EAN | `Query` | `PK = EAN#<ean>` (liefert `LOOKUP` und alle `VINTAGE#…`) | Tabelle |
| AP9 | Weine zu den Jahrgangs-Zeigern laden | `BatchGetItem` | `PK = WINE#<id>, SK = META` je Zeiger | Tabelle |
| AP10 | Wein anlegen (+ Zeiger + Erstkauf) | `TransactWriteItems` | Put WINE, Put EAN-Zeiger (`attribute_not_exists`), Put TX | Tabelle |
| AP11 | Ein-/Verkauf/Entnahme buchen | `TransactWriteItems` | Put TX (`attribute_not_exists`), Update WINE META (`stockQty >= :q` bei Abgang) | Tabelle |
| AP12 | Storno / Korrektur | `TransactWriteItems` | Update alte TX (`status = ACTIVE`), [Put neue TX], Update META (Delta, Bedingung ≥ 0) | Tabelle |
| AP13 | Stammdaten ändern | `TransactWriteItems` | Put REV, Update META (`version = :expected`), [Delete alter Zeiger, Put neuer Zeiger] | Tabelle |
| AP14 | Buchungen aller Weine im Zeitraum | `Query` | `GSI1PK = TX AND GSI1SK BETWEEN "2026-01-01" AND "2026-12-31#~"` | GSI1 |
| AP15 | Alle Buchungen (Bericht, Export) | `Query` (paginiert) | `GSI1PK = TX` | GSI1 |
| AP16 | Upload-Status abfragen | `GetItem` | `PK = UPLOAD#<id>`, `SK = META` | Tabelle |
| AP17 | OCR-Ergebnis speichern | `UpdateItem` | `PK = UPLOAD#<id>`, Bedingung `status <> DONE` | Tabelle |
| AP18 | EAN-Cache schreiben | `PutItem` | `PK = EAN#<ean>`, `SK = LOOKUP` | Tabelle |

**Kein Access Pattern braucht einen `Scan`.**

**Ein GSI für zwei Zwecke** (Index Overloading): `GSI1PK = WINE` für die Weinliste, `GSI1PK = TX` für Zeitreihen. Weitere GSIs je Filterattribut (Rebsorte, Region, Jahrgang) wurden **verworfen**. Bei ca. 300 Weinen à 1,5 KB liest ein Query ca. 450 KB, also eine Seite und ca. 56 RRU (eventually consistent). Filter-Expressions sparen zwar keine Read Units, die Datenmenge ist aber so klein, dass jeder zusätzliche GSI mehr Schreibkosten und Komplexität brächte als er spart.

**Konstanter Partition Key im GSI (`WINE`, `TX`)** ist bei großen Datenmengen ein Anti-Pattern: Er erzeugt eine Hot Partition mit max. 1 000 WCU bzw. 3 000 RCU pro Partition. Hier ist er bewusst gewählt, denn selbst nach 20 Jahren entstehen höchstens einige tausend Items. Der Skalierungspfad wäre Write Sharding über das Jahr (`TX#2026`) und ist in Abschnitt 15 dokumentiert.

### 4.5 Berechnung des aktuellen Bestands

| Variante | Funktionsweise | Pro | Contra |
|---|---|---|---|
| On-the-fly aus Buchungen | Bestand = Σ Einkäufe − Σ Verkäufe − Σ Entnahmen bei jedem Lesen | eine einzige Wahrheit (Event-Log), nichts zu synchronisieren | Die Prüfung „Bestand ≥ Verkaufsmenge“ braucht Lesen und dann Schreiben. Das ist eine **Race Condition**, außer man sperrt optimistisch. Jede Listenansicht muss alle Buchungen lesen. |
| **Materialisierter Zähler, transaktional (gewählt)** | `stockQty` am Wein-Item, in **derselben** `TransactWriteItems` wie die Buchung geändert, mit Bedingung `stockQty >= :qty` | **atomar und stark konsistent**, die Invariante „nie negativ“ setzt die Datenbank durch, Listen lesen nur META-Items | Redundanz: Zähler und Event-Log müssen übereinstimmen. Transaktionen kosten doppelte WCU (irrelevant). |
| Zähler per DynamoDB Streams + Lambda | Buchung schreiben, ein Stream-Consumer aktualisiert den Zähler | entkoppelt | **eventual consistent**: Ein negativer Bestand lässt sich nicht synchron verhindern. Zusätzliche Lambda, Retries, Reihenfolgeprobleme. |

**Entscheidung:** Materialisierter Zähler über `TransactWriteItems`. Dieses Muster heißt **Event-Log + materialisierte Sicht** (Event Sourcing light):
- Die Buchungen sind die Quelle der Wahrheit.
- `stockQty`, `purchasedQtyTotal`, `soldQtyTotal` und `withdrawnQtyTotal` sind eine Projektion, die atomar mitgeführt wird.
- Der FIFO-Bestandswert und der realisierte Gewinn werden **nicht** materialisiert, sondern beim Lesen in `reports` aus dem Log berechnet (4.6). So lassen sich die Bewertungsregeln ändern, ohne Daten zu migrieren.
- Die Funktion `reports` prüft bei jedem Bericht, ob `stockQty` gleich der Summe aus dem Log ist. Bei Abweichung schreibt sie die Metrik `StockMismatch` und einen `ERROR`-Log (Selbstkontrolle der Projektion).

### 4.6 Bewertungslogik (FIFO), Beispiel

Buchungen für den Wein `01JF0Q8Z…`:

| Datum | Typ | Menge | Preis/Fl. |
|---|---|---|---|
| 2025-03-14 | PURCHASE | 6 | 12,90 € |
| 2026-01-10 | PURCHASE | 6 | 13,50 € |
| 2026-12-08 | SALE | 2 | 19,50 € |

Daraus ergibt sich:
- Bestand 10.
- FIFO-Einstand der verkauften Flaschen: 2 × 12,90 € = 25,80 €.
- Erlös 39,00 €, also **realisierter Gewinn 13,20 €**.
- **Restbestandswert** zum Einkaufspreis: 4 × 12,90 € + 6 × 13,50 € = **132,60 €**.

Regeln:
- `WITHDRAWAL` verbraucht FIFO-Lose ohne Erlös. Der Warenwert wird als „Eigenverbrauch“ separat ausgewiesen.
- Ein Verkauf eines Loses ohne bekannten Einkaufspreis zählt nicht in den Gewinn und erhöht `unknownCostSales`.
- Stornierte Buchungen (`VOIDED`) werden ignoriert.

### 4.7 Capacity Mode, PITR, Verschlüsselung

**Capacity Mode:**

| | **On-Demand (gewählt)** | Provisioned (z. B. 5 RCU / 5 WCU) |
|---|---|---|
| Kosten bei ca. 1 500 Requests/Monat | ca. 0,003 USD (0,125 USD/Mio. RRU, 0,625 USD/Mio. WRU, us-east-1) **[veränderlich]** | 0 USD, solange innerhalb der Always-Free-Grenze von 25 RCU und 25 WCU **[veränderlich]**, sonst ca. 3 USD/Monat für 5/5 |
| Skalierung | sofort, ohne Planung | Throttling bei Spitzen, z. B. beim Bericht (eine Query mit ca. 128 RRU in einer Sekunde) |
| Scale-to-Zero | **ja** (Zahlung pro Request) | nein (Zahlung pro Stunde Kapazität) |

**Entscheidung On-Demand:** Das passt zur NFR „Skaliert auf null“, verhindert Throttling bei Berichtsspitzen und liegt kostenmäßig im Bereich von Zehntel-Cent. Der Höchstdurchsatz (`MaxReadRequestUnits`/`MaxWriteRequestUnits`) begrenzt die Kosten bei einem Programmierfehler.

**PITR:** aktiviert, 35 Tage. Wiederherstellung auf jede Sekunde innerhalb des Fensters (Abschnitt 13). Die Kosten richten sich nach der Tabellengröße und betragen bei ca. 2 MB weniger als 0,001 USD/Monat **[veränderlich]**.

**Verschlüsselung at rest:**

| Schlüsselart | Kosten | Kontrolle | Entscheidung |
|---|---|---|---|
| **AWS owned key** | 0 | keine Key Policy, keine CloudTrail-Sicht | **gewählt** |
| AWS managed key (`aws/dynamodb`) | KMS-Requests, sehr gering | CloudTrail-Sicht | verworfen: kein Mehrwert für eine Person |
| Customer managed key (CMK) | 1 USD/Monat + Requests **[veränderlich]** | Key Policy, Rotation, Crypto-Shredding, BYOK | verworfen: Kosten, Overengineering |

### 4.8 „Nichts automatisch löschen“: Umsetzung

1. **Kein TTL** auf der Tabelle. Auch technische Items (Uploads, Zeiger) laufen nicht automatisch ab.
2. **Buchungen sind unveränderlich.** Korrekturen sind entweder ein **Storno** (`status = VOIDED` plus Begründung, Bestand wird zurückgerechnet) oder eine **Korrekturbuchung** (Storno + neue Buchung mit `supersedes`, atomar). Das entspricht dem Grundsatz ordnungsgemäßer Buchführung „Storno statt Radieren“.
3. **Soft Delete für Weine:** `DELETE /v1/wines/{id}` setzt `archivedAt` und `GSI1PK = WINE#ARCHIVED`. Das Item, alle Buchungen und die EAN-Zeiger bleiben erhalten. `POST /v1/wines/{id}/restore` macht das rückgängig. Archivieren ist nur bei `stockQty = 0` erlaubt. Ein Wein mit Bestand verschwindet nicht versehentlich.
4. **Stammdatenänderungen** erzeugen ein `REV#`-Item mit den alten Werten.
5. **IAM erzwingt es** im regulären Account: Keine Funktion hat `dynamodb:DeleteItem` auf `WINE#*`-Items. Nur `wines` darf `DeleteItem` auf `EAN#*`-Zeiger, und das nur beim Ändern von EAN oder Jahrgang (Condition `dynamodb:LeadingKeys`, Abschnitt 9.2). Ein Programmierfehler kann also keine Bestandsdaten löschen.
6. **Physisches Löschen** gibt es in der API bewusst nicht. Bei echtem Bedarf geht es nur über ein dokumentiertes Admin-Skript (`backend/scripts/purge_wine.py`) mit Bestätigung. Das ist Faktor XII, eine bewusste Nutzeraktion.
7. **Zusätzliche Sicherung** gegen Bedien- und Programmierfehler: PITR (35 Tage), S3-Versionierung für Fotos, `DeletionPolicy: Retain` und Deletion Protection für Tabelle und Bucket.

---

## 5. API-Design

### 5.1 Grundregeln

| Thema | Festlegung |
|---|---|
| Basis-URL | `https://<apiId>.execute-api.eu-central-1.amazonaws.com`. Die `apiId` vergibt AWS, sie steht im Stack-Output `ApiUrl`. Beispiel: `https://k7x2m9q4ab.execute-api.eu-central-1.amazonaws.com` |
| Stage | `$default` mit Auto-Deploy. Die Umgebung (dev/prod) ist ein **eigener Stack** und keine Stage. |
| Versionierung | im Pfad: `/v1/…` |
| Formate | `application/json; charset=utf-8`. Fehler als `application/problem+json` (RFC 9457). Exporte als `text/csv`. |
| Namenskonvention | JSON in camelCase, Geld in Cent (`…Cents`), Datum ISO-8601 |
| Auth | `Authorization: Bearer <Cognito Access Token>` auf **allen** Routen (Default-Authorizer) |
| Payload-Format | HTTP API → Lambda, Payload Format Version **2.0** |
| Pflicht-Header beim Anlegen | `Idempotency-Key: <ULID>` bei allen `POST`, die eine Ressource erzeugen |
| Pflicht-Header beim Ändern | `If-Match: "<version>"` bei `PATCH`, `DELETE` (Wein) und `restore` |
| Korrelation | Antwort-Header `apigw-requestid`. Derselbe Wert steht als `requestId` in Fehlerantworten und Logs. |

### 5.2 Endpunktübersicht

| # | Methode | Pfad | Beschreibung | Request-Body | Response | Statuscodes | Lambda |
|---|---|---|---|---|---|---|---|
| E1 | GET | `/v1/lookup/{ean}` | EAN recherchieren, eigene Jahrgänge zeigen. Query: `refresh=true` umgeht den Cache. | – | Lookup-Ergebnis | 200, 400, 401, 429, 500 | `lookup` |
| E2 | GET | `/v1/wines` | Weinliste mit Filtern und Facetten. Query: `grape`, `region`, `vintage`, `color`, `producer`, `inStock`, `archived`, `limit`, `nextToken` | – | Liste + Facetten | 200, 400, 401 | `wines` |
| E3 | POST | `/v1/wines` | Wein anlegen, optional mit Erstkauf | Wein (+ `initialPurchase`) | Wein | 201, 200 (Replay), 400, 401, 409 | `wines` |
| E4 | GET | `/v1/wines/{wineId}` | Wein mit Kennzahlen. Query: `include=transactions,revisions` | – | Wein-Detail | 200, 401, 404 | `wines` |
| E5 | PATCH | `/v1/wines/{wineId}` | Stammdaten ändern (erzeugt eine Revision) | geänderte Felder | Wein | 200, 400, 401, 404, 409, 412, 428 | `wines` |
| E6 | DELETE | `/v1/wines/{wineId}` | Wein archivieren (Soft Delete) | – | Wein | 200, 401, 404, 409, 412, 428 | `wines` |
| E7 | POST | `/v1/wines/{wineId}/restore` | Archivierung aufheben | – | Wein | 200, 401, 404, 409, 412, 428 | `wines` |
| E8 | GET | `/v1/wines/{wineId}/transactions` | Buchungen eines Weins. Query: `includeVoided`, `limit`, `nextToken` | – | Liste | 200, 400, 401, 404 | `wines` |
| E9 | POST | `/v1/wines/{wineId}/transactions` | Einkauf, Verkauf oder Entnahme buchen | Buchung | Buchung + Bestand | 201, 200 (Replay), 400, 401, 404, 409 | `wines` |
| E10 | POST | `/v1/wines/{wineId}/transactions/{txId}/void` | Buchung stornieren | Begründung | Buchung + Bestand | 200, 400, 401, 404, 409 | `wines` |
| E11 | POST | `/v1/wines/{wineId}/transactions/{txId}/correct` | Korrekturbuchung (Storno + neu, atomar) | Begründung + neue Buchung | beide Buchungen + Bestand | 201, 200 (Replay), 400, 401, 404, 409 | `wines` |
| E12 | GET | `/v1/transactions` | Buchungen aller Weine. Query: `from`, `to`, `type`, `limit`, `nextToken` | – | Liste | 200, 400, 401 | `wines` |
| E13 | GET | `/v1/reports/summary` | Bestand, FIFO-Wert, Gewinn. Query: Filter wie E2, `groupBy` (`grape`, `region`, `vintage`, `color`) | – | Bericht | 200, 400, 401 | `reports` |
| E14 | GET | `/v1/exports/inventory.csv` | Bestand als CSV. Query: `format=excel-de` (Standard) oder `rfc4180` | – | CSV-Datei | 200, 400, 401 | `reports` |
| E15 | GET | `/v1/exports/transactions.csv` | Buchungen als CSV. Query: `format`, `from`, `to` | – | CSV-Datei | 200, 400, 401 | `reports` |
| E16 | POST | `/v1/uploads` | Upload eines Etikettfotos vorbereiten (Presigned POST) | Typ, Größe | Upload-Formular | 201, 200 (Replay), 400, 401 | `media` |
| E17 | GET | `/v1/uploads/{uploadId}` | Upload- und OCR-Status | – | Status + OCR | 200, 401, 404 | `media` |
| E18 | POST | `/v1/wines/{wineId}/photos` | Hochgeladenes Foto dem Wein zuordnen | `uploadId` | Foto | 201, 200 (Replay), 400, 401, 404, 409 | `media` |
| E19 | DELETE | `/v1/wines/{wineId}/photos/{photoId}` | Foto ausblenden (Objekt bleibt in S3) | – | Foto | 200, 401, 404 | `media` |

**Statuscodes im Überblick:**

| Code | Wann |
|---|---|
| 200 | OK, auch bei Idempotenz-Replay |
| 201 | angelegt, mit `Location`-Header |
| 400 | Validierungsfehler |
| 401 | Token fehlt, ist abgelaufen oder ungültig (antwortet das API Gateway, vor der Lambda) |
| 404 | Ressource nicht vorhanden |
| 409 | fachlicher Konflikt: Bestand zu klein, schon storniert, EAN+Jahrgang existiert, Idempotency-Key mit anderem Inhalt wiederverwendet |
| 412 | `If-Match` passt nicht zur aktuellen Version |
| 413 | Body > 16 KB |
| 415 | Content-Type ist nicht JSON |
| 428 | `If-Match` fehlt |
| 429 | Throttling durch das API Gateway |
| 500 | unerwarteter Fehler |
| 503 | DynamoDB-Throttling nach den SDK-Retries, mit `Retry-After: 2` |

### 5.3 Beispiele je Endpunkt

Alle Requests tragen `Authorization: Bearer eyJraWQiOi…` (gekürzt). IDs und Werte sind über die Beispiele hinweg konsistent.

**E1: `GET /v1/lookup/4260123456788`**

Response `200` (Cache-Miss, Treffer bei Open Food Facts, Jahrgang 2021 ist schon im Bestand):
```json
{
  "ean": "4260123456788",
  "lookup": {
    "status": "FOUND",
    "cache": "MISS",
    "source": "OPEN_FOOD_FACTS",
    "fetchedAt": "2026-12-08T18:40:02.551Z",
    "sourceUrl": "https://world.openfoodfacts.org/product/4260123456788",
    "attribution": "Daten: Open Food Facts, ODbL 1.0"
  },
  "suggestion": {
    "name": "Riesling Kabinett trocken",
    "producer": "Weingut Sonnenhang",
    "grapes": ["Riesling"],
    "region": "Mosel",
    "country": "DE",
    "color": "WHITE",
    "vintage": 2021,
    "vintageCandidates": [2021],
    "vintageCertain": true,
    "volumeMl": 750,
    "alcoholPct": 11.5,
    "imageUrl": "https://images.openfoodfacts.org/images/products/426/012/345/6788/front_de.3.400.jpg"
  },
  "ownedVintages": [
    { "wineId": "01JF0Q8Z3K4M5N6P7Q8R9S0T1V", "vintage": 2021, "nonVintage": false, "stockQty": 12, "archived": false }
  ]
}
```
Weitere `lookup.status`-Werte:
- `NOT_FOUND`: `suggestion` ist `null`.
- `SOURCE_UNAVAILABLE`: alle Quellen gestört, `suggestion` ist `null` oder kommt aus einem veralteten Cache (`cache = "STALE"`).

`cache` kann `HIT`, `MISS`, `STALE` oder `REFRESHED` sein. Ist `vintageCertain = false`, erzwingt die App die manuelle Jahrgangseingabe.

**E2: `GET /v1/wines?grape=Riesling&inStock=true&limit=50`**
```json
{
  "items": [
    {
      "wineId": "01JF0Q8Z3K4M5N6P7Q8R9S0T1V", "ean": "4260123456788", "name": "Riesling Kabinett trocken",
      "producer": "Weingut Sonnenhang", "vintage": 2021, "nonVintage": false, "grapes": ["Riesling"],
      "region": "Mosel", "country": "DE", "color": "WHITE", "stockQty": 10, "version": 3,
      "thumbnailUrl": null, "imageUrl": "https://images.openfoodfacts.org/images/products/426/012/345/6788/front_de.3.400.jpg"
    }
  ],
  "facets": {
    "grapes": { "Riesling": 14 },
    "regions": { "Mosel": 8, "Rheingau": 4, "Pfalz": 2 },
    "vintages": { "2019": 3, "2021": 6, "2022": 5 },
    "colors": { "WHITE": 13, "SWEET": 1 }
  },
  "count": 14,
  "nextToken": null
}
```
Die Facetten berücksichtigen die jeweils **anderen** aktiven Filter. Die App bietet nur Werte an, die etwas finden (wie die heutige App).

**E3: `POST /v1/wines`**, Header `Idempotency-Key: 01JF0Q8Z3K4M5N6P7Q8R9S0T1V`
```json
{
  "ean": "4260123456788",
  "vintage": 2021,
  "nonVintage": false,
  "name": "Riesling Kabinett trocken",
  "producer": "Weingut Sonnenhang",
  "grapes": ["Riesling"],
  "region": "Mosel",
  "country": "DE",
  "color": "WHITE",
  "volumeMl": 750,
  "alcoholPct": 11.5,
  "source": "OPEN_FOOD_FACTS",
  "sourceUrl": "https://world.openfoodfacts.org/product/4260123456788",
  "imageUrl": "https://images.openfoodfacts.org/images/products/426/012/345/6788/front_de.3.400.jpg",
  "initialPurchase": {
    "txId": "01JNB3D5F7H9K1M3N5P7R9S1T3",
    "quantity": 6,
    "unitPriceCents": 1290,
    "bookingDate": "2025-03-14",
    "counterparty": "Weinhandlung am Dom"
  }
}
```
Response `201`, Header `Location: /v1/wines/01JF0Q8Z3K4M5N6P7Q8R9S0T1V`, `ETag: "1"`:
```json
{
  "wineId": "01JF0Q8Z3K4M5N6P7Q8R9S0T1V", "ean": "4260123456788", "vintage": 2021, "nonVintage": false,
  "name": "Riesling Kabinett trocken", "producer": "Weingut Sonnenhang", "grapes": ["Riesling"],
  "region": "Mosel", "country": "DE", "color": "WHITE", "volumeMl": 750, "alcoholPct": 11.5,
  "source": "OPEN_FOOD_FACTS", "stockQty": 6, "version": 1,
  "createdAt": "2025-03-14T17:02:45.120Z", "updatedAt": "2025-03-14T17:02:45.120Z",
  "initialTransaction": {
    "txId": "01JNB3D5F7H9K1M3N5P7R9S1T3", "type": "PURCHASE", "quantity": 6,
    "unitPriceCents": 1290, "bookingDate": "2025-03-14", "status": "ACTIVE"
  }
}
```
Response `409`, wenn EAN 4260123456788 mit Jahrgang 2021 schon existiert:
```json
{
  "type": "urn:weinkeller:problem:wine-already-exists",
  "title": "Wein existiert bereits",
  "status": 409,
  "detail": "Für EAN 4260123456788 und Jahrgang 2021 gibt es bereits einen Wein.",
  "code": "WINE_ALREADY_EXISTS",
  "existingWineId": "01JF0Q8Z3K4M5N6P7Q8R9S0T1V",
  "requestId": "Xk3pYgYlFiAEMvQ="
}
```

**E4: `GET /v1/wines/01JF0Q8Z3K4M5N6P7Q8R9S0T1V?include=transactions`**, Response `200`, `ETag: "3"`:
```json
{
  "wineId": "01JF0Q8Z3K4M5N6P7Q8R9S0T1V", "ean": "4260123456788", "vintage": 2021, "nonVintage": false,
  "name": "Riesling Kabinett trocken", "producer": "Weingut Sonnenhang", "grapes": ["Riesling"],
  "region": "Mosel", "country": "DE", "color": "WHITE", "volumeMl": 750, "alcoholPct": 11.5,
  "rating": "Falstaff 91", "notes": "Zu Spargel", "version": 3, "archived": false,
  "stats": {
    "stockQty": 10, "purchasedQty": 12, "soldQty": 2, "withdrawnQty": 0,
    "avgPurchasePriceCents": 1320, "fifoStockValueCents": 13260,
    "revenueCents": 3900, "realizedProfitCents": 1320, "unknownCostSales": 0
  },
  "photos": [
    {
      "photoId": "01JF8A4D6F8H0K2M4N6P8R0S2T",
      "url": "https://weinkeller-prod-media-123456789012-eu-central-1.s3.eu-central-1.amazonaws.com/photos/01JF0Q8Z3K4M5N6P7Q8R9S0T1V/01JF8A4D6F8H0K2M4N6P8R0S2T.jpg?X-Amz-Algorithm=AWS4-HMAC-SHA256&X-Amz-Expires=900&X-Amz-Signature=…",
      "urlExpiresAt": "2026-12-08T19:05:00Z"
    }
  ],
  "transactions": [
    { "txId": "01JNB3D5F7H9K1M3N5P7R9S1T3", "type": "PURCHASE", "quantity": 6, "unitPriceCents": 1290, "bookingDate": "2025-03-14", "status": "ACTIVE" },
    { "txId": "01JF0Q9A1B2C3D4E5F6G7H8J9K", "type": "PURCHASE", "quantity": 6, "unitPriceCents": 1350, "bookingDate": "2026-01-10", "status": "ACTIVE" },
    { "txId": "01JF7X2M4N6P8R0S2T4V6W8X0Y", "type": "SALE", "quantity": 2, "unitPriceCents": 1950, "bookingDate": "2026-12-08", "status": "ACTIVE", "counterparty": "Kleinanzeigen" }
  ]
}
```

**E5: `PATCH /v1/wines/01JF0Q8Z3K4M5N6P7Q8R9S0T1V`**, Header `If-Match: "3"`
```json
{ "region": "Mosel", "notes": "Zu Spargel und Forelle" }
```
Response `200`, `ETag: "4"`: vollständiger Wein wie E4 (ohne `transactions`) mit `"version": 4`. Im Hintergrund entsteht `REV#000003` mit `before`/`after`.
Response `412`:
```json
{ "type": "urn:weinkeller:problem:version-conflict", "title": "Version veraltet", "status": 412,
  "detail": "Der Wein wurde inzwischen geändert.", "code": "VERSION_CONFLICT", "currentVersion": 4, "requestId": "Xk3qAhGTFiAEJbw=" }
```

**E6: `DELETE /v1/wines/01JE5B7D9F1H3K5M7N9P1R3S5T`**, Header `If-Match: "2"`
Response `200`:
```json
{ "wineId": "01JE5B7D9F1H3K5M7N9P1R3S5T", "archived": true, "archivedAt": "2026-12-08T19:10:00.000Z", "stockQty": 0, "version": 3 }
```
Response `409` bei Restbestand:
```json
{ "type": "urn:weinkeller:problem:stock-not-zero", "title": "Bestand nicht null", "status": 409,
  "detail": "Nur Weine ohne Bestand können archiviert werden (aktuell 3 Flaschen).", "code": "STOCK_NOT_ZERO", "stockQty": 3, "requestId": "Xk3qLjGqFiAEJ4A=" }
```

**E7: `POST /v1/wines/01JE5B7D9F1H3K5M7N9P1R3S5T/restore`**, Header `If-Match: "3"`, ohne Body
Response `200`:
```json
{ "wineId": "01JE5B7D9F1H3K5M7N9P1R3S5T", "archived": false, "archivedAt": null, "stockQty": 0, "version": 4 }
```

**E8: `GET /v1/wines/01JF0Q8Z3K4M5N6P7Q8R9S0T1V/transactions?includeVoided=true&limit=2`**
```json
{
  "items": [
    { "txId": "01JNB3D5F7H9K1M3N5P7R9S1T3", "type": "PURCHASE", "quantity": 6, "unitPriceCents": 1290, "bookingDate": "2025-03-14", "status": "ACTIVE", "createdAt": "2025-03-14T17:02:45.120Z" },
    { "txId": "01JF0Q9A1B2C3D4E5F6G7H8J9K", "type": "PURCHASE", "quantity": 6, "unitPriceCents": 1350, "bookingDate": "2026-01-10", "status": "ACTIVE", "createdAt": "2026-01-10T15:21:07.004Z" }
  ],
  "nextToken": "eyJQSyI6IldJTkUjMDFKRjBROFozSzRNNU42UDdROFI5UzBUMVYiLCJTSyI6IlRYIzAxSkYwUTlBMUIyQzNENEU1RjZHN0g4SjlLIn0"
}
```

**E9: `POST /v1/wines/01JF0Q8Z3K4M5N6P7Q8R9S0T1V/transactions`**, Header `Idempotency-Key: 01JF7X2M4N6P8R0S2T4V6W8X0Y`
```json
{ "type": "SALE", "quantity": 2, "unitPriceCents": 1950, "bookingDate": "2026-12-08", "counterparty": "Kleinanzeigen" }
```
Response `201`, `Location: /v1/wines/01JF0Q8Z3K4M5N6P7Q8R9S0T1V/transactions/01JF7X2M4N6P8R0S2T4V6W8X0Y`:
```json
{
  "transaction": { "txId": "01JF7X2M4N6P8R0S2T4V6W8X0Y", "wineId": "01JF0Q8Z3K4M5N6P7Q8R9S0T1V", "type": "SALE",
    "quantity": 2, "unitPriceCents": 1950, "currency": "EUR", "bookingDate": "2026-12-08",
    "counterparty": "Kleinanzeigen", "status": "ACTIVE", "createdAt": "2026-12-08T18:42:11.123Z" },
  "wine": { "wineId": "01JF0Q8Z3K4M5N6P7Q8R9S0T1V", "stockQty": 10 }
}
```
Wiederholt die App denselben Request, z. B. nach einem Funkloch, kommt dieselbe Antwort mit `200` und Header `Idempotent-Replayed: true`.
Response `409` bei zu wenig Bestand (z. B. Verkauf von 15 Flaschen):
```json
{ "type": "urn:weinkeller:problem:insufficient-stock", "title": "Bestand reicht nicht", "status": 409,
  "detail": "Verkauf von 15 Flaschen nicht möglich, Bestand 10.", "code": "INSUFFICIENT_STOCK",
  "available": 10, "requested": 15, "requestId": "Xk3rBiK6FiAEJ1Q=" }
```
Eine Entnahme (Eigenverbrauch) wird ohne Preis gebucht: `{ "type": "WITHDRAWAL", "quantity": 1, "bookingDate": "2026-12-24", "note": "Weihnachten" }`.

**E10: `POST /v1/wines/01JF0Q8Z3K4M5N6P7Q8R9S0T1V/transactions/01JF7X2M4N6P8R0S2T4V6W8X0Y/void`**
```json
{ "reason": "Käufer hat nicht abgeholt" }
```
Response `200`:
```json
{
  "transaction": { "txId": "01JF7X2M4N6P8R0S2T4V6W8X0Y", "type": "SALE", "quantity": 2, "status": "VOIDED",
    "voidedAt": "2026-12-09T08:00:00.000Z", "voidReason": "Käufer hat nicht abgeholt" },
  "wine": { "wineId": "01JF0Q8Z3K4M5N6P7Q8R9S0T1V", "stockQty": 12 }
}
```
`409 ALREADY_VOIDED`, wenn die Buchung schon storniert ist. `409 INSUFFICIENT_STOCK`, wenn ein Einkauf storniert werden soll, dessen Flaschen schon weg sind.

**E11: `POST /v1/wines/01JF0Q8Z3K4M5N6P7Q8R9S0T1V/transactions/01JF7X2M4N6P8R0S2T4V6W8X0Y/correct`** (Alternative zu E10, Ausgangszustand vor dem Storno), Header `Idempotency-Key: 01JF9C2E4G6J8K0M2N4P6R8S0T`
```json
{
  "reason": "Preis und Datum falsch erfasst",
  "replacement": { "type": "SALE", "quantity": 2, "unitPriceCents": 2100, "bookingDate": "2026-12-07", "counterparty": "Kleinanzeigen" }
}
```
Response `201`:
```json
{
  "voided": { "txId": "01JF7X2M4N6P8R0S2T4V6W8X0Y", "status": "VOIDED", "supersededBy": "01JF9C2E4G6J8K0M2N4P6R8S0T" },
  "replacement": { "txId": "01JF9C2E4G6J8K0M2N4P6R8S0T", "type": "SALE", "quantity": 2, "unitPriceCents": 2100,
    "bookingDate": "2026-12-07", "status": "ACTIVE", "supersedes": "01JF7X2M4N6P8R0S2T4V6W8X0Y" },
  "wine": { "wineId": "01JF0Q8Z3K4M5N6P7Q8R9S0T1V", "stockQty": 10 }
}
```

**E12: `GET /v1/transactions?from=2026-01-01&to=2026-12-31&type=SALE`**
```json
{
  "items": [
    { "txId": "01JF9C2E4G6J8K0M2N4P6R8S0T", "type": "SALE", "quantity": 2, "unitPriceCents": 2100, "bookingDate": "2026-12-07",
      "status": "ACTIVE", "wine": { "wineId": "01JF0Q8Z3K4M5N6P7Q8R9S0T1V", "name": "Riesling Kabinett trocken", "vintage": 2021 } }
  ],
  "nextToken": null
}
```

**E13: `GET /v1/reports/summary?grape=Riesling&groupBy=vintage`**
```json
{
  "generatedAt": "2026-12-08T19:00:00.000Z",
  "filters": { "grape": "Riesling" },
  "valuation": "FIFO",
  "totals": {
    "wines": 14, "winesInStock": 11, "bottlesInStock": 63,
    "stockValueCents": 91840, "purchasesCents": 124310, "revenueCents": 18600,
    "realizedProfitCents": 5230, "withdrawalsValueCents": 2580, "unknownCostSales": 0
  },
  "groups": [
    { "key": "2021", "bottlesInStock": 22, "stockValueCents": 30120, "realizedProfitCents": 1530 },
    { "key": "2022", "bottlesInStock": 25, "stockValueCents": 37900, "realizedProfitCents": 0 }
  ],
  "consistency": { "stockMismatches": 0 }
}
```

**E14: `GET /v1/exports/inventory.csv?format=excel-de`**
Response `200`, Header `Content-Type: text/csv; charset=utf-8` und `Content-Disposition: attachment; filename="weinkeller-bestand-2026-12-08.csv"`. Body mit UTF-8-BOM, Trennzeichen `;`, Dezimalkomma:
```text
Wein-ID;EAN;Name;Weingut;Jahrgang;Rebsorten;Region;Land;Farbe;Bestand;Ø Einkauf (EUR);Bestandswert FIFO (EUR);Realisierter Gewinn (EUR);Archiviert
01JF0Q8Z3K4M5N6P7Q8R9S0T1V;="4260123456788";Riesling Kabinett trocken;Weingut Sonnenhang;2021;Riesling;Mosel;DE;Weiß;10;13,20;132,60;13,20;nein
```
Mit `format=rfc4180` gilt: Komma als Trennzeichen, Dezimalpunkt, kein BOM, EAN als reiner Text. Das ist das Backup-Format.

**E15: `GET /v1/exports/transactions.csv?format=rfc4180&from=2026-01-01&to=2026-12-31`**
```text
txId,wineId,wineName,vintage,type,quantity,unitPriceEur,bookingDate,status,counterparty,note,supersedes
01JF0Q9A1B2C3D4E5F6G7H8J9K,01JF0Q8Z3K4M5N6P7Q8R9S0T1V,Riesling Kabinett trocken,2021,PURCHASE,6,13.50,2026-01-10,ACTIVE,,,
01JF7X2M4N6P8R0S2T4V6W8X0Y,01JF0Q8Z3K4M5N6P7Q8R9S0T1V,Riesling Kabinett trocken,2021,SALE,2,19.50,2026-12-08,VOIDED,Kleinanzeigen,,
01JF9C2E4G6J8K0M2N4P6R8S0T,01JF0Q8Z3K4M5N6P7Q8R9S0T1V,Riesling Kabinett trocken,2021,SALE,2,21.00,2026-12-07,ACTIVE,Kleinanzeigen,,01JF7X2M4N6P8R0S2T4V6W8X0Y
```

**E16: `POST /v1/uploads`**, Header `Idempotency-Key: 01JF8A3C5E7G9J1K3M5N7P9Q1R`
```json
{ "purpose": "LABEL", "contentType": "image/jpeg", "contentLength": 412833 }
```
Response `201`:
```json
{
  "uploadId": "01JF8A3C5E7G9J1K3M5N7P9Q1R",
  "status": "PENDING_UPLOAD",
  "ocrEnabled": true,
  "upload": {
    "method": "POST",
    "url": "https://weinkeller-prod-media-123456789012-eu-central-1.s3.eu-central-1.amazonaws.com/",
    "fields": {
      "key": "uploads/01JF8A3C5E7G9J1K3M5N7P9Q1R.jpg",
      "Content-Type": "image/jpeg",
      "x-amz-algorithm": "AWS4-HMAC-SHA256",
      "x-amz-credential": "ASIA…/20261208/eu-central-1/s3/aws4_request",
      "x-amz-date": "20261208T184500Z",
      "x-amz-security-token": "IQoJb3JpZ2luX2Vj…",
      "policy": "eyJleHBpcmF0aW9uIjoiMjAyNi0xMi0wOFQxODo1MDowMFoiLCJjb25kaXRpb25zIjpb…",
      "x-amz-signature": "3f1c…"
    },
    "expiresAt": "2026-12-08T18:50:00Z",
    "maxBytes": 5242880
  }
}
```

**E17: `GET /v1/uploads/01JF8A3C5E7G9J1K3M5N7P9Q1R`**
```json
{
  "uploadId": "01JF8A3C5E7G9J1K3M5N7P9Q1R",
  "status": "DONE",
  "ocr": {
    "engine": "textract:DetectDocumentText",
    "vintageCandidates": [2021],
    "nameCandidate": "Riesling Kabinett trocken",
    "producerCandidate": "WEINGUT SONNENHANG",
    "lines": ["WEINGUT SONNENHANG", "2021", "Riesling Kabinett trocken", "Mosel", "Qualitätswein", "11,5 % vol", "750 ml"],
    "avgConfidence": 97.4
  },
  "attachedToWineId": null
}
```
`status` kann `PENDING_UPLOAD`, `PROCESSING`, `DONE`, `FAILED` (mit `error`) oder `OCR_DISABLED` sein. Bei `OCR_DISABLED` ist das Foto trotzdem zuordenbar.

**E18: `POST /v1/wines/01JF0Q8Z3K4M5N6P7Q8R9S0T1V/photos`**, Header `Idempotency-Key: 01JF8A4D6F8H0K2M4N6P8R0S2T`
```json
{ "uploadId": "01JF8A3C5E7G9J1K3M5N7P9Q1R" }
```
Response `201`:
```json
{
  "photoId": "01JF8A4D6F8H0K2M4N6P8R0S2T",
  "s3Key": "photos/01JF0Q8Z3K4M5N6P7Q8R9S0T1V/01JF8A4D6F8H0K2M4N6P8R0S2T.jpg",
  "url": "https://weinkeller-prod-media-123456789012-eu-central-1.s3.eu-central-1.amazonaws.com/photos/01JF0Q8Z3K4M5N6P7Q8R9S0T1V/01JF8A4D6F8H0K2M4N6P8R0S2T.jpg?X-Amz-Expires=900&…",
  "urlExpiresAt": "2026-12-08T19:05:00Z"
}
```
`409 UPLOAD_NOT_READY`, solange das Objekt noch nicht in S3 liegt (`status = PENDING_UPLOAD`).

**E19: `DELETE /v1/wines/01JF0Q8Z3K4M5N6P7Q8R9S0T1V/photos/01JF8A4D6F8H0K2M4N6P8R0S2T`**
```json
{ "photoId": "01JF8A4D6F8H0K2M4N6P8R0S2T", "hidden": true, "hiddenAt": "2026-12-08T19:20:00.000Z" }
```
Das Foto wird nur am Wein als ausgeblendet markiert. Das S3-Objekt bleibt erhalten (keine automatische Löschung, Wiederherstellung per PATCH möglich).

### 5.4 Fehlerformat, Validierung, Idempotenz, Paginierung, Versionierung, CORS

**Fehlerformat (RFC 9457 Problem Details):** Jeder Fehler der Lambdas hat diese Felder:
- `type`: URN `urn:weinkeller:problem:<slug>`, also keine erfundene Domain
- `title`
- `status`
- `detail`
- `code`: stabil, für die App
- `requestId`
- bei 400 zusätzlich `errors[]` mit `{ "field": "quantity", "message": "muss zwischen 1 und 1000 liegen" }`

Stacktraces und interne Namen gehen nie an den Client (OWASP API8).
Ausnahme: 401 und 429 erzeugt das API Gateway selbst. Das Format ist dann `{"message":"Unauthorized"}` bzw. `{"message":"Too Many Requests"}`, und die App behandelt beide Formate.

**Validierung: API Gateway vs. Lambda**

| Ebene | Was | Warum |
|---|---|---|
| API Gateway (HTTP API) | Routing (unbekannte Route → 404), JWT (Signatur, `iss`, `client_id`/`aud`, `exp`), Throttling | HTTP API hat **keine** JSON-Schema-Request-Validierung. Die gäbe es nur bei der REST API, die aus Kostengründen verworfen ist. |
| Lambda (Pydantic-v2-Modelle über Powertools Parser) | Schema **und** Fachregeln | eine Stelle für alle Regeln, testbar mit Unit-Tests, gleiche Fehlermeldungen |

Fachregeln der Validierung:
- `extra = "forbid"`: unbekannte Felder führen zu 400 (Schutz vor Mass Assignment).
- `ean`: 8, 12 oder 13 Ziffern, GS1-Prüfziffer (Modulo 10). UPC-A (12 Stellen) wird mit führender 0 auf 13 Stellen normalisiert.
- `vintage`: 1900 bis aktuelles Jahr. Genau eines von `vintage` oder `nonVintage = true` ist gesetzt.
- `quantity`: Integer 1–1 000.
- `unitPriceCents`: Integer 0–10 000 000. Pflicht bei `PURCHASE`/`SALE`, verboten bei `WITHDRAWAL`.
- `bookingDate`: ISO-Datum, ≥ 1900-01-01, ≤ heute (Europe/Berlin).
- Strings: NFC-normalisiert, Steuerzeichen entfernt, getrimmt. Längen: `name` 200, `producer` 200, `notes` 2 000, `note` 1 000, `reason` 500.
- `grapes`: max. 10 Einträge, `country` ISO-Code, `color` aus dem Enum.
- Body max. 16 KB (sonst 413). `Content-Type` muss `application/json` sein (sonst 415).
- Path-Parameter `wineId`, `txId`, `uploadId`, `photoId` müssen das ULID-Format haben (`^[0-7][0-9A-HJKMNP-TV-Z]{25}$`), sonst 400.

**Idempotenz**

| Ressource | Mechanismus |
|---|---|
| Neue Ressourcen (E3, E9, E11, E16, E18) | Der Client erzeugt eine ULID und sendet sie als `Idempotency-Key`. Der Server nutzt sie **als ID der neuen Ressource**. Er schreibt mit `attribute_not_exists(PK)` und übergibt den Key zusätzlich als `ClientRequestToken` an `TransactWriteItems`. Damit erkennt DynamoDB identische Wiederholungen 10 Minuten lang selbst. |
| Replay | Existiert die ID schon und stimmt der gespeicherte `requestHash` (SHA-256 über kanonisches JSON des Bodys + Pfad), kommt die gespeicherte Ressource mit **200** und `Idempotent-Replayed: true` zurück. Bei anderem Hash kommt **409** `IDEMPOTENCY_KEY_REUSED`. |
| Storno (E10) | natürlich idempotent über die Bedingung `status = ACTIVE`, eine Wiederholung liefert 409 `ALREADY_VOIDED` |
| PATCH/DELETE/restore | optimistisches Locking über `If-Match` + Bedingung `version = :expected` |
| GET | per Definition sicher und idempotent, die App darf beliebig wiederholen |

**Verworfen:** die Idempotency-Utility von Powertools mit eigener Persistenzschicht. Sie bräuchte einen TTL auf Idempotenz-Records, und der widerspricht dem Grundsatz „kein TTL“. Die Lösung über client-generierte IDs ist einfacher und braucht keine Zusatzdaten.

**Paginierung**

| Endpunkt | Verfahren |
|---|---|
| E8, E12, E15 (Buchungen, wachsen unbegrenzt) | DynamoDB-native Cursor-Paginierung. `nextToken` ist der Base64url-kodierte `LastEvaluatedKey` und wird beim Einlesen strikt geprüft: Er muss zum Key-Schema des Endpunkts passen, etwa `PK` mit dem angefragten `WINE#<id>` beginnen. Sonst 400 `INVALID_NEXT_TOKEN`. Das verhindert manipulierte Cursor auf fremde Partitionen. |
| E2 (Weine, max. einige hundert) | Die Lambda liest alle Weine (1–2 Query-Seiten), filtert und berechnet Facetten im Speicher und liefert dann `limit` Einträge. `nextToken` kodiert den letzten `GSI1SK`. |
| Grenzen | `limit` Standard 50, Maximum 200. DynamoDB liefert pro Query-Seite max. 1 MB. |

**Versionierung**
- Pfad-Präfix `/v1`. Kompatible Änderungen bleiben in v1: neue optionale Felder, neue Endpunkte. Clients müssen unbekannte Antwortfelder ignorieren (Tolerant Reader).
- Inkompatible Änderungen bekommen `/v2/…`-Routen **im selben Stack** parallel zu v1.
- v1 sendet dann `Deprecation`- und `Sunset`-Header (RFC 9745 bzw. RFC 8594) und wird frühestens 3 Monate nach dem Rollout der App-Version mit v2-Unterstützung entfernt.
- Die API-Beschreibung liegt als OpenAPI 3.1 in `backend/openapi/weinkeller-v1.yaml`. Sie dient als Dokumentation und Vertragstest und erzeugt keine Gateway-Konfiguration.

**CORS:** **nicht konfiguriert.** CORS ist ein Schutzmechanismus des **Browsers** (Same-Origin Policy). Die native Android-App (OkHttp) unterliegt ihm nicht. Eine CORS-Freigabe würde nur zusätzliche Angriffsfläche für Browser-Clients öffnen. Kommt später eine Web-App hinzu, folgt `CorsConfiguration` am HttpApi mit genau einer erlaubten Origin (keine Wildcard), `AllowMethods` passend zu den Routen und `AllowHeaders: Authorization, Content-Type, Idempotency-Key, If-Match`.

---

## 6. Lambda-Funktionen (Compute)

### 6.1 Gemeinsame Festlegungen

**Runtime-Entscheidung**

| Option | Pro | Contra | Entscheidung |
|---|---|---|---|
| **Python 3.13 (`python3.13`)** | kurzer Cold Start, boto3 erstklassig, **Powertools for AWS Lambda (Python)** mit Logger, Metrics (EMF), Tracer, Event Handler und Parser, alle Abhängigkeiten als arm64-Wheels, schnell zu schreiben | dynamisch typisiert (mit `mypy --strict` und Pydantic ausgeglichen), langsamer bei CPU-lastiger Arbeit (hier nicht relevant) | **gewählt** |
| Python 3.14 | neuer, von Lambda unterstützt **[veränderlich]** | Ökosystem kurz nach Release teils noch nicht vollständig | später: Umstieg ist eine Zeile in `Globals` |
| Node.js 24 | ähnlich kurzer Cold Start, Powertools vorhanden | kein Vorteil gegenüber Python für diesen Autor | verworfen |
| Kotlin/JVM (`java21`) + SnapStart | Code-Wiederverwendung mit der Android-App (FIFO-Logik in `Cellar.kt`) | JVM-Cold-Start 1–3 s ohne SnapStart, größere Pakete, mehr Speicher (≥ 512 MB), SnapStart-Besonderheiten (Eindeutigkeit nach Restore) | verworfen: Die geteilte Logik ist klein (FIFO ca. 60 Zeilen) |
| Go/Rust (`provided.al2023`) | minimaler Cold Start | Custom Runtime, weniger Komfort, kein Mehrwert bei dieser Last | verworfen |

**Weitere Festlegungen**

| Thema | Festlegung | Begründung |
|---|---|---|
| Architektur | `arm64` (Graviton) | ca. 20 % günstiger pro GB-s als x86 **[veränderlich]**, energieeffizienter (Sustainability-Säule) |
| Handler | `app.handler` je Funktion | |
| Routing in der Funktion | Powertools `APIGatewayHttpResolver` | kein Webframework (FastAPI/Mangum) nötig, kleiner Cold Start |
| Gemeinsamer Code | Lambda Layer `weinkeller-<stage>-shared` | Paket `weinkeller_shared`: Problem Details, Pydantic-Modelle, Key-Builder, FIFO, ULID-Prüfung, Metriknamen. Enthält auch die gemeinsamen Abhängigkeiten `aws-lambda-powertools`, `pydantic`, `boto3`, `urllib3`, exakt gepinnt. |
| HTTP-Client für externe APIs | `urllib3` | ohnehin Abhängigkeit von botocore, keine weitere Bibliothek, Timeouts fein steuerbar |
| SDK-Konfiguration | `botocore` Config: `retries={"mode":"standard","max_attempts":3}`, `connect_timeout=1`, `read_timeout=2` (Textract: `read_timeout=20`) | begrenzte, schnelle Retries mit Backoff. Kein endloses Warten. |
| SDK-Clients | im globalen Scope (Init-Phase) | Wiederverwendung über Warm Starts, TLS-Verbindungen bleiben offen |
| Logging | `LoggingConfig: {LogFormat: JSON, ApplicationLogLevel: INFO, SystemLogLevel: WARN}` + Powertools Logger | strukturierte Logs (Abschnitt 12) |
| Tracing | `Tracing: Active` | X-Ray (Abschnitt 12) |
| Versionen | `AutoPublishAlias: live` | jede Codeänderung bekommt eine unveränderliche Version, die API zeigt auf den Alias (Abschnitt 11) |
| VPC | **keine** | DynamoDB, S3 und Textract sind öffentliche AWS-Endpunkte (IAM-geschützt, TLS). Eine VPC bräuchte für die externen APIs ein NAT Gateway (ca. 35–40 USD/Monat **[veränderlich]**) oder VPC Endpoints (Interface Endpoints kosten pro Stunde). |
| Gemeinsame Umgebungsvariablen | `STAGE=prod`, `TABLE_NAME=weinkeller-prod`, `POWERTOOLS_SERVICE_NAME=weinkeller`, `POWERTOOLS_METRICS_NAMESPACE=Weinkeller`, `BUSINESS_TIMEZONE=Europe/Berlin` | Konfiguration nach 12-Factor III. `TZ` ist in Lambda reserviert, daher eigene Variable. |

### 6.2 Funktionen im Detail

#### 6.2.1 `weinkeller-<stage>-lookup` (LookupFunction)

| Eigenschaft | Wert |
|---|---|
| Trigger | HTTP API, Route `GET /v1/lookup/{ean}`, synchron |
| Aufgabe | EAN prüfen, Cache lesen, externe Quellen abfragen, Vorschlag normalisieren, eigene Jahrgänge ergänzen |
| Runtime / Arch | Python 3.13 / arm64 |
| Memory | 256 MB (I/O-lastig, wartet auf HTTP) |
| Timeout | 10 s (Lookup-Budget 8 s + Puffer, unter dem 30-s-Limit der HTTP API) |
| Umgebungsvariablen | gemeinsame + `OFF_BASE_URL=https://world.openfoodfacts.org`, `UPC_BASE_URL=https://api.upcitemdb.com/prod/trial`, `HTTP_USER_AGENT=Weinkeller-Backend/1.0 ({{resolve:ssm:/weinkeller/prod/contact-email}})`, `SOURCE_TIMEOUT_CONNECT_MS=1000`, `SOURCE_TIMEOUT_READ_MS=2500`, `LOOKUP_DEADLINE_MS=8000`, `CACHE_FOUND_DAYS=180`, `CACHE_NOT_FOUND_DAYS=7`, `CB_FAILURE_THRESHOLD=3`, `CB_OPEN_SECONDS=300`, `UPC_MAX_PER_MINUTE=6` |
| Berechtigungen | DynamoDB `Query`/`GetItem`/`PutItem` nur auf `EAN#*`, `BatchGetItem` nur auf `WINE#*` (Details 9.2) |
| Fehlerbehandlung | externe Fehler → `lookup.status = SOURCE_UNAVAILABLE` mit HTTP 200 (degradiert, nicht kaputt). Ungültige EAN → 400. DynamoDB-Fehler → 500/503. |
| Retry | synchron: **kein** Lambda-Retry. Intern max. 1 Retry je Quelle (7.4). Die App darf GET wiederholen. |
| DLQ | **nein** (synchrone Aufrufe unterstützen keine DLQ, der Fehler geht direkt an den Aufrufer) |

**Externe Quellen: Recherche und Bewertung**

| Quelle | Kosten / Key | Limits | Lizenz | Weinabdeckung | Entscheidung |
|---|---|---|---|---|---|
| **Open Food Facts** (`/api/v2/product/{ean}.json?fields=…`) | kostenlos, kein Key. Eigener User-Agent `App/Version (Kontakt)` wird verlangt. | **100 Requests/min** für Produktabfragen, 10/min für Suchen **[veränderlich]** | Datenbank **ODbL 1.0**, Inhalte DbCL, Bilder CC BY-SA → **Namensnennung** und Share-Alike bei Weitergabe der Datenbank | gut bei Supermarkt- und Discounterweinen in der EU, lückenhaft bei Winzerweinen | **Quelle 1** |
| **UPCitemdb** Trial (`/prod/trial/lookup?upc={ean}`) | kostenlos, ohne Anmeldung | **100 Requests/Tag**, Burst ca. 6 Lookups/min (Angaben auf der Anbieterseite widersprechen sich teils) **[veränderlich]** | proprietär, Nutzung nach den AGB des Anbieters, keine Weitergabe als Datenbank | US-lastig, internationale Weine teilweise | **Quelle 2 (Fallback)** |
| OpenGTINDB (opengtindb.org) | kostenlos, Query-ID auf Anfrage | nicht verifizierbar | nicht verifizierbar | deutscher Handel | **verworfen**: Konditionen und Verfügbarkeit ließen sich bei der Recherche nicht belegen |
| EAN-Search.org, Barcode Lookup, Go-UPC | kostenpflichtig | – | proprietär | gut | **verworfen**: kostenpflichtig |
| Wine-Searcher API, Vivino | kostenpflichtig bzw. keine öffentliche API | – | – | sehr gut | **verworfen** |
| Google Gemini (KI-Websuche, nutzt die heutige App) | Free Tier mit API-Key, im Gratis-Zugang dürfen Anfragen zur Produktverbesserung genutzt werden **[veränderlich]** | Kontingente pro Tag | Nutzungsbedingungen von Google | gut (Websuche) | **nicht im MVP**: Secret nötig, Datenschutzfrage, nicht deterministisch. Erweiterung in Abschnitt 15, Secret-Handling in 9.4. |
| Amazon Bedrock | kostenpflichtig pro Token | – | – | – | **verworfen**: kein Free Tier |

**Ablauf (Pseudocode-Schritte)**
1. `ean` aus dem Pfad lesen. Leerzeichen entfernen. Länge 8, 12 oder 13 und GS1-Prüfziffer prüfen, sonst 400 `INVALID_EAN`. UPC-A mit 12 Stellen wird durch eine führende 0 zur EAN-13.
2. `Query PK = "EAN#<ean>"` (eventually consistent). Ergebnis: optionales `LOOKUP`-Item und 0..n `VINTAGE#…`-Zeiger.
3. Gibt es Zeiger: `BatchGetItem` auf die Wein-META-Items → `ownedVintages` (wineId, Jahrgang, Bestand, archiviert).
4. Ist der Cache `FOUND`, `now < refreshAfter` und `refresh` nicht gesetzt → Antwort mit `cache = HIT`, Metrik `LookupCacheHit`. Ende.
5. Ist der Cache `NOT_FOUND` und `now < refreshAfter` → Antwort `status = NOT_FOUND`, `cache = HIT`. Ende.
6. Sonst Metrik `LookupCacheMiss` und für jede Quelle in der Reihenfolge `[OPEN_FOOD_FACTS, UPCITEMDB]`:
   1. Ist der Circuit Breaker der Quelle `OPEN` → überspringen, Versuch mit `result = SKIPPED_CIRCUIT_OPEN` notieren.
   2. Für UPCitemdb: Hat der In-Memory-Token-Bucket (6/min) keinen Token → überspringen (`SKIPPED_RATE_LIMIT`).
   3. Restzeit = `LOOKUP_DEADLINE_MS − verstrichene Zeit`. Ist sie < 1 500 ms → überspringen (`SKIPPED_DEADLINE`).
   4. HTTPS-GET mit Connect-Timeout 1 s, Read-Timeout `min(2,5 s, Restzeit)` und eigenem User-Agent.
   5. Antwort einordnen:
      - 200 mit Produkt → `FOUND`
      - 200 ohne Produkt oder 404 → `NOT_FOUND` (eindeutige Antwort)
      - 429 oder 5xx, Timeout, Verbindungsfehler → `ERROR`. Einmal Retry (7.4), wenn die Restzeit es erlaubt. Bei 429 wird `Retry-After` beachtet; liegt er über 2 s, wird **nicht** wiederholt.
   6. Circuit Breaker aktualisieren: Erfolg → Zähler auf 0. Fehler → Zähler + 1. Bei ≥ 3 aufeinanderfolgenden Fehlern → `OPEN` für 300 s.
   7. Bei `FOUND`: Antwort auf max. 256 KB begrenzen, Schema prüfen, Felder normalisieren, Schleife beenden („first hit wins“).
7. Normalisieren (reine Funktionen, unit-getestet):
   - **Name** aus `product_name_de` → `product_name` → `title`.
   - **Erzeuger** aus `brands` (erstes Element).
   - **Land** aus `origins`/`countries` als ISO-Code.
   - **Farbe** über eine Schlüsselwortliste („rot“, „red“, „rouge“, „tinto“ → `RED` usw.).
   - **Rebsorte und Region** über kontrollierte Wortlisten.
   - **Jahrgang**: Regex `\b(19[5-9]\d|20\d\d)\b` auf Name, Generic Name und Labels, nur Werte ≤ aktuelles Jahr. Genau ein Kandidat → `vintage`, `vintageCertain = true`. Sonst `vintageCandidates` und `vintageCertain = false`.
8. Cache schreiben (`PutItem`):
   - `FOUND` → `refreshAfter = +180 Tage`.
   - `NOT_FOUND` **nur**, wenn **alle** Quellen eindeutig `NOT_FOUND` meldeten → `refreshAfter = +7 Tage`.
   - Gab es Fehler und keinen Treffer → **nicht** cachen.
9. Gab es keinen Treffer und Fehler, liegt aber ein veralteter Cache-Eintrag vor → diesen zurückgeben (`cache = STALE`, **Serve Stale on Error**).
10. Metriken (`ExternalLookupFailure`, `ExternalLookupLatency`) und strukturierten Log mit `ean`, `cache`, `source`, `attempts` ausgeben. Antwort 200.

#### 6.2.2 `weinkeller-<stage>-wines` (WinesFunction)

| Eigenschaft | Wert |
|---|---|
| Trigger | HTTP API, Routen E2–E12, synchron |
| Aufgabe | Weine anlegen, lesen, ändern, archivieren. Buchen, stornieren, korrigieren. Zeitreihen. |
| Runtime / Arch | Python 3.13 / arm64 |
| Memory | 256 MB |
| Timeout | 6 s |
| Umgebungsvariablen | gemeinsame + `MEDIA_BUCKET=weinkeller-prod-media-<AccountId>-eu-central-1`, `PHOTO_URL_TTL_SECONDS=900`, `MAX_PAGE_SIZE=200`, `MAX_BODY_BYTES=16384` |
| Berechtigungen | DynamoDB `GetItem`, `Query` (Tabelle + GSI1), `BatchGetItem`, `PutItem`, `UpdateItem`, `ConditionCheckItem`. `DeleteItem` **nur** `EAN#*`. S3 `GetObject` auf `photos/*` (für Presigned GET). |
| Fehlerbehandlung | `TransactionCanceledException` wird über `CancellationReasons` je Item fachlich übersetzt (409/404). `IdempotentParameterMismatchException` → 409. Throttling nach SDK-Retries → 503 + `Retry-After: 2`. Alles andere → 500 mit `requestId`. |
| Retry | synchron, kein Lambda-Retry. SDK-Retries (standard, 3 Versuche). Client-Retries sind dank Idempotency-Key sicher. |
| DLQ | nein (synchron) |

**Ablauf „Buchung anlegen“ (E9)**
1. Header `Idempotency-Key` prüfen (ULID-Format), sonst 400 `IDEMPOTENCY_KEY_REQUIRED`.
2. Body mit Pydantic-Modell `TransactionCreate` validieren. `bookingDate` fehlt → heute in `Europe/Berlin`.
3. `requestHash = SHA-256(kanonisches JSON(Body) + wineId)`.
4. `delta` bestimmen: PURCHASE `+quantity`, SALE oder WITHDRAWAL `−quantity`.
5. `TransactWriteItems` mit `ClientRequestToken = Idempotency-Key` und zwei Aktionen:
   - [0] `Put` TX-Item mit `ConditionExpression attribute_not_exists(PK)`.
   - [1] `Update` WINE META:
     - `SET stockQty = stockQty + :delta, <typ>QtyTotal = <typ>QtyTotal + :q, updatedAt = :now`
     - Bedingung `attribute_exists(PK) AND attribute_not_exists(archivedAt)`, bei Abgang zusätzlich `AND stockQty >= :q`
     - `ReturnValuesOnConditionCheckFailure = ALL_OLD`
6. Erfolg → `GetItem` META (strongly consistent) für den neuen Bestand, Metrik `BottlesPurchased`/`BottlesSold` (+quantity), Antwort 201.
7. `TransactionCanceledException`:
   - Grund an [0] `ConditionalCheckFailed` → TX existiert schon → `GetItem` TX. Hash gleich → 200 + `Idempotent-Replayed: true` (Metrik `IdempotentReplay`). Sonst 409 `IDEMPOTENCY_KEY_REUSED`.
   - Grund an [1] `ConditionalCheckFailed`. Anhand des zurückgegebenen alten Items:
     - Item fehlt → 404 `WINE_NOT_FOUND`
     - `archivedAt` gesetzt → 409 `WINE_ARCHIVED`
     - sonst → 409 `INSUFFICIENT_STOCK` mit `available` (Metrik `InsufficientStockRejected`)
   - `TransactionConflict` (parallele Transaktion auf dasselbe Item) → das SDK wiederholt. Bleibt es dabei → 503.

**Ablauf „Wein anlegen“ (E3)**
1. Idempotency-Key = `wineId`. Body validieren (`WineCreate`).
2. `TransactWriteItems`:
   - Put WINE META (`attribute_not_exists(PK)`, `stockQty = initialPurchase?.quantity ?? 0`, `version = 1`, GSI1-Attribute)
   - falls `ean` gesetzt: Put `EAN#<ean>/VINTAGE#<jahr|NV>` (`attribute_not_exists(PK)`)
   - falls `initialPurchase`: Put TX (`attribute_not_exists(PK)`)
3. Abbruch am Zeiger → `Query`/`GetItem` auf den Zeiger → 409 `WINE_ALREADY_EXISTS` mit `existingWineId`.
4. Abbruch am Wein-Item → Replay-Prüfung wie oben.

**Ablauf „Storno“ (E10) und „Korrektur“ (E11)**
1. `GetItem` TX (strongly consistent) → 404, wenn sie fehlt. Bei `status = VOIDED` → 409 `ALREADY_VOIDED`.
2. Gegenbuchung berechnen: Storno eines Einkaufs → `−quantity`, Storno eines Abgangs → `+quantity`. Bei einer Korrektur kommt das Delta der Ersatzbuchung dazu (Netto-Delta).
3. `TransactWriteItems`:
   - Update alte TX: `SET status = VOIDED, voidedAt, voidReason [, supersededBy]`, Bedingung `status = ACTIVE`
   - [Put neue TX: `supersedes`, `attribute_not_exists(PK)`]
   - Update META: `stockQty + :netDelta`, Zähler angepasst, Bedingung `stockQty + :netDelta >= 0` (formuliert als `stockQty >= :minNeeded`)
4. Abbruch → Gründe übersetzen wie bei E9.

**Ablauf „Stammdaten ändern“ (E5)**
1. `If-Match` fehlt → 428. Body validieren (`WinePatch`, nur erlaubte Felder, mindestens eins).
2. `GetItem` META (strongly consistent) → 404 oder 412 (Version ungleich `If-Match`).
3. Geänderte Felder und `before`/`after` bestimmen. Keine echte Änderung → 200 ohne Schreibzugriff.
4. `TransactWriteItems`:
   - Put `REV#<alteVersion>`
   - Update META mit Bedingung `version = :expected`, `SET … , version = version + 1`
   - bei Änderung von `ean`/`vintage`: Delete alter Zeiger (Bedingung `wineId = :id`) und Put neuer Zeiger (`attribute_not_exists`)
5. Abbruch an META → 412. Abbruch am neuen Zeiger → 409 `WINE_ALREADY_EXISTS`.

#### 6.2.3 `weinkeller-<stage>-reports` (ReportsFunction)

| Eigenschaft | Wert |
|---|---|
| Trigger | HTTP API, Routen E13–E15, synchron |
| Aufgabe | FIFO-Bewertung, Gewinn, Gruppierung, Filter, CSV-Export |
| Runtime / Arch | Python 3.13 / arm64 |
| Memory | 512 MB (mehr CPU für Berechnung und CSV, Lambda-CPU skaliert linear mit dem Speicher) |
| Timeout | 10 s |
| Umgebungsvariablen | gemeinsame + `CSV_MAX_BYTES=5000000` |
| Berechtigungen | **nur lesend**: DynamoDB `Query` (Tabelle + GSI1), `GetItem` |
| Fehlerbehandlung | Query-Fehler → 503/500. Abweichung zwischen Zähler und Log → Bericht trotzdem liefern, `consistency.stockMismatches > 0`, Metrik `StockMismatch`, `ERROR`-Log. |
| Retry / DLQ | synchron, SDK-Retries / nein |

**Ablauf**
1. Filter und `groupBy` validieren.
2. `Query GSI1PK = WINE` (alle Seiten) → Weine. Mit `includeArchived` zusätzlich `WINE#ARCHIVED`.
3. `Query GSI1PK = TX` (alle Seiten, bei E15 eingeschränkt auf `from`/`to`) → Buchungen, `VOIDED` verworfen.
4. Buchungen nach `wineId` gruppieren und je Wein nach `(bookingDate, txId)` sortieren.
5. FIFO je Wein:
   - Lose-Warteschlange `[(menge, preis)]`. PURCHASE → Los anhängen.
   - SALE/WITHDRAWAL → Menge aus den ältesten Losen entnehmen und Einstand summieren.
   - SALE: Gewinn += Erlös − Einstand. Fehlt der Einstandspreis eines Loses → `unknownCostSales + 1`, kein Gewinn.
   - WITHDRAWAL: `withdrawalsValueCents += Einstand`.
   - Restbestandswert = Summe der Restlose.
6. Selbstkontrolle: Restmenge muss gleich `stockQty` des Weins sein, sonst `StockMismatch`.
7. Filter (Rebsorte, Region, Jahrgang, Farbe, Erzeuger) auf Weinebene anwenden, Summen und Gruppen bilden.
8. CSV:
   - Zeilen erzeugen. **CSV-Injection-Schutz**: Nutzertexte, die mit `=`, `+`, `-`, `@`, Tab oder CR beginnen, bekommen ein vorangestelltes `'`.
   - Die EAN wird im Format `excel-de` bewusst als `="…"` ausgegeben, damit Excel sie nicht in Exponentialschreibweise umwandelt.
   - `excel-de`: BOM + `;` + Dezimalkomma. `rfc4180`: `,` + Punkt.
   - Bei mehr als `CSV_MAX_BYTES` → 413 `EXPORT_TOO_LARGE` (das synchrone Lambda-Antwortlimit liegt bei 6 MB, der Fallback steht in Abschnitt 15).

#### 6.2.4 `weinkeller-<stage>-media` (MediaFunction)

| Eigenschaft | Wert |
|---|---|
| Trigger | HTTP API, Routen E16–E19, synchron |
| Aufgabe | Presigned POST erzeugen, Upload-Status lesen, Foto in `photos/` kopieren und dem Wein zuordnen, Foto ausblenden |
| Runtime / Arch | Python 3.13 / arm64 |
| Memory | 256 MB |
| Timeout | 6 s |
| Umgebungsvariablen | gemeinsame + `MEDIA_BUCKET`, `UPLOAD_URL_TTL_SECONDS=300`, `PHOTO_URL_TTL_SECONDS=900`, `MAX_UPLOAD_BYTES=5242880`, `OCR_ENABLED=true` (aus Parameter `EnableLabelOcr`) |
| Berechtigungen | S3 `PutObject` auf `uploads/*` (für das Signieren des POST), `GetObject` auf `uploads/*` (Kopierquelle), `PutObject` auf `photos/*` (Kopierziel), `GetObject` auf `photos/*` (Presigned GET). DynamoDB `GetItem`, `PutItem`, `UpdateItem` auf `UPLOAD#*` und `WINE#*`. |
| Fehlerbehandlung | Objekt fehlt beim Zuordnen → 409 `UPLOAD_NOT_READY`. Wein archiviert → 409 `WINE_ARCHIVED`. |
| Retry / DLQ | synchron, SDK-Retries / nein |

**Ablauf E16 (Upload vorbereiten)**
1. Body validieren: `contentType = image/jpeg`, `contentLength` ≤ 5 MB. Idempotency-Key = `uploadId`.
2. `PutItem UPLOAD#<id>` mit `status = PENDING_UPLOAD` und `attribute_not_exists(PK)`. Replay → vorhandenes Item, neue URL erzeugen.
3. `generate_presigned_post`:
   - Key `uploads/<id>.jpg`
   - Conditions: `["content-length-range", 1, 5242880]`, `{"Content-Type": "image/jpeg"}`, `{"key": "uploads/<id>.jpg"}`
   - `ExpiresIn = 300`
4. Antwort 201 mit `url` und `fields`.

**Warum Presigned POST statt Presigned PUT?** Nur die POST-Policy kann die **Dateigröße serverseitig erzwingen** (`content-length-range`). Ein PUT-URL ließe beliebig große Uploads zu (Kosten, DoS).

**Ablauf E18 (Foto zuordnen)**
1. `GetItem UPLOAD#<id>` und `HeadObject uploads/<id>.jpg`. Fehlt eins → 404 bzw. 409.
2. `CopyObject` nach `photos/<wineId>/<photoId>.jpg`. Hier gilt `photoId = Idempotency-Key`.
3. `TransactWriteItems`:
   - Update WINE META: `SET photos = list_append(photos, :p)`, Bedingung „`attribute_not_exists(archivedAt)` und `photoId` noch nicht vorhanden“
   - Update UPLOAD: `attachedToWineId`, `photoId`
4. Presigned GET (900 s) erzeugen, Antwort 201.

#### 6.2.5 `weinkeller-<stage>-label-ocr` (LabelOcrFunction, **optional**)

| Eigenschaft | Wert |
|---|---|
| Trigger | S3 Event Notification `s3:ObjectCreated:*`, Filter Prefix `uploads/`, Suffix `.jpg`, **asynchroner** Aufruf |
| Aufgabe | Etikett-Text mit Textract erkennen, Kandidaten für Jahrgang, Name und Erzeuger ableiten, im Upload-Item speichern |
| Runtime / Arch | Python 3.13 / arm64 |
| Memory | 256 MB |
| Timeout | 30 s (Textract synchron dauert typischerweise 1–3 s **[Annahme]**) |
| Umgebungsvariablen | gemeinsame + `MIN_LINE_CONFIDENCE=80`, `MAX_LINES=100`, `MAX_IMAGE_BYTES=5242880` |
| Berechtigungen | S3 `GetObject` auf `uploads/*` (Textract liest mit den Rechten des Aufrufers), `textract:DetectDocumentText` (nur diese Action, nicht das teure `AnalyzeDocument`), DynamoDB `GetItem`/`UpdateItem` auf `UPLOAD#*`, `sqs:SendMessage` auf die DLQ |
| Fehlerbehandlung | Dauerhafte Fehler (`UnsupportedDocumentException`, `BadDocumentException`, Bild > 5 MB, falscher Typ) → `status = FAILED`, `error` setzen, **erfolgreich beenden** (kein sinnloser Retry). Vorübergehende Fehler (`ThrottlingException`, `ProvisionedThroughputExceededException`, `InternalServerError`, DynamoDB-Throttling) → **Exception werfen**, damit Lambda wiederholt. |
| Retry | Async-Invoke-Konfiguration: `MaximumRetryAttempts = 2`, `MaximumEventAgeInSeconds = 3600`. Lambda wiederholt mit Wartezeit (ca. 1 min, dann 2 min). |
| DLQ | **ja**: On-Failure-Destination SQS `weinkeller-<stage>-ocr-dlq` (Retention 14 Tage, SSE-SQS). Destination statt klassischer DLQ, weil sie Request **und** Fehlerkontext enthält. Alarm bei ≥ 1 Nachricht. |

**Ablauf**
1. Für jeden Record im Event: Bucket und Key lesen. Den Key **URL-dekodieren** (S3-Events kodieren Sonderzeichen). `uploadId` aus dem Key ableiten.
2. Idempotenz: `UpdateItem UPLOAD#<id> SET status = PROCESSING` mit Bedingung `status IN (PENDING_UPLOAD, FAILED)`. S3-Events werden „at least once“ zugestellt. Schlägt die Bedingung fehl (`DONE` oder bereits `PROCESSING`) → Record überspringen.
3. `HeadObject`: `ContentType = image/jpeg` und Größe ≤ 5 MB prüfen, sonst `FAILED`.
4. `textract.detect_document_text(Document = {S3Object: {Bucket, Name}})`.
5. `LINE`-Blöcke mit Confidence ≥ 80 nehmen, max. 100 Zeilen.
6. Auswerten:
   - **Jahrgangskandidaten** per Regex (siehe Lookup).
   - **Namenskandidat** = Zeile mit der größten Bounding-Box-Höhe (größte Schrift, Heuristik aus der heutigen App).
   - **Erzeugerkandidat** = Zeile mit `Weingut|Domaine|Château|Bodega|Tenuta|Winery|Estate`.
7. `UpdateItem UPLOAD#<id> SET status = DONE, ocr = :ocr, updatedAt`. Metrik `OcrProcessed`.
8. Bei dauerhaftem Fehler: `status = FAILED`, Metrik `OcrFailed`.

**Kosten und Free Tier Textract** **[veränderlich]**:
- `DetectDocumentText` kostet ca. 1,50 USD pro 1 000 Seiten (0,0015 USD pro Foto).
- Free Tier: 1 000 Seiten/Monat für 3 Monate, gilt für Accounts im alten Free-Tier-Modell. Accounts ab dem 15.07.2025 zahlen aus ihren Credits.
- Bei 20 Fotos/Monat sind das ca. 0,03 USD/Monat.

**Alternativen:**

| Option | Bewertung |
|---|---|
| Rekognition `DetectText` | für Szenentext gedacht (Schilder, Verpackungen), max. 100 Wörter, ähnliche Kosten **[veränderlich]** |
| **ML Kit Text Recognition auf dem Gerät** | kostenlos, offline, nutzt die heutige App bereits |

**Entscheidung:** Das Feature wird vollständig konzipiert und über den Parameter `EnableLabelOcr` geschaltet: in **dev `true`** (Demonstration der event-getriebenen Verarbeitung), in **prod `false`** als Standard (On-Device-OCR genügt, keine Kosten). Ist es aus, fehlen Funktion, Event-Notification und DLQ ganz (CloudFormation-Condition). Uploads bekommen dann `status = OCR_DISABLED`.

### 6.3 Cold Starts

| Aspekt | Inhalt |
|---|---|
| **Ursache** | Gibt es keine freie warme Ausführungsumgebung, muss Lambda eine neue Firecracker-MicroVM bereitstellen: Code laden (ZIP + Layer), Runtime starten, **Init-Phase** ausführen (Imports, SDK-Clients, Pydantic-Modelle). Das passiert beim ersten Aufruf nach Leerlauf (Umgebungen werden nach einer nicht garantierten Zeit, typischerweise Minuten, abgebaut), bei paralleler Last über die vorhandenen Umgebungen hinaus und nach jedem Deploy. |
| **Auswirkung hier** | Python mit Powertools und Pydantic: Init ca. 300–600 ms **[Annahme]**, danach Warm Starts mit ca. 20–80 ms Handlerzeit. Bei ca. 50 Requests/Tag mit Pausen ist **fast jeder erste Request einer Nutzungssitzung kalt**. Die folgenden Requests derselben Sitzung sind warm. |
| **Gegenmaßnahmen (umgesetzt)** | arm64 · kleine Pakete (keine Testdateien, keine ungenutzten Bibliotheken) · kein Webframework · teure Imports nur dort, wo nötig (Textract-Client nur in `label-ocr`) · SDK-Clients im globalen Scope · **keine VPC** · Init-Arbeit begrenzt (keine Netzwerkaufrufe beim Import) |
| **Provisioned Concurrency** | hält n Umgebungen dauerhaft initialisiert. Kosten für 1 Umgebung à 256 MB rund um die Uhr: ca. 2–3 USD/Monat je Funktion **[veränderlich]**. Und es **widerspricht Scale-to-Zero**. **Nicht nötig**: Ein Einzelnutzer merkt 0,5 s beim ersten Scan kaum, die externe API (0,3–1 s) dominiert ohnehin. |
| **SnapStart** | für Python verfügbar, aber kostenpflichtig (Cache + Restore) und bei ca. 0,5 s Init ohne spürbaren Nutzen → nicht genutzt |
| **„Warmhalten“ per Schedule** (EventBridge-Ping alle 5 min) | verworfen: Anti-Pattern. Es hält nur **eine** Umgebung warm, erzeugt ca. 8 600 Aufrufe/Monat und verschleiert das echte Verhalten. |

### 6.4 Concurrency-Limits

- **Concurrency = Anfragerate × Dauer** (Little's Law). 10 Requests/s × 0,3 s = 3 gleichzeitige Ausführungen. Das Stage-Throttling der API (10 rps, Burst 20) begrenzt die Concurrency daher praktisch auf unter 10.
- **Account-Limit:** Standard 1 000 gleichzeitige Ausführungen pro Region. **Neue Accounts erhalten anfangs reduzierte Quotas** (Berichte: 10), die AWS mit der Nutzung anhebt **[veränderlich]**. Für das Learner Lab ist ein niedriges Limit ebenfalls möglich **[Annahme]**.
- **Skalierungsrate:** pro Funktion bis zu 1 000 zusätzliche Umgebungen alle 10 Sekunden **[veränderlich]**. Hier ohne Bedeutung.
- **Reserved Concurrency** (pro Funktion reserviert und zugleich gedeckelt) wäre ein guter Kostendeckel, etwa `label-ocr = 2`. AWS verlangt aber, dass **mindestens 100 Einheiten unreserviert** bleiben. Bei einem Account-Limit von 10 ist das unmöglich. **Entscheidung:** keine Reserved Concurrency, stattdessen Throttling am API Gateway (Abschnitt 9.6). Bei einem regulären Account mit 1 000 kann sie optional nachgerüstet werden.
- **Throttling-Verhalten:** Synchrone Aufrufe bekommen 429 (die App wiederholt mit Backoff). Asynchrone Aufrufe (OCR) stellt Lambda intern zurück und wiederholt sie bis zu 6 h. Hier gilt `MaximumEventAgeInSeconds = 3600`.

### 6.5 Statelessness

- Jede Funktion ist **zustandslos** im Sinne von 12-Factor VI. Jede Anfrage enthält alles Nötige (JWT, IDs, Body). Jeder fachliche Zustand liegt in DynamoDB oder S3.
- **Erlaubt** im Speicher der Ausführungsumgebung, weil ihr Verlust nur die Performance betrifft und nie die Korrektheit:
  - SDK-Clients und HTTP-Verbindungspools
  - der Circuit-Breaker-Zustand je Quelle
  - der UPCitemdb-Token-Bucket
- `/tmp` (512 MB Standard) wird **nicht** genutzt. Es gibt keine lokalen Dateien und keine Sessions.
- Lambda kann jede Umgebung jederzeit beenden (Disposability). Deshalb sind alle Schreibvorgänge **idempotent** und **atomar** (eine `TransactWriteItems` pro fachlichem Vorgang). Ein Abbruch nach dem Commit führt beim Retry zum Replay, ein Abbruch vor dem Commit hinterlässt nichts.
- **Folge des In-Memory-Circuit-Breakers:** Jede Umgebung hat ihren eigenen Zähler. Bei 1–2 Umgebungen ist das unkritisch. Bei hoher Parallelität wäre ein geteilter Zustand in DynamoDB nötig (Item `SOURCE#OPEN_FOOD_FACTS / HEALTH`). Bewusst verworfen, weil das pro Lookup einen zusätzlichen Read kostet.

---

## 7. Event-getriebene Abläufe

### 7.1 Ablauf „Flasche scannen und anlegen“

```mermaid
sequenceDiagram
    autonumber
    actor U as Nutzer
    participant A as Android-App
    participant G as API Gateway (HTTP API)
    participant L as Lambda lookup
    participant D as DynamoDB weinkeller-prod
    participant O as Open Food Facts
    participant P as UPCitemdb
    participant W as Lambda wines

    U->>A: Barcode scannen (ML Kit)
    A->>G: GET /v1/lookup/4260123456788 (Bearer JWT)
    G->>G: JWT prüfen (Signatur, iss, client_id, exp)
    G->>L: invoke (Payload v2.0)
    L->>L: EAN-Prüfziffer prüfen
    L->>D: Query PK = EAN#4260123456788
    D-->>L: LOOKUP-Item? + VINTAGE-Zeiger
    opt Zeiger vorhanden
        L->>D: BatchGetItem WINE META
        D-->>L: eigene Jahrgänge mit Bestand
    end
    alt Cache-Hit (FOUND und nicht abgelaufen)
        L-->>G: 200 status FOUND, cache HIT
    else Cache-Miss oder abgelaufen
        L->>O: GET /api/v2/product/4260123456788.json (Timeout 1 s + 2,5 s)
        alt Treffer
            O-->>L: 200 Produkt
            L->>L: normalisieren, Jahrgang extrahieren
            L->>D: PutItem LOOKUP (FOUND, refreshAfter +180 Tage)
            L-->>G: 200 status FOUND, cache MISS
        else OFF kennt EAN nicht
            O-->>L: 200 status 0 / 404
            L->>P: GET /prod/trial/lookup?upc=4260123456788
            alt Treffer
                P-->>L: 200 items[0]
                L->>D: PutItem LOOKUP (FOUND)
                L-->>G: 200 status FOUND, source UPCITEMDB
            else beide NOT_FOUND
                P-->>L: 200 items leer
                L->>D: PutItem LOOKUP (NOT_FOUND, refreshAfter +7 Tage)
                L-->>G: 200 status NOT_FOUND
            end
        else Externe API nicht erreichbar (Timeout, 5xx, 429)
            O--xL: Timeout nach 2,5 s
            L->>L: 1 Retry mit Backoff (falls Restbudget), Circuit-Breaker-Zähler +1
            L->>P: Fallback-Quelle
            P--xL: ebenfalls Fehler oder Tageslimit erreicht
            Note over L: Kein Negativ-Cache bei Fehlern
            alt veralteter Cache vorhanden
                L-->>G: 200 status SOURCE_UNAVAILABLE, cache STALE, alter Vorschlag
            else kein Cache
                L-->>G: 200 status SOURCE_UNAVAILABLE, suggestion null
            end
        end
    end
    G-->>A: Antwort
    A->>U: Formular vorbefüllt, Jahrgang Pflicht falls vintageCertain false
    U->>A: Daten prüfen, Jahrgang, Menge, Preis, Datum (heute, editierbar)
    A->>G: POST /v1/wines (Idempotency-Key = neue ULID, initialPurchase)
    G->>W: invoke
    W->>D: TransactWriteItems [Put WINE, Put EAN-Zeiger, Put TX]
    alt erfolgreich
        D-->>W: OK
        W-->>A: 201 Created (über G)
    else EAN + Jahrgang existiert schon
        D-->>W: TransactionCanceled (Zeiger ConditionalCheckFailed)
        W-->>A: 409 WINE_ALREADY_EXISTS mit existingWineId
        A->>U: Stattdessen Einkauf zum vorhandenen Wein buchen?
    end
```

**Fehlerfall „externe API nicht erreichbar“** in Kurzform:
- Der Nutzer erhält nach höchstens ca. 8 s eine Antwort mit Status 200 und `SOURCE_UNAVAILABLE`.
- Gibt es einen alten Cache-Eintrag, wird er angezeigt (Serve Stale). Sonst füllt der Nutzer das Formular von Hand aus. Dafür bietet die App „Etikett fotografieren“ an (On-Device-OCR oder 7.2).
- Fehler werden **nicht** negativ gecacht. Der nächste Scan versucht es erneut, sofern der Circuit Breaker nicht `OPEN` ist.

### 7.2 Ablauf „Etikettfoto hochladen“ (optional mit Textract)

```mermaid
sequenceDiagram
    autonumber
    actor U as Nutzer
    participant A as Android-App
    participant G as API Gateway
    participant M as Lambda media
    participant D as DynamoDB
    participant S as S3 weinkeller-prod-media
    participant O as Lambda label-ocr
    participant T as Amazon Textract
    participant Q as SQS ocr-dlq

    U->>A: Foto aufnehmen
    A->>A: auf max. 1600 px skalieren, JPEG Qualität 85
    A->>G: POST /v1/uploads (Idempotency-Key = uploadId)
    G->>M: invoke
    M->>D: PutItem UPLOAD#id status PENDING_UPLOAD
    M->>M: Presigned POST erzeugen (300 s, max 5 MB, image/jpeg)
    M-->>A: 201 url + fields
    A->>S: HTTPS POST multipart direkt an S3 (ohne API Gateway)
    S-->>A: 204 No Content
    S-)O: Event ObjectCreated uploads/id.jpg (asynchron)
    O->>D: UpdateItem status PROCESSING (Bedingung PENDING_UPLOAD oder FAILED)
    O->>S: HeadObject (Typ, Größe)
    O->>T: DetectDocumentText(S3Object)
    T->>S: Bild lesen (mit Rechten der Lambda-Rolle)
    alt erfolgreich
        T-->>O: Blocks (LINE, WORD)
        O->>O: Zeilen filtern, Jahrgang, Name, Erzeuger ableiten
        O->>D: UpdateItem status DONE, ocr
    else vorübergehender Fehler (Throttling)
        T--xO: ThrottlingException
        Note over O: Exception, der Lambda-Service wiederholt (max. 2 Retries)
        Note over O,Q: nach 2 erfolglosen Retries
        O-)Q: On-Failure-Destination (Event + Fehler)
    else dauerhafter Fehler (Bild unlesbar)
        T--xO: UnsupportedDocumentException
        O->>D: UpdateItem status FAILED, error
    end
    loop alle 1,5 s, max. 20 s
        A->>G: GET /v1/uploads/id
        G->>M: invoke
        M->>D: GetItem UPLOAD#id
        M-->>A: status, ocr
    end
    A->>U: Jahrgangskandidaten antippen, Name übernehmen
    A->>G: POST /v1/wines/wineId/photos (uploadId)
    G->>M: invoke
    M->>S: CopyObject uploads/id.jpg nach photos/wineId/photoId.jpg
    M->>D: TransactWriteItems [Update WINE photos, Update UPLOAD]
    M-->>A: 201 photo + Presigned GET (900 s)
```

**Warum Polling statt Push?** Push (FCM über SNS Mobile Push oder WebSockets über API Gateway) bräuchte zusätzliche Dienste und Zustände (Connection-IDs, Device-Tokens). Bei einer erwarteten OCR-Dauer von 1–3 s genügen 2–3 günstige GET-Requests. Minimalismus.

### 7.3 Ablauf „Verkauf buchen“ mit Schutz vor negativem Bestand

```mermaid
sequenceDiagram
    autonumber
    actor U as Nutzer
    participant A as Android-App
    participant G as API Gateway
    participant W as Lambda wines
    participant D as DynamoDB

    U->>A: Verkauf: 2 Flaschen, 19,50 EUR, Datum heute (editierbar)
    A->>A: txId = neue ULID (bleibt bei Wiederholung gleich)
    A->>G: POST /v1/wines/01JF0Q8Z.../transactions (Idempotency-Key = txId)
    G->>W: invoke
    W->>W: validieren (quantity 1..1000, Preis Pflicht bei SALE, Datum nicht in Zukunft)
    W->>D: TransactWriteItems (ClientRequestToken = txId)
    Note over D: [0] Put TX, Bedingung attribute_not_exists(PK)<br/>[1] Update WINE META stockQty = stockQty - 2,<br/>Bedingung stockQty >= 2 AND nicht archiviert
    alt beide Bedingungen erfüllt
        D-->>W: OK (atomar, alles oder nichts)
        W->>D: GetItem WINE META (strongly consistent)
        W-->>A: 201 transaction + stockQty 10
    else Bestand zu klein
        D-->>W: TransactionCanceled, Grund [1] ConditionalCheckFailed, altes Item
        W-->>A: 409 INSUFFICIENT_STOCK available 1, requested 2
        A->>U: Nur noch 1 Flasche vorhanden
    else Wiederholung nach Funkloch (Antwort ging verloren)
        D-->>W: TransactionCanceled, Grund [0] ConditionalCheckFailed
        W->>D: GetItem TX, requestHash vergleichen
        W-->>A: 200 Idempotent-Replayed true (keine Doppelbuchung)
    end
```

**Warum keine Race Condition entsteht:** Die Prüfung `stockQty >= 2` und die Änderung sind **eine** atomare Operation in DynamoDB. Zwei parallele Verkäufe der letzten Flasche können nicht beide erfolgreich sein. Der zweite scheitert an der Bedingung oder bei gleichzeitigem Zugriff mit `TransactionConflict` und wird dann neu bewertet. Ein „erst lesen, dann schreiben“ in der Lambda hätte genau diese Lücke (Time-of-Check to Time-of-Use).

### 7.4 Resilienz gegenüber den externen APIs

| Maßnahme | Konkrete Ausprägung | Zweck |
|---|---|---|
| **Timeouts** | Connect 1 s, Read 2,5 s pro Quelle. Gesamtbudget 8 s (`LOOKUP_DEADLINE_MS`). Lambda-Timeout 10 s. API Gateway max. 30 s. | Jede Ebene hat einen kürzeren Timeout als die darüberliegende. So bricht immer zuerst die innere Ebene sauber ab, statt dass die äußere hart abschneidet. |
| **Retries mit Exponential Backoff + Full Jitter** | max. **1** Retry je Quelle. Wartezeit `random(0, min(1 000 ms, 200 ms × 2^Versuch))`. Nur bei Timeout, Verbindungsfehler, 5xx, 429. **Nie** bei 4xx außer 429. Nur, wenn die Restzeit ≥ 1,5 s ist. | kurzzeitige Störungen überbrücken, ohne den Nutzer lange warten zu lassen. Jitter verhindert synchronisierte Retry-Wellen. |
| **Retry-After respektieren** | Bei 429 mit `Retry-After` ≤ 2 s wird gewartet, sonst kein Retry (Quelle gilt als `ERROR`). | Rate Limits des Anbieters einhalten |
| **Circuit Breaker** | pro Quelle und Ausführungsumgebung: `CLOSED` → nach **3** aufeinanderfolgenden Fehlern `OPEN` für **300 s** (Quelle wird sofort übersprungen) → `HALF_OPEN`: **ein** Probe-Request, bei Erfolg `CLOSED`, bei Fehler wieder `OPEN` | Fail Fast: keine Wartezeit auf einen bekannt kaputten Dienst, Entlastung des Anbieters |
| **Fallback-Kette** | Open Food Facts → UPCitemdb → veralteter Cache → manuelle Eingabe bzw. OCR | Graceful Degradation |
| **Caching (Cache-Aside)** | positive Treffer 180 Tage, negative 7 Tage. Fehler werden nie gecacht. | **Schont die Rate Limits** (UPCitemdb: 100/Tag). Ein erneuter Scan derselben Flasche (Nachkauf) kostet keinen externen Call. |
| **Client-seitiges Rate Limiting** | Token-Bucket für UPCitemdb, 6 Requests/min je Umgebung. Zusätzlich API-Gateway-Routen-Throttling `GET /v1/lookup/{ean}`: 2 rps, Burst 5. | verhindert, dass ein Fehler in der App (Scan-Schleife) das Tageskontingent verbraucht |
| **Bulkhead** | Recherche in einer eigenen Funktion mit eigenem Timeout | Ein hängender externer Dienst bindet keine Ressourcen der Buchungsfunktion |
| **Antwort-Härtung** | Antwort max. 256 KB, JSON-Schema-Prüfung, nur `https`-Bild-URLs übernehmen, Texte kürzen und von Steuerzeichen befreien | OWASP API10 „Unsafe Consumption of APIs“ |
| **Beobachtbarkeit** | Metriken `ExternalLookupFailure`, `ExternalLookupLatency`, Log-Feld `attempts[]`, Alarm ab 5 Fehlern in 15 min | Störungen erkennen, bevor der Nutzer sie meldet |

---

## 8. Storage (S3)

### 8.1 Bucket und Key-Schema

| Eigenschaft | Wert |
|---|---|
| Bucket-Name | `weinkeller-<stage>-media-<AccountId>-<Region>`, z. B. `weinkeller-prod-media-123456789012-eu-central-1`. Account und Region machen den global eindeutigen Namen kollisionsfrei und reproduzierbar. |
| Anzahl | **ein** Bucket pro Stage. Kein separater Bucket für Uploads: Präfix + Lifecycle-Filter genügen. |

| Präfix | Inhalt | Lebensdauer | Beispiel |
|---|---|---|---|
| `uploads/` | temporäre Uploads aus dem Presigned POST, Eingang für OCR | **7 Tage** (Lifecycle) | `uploads/01JF8A3C5E7G9J1K3M5N7P9Q1R.jpg` |
| `photos/<wineId>/` | dem Wein zugeordnete Fotos = **Nutzerdaten** | **unbegrenzt**, keine Lifecycle-Regel | `photos/01JF0Q8Z3K4M5N6P7Q8R9S0T1V/01JF8A4D6F8H0K2M4N6P8R0S2T.jpg` |

Weitere Präfixe gibt es nicht. CSV-Exporte werden direkt als Antwort ausgeliefert (6.2.3) und nicht zwischengespeichert.

### 8.2 Sicherheitseinstellungen

| Einstellung | Wert | Begründung |
|---|---|---|
| **Block Public Access** | alle vier Optionen `true` (BlockPublicAcls, IgnorePublicAcls, BlockPublicPolicy, RestrictPublicBuckets). Im regulären Account zusätzlich auf Account-Ebene. | Fotos sind privat. Zugriff nur über Presigned URLs. |
| Object Ownership | `BucketOwnerEnforced` (ACLs deaktiviert) | Zugriff nur über IAM und Bucket Policy, keine ACL-Fallen |
| **Verschlüsselung** | SSE-S3 (AES-256), Standard für neue Objekte | kostenlos, ohne KMS-Requests. SSE-KMS (`aws/s3` oder CMK) wäre nur für Key-Kontrolle oder Audit nötig. |
| Bucket Policy | `Deny` für alle Requests mit `aws:SecureTransport = false` | erzwingt TLS (Verschlüsselung in transit) |
| **Versionierung** | `Enabled` | Schutz vor versehentlichem Überschreiben oder Löschen. Passt zu „nichts geht verloren“. |
| CORS am Bucket | keine | nativer Client, kein Browser (5.4) |
| Event Notification | `s3:ObjectCreated:*` → `label-ocr`, Filter `uploads/` + `.jpg`. Nur bei `EnableLabelOcr = true`. | direkte Lambda-Notification. EventBridge wäre nur bei mehreren Konsumenten oder komplexen Filtern nötig. |
| Server Access Logging / CloudTrail Data Events | aus | Kosten. Bei einem Ein-Personen-Bucket mit Presigned URLs gibt es keinen Mehrwert. |

### 8.3 Presigned URLs

| Zweck | Verfahren | Gültigkeit | Bedingungen |
|---|---|---|---|
| Upload | **Presigned POST** (signierte Policy) | **300 s** | `content-length-range 1..5 242 880`, `Content-Type = image/jpeg`, exakter `key` |
| Anzeige | Presigned GET | **900 s** | nur das eine Objekt |

**Wichtig (prüfungsrelevant):** Eine Presigned URL gilt höchstens so lange wie die **Credentials, mit denen sie signiert wurde**. Lambda signiert mit den temporären Credentials der Ausführungsrolle (STS-Session-Token). Läuft diese Session ab, wird die URL ungültig, auch wenn `ExpiresIn` länger wäre. Mit 300 bzw. 900 s bleibt man sicher darunter. Eine Presigned URL ist **ein Bearer-Credential**: Sie wird nie geloggt (Abschnitt 12), weder in der App noch im Backend.

Das Muster heißt **Valet Key**: Der Client bekommt einen eng begrenzten, kurzlebigen Schlüssel für genau eine Operation. Die Daten fließen direkt zwischen Client und S3, nicht durch API Gateway oder Lambda. Das spart Kosten und umgeht das Payload-Limit.

### 8.4 Lifecycle-Regeln

| Regel-ID | Filter | Aktion | Begründung |
|---|---|---|---|
| `expire-temporary-uploads` | Prefix `uploads/` | aktuelle Versionen nach **7 Tagen** ablaufen lassen. Nicht aktuelle Versionen nach **1 Tag** endgültig löschen. Abgelaufene Delete-Marker entfernen. | Temporäre Uploads, die nie einem Wein zugeordnet wurden, sind keine Nutzerdaten. Zugeordnete Fotos liegen als Kopie unter `photos/`. |
| `abort-incomplete-multipart` | gesamter Bucket | unvollständige Multipart-Uploads nach **1 Tag** abbrechen | Kostenfalle vermeiden (Teile würden sonst unsichtbar Speicher belegen) |

Für `photos/` gibt es **ausdrücklich keine** Lifecycle-Regel, weder Ablauf noch Transition in eine andere Storage-Klasse. Ein Wechsel nach Glacier wäre bei ca. 100 MB Datenmenge sinnlos (Mindestspeicherdauer, Abrufkosten). S3 Standard bleibt.

---

## 9. Security

### 9.1 Shared Responsibility Model, konkret

AWS verantwortet die **Sicherheit *der* Cloud**, ich die **Sicherheit *in* der Cloud**. Bei Serverless verschiebt sich die Grenze deutlich zu AWS: Betriebssystem, Runtime-Patches und Netzwerk-Infrastruktur entfallen für mich.

| Schicht | AWS | Ich (Betreiber des Weinkellers) |
|---|---|---|
| Physik, Rechenzentrum, Hardware | ✔ Zutritt, Strom, Hardwaretausch | – |
| Virtualisierung / Isolation | ✔ Firecracker-MicroVMs, Mandantentrennung | – |
| Betriebssystem und Runtime | ✔ Patches für Amazon Linux und Python-Runtime (Runtime-Management `Auto`) | Runtime-Version aktuell halten (Deprecation-Termine), eigene Abhängigkeiten patchen (CI-Scan) |
| Managed Services (DynamoDB, S3, Cognito, API GW) | ✔ Verfügbarkeit, Replikation über AZs, Verschlüsselung at rest technisch, TLS-Terminierung, Passwort-Hashing und Token-Signatur in Cognito | Konfiguration: Block Public Access, PITR, Verschlüsselungsoption, Throttling, Cognito-Policy (MFA, Passwortregeln, kein Self-Sign-up) |
| Identität und Zugriff | ✔ IAM-Engine, STS | **Least-Privilege-Policies**, keine langlebigen Keys, Token-Lebensdauer, Nutzerverwaltung |
| Anwendungscode | – | Input-Validierung, Autorisierung, sichere Fehlerbehandlung, kein Logging von Geheimnissen, CSV-Injection-Schutz |
| Daten | – | Klassifizierung (privat, nicht besonders schützenswert), Backups (PITR aktivieren), Aufbewahrung, Region (Datenresidenz) |
| Client (Android-App) | – | sichere Token-Ablage (Android Keystore), nur HTTPS, keine Secrets in der APK |
| Betrieb und Monitoring | ✔ Bereitstellung von CloudWatch, CloudTrail | Alarme definieren, auf Alarme reagieren, Logs auswerten, Kosten überwachen |

### 9.2 IAM: Least Privilege pro Lambda

Kontoplatzhalter in den ARNs: `123456789012`, Region `eu-central-1`, Stage `prod`. Im Template werden `${AWS::AccountId}`, `${AWS::Region}` und `${Stage}` eingesetzt.

Abkürzungen:
- `TBL` = `arn:aws:dynamodb:eu-central-1:123456789012:table/weinkeller-prod`
- `IDX` = `TBL/index/GSI1`
- `BKT` = `arn:aws:s3:::weinkeller-prod-media-123456789012-eu-central-1`

**Gemeinsam für alle Funktionen:**

| Actions | Resource |
|---|---|
| `logs:CreateLogStream`, `logs:PutLogEvents` | `arn:aws:logs:eu-central-1:123456789012:log-group:/aws/lambda/weinkeller-prod-<funktion>:*` |
| `xray:PutTraceSegments`, `xray:PutTelemetryRecords` | `*` (X-Ray unterstützt keine Ressourcen-Einschränkung) |

`logs:CreateLogGroup` wird bewusst **nicht** gewährt. Die Log Groups legt das Template mit Retention an. Eine von Lambda selbst angelegte Log Group hätte unbegrenzte Aufbewahrung (Kostenfalle).

**`lookup`**

| Actions | Resource | Condition |
|---|---|---|
| `dynamodb:Query`, `dynamodb:GetItem`, `dynamodb:PutItem` | `TBL` | `ForAllValues:StringLike dynamodb:LeadingKeys = ["EAN#*"]` |
| `dynamodb:BatchGetItem` | `TBL` | `ForAllValues:StringLike dynamodb:LeadingKeys = ["WINE#*"]` |

**`wines`**

| Actions | Resource | Condition |
|---|---|---|
| `dynamodb:GetItem`, `dynamodb:BatchGetItem`, `dynamodb:Query`, `dynamodb:PutItem`, `dynamodb:UpdateItem`, `dynamodb:ConditionCheckItem` | `TBL` | `LeadingKeys` ∈ `["WINE#*", "EAN#*"]` |
| `dynamodb:Query` | `IDX` | – |
| `dynamodb:DeleteItem` | `TBL` | `LeadingKeys = ["EAN#*"]` (nur Jahrgangs-Zeiger, **nie** `WINE#*`) |
| `s3:GetObject` | `BKT/photos/*` | – (für Presigned GET) |

**`reports`**

| Actions | Resource | Condition |
|---|---|---|
| `dynamodb:Query`, `dynamodb:GetItem` | `TBL`, `IDX` | – (nur lesend) |

**`media`**

| Actions | Resource | Condition |
|---|---|---|
| `dynamodb:GetItem`, `dynamodb:PutItem`, `dynamodb:UpdateItem` | `TBL` | `LeadingKeys` ∈ `["UPLOAD#*", "WINE#*"]` |
| `s3:PutObject` | `BKT/uploads/*`, `BKT/photos/*` | – |
| `s3:GetObject` | `BKT/uploads/*`, `BKT/photos/*` | – |

**`label-ocr`** (nur bei `EnableLabelOcr = true`)

| Actions | Resource | Condition |
|---|---|---|
| `s3:GetObject` | `BKT/uploads/*` | – |
| `textract:DetectDocumentText` | `*` (Textract ohne Ressourcen-Einschränkung) | – |
| `dynamodb:GetItem`, `dynamodb:UpdateItem` | `TBL` | `LeadingKeys = ["UPLOAD#*"]` |
| `sqs:SendMessage` | `arn:aws:sqs:eu-central-1:123456789012:weinkeller-prod-ocr-dlq` | – |

Wichtige Punkte:
- **Keine** Funktion hat `dynamodb:Scan`, `dynamodb:DeleteTable`, `s3:DeleteObject` oder `iam:*`.
- `DeleteItem` existiert nur für technische Zeiger. Damit setzt IAM die Anforderung „Bestandsdaten nie löschen“ durch, nicht bloß der Code.
- **Ressourcenbasierte Policies:** Das Template legt `lambda:InvokeFunction`-Berechtigungen für `apigateway.amazonaws.com` (Quelle: diese API) und `s3.amazonaws.com` (Quelle: dieser Bucket, `aws:SourceAccount`) an. SAM erzeugt sie automatisch aus den `Events`.

**CI-Deploy-Rolle [Account]:**
- `weinkeller-github-deploy`, Trust auf den GitHub-OIDC-Provider mit Bedingung `token.actions.githubusercontent.com:sub = repo:Sommer2019/weinkeller:environment:prod` (bzw. `:dev`).
- Sie darf nur `cloudformation:*` auf `arn:aws:cloudformation:*:123456789012:stack/weinkeller-*`, `s3:*Object` auf den SAM-Artefakt-Bucket und `iam:PassRole` auf die CloudFormation-Service-Rolle `weinkeller-cfn-exec`.
- Die eigentlichen Rechte zum Anlegen der Ressourcen hat nur `weinkeller-cfn-exec`, die CloudFormation annimmt (`sam deploy --role-arn`). Die CI-Identität kann Ressourcen also nur **über das Template** ändern, nie direkt.

**[Lab] Learner Lab mit `LabRole`:**
- Alle fünf Funktionen erhalten `Role: arn:aws:iam::<AccountId>:role/LabRole`. Die oben beschriebenen Rollen entstehen nicht (Condition `CreateIamRoles = false`).
- Die LabRole hat sehr weitreichende Rechte, ähnlich denen des Lab-Nutzers in der Konsole.
- **Least Privilege ist im Lab nicht durchsetzbar.** Jede Funktion könnte z. B. Tabellen löschen oder beliebige Buckets lesen. Der „Blast Radius“ einer kompromittierten Funktion ist das ganze Lab-Konto.
- Kompensation:
  - Im Lab liegen nur Testdaten, keine echten Bestandsdaten.
  - Die Least-Privilege-Policies stehen trotzdem im Template und werden in der CI mit **IAM Access Analyzer Policy Validation** (`aws accessanalyzer validate-policy`, kostenlos) geprüft.
  - Der Code enthält keine Löschpfade für Bestandsdaten.
- In der Klausur ist das ein gutes Beispiel dafür, dass **Security-Controls einer Umgebung von deren Rahmenbedingungen abhängen**.

### 9.3 Authentifizierung und Autorisierung im Detail

**Cognito-Konfiguration**

| Ressource / Einstellung | Wert |
|---|---|
| User Pool | `weinkeller-prod-users`, Feature Plan **Essentials** (bis 10 000 MAU kostenlos **[veränderlich]**) |
| Registrierung | `AllowAdminCreateUserOnly: true` (kein Self-Sign-up). Der einzige Nutzer wird per `aws cognito-idp admin-create-user` angelegt. |
| Anmeldename | E-Mail-Adresse (`UsernameAttributes: [email]`), verifiziert |
| Passwortregel | Mindestlänge 14. Keine erzwungenen Zeichenklassen, weil Länge mehr bringt als Komplexität (NIST SP 800-63B). Temporäres Passwort 3 Tage gültig. |
| MFA | prod `MfaConfiguration: ON`, dev `OPTIONAL` (automatisierter Testnutzer). Nur **TOTP** (Software-Token). Keine SMS (kostenpflichtig, SIM-Swapping). |
| Kontowiederherstellung | nur verifizierte E-Mail |
| E-Mail-Versand | `COGNITO_DEFAULT` (kein SES nötig, geringes Tageslimit reicht für einen Nutzer) |
| Domain | Prefix-Domain `weinkeller-prod-123456789012` → `https://weinkeller-prod-123456789012.auth.eu-central-1.amazoncognito.com` (kostenlos, keine eigene Domain/Zertifikat nötig) |
| App Client | `weinkeller-prod-android`, **public client ohne Secret** (`GenerateSecret: false`, ein Secret in der APK wäre nicht geheim) |
| OAuth | `AllowedOAuthFlows: [code]` (Authorization Code), PKCE (S256) Pflicht für public clients. Scopes `openid`, `email`. Callback `de.robin.wein://auth/callback`, Logout `de.robin.wein://auth/logout`. |
| Explizite Auth-Flows | `ALLOW_REFRESH_TOKEN_AUTH` (Login nur über Managed Login, kein `USER_PASSWORD_AUTH`) |
| Token-Lebensdauer | Access Token **60 min**, ID Token **60 min**, Refresh Token **30 Tage** |
| Sonstiges | `EnableTokenRevocation: true`, `PreventUserExistenceErrors: ENABLED`, `DeletionProtection: ACTIVE` (prod) |

**Login-Ablauf (OAuth 2.0 Authorization Code + PKCE, RFC 7636 / RFC 8252)**
1. Die App erzeugt `code_verifier` (zufällig, 64 Zeichen) und `code_challenge = BASE64URL(SHA256(verifier))`.
2. Die App öffnet mit **AppAuth-Android** einen Custom Tab (System-Browser, **kein WebView**) auf `…/oauth2/authorize?response_type=code&client_id=…&redirect_uri=de.robin.wein://auth/callback&scope=openid+email&code_challenge=…&code_challenge_method=S256&state=<zufall>`.
3. Der Nutzer meldet sich in der **Managed Login**-Seite von Cognito an (Passwort + TOTP). Die App sieht das Passwort nie.
4. Cognito leitet auf `de.robin.wein://auth/callback?code=…&state=…` um. Die App prüft `state`.
5. Die App tauscht den Code an `/oauth2/token` mit `code_verifier` gegen Access, ID und Refresh Token.
6. Die App hält das **Access Token** nur im Speicher. Das **Refresh Token** wird mit einem AES-GCM-Schlüssel im **Android Keystore** verschlüsselt gespeichert (die heutige App macht das schon für NAS-Passwörter).
7. Jeder API-Call sendet `Authorization: Bearer <access_token>`. Bei 401 oder kurz vor `exp` erneuert die App das Token per Refresh Token. Schlägt das fehl → neuer Login (spätestens nach 30 Tagen).
8. Abmelden: `/oauth2/revoke` (widerruft das Refresh Token) + Keystore-Eintrag löschen.

**Prüfung am API Gateway (JWT-Authorizer `CognitoJwt`)**
- `IdentitySource: $request.header.Authorization`
- `Issuer: https://cognito-idp.eu-central-1.amazonaws.com/<UserPoolId>`, z. B. `…/eu-central-1_Ab12Cd34E`
- `Audience: [<AppClientId>]`
- Geprüft werden Signatur (JWKS von Cognito, vom Gateway gecacht), `iss`, `aud` bzw. `client_id`, `exp`, `nbf`. Ungültig → **401, bevor eine Lambda läuft**. Abgelehnte Requests kosten also keine Lambda-Zeit.
- Default-Authorizer für **alle** Routen. Es gibt keine öffentlichen Routen.

**Defense in Depth in der Lambda:**
- Prüfung `token_use == "access"` aus `requestContext.authorizer.jwt.claims`. Das HTTP-API-Gateway akzeptiert sonst auch ID-Tokens.
- `sub` wird geloggt (Nachvollziehbarkeit).

**Autorisierung:** Es gibt genau einen Nutzer, Self-Sign-up ist aus. Ein gültiges Token dieses Pools ist damit gleichbedeutend mit „Eigentümer“, und es gibt keine Rollen und keine Objektrechte. Restrisiko: Legt der Admin versehentlich einen zweiten Cognito-Nutzer an, hätte dieser Vollzugriff. Gegenmaßnahme: Abschnitt 15 (Multi-User mit `ownerId` im Partition Key).

### 9.4 Secrets

**MVP: keine Secrets.**
- Open Food Facts und die UPCitemdb-Trial-API brauchen keinen Key.
- Cognito-IDs (Pool-ID, Client-ID) sind **keine** Geheimnisse.
- Die Kontakt-E-Mail im User-Agent ist ein normaler `String`-Parameter (`/weinkeller/prod/contact-email`). Das Template löst ihn per Dynamic Reference `{{resolve:ssm:…}}` beim Deploy auf.

Für spätere Quellen mit API-Key (z. B. Gemini, kostenpflichtige EAN-APIs):

| | **SSM Parameter Store `SecureString` (gewählt)** | AWS Secrets Manager |
|---|---|---|
| Kosten | Standard-Parameter **kostenlos**, Standard-Durchsatz kostenlos. KMS mit AWS managed key `aws/ssm`: Requests im KMS-Freikontingent **[veränderlich]** | **0,40 USD pro Secret und Monat** + 0,05 USD pro 10 000 API-Calls **[veränderlich]** |
| Rotation | manuell | eingebaut (Lambda-Rotation, für RDS-Passwörter ideal) |
| Cross-Account, Replikation | nein | ja |
| Passend für | statische Drittanbieter-API-Keys | rotierende Datenbank-Credentials |

**Entscheidung:** SSM `SecureString` unter `/weinkeller/<stage>/secrets/<name>`. Die Funktion liest den Wert zur Laufzeit mit Powertools Parameters (`get_parameter(…, decrypt=True, max_age=300)`, 5 min Cache) und nicht als Umgebungsvariable (die wäre in der Konsole und in `GetFunctionConfiguration` im Klartext sichtbar). Rechte: `ssm:GetParameter` auf genau diesen Parameter-ARN plus `kms:Decrypt` mit Bedingung `kms:ViaService = ssm.eu-central-1.amazonaws.com`. Hinweis: CloudFormation kann **keine** `SecureString`-Parameter anlegen. Sie werden einmalig per `aws ssm put-parameter --type SecureString` angelegt (Admin-Prozess, Faktor XII).

### 9.5 Verschlüsselung at rest und in transit

| Komponente | At rest | In transit |
|---|---|---|
| DynamoDB | SSE, AWS owned key (immer aktiv, nicht abschaltbar) | HTTPS-Endpunkt (TLS 1.2+) |
| S3 | SSE-S3 (AES-256) | Bucket Policy erzwingt TLS (`aws:SecureTransport`) |
| CloudWatch Logs | serverseitig verschlüsselt (Service-Key) | TLS |
| SQS DLQ | SSE-SQS (kostenlos) | TLS |
| Cognito | Passwörter gehasht, Tokens signiert (RS256) | Managed Login nur HTTPS |
| API Gateway | – | TLS 1.2+ am Standard-Endpunkt. Plain HTTP wird nicht angeboten. |
| Externe APIs | – | nur `https://`. Zertifikatsprüfung über das CA-Bundle von `certifi`/OS. |
| Android-App | Refresh Token AES-GCM im Keystore | `cleartextTrafficPermitted = false` in der Network Security Config. **Kein** Certificate Pinning: AWS rotiert Zertifikate, und Pinning würde die App ohne Vorwarnung brechen. |

### 9.6 Throttling und Rate Limiting am API Gateway

| Ebene | Rate (rps) | Burst | Zweck |
|---|---|---|---|
| Stage `$default`, Default Route Settings | **10** | **20** | Obergrenze für alle Routen. Begrenzt Kosten und Concurrency (6.4) bei Token-Diebstahl oder App-Fehler. |
| Route `GET /v1/lookup/{ean}` | **2** | **5** | schützt die Rate Limits der externen APIs |
| Route `POST /v1/uploads` | **1** | **5** | begrenzt Upload- und OCR-Kosten |
| Routen `GET /v1/exports/inventory.csv`, `GET /v1/exports/transactions.csv` | **1** | **2** | teuerste Leseoperationen |
| Account-Ebene (AWS-Standard) | 10 000 | 5 000 | **[veränderlich]**, nicht konfiguriert |

HTTP APIs drosseln pro Stage und Route, **nicht pro Client**. Per-Client-Limits gäbe es nur mit REST API + Usage Plans, und die sind bei einem Nutzer nicht nötig. Weitere Deckel sind der DynamoDB-On-Demand-Höchstdurchsatz (4.2), die Upload-Größenbegrenzung (8.3) und AWS Budgets (14.4).

### 9.7 Input-Validierung und OWASP API Security Top 10 (2023)

Die Validierungsregeln stehen in 5.4. Zuordnung zu den OWASP-Risiken:

| Risiko | Bezug und Maßnahme im Weinkeller |
|---|---|
| **API1 Broken Object Level Authorization** | Bei einem Nutzer gibt es kein Fremdobjekt. IDs sind nicht ratbare ULIDs. Für Multi-User vorbereitet: Owner im Partition Key + IAM `LeadingKeys` (Abschnitt 15). |
| **API2 Broken Authentication** | Cognito, kurzlebige JWTs, PKCE, MFA (TOTP), Prüfung am Gateway, kein eigenes Auth-Coding |
| **API3 Broken Object Property Level Authorization** | Pydantic `extra = forbid` (kein Mass Assignment, z. B. von `stockQty` per PATCH). Antwortmodelle mit Whitelist (`requestHash`, Keys und interne Felder werden nie ausgegeben). |
| **API4 Unrestricted Resource Consumption** | Throttling (9.6), Body ≤ 16 KB, `limit` ≤ 200, Upload ≤ 5 MB per POST-Policy, Lambda-Timeouts, DynamoDB-Höchstdurchsatz, Budgets |
| **API5 Broken Function Level Authorization** | Es gibt keine Admin-Endpunkte. Physisches Löschen und Nutzerverwaltung laufen nur per Admin-Skript mit IAM-Rechten. |
| **API6 Unrestricted Access to Sensitive Business Flows** | Rate Limits auf Lookup und Upload, Idempotenz gegen Doppelbuchungen |
| **API7 Server Side Request Forgery** | Das Backend ruft **nur fest konfigurierte Hosts** auf (Allowlist: `world.openfoodfacts.org`, `api.upcitemdb.com`). **Keine** vom Nutzer gelieferten URLs. Das E-Label/QR-Feature der heutigen App lädt beliebige URLs und bleibt deshalb bewusst **in der App** und nicht im Backend. |
| **API8 Security Misconfiguration** | Block Public Access, TLS-Zwang, kein CORS, keine Stacktraces in Fehlern, IaC statt Klickkonfiguration, Linting (`cfn-lint`, Checkov) |
| **API9 Improper Inventory Management** | versionierte API `/v1`, OpenAPI-Dokument im Repo, dev und prod als getrennte Stacks, keine vergessenen Test-Endpunkte |
| **API10 Unsafe Consumption of APIs** | Antworten externer APIs werden validiert, gekürzt (256 KB), bereinigt. Timeouts und Circuit Breaker. Bild-URLs nur `https`. |

---

## 10. Infrastructure as Code

### 10.1 Werkzeugvergleich

| Kriterium | **AWS SAM (gewählt)** | CloudFormation (pur) | Terraform | AWS CDK |
|---|---|---|---|---|
| Sprache | YAML (CFN + Transform `AWS::Serverless-2016-10-31`) | YAML/JSON | HCL | TypeScript/Python, erzeugt CFN |
| Serverless-Komfort | sehr hoch: `AWS::Serverless::Function`, `HttpApi`, Events, `AutoPublishAlias`, `DeploymentPreference` | gering (viele Einzelressourcen) | mittel | hoch (L2/L3-Konstrukte) |
| Lokales Testen | `sam local invoke`, `sam local start-api` (Docker) | nein | nein | über SAM-CLI-Integration |
| State | von CloudFormation verwaltet (serverseitig, kostenlos) | wie SAM | **eigenes State-Backend** (S3 + Locking), State-Drift möglich | wie CFN |
| Rollback | automatisch durch CloudFormation | automatisch | kein automatisches Rollback | automatisch |
| Multi-Cloud | nein | nein | **ja** | nein |
| Learner Lab | **funktioniert** (`sam deploy --resolve-s3` legt nur einen S3-Bucket an, keine IAM-Rolle) | funktioniert | funktioniert (Lab-Credentials laufen nach Sitzungsende ab) | **`cdk bootstrap` scheitert**, weil der Bootstrap-Stack IAM-Rollen anlegt (`iam:CreateRole` verboten) |
| Lernkurve / Overhead | gering | mittel (sehr lang) | mittel | höher (Programmiersprache, Konstrukte, Synth) |

**Entscheidung SAM:** reine AWS-Serverless-App, kurze deklarative Templates, lokales Testen, gleiche Basis (CloudFormation) für Rollback und Change Sets, läuft im Learner Lab. Terraforms Multi-Cloud-Vorteil ist hier wertlos. CDK ist im Lab nicht bootstrapbar.

### 10.2 Parameter, Conditions, Globals

**Parameter**

| Parameter | Typ / erlaubte Werte | dev | prod |
|---|---|---|---|
| `Stage` | `dev` \| `prod` | `dev` | `prod` |
| `DeploymentTarget` | `account` \| `learnerlab` | `account` (Lab: `learnerlab`) | `account` |
| `LabRoleName` | String | `LabRole` | `LabRole` (nur relevant bei `learnerlab`) |
| `EnableLabelOcr` | `true` \| `false` | `true` | `false` |
| `MfaMode` | `ON` \| `OPTIONAL` | `OPTIONAL` (CI-Testnutzer ohne MFA) | `ON` |
| `AlarmEmail` | String (E-Mail) | aus der GitHub-Actions-Variable `ALARM_EMAIL` | aus der GitHub-Actions-Variable `ALARM_EMAIL` |
| `LogRetentionDays` | Number | `7` | `30` |
| `MonthlyBudgetUsd` | Number | `5` | `5` |
| `ContactEmailParam` | `AWS::SSM::Parameter::Value<String>` | `/weinkeller/dev/contact-email` | `/weinkeller/prod/contact-email` |
| `TableNameOverride` | String, Standard leer | leer | leer (nur im Restore-Fall gesetzt, Abschnitt 13) |
| `DeploymentStrategy` | `AllAtOnce` \| `Canary10Percent5Minutes` | `AllAtOnce` | `AllAtOnce` (Begründung 11.3) |

**Conditions**
- `IsProd`: `Stage = prod`
- `IsDev`: `Stage = dev`
- `CreateIamRoles`: `DeploymentTarget = account`
- `IsLearnerLab`: `DeploymentTarget = learnerlab`
- `OcrEnabled`: `EnableLabelOcr = true`
- `CreateBudget`: `CreateIamRoles AND IsProd`. Budgets sind im Lab ggf. nicht verfügbar. Ein Budget ohne Kostenfilter gilt für den ganzen Account und deckt den dev-Stack mit ab. Würden beide Stacks es anlegen, schlüge der zweite Deploy fehl, weil `BudgetName` pro Account eindeutig sein muss.
- `CreateOcrDlqAlarm`: `IsProd AND OcrEnabled`
- `UseGradualDeploy`: `CreateIamRoles AND DeploymentStrategy ≠ AllAtOnce`
- `UseOwnTable`: `TableNameOverride = ""`. Steuert nur, welche Tabelle die Funktionen nutzen: `TABLE_NAME = !If [UseOwnTable, !Ref WeinkellerTable, !Ref TableNameOverride]`, die IAM-ARNs entsprechend. Die Tabellenressource selbst bleibt immer im Stack.

**Globals (Function):** `Runtime: python3.13`, `Architectures: [arm64]`, `MemorySize: 256`, `Timeout: 6`, `Tracing: Active`, `AutoPublishAlias: live`, `Layers: [!Ref SharedLayer]`, `LoggingConfig` (JSON/INFO/WARN), `Environment.Variables` (gemeinsame Variablen aus 6.1), `Tags: {app: weinkeller, stage: !Ref Stage}`.

### 10.3 Ressourcenliste des Templates

| Logischer Name | Typ | Wichtigste Properties |
|---|---|---|
| `WeinkellerTable` | `AWS::DynamoDB::Table` | `TableName: weinkeller-${Stage}`, Keys `PK`/`SK` (S), GSI `GSI1` (`GSI1PK`/`GSI1SK`, Projection ALL), `BillingMode: PAY_PER_REQUEST`, `OnDemandThroughput {MaxReadRequestUnits: 1000, MaxWriteRequestUnits: 100}`, `PointInTimeRecoverySpecification {PointInTimeRecoveryEnabled: true, RecoveryPeriodInDays: 35}`, `SSESpecification` Standard (AWS owned), `DeletionProtectionEnabled: !If [IsProd, true, false]`, `DeletionPolicy: Retain`, `UpdateReplacePolicy: Retain` |
| `MediaBucket` | `AWS::S3::Bucket` | `BucketName: weinkeller-${Stage}-media-${AWS::AccountId}-${AWS::Region}`, `PublicAccessBlockConfiguration` (4 × true), `OwnershipControls: BucketOwnerEnforced`, `BucketEncryption: AES256`, `VersioningConfiguration: Enabled`, `LifecycleConfiguration` (Regeln aus 8.4), `DeletionPolicy: Retain`. Die `NotificationConfiguration` ergänzt SAM aus dem S3-Event der `LabelOcrFunction`. |
| `MediaBucketPolicy` | `AWS::S3::BucketPolicy` | Deny bei `aws:SecureTransport = false` |
| `UserPool` | `AWS::Cognito::UserPool` | `UserPoolName: weinkeller-${Stage}-users`, `UserPoolTier: ESSENTIALS`, `AdminCreateUserConfig.AllowAdminCreateUserOnly: true`, `UsernameAttributes: [email]`, `AutoVerifiedAttributes: [email]`, `Policies.PasswordPolicy.MinimumLength: 14`, `MfaConfiguration: !Ref MfaMode`, `EnabledMfas: [SOFTWARE_TOKEN_MFA]`, `AccountRecoverySetting: verified_email`, `DeletionProtection: !If [IsProd, ACTIVE, INACTIVE]`, `DeletionPolicy: Retain` |
| `UserPoolDomain` | `AWS::Cognito::UserPoolDomain` | `Domain: weinkeller-${Stage}-${AWS::AccountId}`, `ManagedLoginVersion: 2` |
| `AndroidAppClient` | `AWS::Cognito::UserPoolClient` | `ClientName: weinkeller-${Stage}-android`, `GenerateSecret: false`, `AllowedOAuthFlowsUserPoolClient: true`, `AllowedOAuthFlows: [code]`, `AllowedOAuthScopes: [openid, email]`, `CallbackURLs: [de.robin.wein://auth/callback]`, `LogoutURLs: [de.robin.wein://auth/logout]`, `SupportedIdentityProviders: [COGNITO]`, `ExplicitAuthFlows: [ALLOW_REFRESH_TOKEN_AUTH]`, `AccessTokenValidity: 60`, `IdTokenValidity: 60`, `RefreshTokenValidity: 30`, `TokenValidityUnits {AccessToken: minutes, IdToken: minutes, RefreshToken: days}`, `EnableTokenRevocation: true`, `PreventUserExistenceErrors: ENABLED` |
| `CiTestClient` | `AWS::Cognito::UserPoolClient` | Condition `IsDev`. `ClientName: weinkeller-dev-ci`, `GenerateSecret: false`, `ExplicitAuthFlows: [ALLOW_ADMIN_USER_PASSWORD_AUTH, ALLOW_REFRESH_TOKEN_AUTH]`, Access Token 15 min. Nur für Integrationstests: Die Pipeline holt sich per `admin-initiate-auth` ein Token für den dev-Testnutzer. In prod existiert der Client nicht. |
| `ManagedLoginBranding` | `AWS::Cognito::ManagedLoginBranding` | `UseCognitoProvidedValues: true`, `ClientId: !Ref AndroidAppClient` |
| `HttpApi` | `AWS::Serverless::HttpApi` | `Name: weinkeller-${Stage}-api`, `StageName: $default`, `Auth.Authorizers.CognitoJwt {IdentitySource: $request.header.Authorization, JwtConfiguration {issuer: https://cognito-idp.${AWS::Region}.amazonaws.com/${UserPool}, audience: [!Ref AndroidAppClient, in dev zusätzlich !Ref CiTestClient]}}`, `Auth.DefaultAuthorizer: CognitoJwt`, `DefaultRouteSettings {ThrottlingRateLimit: 10, ThrottlingBurstLimit: 20, DetailedMetricsEnabled: false}`, `RouteSettings` (9.6), `AccessLogSettings {DestinationArn: ApiAccessLogGroup, Format: JSON aus 12.1}`, `DisableExecuteApiEndpoint: false` |
| `ApiAccessLogGroup` | `AWS::Logs::LogGroup` | `LogGroupName: /aws/apigateway/weinkeller-${Stage}-access`, `RetentionInDays: !Ref LogRetentionDays` |
| `SharedLayer` | `AWS::Serverless::LayerVersion` | `LayerName: weinkeller-${Stage}-shared`, `ContentUri: src/shared/`, `CompatibleRuntimes: [python3.13]`, `CompatibleArchitectures: [arm64]`, `Metadata.BuildMethod: python3.13`, `Metadata.BuildArchitecture: arm64`, `RetentionPolicy: Retain` |
| `LookupFunction` | `AWS::Serverless::Function` | `FunctionName: weinkeller-${Stage}-lookup`, `CodeUri: src/lookup/`, `Timeout: 10`, `Role: !If [CreateIamRoles, !GetAtt LookupFunctionRole.Arn, LabRoleArn]`, Env (6.2.1), `Events: GET /v1/lookup/{ean}` (HttpApi), `LoggingConfig.LogGroup: !Ref LookupLogGroup` |
| `WinesFunction` | `AWS::Serverless::Function` | `weinkeller-${Stage}-wines`, `CodeUri: src/wines/`, `Timeout: 6`, Events E2–E12 (11 HttpApi-Events), Env (6.2.2) |
| `ReportsFunction` | `AWS::Serverless::Function` | `weinkeller-${Stage}-reports`, `CodeUri: src/reports/`, `MemorySize: 512`, `Timeout: 10`, Events E13–E15 |
| `MediaFunction` | `AWS::Serverless::Function` | `weinkeller-${Stage}-media`, `CodeUri: src/media/`, Events E16–E19, Env `OCR_ENABLED: !If [OcrEnabled, "true", "false"]` |
| `LabelOcrFunction` | `AWS::Serverless::Function` | Condition `OcrEnabled`. `weinkeller-${Stage}-label-ocr`, `CodeUri: src/label_ocr/`, `Timeout: 30`, `Events.UploadCreated {Type: S3, Bucket: !Ref MediaBucket, Events: s3:ObjectCreated:*, Filter.S3Key.Rules: [prefix uploads/, suffix .jpg]}`, `EventInvokeConfig {MaximumRetryAttempts: 2, MaximumEventAgeInSeconds: 3600, DestinationConfig.OnFailure {Type: SQS, Destination: !GetAtt OcrDeadLetterQueue.Arn}}` |
| `OcrDeadLetterQueue` | `AWS::SQS::Queue` | Condition `OcrEnabled`. `QueueName: weinkeller-${Stage}-ocr-dlq`, `MessageRetentionPeriod: 1209600` (14 Tage), `SqsManagedSseEnabled: true` |
| `LookupLogGroup`, `WinesLogGroup`, `ReportsLogGroup`, `MediaLogGroup`, `LabelOcrLogGroup` | `AWS::Logs::LogGroup` | `/aws/lambda/weinkeller-${Stage}-<fn>`, `RetentionInDays: !Ref LogRetentionDays` (OCR mit Condition) |
| `LookupFunctionRole`, `WinesFunctionRole`, `ReportsFunctionRole`, `MediaFunctionRole`, `LabelOcrFunctionRole` | `AWS::IAM::Role` | Condition `CreateIamRoles` (OCR zusätzlich `OcrEnabled`). Trust `lambda.amazonaws.com`, Inline-Policies aus 9.2. |
| `AlarmTopic` | `AWS::SNS::Topic` | `TopicName: weinkeller-${Stage}-alarms`. Topic Policy erlaubt `cloudwatch.amazonaws.com` und `budgets.amazonaws.com` Publish. |
| `AlarmEmailSubscription` | `AWS::SNS::Subscription` | `Protocol: email`, `Endpoint: !Ref AlarmEmail` (muss einmal per Link bestätigt werden) |
| `AlarmTopicPolicy` | `AWS::SNS::TopicPolicy` | Publish für CloudWatch und Budgets |
| `Api5xxAlarm`, `ApiLatencyAlarm`, `Api4xxSpikeAlarm`, `LambdaErrorsAlarm`, `LambdaThrottlesAlarm`, `ExternalLookupFailureAlarm`, `DynamoDbThrottleAlarm`, `OcrDlqAlarm` | `AWS::CloudWatch::Alarm` | Condition `IsProd`: Alarme gibt es nur in prod, damit das Free-Tier-Kontingent von 10 Alarm-Metriken reicht (12.4, 14.2). `OcrDlqAlarm` mit Condition `CreateOcrDlqAlarm`. Werte aus 12.4. `AlarmActions`/`OKActions: [!Ref AlarmTopic]`. |
| `OpsDashboard` | `AWS::CloudWatch::Dashboard` | `DashboardName: weinkeller-${Stage}`, Widgets aus 12.5 |
| `MonthlyBudget` | `AWS::Budgets::Budget` | Condition `CreateBudget`. `BudgetName: weinkeller-monthly`, `BudgetType: COST`, `TimeUnit: MONTHLY`, `BudgetLimit: 5 USD`. Benachrichtigungen: `ACTUAL > 20 %` (1 USD), `ACTUAL > 100 %`, `FORECASTED > 100 %` → E-Mail + SNS. |

**Zirkuläre Abhängigkeit vermeiden:** Bucket → Notification → Funktion → Rolle → Bucket-ARN wäre ein Zyklus. Deshalb referenzieren alle Policies den Bucket **nicht** per `!GetAtt MediaBucket.Arn`, sondern per `!Sub` aus dem deterministischen Namen (`arn:aws:s3:::weinkeller-${Stage}-media-${AWS::AccountId}-${AWS::Region}/uploads/*`). **[Annahme]** SAM überträgt die Condition `OcrEnabled` der Funktion auf die erzeugte Notification und Permission. Falls der Transform das nicht sauber abbildet, gibt es einen Fallback: Am Bucket wird `EventBridgeConfiguration.EventBridgeEnabled: true` gesetzt, und die Funktion bekommt ein `EventBridgeRule`-Event (`source: aws.s3`, `detail-type: Object Created`, Key-Präfix `uploads/`). Dann kennt der Bucket keine Konsumenten mehr, und die Regel entsteht nur zusammen mit der bedingten Funktion.

**Implizite Ressourcen, die SAM erzeugt** (zur Einordnung):
- je Funktion `AWS::Lambda::Version` und `AWS::Lambda::Alias` (`live`)
- `AWS::Lambda::Permission` für API Gateway und für S3 (OCR-Event)
- die `NotificationConfiguration` am `MediaBucket`
- `AWS::ApiGatewayV2::Api`, `Stage`, `Authorizer`, je Route `Route` + `Integration`
- bei `UseGradualDeploy` zusätzlich `AWS::CodeDeploy::Application` + `DeploymentGroup` und eine CodeDeploy-Service-Rolle

### 10.4 Projektstruktur (im Repo `Sommer2019/weinkeller`)

```text
weinkeller/
├── app/                          # Android-App (bestehend), später: API-Client + AppAuth
├── desktop/                      # Windows-App (bestehend)
├── backend/
│   ├── template.yaml             # SAM-Template (einzige Quelle der Infrastruktur)
│   ├── samconfig.toml            # Deploy-Profile [dev] und [prod]
│   ├── openapi/
│   │   └── weinkeller-v1.yaml    # API-Vertrag (Doku + Contract-Tests)
│   ├── src/
│   │   ├── shared/               # Lambda Layer
│   │   │   ├── requirements.txt  # powertools, pydantic, boto3, urllib3 (gepinnt, mit Hashes)
│   │   │   └── python/weinkeller_shared/
│   │   │       ├── models.py     # Pydantic-Modelle (Request/Response)
│   │   │       ├── keys.py       # PK/SK/GSI-Builder
│   │   │       ├── fifo.py       # FIFO-Bewertung
│   │   │       ├── problems.py   # RFC-9457-Fehler
│   │   │       ├── ids.py        # ULID-Prüfung, EAN-Prüfziffer
│   │   │       └── metrics.py    # Metriknamen (EMF)
│   │   ├── lookup/
│   │   │   ├── app.py            # Handler + Routing
│   │   │   ├── sources/open_food_facts.py
│   │   │   ├── sources/upcitemdb.py
│   │   │   ├── resilience.py     # Timeout, Retry, Circuit Breaker, Token-Bucket
│   │   │   └── normalize.py      # Farbe, Rebsorte, Region, Jahrgang
│   │   ├── wines/app.py, transactions.py, wines.py
│   │   ├── reports/app.py, summary.py, csv_export.py
│   │   ├── media/app.py
│   │   └── label_ocr/app.py, label_parser.py
│   ├── tests/
│   │   ├── unit/                 # pytest + moto, Hypothesis für FIFO/Bestand
│   │   ├── integration/          # gegen den echten dev-Stack
│   │   └── events/               # Beispiel-Events für sam local invoke
│   ├── scripts/                  # Admin-Prozesse (Faktor XII)
│   │   ├── create_user.sh
│   │   ├── import_xlsx.py        # Altbestand aus der Excel-Datei übernehmen
│   │   ├── backup_on_demand.sh
│   │   ├── restore_pitr.sh
│   │   └── purge_wine.py         # physisches Löschen nur mit Bestätigung
│   ├── pyproject.toml            # ruff, mypy, pytest, coverage
│   └── requirements-dev.txt
└── .github/workflows/
    ├── android.yml               # bestehend
    └── backend.yml               # neu: Pipeline aus Abschnitt 11
```

### 10.5 Stages und Outputs

**Stages:** zwei getrennte CloudFormation-Stacks `weinkeller-dev` und `weinkeller-prod` aus **demselben** Template. Im regulären Account liegen idealerweise zwei Accounts unter AWS Organizations (Isolation, getrennte Budgets). Für das Studienprojekt reicht ein Account mit zwei Stacks, weil die Namen durch `${Stage}` getrennt sind. Im Learner Lab gibt es nur `dev`.

`samconfig.toml` (beschrieben, kein vollständiges File):
- `[dev.deploy.parameters]`: `stack_name = "weinkeller-dev"`, `region = "eu-central-1"` (Lab: `us-east-1`), `resolve_s3 = true`, `capabilities = "CAPABILITY_IAM"`, `confirm_changeset = false`, `parameter_overrides = "Stage=dev DeploymentTarget=account EnableLabelOcr=true LogRetentionDays=7"`. `AlarmEmail` steht bewusst **nicht** in der eingecheckten Datei (keine personenbezogenen Daten im Repo). Die Pipeline hängt `AlarmEmail=${{ vars.ALARM_EMAIL }}` an die Overrides an, lokal übergibt man sie per `--parameter-overrides`.
- `[prod.deploy.parameters]`: `stack_name = "weinkeller-prod"`, `confirm_changeset = true` (lokal), `parameter_overrides = "Stage=prod … EnableLabelOcr=false LogRetentionDays=30"`, `role_arn` = CloudFormation-Service-Rolle (CI)

**Outputs**

| Output | Beispielwert | Verwendung |
|---|---|---|
| `ApiUrl` | `https://k7x2m9q4ab.execute-api.eu-central-1.amazonaws.com` | App-BuildConfig `API_BASE_URL` |
| `UserPoolId` | `eu-central-1_Ab12Cd34E` | Admin-Skripte, Issuer |
| `UserPoolClientId` | `3n4b5c6d7e8f9g0h1i2j3k4l5m` | App-BuildConfig `COGNITO_CLIENT_ID` |
| `CognitoDomainUrl` | `https://weinkeller-prod-123456789012.auth.eu-central-1.amazoncognito.com` | App-BuildConfig `COGNITO_DOMAIN` |
| `MediaBucketName` | `weinkeller-prod-media-123456789012-eu-central-1` | Admin-Skripte |
| `TableName` | `weinkeller-prod` | Admin-Skripte, Restore |
| `AlarmTopicArn` | `arn:aws:sns:eu-central-1:123456789012:weinkeller-prod-alarms` | Erweiterungen |
| `DashboardUrl` | `https://eu-central-1.console.aws.amazon.com/cloudwatch/home?region=eu-central-1#dashboards/dashboard/weinkeller-prod` | Betrieb |

### 10.6 Deploy-Ablauf Schritt für Schritt

**Einmalige Vorbereitung**
1. Werkzeuge installieren: AWS CLI v2, SAM CLI, Python 3.13, Docker (für `sam build --use-container`. `pydantic-core` hat nativen Code und braucht ein arm64-Linux-Wheel.)
2. Anmelden:
   - [Account] `aws configure sso` (IAM Identity Center, kurzlebige Credentials)
   - [Lab] im Learner Lab „AWS Details“ → `aws_access_key_id`, `aws_secret_access_key`, `aws_session_token` in `~/.aws/credentials` übernehmen (läuft nach ca. 4 h ab)
3. Kontakt-Parameter anlegen: `aws ssm put-parameter --name /weinkeller/prod/contact-email --type String --value <Projekt-Mail>`

**Jeder Deploy (lokal, CI macht dasselbe)**
1. `sam validate --lint`: Syntax und cfn-lint.
2. `sam build --use-container`: baut Layer und Funktionen für arm64 nach `.aws-sam/build`.
3. Erstmalig `sam deploy --guided --config-env dev`, danach `sam deploy --config-env dev`. SAM lädt die Artefakte in den Bucket von `aws-sam-cli-managed-default`, erstellt ein **Change Set**, zeigt es an und führt es aus.
4. Lab-Variante: `sam deploy --config-env dev --parameter-overrides DeploymentTarget=learnerlab --region us-east-1`.
5. Stack-Outputs lesen: `aws cloudformation describe-stacks --stack-name weinkeller-dev --query "Stacks[0].Outputs"`.

**Nach dem ersten Deploy (Admin-Prozesse)**
1. SNS-Bestätigungsmail anklicken.
2. Nutzer anlegen: `backend/scripts/create_user.sh`. Das Skript ruft `aws cognito-idp admin-create-user --user-pool-id <UserPoolId> --username <mail> --user-attributes Name=email,Value=<mail> Name=email_verified,Value=true` auf. Beim ersten Login erzwingt Cognito den Passwortwechsel und die TOTP-Einrichtung.
3. Optional den Altbestand importieren: `python backend/scripts/import_xlsx.py --file Weinkeller.xlsx --table weinkeller-prod`. Das Skript liest die Blätter „Weine“ und „Bewegungen“ und schreibt per `TransactWriteItems` (Wein + Zeiger + Buchungen) mit denselben Regeln wie die API.
4. App-Build: Die CI des Android-Projekts liest die Outputs und setzt sie als `BuildConfig`-Felder je Flavor (`dev`, `prod`).

**Smoke-Test:** Login → `GET /v1/wines` → 200 → Testwein anlegen (dev) → Verkauf über Bestand → 409 erwartet.

### 10.7 Rollback-Verhalten von CloudFormation

- **Atomarer Stack-Update:** Schlägt das Anlegen oder Ändern einer Ressource fehl, rollt CloudFormation **automatisch** alle Änderungen des Updates zurück (`UPDATE_ROLLBACK_IN_PROGRESS` → `UPDATE_ROLLBACK_COMPLETE`). Der Stack steht danach wieder auf dem letzten funktionierenden Stand.
- **Erstes Anlegen fehlgeschlagen** → `ROLLBACK_COMPLETE`. Der Stack ist nicht mehr aktualisierbar und muss gelöscht werden (`sam delete`). Tabelle und Bucket bleiben dank `Retain` erhalten.
- **`UPDATE_ROLLBACK_FAILED`** (z. B. weil eine Ressource außerhalb von CloudFormation geändert wurde, Drift) → Ursache beheben und `aws cloudformation continue-update-rollback` (ggf. mit `--resources-to-skip`).
- **Debuggen in dev:** `sam deploy --disable-rollback` lässt fehlgeschlagene Ressourcen stehen. **Nie in prod.**
- **Change Sets** zeigen vor dem Ausführen, ob eine Ressource **ersetzt** wird (`Replacement: True`). Kritisch ist das bei der Tabelle, z. B. bei geändertem Key-Schema oder Tabellennamen. Schutz:
  1. Prüfung „kein Replacement der Tabelle“ in der Pipeline
  2. `DeletionPolicy`/`UpdateReplacePolicy: Retain`
  3. Deletion Protection
  4. Stack Policy, die `Update:Replace` und `Update:Delete` auf `WeinkellerTable`, `MediaBucket` und `UserPool` verbietet (einmalig per `aws cloudformation set-stack-policy`)
- **Code-Rollback** (Anwendungsfehler ohne Infrastrukturfehler): Den vorherigen Git-Tag erneut deployen (Release-Artefakte sind unveränderlich), oder in einer akuten Lage den Alias `live` per `aws lambda update-alias --function-version <n-1>` zurückstellen. Abschnitt 11.3 beschreibt den automatisierten Weg über CodeDeploy.

---

## 11. CI/CD

### 11.1 Werkzeugwahl

| | **GitHub Actions (gewählt)** | AWS CodePipeline + CodeBuild |
|---|---|---|
| Kosten | im Rahmen der Freiminuten des Repos (privat: 2 000 min/Monat, öffentlich: unbegrenzt) **[veränderlich]** | CodePipeline V2 pro Aktionsminute, CodeBuild-Freikontingent begrenzt **[veränderlich]** |
| Integration | Code, PRs und Android-Pipeline sind bereits auf GitHub | zusätzliche Verbindung zu GitHub (CodeStar Connection) |
| AWS-Zugang | [Account] OIDC-Federation, keine langlebigen Keys. [Lab] temporäre Lab-Credentials als Environment-Secret. | Service-Rollen nötig, im Lab nur LabRole |
| Ökosystem | fertige Actions (setup-python, setup-sam, configure-aws-credentials), Dependabot, Environments mit Freigabe | AWS-nativ, aber mehr Konfiguration |

**Entscheidung:** GitHub Actions, Workflow `.github/workflows/backend.yml`. Er läuft nur bei Änderungen unter `backend/**` oder am Workflow selbst. Eine `concurrency`-Gruppe je Environment verhindert parallele Deploys.

### 11.2 Pipeline

```mermaid
flowchart LR
    PR["Push / Pull Request<br/>Pfad backend/**"] --> LINT["1 Lint<br/>ruff, mypy --strict,<br/>sam validate --lint"]
    LINT --> TEST["2 Test<br/>pytest + moto,<br/>Hypothesis, Coverage ≥ 85 %"]
    LINT --> SEC["3 Security-Scan<br/>pip-audit, bandit,<br/>checkov, gitleaks,<br/>Access Analyzer"]
    TEST --> BUILD["4 Build<br/>sam build --use-container<br/>sam package → packaged.yaml"]
    SEC --> BUILD
    BUILD -->|"nur main"| DEV["5 Deploy dev<br/>sam deploy --config-env dev<br/>+ Integrationstests"]
    DEV -->|"Tag backend-v* +<br/>manuelle Freigabe"| PROD["6 Deploy prod<br/>gleiches Artefakt<br/>+ Smoke-Test"]
```

| Stage | Trigger | Werkzeuge und Schritte | Gate (Abbruch bei …) |
|---|---|---|---|
| **1 Lint** | jeder Push/PR | `ruff check`, `ruff format --check`, `mypy --strict src/`, `sam validate --lint` (cfn-lint), `actionlint` | jedem Befund |
| **2 Test** | jeder Push/PR | `pytest tests/unit` mit **moto** (DynamoDB/S3-Mocks). Property-Based-Tests mit **Hypothesis** für die Invarianten „Bestand nie negativ“ und „FIFO-Restwert + Einstand Abgänge = Summe Einkäufe“. Tests für die Normalisierung mit echten, anonymisierten OFF-Antworten. | fehlschlagendem Test, Coverage < 85 % |
| **3 Security-Scan** | jeder Push/PR | **Dependencies:** `pip-audit -r src/shared/requirements.txt --strict` (OSV/PyPI-Advisories). **SAST:** `bandit -r src -ll`. **IaC:** `checkov -f template.yaml` (z. B. Bucket verschlüsselt, Public Access blockiert, Log-Retention gesetzt). **Secrets:** `gitleaks detect`. **IAM:** die Inline-Policies mit `aws accessanalyzer validate-policy` prüfen (nur mit AWS-Zugang, also nicht für PRs aus Forks). | Befund mit Schwere HIGH/CRITICAL. Ausnahmen nur über eine dokumentierte Suppression im Repo. |
| **4 Build** | jeder Push/PR | `sam build --use-container` (arm64-Wheels). Auf `main` zusätzlich `sam package --output-template-file packaged.yaml`, Upload als Workflow-Artefakt. | Build-Fehler |
| **5 Deploy dev** | Push auf `main` | GitHub Environment `dev`. AWS-Credentials: [Account] OIDC-Rolle `weinkeller-github-deploy-dev`, [Lab] Secrets `AWS_ACCESS_KEY_ID`/`AWS_SECRET_ACCESS_KEY`/`AWS_SESSION_TOKEN`. Dann `sam deploy --template-file packaged.yaml --config-env dev --no-fail-on-empty-changeset`. Danach `pytest tests/integration` gegen den dev-Stack (Token per `admin-initiate-auth` über `weinkeller-dev-ci`): Wein anlegen, kaufen, verkaufen, 409 bei Überverkauf, Storno, Export, Archivieren. | Deploy- oder Testfehler |
| **6 Deploy prod** | Tag `backend-v*` (z. B. `backend-v1.4.0`) | GitHub Environment `prod` mit **Required Reviewer** (manuelle Freigabe). **Dasselbe** `packaged.yaml` wie in dev (Build once, deploy many, 12-Factor V). `sam deploy --config-env prod`. Smoke-Test: (a) `GET /v1/wines` ohne Token → **401** erwartet (Gateway und Authorizer leben), (b) `sam remote invoke ReportsFunction --stack-name weinkeller-prod --event-file tests/events/summary.json` → 200 (nur lesend), (c) 10 min nach dem Deploy sind alle Alarme `OK`. | Fehler → Rollback nach 10.7 bzw. 11.3 |

Zusätzlich:
- **Dependabot** für `pip` und `github-actions`, wöchentlich.
- Branch Protection auf `main`: Stages 1–4 müssen grün sein.
- **[Lab]** Die Lab-Credentials laufen nach ca. 4 h ab. Stage 5 ist dort nur per `workflow_dispatch` startbar, nachdem die Secrets aktualisiert wurden. Continuous Deployment im eigentlichen Sinn ist im Lab daher nicht möglich.

### 11.3 Deployment-Strategie für Lambda

**Mechanik:**
- `AutoPublishAlias: live` veröffentlicht bei jeder Codeänderung eine neue, **unveränderliche Version** (`1`, `2`, `3` …). Die API-Integration zeigt auf den **Alias** `live`, nicht auf `$LATEST`.
- Ein Alias kann Traffic **gewichtet** auf zwei Versionen verteilen (`AdditionalVersionWeights`).
- **CodeDeploy** (über SAM `DeploymentPreference`) verschiebt diese Gewichte schrittweise, überwacht dabei CloudWatch-Alarme und setzt bei Alarm automatisch zurück. Optional laufen **PreTraffic/PostTraffic-Hooks**: Lambda-Funktionen, die die neue Version testen, bevor bzw. nachdem Traffic umgeschaltet wird.

| Strategie | Ablauf | Pro | Contra |
|---|---|---|---|
| **AllAtOnce** | Alias sofort zu 100 % auf die neue Version | einfach, schnell, kein CodeDeploy nötig | Fehler treffen sofort alle Requests |
| **Canary** (z. B. `Canary10Percent5Minutes`) | 10 % für 5 min, dann 100 % | Fehler treffen nur einen Teil, automatisches Rollback bei Alarm | braucht **genug Traffic** im Canary-Fenster, CodeDeploy + Service-Rolle |
| **Linear** (z. B. `Linear10PercentEvery1Minute`) | +10 % pro Minute | sehr behutsam | dauert länger, ebenfalls trafficabhängig |
| **Blue/Green** (Vorlesung) | zwei vollständige Umgebungen, 100 % Umschaltung | sofortiges Zurückschalten | bei Lambda ergibt sich das von selbst: Alte und neue **Version** existieren parallel, der Alias ist der Umschalter |

**Entscheidung: `AllAtOnce` in dev und prod.**
1. **Statistik:** Bei ca. 50 Requests/Tag landen im 5-minütigen Canary-Fenster mit 10 % rechnerisch **0,02 Requests**. Ein Canary liefert also **kein Signal** und verzögert nur.
2. **[Lab]** CodeDeploy bräuchte eine Service-Rolle. Die kann man im Lab nicht anlegen.
3. Das Risiko wird stattdessen über Integrationstests in dev, den Smoke-Test in prod und das sofortige Rollback auf die vorherige Version abgefangen. Faktisch ist das **Blue/Green auf Funktionsebene**: Der Alias wird zurückgestellt, die alte Version existiert unverändert weiter.

**Option [Account]:** `DeploymentStrategy = Canary10Percent5Minutes` aktiviert `DeploymentPreference` mit
- `Alarms: [Api5xxAlarm, LambdaErrorsAlarm]`
- einem **PreTraffic-Hook** `weinkeller-prod-pretraffic`, der die neue Version direkt mit synthetischen, lesenden Events aufruft.

Erst mit dem Hook entsteht auch ohne Nutzertraffic ein echtes Signal. Sinnvoll ist das bei mehreren Nutzern oder wenn das Deployment-Konzept demonstriert werden soll.

---

## 12. Observability

Die drei Säulen der Observability sind **Logs, Metriken und Traces**, dazu Alarme und ein Dashboard.

### 12.1 Logging

**Strukturiertes JSON-Logging** mit dem Powertools Logger. Lambda-Systemlogs ebenfalls als JSON (`LogFormat: JSON`). Beispielzeile (`wines`, Verkauf):
```json
{
  "timestamp": "2026-12-08T18:42:11.187Z",
  "level": "INFO",
  "service": "weinkeller",
  "stage": "prod",
  "function_name": "weinkeller-prod-wines",
  "function_request_id": "6f1d0a8e-3c2b-4b7e-9f55-0c1e2d3a4b5c",
  "cold_start": false,
  "xray_trace_id": "1-6756e8c3-4f0b3c2a1d9e8f7a6b5c4d3e",
  "correlation_id": "Xk3pYgYlFiAEMvQ=",
  "route": "POST /v1/wines/{wineId}/transactions",
  "message": "transaction booked",
  "wineId": "01JF0Q8Z3K4M5N6P7Q8R9S0T1V",
  "txId": "01JF7X2M4N6P8R0S2T4V6W8X0Y",
  "txType": "SALE",
  "quantity": 2,
  "stockAfter": 10,
  "durationMs": 41
}
```

**Nie geloggt:**
- `Authorization`-Header und Tokens
- Presigned URLs (Bearer-Credentials) und `x-amz-security-token`
- vollständige Request-Bodies in prod (in dev auf `DEBUG`)
- die E-Mail-Adresse. `sub` genügt zur Zuordnung.

Die `correlation_id` ist die API-Gateway-Request-ID. Sie steht auch im Fehler-JSON (`requestId`). Ein Fehlerbericht aus der App lässt sich so direkt einer Logzeile zuordnen.

| Log Group | Inhalt | Retention dev / prod |
|---|---|---|
| `/aws/lambda/weinkeller-<stage>-lookup` | Lookup-Logs | 7 / 30 Tage |
| `/aws/lambda/weinkeller-<stage>-wines` | Buchungen, Weine | 7 / 30 Tage |
| `/aws/lambda/weinkeller-<stage>-reports` | Berichte, Exporte | 7 / 30 Tage |
| `/aws/lambda/weinkeller-<stage>-media` | Uploads | 7 / 30 Tage |
| `/aws/lambda/weinkeller-<stage>-label-ocr` | OCR (optional) | 7 / 30 Tage |
| `/aws/apigateway/weinkeller-<stage>-access` | Access Logs | 7 / 30 Tage |

**API-Access-Log-Format (JSON)**, Felder:
- `requestId` (`$context.requestId`), `requestTime`, `ip` (`$context.identity.sourceIp`)
- `routeKey`, `status`, `protocol`, `responseLength`
- `latency` (`$context.responseLatency`), `integrationLatency`, `integrationError` (`$context.integrationErrorMessage`)
- `authorizerError` (`$context.authorizer.error`), `sub` (`$context.authorizer.claims.sub`)

**Retention ist kein Widerspruch zu „nichts löschen“:** Die Anforderung betrifft Nutzerdaten (Weine, Buchungen, Fotos). Logs sind Betriebsdaten. Ihre begrenzte Aufbewahrung senkt Kosten und entspricht der DSGVO-Datenminimierung. Die Nachvollziehbarkeit fachlicher Änderungen liefern Event-Log, Revisionen und Storno-Felder in DynamoDB, nicht die Logs.

**Logs Insights**, Beispielabfrage „Fehler der letzten 24 h“:
`fields @timestamp, function_name, correlation_id, message | filter level = "ERROR" | sort @timestamp desc | limit 20`

### 12.2 Metriken

**Standardmetriken (kostenlos, automatisch)**

| Service | Metriken | Wofür |
|---|---|---|
| Lambda (je Funktion und aggregiert) | `Invocations`, `Errors`, `Duration` (p50/p95/max), `Throttles`, `ConcurrentExecutions`, bei Async `AsyncEventsDropped`, `DeadLetterErrors`/`DestinationDeliveryFailures` | Fehlerrate, Laufzeit, Limits |
| API Gateway HTTP API | `Count`, `4xx`, `5xx`, `Latency`, `IntegrationLatency`, `DataProcessed` | Nutzerperspektive, Differenz Latency − IntegrationLatency = Gateway-Overhead |
| DynamoDB | `ConsumedReadCapacityUnits`, `ConsumedWriteCapacityUnits`, `ReadThrottleEvents`, `WriteThrottleEvents`, `SuccessfulRequestLatency`, `SystemErrors`, `UserErrors`, `TransactionConflict`, `ConditionalCheckFailedRequests` | Last, Kostendeckel erreicht?, Konflikte |
| SQS (DLQ) | `ApproximateNumberOfMessagesVisible` | fehlgeschlagene OCR-Events |
| S3 | `BucketSizeBytes`, `NumberOfObjects` (täglich, kostenlos) | Wachstum |
| Cognito | `SignInSuccesses`, `TokenRefreshSuccesses` | Login-Verhalten |

**Custom Metrics über Embedded Metric Format (EMF):** Powertools schreibt Metriken als speziell formatierte Logzeilen, CloudWatch extrahiert sie. Es gibt **keine `PutMetricData`-API-Aufrufe** (Latenz, Kosten). Namespace `Weinkeller`, **eine** Dimensionskombination `{service, stage}`. Jede zusätzliche Dimensionskombination wäre eine weitere kostenpflichtige Metrik. Es gibt also keine Dimension je EAN oder Wein (Kardinalitätsfalle).

| Metrik | Einheit | Quelle | Bedeutung |
|---|---|---|---|
| `LookupCacheHit` | Count (1 = Hit, 0 = Miss) | lookup | **Average = Trefferquote**, SampleCount = Anzahl Lookups |
| `ExternalLookupFailure` | Count | lookup | Fehler externer Quellen (Timeout, 5xx, 429) |
| `ExternalLookupLatency` | Milliseconds | lookup | Antwortzeit der externen API |
| `BottlesPurchased` | Count | wines | Fachmetrik |
| `BottlesSold` | Count | wines | Fachmetrik (inkl. Entnahmen) |
| `InsufficientStockRejected` | Count | wines | abgewiesene Überverkäufe |
| `IdempotentReplay` | Count | wines, media | Wiederholungen erkannt (Hinweis auf Netzprobleme) |
| `StockMismatch` | Count | reports | Projektion weicht vom Event-Log ab (darf nie > 0 sein) |
| `OcrProcessed` | Count | label-ocr | erfolgreiche OCR |
| `OcrFailed` | Count | label-ocr | dauerhaft fehlgeschlagene OCR |

Das sind 10 Custom Metrics pro Stage. Das Free-Tier-Kontingent liegt bei 10 Metriken **[veränderlich]**. Custom Metrics werden **anteilig pro Stunde mit Datenpunkten** abgerechnet. Selten genutzte dev-Metriken kosten deshalb nur Bruchteile eines Cents.

### 12.3 Tracing mit AWS X-Ray

**Was es zeigt:**
- Service Map: Lambda → DynamoDB, S3, Textract, `world.openfoodfacts.org`, `api.upcitemdb.com`.
- Pro Request einen Trace mit Segmenten: Init (Cold Start sichtbar), Handler, jeder AWS-SDK-Call und jeder HTTP-Call als Subsegment mit Dauer und Fehlerstatus.
- Powertools Tracer setzt **Annotations** (durchsuchbar): `route`, `cacheStatus`, `source`, `coldStart`. **Metadata** (nicht durchsuchbar): `attempts`.
- Typische Frage: „Warum dauerte dieser Scan 6 s?“ Antwort aus dem Trace: OFF-Timeout 2,5 s + Retry + UPCitemdb 1,1 s.

**Entscheidung: aktivieren** (`Tracing: Active` an allen Funktionen).
- Kosten: Free Tier 100 000 aufgezeichnete Traces/Monat **[veränderlich]**, hier ca. 1 500. Die Standard-Sampling-Regel (1 Request/s Reservoir + 5 %) erfasst bei dieser Last praktisch jeden Request.
- Einschränkung: Die **HTTP API unterstützt kein X-Ray**. Der Trace beginnt in der Lambda, die Zeit im Gateway ist nur über `Latency − IntegrationLatency` sichtbar.
- Ausblick **[veränderlich]**: AWS empfiehlt für neue Instrumentierung zunehmend OpenTelemetry (ADOT). Der Powertools Tracer nutzt das X-Ray SDK. Für dieses Projekt reicht das. Eine Umstellung beträfe nur den Tracer im Shared Layer.

### 12.4 CloudWatch-Alarme

Alarme gibt es **nur im prod-Stack** (Condition `IsProd`). In dev genügen Dashboard und Integrationstests, und doppelte Alarme würden das Free-Tier-Kontingent überschreiten. Alle Alarme gehen an das SNS-Topic `weinkeller-prod-alarms`. Das Topic schickt eine E-Mail an den Betreiber. `OKActions` senden die Entwarnung. Standard-Auflösung, Periode 300 s, wenn nicht anders angegeben.

| Alarm | Metrik / Statistik | Schwellwert | Auswertung | Fehlende Daten |
|---|---|---|---|---|
| `weinkeller-prod-api-5xx` | `AWS/ApiGateway 5xx` (ApiId, Stage), Sum | ≥ 1 | 1 von 1 Perioden | notBreaching |
| `weinkeller-prod-api-latency-p95` | `AWS/ApiGateway Latency`, p95 | > 3 000 ms | 3 von 3 Perioden | notBreaching |
| `weinkeller-prod-api-4xx-spike` | `AWS/ApiGateway 4xx`, Sum | ≥ 50 | 1 von 1 (Hinweis auf Token-Problem, App-Schleife oder Angriff) | notBreaching |
| `weinkeller-prod-lambda-errors` | `AWS/Lambda Errors` ohne Dimension (Summe aller Funktionen im Account/Region), Sum | ≥ 1 | 1 von 1 | notBreaching |
| `weinkeller-prod-lambda-throttles` | `AWS/Lambda Throttles` ohne Dimension, Sum | ≥ 1 | 1 von 1 | notBreaching |
| `weinkeller-prod-external-lookup-failures` | `Weinkeller ExternalLookupFailure`, Sum, Periode 900 s | ≥ 5 | 1 von 1 | notBreaching |
| `weinkeller-prod-dynamodb-throttles` | Metric Math `ReadThrottleEvents + WriteThrottleEvents` (Tabelle) | ≥ 1 | 1 von 1 | notBreaching |
| `weinkeller-prod-ocr-dlq-not-empty` (nur `OcrEnabled`) | `AWS/SQS ApproximateNumberOfMessagesVisible`, Maximum | ≥ 1 | 1 von 1 | notBreaching |

Das sind höchstens 8 Alarme mit 9 Alarm-Metriken (der Metric-Math-Alarm zählt 2, der DLQ-Alarm entfällt bei `EnableLabelOcr=false`). Das liegt innerhalb des Free-Tier-Kontingents von 10 Alarm-Metriken **[veränderlich]**.

Der Lambda-Fehleralarm nutzt bewusst die **aggregierte** Metrik ohne Dimension (1 Alarm statt 5). Im regulären Account gehören alle Funktionen zum Weinkeller. Weil dev und prod in derselben Region liegen, zählen auch Fehler der dev-Funktionen mit. Das ist bewusst akzeptiert: Es gibt nur einen Betreiber, und ein Fehler im dev-Stack ist für ihn ebenfalls relevant. Die saubere Alternative wäre Metric Math über die fünf prod-Funktionen, das kostet aber 5 statt 1 Alarm-Metrik. Mit zwei Accounts (10.5) entfällt das Problem. Im Lab könnten fremde Funktionen mitzählen, das ist dort akzeptiert.

Bei 1–2 Requests pro Periode ist „≥ 1 Fehler“ der richtige Schwellwert. Prozentwerte wären bei so wenig Traffic statistisch sinnlos.

**Kostenalarme** sind kein CloudWatch-Alarm: Sie laufen über AWS Budgets (Abschnitt 14.4).

### 12.5 Dashboard `weinkeller-prod`

| Zeile | Widget | Typ | Inhalt |
|---|---|---|---|
| 1 | Alarmstatus | Alarm Status | alle 8 Alarme auf einen Blick |
| 1 | API-Requests | Line (gestapelt) | `Count`, `4xx`, `5xx` je 5 min |
| 1 | API-Latenz | Line | `Latency` p50/p95, `IntegrationLatency` p95 |
| 2 | Lambda-Aufrufe | Line | `Invocations` je Funktion (5 Linien) |
| 2 | Lambda-Fehler und Throttles | Bar | `Errors` je Funktion, `Throttles` gesamt |
| 2 | Lambda-Dauer | Line | `Duration` p95 je Funktion, horizontale Linie beim Timeout |
| 3 | DynamoDB | Line | `ConsumedRead/WriteCapacityUnits`, `ThrottleEvents`, `TransactionConflict` |
| 3 | Lookup-Cache | Single Value + Line | Trefferquote (`LookupCacheHit` Average), Anzahl Lookups |
| 3 | Externe APIs | Line | `ExternalLookupLatency` p95, `ExternalLookupFailure` Sum |
| 4 | Fachlich | Bar (täglich) | `BottlesPurchased`, `BottlesSold`, `InsufficientStockRejected` |
| 4 | OCR | Line | `OcrProcessed`, `OcrFailed`, DLQ-Tiefe |
| 4 | Letzte Fehler | Logs Insights | Abfrage aus 12.1 über alle Funktions-Log-Groups |

Das sind 1 Dashboard und unter 50 Metriken. Es liegt damit im Free Tier (3 Dashboards à 50 Metriken **[veränderlich]**).

---

## 13. Skalierung, Verfügbarkeit, Resilienz

### 13.1 Skalierung je Komponente

| Komponente | Skalierungsmodell | Automatisch? | Für diese App |
|---|---|---|---|
| API Gateway | vollständig verwaltet, horizontal über AWS-Flotte | ja | weit unter jedem Limit, eigenes Throttling bei 10 rps |
| Lambda | **horizontal**: eine Ausführungsumgebung pro gleichzeitigem Request, bis zum Concurrency-Limit. Rückbau auf **0** bei Leerlauf. | ja | 0–3 Umgebungen |
| DynamoDB On-Demand | Partitionen werden automatisch geteilt. Sofortige Aufnahme von bis zum Doppelten des bisherigen Spitzenwerts, darüber passt sich DynamoDB innerhalb von Minuten an. | ja | eine Partition genügt (< 10 GB, < 1 000 WCU) |
| S3 | pro Präfix ≥ 3 500 PUT und 5 500 GET pro Sekunde, Präfixe skalieren unabhängig **[veränderlich]** | ja | irrelevant |
| Cognito | verwaltet, Quotas pro API-Kategorie | ja | ein Login pro Monat |
| Textract | verwaltet, TPS-Quota pro Account **[veränderlich]** | ja | ein Foto ab und zu |

Es gibt **keine Komponente, die vertikal skaliert oder Kapazität im Voraus braucht** (kein Instance Sizing, kein Provisioned Throughput).

### 13.2 Verfügbarkeit

| Komponente | Multi-AZ | SLA (monatlich) **[veränderlich]** |
|---|---|---|
| API Gateway | ja, regional über mehrere AZs | 99,95 % |
| Lambda | ja, Funktionen laufen automatisch in mehreren AZs der Region | 99,95 % |
| DynamoDB | ja, synchrone Replikation über **3 AZs** | 99,99 % (Standard-Tabelle) |
| S3 Standard | ja, ≥ 3 AZs, Haltbarkeit 99,999999999 % (11 Nines) | 99,9 % |
| Cognito | ja | 99,9 % |

**Serielle Verfügbarkeit des Buchungspfads** (API GW → Lambda → DynamoDB): 0,9995 × 0,9995 × 0,9999 ≈ **99,89 %** (rechnerisch ca. 9,6 h Ausfall pro Jahr als SLA-Untergrenze, real meist deutlich besser). Cognito ist nur beim Login oder Token-Refresh im Pfad, die externen APIs nur beim Lookup, und der degradiert. Bei Hintereinanderschaltung **multiplizieren** sich Verfügbarkeiten. Bei redundanter Parallelschaltung gilt `1 − Π(1 − Aᵢ)`.

**HA vs. DR** (Vorlesung):
- **High Availability** hält den Dienst beim Ausfall einzelner Komponenten oder AZs verfügbar. Das ist hier **eingebaut**, ohne eigenes Zutun.
- **Disaster Recovery** stellt den Betrieb nach einem schweren Ereignis (Regionsausfall, Datenkorruption, Fehlbedienung) innerhalb definierter **RTO**/**RPO** wieder her.

### 13.3 Grenzen und Quotas (Auswahl) **[veränderlich]**

| Service | Grenze | Relevanz |
|---|---|---|
| Lambda | 1 000 gleichzeitige Ausführungen/Region (neue Accounts weniger). Timeout max. 15 min. Sync-Payload 6 MB. Paket 50 MB ZIP / 250 MB entpackt (inkl. Layer). `/tmp` 512 MB–10 GB. Memory 128–10 240 MB. | CSV-Export < 5 MB (6.2.3), Layer klein halten |
| API Gateway HTTP API | Integrations-Timeout max. 30 s, Payload 10 MB, Account-Throttling 10 000 rps | Lookup-Budget 8 s |
| DynamoDB | Item ≤ 400 KB. Query-Seite ≤ 1 MB. `TransactWriteItems` ≤ 100 Aktionen und 4 MB. Partition ≤ 3 000 RCU / 1 000 WCU. 20 GSIs pro Tabelle. | Upload-OCR max. 100 Zeilen, Fotoliste am Wein ≤ 50 Einträge |
| S3 | Objekt ≤ 5 TB. Presigned URL (SigV4) max. 7 Tage, aber begrenzt durch die Credential-Laufzeit. | 300/900 s |
| Cognito | API-Rate-Limits je Kategorie (z. B. User Authentication), E-Mail über `COGNITO_DEFAULT` nur wenige pro Tag | ein Nutzer |
| Textract | Sync-Dokument ≤ 10 MB aus S3 (5 MB als Bytes), TPS-Quota je Region | Upload ≤ 5 MB |
| Externe APIs | OFF 100 Produktabfragen/min. UPCitemdb 100/Tag. | Cache, Token-Bucket, Routen-Throttling |

### 13.4 Backup und Restore mit RPO/RTO

**RPO** (Recovery Point Objective) = maximal tolerierbarer Datenverlust als Zeitspanne. **RTO** (Recovery Time Objective) = maximal tolerierbare Zeit bis zur Wiederherstellung.

| Daten / Teil | Mechanismus | RPO | RTO | Aufbewahrung |
|---|---|---|---|---|
| DynamoDB-Tabelle (Fehlbedienung, Programmierfehler, Korruption) | **PITR**: Restore auf jede Sekunde der letzten 35 Tage in eine **neue** Tabelle | **≈ 5 min** (der jüngste wiederherstellbare Zeitpunkt liegt typischerweise wenige Minuten zurück) **[veränderlich]** | **≤ 2 h** (Restore-Dauer bei kleinen Tabellen meist unter 1 h **[Annahme]** + Umschalten) | 35 Tage rollierend |
| DynamoDB vor riskanten Änderungen | **On-Demand-Backup** (`scripts/backup_on_demand.sh` vor jedem prod-Release mit Datenmigration) | 0 (Zeitpunkt des Backups) | ≤ 2 h | bis zur manuellen Löschung (bewusst kein Ablauf) |
| Gesamtbestand, vom Nutzer gesichert | **CSV-Export** (E14/E15) monatlich durch den Nutzer, z. B. in die eigene Cloud-Ablage oder aufs NAS | 1 Monat | Import per `import_xlsx.py`/CSV-Variante: ca. 1 h | beim Nutzer |
| Fotos (`photos/`) | **S3-Versionierung** (Überschreiben/Löschen rückgängig machbar) | 0 | Minuten | unbegrenzt |
| Infrastruktur | **IaC** (Template im Git) | 0 | ca. 15 min (`sam deploy`) | Git-Historie |
| Cognito-Nutzer | Neuanlage per Skript (Passwort + TOTP neu einrichten). Cognito bietet keinen Export von Passwort-Hashes. | – | 15 min | – |

**Restore-Ablauf (PITR):**
1. `aws dynamodb restore-table-to-point-in-time --source-table-name weinkeller-prod --target-table-name weinkeller-prod-restore-20261208 --restore-date-time 2026-12-08T17:55:00Z`
2. Warten auf `ACTIVE`. Die wiederhergestellte Tabelle hat **keine** PITR-Einstellung, keine Tags und keine Auto-Scaling-Einstellungen übernommen. Das Skript setzt PITR neu.
3. Variante A (schnell): `sam deploy --config-env prod --parameter-overrides TableNameOverride=weinkeller-prod-restore-20261208`. Die Funktionen nutzen dann die neue Tabelle, IAM-Policies werden mit angepasst.
4. Variante B (sauber): Items selektiv aus der Restore-Tabelle in die Originaltabelle zurückkopieren (`scripts/restore_pitr.sh --copy-back`). Das passt, wenn nur einzelne Weine betroffen waren.
5. Smoke-Test, Konsistenzprüfung über `GET /v1/reports/summary` (`stockMismatches = 0`).

**Restore wird geübt:** Einmal pro Quartal in dev (Restore + Variante A + Smoke-Test). Ein ungetestetes Backup gilt nicht als Backup.

### 13.5 Ausfallszenarien

| Szenario | Auswirkung | Reaktion |
|---|---|---|
| **Ausfall einer AZ** | keine spürbare. Lambda, DynamoDB, S3, API GW und Cognito sind Multi-AZ by Design. | keine (im Vergleich dazu: eine einzelne EC2-Instanz wäre in dieser AZ ausgefallen) |
| **Ausfall der Region** `eu-central-1` | App nicht nutzbar. Daten sind dauerhaft gespeichert (Haltbarkeit), aber nicht erreichbar. | Abwarten. Regionsausfälle sind selten und meist auf Stunden begrenzt. Ein **dauerhafter** Verlust der Region wird als Restrisiko akzeptiert: **Zero-Footprint-DR** nach Vorlesung, also keine Infrastruktur in einer Zweitregion. Wiederherstellung per IaC in `eu-west-1` + Import des letzten CSV-Exports. RTO ca. 1 Tag, RPO bis 1 Monat. Passend für einen nicht kritischen Workload mit Kostenfokus. |
| Option [Account] für besseres RPO | – | AWS Backup mit täglicher Kopie der Tabelle nach `eu-west-1` (Cent-Beträge bei MB-Datenmengen **[veränderlich]**) → RPO 24 h. DynamoDB Global Tables (Active/Active) verworfen: doppelte Schreibkosten, Konfliktauflösung „last writer wins“ würde die Bestandsinvariante gefährden. |
| Externe API gestört | Lookup liefert `SOURCE_UNAVAILABLE` oder einen veralteten Cache-Eintrag | Circuit Breaker, manuelle Eingabe, OCR (7.4) |
| Cognito gestört | Laufende Access Tokens bleiben bis `exp` (≤ 60 min) gültig. Neue Logins und Refresh sind nicht möglich. | abwarten (selten) |
| Fehlerhaftes Deployment | Fehler-Alarm | CloudFormation-Rollback bzw. Alias zurückstellen (10.7, 11.3) |
| Token oder Gerät gestohlen | Fremdzugriff | `aws cognito-idp admin-user-global-sign-out` (widerruft Refresh Tokens), Passwort ändern. Access Tokens laufen nach ≤ 60 min ab. Throttling begrenzt den Schaden bis dahin. |
| Versehentliche Löschung oder Fehlbuchung | Datenfehler | Soft Delete/Restore bzw. Storno. Bei Programmierfehlern PITR. |

---

## 14. Kostenabschätzung

### 14.1 Annahmen (Nutzungsprofil)

| Größe | Wert | Kennzeichnung |
|---|---|---|
| Nutzer | 1 Person, 1 aktives Gerät | Vorgabe |
| API-Requests prod | ca. 50 pro Tag = **1 500 pro Monat**. Mix: ca. 60 % Lesen (Liste, Detail, Lookup-Cache-Treffer), 25 % Schreiben (Wein, Buchung, Foto), 10 % Lookups mit externem Aufruf, 5 % Reports/Export | **[Annahme]** |
| API-Requests dev | ca. 1 500 pro Monat: 30 CI-Läufe à 50 Requests (Integrationstests), dazu manuelle Tests | **[Annahme]** |
| Lambda-Dauer | Mittel 150 ms bei 256 MB. Lookups mit externem Aufruf 1–2 s, OCR ca. 1,5 s | **[Annahme]** |
| Bestand | ca. 300 Flaschen, 120 Weine, ca. 600 Buchungen pro Jahr | **[Annahme]** |
| DynamoDB-Daten | ca. 2 MB pro Stage, auch nach Jahren unter 10 MB | aus 4.7 abgeleitet |
| DynamoDB-Verbrauch je Stage | ca. 10 000 RRU und 2 000 WRU pro Monat (Transaktionen zählen doppelt) | **[Annahme]** |
| Fotos | 20 pro Monat à 0,5 MB (nach App-seitiger Kompression). Nach einem Jahr ca. 120 MB | **[Annahme]** |
| OCR | nur dev (`EnableLabelOcr=true`), 20 Seiten pro Monat | Entscheidung aus 6.2.5 |
| Logs | ca. 2–3 KB pro Request (Plattformzeilen, App-Log, Access-Log, EMF) → ca. 10 MB pro Monat für beide Stages | **[Annahme]** |
| Region und Preise | `eu-central-1`. Wo der Frankfurt-Preis nicht belegt ist, gilt der us-east-1-Preis plus ca. 20 % Aufschlag | **[veränderlich]** |

### 14.2 Kosten pro Service (regulärer Account, prod + dev)

„Listenpreis“ heißt: ohne jedes Freikontingent. „Mit Always Free“ heißt: nur die dauerhaft kostenlosen Kontingente werden angerechnet. Diese gelten im alten und im neuen Free-Tier-Modell (14.5). Die 12-Monats-Kontingente des alten Modells sind bewusst **nicht** eingerechnet.

| Service | Menge pro Monat (prod + dev) | Preisbasis **[veränderlich]** | Listenpreis USD | Mit Always Free USD |
|---|---|---|---|---|
| **Lambda** (arm64) | 3 000 Aufrufe, ca. 200 GB-s | 0,20 USD/Mio. Aufrufe; 0,0000133334 USD/GB-s | 0,003 | **0** (1 Mio. Aufrufe + 400 000 GB-s frei) |
| **API Gateway HTTP API** | 3 000 Requests | 1,00 USD/Mio. (us-east-1), Frankfurt bis ca. 1,20 USD/Mio. | 0,004 | 0,004 (Freikontingent 1 Mio./Monat gibt es nur 12 Monate im alten Modell) |
| **DynamoDB** On-Demand | ca. 20 000 RRU, 4 000 WRU, 2 × 2 MB | ca. 0,15 USD/Mio. RRU, 0,76 USD/Mio. WRU (us-east-1: 0,125/0,625) | 0,006 | 0,006 (Requests sind nicht im Freikontingent, Storage bis 25 GB ist frei) |
| DynamoDB **PITR** | 2 × 2 MB | ca. 0,24 USD/GB-Monat | 0,001 | 0,001 |
| **S3** (Media-Bucket) | ≤ 0,15 GB, ca. 150 Requests | 0,0245 USD/GB-Monat; 0,0054 USD/1 000 PUT/POST/COPY | 0,004 | 0,004 (5 GB frei gibt es nur 12 Monate im alten Modell) |
| S3 (SAM-Artefakt-Bucket, `resolve_s3`) | wenige MB | wie oben | 0,001 | 0,001 |
| **Textract** `DetectDocumentText` | 20 Seiten (nur dev) | 1,50 USD/1 000 Seiten | 0,03 | 0,03 |
| **Cognito** Essentials | 1 MAU je Pool, 2 Pools | 10 000 MAU frei | 0 | **0** |
| **CloudWatch Logs** | ca. 10 MB Ingestion | ca. 0,63 USD/GB | 0,006 | **0** (5 GB frei) |
| CloudWatch **Custom Metrics** (EMF) | ca. 1 Metrik-Monat (anteilig pro Stunde, nur in Stunden mit Datenpunkten) | 0,30 USD/Metrik-Monat | 0,30 | **0** (10 Metriken frei) |
| CloudWatch **Alarme** | 9 Alarm-Metriken (nur prod) | 0,10 USD/Alarm-Metrik | 0,90 | **0** (10 frei) |
| CloudWatch **Dashboards** | 2 (dev, prod) | 3,00 USD/Dashboard | 6,00 | **0** (3 frei) |
| **X-Ray** | ca. 3 000 Traces | 5,00 USD/Mio. aufgezeichnete Traces | 0,015 | **0** (100 000 frei) |
| **SNS** (E-Mail) | < 50 Nachrichten | 2,00 USD/100 000 E-Mails | 0 | 0 (1 000 frei) |
| **SQS** (OCR-DLQ) | praktisch 0 Requests (kein Konsument pollt) | 0,40 USD/Mio. | 0 | 0 (1 Mio. frei) |
| **SSM Parameter Store** (Standard) | 1–2 Parameter | kostenlos | 0 | 0 |
| **KMS** (AWS managed keys) | wenige Requests | 0,03 USD/10 000 Requests | 0 | 0 (20 000 frei) |
| **Datentransfer** ins Internet | < 0,2 GB (Fotos, JSON) | 0,09 USD/GB | 0,02 | **0** (100 GB/Monat frei) |
| **AWS Budgets** | 1 Budget ohne Actions | kostenlos | 0 | 0 |
| **CloudFormation** | 2 Stacks mit AWS-Ressourcen | kostenlos | 0 | 0 |
| **GitHub Actions** | ca. 300 Minuten | öffentliche Repos kostenlos, private 2 000 min frei | 0 | 0 |
| **Summe** | | | **≈ 7,30 USD** | **≈ 0,05 USD (≈ 0,04 EUR)** |

**Lesart der Tabelle:**
1. **prod allein** kostet mit Always Free ca. **0,01 USD pro Monat** (API Gateway, DynamoDB, S3). Mit dev und OCR sind es ca. 0,05 USD. Das entspricht der Aussage in der Executive Summary.
2. Beim Listenpreis dominieren **nicht** Compute oder Datenbank, sondern die **Fixkosten der Observability**: Dashboards (6 USD) und Alarme (0,90 USD). Bei Kleinstlast ist Beobachtbarkeit der teuerste Teil. Genau deshalb sind Alarme auf prod und Dashboards auf zwei begrenzt (12.4, 10.3).
3. Die Custom Metrics sind nur dank der **stundenweisen Abrechnung** praktisch kostenlos. Würden alle 20 Metrik-Streams (10 Metriken × 2 Stages) rund um die Uhr Daten senden, kämen 10 × 0,30 = 3 USD pro Monat über dem Freikontingent hinzu **[veränderlich]**. Das wäre immer noch unter dem Budget von 5 USD, und das Budget würde ab 1 USD warnen.

**Kosten pro zusätzlichem Request (Grenzkosten, Listenpreis Frankfurt):**

| Bestandteil | Annahme | USD pro 1 Mio. Requests |
|---|---|---|
| HTTP API | | 1,20 |
| Lambda-Aufruf | | 0,20 |
| Lambda-Compute | 150 ms × 0,25 GB = 0,0375 GB-s | 0,50 |
| DynamoDB | im Mittel 5 RRU + 1,5 WRU pro Request | 1,89 |
| **Summe** | | **≈ 3,80** |

Eine Verdopplung der Nutzung kostet damit fast nichts. Die Kosten wachsen **linear** mit der Nutzung und sind bei null Nutzung null.

### 14.3 Vergleich: dieselbe App auf EC2 + RDS

Annahme: kleinstmögliche, aber produktionstaugliche Variante in Frankfurt, On-Demand, Linux, **ohne** Free Tier **[veränderlich]**.

| Posten | Annahme | USD/Monat |
|---|---|---|
| EC2 `t4g.micro` (2 vCPU Burst, 1 GiB) für API und Webserver | 0,0096 USD/h × 730 h | 7,01 |
| Öffentliche IPv4-Adresse (seit 02/2024 kostenpflichtig) | 0,005 USD/h × 730 h | 3,65 |
| EBS gp3 8 GB (Root-Volume) | ca. 0,095 USD/GB-Monat | 0,76 |
| RDS PostgreSQL `db.t4g.micro`, Single-AZ | ca. 0,019 USD/h × 730 h | 13,87 |
| RDS-Storage gp3 20 GB (Minimum) | ca. 0,133 USD/GB-Monat | 2,66 |
| RDS-Backups bis zur DB-Größe | frei | 0 |
| S3, Cognito, CloudWatch | wie Serverless | ≈ 0 |
| **Summe** | | **≈ 28 USD ≈ 24 EUR pro Monat ≈ 290 EUR pro Jahr** |

**Hochverfügbare Variante** (zwei AZs, wie es die Serverless-Lösung ohne Aufpreis ist): 2 × EC2 + EBS (15,50 USD), Application Load Balancer (ca. 20 USD + 2 öffentliche IPv4 = 7,30 USD), RDS Multi-AZ (ca. 27 USD + doppelter Storage 5,30 USD). Das sind **ca. 75 USD/Monat**, ohne NAT Gateway für Updates aus privaten Subnetzen (+ ca. 38 USD).

**Gegenüberstellung:**

| Kriterium | Serverless (gewählt) | EC2 + RDS Single-AZ | EC2 + RDS Multi-AZ |
|---|---|---|---|
| Kosten bei 1 500 Requests/Monat | ≈ 0,01 USD (prod) | ≈ 28 USD | ≈ 75 USD |
| Kosten bei 0 Requests (Urlaub) | 0 | ≈ 28 USD | ≈ 75 USD |
| Verfügbarkeit | Multi-AZ inklusive | eine AZ, Single Point of Failure | Multi-AZ |
| Betriebsaufwand **[Annahme]** | ca. 0,5 h/Monat (Dependencies, Alarme) | ca. 2 h/Monat (OS-Patches, PostgreSQL-Minor-Updates, TLS-Zertifikat, Security Groups) | wie links, plus Load Balancer |
| Kostenmodell | variabel (OpEx pro Nutzung) | fix (OpEx pro Stunde) | fix |

**Break-even:** Bei ca. 3,80 USD pro Mio. Requests (14.2) kostet Serverless erst ab etwa **28 USD / 3,80 USD ≈ 7,4 Mio. Requests pro Monat** so viel wie die Single-AZ-Variante. Das sind ca. 245 000 Requests pro Tag oder **knapp 3 Requests pro Sekunde rund um die Uhr**, also etwa das **5 000-Fache** der angenommenen Last. Ab dieser Größenordnung lohnt sich eine Neubewertung (z. B. Fargate oder EC2 mit Savings Plans, DynamoDB Provisioned Capacity mit Auto Scaling). Für ein privates Inventar wird sie nie erreicht.

**Merksatz für die Klausur:** Serverless gewinnt bei **niedriger oder stark schwankender** Last, weil Leerlauf nichts kostet. Server gewinnen bei **hoher, gleichmäßiger Dauerlast**, weil dann die Fixkosten pro Request sinken. Die Personalkosten für den Betrieb (TCO) verschieben den Break-even zusätzlich zugunsten von Serverless.

### 14.4 Kostenfallen und Schutzmaßnahmen

| Kostenfalle | Größenordnung **[veränderlich]** | Wie das Konzept sie vermeidet |
|---|---|---|
| **NAT Gateway** (Lambda in VPC braucht Internet für OFF/UPCitemdb) | ca. 38 USD/Monat + 0,05 USD/GB | keine VPC (6.1) |
| **Interface VPC Endpoints** | ca. 8 USD/Monat je Endpoint und AZ | keine VPC |
| **Öffentliche IPv4-Adressen** | 3,65 USD/Monat je Adresse | keine EC2-Instanzen, kein Load Balancer |
| **Log Groups ohne Retention** (Lambda legt sie sonst selbst an, Aufbewahrung unbegrenzt) | wächst unbegrenzt | Log Groups im Template mit 7/30 Tagen, `logs:CreateLogGroup` nicht erlaubt (9.2) |
| **Hohe Metrik-Kardinalität** (Dimension je EAN oder Wein) | 0,30 USD je Dimensionskombination | genau eine Dimensionskombination `{service, stage}` (12.2) |
| **Rekursiver S3-Trigger** (Lambda schreibt in den Bucket, der sie auslöst) | Endlosschleife, unbegrenzte Kosten | Trigger nur auf `uploads/`, OCR schreibt nur nach DynamoDB. Zusätzlich erkennt Lambda rekursive Schleifen über S3 und stoppt sie **[veränderlich]**. |
| **Teure Textract-API** (`AnalyzeDocument` mit Tables/Forms) | 15–50 USD/1 000 Seiten statt 1,50 USD | IAM erlaubt nur `textract:DetectDocumentText` (9.2), OCR in prod aus |
| **Provisioned Concurrency** / vergessene Testressourcen | ca. 2–3 USD/Monat je Umgebung | nicht genutzt (6.3), Tags `app`/`stage` an allen Ressourcen, Experimente nur als eigener Stack mit `sam delete` |
| **Secrets Manager** | 0,40 USD/Secret-Monat | SSM `SecureString` (9.4) |
| **KMS Customer Managed Key** | 1 USD/Key-Monat | AWS owned / AWS managed keys (9.5) |
| **Mehr als 10 Alarme / 3 Dashboards** | 0,10 bzw. 3 USD je Stück | Alarme nur in prod, 2 Dashboards |
| **DynamoDB-Endlosschleife** (Programmierfehler schreibt ununterbrochen) | ohne Deckel unbegrenzt | `OnDemandThroughput` begrenzt auf 1 000 RRU/s und 100 WRU/s (4.2). Schlimmster Fall ca. 0,80 USD pro Stunde, bis Budget-Alarm oder Fehleralarm greift. |
| **API-Missbrauch** (geleakte URL, Bot) | ohne Deckel unbegrenzt | JWT-Authorizer weist ohne Token **vor** Lambda ab. Stage-Throttling 10 rps deckelt auf ca. 26 Mio. Requests/Monat (≈ 31 USD Worst Case), Budget warnt lange vorher. |
| **Glacier für Kleinstdaten** | Mindestspeicherdauer, Abrufkosten | keine Transition, S3 Standard (8.4) |
| **Daten im Lab vergessen** | Lab-Guthaben wird aufgebraucht | Serverless-Ressourcen kosten im Leerlauf nichts. Am Kursende `sam delete --stack-name weinkeller-dev`. |

**Schutzmaßnahmen [Account]:**

1. **AWS Budgets** `weinkeller-monthly` (nur im prod-Stack, gilt aber für den ganzen Account): Limit **5 USD/Monat**.
   - Warnung bei **Ist > 20 % (1 USD)**: Frühwarnung, normal sind 0,05 USD.
   - Warnung bei **Ist > 100 %** (5 USD)
   - Warnung bei **Prognose > 100 %**
   - Empfänger: E-Mail + SNS-Topic `weinkeller-prod-alarms`.
   - Budgets aktualisiert die Ist-Kosten mehrmals täglich, nicht in Echtzeit **[veränderlich]**. Gegen schnelle Kostenexplosionen helfen deshalb die **technischen Deckel** aus der Tabelle (Throttling, `OnDemandThroughput`), nicht das Budget.
2. **Free-Tier-Nutzungswarnungen** in den Billing-Einstellungen aktivieren (E-Mail, wenn ein Kontingent zu ca. 85 % erreicht ist) **[veränderlich]**.
3. **Cost Anomaly Detection**: Monitor für „AWS services“, tägliche Zusammenfassung per E-Mail. Kostenlos **[veränderlich]**.
4. **Cost Allocation Tags** `app` und `stage` einmalig im Billing aktivieren. Danach zeigt der Cost Explorer die Kosten getrennt nach dev und prod.
5. **Budget Actions** (automatisch eine Deny-Policy anhängen) sind **bewusst nicht** konfiguriert: Sie bräuchten eine eigene IAM-Rolle, und eine automatische Sperre würde die App für den einzigen Nutzer abschalten. Bei Kosten von Cent-Beträgen reicht die Benachrichtigung.

**[Lab]:** Budgets und Cost Explorer sind ggf. nicht verfügbar (Condition `CreateBudget`). Den Verbrauch zeigt das Lab-Fenster mit Verzögerung an **[veränderlich]**. Es gibt nur den dev-Stack, also keine Alarme.

### 14.5 Free-Tier-Modelle und Learner Lab

| Modell | Gilt für | Was es bedeutet | Relevanz für den Weinkeller |
|---|---|---|---|
| **Always Free** | alle Accounts, unbefristet **[veränderlich]** | Lambda 1 Mio. Aufrufe + 400 000 GB-s, DynamoDB 25 GB Storage, Cognito 10 000 MAU, CloudWatch 10 Metriken/10 Alarme/3 Dashboards/5 GB Logs, X-Ray 100 000 Traces, SNS 1 000 E-Mails, SQS 1 Mio. Requests, 100 GB Datentransfer | deckt fast alles ab (14.2) |
| **12-Monats-Free-Tier** (altes Modell) | Accounts, die **vor dem 15.07.2025** angelegt wurden, im ersten Jahr | u. a. API Gateway 1 Mio. HTTP-API-Calls, S3 5 GB, EC2 und RDS je 750 h micro, Textract 1 000 Seiten für 3 Monate | macht im ersten Jahr auch API Gateway und S3 kostenlos. Danach: ca. 0,01 USD/Monat. |
| **Credit-Modell** (neues Modell) | Accounts **ab dem 15.07.2025** | Guthaben von bis zu 200 USD (100 USD beim Anlegen + bis zu 100 USD für Einstiegsaufgaben), **Free Plan** für max. 6 Monate, danach Wechsel in den Paid Plan **[veränderlich]** | Die 0,05 USD/Monat werden aus dem Guthaben bezahlt. Das Guthaben reicht rechnerisch für Jahrzehnte, verfällt aber nach Ablauf. Danach zahlt man real ca. 0,05 USD. |
| **[Lab] Learner Lab** | Kursteilnehmer | festes Kursguthaben (häufig 100 USD) **[veränderlich]**. Ob Free-Tier-Kontingente angerechnet werden, ist nicht dokumentiert, **[Annahme]** nein. | nur dev in `us-east-1`. Ohne Free Tier ca. **3,50 USD/Monat**, davon 3 USD für das eine Dashboard. Für das Kursguthaben unkritisch. |

**Konsequenz:** Die Architektur ist so gewählt, dass sie **in jedem Modell** fast nichts kostet. Sie hängt nicht von befristeten Freikontingenten ab. Die EC2-+-RDS-Variante wäre im alten Modell im ersten Jahr ebenfalls kostenlos, ab dem 13. Monat aber ca. 28 USD/Monat.

---

## 15. Grenzen und Weiterentwicklung

### 15.1 Bewusst akzeptierte Grenzen des MVP

| Grenze | Auswirkung | Warum akzeptiert | Ausweg |
|---|---|---|---|
| **Genau ein Nutzer** | kein geteilter Keller (Familie, Mitbewohner) | Anforderung, Minimalismus. Mandantenfähigkeit kostet Komplexität in Datenmodell, IAM und Tests. | 15.2 Nr. 1 |
| **Nur online** | Scannen im Keller ohne Netz schlägt fehl | Konfliktbehandlung offline ist aufwendig. Das Backend ist durch Idempotency-Keys und `If-Match` bereits darauf vorbereitet. | 15.2 Nr. 2 |
| **Eine Region** | Regionsausfall = App steht, RTO ca. 1 Tag | Kosten, Workload nicht kritisch (13.5) | AWS Backup Cross-Region-Kopie |
| **Synchroner CSV-Export ≤ 5 MB** | sehr große Exporte → 413 `EXPORT_TOO_LARGE` | Lambda-Antwortlimit 6 MB. 5 MB sind ca. 50 000 Buchungszeilen, also mehr als ein Leben lang Weinkonsum. | 15.2 Nr. 4 |
| **Reports beim Lesen berechnet** | Laufzeit wächst linear mit der Zahl der Buchungen | Bei unter 10 000 Buchungen ca. 100–300 ms. Keine zweite Wahrheit, die driften kann. | 15.2 Nr. 5 |
| **Konstanter GSI-Partition-Key** (`WINE`, `TX`) | theoretische Hot Partition (1 000 WCU/s) | ein Nutzer erzeugt einstellige Writes pro Minute (4.4) | 15.2 Nr. 6 |
| **Datenqualität der Gratis-Quellen** | viele Weine nicht gefunden, Jahrgang selten enthalten | keine kostenlose Weindatenbank mit guter Abdeckung | Manuelle Eingabe, OCR, 15.2 Nr. 7/8 |
| **Cold Starts** | erster Request nach Pause ca. 0,3–0,6 s langsamer | Provisioned Concurrency widerspricht Scale-to-Zero (6.3) | SnapStart für Python, falls nötig **[veränderlich]** |
| **Keine eigene Domain** | API-URL ändert sich, wenn die API neu angelegt wird | Route 53 kostet 0,50 USD/Monat je Hosted Zone, die App liest die URL aus der Build-Konfiguration | 15.2 Nr. 10 |
| **Kein WAF, kein CORS** | kein Browser-Client möglich, kein Schutz vor L7-Angriffen über Throttling hinaus | einziger Client ist die Android-App, JWT + Throttling genügen | 15.2 Nr. 3 und 11 |
| **Cognito-Mails über `COGNITO_DEFAULT`** | nur wenige E-Mails pro Tag (Passwort-Reset) | ein Nutzer braucht kaum Mails | Amazon SES anbinden |
| **Vendor-Lock-in** | DynamoDB, Cognito, API Gateway sind AWS-spezifisch | bewusster Tausch: Lock-in gegen Betriebsfreiheit und Kosten ≈ 0 | 15.3 |

### 15.2 Weiterentwicklung (priorisiert)

| Nr. | Erweiterung | Auslöser | Umsetzung | Wirkung auf Kosten und Architektur |
|---|---|---|---|---|
| 1 | **Mehrere Nutzer / geteilter Keller** | zweite Person soll mitverwalten | Partition Keys mit Eigentümer-Präfix: `OWNER#<sub>#WINE#<ulid>`, GSI1PK `OWNER#<sub>#WINE`. Self-Sign-up bleibt aus, Einladung per Admin. **Datenisolation per IAM (ABAC):** Die Funktion übernimmt pro Request per `sts:AssumeRole` mit Session-Tag `owner=<sub>` eine Rolle mit der Bedingung `dynamodb:LeadingKeys` = `OWNER#${aws:PrincipalTag/owner}#*` (`ForAllValues:StringLike`). Selbst ein Programmierfehler kann dann keine fremden Daten lesen (Schutz gegen BOLA, OWASP API1). Geteilte Keller über ein `CELLAR#<id>`-Präfix plus Mitgliedschafts-Items. | STS kostenlos, ca. 30–50 ms je AssumeRole (pro Container und Nutzer gecacht). Im Learner Lab nicht möglich (keine eigenen Rollen). |
| 2 | **Offline-Modus** | schlechter Empfang im Keller | App: lokale Room-Datenbank + Outbox. Jede Buchung erhält **offline** ihre ULID und damit ihren Idempotency-Key. Beim Sync sind Wiederholungen harmlos (Replay → 200). Konflikte bei Stammdaten → 412 und Auswahl in der App. Bestandskonflikte → 409, der Server bleibt die Wahrheit. | keine Backend-Änderung nötig, das API-Design ist darauf vorbereitet |
| 3 | **Web-Frontend** | Auswertung am PC | statische SPA in S3 + CloudFront mit Origin Access Control. Zweiter Cognito App Client (PKCE). CORS an der HTTP API nur für die CloudFront-Domain. Spätestens dann ein BFF prüfen (2.5). | CloudFront: 1 TB/Monat Always Free **[veränderlich]** |
| 4 | **Großer Export** | Export > 5 MB | Funktion schreibt die CSV nach `exports/<ulid>.csv` (Lifecycle 7 Tage) und antwortet mit einer Presigned-GET-URL (900 s). Bei langer Laufzeit asynchron: `202 Accepted` + Polling, wie bei OCR. | Cent-Beträge |
| 5 | **Reports bei großen Datenmengen** | > 10 000 Buchungen oder neue Auswertungen | **Materialized View:** DynamoDB Streams → Aggregator-Lambda → Items `STATS#<jahr>`. **Ad-hoc-Analytik:** DynamoDB Export to S3 (setzt PITR voraus, ist aktiv) + Athena. | Streams-Lesezugriffe durch Lambda sind kostenlos, Export ca. 0,11 USD/GB **[veränderlich]** |
| 6 | **Write Sharding im GSI** | sehr viele Buchungen | GSI1PK `TX#<yyyy>` statt `TX`. Zeitraumabfragen über mehrere Jahre → je Jahr eine Query, parallel. | keine Mehrkosten |
| 7 | **Weitere Lookup-Quellen** | mehr als 4 Quellen oder parallele Abfragen | Step Functions Express Workflow (Parallel-State, deklarative Retries/Catch). Jede Quelle eine kleine Funktion. | Kosten pro Zustandsübergang, Cent-Bereich |
| 8 | **KI-Recherche** (wie in der heutigen App mit Gemini) | Datenqualität der Gratis-Quellen reicht nicht | eigene Quelle im Lookup-Fallback. API-Key als SSM `SecureString`. Circuit Breaker und Timeout wie bei OFF. Nur EAN und Name senden (Datenminimierung). Amazon Bedrock wäre AWS-nativ, hat aber kein Freikontingent. | Gemini-Gratisstufe: Google darf Eingaben nutzen **[veränderlich]**. Bedrock: Kosten pro Token. |
| 9 | **Erinnerungen** („Trinkreife erreicht“) | Attribut Trinkfenster wird gepflegt | EventBridge Scheduler (täglich) → Lambda → Push über Firebase Cloud Messaging oder E-Mail über SNS | Scheduler 14 Mio. Aufrufe/Monat frei **[veränderlich]** |
| 10 | **Eigene Domain** | stabile URL, API-Migrationen | Route 53 Hosted Zone, ACM-Zertifikat (kostenlos), Custom Domain + API Mapping `/v1` | 0,50 USD/Monat |
| 11 | **AWS WAF** | öffentlicher Web-Client, Angriffe | Web ACL mit AWS Managed Rules vor CloudFront/API | ca. 5 USD/ACL + 1 USD/Regel + 0,60 USD/Mio. Requests **[veränderlich]** |
| 12 | **Besseres RPO bei Regionsausfall** | Daten werden wertvoller | AWS Backup mit täglicher Cross-Region-Kopie (RPO 24 h). Global Tables verworfen, weil „Last Writer Wins“ die Bestandsinvariante gefährdet (13.5). | Cent-Beträge |
| 13 | **Zwei Accounts** | saubere Isolation dev/prod | AWS Organizations, IAM Identity Center, SCPs (z. B. Regionen beschränken), Consolidated Billing | kostenlos, mehr Verwaltung |
| 14 | **Lambda Power Tuning** | Kosten/Latenz optimieren | Open-Source-Werkzeug (Step Functions) misst jede Funktion mit 128–1 024 MB und empfiehlt den günstigsten Speicher | einmalig Cent-Beträge |
| 15 | **Python 3.14** | Powertools und Abhängigkeiten unterstützen es | eine Zeile in `Globals`, Layer neu bauen, Canary in dev | keine |
| 16 | **Container (Fargate)** | Aufgaben > 15 min (z. B. Massenimport tausender Fotos) | einzelner Fargate-Task, ausgelöst per EventBridge | Kosten nur während der Laufzeit |

### 15.3 Lock-in und Exit-Strategie

Lock-in ist nicht per se schlecht, sondern eine bewusste Abwägung: Er kauft Betriebsfreiheit und Kosten ≈ 0. Wichtig ist, dass ein Wechsel **möglich** bleibt. Das Konzept sorgt dafür so:

| Baustein | AWS-spezifisch | Vorbereitung im Konzept | Ersatz außerhalb von AWS |
|---|---|---|---|
| Geschäftslogik | nein | reine Python-Module (`src/shared/domain`) ohne boto3, Adapter für DynamoDB/S3 getrennt (Ports & Adapters) | unverändert in FastAPI, Container |
| Lambda-Handler | ja | dünn, nur Event-Übersetzung (Powertools Event Handler) | Web-Framework-Routen |
| API | teilweise | OpenAPI-Spezifikation, Standard-HTTP, RFC 9457 | beliebiger Reverse Proxy / Gateway |
| Auth | teilweise | Standard-OIDC mit PKCE über AppAuth, App kennt nur Issuer und Client-ID | Keycloak, Authentik, Auth0 |
| Daten | ja | CSV-Export, DynamoDB Export to S3 (JSON) | PostgreSQL mit JSONB, MongoDB |
| Dateien | gering | S3-API ist De-facto-Standard | MinIO, Ceph, NAS |
| Infrastruktur | ja | IaC beschreibt die Architektur vollständig und dient als Bauplan | Terraform mit anderem Provider, Kubernetes |

**Grenze dieser Vorbereitung:** Das Single-Table-Design ist auf DynamoDB zugeschnitten. Bei einem Wechsel zu einer relationalen Datenbank müssten Datenmodell und Zugriffsschicht neu entworfen werden. Ein Exportskript nach CSV/SQL ist dafür in ca. einem Tag machbar **[Annahme]**.

---

## 16. Klausurvorbereitung

### 16.1 Zwanzig Prüfungsfragen mit Musterantworten

**F1. Was bedeutet „Cloud-Native“ nach CNCF, und warum ist der Weinkeller cloud-native und nicht nur „in der Cloud gehostet“?**
Cloud-native Systeme sind nach der CNCF lose gekoppelt, resilient, gut verwaltbar und beobachtbar. Durch robuste Automatisierung lassen sie sich häufig und vorhersehbar ändern. Container und Microservices nennt die Definition als Beispiele, nicht als Pflicht. Der Weinkeller nutzt ausschließlich Managed Services, skaliert automatisch bis auf null, ist komplett als IaC beschrieben, wird per CI/CD ausgerollt und hat Logs, Metriken und Traces. Ein „Lift and Shift“ der Excel-Datei auf eine EC2-Instanz wäre nur Cloud-Hosted: gleiche Architektur, manueller Betrieb, Kosten rund um die Uhr.

**F2. Nennen Sie die fünf NIST-Merkmale von Cloud Computing und zeigen Sie je eines am Weinkeller.**
On-demand Self-Service: `sam deploy` legt alle Ressourcen ohne Ticket an. Broad Network Access: Die App greift per HTTPS aus WLAN oder Mobilfunk zu. Resource Pooling: Lambda-Umgebungen laufen auf geteilten Firecracker-MicroVMs, der Kunde wählt nur die Region. Rapid Elasticity: Lambda skaliert pro Request von 0 auf n und zurück. Measured Service: Abgerechnet wird pro Request, GB-Sekunde und Request Unit, AWS Budgets überwacht die Kosten.

**F3. Ordnen Sie Lambda, DynamoDB und EC2 in die Servicemodelle ein.**
EC2 ist IaaS: Der Kunde verwaltet Betriebssystem, Runtime, Anwendung und Daten. Lambda ist FaaS: Der Kunde liefert nur Code und Konfiguration, AWS betreibt alles darunter. DynamoDB ist ein Backend-as-a-Service: Der Kunde liefert nur Daten und Konfiguration. FaaS und BaaS sind feinere Unterformen von PaaS, die Vorlesung ordnet Lambda und DynamoDB deshalb als PaaS ein. Serverless = FaaS + BaaS.

**F4. Warum Lambda und nicht EC2 oder Fargate?**
Die Last ist winzig und unregelmäßig (ca. 50 Requests am Tag). Lambda kostet im Leerlauf nichts und liegt komplett im Always Free Tier. EC2 kostet rund um die Uhr ca. 11 USD plus Patchaufwand, Fargate hat keine echte Skalierung auf null und braucht für Internetzugriff Netzwerkbausteine. Die Nachteile von Lambda (Cold Starts, 15 min Laufzeitgrenze, Lock-in) wiegen hier wenig: Requests dauern unter einer Sekunde, und ein gelegentlicher Cold Start von unter einer Sekunde ist für eine Einzelperson akzeptabel.

**F5. Warum DynamoDB und nicht RDS oder Aurora?**
DynamoDB ist serverlos, braucht keine VPC und keine Verbindungsverwaltung, skaliert im On-Demand-Modus auf null Kosten und ist bis 25 GB Storage kostenlos. RDS kostet auch ungenutzt ca. 14 USD im Monat und zwingt Lambda in eine VPC. Für die externen APIs bräuchte es dann ein NAT Gateway (ca. 38 USD). Der Preis von DynamoDB ist, dass alle Access Patterns vorab entworfen werden müssen und es keine Joins gibt. Bei 18 bekannten Zugriffsmustern und einer Person ist das gut beherrschbar.

**F6. Was ist Single-Table-Design, und welche Vor- und Nachteile hat es?**
Alle Entitäten (Wein, Buchung, Revision, EAN-Cache, Upload) liegen in einer Tabelle und werden über zusammengesetzte Schlüssel wie `WINE#<id>` / `TX#<id>` unterschieden. Zusammengehörige Daten bilden eine Item Collection und lassen sich mit einer Query lesen. Atomare Änderungen über mehrere Entitäten gehen mit `TransactWriteItems` in einer Tabelle. Nachteile: Das Modell ist schwerer zu lesen, neue Zugriffsmuster brauchen ggf. einen neuen GSI, und Ad-hoc-Analysen sind umständlich. Ein konstanter GSI-Partition-Key wie `TX` ist bei großen Datenmengen ein Hot-Partition-Risiko, hier aber unkritisch.

**F7. Wie verhindert das Backend negative Bestände, auch bei zwei gleichzeitigen Verkäufen?**
Eine Buchung und die Änderung des materialisierten Bestandszählers `stockQty` werden in **einer** DynamoDB-Transaktion geschrieben. Die Bestandsänderung hat die Bedingung `stockQty >= :menge`. Kommen zwei Verkäufe gleichzeitig, gewinnt einer, der andere scheitert an der Bedingung und erhält `409 INSUFFICIENT_STOCK`. Es gibt also kein Lesen-dann-Schreiben mit Race Condition, sondern eine serverseitig atomar geprüfte Bedingung. Die Buchungen bilden das unveränderliche Event-Log, der Zähler ist eine materialisierte Sicht darauf.

**F8. Was ist Idempotenz, und wie wird sie umgesetzt?**
Eine Operation ist idempotent, wenn ihre mehrfache Ausführung dasselbe Ergebnis hat wie die einmalige. Mobile Netze verlieren Antworten, und die App wiederholt dann den Request. Ohne Idempotenz würde ein Einkauf doppelt gebucht. Die App erzeugt pro Vorgang eine ULID und sendet sie als `Idempotency-Key`, das Backend nutzt sie als Schlüssel der Buchung und schreibt mit `attribute_not_exists`. Eine Wiederholung mit gleichem Inhalt liefert die gespeicherte Antwort (`200`, `Idempotent-Replayed: true`), mit anderem Inhalt `409`.

**F9. HTTP API, REST API oder Lambda Function URL – warum HTTP API?**
Die HTTP API hat einen eingebauten JWT-Authorizer für Cognito, Throttling pro Route und Access Logs. Sie kostet ca. 1 USD statt 3,50 USD pro Million Requests. Die REST API bietet zusätzlich API Keys, Usage Plans, WAF und Request-Validierung, die hier nicht gebraucht werden. Eine Function URL hätte keinen JWT-Authorizer und kein Routen-Throttling, die Authentifizierung müsste der Code selbst machen. Damit ist die HTTP API die minimale Lösung, die alle Anforderungen erfüllt.

**F10. Beschreiben Sie den Login und die Absicherung eines API-Aufrufs.**
Die App öffnet über AppAuth die Cognito Managed Login Page in einem Custom Tab (OAuth 2.0 Authorization Code Flow mit PKCE, kein Client Secret in der App). Nach Passwort und TOTP erhält sie einen Code und tauscht ihn mit dem PKCE-Verifier gegen Access-, ID- und Refresh-Token. Das Refresh Token liegt verschlüsselt im Android Keystore. Jeder API-Aufruf trägt `Authorization: Bearer <AccessToken>`. Der JWT-Authorizer prüft Signatur, Issuer, Audience und Ablauf, **bevor** Lambda läuft. Die Funktion prüft zusätzlich `token_use = access` (Defense in Depth).

**F11. Was bedeutet das Shared Responsibility Model bei Serverless, und wie wird Least Privilege umgesetzt?**
AWS verantwortet die Sicherheit **der** Cloud: Rechenzentren, Hardware, Hypervisor, Betriebssystem und Runtime-Patches. Der Kunde verantwortet die Sicherheit **in** der Cloud: Code, Abhängigkeiten, IAM, Daten und Konfiguration. Bei Serverless verschiebt sich die Grenze stark zu AWS, die Verantwortung für IAM und Code bleibt aber. Jede der fünf Funktionen hat eine eigene Rolle mit genau den nötigen Aktionen auf genau den nötigen Ressourcen, z. B. `lookup` nur auf `EAN#*`-Items per `dynamodb:LeadingKeys`. Fotos werden über Presigned URLs (Valet Key) hochgeladen, die App bekommt nie AWS-Credentials.

**F12. Ist der Weinkeller eine Microservice-Architektur?**
Nein, er ist eine modulare Serverless-Anwendung. Die fünf Funktionen teilen sich bewusst eine Tabelle und verletzen damit „Database per Service“, weil Wein und Buchung atomar zusammen geändert werden müssen. Getrennte Datenbanken bräuchten eine Saga mit Kompensation. Microservices lösen vor allem organisatorische Probleme mehrerer Teams, hier gibt es eine Person und einen Bounded Context. Die Aufteilung in Funktionen folgt Berechtigungen, Timeouts und Fehlerisolation, nicht Teams.

**F13. Welche Resilienzmuster schützen vor ausfallenden externen APIs?**
Timeouts: Verbindungsaufbau 1 s, Antwort 2,5 s, Gesamtbudget 8 s. Retry: einmal, mit Exponential Backoff und Full Jitter, nur bei 5xx, 429 und Timeouts. Circuit Breaker: Nach 3 Fehlern in Folge wird die Quelle 300 s lang übersprungen. Cache-Aside: Ergebnisse werden 180 Tage gecacht, bei Ausfall darf ein veralteter Eintrag geliefert werden (Serve Stale). Bulkhead: Der Lookup ist eine eigene Funktion mit eigenem Throttling, ein hängender Anbieter blockiert also nicht die Bestandsbuchungen.

**F14. Warum ist der EAN-Lookup synchron, die Etikett-OCR aber asynchron?**
Der Nutzer steht beim Scannen vor dem Regal und wartet auf das Ergebnis. Ein Cache-Treffer kommt in ca. 100 ms, ein externer Abruf typischerweise in 1–2 s, beides weit unter dem 30-s-Limit der HTTP API. Ein asynchroner Ablauf (Polling, Queue) würde nur Komplexität ohne Nutzen bringen. Die OCR hängt dagegen natürlich an einem Ereignis („Objekt in S3 hochgeladen“): S3 löst die Funktion asynchron aus, Lambda wiederholt Fehler zweimal und legt endgültig gescheiterte Events in eine SQS-DLQ. Die App fragt den Status per `GET /v1/uploads/{id}` ab.

**F15. Was ist ein Cold Start, und warum wird keine Provisioned Concurrency genutzt?**
Gibt es keine warme Ausführungsumgebung, muss Lambda eine MicroVM starten, den Code laden und die Initialisierung ausführen. Die Init-Phase dauert bei Python mit Powertools ca. 300–600 ms. Minimiert wird das durch kleine Pakete, arm64, SDK-Clients außerhalb des Handlers und Lazy Imports. Provisioned Concurrency würde Umgebungen dauerhaft warm halten, kostet aber ca. 2–3 USD pro Monat und Umgebung. Sie widerspricht außerdem Scale-to-Zero, was bei einem Nutzer nicht gerechtfertigt ist.

**F16. Wie werden Config, Port Binding, Disposability und Logs der 12-Factor-App bei Serverless umgesetzt?**
Config: Konfiguration kommt als Umgebungsvariablen aus dem SAM-Template, Geheimnisse aus SSM Parameter Store, im Code steht nichts Umgebungsspezifisches. Port Binding: Wörtlich nicht anwendbar, weil die Funktion keinen Port bindet. Sinngemäß erfüllt, denn der Dienst ist über den HTTPS-Endpunkt der API eigenständig erreichbar. Disposability: Umgebungen können jederzeit beendet werden, deshalb sind alle Schreibvorgänge idempotent. Logs: JSON nach stdout, Lambda leitet sie an CloudWatch Logs weiter, es gibt keine Logdateien.

**F17. Wie ist die Observability aufgebaut, und warum sind die Alarmschwellen absolute Werte?**
Die drei Säulen sind strukturierte JSON-Logs mit Korrelations-ID, Metriken (Standardmetriken plus 10 Custom Metrics per Embedded Metric Format) und verteilte Traces mit X-Ray. Bis zu 8 CloudWatch-Alarme (nur prod) melden per SNS-E-Mail Fehler, Throttling, Latenz und Ausfälle externer Quellen, ein Dashboard bündelt alles. Bei 1–2 Requests pro 5 Minuten wäre eine Fehlerquote statistisch sinnlos, denn ein Fehler ergibt sofort 50 % oder 100 %. Deshalb lautet die Schwelle „mindestens 1 Fehler“. Kostenalarme laufen separat über AWS Budgets.

**F18. Warum AWS SAM, und was passiert bei einem fehlgeschlagenen Deployment?**
SAM ist eine CloudFormation-Erweiterung mit Kurzschreibweisen für Lambda, API und Events, braucht kein Bootstrapping (wichtig im Learner Lab, wo CDK scheitert) und bietet `sam local` und `sam sync`. Das Template beschreibt alles deklarativ, ein Deploy erzeugt ein Change Set. Scheitert eine Ressource, rollt CloudFormation den Stack automatisch auf den letzten funktionierenden Stand zurück. Bei Lambda wird per Alias `live` umgeschaltet. Ein Canary-Deployment wurde verworfen, weil bei 50 Requests am Tag im 5-Minuten-Fenster des Canarys meist gar kein Request ankommt und es damit kein Signal gibt. Rollback heißt deshalb: Alias zurücksetzen bzw. Revert-Commit.

**F19. Unterscheiden Sie Hochverfügbarkeit und Disaster Recovery, und nennen Sie RPO und RTO des Weinkellers.**
Hochverfügbarkeit hält den Dienst bei Teilausfällen wie dem Ausfall einer AZ ohne Unterbrechung am Laufen. Sie ist hier durch Multi-AZ-Managed-Services eingebaut. Disaster Recovery stellt den Dienst nach einem schweren Ausfall wieder her, etwa nach Datenverlust oder dem Verlust einer Region. RPO ist der maximal tolerierte Datenverlust (PITR: ca. 5 min), RTO die maximal tolerierte Ausfallzeit (ca. 2 h für einen Restore). Für den Verlust der Region gilt Zero-Footprint-DR: keine Infrastruktur in einer Zweitregion, Wiederaufbau per IaC und CSV-Export mit RTO von ca. 1 Tag.

**F20. Was kostet die Lösung im Vergleich zu EC2 + RDS, und wann kippt der Vergleich?**
Serverless kostet beim angenommenen Profil mit Always Free ca. 0,01 USD/Monat für prod und ca. 0,05 USD für prod + dev. EC2 + RDS kosten in Frankfurt mindestens ca. 28 USD/Monat, hochverfügbar ca. 75 USD, auch ohne Nutzung. Serverless kostet pro Million Requests ca. 3,80 USD, der Break-even liegt deshalb bei ca. 7 Mio. Requests im Monat (knapp 3 Requests/s Dauerlast). Serverless gewinnt bei niedriger oder schwankender Last, Server bei hoher Dauerlast. Betriebsaufwand (TCO) verschiebt den Punkt zusätzlich Richtung Serverless.

### 16.2 Glossar (30 Begriffe)

| Begriff | Erklärung |
|---|---|
| **Access Pattern** | Konkrete Leseanfrage, z. B. „alle Buchungen eines Zeitraums“, für die das DynamoDB-Schlüsselschema im Voraus entworfen wird. |
| **API Gateway** | Managed „Frontdoor“ vor dem Backend: Routing, TLS, Authentifizierung, Throttling und Logging. Es ist kein Backend for Frontend. |
| **Availability Zone (AZ)** | Ein oder mehrere physisch getrennte Rechenzentren einer Region mit eigener Strom- und Netzversorgung. Multi-AZ schützt vor dem Ausfall eines Standorts. |
| **Backoff mit Jitter** | Wiederholungsstrategie mit exponentiell wachsender, zufällig gestreuter Wartezeit, damit viele Clients nicht gleichzeitig erneut anfragen. |
| **Bulkhead** | Abschottung von Teilsystemen (hier: eigene Lookup-Funktion), damit ein Fehler in einem Teil nicht alle Ressourcen blockiert. |
| **Cache-Aside** | Die Anwendung liest zuerst aus dem Cache und holt bei einem Fehltreffer die Daten aus der Quelle und legt sie in den Cache. |
| **Canary Deployment** | Ein kleiner Teil des Traffics geht zuerst auf die neue Version, erst bei fehlerfreiem Verlauf alles. |
| **Circuit Breaker** | Schaltet nach wiederholten Fehlern einer Abhängigkeit für eine Zeit auf „offen“ und ruft sie dann gar nicht mehr auf. Das spart Wartezeit und schont den Anbieter. |
| **Cold Start** | Zusätzliche Latenz beim ersten Aufruf einer neuen Lambda-Ausführungsumgebung (MicroVM starten, Code laden, Init-Code ausführen). |
| **Conditional Write** | DynamoDB-Schreibvorgang, der nur ausgeführt wird, wenn eine Bedingung auf dem gespeicherten Item gilt. Das ist die Grundlage für Invarianten und Optimistic Locking. |
| **Datenresidenz vs. Datensouveränität** | Residenz heißt, die Daten liegen physisch in einer Region (Frankfurt). Souveränität heißt, nur die eigene Rechtsordnung hat Zugriff. Diese bietet ein US-Anbieter wegen des CLOUD Act nicht vollständig. |
| **Dead Letter Queue / On-Failure Destination** | Ablage für Ereignisse, die nach allen Wiederholungen nicht verarbeitet werden konnten. So geht nichts verloren und es kann analysiert werden. |
| **Embedded Metric Format (EMF)** | JSON-Logformat, aus dem CloudWatch automatisch Metriken erzeugt, ohne `PutMetricData`-Aufrufe. |
| **Event-driven Architecture** | Komponenten reagieren auf Ereignisse (z. B. „Objekt erstellt“), statt sich direkt aufzurufen. Das koppelt Sender und Empfänger lose. |
| **Execution Environment** | Isolierte Firecracker-MicroVM, in der Lambda eine Funktion ausführt. Sie wird für weitere Aufrufe wiederverwendet und jederzeit beendet. |
| **Global Secondary Index (GSI)** | Zusätzlicher Index mit eigenem Partition- und Sort Key, der weitere Access Patterns ohne Scan ermöglicht. Er ist eventually consistent. |
| **Idempotenz** | Mehrfaches Ausführen einer Operation hat dieselbe Wirkung wie einmaliges. Das ist Voraussetzung für sichere Retries. |
| **Infrastructure as Code (IaC)** | Infrastruktur wird deklarativ in versionierten Dateien beschrieben und automatisiert, reproduzierbar ausgerollt (hier: AWS SAM). |
| **JSON Web Token (JWT)** | Signiertes, selbstbeschreibendes Token mit Claims (`sub`, `exp`, `aud`), das ohne Datenbankabfrage geprüft werden kann. |
| **Least Privilege** | Jede Identität erhält nur genau die Rechte, die sie für ihre Aufgabe braucht. |
| **On-Demand Capacity Mode** | DynamoDB-Abrechnung pro Lese-/Schreibanfrage ohne Kapazitätsplanung. Sie skaliert automatisch und kostet im Leerlauf nur den Speicher. |
| **Point-in-Time Recovery (PITR)** | Kontinuierliches Backup von DynamoDB. Damit lässt sich eine Tabelle auf jede Sekunde der letzten 35 Tage in eine neue Tabelle wiederherstellen. |
| **PKCE** | „Proof Key for Code Exchange“ (RFC 7636): Erweiterung des Authorization Code Flow, mit der öffentliche Clients wie Apps ohne Client Secret sicher Tokens erhalten. |
| **Presigned URL (Valet Key)** | Zeitlich begrenzte, signierte URL, mit der ein Client genau ein Objekt hoch- oder herunterladen darf, ohne eigene AWS-Credentials. |
| **RPO / RTO** | Recovery Point Objective = maximal tolerierter Datenverlust (Zeit). Recovery Time Objective = maximal tolerierte Zeit bis zur Wiederherstellung. |
| **Scale-to-Zero** | Ohne Last laufen keine Instanzen, und es fallen keine Rechenkosten an. Das ist das Kernmerkmal von Serverless. |
| **Shared Responsibility Model** | Aufteilung der Sicherheitsverantwortung: AWS für die Cloud selbst, der Kunde für alles, was er in die Cloud bringt und konfiguriert. |
| **Single-Table Design** | DynamoDB-Modellierung, bei der alle Entitäten einer Anwendung in einer Tabelle mit generischen Schlüsseln (`PK`, `SK`) liegen. |
| **Throttling (Token Bucket)** | Ratenbegrenzung: Pro Zeiteinheit werden Tokens nachgefüllt (Rate), ein Bucket erlaubt kurze Spitzen (Burst). Überzählige Requests erhalten `429`. |
| **ULID** | „Universally Unique Lexicographically Sortable Identifier“: 128-Bit-ID aus Zeitstempel und Zufall, die sich zeitlich sortieren lässt und offline auf dem Client erzeugt werden kann. |

---

## 17. Spickzettel (1 Blatt)

> Beidseitig bedrucktes A4-Blatt. Druckfertige Fassung: `Weinkeller_Spickzettel.pdf` im selben Ordner. Teil A beschreibt den Weinkeller, Teil B die Vorlesungsgrundlagen mit Bezug zum Weinkeller.

### A. Weinkeller

**Architektur (1 Satz):** Android-App → **API Gateway HTTP API** (Cognito-**JWT-Authorizer**, Throttling, Access Logs) → **5 Lambdas** (Python 3.13, arm64, Powertools, keine VPC) → **DynamoDB** (Single Table + GSI1, On-Demand, PITR 35 d) / **S3** (Fotos, Presigned URLs) → optional **Textract** per S3-Event (async, 2 Retries, SQS-DLQ). Betrieb: CloudWatch (Logs, EMF, Alarme, Dashboard), X-Ray, SNS-Mail, Budgets. IaC **AWS SAM**, CI/CD **GitHub Actions**. Region `eu-central-1` (Lab `us-east-1`). Stacks `weinkeller-dev` / `weinkeller-prod` aus einem Template.

**Lambdas** (Aufteilung nach Rechten, Timeouts, Fehlerisolation, nicht nach Teams):

| Funktion | Trigger | Timeout / RAM | Rechte (Kern) | Besonderheit |
|---|---|---|---|---|
| `lookup` | E1, sync | 10 s / 256 MB | DDB `EAN#*` Get/Put/Query, `WINE#*` BatchGet | Cache, Circuit Breaker, Token Bucket, externe HTTPS-Calls |
| `wines` | E2–E12, sync | 6 s / 256 MB | DDB `WINE#*`/`EAN#*` inkl. Transaktion, `DeleteItem` nur `EAN#*` | Bestand, Idempotenz, If-Match |
| `reports` | E13–E15, sync | 10 s / 512 MB | DDB nur lesen | FIFO, Facetten, CSV ≤ 5 MB |
| `media` | E16–E19, sync | 6 s / 256 MB | S3 `uploads/*` + `photos/*`, DDB `UPLOAD#*`/`WINE#*` | Presigned POST/GET, Copy nach `photos/` |
| `label-ocr` | S3 `ObjectCreated` `uploads/*.jpg`, async | 30 s / 256 MB | Textract `DetectDocumentText`, S3 Get `uploads/*` | 2 Retries, On-Failure → SQS-DLQ; nur bei `EnableLabelOcr` |

Keine Funktion hat `dynamodb:Scan`, `s3:DeleteObject` oder `iam:*`.

**Endpunkte** (`/v1`): E1 `GET lookup/{ean}` · E2/E3 `GET`/`POST wines` · E4–E6 `GET`/`PATCH`/`DELETE wines/{id}` (DELETE = archivieren) · E7 `POST …/restore` · E8/E9 `GET`/`POST wines/{id}/transactions` · E10 `POST …/{txId}/void` · E11 `POST …/{txId}/correct` · E12 `GET transactions` · E13 `GET reports/summary` · E14/E15 `GET exports/inventory.csv` / `transactions.csv` · E16/E17 `POST uploads` / `GET uploads/{id}` · E18 `POST wines/{id}/photos` · E19 `DELETE wines/{id}/photos/{photoId}` (nur ausblenden).

**Datenmodell** (`PK`/`SK`, GSI1 `GSI1PK`/`GSI1SK`, 18 Access Patterns, **kein Scan**):

| Entität | PK | SK | GSI1PK / GSI1SK |
|---|---|---|---|
| Wein | `WINE#<ulid>` | `META` | `WINE` bzw. `WINE#ARCHIVED` / `<name>#<jahr>#<id>` |
| Revision | `WINE#<ulid>` | `REV#000001` | – |
| Buchung | `WINE#<ulid>` | `TX#<ulid>` | `TX` / `<datum>#<txId>` |
| EAN-Cache | `EAN#<ean>` | `LOOKUP` | – |
| Jahrgangs-Zeiger | `EAN#<ean>` | `VINTAGE#<jahr\|NV>` | – (Eindeutigkeit EAN + Jahrgang) |
| Upload | `UPLOAD#<ulid>` | `META` | – |

Geld in Cent (`N`), IDs = ULIDs vom Client, Zeit ISO-8601 UTC. Tabelle: On-Demand mit Deckel 1 000 RRU/s und 100 WRU/s, PITR 35 d, AWS owned key, kein TTL, keine Streams, Deletion Protection in prod. Ein Wein = **EAN + Jahrgang** (Erzeuger nutzen dieselbe EAN über Jahre).

**Bestand und „nichts löschen“:** Buchung + `stockQty` in **einer** `TransactWriteItems`, Bedingung `stockQty >= :q` → sonst **409 `INSUFFICIENT_STOCK`**. Event-Log + materialisierte Sicht. Typen `PURCHASE` / `SALE` / `WITHDRAWAL` (ohne Preis = Eigenverbrauch/Geschenk). Storno (`void`) und Korrektur statt Ändern. Stammdaten-Änderung → Revision. Soft Delete nur bei Bestand 0 (`STOCK_NOT_ZERO`). IAM verbietet `DeleteItem` auf `WINE#*`. Selbstprüfung: Metrik `StockMismatch`.

**FIFO-Beispiel:** 6 × 12,90 € (03/2025) + 6 × 13,50 € (01/2026), Verkauf 2 × 19,50 € → Einstand 2 × 12,90 = 25,80 €, **Gewinn 13,20 €**, Bestand 10, **Restwert** 4 × 12,90 + 6 × 13,50 = **132,60 €**.

**API-Regeln:** JSON, Fehler als RFC 9457 Problem Details (`urn:weinkeller:problem:<slug>`). **Idempotency-Key** = ULID = Ressourcen-ID → `attribute_not_exists` → Replay **200** + `Idempotent-Replayed: true`, anderer Inhalt → **409**. **If-Match** + `version` → **412** (veraltet) / **428** (fehlt). Paginierung per `nextToken` (= `LastEvaluatedKey`). Kein CORS (nur native App). Codes: 200 · 201 · 400 · 401 (Gateway) · 404 · 409 · 412 · 413 (Body > 16 KB) · 415 · 428 · 429 · 500 · 503 (DDB-Throttling, `Retry-After`).

**Abläufe:**
- **Scan + Anlage:** `GET lookup/{ean}` → Cache-Treffer? sonst OFF → UPCitemdb → Cache (180 d, negativ 7 d) → Vorschlag + eigene Jahrgänge → `POST wines` (Idempotency-Key, `initialPurchase`) → Transaktion (Wein + Jahrgangs-Zeiger + Erstkauf) → 201 oder 409 `WINE_ALREADY_EXISTS`.
- **Verkauf:** `POST wines/{id}/transactions` → Put TX (`attribute_not_exists`) + Update Wein (`stockQty >= q`) → 201 / 409 / Replay 200.
- **Foto + OCR:** `POST uploads` → Presigned POST (300 s, 1 B–5 MB, `image/jpeg`, fester Key) → Upload direkt nach `uploads/` → S3-Event → `label-ocr` → Textract → Ergebnis am `UPLOAD#`-Item → App pollt `GET uploads/{id}` → `POST wines/{id}/photos` kopiert nach `photos/`.
- **Login:** AppAuth → Cognito Managed Login im Custom Tab → Code + PKCE-Verifier → Access/ID/Refresh Token → `Authorization: Bearer` → Gateway prüft JWT vor Lambda.

**Pflichtabwägungen (X statt Y, weil …):**
- **Lambda** statt EC2/Fargate: Scale-to-Zero, 0 USD im Free Tier, kein Patchen. EC2 ≈ 11 USD/Monat inkl. IPv4. Contra: Cold Start, 15 min, Lock-in.
- **DynamoDB** statt RDS/Aurora: serverlos, keine VPC, kein NAT (≈ 38 USD), 25 GB frei, atomare Transaktionen. RDS ≈ 14 USD + Storage. Contra: Access Patterns vorab, keine Joins.
- **HTTP API** statt REST/Function URL: nativer JWT-Authorizer, Routen-Throttling, ≈ 1 statt 3,50 USD/Mio. REST nur nötig für API Keys/Usage Plans/WAF. Function URL: kein JWT, kein Routen-Throttling.
- **Cognito** statt API Key/IAM: Nutzeridentität, MFA, Token-Ablauf. API Key ist kein Auth-Mechanismus, IAM/SigV4 hieße AWS-Credentials in der App.
- **Lookup synchron** (Nutzer wartet, ≤ 8 s Budget, Cache ≈ 100 ms). **OCR asynchron** (natürliches Ereignis „Upload“, Retries, DLQ).
- **Single Table** statt Multi-Table: Wein + Buchung atomar, eine Query pro Wein. **SAM** statt CDK/Terraform: kein Bootstrap (Lab!), Serverless-Kurzschreibweise. **GitHub Actions** statt CodePipeline: Code liegt dort, kostenlos.

**Security:**
- **Cognito:** Essentials, nur Admin legt Nutzer an, MFA TOTP (prod Pflicht, dev optional), Passwort ≥ 14, Public Client ohne Secret, Authorization Code + **PKCE**, Access/ID 60 min, Refresh 30 d (Android Keystore), Token Revocation.
- **JWT-Authorizer** prüft Signatur (JWKS), `iss`, `aud`/`client_id`, `exp` vor Lambda. Code prüft zusätzlich `token_use = access` (Defense in Depth).
- **IAM:** eine Rolle pro Funktion, `dynamodb:LeadingKeys` begrenzt auf Präfixe. CI: GitHub OIDC → Deploy-Rolle → CloudFormation-Service-Rolle (`iam:PassRole`). Lab: alles über `LabRole`.
- **S3:** Block Public Access (4×), Bucket Owner Enforced, SSE-S3, `aws:SecureTransport`-Deny, Versionierung, Presigned POST 300 s / GET 900 s (**Valet Key**). Lifecycle: `uploads/` 7 d, `photos/` nie.
- **Secrets:** SSM `SecureString` (Standard kostenlos) statt Secrets Manager (0,40 USD/Secret). Keine Secrets in Env-Variablen oder Git.
- **Throttling** (rps/Burst): Stage 10/20, Lookup 2/5, Uploads 1/5, Exports 1/2.
- **OWASP API 2023:** API1 BOLA → ULIDs, später Owner im PK + LeadingKeys · API2 → Cognito/PKCE/MFA · API3 → Pydantic `extra=forbid` · API4 → Throttling, 16 KB, 5 MB, Timeouts · API7 SSRF → feste Host-Allowlist · API8 → BPA, TLS, IaC, Checkov · API10 → externe Antworten validieren, kürzen.

**Resilienz:** Timeouts 1 s Verbindung / 2,5 s Antwort / 8 s Lookup-Budget / Lambda 10 s / HTTP API 30 s (hart). 1 Retry mit **Exponential Backoff + Full Jitter**, nur bei 5xx/429/Timeout, `Retry-After` > 2 s → kein Retry. **Circuit Breaker** in-memory: 3 Fehler in Folge → 300 s offen. **Cache-Aside** + **Serve Stale**. UPCitemdb **Token Bucket** 6/min (Limit 100/Tag). **Bulkhead** = eigene Lookup-Funktion. Kein Negativ-Cache bei Fehlern. Async: 2 Retries + DLQ (14 d), Alarm bei ≥ 1 Nachricht.

**Observability:** JSON-Logs nach stdout (`correlation_id` = API-Gateway-Request-ID, steht auch im Fehler-JSON; nie geloggt: Tokens, Presigned URLs, Bodies in prod, E-Mail), Retention 7 d dev / 30 d prod, Log Groups im Template. **10 EMF-Metriken** (`LookupCacheHit`, `ExternalLookupFailure`, `ExternalLookupLatency`, `BottlesPurchased`, `BottlesSold`, `InsufficientStockRejected`, `IdempotentReplay`, `StockMismatch`, `OcrProcessed`, `OcrFailed`), 1 Dimensionskombination `{service, stage}`. **X-Ray** aktiv. **8 Alarme nur prod:** API 5xx ≥ 1, Latenz p95 > 3 s, 4xx ≥ 50, Lambda Errors ≥ 1, Throttles ≥ 1, externe Fehler ≥ 5/15 min, DDB-Throttles ≥ 1, DLQ ≥ 1. Absolute Schwellen, weil Prozente bei 1–2 Requests/5 min sinnlos sind.

**CI/CD:** lint (ruff, mypy, cfn-lint, actionlint) → test (pytest + **moto**, Hypothesis, Coverage ≥ 85 %) → security (pip-audit, bandit, checkov) → `sam build` + `sam package` (**Build once, deploy many**) → Push auf `main`: deploy dev + Integrationstests → Tag `backend-v*` + Required Reviewer: deploy prod + Smoke-Test. **AllAtOnce** + Alias `live`: Canary (`Canary10Percent5Minutes`) liefert bei 50 Req/Tag kein Signal, im Lab fehlt die CodeDeploy-Rolle. Rollback: CloudFormation automatisch, Alias auf Version n−1, Revert-Commit.

**Verfügbarkeit und DR:** Multi-AZ inklusive, seriell ≈ 99,89 % (Produkt der SLAs). **PITR**: RPO ≈ 5 min, RTO ≤ 2 h (Restore in **neue** Tabelle → `TableNameOverride`). On-Demand-Backup vor Migrationen. CSV-Export monatlich (RPO 1 Monat). Region weg → **Zero-Footprint-DR**: IaC in `eu-west-1` + CSV-Import, RTO ≈ 1 Tag. Global Tables verworfen (Last Writer Wins bricht die Bestandsinvariante). Restore quartalsweise üben.

**Kosten (Monat):** prod ≈ **0,01 USD**, prod + dev ≈ **0,05 USD** (Always Free). Listenpreis ohne Free Tier ≈ 7,30 USD, davon 6 USD Dashboards und 0,90 USD Alarme (Observability ist bei Kleinstlast der Kostentreiber). Grenzkosten ≈ **3,80 USD/Mio. Requests** (HTTP API 1,20 + Lambda 0,70 + DDB 1,89). **EC2 + RDS ≈ 28 USD** (EC2 7,01 + IPv4 3,65 + EBS 0,76 + RDS 13,87 + Storage 2,66), HA ≈ 75 USD. **Break-even ≈ 7,4 Mio. Req/Monat ≈ 3 req/s** (≈ 5 000 × Annahme). Budget 5 USD: Warnung 1 USD Ist, 5 USD Ist, 5 USD Prognose (Budgets nicht in Echtzeit → technische Deckel nötig).

**Kostenfallen:** NAT Gateway ≈ 38 USD · Interface Endpoints ≈ 8 USD/AZ · öffentliche IPv4 3,65 USD · Logs ohne Retention · Metrik-Kardinalität (0,30 USD je Kombination) · rekursive S3-Trigger · `AnalyzeDocument` statt `DetectDocumentText` · Provisioned Concurrency · Secrets Manager · KMS CMK (1 USD/Key) · > 10 Alarme / > 3 Dashboards.

**Lab vs. Account:** Lab = `us-east-1`, nur **LabRole**, kein OIDC (Credentials als Secrets, ≈ 4 h gültig), kein CDK-Bootstrap, nur dev, keine Budgets/Alarme, `DeploymentTarget=learnerlab`. Account = `eu-central-1`, Rolle pro Funktion, GitHub OIDC, Budgets, Free Tier (vor 15.07.2025: 12 Monate; danach Credits bis 200 USD/6 Monate; Always Free gilt immer).

**Grenzen → Ausweg:** 1 Nutzer → `OWNER#<sub>` im PK + ABAC (Session-Tag + LeadingKeys) · online-only → Room + Outbox (Idempotenz trägt) · Export > 5 MB → S3 + Presigned GET · große Reports → Streams → `STATS#`-Items oder Export + Athena · Hot Partition → `TX#<jahr>` · Web-Client → S3 + CloudFront + CORS.

### B. Vorlesung, auf den Weinkeller bezogen

**Cloud-Native:** CNCF = lose gekoppelt, resilient, verwaltbar, beobachtbar, automatisiert (Container/Microservices nur Beispiele). **Cloud-enabled** = bestehende Workloads mit wenig Änderung verlagert. **Cloud-native** = Architektur + Betriebsmodell + Entwicklungsprinzipien für hohe Änderungsfähigkeit. 25 Microservices auf Kubernetes sind **nicht automatisch** cloud-native → Gefahr **verteilter Monolith**. Ein gut strukturierter Monolith ist keine Notlösung. Zusätzlich zu 12-Factor nötig: DevOps/klare Verantwortung, automatisierte Delivery, Observability.

**Architekturarbeit:** **Prinzip** = übergeordnete Leitlinie, **Pattern** = konkrete wiederverwendbare Lösung für ein wiederkehrendes Problem. 7 Stufen: Business → Qualitätsziele → Prinzipien → Patterns → 12-Factor → Referenzarchitektur → Services. Ziel 12-Factor: **portabel, automatisierbar, für dynamische Cloud-Umgebungen**. Well-Architected = Betrieb, Sicherheit, Zuverlässigkeit, Performance, Kosten, Nachhaltigkeit.

**12-Factor:** I Codebase: 1 Repo → dev + prod · II Dependencies: gepinnt + Hashes · III Config: Env + SSM · IV Backing Services: per Name/URL austauschbar · V Build/Release/Run: `sam build` → Change Set + Version → Alias `live` · VI Processes: zustandslos · VII Port Binding: sinngemäß über HTTPS-Endpunkt · VIII Concurrency: 1 Umgebung je parallelem Request · IX Disposability: idempotente Writes · X Dev/Prod Parity: gleiches Template · XI Logs: stdout → CloudWatch · XII Admin: Skripte im Repo.

**NIST + Modelle:** On-demand Self-Service (`sam deploy`), Broad Network Access (HTTPS mobil), Resource Pooling (Firecracker), Rapid Elasticity (0 → n → 0), Measured Service (pro Request). IaaS (EC2) · PaaS (Beanstalk; Vorlesung: auch Lambda/DynamoDB) · **FaaS** (Lambda) + **BaaS** (DynamoDB, S3, Cognito) = Serverless · CaaS (Fargate) · SaaS. Bereitstellung: Public (gewählt), Private, Hybrid, Multi-Cloud.

**Serverless vs. Kubernetes:** K8s = Container-Orchestrierung mit Self-Healing, Rollouts, Portabilität. Kosten trotzdem fix: EKS-Control-Plane ≈ 73 USD/Monat + Nodes, dazu Cluster-Betrieb. Lohnt bei vielen Services und Teams oder gleichmäßiger Last. Weinkeller: 1 Person, 50 Req/Tag → Serverless.

**BFF vs. API Gateway:** Gateway = technische Frontdoor (Routing, TLS, Auth, Throttling). BFF = clientspezifische Backend-Schicht, die Daten für **einen** Client zuschneidet. Weinkeller: API ist bereits app-zugeschnitten (Lookup liefert Vorschlag + Jahrgänge), eigener BFF erst bei zweitem Client.

**Shared Responsibility:** AWS = Sicherheit **der** Cloud, Kunde = Sicherheit **in** der Cloud. Grenze hängt vom Servicemodell ab: IaaS → Kunde patcht Gast-OS. PaaS → Provider patcht DB-Engine. **Immer Kunde:** Zugriffsrechte (z. B. Bucket-Rechte), Datenklassifizierung, Identitäten/MFA. Rechenzentrum = Provider. Weinkeller: Code, Dependencies, IAM, Daten, Konfiguration.

**IAM:** 4 Fragen: **Wer** (Principal)? **Welche Ressource**? **Welche Aktion**? **Unter welchen Bedingungen** (Condition: Quell-IP, MFA, TLS)? **Authentifizierung** = wer bist du, **Autorisierung** = was darfst du (angemeldet ohne Policy = darf nichts). **User** = dauerhafte Identität mit langlebigen Credentials. **Rolle** = temporär angenommen, kurzlebige Credentials (Lambda-Rollen, GitHub OIDC). **Federation** = Vertrauen IdP ↔ SP, Token statt eigener Passwörter. **SSO** = Nutzersicht „einmal anmelden“. Cognito ist der IdP der App.

**Verschlüsselung:** **at Rest** → Provider- oder eigene KMS-Schlüssel (hier SSE-S3, AWS owned key). **in Transit** → TLS (hier: TLS-Pflicht am Bucket, HTTPS-only API). **in Use** → Confidential Computing/TEE gegen Memory Dumps und kompromittierte Hypervisoren (hier nicht nötig). „Verschlüsselt = sicher“ ist unvollständig: Welcher Zustand ist geschützt, wer kontrolliert den Schlüssel? KMS = erzeugen, speichern, Zugriff, Protokoll, Rotation, Sperrung. **HSM** = manipulationsgeschützte Hardware (FIPS 140-2/3). **BYOK** = eigener Schlüssel im Cloud-KMS, **KYOK** = Provider kann technisch nicht zugreifen, **HYOK** = Schlüssel bleibt außerhalb der Cloud. Weinkeller: keine CMK (1 USD/Key), private Daten.

**Netzwerk (warum keine VPC):** **VPC** = softwaredefinierter Netzwerkrahmen („Haus“), **Subnetz** = IP-Bereich („Zimmer“), CIDR-Blöcke dürfen sich nicht überschneiden. **Route Table** = Ziel → nächster Hop, `0.0.0.0/0 → Internet Gateway`. **NAT Gateway** = nur ausgehend aus privatem Subnetz. **ALB** = Layer 7 (Host/Pfad-Routing). **Site-to-Site VPN** = verschlüsselt On-Prem ↔ VPC. **Transit Gateway** = Hub-and-Spoke statt Vollvermaschung. Weinkeller: Lambda ohne VPC erreicht DynamoDB/S3/Textract (IAM + TLS) und externe APIs direkt. In einer VPC bräuchte es NAT (≈ 38 USD) oder Endpoints.

**HA, DR, Deployment:** **HA** hält den Dienst beim Ausfall einzelner Komponenten verfügbar, **DR** stellt ihn nach schweren Ereignissen innerhalb definierter Ziele wieder her. **RTO** = maximal tolerierte Zeit bis zur Wiederherstellung, **RPO** = maximal tolerierter Datenverlust (Zeitraum). **Zero-Footprint-DR** = in der Sekundärregion keine/kaum Infrastruktur, Wiederherstellung per Backup + IaC → für nicht kritische Workloads mit Kostenfokus (= Weinkeller). **Standby** = Kernkomponenten vorab bereit → kleinere RTO, höhere Kosten. **Canary** = erst kleiner Traffic-Anteil auf die neue Version. **Blue/Green** = Umschalten zwischen zwei vollständigen Umgebungen, schneller Rollback (bei Lambda: Alias). **Rolling** = Instanzen nacheinander ersetzen.

**Souveränität:** **Datenresidenz** (Daten in Frankfurt) ≠ **Souveränität** (nur eigene Rechtsordnung hat Zugriff). US-Anbieter unterliegt dem **CLOUD Act**. Vendor Lock-in ist ein Baustein technologischer Souveränität. Weinkeller: private Weindaten, Lock-in bewusst getauscht gegen Betriebsfreiheit. Exit: Domain-Logik ohne boto3, OIDC-Standard, OpenAPI, CSV-Export.

**Zahlen:** Lambda frei 1 Mio. Aufrufe + 400 000 GB-s, max. 15 min, Antwort 6 MB, 1 000 Concurrency/Region (neue Accounts weniger) · DynamoDB 25 GB frei, Item ≤ 400 KB, Transaktion ≤ 100 Items, Partition ≤ 1 000 WCU / 3 000 RCU, Transaktion = 2 × WRU · HTTP API Timeout 30 s · Presigned max. 7 d (begrenzt durch Credential-Laufzeit) · PITR 35 d · Cognito Essentials 10 000 MAU frei · CloudWatch frei: 10 Metriken, 10 Alarme, 3 Dashboards, 5 GB Logs · X-Ray 100 000 Traces · Datentransfer 100 GB/Monat frei.

**Merksätze:** „Serverless = keine Leerlaufkosten, nicht keine Server.“ · „Bedingung im Write statt Lesen-dann-Schreiben.“ · „Retry nur mit Idempotenz.“ · „Ein ungetestetes Backup ist kein Backup.“ · „Lock-in ist ein bewusster Tausch gegen Betriebsfreiheit.“ · „Bei Kleinstlast kostet Beobachten mehr als Rechnen.“

---

## Quellen

Stand der Recherche: Dezember 2026. Preise und Kontingente sind **[veränderlich]** und vor einem Deploy auf den Originalseiten zu prüfen.

**Vorlesung (Repository `Sommer2019/S5`, Ordner `Virtualisation_Cloud/`)**
- `01_Virt_Cloud_gesamt.pdf`
- `02_Cloud_bis0812_gesamt.pdf` (aktuellster Stand)
- `03_Cloud-Computing-Gesamt-ohne-Lösungen.pdf`

**Standards und Grundlagen**
- CNCF Cloud Native Definition v1.0: https://github.com/cncf/toc/blob/main/DEFINITION.md
- The Twelve-Factor App: https://12factor.net/
- NIST SP 800-145, The NIST Definition of Cloud Computing: https://csrc.nist.gov/pubs/sp/800/145/final
- RFC 9457, Problem Details for HTTP APIs: https://www.rfc-editor.org/rfc/rfc9457
- RFC 7636, Proof Key for Code Exchange (PKCE): https://www.rfc-editor.org/rfc/rfc7636
- ULID Specification: https://github.com/ulid/spec
- OWASP API Security Top 10 (2023): https://owasp.org/API-Security/editions/2023/en/0x11-t10/
- AWS Well-Architected Framework, Shared Responsibility: https://docs.aws.amazon.com/wellarchitected/latest/security-pillar/shared-responsibility.html

**AWS-Dokumentation**
- Lambda Runtimes: https://docs.aws.amazon.com/lambda/latest/dg/lambda-runtimes.html
- Lambda Quotas: https://docs.aws.amazon.com/lambda/latest/dg/gettingstarted-limits.html
- Lambda Scaling: https://docs.aws.amazon.com/lambda/latest/dg/scaling.html
- HTTP API vs. REST API: https://docs.aws.amazon.com/apigateway/latest/developerguide/http-api-vs-rest.html
- DynamoDB Billing verstehen: https://docs.aws.amazon.com/amazondynamodb/latest/developerguide/bp-understanding-billing.html
- DynamoDB On-Demand mit konfigurierbarem Höchstdurchsatz: https://aws.amazon.com/blogs/database/introducing-configurable-maximum-throughput-for-amazon-dynamodb-on-demand
- Textract DetectDocumentText: https://docs.aws.amazon.com/textract/latest/dg/how-it-works-detecting.html
- AWS Free Tier (Billing): https://docs.aws.amazon.com/awsaccountbilling/latest/aboutv2/free-tier.html
- CloudWatch-Kosten verstehen und senken: https://aws.amazon.com/premiumsupport/knowledge-center/cloudwatch-understand-and-reduce-charges
- AWS Academy: https://aws.amazon.com/training/awsacademy/

**AWS-Preise und Ankündigungen**
- Lambda: https://aws.amazon.com/lambda/pricing/
- API Gateway: https://aws.amazon.com/api-gateway/pricing/
- DynamoDB On-Demand: https://aws.amazon.com/dynamodb/pricing/on-demand
- S3: https://aws.amazon.com/s3/pricing/
- Cognito: https://aws.amazon.com/cognito/pricing
- Textract: https://aws.amazon.com/textract/pricing/
- Rekognition (verworfene Alternative): https://aws.amazon.com/rekognition/pricing/
- CloudWatch: https://aws.amazon.com/cloudwatch/pricing/
- EC2 On-Demand: https://aws.amazon.com/ec2/pricing/on-demand/
- VPC (NAT Gateway, öffentliche IPv4): https://aws.amazon.com/vpc/pricing/
- RDS for PostgreSQL: https://aws.amazon.com/rds/postgresql/pricing
- Free Tier mit Credits ab 15.07.2025: https://aws.amazon.com/blogs/aws/aws-free-tier-update-new-customers-can-get-started-and-explore-aws-with-up-to-200-in-credits
- Öffentliche IPv4-Adressen im Free Tier (02/2024): https://aws.amazon.com/fr/about-aws/whats-new/2024/02/aws-free-tier-750-hours-free-public-ipv4-addresses/

**Preisvergleiche Dritter (nur Plausibilisierung)**
- db.t4g.micro nach Region: https://sparecores.com/database/aws/db.t4g.micro
- db.t4g.micro Monatskosten: https://www.bytebase.com/dbcost/rds/instance/db.t4g.micro/

**Externe Produktdaten**
- Open Food Facts API: https://openfoodfacts.github.io/openfoodfacts-server/api/
- Open Food Facts, Nutzungsbedingungen der API: https://support.openfoodfacts.org/help/en-gb/12-api-data-reuse/94-are-there-conditions-to-use-the-api
- Open Food Facts, Lizenz (ODbL): https://wiki.openfoodfacts.org/ODBL_License
- UPCitemdb API und Pläne: https://www.upcitemdb.com/wp/docs/main/development/plan/
