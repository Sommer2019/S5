# Probeklausur Software Engineering

**Modul:** Software Engineering (Grundlage: Rau/Schuster, *Agile objektorientierte Software-Entwicklung*, und die Vorlesungsfolien)
**Bearbeitungszeit:** 120 Minuten
**Punkte:** 120 (Faustregel: 1 Punkt ≈ 1 Minute)
**Hilfsmittel:** keine
**Hinweise:** Stichpunkte genügen, wenn sie vollständig und begründet sind. Diagramme dürfen skizziert werden. Code darf in Java oder Pseudo-Java geschrieben werden, Syntaxfehler kosten keine Punkte. Die Musterlösung steht in [`Probeklausur_SE_Loesung.md`](Probeklausur_SE_Loesung.md).

| Teil | Thema | Punkte |
|---|---|---|
| A | Grundlagen, Vorgehensmodelle, Agilität | 18 |
| B | Rollen, Verträge, Schätzung, Planung, Priorisierung | 29 |
| C | Anforderungen (funktional, nicht-funktional, Begriffsmodell) | 24 |
| D | Architektur, GRASP, Entwurfsmuster, Tests, Persistenz | 36 |
| E | Sicherheit und Deployment | 13 |
| | **Summe** | **120** |

---

## Teil A – Grundlagen, Vorgehensmodelle, Agilität (18 Punkte)

### Aufgabe A1 – Ziele und Scheitern (5 Punkte)

Die Bundesagentur für Arbeit stoppte das Projekt ROBASO nach rund 60 Mio. € Kosten. Es lief seit 2010 nach einer „klassischen, etablierten Entwicklungsmethode“ in einer fünfjährigen „Labor“-Phase. Erst ein Pilottest zeigte, dass die Software zu unflexibel für die Praxis war.

a) Nennen Sie drei Ursachen für das Scheitern, die sich aus dem Text ableiten lassen, und drei Maßnahmen aus der Vorlesung, die solche Fehlschläge verhindern. *(3 P.)*

b) Nennen Sie die drei Zielkategorien in Softwareprojekten. Ordnen Sie zu: (1) Verkürzung der Durchlaufzeit eines Beschaffungsvorgangs, (2) Termintreue, (3) Fehlertoleranz, (4) Wartbarkeit. *(2 P.)*

### Aufgabe A2 – Vorgehensmodelle (7 Punkte)

a) Nennen Sie die Phasen des Wasserfallmodells nach IEEE und drei Nachteile des Modells. *(3 P.)*

b) Was kennzeichnet das Spiralmodell, und warum wird es selten in Reinform eingesetzt? *(1 P.)*

c) Ist iterative Softwareentwicklung zwingend auch inkrementell? Definieren Sie beide Begriffe und begründen Sie Ihre Antwort mit einem Beispiel. *(3 P.)*

### Aufgabe A3 – Agiles Manifest (6 Punkte)

a) Nennen Sie die vier Werte des Agilen Manifests. *(2 P.)*

b) Prinzip 1 lautet „… early and continuous delivery of valuable software“, Prinzip 3 „Deliver working software frequently …“. Auf welchen Fachbegriff spielen beide an? Nennen Sie zwei Scrum-Termine und das Prinzip, aus dem sie jeweils entstanden sind. *(2 P.)*

c) Beurteilen Sie die Aussage: „Gemäß dem Agilen Manifest sind Regeln zum Entwicklungsprozess, Modellierungswerkzeuge, umfassende Dokumentation, ein Plan und ein Vertrag nicht mehr notwendig.“ *(2 P.)*

---

## Teil B – Rollen, Verträge, Schätzung, Planung (29 Punkte)

### Aufgabe B1 – Disciplined Agile Delivery und Scrum (5 Punkte)

a) Nennen Sie die drei Phasen von DAD. Welche Ergebnisse liefert die Vorbereitungsphase? Nennen Sie vier. *(2 P.)*

b) Beschreiben Sie die Aufgaben von Product Owner, Scrum Master und Architekturverantwortlichem (Architecture Owner). *(3 P.)*

### Aufgabe B2 – Vertragsgestaltung (6 Punkte)

a) Vergleichen Sie Werkvertrag (klassischer Festpreis) und Time-&-Material-Vertrag. Gehen Sie auf Vertragsgegenstand, Risikoverteilung, Rechtsgrundlage und geeignete Projekte ein. *(3 P.)*

b) Eine Hochschule will ein innovatives Portal für Auslandssemester entwickeln lassen, das in eine komplexe IT-Landschaft integriert werden muss. Welche Vertragsform empfehlen Sie? Beschreiben Sie die Stufen bis zum Vertragsabschluss und zwei Mechanismen, die beide Seiten schützen. *(3 P.)*

### Aufgabe B3 – Schätzen und Planen (12 Punkte)

a) Was sind Story Points, und warum schätzt man relativ statt in Stunden? Beschreiben Sie den Ablauf von Planning Poker. Was bedeutet die Karte „?“? *(3 P.)*

b) Ein Team hat in drei Probe-Iterationen von je 2 Wochen 18, 22 und 20 Story Points erledigt. Der priorisierte Arbeitsvorrat für das erste Release umfasst 150 Story Points.
1. Berechnen Sie die Velocity und die voraussichtliche Anzahl Iterationen und Wochen bis zum Release.
2. Warum setzt man bei der Zeitplanung nur 50–80 % der Arbeitszeit als produktiv an?
3. Unter welchen Bedingungen sind Erfahrungswerte aus einem früheren Projekt ein gutes Richtmaß?

*(4 P.)*

c) Gegeben sind Daten zu einem Burndown-Chart:

| Iteration | Restaufwand zu Beginn (SP) | Während der Iteration neu hinzugekommen (SP) |
|---|---|---|
| 1 | 60 | 0 |
| 2 | 50 | 4 |
| 3 | 44 | 8 |
| 4 | 45 | 0 |
| 5 | 35 | – |

Wie viele Story Points hat das Team in den Iterationen 1 bis 4 jeweils erledigt? Warum steigt der Restaufwand von Iteration 3 auf 4, und ist das ein schlechtes Zeichen? Wann ist der Vorrat voraussichtlich abgearbeitet, wenn keine neuen Stories hinzukommen? Was stellt die gestrichelte Ideallinie dar? *(3 P.)*

d) Was ist die Definition of Done? Nennen Sie je zwei Kriterien für externe und interne Qualität. Wie unterscheidet sich die DoD von Akzeptanzkriterien? *(2 P.)*

### Aufgabe B4 – Priorisierung (6 Punkte)

a) Nach welchen vier Kriterien priorisiert man den Arbeitsvorrat? Warum genügt die Sachlogik allein nicht? *(2 P.)*

b) Wofür steht DEEP bei einem guten Backlog? *(1 P.)*

c) Im Märchen „Das Königreich der Lebendigen Maschinen“ stellen die „Vier Weisen der Reihenfolge“ folgende Fragen:
1. „Ohne welches Stück würde der Palast gar nicht stehen?“
2. „Was wünscht sich der König so dringend, dass er ohne es keinen Frieden findet?“
3. „Was nützt vielen, kostet aber wenig?“
4. „Was ist schön, aber entbehrlich?“

Ordnen Sie jeder Frage einen Fachbegriff bzw. ein Priorisierungskriterium aus der Vorlesung zu. Bringen Sie dann die folgenden User Stories einer Online-Terminbuchung für Arztpraxen in eine begründete Reihenfolge: (A) Dark Mode, (B) Patient bucht freien Termin, (C) Einwilligung nach DSGVO beim ersten Login, (D) Anbindung an die Praxisverwaltungssoftware (technisch noch unerprobt), (E) Erinnerungs-SMS am Vortag. *(3 P.)*

---

## Teil C – Anforderungen (24 Punkte)

### Aufgabe C1 – Funktionale Anforderungen (10 Punkte)

a) Erklären Sie Geschäftsprozess, Geschäftsanwendungsfall (GAF) und Systemanwendungsfall (SAF) und wie sie zusammenhängen. *(3 P.)*

b) Nennen Sie die Schablone einer User Story und einen Unterschied zum Use Case. Formulieren Sie für die Fallstudie MedLogX (Patiententransporte im Klinikverbund) zwei User Stories mit je zwei Akzeptanzkriterien. *(4 P.)*

c) Das Epic „Leistungsnachweise anerkennen“ ist zu groß für eine Iteration. Nennen Sie die drei Prinzipien zum Zerlegen und wenden Sie jedes auf das Beispiel an. *(3 P.)*

### Aufgabe C2 – Nicht-funktionale Anforderungen: Fallstudie MedLogX (8 Punkte)

> MedLogX verwaltet Patiententransporte in einem Klinikverbund. Stationen legen Aufträge per Weboberfläche an, Fahrer*innen erhalten sie per App. Die einfache Bedienung erlaubt auch ungeübten Mitarbeitenden schnelles Arbeiten. In Stoßzeiten verzögert sich die Verarbeitung neuer Aufträge deutlich. Auf älteren Smartphones reagiert die App sehr langsam. Die IT-Sicherheit kritisiert, dass die Übermittlung sensibler Daten nicht überall aktuellen Standards entspricht. Positiv ist die hohe Verfügbarkeit: Auch bei Netzproblemen an einem Standort bleibt das System benutzbar.

a) Nennen Sie die vier Kategorien nicht-funktionaler Anforderungen aus der Vorlesung. *(2 P.)*

b) Identifizieren Sie fünf nicht-funktionale Anforderungen im Text. Ordnen Sie jede einem Qualitätsmerkmal (ISO/IEC 9126 bzw. 25010) zu und sagen Sie, ob sie erfüllt ist. *(3 P.)*

c) Welche Anforderung würden Sie zuerst verbessern? Diskutieren Sie den Zielkonflikt zwischen Sicherheit und Usability am Beispiel der Fahrer-App. Formulieren Sie eine Ihrer Anforderungen als messbare (kardinale) Technical Story. *(3 P.)*

### Aufgabe C3 – Glossar und Begriffsmodell (6 Punkte)

a) Wozu dient ein Glossar? Welche Spalten hat der Glossar-Eintrag im Projekt „Auslandssemester“ (SemA), und warum gibt es eine englische Spalte? *(2 P.)*

b) Skizzieren Sie ein UML-Klassendiagramm (Begriffsmodell) mit Multiplizitäten zu folgendem Text:

> Ein Student stellt eine oder mehrere Bewerbungen. Eine Bewerbung enthält eine oder mehrere Bewerbungspositionen mit Priorität. Jede verweist auf genau eine Partnerhochschule. Eine Partnerhochschule liegt in genau einem Land. Ein Hochschulbeauftragter betreut eine oder mehrere Partnerhochschulen. Zu einer angenommenen Bewerbungsposition gibt es höchstens ein Learning-Agreement. Es ordnet Lehrveranstaltungen der Partnerhochschule (Host Courses) solchen der Heimathochschule (Home Courses) zu.

Kennzeichnen Sie, wo eine Komposition vorliegt. *(4 P.)*

---

## Teil D – Architektur, Entwurf, Tests, Persistenz (36 Punkte)

### Aufgabe D1 – Architektur (5 Punkte)

a) Nennen Sie die Schichten der Webanwendungs-Architektur aus der Vorlesung mit ihrer jeweiligen Aufgabe. *(2 P.)*

b) Was ist ein technischer Durchstich (vertical prototype), und wozu dient er? *(1 P.)*

c) Erklären Sie, wie man mit Polymorphie Abhängigkeiten zwischen Schichten umkehrt. Skizzieren Sie das am Beispiel Fachkonzept → Datenhaltung. *(2 P.)*

### Aufgabe D2 – Verantwortungsorientierter Entwurf (GRASP) (5 Punkte)

a) Erklären Sie Kohäsion und Kopplung. Welche Kombination ist anzustreben? *(1 P.)*

b) In einem Vertriebssystem gibt es die Klassen `Kunde`, `Angebot`, `Angebotsposition` und `Artikel`. Welches GRASP-Muster beantwortet die Frage, und welche Klasse übernimmt die Verantwortung? *(4 P.)*
1. Wer erzeugt eine neue `Angebotsposition`?
2. Wer berechnet die Gesamtsumme eines Angebots?
3. Wer nimmt den Aufruf der System-Operation „Angebot anlegen“ aus der Oberfläche entgegen und steuert den Ablauf?
4. Wer berechnet das Bruttoentgelt, das für Sachbearbeiter, Verkäufer und leitende Angestellte unterschiedlich ermittelt wird?

### Aufgabe D3 – Entwurfsmuster (10 Punkte)

a) Nennen Sie die drei Kategorien von Entwurfsmustern nach der Gang of Four und die alternative Einteilung in Klassen- und Objektmuster. *(2 P.)*

b) Sind die folgenden Aussagen richtig? Begründen Sie jeweils. *(3 P.)*
1. Entwurfsmuster unterstützen die Wiederverwendung guter Lösungen und eine gemeinsame Fachsprache.
2. Strukturmuster beschreiben die Interaktion zwischen Objekten und komplexe Kontrollflüsse.
3. Das Singleton-Muster gehört zu den Erzeugungsmustern.
4. Das Kompositum eignet sich besonders für hierarchische Strukturen.
5. Die Schablonenmethode setzt eine Vererbungsstruktur voraus.

c) Vergleichen Sie Zustandsmuster (State) und Strategiemuster (Strategy). Gehen Sie auf Ziel, Wechsel der Logik und die Sicht des Clients ein und nennen Sie je ein Beispiel. *(3 P.)*

d) Eine Speisekarte enthält Gerichte und Unter-Speisekarten (z. B. „Desserts“), die wiederum Gerichte enthalten. Skizzieren Sie die Klassenstruktur nach dem Kompositum-Muster und nennen Sie den Vorteil für den Client. *(2 P.)*

### Aufgabe D4 – Testgetriebene Entwicklung (7 Punkte)

Gegeben ist folgender Test aus dem Projekt SemA:

```java
class LearningAgreementControllerTest {
    @Test
    void oneItemApproved_returnsExactlyThisItem() {
        Student hugo = new Student("hugo@bosch.de", "secret", 1, "Bosch", "Hugo", null, null);
        Application app = hugo.createApplication("WS 2019/2020", "WS 2019/2020", "C1", "...");
        app.createApplicationItem(new HostUniversity("U Wyoming", "Laramie", new Country("USA")), 1);
        ApplicationItem item = app.getApplicationItems().get(0);
        item.setAdmitted(true);

        List<ApplicationItem> approved =
            new LearningAgreementController().getApprovedApplicationItems(hugo);

        assertThat(approved).containsExactly(item);
    }
}
```

a) Beschreiben Sie den Zyklus der testgetriebenen Entwicklung. Warum soll der Test zuerst scheitern? Woraus leitet man in der Vorlesung ab, was ein Test prüfen muss? *(2 P.)*

b) Ordnen Sie die Zeilen des Tests den drei Schritten eines Unit-Tests zu. Warum läuft dieser Test ohne Spring und ohne Datenbank, und warum ist das sinnvoll? *(3 P.)*

c) Schreiben Sie einen zweiten Testfall für einen Sonderfall. *(2 P.)*

### Aufgabe D5 – Persistenz mit JPA und Plattform (9 Punkte)

```java
@Entity
public class Application {
    @Id @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;

    @OneToMany(mappedBy = "application", cascade = {CascadeType.PERSIST, CascadeType.REMOVE})
    private List<ApplicationItem> applicationItems;

    @ManyToOne
    private Student student;
    // ...
}
```

a) Erklären Sie die Annotationen. Welche Tabellen und Fremdschlüssel entstehen, und was bewirken `mappedBy` und `cascade`? *(3 P.)*

b) Wäre `countryName` ein guter Primärschlüssel für `Country`? Könnte `posNo` Primärschlüssel von `ApplicationItem` sein? Begründen Sie. *(2 P.)*

c) Beschreiben Sie die Zustände einer Entity im Persistenzkontext. Nennen Sie die vier ACID-Eigenschaften einer Transaktion. *(2 P.)*

d) Im Projekt SemA entfernt ein Student eine Position per Papierkorb aus seinem Learning-Agreement: `agreement.getItems().remove(item)`. Der Datensatz bleibt in der Datenbank, obwohl `cascade = CascadeType.REMOVE` gesetzt ist. Erklären Sie, warum, und beheben Sie das. Warum gibt es die Lösung nicht für `@ManyToMany`? *(2 P.)*

---

## Teil E – Sicherheit und Deployment (13 Punkte)

### Aufgabe E1 – Passwörter und Login (6 Punkte)

a) Eine Anwendung hasht Passwörter im Konstruktor von `User` mit SHA-256 ohne Salt. Die Login-Abfrage lautet `… WHERE u.email = :mail AND u.password = :pw`, wobei `:pw` direkt aus dem Request stammt. Die Annotation `@Size(min = 8)` steht am Attribut `password` der Entity. Nennen Sie zwei Fehler. Erklären Sie dann, warum BCrypt besser ist und warum man für den gespeicherten Wert `$2a$10$…` keine eigene Salt-Spalte braucht. *(3 P.)*

b) Unterscheiden Sie CORS und CSRF. Entscheiden Sie sich für SemA (eine Weboberfläche, ein Backend) zwischen Session-Cookie und JWT, und begründen Sie mit zwei Kriterien. *(3 P.)*

### Aufgabe E2 – Einführung eines Buchungssystems (7 Punkte)

Die Kette „WeserTourist“ führt auf sieben Campingplätzen ein neues Buchungssystem ein. Es besteht aus einem Datenbankserver (PostgreSQL), einem Webserver und Tablets der Platzwarte.

a) Der Geschäftsführer möchte am ersten Ferienwochenende auf allen Plätzen gleichzeitig umstellen. Wie heißt diese Strategie, und welche Alternative empfehlen Sie? Skizzieren Sie einen Plan mit Begründung. *(2 P.)*

b) Zeichnen Sie ein grobes UML-Verteilungsdiagramm mit Knoten, Artefakten und beschrifteten Kommunikationspfaden. Was passiert, wenn der Webserver aktualisiert wird, die Datenbank aber das alte Schema behält? *(3 P.)*

c) Unterscheiden Sie Continuous Integration und Continuous Deployment. Erklären Sie außerdem „Train the Trainer“ und die Wirkung des Abnahmeprotokolls. *(2 P.)*

---

## Anhang – Zusatzaufgaben (nicht Teil der 120 Punkte)

Aufgaben aus der früheren Fassung, die für Teil E Platz gemacht haben. Lösungen im Anhang der Musterlösung.

### Z1 – Zielausprägung

Ziele sollen operational formuliert werden. Was unterscheidet eine nominale von einer kardinalen Zielausprägung? Geben Sie je ein Beispiel.

### Z2 – V-Modell XT

Für wen ist das V-Modell XT Standard? Was bedeutet „Tailoring“, und welche Vorgehensbausteine sind immer enthalten?

### Z3 – Unified Process

Nennen Sie zwei Merkmale des Unified Process.

### Z4 – Säulen von Scrum

Nennen Sie die drei Säulen von Scrum mit je einem Hilfsmittel.

### Z5 – Story bewerten

Bewerten Sie diese Story und verbessern Sie sie: „Als Entwickler möchte ich eine Tabelle `transport` in MySQL anlegen.“

### Z6 – Aussagen zu GRASP

Sind die folgenden Aussagen richtig? Begründen Sie jeweils.
1. Das Experten-Muster ordnet die Verantwortung der Klasse zu, die über die nötigen Informationen verfügt.
2. Beim Polymorphismus-Muster führen Erweiterungen der Vererbungshierarchie stets zu massiven Änderungen der verwendenden Klassen.
3. Das Erzeuger-Muster besagt, dass die Oberklasse die Objekte ihrer Unterklassen erzeugt.
4. Das Controller-Muster legt fest, welche Klasse den Kontrollfluss einer System-Operation übernimmt.
5. Das Erzeuger-Muster (GRASP) gehört nicht zu den Erzeugungsmustern der Gang of Four.

### Z7 – Muster erkennen

Ein Streamingdienst erzeugt Monatsberichte für verschiedene Abo-Typen. Der Ablauf ist immer gleich (Daten laden, aufbereiten, formatieren, versenden), nur das Aufbereiten unterscheidet sich je Abo-Typ. Welches Muster passt, und warum?

### Z8 – Regel von Demeter

Eine frühere Version des Controllers sah so aus:

```java
List<ApplicationItem> result = new ArrayList<>();
for (Application a : student.getApplications())
    for (ApplicationItem i : a.getApplicationItems())
        if (i.isAdmitted()) result.add(i);
return result;
```

Gegen welche Regel verstößt das? Wie sieht die Verbesserung aus?

### Z9 – Plattformen

Grenzen Sie Java SE, Jakarta EE (früher Java EE) und Spring Boot voneinander ab.
