# Musterlösung Probeklausur 2 Virtualisierung und Cloud Computing

Zu [`Probeklausur_Cloud_2.md`](Probeklausur_Cloud_2.md). **Erwartungshorizont:** Eigene Formulierungen mit den Kernpunkten zählen voll. Bei Aufgabe 3 gibt es viele richtige Lösungen; bewertet wird die **begründete Herleitung**. Als Beispiel dient wieder das Cloud Native Café (passend zum [Spickzettel](CloudNativeCafe_Spickzettel.pdf)). Hintergrund: [Zusammenfassung](Zusammenfassung_Cloud.md).

---

## Aufgabe 1 – Kurzfragen (28 P., je 2 P.)

1. **Ja**, wenn die NIST-Eigenschaften wie Self-Service und Elastizität erfüllt sind. „Private“ heißt: nur für **eine** Organisation. Wo das Rechenzentrum steht und wer es betreibt, ist egal (hier off-premises).
2. **Nein.** Es kommt auch auf Elastizität, Automatisierung, Beobachtbarkeit und wenig Zustand an. Hängen alle zwölf Dienste eng zusammen, ist es nur ein **verteilter Monolith**.
3. **Nein.** Konten und Zugriffsrechte verwaltet **immer der Kunde**, auch bei SaaS. Abhilfe: zentrale Anmeldung (Federation), dann sperrt ein Schritt alle Zugänge.
4. **Skalierbarkeit** ist die Fähigkeit, mit mehr Ressourcen mehr Last zu schaffen. **Elastizität** heißt, dass das **automatisch** und in beide Richtungen passiert, also auch wieder herunter.
5. **Nein.** Eine Read Replica übernimmt nur **Lesezugriffe**, geschrieben wird weiter in die eine Hauptdatenbank. Es helfen eine größere Instanz, eine Queue davor oder eine horizontal skalierende Datenbank.
6. Höchstens rund **6 Stunden**, wenn der Ausfall kurz vor dem nächsten Backup kommt. RPO 1 h ist damit **nicht** erreichbar. Nötig sind häufigere Sicherungen oder Point-in-Time-Recovery.
7. 1 − (1 − 0,99)² = 1 − 0,0001 = **99,99 %**. Voraussetzung: Die Server fallen **unabhängig** voneinander aus (z. B. verschiedene Availability Zones), und das Umschalten klappt.
8. Es braucht selbst einen **Weg ins Internet**, also eine Route zum Internet Gateway. Die hat nur das öffentliche Subnetz. Die privaten Server schicken ihren ausgehenden Verkehr dorthin.
9. **Canary:** Ein Fehler trifft nur einen kleinen Teil der Nutzer. **Blue/Green:** Die alte Umgebung steht noch komplett bereit, das Zurückschalten geht sehr schnell.
10. Das Löschen ist **verboten**. Ein ausdrückliches Deny gewinnt immer gegen jedes Allow.
11. **Nein.** Bei BYOK liegt der eigene Schlüssel im Schlüsseldienst des Anbieters. Der soll nicht zugreifen, könnte es technisch aber. Erst wenn der Schlüssel unter eigener Kontrolle bleibt (KYOK, HYOK), ist das technisch verhindert.
12. **Nein.** Das Zertifikat belegt ein geregeltes Sicherheitsmanagement (**Compliance**). Souveränität fragt, **wer Zugriff und Kontrolle hat** und welches Recht gilt, z. B. der CLOUD Act bei US-Anbietern.
13. Ein Container hat **keinen eigenen Kernel**, er nutzt den des Hosts. Linux-Programme brauchen einen Linux-Kernel, unter Windows liefert ihn WSL 2 oder eine kleine Linux-VM.
14. **Drift:** Die Wirklichkeit weicht vom Code ab. Das fällt beim nächsten `terraform plan` auf; `apply` setzt die Änderung auf den Stand im Code zurück.

---

## Aufgabe 2 – Virtualisierung und Container (32 P.)

### 2.1 Konsolidierung (7 P.)

**a)** Drei Vorteile, je 1 P., z. B.:
- **Bessere Auslastung:** Statt zehn Servern mit 10 % reichen wenige, gut genutzte Hosts.
- **Weniger Strom, Platz und Hardware-Wartung.**
- **Unabhängig von alter Hardware:** VMs laufen auf neuen Hosts weiter und lassen sich verschieben.

*Risiko und Gegenmaßnahme (1 P.):* Fällt ein Host aus, stehen mehrere Anwendungen gleichzeitig still. Abhilfe: mindestens zwei Hosts mit Hochverfügbarkeit und genug Reserve.

**b)**
- **Zu Fuß (1 P.):** Betriebssystem in der VM neu aufsetzen, Anwendung installieren, Daten aus dem Backup einspielen. Sauber, kostet aber Arbeit.
- **Automatisiert (1 P.):** Ein Werkzeug wie VMware vCenter Converter kopiert das ganze System. Schnell, nimmt aber alte Treiber und Altlasten mit.
- **Empfehlung (1 P.):** Hier **zu Fuß**, um die Altlasten loszuwerden. Ausnahme: Lässt sich die Anwendung nicht neu installieren (kein Datenträger, keine Dokumentation), bleibt nur P2V.

### 2.2 Cluster planen (8 P.)

**a)** Gerechnet wird mit dem schlechtesten Fall, also **zwei** Hosts (1 P.).
- RAM: 2 · 384 GB · 1,25 = 960 GB; 960 / 16 = **60 VMs** (1 P.)
- CPU: 2 · 32 · 4 = 256 vCPUs; 256 / 4 = **64 VMs** (1 P.)
- Erlaubt sind **60 VMs**, der **RAM** begrenzt (1 P.).

**b)** 60 / 3 = 20 VMs je Host (je 1 P.):
- RAM: 20 · 16 = 320 GB; 320 / 384 ≈ **0,83 : 1**
- CPU: 20 · 4 = 80 vCPUs; 80 / 32 = **2,5 : 1**

**c)** Die Rechnung stimmt nur im **Normalbetrieb**: 72 · 16 = 1.152 GB auf 3 · 384 = 1.152 GB (1 P.). Nach einem Ausfall liegen sie auf 768 GB, das sind **1,5 : 1** und damit über der Vorgabe. Entweder bei 60 VMs bleiben, einen vierten Host kaufen oder mehr RAM einbauen (1 P.).

### 2.3 Speicher (5 P.)

**a) (je 1 P.)**
- Überbuchung: 12 · 250 = 3.000 GB zugesagt; 3.000 / 2.000 = **1,5 : 1**
- Belegt: 12 · 90 = 1.080 GB, also **54 %**
- Frei: 920 GB; 920 / 80 = **11,5 Wochen**

**b)** Ist der Datastore voll, können die VMs **nicht mehr schreiben** und bleiben stehen, und zwar alle auf diesem Datastore (1 P.). Vorher: Füllstand überwachen und z. B. bei 80 % warnen, Speicher erweitern, VMs verschieben, alte Snapshots löschen (1 P.).

### 2.4 Container (7 P.)

**a)** Der Container hat vermutlich sein eigenes **Speicherlimit** erreicht. Das setzt eine **cgroup**, deshalb spielt freier RAM auf dem Host keine Rolle; der Kernel beendet den Prozess (OOM-Killer) (1 P.). Logs und Limit prüfen, dann das Limit erhöhen oder das Speicherleck beheben (1 P.).

**b)** Drei davon, je 1 P.:

| Problem | Abhilfe |
|---|---|
| Passwort steht im Klartext in der Datei | Secret-Dienst oder eine Secret-Datei außerhalb von Git |
| Datenbank hat **kein Volume**; mit dem Container sind die Daten weg | benanntes Volume für das Datenverzeichnis und Backups |
| Port 3306 ist über den Host erreichbar | `ports` bei `db` entfernen; `web` erreicht sie intern über den Namen `db` |
| `latest` ist keine feste Version, Rollback wird unklar | feste Version angeben, z. B. `firma/shop:1.4` |
| alles auf einem Host, kein Ersatz bei Ausfall | Kubernetes oder verwalteter Containerdienst |

**c)** Alle Container teilen sich den **Kernel des Hosts**. Wer den Kernel angreift, kann alle Container erreichen; eine VM hat einen eigenen Kernel (1 P.). Maßnahme (1 P.), z. B.: nicht als root laufen lassen, kein `--privileged`, unnötige Rechte (Capabilities) entziehen.

### 2.5 Kubernetes (5 P.)

**a)** Kubernetes bemerkt, dass nur noch vier laufen, und startet **zwei neue** auf gesunden Knoten (1 P.). Prinzip: **deklarativ**. Man beschreibt den Sollzustand, Controller gleichen den Istzustand laufend an (Selbstheilung) (1 P.).

**b)** Mehrheit bei vier Knoten: ⌊4/2⌋ + 1 = **3**. Auf jeder Seite sind nur **2**, also hat keine Seite eine Mehrheit (1 P.). Es sind keine Änderungen am Cluster mehr möglich; laufende Anwendungen laufen zunächst weiter (1 P.). Besser: eine **ungerade** Zahl über **drei** Standorte verteilen, z. B. 1 + 1 + 1. Dann behält bei Ausfall eines Standorts der Rest die Mehrheit (1 P.).

*Nur einen Knoten zu ergänzen (3 + 2) genügt nicht ganz: Fällt der Standort mit drei Knoten aus, fehlt wieder die Mehrheit.*

---

## Aufgabe 3 – Eigene Anwendung am Beispiel Café (60 P.)

*(A) = Annahme. Eigene Projekte sind genauso richtig.*

### 3.1 Ziele und Anforderungen (12 P.)

**a) (je Anforderung 1 P.)**

| Nutzergruppe | Funktional | Nicht-funktional |
|---|---|---|
| Gäste | online bestellen | auch beim TV-Ansturm bedienbar, ohne manuellen Eingriff |
| Frank und Martha | täglichen Verkaufsbericht per Mail erhalten | Bericht ist jeden Tag bis 23 Uhr da (A) |

**b) (je 1 P., nur mit Zahl)**
- *„schnell“:* 95 % der Seitenabrufe unter 300 ms (A)
- *„immer erreichbar“:* 99,9 % im Monat, also höchstens rund 43 Minuten Ausfall (A)
- *„keine Daten verlieren“:* RPO höchstens 24 h bei Ausfall der Region (A)
- *„günstig“:* Bericht kostet im Leerlauf nichts, Shop läuft im Normalbetrieb mit zwei kleinen Instanzen (A)

**c)** **Verfügbarkeit gegen Kosten:** Zwei Availability Zones brauchen doppelte Instanzen, zwei NAT Gateways und eine zweite Datenbank (1 P.). Entscheidung für die Verfügbarkeit innerhalb der Region, weil jede verlorene Bestellung Umsatz kostet. Auf eine dauernd laufende zweite Region wird verzichtet, weil 4 h Ausfall erlaubt sind (1 P.).

**d)** **Kein Kubernetes:** Der Shop ist **eine** PHP-Anwendung, betreut von einem kleinen Team. Auto Scaling erfüllt die Lastanforderung schon, ein Cluster brächte nur Aufwand und Kosten. (Benennung 1 P., Begründung über Anforderung 1 P.)

### 3.2 Architektur (22 P.)

**a)** Beispielskizze:

```
                       Internet
                          │
┌─ Region ────────────────┼────────────────────────────┐
│ ┌─ VPC 10.0.0.0/16 ─────┼──────────────────────────┐ │
│ │               Internet Gateway                   │ │
│ │                       │                          │ │
│ │          Application Load Balancer               │ │
│ │              (über beide AZs)                    │ │
│ │  ┌─ AZ a ─────────────┐  ┌─ AZ b ─────────────┐  │ │
│ │  │ öffentlich         │  │ öffentlich         │  │ │
│ │  │   NAT Gateway      │  │   NAT Gateway      │  │ │
│ │  ├────────────────────┤  ├────────────────────┤  │ │
│ │  │ privat, App        │  │ privat, App        │  │ │
│ │  │   EC2 (PHP)        │  │   EC2 (PHP)        │  │ │
│ │  ├────────────────────┤  ├────────────────────┤  │ │
│ │  │ privat, Datenbank  │  │ privat, Datenbank  │  │ │
│ │  │   RDS MariaDB      │  │   Standby (A)      │  │ │
│ │  └────────────────────┘  └────────────────────┘  │ │
│ └──────────────────────────────────────────────────┘ │
│   außerhalb des VPC: S3, SNS, Secrets Manager        │
└──────────────────────────────────────────────────────┘
```

| Subnetz | `0.0.0.0/0` zeigt auf |
|---|---|
| öffentlich | Internet Gateway |
| privat, App | NAT Gateway **derselben** Availability Zone |
| privat, Datenbank | keine Standardroute nötig, nur `local` |

Punkte: Region und VPC 1 · zwei Availability Zones 1 · öffentlich/privat getrennt 1 · Load Balancer als Eingang 1 · NAT als Ausgang 1 · Datenbank privat 1 · Routen 2.

**b) (je 1 P.)**
1. Browser ruft den **Load Balancer** auf. Der wählt eine gesunde Instanz.
2. Der Webserver holt die Datenbank-Zugangsdaten über seine IAM-Rolle aus dem **Secrets Manager**.
3. Er schreibt die Bestellung in **RDS** und schickt die Bestätigung über den Load Balancer zurück.
4. **Zustand:** nur in RDS und S3. Der Webserver merkt sich nichts, deshalb kann jede Instanz die nächste Anfrage übernehmen.

**c)** Vier Merkmale, zusammen 3 P.:
- *elastisch:* ja, 2 bis 6 Webserver, Lambda bis null.
- *zustandslos:* ja, Daten liegen in RDS und S3.
- *automatisiert:* ja, Infrastruktur aus Vorlagen über eine Pipeline.
- *lose gekoppelt:* nur teilweise, der Bericht ist getrennt, der Shop selbst ist ein **Monolith**.

*Schwachstelle (1 P.):* Der Bericht liest direkt in der Shop-Datenbank. Ändert sich das Schema, geht er kaputt.

**d) (je 1 P.)**

| Ausfall | Folge |
|---|---|
| (1) Instanz | Load Balancer leitet um, Auto Scaling startet Ersatz |
| (2) Availability Zone | andere Zone übernimmt; RDS schaltet mit Multi-AZ auf das Standby um (A). Im Lab ohne Standby steht der Shop, falls die Datenbank betroffen ist |
| (3) Region | Shop ist weg. Wiederanlauf: Vorlagen in Region 2 ausführen, Snapshot einspielen, DNS umstellen (A) |
| (4) Daten gelöscht | Redundanz hilft nicht, das Löschen wird mitkopiert. Rückkehr per Point-in-Time-Recovery |

**e)** **Nein.** Tägliche Snapshots in Region 2 bedeuten bis zu 24 h Datenverlust (1 P.). Nötig ist laufende Replikation, z. B. eine Read Replica der Datenbank in Region 2, die im Notfall zur Hauptdatenbank wird. Das entspricht **Pilot Light** und kostet dauerhaft Geld (A). Den Rückstand der Replikation muss man überwachen, und gegen gelöschte Daten braucht man weiterhin Backups (1 P.).

### 3.3 Kommunikation, Deployment, Betrieb (13 P.)

**a)** Skizze und Ablauf (3 P.) (A):

```
Gast ──> Load Balancer ──> Webserver ──> Queue (SQS) ──> Lambda ──> RDS
  <── „Bestellung angenommen“ ──┘            │
                                             └──> Dead-Letter Queue
```

Der Webserver legt die Bestellung nur ab und antwortet sofort. Die Verarbeitung liest in dem Tempo, das die Datenbank verträgt; dafür wird die Zahl paralleler Lambdas **begrenzt**.

Zwei Folgen, je 1 P., z. B.:
- **Doppelte Zustellung** ist möglich, also über die Bestell-ID **idempotent** verarbeiten.
- Der Gast bekommt erst „angenommen“, nicht „fertig“. Das **Ergebnis kommt später**, z. B. als Statusseite oder Mail.
- Was mehrfach scheitert, landet in der **Dead-Letter Queue** und braucht einen Alarm.

**b)**
- *Merken (1 P.):* Alarm auf steigende 5xx-Fehler und Antwortzeiten am Load Balancer.
- *Zurück (1 P.):* alte Version wieder ausrollen: voriges Maschinen-Image im Launch Template, Vorlage per `git revert` (A).
- *Verhindern (2 P.):* automatische Tests in der Pipeline und **Canary**: erst 10 % der Anfragen auf die neue Version, messen, dann erhöhen (A). Datenbankänderungen so bauen, dass auch die alte Version noch damit läuft, sonst ist kein Rollback möglich.

**c)**
- *Fehlerbudget:* 600.000 · 0,001 = **600** fehlgeschlagene Anfragen im Monat (1 P.).
- *Bewertung:* 450 / 600 = **75 %** sind nach der halben Zeit verbraucht. Geht es so weiter, werden es rund 900, das Ziel wird verfehlt (1 P.). Folge: riskante Änderungen zurückstellen, zuerst die Ursache beheben.
- *Messwerte (je 1 P.):* z. B. Anteil der 5xx-Fehler und Antwortzeit (95 %-Wert) am Load Balancer; ebenso Datenbankverbindungen oder Länge der Queue.

### 3.4 Sicherheit und Datenschutz (8 P.)

**a)** *Sofort (2 P.):* Schlüssel **deaktivieren** und ersetzen, dann in CloudTrail prüfen, ob ihn jemand benutzt hat. Die Datei nur aus Git zu löschen reicht nicht, der Schlüssel steht weiter in der Historie. *Dauerhaft (1 P.):* **IAM-Rollen** mit kurzlebigen Zugangsdaten statt fester Schlüssel, andere Geheimnisse in den Secrets Manager.

**b) (je 1 P.)**

| Ziel | Port | Erlaubte Quelle |
|---|---|---|
| Load Balancer | 443 (A, im Lab 80) | Internet |
| Webserver | 80 | nur Security Group des Load Balancers |
| RDS | 3306 | nur Security Groups von Webserver und Bericht-Lambda |

Die Regeln verweisen auf Gruppen statt auf IP-Adressen, deshalb gelten sie auch für neu gestartete Instanzen.

**c)** Bestellungen mit Name oder Mailadresse (A). Zwei Pflichten, je 1 P., z. B.: Auftragsverarbeitungsvertrag mit dem Cloud-Anbieter, nur nötige Daten speichern und nach Frist löschen, Auskunft und Löschung auf Anfrage ermöglichen, Daten verschlüsseln. *Ohne Personenbezug genügt eine Begründung, warum keiner vorliegt; IP-Adressen in Logs nicht vergessen.*

### 3.5 Weiterentwicklung (5 P.)

- **Leicht (1 P.):** PHP-Anwendung und MariaDB laufen überall; die Daten zieht man per `mysqldump` um. S3-Dateien lassen sich kopieren.
- **Schwer (1 P.):** CloudFormation-Vorlagen, IAM-Rollen, Lambda-Anbindung, EventBridge und SNS sind AWS-spezifisch und müssen neu gebaut werden.
- **Vorbereitung (2 P.):** Shop in **Container** packen, Geschäftslogik von den AWS-Aufrufen trennen, Datenexport regelmäßig üben, Aufwand und Kosten in einer Exit-Strategie festhalten (A).
- **Antwort (1 P.):** **Ja, realistisch**, weil der Kern portabel ist. Völlige Unabhängigkeit ist aber nicht das Ziel: Verwaltete Dienste sparen dem kleinen Team viel Arbeit, diese Bindung ist ein bewusster Tausch.

---

## Selbsteinschätzung

| Unter 60 % in | Als Nächstes |
|---|---|
| Aufgabe 1 | Kontrollfragen in Abschnitt 27 der [Zusammenfassung](Zusammenfassung_Cloud.md#27-kontrollfragen-zum-selbsttest) |
| Aufgabe 2 | Abschnitte 1–9, dann 2.2 mit anderen Zahlen noch einmal rechnen |
| Aufgabe 3 | Netzwerkskizze (3.2 a) und Weg einer Anfrage (3.2 b) aus dem Kopf wiederholen |
