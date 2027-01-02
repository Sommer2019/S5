# Probeklausur Virtualisierung und Cloud Computing

**Modul:** Virtualisation & Cloud Computing (Prof. Dr. Martin Hüfner / Michael Brokmann)
**Bearbeitungszeit:** 120 Minuten
**Punkte:** 120 (Faustregel: 1 Punkt ≈ 1 Minute)
**Hilfsmittel:** ein Blatt (laut Vorlesung), z. B. der [Café-Spickzettel](CloudNativeCafe_Spickzettel.pdf); Taschenrechner *(Annahme)*

**Hinweise:** Aufbau und Gewichte folgen den Folien vom 17.12. (Kurzfragen ca. 23 %, Virtualisierung ca. 27 %, eigene Anwendung ca. 50 %). Die Fragen selbst sind eigene Übungsfragen. **Begründen Sie immer.** Gleichwertige Dienste anderer Anbieter zählen ebenso. Lösung: [`Probeklausur_Cloud_Loesung.md`](Probeklausur_Cloud_Loesung.md). Mehr Aufgaben: [zweite Probeklausur](Probeklausur_Cloud_2.md), [`Uebungsaufgaben_Cloud.md`](Uebungsaufgaben_Cloud.md).

| Aufgabe | Thema | Punkte |
|---|---|---|
| 1 | Kurzfragen Cloud und Virtualisierung | 28 |
| 2 | Virtualisierung und Container | 32 |
| 3 | Cloud-Architektur der eigenen Anwendung | 60 |
| | **Summe** | **120** |

---

## Aufgabe 1 – Kurzfragen (28 Punkte)

*Je 2 Punkte. Antworten Sie kurz, präzise und mit Begründung.*

1. Ein Rechenzentrum betreibt VMs, neue VMs gibt es per Ticket nach drei Tagen. Ist das eine Private Cloud?
2. Warum ist der Begriff „serverless“ irreführend, und was ist damit gemeint?
3. Sie nutzen eine Managed Database. Wer patcht die Datenbank-Engine, wer ist für die Zugriffsrechte zuständig?
4. „Hochverfügbarkeit über mehrere Availability Zones ersetzt das Backup.“ Nehmen Sie Stellung.
5. Was unterscheidet eine Multi-AZ-Standby-Datenbank von einer Read Replica?
6. Warum ist eine Rolle für eine Lambda-Funktion besser geeignet als ein IAM-Benutzer mit Zugangsschlüssel?
7. Ein Dienst darf im Monat höchstens 0,1 % der Zeit ausfallen (30 Tage). Wie viele Minuten sind das, und wie nennt man diesen Spielraum im SRE?
8. Eine Bestellung soll drei voneinander unabhängige Systeme informieren. Welches Kommunikationsmuster wählen Sie?
9. Warum müssen Empfänger einer Queue idempotent arbeiten?
10. Was ist der Unterschied zwischen Push- und Pull-GitOps?
11. „Unsere Daten liegen in Frankfurt, also hat keine fremde Behörde Zugriff.“ Stimmt das?
12. Ist NIS2 oder DORA eine EU-Verordnung, und was folgt daraus?
13. Warum ist ein VM-Snapshot kein Backup?
14. Warum startet ein Container schneller als eine VM?

---

## Aufgabe 2 – Virtualisierung und Container (32 Punkte)

### 2.1 Hypervisor (7 Punkte)

a) Erklären Sie die Aufgabe eines Hypervisors und grenzen Sie Typ 1 und Typ 2 mit je einem Beispiel ab. *(4 P.)*

b) Welches Problem löst Paravirtualisierung, und welchen Preis hat sie? *(3 P.)*

### 2.2 Over-Commitment (8 Punkte)

Ein Virtual Host hat 24 physische Kerne und 256 GB RAM. Darauf laufen 12 VMs mit je 4 vCPUs und 16 GB RAM sowie 2 VMs mit je 8 vCPUs und 64 GB RAM.

a) Berechnen Sie das Over-Commitment-Verhältnis für CPU und RAM. *(3 P.)*

b) Ein zweiter, identisch belegter Host bildet mit dem ersten einen HA-Cluster. Wie hoch ist das RAM-Verhältnis nach dem Ausfall eines Hosts? Bewerten Sie es bei einer Vorgabe von höchstens 1,5 : 1. *(3 P.)*

c) Nennen Sie zwei Abhilfen. *(2 P.)*

### 2.3 VMs im Netzwerk (4 Punkte)

Ordnen Sie Internal, Host-Only, NAT oder Bridged zu und begründen Sie in einem Halbsatz: (1) Webserver-VM mit eigener IP im Firmen-LAN, (2) VM soll nur Updates laden, von außen aber nicht erreichbar sein, (3) zwei Test-VMs sprechen nur miteinander, (4) Datenbank-VM soll nur vom Laptop des Entwicklers (Host) erreichbar sein.

### 2.4 Container (8 Punkte)

a) Vergleichen Sie Container und VM nach Isolation, Ressourcenbedarf und Betriebssystem. *(3 P.)*

b) Was leisten Namespaces, was cgroups? Was passiert, wenn eines von beiden fehlt? *(3 P.)*

c) Erklären Sie `docker container run -d --name shop -p 80:8080 firma/shop:1.4`. *(2 P.)*

### 2.5 Kubernetes (5 Punkte)

a) Wann reicht Docker Compose, wann braucht man Kubernetes? *(2 P.)*

b) Eine Control Plane soll zwei Knotenausfälle verkraften. Wie viele Knoten brauchen Sie mindestens? Rechnen Sie nach und erklären Sie, warum ein sechster Knoten nichts bringt. *(3 P.)*

---

## Aufgabe 3 – Ihre cloud-native Anwendung (60 Punkte)

*Beziehen Sie sich auf Ihre eigene Anwendung (Projekt oder AWS-Café-Lab). Kennzeichnen Sie nicht umgesetzte Teile als **Annahme**.*

### 3.1 Ziele und Anforderungen (12 Punkte)

a) Beschreiben Sie Zweck, Nutzergruppen und drei Kernfunktionen. *(4 P.)*

b) Nennen Sie vier nicht-funktionale Anforderungen **mit messbarem Zielwert**. *(4 P.)*

c) Welche davon hat für Ihren Anwendungsfall die höchste Priorität, und welche Abwägung nehmen Sie dafür in Kauf? *(2 P.)*

d) Zeigen Sie an einer Anforderung die Kette *Ziel → Prinzip → Pattern → Dienst*. *(2 P.)*

### 3.2 Architektur und Cloud-native Microservices (22 Punkte)

a) **Skizzieren** Sie die Architektur mit Client, Edge, Eingang, Compute, Daten, Protokollen und den Grenzen Region, VPC, öffentlich/privat. *(8 P.)*

b) Begründen Sie zwei Dienstentscheidungen nach dem Muster „X statt Y, weil …“, jeweils mit einem Nachteil. *(4 P.)*

c) Wie ist die Anwendung in Services geschnitten, und wo liegt der Zustand? *(4 P.)*

d) Welche Ausfälle übersteht Ihr System? Unterscheiden Sie HA und DR, nennen Sie RTO und RPO und wählen Sie eine passende DR-Strategie. *(4 P.)*

e) Wie sichern Sie die Kommunikation zwischen den Services ab? *(2 P.)*

### 3.3 Kommunikation, Deployment, Betrieb (13 Punkte)

a) Nennen Sie einen synchronen und einen asynchronen Kommunikationsweg Ihrer Anwendung und begründen Sie. *(4 P.)*

b) Wie wird ausgerollt und zurückgerollt? Wie bleibt die Infrastruktur reproduzierbar, und wo liegen Secrets? *(5 P.)*

c) Was skaliert horizontal, was vertikal, und woran erkennen Sie im Betrieb Probleme? *(4 P.)*

### 3.4 Sicherheit und Datenschutz (8 Punkte)

a) Wie werden Nutzer und wie werden Dienste identifiziert? Zeigen Sie Least Privilege an einem Beispiel. *(3 P.)*

b) Welche Angriffsflächen sind öffentlich, und wie schützen Sie sie? *(2 P.)*

c) Wie schützen Sie die Daten im Ruhezustand und bei der Übertragung, und wer hält die Schlüssel? Was wäre für mehr digitale Souveränität zu ändern? *(3 P.)*

### 3.5 Weiterentwicklung (5 Punkte)

Die Last ist künftig rund um die Uhr hoch und gleichmäßig. Welches Redesign schlagen Sie vor, warum, und wie stellen Sie ohne großen Stichtag um?
