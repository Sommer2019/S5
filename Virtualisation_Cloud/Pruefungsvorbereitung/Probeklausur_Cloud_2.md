# Probeklausur 2 Virtualisierung und Cloud Computing

**Modul:** Virtualisation & Cloud Computing (Prof. Dr. Martin Hüfner / Michael Brokmann)
**Bearbeitungszeit:** 120 Minuten
**Punkte:** 120 (Faustregel: 1 Punkt ≈ 1 Minute)
**Hilfsmittel:** ein Blatt (laut Vorlesung), z. B. der [Café-Spickzettel](CloudNativeCafe_Spickzettel.pdf); Taschenrechner *(Annahme)*

**Hinweise:** Gleicher Aufbau wie die [erste Probeklausur](Probeklausur_Cloud.md), aber andere Fragen: mehr Fälle, mehr Fehlersuche. Aufbau und Gewichte folgen den Folien vom 17.12., die Fragen sind eigene Übungsfragen. **Begründen Sie immer.** Gleichwertige Dienste anderer Anbieter zählen ebenso. Lösung: [`Probeklausur_Cloud_2_Loesung.md`](Probeklausur_Cloud_2_Loesung.md).

| Aufgabe | Thema | Punkte |
|---|---|---|
| 1 | Kurzfragen Cloud und Virtualisierung | 28 |
| 2 | Virtualisierung und Container | 32 |
| 3 | Cloud-Architektur der eigenen Anwendung | 60 |
| | **Summe** | **120** |

---

## Aufgabe 1 – Kurzfragen (28 Punkte)

*Je 2 Punkte. Antworten Sie kurz, präzise und mit Begründung.*

1. Eine Firma lässt ihre Cloud von einem Dienstleister in dessen Rechenzentrum betreiben, aber nur für sich allein. Ist das noch eine Private Cloud?
2. „Wir haben die Anwendung in zwölf Microservices zerlegt, also ist sie cloud-native.“ Stimmt das?
3. Ein ausgeschiedener Mitarbeiter kann sich noch im SaaS-Kundensystem anmelden. Ist das ein Fehler des Anbieters?
4. Worin unterscheiden sich Skalierbarkeit und Elastizität?
5. Die Datenbank kommt bei **Schreibzugriffen** an ihre Grenze. Hilft eine Read Replica?
6. Ein Backup läuft alle 6 Stunden. Wie viel Datenverlust droht höchstens, und ist ein RPO von 1 Stunde damit erreichbar?
7. Ein Server ist zu 99 % verfügbar. Wie hoch ist die Verfügbarkeit mit einem zweiten, gleichen Server daneben, und welche Voraussetzung steckt in der Rechnung?
8. Warum liegt das NAT Gateway im öffentlichen Subnetz, obwohl es den privaten Servern dient?
9. Nennen Sie je einen Vorteil von Canary- und Blue/Green-Deployment.
10. Eine Gruppe erlaubt einem Benutzer das Löschen von Dateien, eine zweite Richtlinie verbietet es ausdrücklich. Was gilt bei AWS?
11. „Wir bringen unseren eigenen Schlüssel mit (BYOK), der Anbieter kann also nicht an die Daten.“ Stimmt das?
12. Ein Anbieter ist nach ISO 27001 zertifiziert. Ist er damit auch digital souverän?
13. Warum braucht ein Linux-Container auf einem Windows-Laptop trotzdem ein Linux?
14. Jemand ändert eine Security Group von Hand in der Konsole, obwohl alles mit Terraform verwaltet wird. Wie heißt das Problem, und wann fällt es auf?

---

## Aufgabe 2 – Virtualisierung und Container (32 Punkte)

### 2.1 Konsolidierung (7 Punkte)

Ein Betrieb hat zehn alte Server, jeder mit genau einer Anwendung und im Schnitt 10 % Auslastung.

a) Nennen Sie drei Vorteile, die eine Virtualisierung **hier** bringt, und ein neues Risiko samt Gegenmaßnahme. *(4 P.)*

b) Die Server sollen als VMs weiterlaufen. Vergleichen Sie den Umzug „zu Fuß“ mit dem automatisierten Umzug (P2V) und empfehlen Sie einen Weg für einen zwölf Jahre alten Server voller Altlasten. *(3 P.)*

### 2.2 Cluster planen (8 Punkte)

Ein Cluster hat **drei** gleiche Hosts mit je 32 physischen Kernen und 384 GB RAM. Jede VM bekommt 4 vCPUs und 16 GB RAM. Vorgabe: höchstens 4 : 1 bei der CPU und 1,25 : 1 beim RAM, und zwar **auch dann, wenn ein Host ausfällt**.

a) Wie viele VMs dürfen höchstens laufen? Welche Ressource begrenzt? *(4 P.)*

b) Wie hoch sind beide Verhältnisse im Normalbetrieb mit dieser Anzahl, wenn die VMs gleichmäßig verteilt sind? *(2 P.)*

c) Die Leitung will 72 VMs: „Beim RAM sind wir dann bei 1 : 1, also ist alles gut.“ Nehmen Sie Stellung. *(2 P.)*

### 2.3 Speicher (5 Punkte)

Auf einem Datastore mit 2.000 GB liegen 12 VMs mit Thin-Platten zu je 250 GB. Im Schnitt sind je Platte 90 GB belegt. Zusammen wachsen die Platten um 80 GB pro Woche.

a) Wie stark ist der Datastore überbucht, wie voll ist er, und nach wie vielen Wochen läuft er voll? *(3 P.)*

b) Was passiert dann, und was tun Sie vorher? *(2 P.)*

### 2.4 Container (7 Punkte)

a) Ein Container wird immer wieder beendet, obwohl der Host noch 20 GB RAM frei hat. Was ist die wahrscheinliche Ursache, und wie prüfen oder beheben Sie das? *(2 P.)*

b) Finden Sie drei Probleme in dieser Compose-Datei für den **Produktivbetrieb** und nennen Sie je eine Abhilfe. *(3 P.)*

```yaml
services:
  web:
    image: firma/shop:latest
    ports:
      - "80:8080"
  db:
    image: mariadb:11
    environment:
      MARIADB_ROOT_PASSWORD: geheim123
    ports:
      - "3306:3306"
```

c) Warum ist die Isolation eines Containers schwächer als die einer VM? Nennen Sie eine Maßnahme, die das Risiko senkt. *(2 P.)*

### 2.5 Kubernetes (5 Punkte)

a) Gewünscht sind sechs Instanzen eines Dienstes. Ein Knoten mit zwei davon fällt aus. Was tut Kubernetes, und welches Prinzip steckt dahinter? *(2 P.)*

b) Vier Control-Plane-Knoten stehen je zu zweit in zwei Rechenzentren. Die Verbindung dazwischen bricht ab. Was passiert, und wie planen Sie es besser? *(3 P.)*

---

## Aufgabe 3 – Ihre cloud-native Anwendung (60 Punkte)

*Beziehen Sie sich auf Ihre eigene Anwendung (Projekt oder AWS-Café-Lab). Kennzeichnen Sie nicht umgesetzte Teile als **Annahme**.*

### 3.1 Ziele und Anforderungen (12 Punkte)

a) Nennen Sie zwei Nutzergruppen und zu jeder eine funktionale **und** eine nicht-funktionale Anforderung. *(4 P.)*

b) Machen Sie diese Wünsche für Ihre Anwendung messbar: „schnell“, „immer erreichbar“, „keine Daten verlieren“, „günstig“. *(4 P.)*

c) Zwei dieser Ziele widersprechen sich. Welche, und wie entscheiden Sie? *(2 P.)*

d) Nennen Sie ein bekanntes Pattern oder einen Dienst, den Sie **bewusst nicht** einsetzen, und begründen Sie das mit einer Anforderung. *(2 P.)*

### 3.2 Architektur und Cloud-native Microservices (22 Punkte)

a) **Skizzieren** Sie das Netzwerk Ihrer Anwendung: Region, Availability Zones, öffentliche und private Subnetze, Eingang, Ausgang ins Internet, Datenbank. Geben Sie die Standardroute (`0.0.0.0/0`) je Subnetztyp an. Falls Ihre Anwendung kein eigenes Netz hat, skizzieren Sie die Dienste und begründen Sie, warum keines nötig ist. *(8 P.)*

b) Verfolgen Sie **eine typische Anfrage** Schritt für Schritt vom Nutzer bis zur Datenbank und zurück. Wo liegt der Zustand? *(4 P.)*

c) Wie cloud-native ist Ihre Anwendung wirklich? Prüfen Sie vier Merkmale und nennen Sie ehrlich eine Schwachstelle. *(4 P.)*

d) Was passiert bei (1) Ausfall einer Instanz, (2) Ausfall einer Availability Zone, (3) Ausfall der Region, (4) versehentlichem Löschen von Daten? *(4 P.)*

e) Der Auftraggeber verlangt plötzlich ein RPO von 5 Minuten, auch bei Ausfall der ganzen Region. Reicht Ihre bisherige Strategie? *(2 P.)*

### 3.3 Kommunikation, Deployment, Betrieb (13 Punkte)

a) Bei einer Lastspitze kommt die Datenbank nicht mehr hinterher, Anfragen laufen in Timeouts. Entkoppeln Sie die Verarbeitung mit einer Queue. Skizzieren Sie den neuen Ablauf und nennen Sie zwei Folgen, die Sie dabei beachten müssen. *(5 P.)*

b) Ein fehlerhaftes Release geht live. Wie merken Sie es, wie kommen Sie zurück, und wie verhindern Sie, dass es beim nächsten Mal alle Nutzer trifft? *(4 P.)*

c) Ihr Ziel (SLO): 99,9 % der Anfragen sind erfolgreich. Im Monat kommen 600.000 Anfragen, zur Monatsmitte sind schon 450 fehlgeschlagen. Berechnen Sie das Fehlerbudget, bewerten Sie die Lage und nennen Sie zwei Messwerte, die Sie überwachen. *(4 P.)*

### 3.4 Sicherheit und Datenschutz (8 Punkte)

a) Ein Zugangsschlüssel Ihrer Anwendung ist in einem öffentlichen Git-Repository gelandet. Was tun Sie sofort, und was ändern Sie dauerhaft? *(3 P.)*

b) Legen Sie für Eingang, Anwendung und Datenbank fest, welcher Port von welcher Quelle erreichbar ist. *(3 P.)*

c) Welche personenbezogenen Daten verarbeitet Ihre Anwendung, und welche zwei Pflichten folgen daraus? *(2 P.)*

### 3.5 Weiterentwicklung (5 Punkte)

Die Leitung fragt: „Könnten wir den Cloud-Anbieter innerhalb eines Jahres wechseln?“ Was ist in Ihrer Anwendung leicht übertragbar, was nicht, und wie bereiten Sie den Wechsel vor?
