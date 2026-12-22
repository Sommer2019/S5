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

**a)** Web-Auftritt eines Cafés ohne eigene IT (1 P.). Nutzer: Gäste, Personal, Betreiber (1 P.). Kernfunktionen (2 P.): Speisekarte ansehen, Tagesangebote filtern, Verkaufsbericht anfordern.

**b) (je 1 P., nur mit Zahl)**
- Antwortzeit: 95 % der Menüabrufe unter 300 ms (A)
- Verfügbarkeit: 99,9 % im Monat, also höchstens rund 43 Minuten Ausfall (A)
- Last: 50 Anfragen/s normal, 500/s mittags, ohne manuellen Eingriff (A)
- Wiederanlauf: RTO ≤ 1 h, RPO ≤ 24 h (A)

**c)** Höchste Priorität: **Elastizität bei niedrigen Fixkosten**, weil mittags viel und nachts fast nichts los ist (1 P.). In Kauf genommen: Kaltstarts, Anbieterbindung und eine Speisekarte, die für Sekunden veraltet sein darf (1 P.).

**d)** *Mittagsspitze ohne Eingriff* → Elastizität → **zustandslose, horizontal skalierte** Verarbeitung → **Lambda**. (Vollständige Kette 2 P.)

### 3.2 Architektur (22 P.)

**a)** Beispielskizze:

```
Gast ──HTTPS──> Route 53 / CloudFront ───────────────> S3 (statische Seite)      Edge
  │                                                                    
  └──HTTPS/JSON──> API Gateway ──> Lambda Menü ──────> DynamoDB        Region Frankfurt (A)
                        │                                              (Dienste über mehrere AZs)
                        └───────> Lambda Bericht ──> SNS ──> Mail/SMS
                                    ▲  │
             EventBridge (täglich) ─┘  │
                        ┌── VPC ───────┼────────────────────┐
                        │        Lambda Extractor           │
                        │ privates Subnetz AZ a │ AZ b      │
                        │   RDS primär  ⇄  RDS Standby      │
                        └───────────────────────────────────┘
Betrieb: CloudWatch, CloudTrail · Identität: IAM-Rollen, Cognito (A)
```

Punkte: Client und Edge 1 · Eingang 1 · Compute 1 · Daten 1 · Protokolle 1 · Region und AZs 1 · VPC, öffentlich/privat 1 · lesbar und beschriftet 1.
Nur der Extractor ist mit der VPC verbunden, um RDS zu erreichen. Die Bericht-Funktion ruft ihn auf, bleibt selbst außerhalb und erreicht SNS ohne NAT Gateway. Mit nur einer Funktion in der VPC bräuchte man für SNS einen VPC-Endpunkt oder ein NAT Gateway.

**b) (je 2 P.: Grund und Nachteil)**
- **Lambda statt EC2**, weil die Last stark schwankt und niemand Server pflegen will. *Nachteil:* Kaltstart, höchstens 15 Minuten Laufzeit, Bindung an AWS.
- **DynamoDB statt RDS für die Speisekarte**, weil nur einfache Abfragen per Schlüssel nötig sind. *Nachteil:* keine Joins, Zugriffsmuster müssen vorher feststehen. Für den Bericht deshalb RDS.

**c)** Schnitt nach Fachlichkeit: **Menü-Service** und **Bericht-Service**, jeder mit eigener Funktion und eigenen Daten, verbunden nur über API bzw. Nachrichten (2 P.). Die Funktionen sind zustandslos, der Zustand liegt in DynamoDB, RDS und S3, eine Sitzung im Token. Dadurch kann jede Instanz jede Anfrage bearbeiten (2 P.).

**d) (je 1 P.)**
- **HA:** Der Ausfall einer AZ wird automatisch überstanden (Lambda, DynamoDB, S3 regional; RDS mit Multi-AZ-Standby).
- **DR:** Regionsausfall oder gelöschte Daten, Wiederanlauf nach Plan.
- **Ziele:** RTO = höchstens 1 h bis zum Betrieb, RPO = höchstens 24 h Datenverlust (A).
- **Strategie:** **Backup & Restore** mit Infrastruktur aus Code reicht, wenn der Ablauf automatisiert und geübt ist, weil 24 h Verlust erlaubt sind und Kosten wichtig sind. Lässt sich 1 h im Test nicht halten: Pilot Light.

**e)** Jeder Service hat eine **eigene Rolle** mit minimalen Rechten, alle Aufrufe über TLS, Zugang von außen nur über das API Gateway, kein Service greift auf die Datenbank eines anderen zu. (Zwei Punkte genügen, je 1 P.)

### 3.3 Kommunikation, Deployment, Betrieb (13 P.)

**a) (je 2 P.)**
- **Synchron:** Menüabruf über REST, weil der Gast auf das Ergebnis wartet.
- **Asynchron:** Versand des Berichts über SNS, weil niemand auf die Zustellung warten muss und weitere Empfänger ohne Codeänderung dazukommen.

**b)**
- *Ausrollen (1 P.):* Pipeline baut, testet und verteilt; **Canary** gibt zuerst 10 % des Verkehrs auf die neue Version.
- *Zurückrollen (1 P.):* Alias zeigt wieder auf die vorige Lambda-Version, automatisch bei Alarm.
- *Reproduzierbar (2 P.):* gesamte Infrastruktur als Code (SAM, Terraform) in Git, gleiche Vorlage für Test und Produktion mit anderen Parametern, keine manuellen Änderungen (sonst Drift).
- *Secrets (1 P.):* Secrets Manager oder Parameter Store, nie in Code oder Repository.

**c)** *Horizontal:* Lambda-Instanzen, DynamoDB (1 P.). *Vertikal:* Instanzklasse von RDS, Speichergröße der Lambda (1 P.). *Erkennen (2 P.):* Metriken zu Fehlerrate, Latenz und Drosselung, Logs und Traces, Alarm bei Verletzung des SLO.

### 3.4 Sicherheit und Datenschutz (8 P.)

**a)** Nutzer über Cognito mit Token (A) (1 P.), Dienste über **IAM-Rollen** ohne feste Schlüssel (1 P.). Least Privilege: Die Menü-Funktion darf nur **lesend** auf genau eine Tabelle zugreifen (1 P.).

**b)** Öffentlich sind nur CloudFront und API Gateway (1 P.). Schutz: TLS, Drosselung, Eingabeprüfung, Web Application Firewall (A); Datenbank im privaten Subnetz, S3 nicht direkt öffentlich (1 P.).

**c)** *Ruhezustand:* Verschlüsselung mit KMS; *Übertragung:* TLS (1 P.). Die Schlüssel verwaltet hier der Provider im KMS, die Rechte daran der Kunde (1 P.). *Mehr Souveränität:* Schlüssel außerhalb des Anbieters halten, personenbezogene Daten sparsam speichern, Export und Exit testen, für schutzbedürftige Daten souveränes Angebot oder europäischen Anbieter wählen (1 P.).

### 3.5 Weiterentwicklung (5 P.)

- **Vorschlag (1 P.):** Compute auf **Container** umstellen, z. B. Fargate mit Autoscaling (A).
- **Warum (2 P.):** Bei dauerhaft hoher Last entfällt der Vorteil des Scale-to-Zero, Bezahlung pro Aufruf wird teurer als dauerhaft laufende Container; keine Kaltstarts, bessere Portabilität. *Nachteil:* mehr Betrieb (Images, Skalierungsregeln).
- **Umstellung (2 P.):** **Strangler Fig**: Das API Gateway bleibt der stabile Eingang, einzelne Pfade werden nacheinander auf den Container geleitet, zunächst mit kleinem Verkehrsanteil. Bei Problemen wird der Pfad zurückgeschaltet.

---

## Selbsteinschätzung

| Unter 60 % in | Als Nächstes |
|---|---|
| Aufgabe 1 | Kontrollfragen in Abschnitt 27 der Zusammenfassung |
| Aufgabe 2 | Abschnitte 1–9, dazu Teile A und B der [Übungsaufgaben](Uebungsaufgaben_Cloud.md) |
| Aufgabe 3 | Abschnitt 0 lesen, dann die eigene Architektur in 8 Minuten aus dem Kopf zeichnen |
