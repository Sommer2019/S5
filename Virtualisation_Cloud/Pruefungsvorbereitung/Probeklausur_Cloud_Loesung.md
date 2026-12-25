# Musterlösung Probeklausur Virtualisierung und Cloud Computing

Zu [`Probeklausur_Cloud.md`](Probeklausur_Cloud.md). **Erwartungshorizont:** Eigene Formulierungen mit den Kernpunkten zählen voll. Bei Aufgabe 3 gibt es viele richtige Lösungen; bewertet wird die **begründete Herleitung**. Als Beispiel dient das Cloud Native Café (passend zum [Spickzettel](CloudNativeCafe_Spickzettel.pdf)). Hintergrund: [Zusammenfassung](Zusammenfassung_Cloud.md).

---

## Aufgabe 1 – Kurzfragen (28 P., je 2 P.)

1. **Nein.** Es fehlen On-Demand Self-Service und schnelle Elastizität, meist auch die Verbrauchsmessung. Das ist Virtualisierung, noch keine Cloud nach NIST.
2. Server gibt es weiterhin, der **Provider** betreibt sie. Gemeint sind: keine Serververwaltung, automatische Skalierung (bis null) und Bezahlung nach Nutzung.
3. Die Engine patcht der **Provider**, weil es ein PaaS-Dienst ist. Zugriffsrechte und Daten bleiben **immer beim Kunden**.
4. **Falsch.** Multi-AZ schützt vor dem Ausfall eines Standorts. Eine versehentliche Löschung oder Ransomware wird mitrepliziert. Nur ein getrenntes Backup führt auf einen früheren Stand zurück.
5. **Standby:** synchrone Kopie für **Ausfallsicherheit**, übernimmt beim Failover, beantwortet klassisch keine Lesezugriffe. **Read Replica:** asynchrone Kopie für **Leseleistung**, kann leicht veraltet sein.
6. Die Rolle liefert **kurzlebige, automatisch erneuerte** Zugangsdaten. Ein Zugangsschlüssel gilt dauerhaft und kann im Code oder Repository landen.
7. 30 · 24 · 60 · 0,001 = **43,2 Minuten**. Das ist das **Fehlerbudget** (bei einem SLO von 99,9 %).
8. **Publish/Subscribe** (z. B. SNS, dahinter je System eine Queue). Der Sender muss die Empfänger nicht kennen, und fällt einer aus, sind die anderen nicht betroffen.
9. Queues stellen meist **mindestens einmal** zu, eine Nachricht kann also doppelt ankommen. Ohne Idempotenz würde z. B. zweimal abgebucht.
10. **Push:** Die Pipeline rollt aus und braucht Zugriff auf die Umgebung. **Pull:** Ein Operator im Cluster holt den Sollzustand aus Git und korrigiert Abweichungen selbst.
11. **Nein.** Der Datenstandort ist nicht der Rechtsstandort. Ein US-Anbieter kann nach dem CLOUD Act zur Herausgabe verpflichtet sein, auch für Daten in der EU. Es hilft, die Schlüssel außerhalb des Anbieters zu halten.
12. **DORA** ist die Verordnung und gilt unmittelbar in allen Mitgliedstaaten (Finanzsektor). NIS2 ist eine Richtlinie und braucht ein nationales Umsetzungsgesetz.
13. Der Snapshot hängt an der Basisplatte und liegt meist auf **demselben Storage**. Fällt dieser aus, sind beide weg. Er taugt zum schnellen Zurückrollen, z. B. vor einem Update.
14. Der Container startet nur einen **Prozess auf dem vorhandenen Kernel**. Die VM muss erst ein komplettes Betriebssystem booten.

---

## Aufgabe 2 – Virtualisierung und Container (32 P.)

### 2.1 Hypervisor (7 P.)

**a)** Der Hypervisor bildet physische Ressourcen auf virtuelle ab, teilt sie den VMs zu (1 P.) und **isoliert** die VMs voneinander (1 P.). **Typ 1** läuft direkt auf der Hardware, z. B. ESXi, geringer Overhead, Rechenzentrum (1 P.). **Typ 2** läuft als Anwendung auf einem Betriebssystem, z. B. VirtualBox, für Entwicklung und Test (1 P.).

**b)** *Problem:* Der Gast glaubt, mit echter Hardware zu sprechen; der Hypervisor muss privilegierte Zugriffe abfangen, das kostet Zeit (1 P.). *Lösung:* Der Gast weiß, dass er virtualisiert ist, und ruft den Hypervisor direkt über Hypercalls auf, z. B. mit virtio-Treibern; das beschleunigt vor allem I/O (1 P.). *Preis:* angepasstes Betriebssystem oder Treiber nötig, die vollständige Kapselung wird aufgeweicht (1 P.).

### 2.2 Over-Commitment (8 P.)

**a)**
- vCPU: 12 · 4 + 2 · 8 = 64; 64 / 24 ≈ **2,67 : 1** (1,5 P.)
- RAM: 12 · 16 + 2 · 64 = 320 GB; 320 / 256 = **1,25 : 1** (1,5 P.)

**b)** 2 · 320 = 640 GB auf 256 GB → **2,5 : 1** (2 P.). Das liegt weit über 1,5 : 1. Der Host lagert RAM auf Platte aus (Paging), die VMs werden praktisch unbenutzbar (1 P.).

**c)** Zwei davon, je 1 P.: weniger Belegung je Host (höchstens 256 · 1,5 = 384 GB VM-RAM **im ganzen Cluster**), dritter Host, Neustart-Prioritäten für kritische VMs, VMs passend dimensionieren, mehr RAM.

### 2.3 VMs im Netzwerk (je 1 P.)

1. **Bridged:** eigener Teilnehmer mit eigener IP.
2. **NAT:** ausgehend über die Adresse des Hosts, von außen nicht ansprechbar.
3. **Internal:** nur VMs desselben Hosts untereinander.
4. **Host-Only:** Verbindung nur zwischen Host und VM.

### 2.4 Container (8 P.)

**a) (je 1 P.)**
- *Isolation:* VM stark (eigener Kernel), Container schwächer (geteilter Host-Kernel).
- *Ressourcen:* VM schwer (eigenes Betriebssystem, Start in Minuten), Container leicht (Start in Sekunden).
- *Betriebssystem:* VM frei wählbar, Linux-Container brauchen einen Linux-Kernel.

**b)** **Namespaces** bestimmen, was ein Prozess **sieht** (1 P.), **cgroups**, wie viel er **verbraucht** (1 P.). Ohne Namespaces sähe der Container fremde Prozesse und Netze; ohne cgroups könnte er den ganzen Host auslasten (1 P.).

**c)** Container aus dem Image `firma/shop`, Version `1.4`, erzeugen und im Hintergrund starten (`-d`), Name `shop` (1 P.). Port 80 des Hosts wird auf Port 8080 im Container geleitet (1 P.).

### 2.5 Kubernetes (5 P.)

**a)** Compose reicht für mehrere Container **auf einem Host**, z. B. Entwicklung (1 P.). Kubernetes braucht man über **viele Knoten**: Selbstheilung, Skalierung, Rolling Updates, Lastverteilung (1 P.).

**b)** Mehrheit = ⌊n/2⌋ + 1. Bei **5 Knoten** ist die Mehrheit 3, also sind 2 Ausfälle erlaubt (2 P.; bei 4 Knoten nur 1). Bei 6 Knoten ist die Mehrheit 4, wieder nur 2 Ausfälle: mehr Kosten, keine zusätzliche Toleranz (1 P.).

---

## Aufgabe 3 – Eigene Anwendung am Beispiel Café (60 P.)

*(A) = Annahme. Eigene Projekte, z. B. der Weinkeller, sind genauso richtig.*

### 3.1 Ziele und Anforderungen (12 P.)

**a)** Ein Café will bekannter werden, online Bestellungen annehmen und seine Verkäufe auswerten, ohne hohe Personal- und Fixkosten (1 P.). Nutzer: Gäste, Personal, die Inhaber Frank und Martha (1 P.). Kernfunktionen (2 P.): Speisekarte ansehen, online bestellen, täglichen Verkaufsbericht per Mail erhalten.

**b) (je 1 P., nur mit Zahl)**
- Antwortzeit: 95 % der Seitenabrufe unter 300 ms (A)
- Verfügbarkeit: 99,9 % im Monat, also höchstens rund 43 Minuten Ausfall (A)
- Last: 50 Anfragen/s normal, 500/s nach dem TV-Auftritt, ohne manuellen Eingriff (A)
- Wiederanlauf: RTO ≤ 4 h, RPO ≤ 24 h (A)

**c)** Höchste Priorität: **Elastizität und Verfügbarkeit**, weil der TV-Auftritt eine kurze, hohe Lastspitze bringt und jede verlorene Bestellung Umsatz kostet (1 P.). In Kauf genommen: Fixkosten für Load Balancer, NAT Gateways und zwei Instanzen sowie Bindung an AWS (1 P.).

**d)** *Lastspitze ohne Eingriff* → Elastizität → **zustandslose, horizontal skalierte** Webserver → **ALB und Auto Scaling**. (Vollständige Kette 2 P.)

### 3.2 Architektur (22 P.)

**a)** Beispielskizze:

```
Gast ──> CloudFront (A) ──> S3 (statische Seite) ──Replikation──> S3, 2. Region
  │
  │ HTTP (im Lab), HTTPS (A)
  │
┌─┼─ Region ───────────────────────────────────────────────────────────┐
│ │ ┌─ VPC ─────────────────────────────┐                              │
│ │ │        AZ a       │      AZ b     │                              │
│ │ │ öffentlich        │               │    EventBridge (täglich)     │
│ └─┼────> Application Load Balancer    │          │                   │
│   │         NAT       │      NAT      │          ▼                   │
│   │ privat   │        │       │       │    Lambda Bericht ──> SNS ───┼──> E-Mail
│   │          ▼ HTTP   │       ▼ HTTP  │          ▲                   │
│   │       EC2 PHP     │    EC2 PHP    │          │ Aufruf, Antwort   │
│   │        (Auto Scaling, 2 bis 6)    │          ▼                   │
│   │ privat   └────────┬───────┘ 3306  │    Lambda Extractor          │
│   │                   ▼               │    (per ENI im VPC)          │
│   │ Standby (A) <─ RDS MariaDB <──────┼──────────┘                   │
│   └───────────────────────────────────┘                              │
│ CloudWatch, CloudTrail · IAM-Rollen, Secrets Manager                 │
└──────────────────────────────────────────────────────────────────────┘
```

Punkte: Client und Edge 1 · Eingang 1 · Compute 1 · Daten 1 · Protokolle 1 · Region und AZs 1 · VPC, öffentlich/privat 1 · lesbar und beschriftet 1.
Nur der Extractor ist mit dem VPC verbunden, um RDS zu erreichen. Die Bericht-Funktion ruft ihn auf, bleibt selbst außerhalb und erreicht SNS ohne NAT Gateway.

**b) (je 2 P.: Grund und Nachteil)**
- **RDS statt MariaDB auf EC2**, weil Patches und Backups automatisch laufen und die Pflege vorher Überstunden gekostet hat. *Nachteil:* kostet dauernd, kein Zugriff auf das Betriebssystem.
- **Lambda statt Cronjob für den Bericht**, weil der Cronjob den Webserver bremst und eine eigene Instanz rund um die Uhr liefe, obwohl sie nur Minuten gebraucht wird. *Nachteil:* Kaltstart, höchstens 15 Minuten Laufzeit.

Ebenso richtig: EC2 statt Lambda für den Shop, weil die fertige PHP-Anwendung unverändert läuft (*Nachteil:* Betriebssystem selbst patchen).

**c)** Der **Bericht-Service** ist vom Shop getrennt und serverlos. Der **Shop** selbst ist noch ein Monolith auf virtuellen Maschinen; fachlich sinnvoll wäre die Trennung in Menü- und Bestell-Service (A) (2 P.). Die Webserver sind zustandslos, der Zustand liegt in RDS und S3. Dadurch kann jede Instanz jede Anfrage bearbeiten und jederzeit ersetzt werden (2 P.).

*Diese ehrliche Einordnung ist kein Nachteil: Bewertet wird die Begründung. Schwachstelle zum Nennen: Der Bericht liest direkt in der Shop-Datenbank, beide hängen also am selben Schema.*

**d) (je 1 P.)**
- **HA:** Der Ausfall einer Instanz oder AZ wird automatisch überstanden: Der ALB leitet um, Auto Scaling startet Ersatz. Die Datenbank braucht dafür Multi-AZ (A), im Lab ist sie ein Single Point of Failure.
- **DR:** Regionsausfall oder gelöschte Daten, Wiederanlauf nach Plan.
- **Ziele:** RTO = höchstens 4 h bis zum Betrieb, RPO = höchstens 24 h Datenverlust (A).
- **Strategie:** **Backup & Restore** (A): Stacks aus den CloudFormation-Vorlagen in der zweiten Region erstellen und den täglich kopierten Datenbank-Snapshot einspielen. Das reicht, weil 4 h Ausfall erlaubt sind und Kosten zählen. Lassen sich 4 h im Test nicht halten: Pilot Light.

**e)** Jede Funktion hat eine **eigene IAM-Rolle** mit minimalen Rechten. Die **Security Groups** verweisen aufeinander: ALB → Webserver → Datenbank, die Datenbank nimmt Port 3306 nur von Webservern und Extractor an. TLS auch intern (A). (Zwei Punkte genügen, je 1 P.)

### 3.3 Kommunikation, Deployment, Betrieb (13 P.)

**a) (je 2 P.)**
- **Synchron:** Speisekarte und Bestellung über HTTP, weil der Gast auf das Ergebnis wartet.
- **Asynchron:** Versand des Berichts über SNS, weil niemand auf die Zustellung warten muss und weitere Empfänger ohne Codeänderung dazukommen.

**b)**
- *Ausrollen (1 P.):* `git push` → CodeCommit → CodePipeline → CloudFormation ändert den Stack. Eine neue Shop-Version kommt als AMI ins Launch Template, die Instanzen werden nach und nach getauscht (Instance Refresh) (A).
- *Zurückrollen (1 P.):* `git revert` stellt die alte Vorlage wieder her; schlägt ein Update fehl, rollt CloudFormation selbst zurück. Beim Bericht zeigt der Lambda-Alias wieder auf die alte Version (A).
- *Reproduzierbar (2 P.):* Infrastruktur als Code in Git, getrennte Stacks für Netz und Anwendung, gleiche Vorlage für Test, Produktion und zweite Region mit anderen Parametern, keine manuellen Änderungen (sonst Drift).
- *Secrets (1 P.):* Secrets Manager, z. B. das Datenbankpasswort; nie in Code oder Repository.

**c)** *Horizontal:* Webserver über Auto Scaling, Lambda (1 P.). *Vertikal:* Instanzklasse von RDS, EC2-Typ, Speichergröße der Lambda (1 P.). *Erkennen (2 P.):* CloudWatch mit CPU, gesunden Zielen am ALB, 5xx-Fehlern, Latenz und Datenbankverbindungen, dazu Logs und ein Alarm bei Verletzung des SLO. Der Engpass ist RDS, weil es nicht mit den Webservern mitwächst.

### 3.4 Sicherheit und Datenschutz (8 P.)

**a)** Gäste sind anonym, Personal meldet sich über Cognito an (A) (1 P.). Dienste nutzen **IAM-Rollen** ohne feste Schlüssel (1 P.). Least Privilege: Die Bericht-Funktion darf nur den Extractor aufrufen und an genau ein SNS-Topic senden (1 P.).

**b)** Öffentlich sind nur der Load Balancer und die Website-Dateien in S3 (1 P.). Schutz: HTTPS und Web Application Firewall am ALB (A), Webserver und Datenbank in privaten Subnetzen, Admin-Zugang über Session Manager statt offenem Port 22 (1 P.).

**c)** *Ruhezustand:* Verschlüsselung mit KMS; *Übertragung:* TLS (A, im Lab nur HTTP) (1 P.). Die Schlüssel verwaltet hier der Provider im KMS, die Rechte daran der Kunde (1 P.). *Mehr Souveränität:* Schlüssel außerhalb des Anbieters halten, personenbezogene Daten sparsam speichern, Export und Exit testen (PHP und MariaDB laufen überall), für schutzbedürftige Daten souveränes Angebot oder europäischen Anbieter wählen (1 P.).

### 3.5 Weiterentwicklung (5 P.)

- **Vorschlag (1 P.):** Den Shop auf **Container** umstellen, z. B. ECS mit Fargate und Autoscaling hinter demselben ALB (A).
- **Warum (2 P.):** Die PHP-Anwendung läuft fast unverändert, das Patchen des Betriebssystems entfällt und Container sind portabel. Lambda lohnt sich hier nicht: Bei dauerhaft hoher Last bringt Scale-to-Zero nichts, und die Bezahlung pro Aufruf wird teurer. *Nachteil:* Images und Skalierungsregeln pflegen.
- **Umstellung (2 P.):** **Strangler Fig**: Der ALB bleibt der stabile Eingang, einzelne Pfade wie `/menu*` werden nacheinander auf den neuen Service geleitet, zunächst mit 10 % des Verkehrs. Bei Problemen geht der Anteil zurück auf 0.

---

## Selbsteinschätzung

| Unter 60 % in | Als Nächstes |
|---|---|
| Aufgabe 1 | Kontrollfragen in Abschnitt 27 der Zusammenfassung |
| Aufgabe 2 | Abschnitte 1–9, dazu Teile A und B der [Übungsaufgaben](Uebungsaufgaben_Cloud.md) |
| Aufgabe 3 | Abschnitt 0 lesen, dann die eigene Architektur in 8 Minuten aus dem Kopf zeichnen |
