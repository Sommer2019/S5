# Musterlösung Probeklausur Software Engineering

Zu [`Probeklausur_SE.md`](Probeklausur_SE.md). Die Stichpunkte sind ein **Erwartungshorizont**: Eigene Formulierungen mit den Kernpunkten bekommen volle Punkte. Die Begriffe folgen den Vorlesungsfolien (Rau/Schuster, Brandt-Pook/Kollmeier) und den Handouts im Ordner: MedLogX, Glossar und Begriffsmodell, „Ist iterative Softwareentwicklung zwingend auch inkrementell?“, „Das Königreich der Lebendigen Maschinen“, Java SE/EE/Spring Boot und die Code-Beispiele.

---

## Teil A – Grundlagen, Vorgehensmodelle, Agilität (18 P.)

### A1 – Ziele und Scheitern (5 P.)

**a) (3 P.)**

Ursachen, drei davon (je 0,5 P.):
- Sequenzielles Vorgehen nach klassischer Methode: Anforderungen wurden früh festgeschrieben, Änderungen der Praxis kamen nicht mehr an.
- Fünf Jahre Laborphase **ohne Tests mit echten Anwendern**. Das Feedback kam viel zu spät (erst im Pilot).
- Mängel wurden erst spät entdeckt, „es gab keine Anzeichen für einen Misserfolg“, weil niemand geprüft hat.
- Zu großer Umfang (14 Anwendungen auf einer Plattform) ohne stufenweise Realisierung.
- Nicht-funktionale Anforderungen wie Flexibilität bzw. Anpassbarkeit wurden vernachlässigt.

Maßnahmen, drei davon (je 0,5 P.):
- Muss- und Kann-Anforderungen unterscheiden und priorisieren.
- Konsens mit allen Stakeholdern herstellen („alle ins Boot holen“), in Scrum über Review, Refinement und Planning.
- Risiken früh abschätzen.
- **Stufenweise realisieren**, iterativ-inkrementell mit frühem Feedback.
- Interdisziplinär arbeiten.

**b) (2 P.)**
- **Zielkategorien (1 P.):**
  - **Geschäftsprozesse:** Was soll im Betrieb besser werden?
  - **Systementwicklungsprozess:** Kosten, Termine, Projektdurchführung.
  - **Software-Qualitätsmerkmale bzw. Produktziele:** Funktionalität, Zuverlässigkeit, Benutzbarkeit, Effizienz, Wartbarkeit, Übertragbarkeit.
- **Zuordnung (1 P.):**
  1. Geschäftsprozess
  2. Systementwicklungsprozess
  3. Produktziel (Zuverlässigkeit)
  4. Produktziel (Wartbarkeit)

### A2 – Vorgehensmodelle (7 P.)

**a) (3 P.)**
- **Phasen (1,5 P.):**
  1. Systemanalyse
  2. Software-Spezifikation
  3. Architekturentwurf
  4. Feinentwurf und Codierung
  5. Integration und Test
  6. Installation und Abnahme
  7. Betrieb und Wartung

  Das Modell ist linear („Pfeil statt Kreis“). Phasen können sich überlappen, aber kaum rückkoppeln.
- **Nachteile, drei davon (1,5 P.):**
  - Die Anforderungen müssen am Anfang vollständig klar sein, und das ist unrealistisch.
  - Anforderungsdefinition und Implementierung liegen weit auseinander, Mängel werden **spät** entdeckt.
  - Neuerungen, Unsicherheiten und Risiken überraschen das Projekt.
  - Änderungen sind teuer.
  - Der Kunde sieht lange nichts Lauffähiges. Grundsatz der Vorlesung: lieber eine verbesserte Lösung schnell als eine perfekte spät.

**b) (1 P.)** Das Spiralmodell ist **risikogetrieben**. In jedem Umlauf werden Risiken analysiert, Prototypen bauen sie früh ab („man sieht früher, dass etwas nicht passt“). Die Aktivitäten laufen sequenziell oder parallel. In Reinform ist es unpraktisch, weil es **komplex** ist und hohen Management-Aufwand verursacht.

**c) (3 P.)**
- **Iterativ (1 P.):** Das Produkt wird in wiederholten Zyklen entwickelt, getestet und verbessert. Das ganze System wird schrittweise verfeinert, aber nicht zwingend entsteht nach jedem Zyklus etwas Auslieferbares.
- **Inkrementell (1 P.):** Nach jedem Schritt entsteht ein **funktionsfähiges, auslieferbares Teilprodukt**, das das bestehende um Funktionen erweitert. Nach der Folie: Kernsystem, dann Ausbaustufen.
- **Antwort (1 P.):** **Nein.** Iterativ heißt nicht zwingend inkrementell. Beispiel: Ein Prototyp wird mehrfach überarbeitet und erst nach mehreren Iterationen als nutzbares Inkrement ausgeliefert, z. B. in frühen Prototypphasen. Umgekehrt muss inkrementell nicht zwingend iterativ sein. Scrum kombiniert beides: Jede Iteration liefert ein getestetes, integriertes, ausführbares Inkrement, keinen Wegwerf-Prototyp.

### A3 – Agiles Manifest (6 P.)

**a) (2 P., je 0,5 P.)**
1. **Individuen und Interaktionen** mehr als Prozesse und Werkzeuge
2. **Funktionierende Software** mehr als umfassende Dokumentation
3. **Zusammenarbeit mit dem Kunden** mehr als Vertragsverhandlung
4. **Reagieren auf Veränderung** mehr als das Befolgen eines Plans

**b) (2 P.)**
- P1 und P3 spielen auf **Continuous Delivery** bzw. die **inkrementelle, frühe und häufige Auslieferung** an (1 P.).
- **Termine, zwei davon (1 P.):**
  - **Sprint bzw. Iteration** mit fester kurzer Länge: P3.
  - **Sprint Review:** funktionierende Software als Fortschrittsmaß (P7) und Feedback (P1, P2).
  - **Daily Scrum:** täglich zusammenarbeiten, persönlich kommunizieren (P4, P6).
  - **Retrospektive:** in regelmäßigen Abständen reflektieren und anpassen (P12).
  - **Refinement/Planning:** Änderungen willkommen heißen (P2).

**c) (2 P.)** Die Aussage ist **falsch**.
- Das Manifest formuliert **Prioritäten**, keine Verbote: „Obwohl wir die Werte auf der rechten Seite wichtig finden, schätzen wir die Werte auf der linken Seite höher ein.“ (1 P.)
- Prozesse, Werkzeuge, Dokumentation, Pläne und Verträge bleiben nötig, nur nicht als Selbstzweck. Beispiele: DAD bzw. Scrum als Prozessrahmen, Jira als Werkzeug, Doku für das Verständnis der Software, Release-Plan, **agiler Festpreisvertrag**. Agil heißt diszipliniert, nicht regellos (1 P.).

---

## Teil B – Rollen, Verträge, Schätzung, Planung (29 P.)

### B1 – DAD und Scrum (5 P.)

**a) (2 P.)**
- **Phasen (0,75 P.):** Vorbereitung (Inception), Entwicklung (Construction), Einführung (Transition).
- **Ergebnisse der Vorbereitung, vier davon (1,25 P.):**
  - gemeinsame Vision bzw. Projektauftrag
  - Problemstellung
  - Liste bedeutender Annahmen
  - Teamstruktur, Verantwortlichkeiten, Budgetrestriktionen, Eskalationsprozesse
  - **Modell des Projektgegenstands** (funktionale und nicht-funktionale Anforderungen, Glossar bzw. Begriffsmodell)
  - Benutzergruppen
  - initiale Architektur
  - priorisierter Arbeitsvorrat bzw. Release-Plan

**b) (3 P.)**
- **Product Owner (1 P.):**
  - Schnittstelle zwischen Kunde und Team, vertritt die Kundenbedürfnisse.
  - Hält das Backlog aktuell und verhandelt Prioritäten, Umfang, Finanzierung und Zeitplan mit den Stakeholdern.
  - Entscheidet zeitgerecht und führt Akzeptanztests durch.
- **Scrum Master (1 P.):**
  - Unterstützt Scrum-Prozess und Team: Zusammenarbeit, Ausrichtung an Zielen, Besprechungen.
  - **Beseitigt Hindernisse**.
  - Ist „dienender Anführer“ (Servant Leader), kein Chef.
- **Architekturverantwortlicher (1 P.):**
  - Klassischer Softwarearchitekt, reduziert technische Projektrisiken.
  - Achtet auf Standards, Frameworks, Muster und Subsysteme.
  - Hält die Software durch Design und Refactoring einfach, programmiert ggf. selbst.
  - Legt in der Vorbereitung initialen Scope und Lösungsarchitektur fest, inkl. nicht-funktionaler Anforderungen.

### B2 – Verträge (6 P.)

**a) (3 P.)**

| | Werkvertrag (klassischer Festpreis) | Time & Material |
|---|---|---|
| Gegenstand | Das **Werk** wird vorab final spezifiziert. Das ist das Kriterium für die Vertragserfüllung (Abnahme). | Die **Leistung bzw. der Aufwand** wird geschuldet, nicht ein Erfolg. Er ähnelt einem Dienstvertrag: Dienste gegen Vergütung. |
| Risiko | liegt beim **Auftragnehmer**. Trotzdem ist der Vertrag nicht budgetsicher für den Auftraggeber, wegen nachträglicher Change Requests. | liegt beim **Auftraggeber**. Der Auftragnehmer hat Sicherheit, dass sein Aufwand bezahlt wird. Der Auftraggeber muss steuern und braucht dafür fachliche und technische Kompetenz, Vertrauen oder Kontrolle und Transparenz. |
| Rechtsgrundlage | **§§ 631 ff. BGB** | **§§ 611 ff. BGB** (Dienstvertrag) |
| Geeignet für | Routineprojekte mit Standardinhalt, z. B. eine übliche ERP-Einführung. Er beißt sich mit der IT-Unsicherheit. | kleinere Projekte und vertraute Geschäftsbeziehungen |

**Achtung:** Die Folien nennen für beide Verträge „BGB § 631 ff.“ und „HGB § 631 ff.“. Im HGB gibt es keinen § 631. Werkvertrag = §§ 631 ff. BGB, Dienstvertrag = §§ 611 ff. BGB.

**b) (3 P.)**
- **Empfehlung (0,5 P.):** Agiler Festpreisvertrag. Das Projekt ist innovativ, komplex und groß. Die wahren Anforderungen lassen sich erst nach ersten Implementierungen formulieren. Gegenstand des Vertrags ist deshalb der Rahmen bzw. das Vorgehen.
- **Stufen (1,5 P.):**
  1. Vertragsgegenstand aus Anwendersicht grob, aber vollständig beschreiben: Geschäftsprozesse, Projektziele, Anwendungsfälle, Akteure.
  2. Einen repräsentativen Anwendungsfall bzw. ein Epic in User Stories zerlegen und den Aufwand per **Analogiemethode** schätzen.
  3. In einem gemeinsamen Workshop Gesamtaufwand, Implementierungsrisiko und Nutzen schätzen. Ergebnis ist ein **vorläufiger Maximalpreis**.
  4. Vertrauensvolle Zusammenarbeit in einer **Checkpoint-Phase**. Danach wird der Maximalpreis zum echten Festpreis.
  5. Verantwortlichkeiten und Scope Governance festlegen.
- **Schutzmechanismen, zwei davon (1 P.):**
  - **Checkpoint-Phase** mit Ausstiegsmöglichkeit.
  - **Ausstiegspunkte**: Bei iterativ-inkrementellem Vorgehen ist für jede Zahlung ein Gegenwert vorhanden.
  - **Risikoteilung (Risk Share)**: Nur z. B. 30–70 % des Mehraufwands werden vergütet.
  - **Scope Governance**: Wird es aufwendiger, wird vereinfacht oder auf spätere Iterationen verschoben, innerhalb des Maximalpreises.

### B3 – Schätzen und Planen (12 P.)

**a) (3 P.)**
- **Story Points (1 P.):** relative, teamspezifische Maßzahl für Umfang bzw. Komplexität einer User Story. Relativ schätzen ist leichter und genauer: „B ist etwa doppelt so groß wie A.“ Es ist unabhängig davon, wer die Story umsetzt. Die Umrechnung in Zeit erfolgt über die Velocity. Es gilt: „Die Teammitglieder können am besten schätzen.“
- **Planning Poker (1,5 P.):**
  - Der Product Owner moderiert und stellt eine Story vor, das Team stellt Fragen.
  - Jeder wählt verdeckt eine Karte aus der Fibonacci-Folge (0, 1, 2, 3, 5, 8, 13, 21 …), alle decken gleichzeitig auf.
  - Bei Abweichung begründen höchste und niedrigste Schätzung, dann wird erneut geschätzt, bis Konsens herrscht.
  - Vorteile: Identifikation, Commitment und Wissensaustausch. Nachteil: Dauer.
- **„?“ (0,5 P.):** Die Anforderung ist unklar oder zu groß. Sie muss geklärt bzw. zerlegt werden.

**b) (4 P.)**
1. Velocity = (18 + 22 + 20) / 3 = **20 SP pro Iteration**. 150 / 20 = 7,5, also **8 Iterationen = 16 Wochen** (2 P.).
2. Es gibt projektunabhängige Tätigkeiten (Meetings, Support, Urlaub, Krankheit) und Unsicherheit. Deshalb plant man nur 50–80 % der Zeit als produktiv (1 P.).
3. Erfahrungswerte taugen, wenn **Tech-Stack, Anwendungsbereich, Teamstruktur, Produktverantwortlicher und Entwicklungswerkzeuge ähnlich** sind. Mit Erfahrung schafft man einen Story Point schneller (1 P.).

**c) (3 P.)**
- **Erledigt = Rest zu Beginn + neu hinzugekommen − Rest zu Beginn der nächsten Iteration (1 P.):**
  - Iteration 1: 60 + 0 − 50 = **10**
  - Iteration 2: 50 + 4 − 44 = **10**
  - Iteration 3: 44 + 8 − 45 = **7**
  - Iteration 4: 45 + 0 − 35 = **10**
- **Anstieg 3 → 4 (1 P.):** Das Team hat 7 SP erledigt, aber 8 SP kamen neu hinzu, netto +1. Das ist **kein schlechtes Zeichen**, sondern agil: Änderungen sind willkommen (Wert 4, P2). Es sollte aber im Review transparent besprochen werden.
- **Prognose (0,5 P.):** Die Velocity liegt bei etwa 9–10 SP. 35 SP brauchen also etwa **4 weitere Iterationen**, d. h. am Ende von Iteration 8.
- **Ideallinie (0,5 P.):** gleichmäßige Produktivität bei unverändertem Anforderungsumfang.

**d) (2 P.)**
- Die DoD ist ein **gemeinsames Verständnis, wann ein Arbeitspaket als fertig gilt**. Sie gilt für **alle** Stories, kann im Projekt verschärft werden und beeinflusst die Iterationsplanung: Jede Iteration soll ein einsetzbares Inkrement liefern (0,5 P.).
- **Externe Qualität** („die richtigen Dinge tun“, effektiv): Anforderungen des Auftraggebers erfüllt, Akzeptanzkriterien erfüllt, PO bestätigt „done“ (0,5 P.).
- **Interne Qualität** („die Dinge richtig tun“, effizient): Unit-Tests grün, Namenskonventionen, GRASP, Mehrschichtenarchitektur, Corporate Identity, Sprache, Hilfetexte (0,5 P.).
- **Abgrenzung (0,5 P.):** Akzeptanzkriterien sind **story-spezifisch** und aus Anwendersicht. Die DoD ist **übergreifend**.

### B4 – Priorisierung (6 P.)

**a) (2 P.)**
- **Kriterien (1 P.):**
  - **Risiko** („schlechter, teurer, später“): technisch, organisatorisch, prozessorientiert.
  - **Kosten** (Entwicklungskosten aus Kapazität und Zeit).
  - **Nutzen** (finanziell: Kosten senken, Umsatz; Verbesserungen: Reaktionszeit, Kundenzufriedenheit).
  - **Sachlogik** (Reihenfolge des Geschäftsprozesses).
- **Warum Sachlogik nicht reicht (1 P.):** Die Reihenfolge des Prozesses entspricht nicht unbedingt dem Nutzen für den Auftraggeber, dem Risiko oder der schnellen Nutzenrealisierung. Ergänzende Leitlinien:
  - Was wirkt unmittelbar auf Anwender?
  - Was ist rechtlich zwingend?
  - Wo drückt der Schuh?
  - Wo gibt es noch keine digitale Lösung?
  - Was ist überlastet?

**b) (1 P.)**
- **D**etailed appropriately: passend detailliert
- **E**mergent: wird laufend ergänzt, geändert, entfernt
- **E**stimated: geschätzt
- **P**rioritized: priorisiert, der höchste Wert oben

**c) (3 P.)**
- **Zuordnung (1 P.):**
  1. Sachlogik bzw. technische Basis, Architektur, Abbau technischer Risiken. Ohne sie geht nichts.
  2. Nutzen bzw. dringendster Bedarf des Auftraggebers („wo drückt der Schuh“), Muss-Anforderung.
  3. Nutzen-Kosten-Verhältnis (Quick Wins).
  4. Kann-Anforderung, „nice to have“, ans Ende.
- **Reihenfolge, z. B. C → D → B → E → A (2 P.), vertretbar auch D vor C:**
  - **C** (DSGVO-Einwilligung): rechtlich zwingend, ohne sie keine Verarbeitung von Gesundheitsdaten (Verbot mit Erlaubnisvorbehalt).
  - **D** (PVS-Anbindung): hohes technisches Risiko, früh angehen bzw. per technischem Durchstich prüfen. Scheitert sie, ändert sich das ganze Projekt.
  - **B** (Termin buchen): Kernnutzen.
  - **E** (Erinnerungs-SMS): Nutzen für viele (weniger No-Shows) bei geringen Kosten.
  - **A** (Dark Mode): schön, aber entbehrlich.
  - Bewertet wird die Begründung mit den Kriterien, nicht die exakte Reihenfolge.

---

## Teil C – Anforderungen (24 P.)

### C1 – Funktionale Anforderungen (10 P.)

**a) (3 P.)**
- **Geschäftsprozess (1 P.):** betrieblicher Prozess, also Aktivitäten, die für das Unternehmen wichtig und wertvoll sind. Ein Prozesshierarchiediagramm zeigt dem IT-Dienstleister, wie der Betrieb organisiert ist und wo die neue Lösung helfen soll.
- **GAF (1 P.):** durch ein Ereignis ausgelöste Aktivitätsfolge, die ein verwertbares Teilergebnis mit geschäftlichem Wert liefert. Er ist die **Brücke zwischen Betriebsablauf und Software**. Man prüft, ob er formalisierbar bzw. programmierbar ist.
- **SAF (1 P.):** Anwendungsfall bzw. Use Case, aus dem GAF abgeleitet. Er hat Akteure, eine Bezeichnung „Substantiv + Verb“ und beschreibt das gewünschte Systemverhalten aus Sicht des Akteurs mit messbarem Nutzen. Jeder Use Case basiert auf einer Aktion des Aktivitätsdiagramms.
- **Hierarchie:** Geschäftsprozess → GAF → SAF.

**b) (4 P.)**
- **Schablone (0,5 P.):** „Als <Rolle> möchte ich <Funktion>, damit/um <Nutzen>.“
- **Unterschied (0,5 P.):** Die User Story ist knapp, ein **Platzhalter für Gespräche** und erfasst grob wer, was und warum. Der Use Case ist detaillierter, mit Ablauf, Varianten und Akteuren. Heute dominiert die User Story.
- **Zwei Stories mit Akzeptanzkriterien (je 1,5 P.), z. B.:**
  - „Als **Stationsmitarbeiterin** möchte ich einen Transportauftrag mit Patient, Ziel und Wunschzeit anlegen, **damit** der Patient rechtzeitig zur Untersuchung gebracht wird.“
    - Ein Auftrag ohne Ziel kann nicht gespeichert werden.
    - Nach dem Speichern erscheint der Auftrag mit Status „offen“ in der Disposition.
    - Eine Wunschzeit in der Vergangenheit wird abgelehnt.
  - „Als **Fahrer** möchte ich den Status eines Auftrags auf ‚Patient abgeholt‘ setzen, **damit** die Station weiß, dass der Patient unterwegs ist.“
    - Die Statusänderung ist auf der Weboberfläche nach spätestens 10 s sichtbar.
    - Nur der zugewiesene Fahrer kann den Status ändern.
    - Ohne Netz wird die Änderung gepuffert und später übertragen.

**c) (3 P., je 1 P.)**
1. **Qualitätseigenschaften:** Werden wirklich alle sofort benötigt? Eigene Stories für Qualitätsaspekte bilden, z. B. erst manuelle Anerkennung, später automatische Plausibilitätsprüfung.
2. **Geschäftsregeln bzw. Zustände:** Je nach Zustand ist die Verarbeitung unterschiedlich, also nach Zuständen aufspalten. Beispiel: Die **Umrechnung der Noten** hängt vom **Land** ab, also eine Story je Land bzw. Notensystem (z. B. USA, Spanien).
3. **Was reicht?** Mit der einfachsten ausreichenden Lösung beginnen. Beispiel „Learning-Agreement drucken“: erst die Druckfunktion des Browsers, später PDF-Erzeugung, noch später ein Export in beliebige Formate.

### C2 – Nicht-funktionale Anforderungen MedLogX (8 P.)

**a) (2 P., je 0,5 P.)**
1. **Qualitätsanforderungen** (ISO/IEC 9126 bzw. 25010)
2. **Mensch-System-Interaktion** (bezogen auf den Benutzer, wichtig für die Akzeptanz)
3. **Technologische Anforderungen** (Lösungsvorgaben, technische Randbedingungen)
4. **Rechtliche bzw. vertragliche Anforderungen** (Inhalt und Entstehungsprozess)

Nicht-funktionale Anforderungen betreffen meist mehrere funktionale Anforderungen.

**b) (3 P., je 0,6 P.)**

| Aussage im Text | Qualitätsmerkmal | Erfüllt? |
|---|---|---|
| Ungeübte arbeiten schnell | Benutzbarkeit: erlernbar, verständlich, bedienbar | ja |
| Verzögerung in Stoßzeiten | Effizienz bzw. Zeitverhalten, Skalierbarkeit | nein |
| Langsam auf älteren Smartphones | Effizienz (Verbrauchsverhalten, Ressourcen), Übertragbarkeit (Hardwareumgebung) | nein |
| Übermittlung sensibler Daten nicht nach Standard | Funktionalität: Sicherheit bzw. Betriebssicherheit (Vertraulichkeit), Konformität (DSGVO, Stand der Technik) | nein |
| Benutzbar trotz Netzproblemen | Zuverlässigkeit: Fehlertoleranz, Verfügbarkeit | ja |

**c) (3 P.)**
- **Zuerst die Sicherheit der Übertragung (1 P.):** Patientendaten sind besonders schützenswert. Ein Verstoß bedeutet rechtliche Risiken (DSGVO, Stand der Technik) und Reputationsschaden. Alternativ ist die Performance in Stoßzeiten vertretbar, weil Verzögerungen bei Transporten die Patientenversorgung gefährden. Bewertet wird die Begründung.
- **Zielkonflikt (1 P.):**
  - Mehr Sicherheit, z. B. starke Passwörter, häufige Re-Authentifizierung, 2FA, kurze Sitzungen, kann Fahrer im Alltag behindern: Handschuhe, Zeitdruck, ältere Geräte.
  - Ausgleich durch **Usable Security**:
    - Transportverschlüsselung (TLS 1.3) und verschlüsselte Speicherung, unsichtbar für den Nutzer
    - Biometrie bzw. PIN statt Passwort
    - Gerätebindung
    - Sitzungsdauer passend zur Schicht
    - Datenminimierung: nur nötige Patientendaten auf der App
- **Technical Story, kardinal (1 P.), z. B.:**
  - „Das System muss sensible Daten ausschließlich per TLS 1.3 übertragen, damit die Vertraulichkeit der Patientendaten gewahrt bleibt. Akzeptanz: 100 % der Endpunkte, geprüft per Scan.“
  - „Ein neuer Auftrag muss bei 200 gleichzeitigen Nutzern innerhalb von 2 s beim Fahrer angezeigt werden (95. Perzentil).“

### C3 – Glossar und Begriffsmodell (6 P.)

**a) (2 P.)**
- **Zweck (1 P.):** Ein **gemeinsames Verständnis der Fachbegriffe** zwischen Auftraggeber, Fachexperten und Entwicklern. Es vermeidet Missverständnisse, Synonyme und Homonyme und ist Grundlage für Begriffsmodell und Klassendiagramm.
- **Spalten (1 P.):** Begriff, semantische Definition, englischer Begriff. Die englischen Begriffe werden direkt als **Klassen- und Attributnamen im Code** verwendet (z. B. `Application`, `HostUniversity`, `LearningAgreement`, `HomeCourse`). Teils sind englische Fachbegriffe auch üblich, z. B. „Learning-Agreement“ statt „Lernvereinbarung“.

**b) (4 P.)**

```mermaid
classDiagram
    direction LR
    Student "1" --> "1..*" Bewerbung : stellt
    Bewerbung "1" *-- "1..*" Bewerbungsposition : enthält
    Bewerbungsposition "*" --> "1" Partnerhochschule : verweist auf
    Partnerhochschule "*" --> "1" Land : liegt in
    Hochschulbeauftragter "1" --> "1..*" Partnerhochschule : betreut
    Bewerbungsposition "1" -- "0..1" LearningAgreement
    LearningAgreement "1" *-- "1..*" LAPosition
    LAPosition "*" --> "1..*" HostCourse
    LAPosition "*" --> "1..*" HomeCourse
    class Bewerbungsposition {
      priorität
      angenommen
    }
```

- Bewertet werden Klassen (1 P.), Assoziationen (1 P.) und Multiplizitäten (1 P.).
- **Komposition (1 P.):** Bewerbung ◆— Bewerbungsposition. Positionen existieren nicht ohne Bewerbung (Erzeuger-Muster, Listen-Muster wie Angebot/Angebotsposition). Ebenso Learning-Agreement ◆— Positionen.
- Ein Hochschulbeauftragter ist laut Text für mehrere Partnerhochschulen zuständig. Eine Partnerhochschule hat in der Regel einen Beauftragten, „*“ ist aber auch akzeptabel.

---

## Teil D – Architektur, Entwurf, Tests, Persistenz (36 P.)

### D1 – Architektur (5 P.)

**a) (2 P.)**
- **Präsentationsschicht Frontend:** UI im Browser, z. B. Vue.js.
- **Präsentationsschicht Backend:** Endpunkte bzw. REST-Controller, DTOs, Validierung.
- **Anwendungsschicht:** Ablaufsteuerung der System-Operationen, Controller im GRASP-Sinn.
- **Fachkonzeptschicht:** Fachklassen mit fachlicher Logik, z. B. `Student`, `Application`.
- **Datenhaltungsschicht Backend:** Repositories, JPA.
- **Datenbank.**
- Jede Schicht nutzt nur die darunterliegende. Das bringt Austauschbarkeit und Testbarkeit.

**b) (1 P.)** Ein vertikaler Schnitt durch **alle Schichten** mit minimaler Funktionalität, z. B. eine DB mit einer Tabelle, ein Backend mit einem Datenabruf und ein Frontend mit einem Button. Er prüft früh, ob Architektur und Tech-Stack zusammenspielen, baut technische Risiken ab und ist Basis für alle weiteren Stories.

**c) (2 P.)**
- **Problem:** Ohne Umkehrung hängt das Fachkonzept direkt von der konkreten Datenhaltung ab, z. B. `Student` ruft `MySqlStudentDao` auf.
- **Lösung (Dependency Inversion):** Das Fachkonzept definiert ein **Interface**, z. B. `StudentRepository` mit `findById`/`save`. Die Datenhaltung **implementiert** es, z. B. `JpaStudentRepository implements StudentRepository`. Zur Laufzeit wird die Implementierung polymorph injiziert, z. B. per Spring Dependency Injection.
- **Folge:** Die Abhängigkeit zeigt jetzt von der Datenhaltung zum Fachkonzept. Die DB ist austauschbar, und im Test lässt sich ein Mock bzw. eine In-Memory-Implementierung verwenden.

```
Fachkonzept:   Student ──benutzt──▶ «interface» StudentRepository
                                               ▲ implementiert
Datenhaltung:                       JpaStudentRepository
```

### D2 – GRASP (5 P.)

**a) (1 P.)**
- **Kohäsion:** Wie eng gehören die Verantwortlichkeiten innerhalb einer Klasse zusammen?
- **Kopplung:** Wie stark hängen Klassen voneinander ab?
- Anzustreben sind **hohe Kohäsion und lose Kopplung**. Das macht Klassen wartbarer, verständlicher, wiederverwendbar und testbar.

**b) (4 P., je 1 P.)**
1. **Erzeuger:** `Angebot` erzeugt `Angebotsposition`. Das Angebot enthält bzw. aggregiert die Positionen (Komposition, Listen-Muster), sie existieren nur mit ihm.
2. **Experte:** `Angebot` hat die Informationen (seine Positionen) und berechnet die Summe. Jede `Angebotsposition` berechnet als Expertin ihren Positionsbetrag (Menge × Preis vom `Artikel`). Eine Summe über alle Angebote eines Kunden ermittelt der `Kunde` über seine Angebote, ohne sich durch fremde Objekte zu hangeln. Das vermeidet die starke Kopplung aus dem Folienbeispiel.
3. **Controller:** Ein Controller-Objekt außerhalb der Präsentationsschicht, z. B. `AngebotController` bzw. ein Use-Case-Controller, empfängt den Aufruf der System-Operation und steuert den Ablauf.
4. **Polymorphismus (inkl. Zustand):** Ein Interface `MitarbeiterKategorie` mit `ermittleBruttoEntgelt()` wird von `Sachbearbeiter`, `Verkäufer` und `LeitenderAngestellter` jeweils eigen implementiert. `Mitarbeiter` hat ein Attribut dieses Typs und delegiert. Das ersetzt `if`/`switch` über ein Kategorie-Attribut.

### D3 – Entwurfsmuster (10 P.)

**a) (2 P.)**
- **Erzeugungsmuster:** Objekterzeugung kapseln (Fabrik, Singleton).
- **Strukturmuster:** Klassen bzw. Objekte zu größeren Einheiten zusammensetzen (Kompositum).
- **Verhaltensmuster:** Zusammenarbeit, Kommunikation und Verantwortlichkeiten (Zustand, Strategie, Schablonenmethode, Beobachter).
- **Alternative Einteilung:**
  - **Klassenmuster:** Vererbung, statisch zur Compile-Zeit festgelegt (z. B. Fabrikmethode, Schablonenmethode).
  - **Objektmuster:** dynamische Objektbeziehungen bzw. Delegation, zur Laufzeit änderbar (z. B. Singleton, Strategie, Kompositum).

**b) (3 P., je 0,6 P.)**
1. **Richtig.**
2. **Falsch.** Das beschreibt Verhaltensmuster. Strukturmuster setzen Klassen bzw. Objekte zu größeren Strukturen zusammen.
3. **Richtig.** Singleton ist ein Erzeugungsmuster (objektbasiert).
4. **Richtig.** Teil-Ganzes-Hierarchien und Baumstrukturen.
5. **Richtig.** Die Schablonenmethode ist klassenbasiert: Die Oberklasse legt den Algorithmusrahmen fest, Unterklassen implementieren die variierenden Schritte.

**c) (3 P.)**

| Kriterium | Zustand (State) | Strategie (Strategy) |
|---|---|---|
| Ziel | Verhalten abhängig vom inneren Zustand bzw. Lebenszyklus anpassen. Verhindert große `if`/`switch`-Blöcke. | Austauschbare Algorithmen kapseln. Verhindert starre Vererbung bzw. viele Unterklassen. |
| Wechsel der Logik | **automatisch** über definierte Zustandsübergänge. Zustände kennen einander, ein Zustand kann den Kontext referenzieren. | **explizit durch den Client** gewählt bzw. konfiguriert. Strategien kennen einander nicht. |
| Sicht des Clients | verborgen, der Client kennt die Zustandsobjekte nicht | Der Client kennt die Strategien und wählt aktiv. |
| Beispiel | Warenkorb leer → aktiv → bezahlt; Ampel; Verkaufsautomat; Mitarbeiterkategorie | Versandkostenberechnung, Sortieralgorithmus, Zahlungsart |

Bewertet werden die drei Kriterien (je 0,75 P.) und die Beispiele (0,75 P.).

**d) (2 P.)**

```mermaid
classDiagram
    class SpeisekartenKomponente {
      <<abstract>>
      +getName()
      +getPreis()
      +drucke()
      +hinzufuegen(k)
    }
    SpeisekartenKomponente <|-- Gericht
    SpeisekartenKomponente <|-- Speisekarte
    Speisekarte o-- "*" SpeisekartenKomponente : enthält
```

- **Struktur (1 P.):** abstrakte **Komponente**; **Blatt** = `Gericht`; **Kompositum** = `Speisekarte`. Das Kompositum hält eine Liste von Komponenten und delegiert z. B. `drucke()` rekursiv an alle Kinder.
- **Vorteil (1 P.):** Der Client, z. B. die Kellnerin, behandelt einzelne Gerichte und ganze (Unter-)Speisekarten **einheitlich** und muss sie nicht unterscheiden. Neue Ebenen kommen ohne Änderung am Client hinzu.

### D4 – Testgetriebene Entwicklung (7 P.)

**a) (2 P.)**
- **Zyklus (1 P.):** Zuerst einen Test schreiben, der **scheitert**, weil die Funktionalität fehlt (rot). Dann nur so viel Code ergänzen, bis der Test gelingt (grün). Danach refaktorisieren und wiederholen.
- **Warum zuerst scheitern (0,5 P.):** Das beweist, dass der Test wirklich etwas prüft und nicht zufällig grün ist. Der Test **spezifiziert und dokumentiert** die Anforderung als ausführbare Spezifikation. Jeder Code ist systematisch getestet.
- **Was ein Test prüfen muss (0,5 P.):** Die **Vor- und Nachbedingungen aus der Spezifikation der System-Operation**. Vorbedingungen werden zum Setup, Nachbedingungen zur Verifikation.

**b) (3 P.)**
- **Given/Setup (1 P.):** Student, Bewerbung und Bewerbungsposition anlegen, `item.setAdmitted(true)`. Das stellt die Vorbedingungen her.
- **When/Ausführung:** `new LearningAgreementController().getApprovedApplicationItems(hugo)`.
- **Then/Verifikation:** `assertThat(approved).containsExactly(item)`. In JUnit sind das die `assert*`-Methoden, hier AssertJ. Die Nachbedingung lautet: genau diese Position.
- **Ohne Spring bzw. DB (2 P.):**
  - Der Controller reicht nur an `Student` weiter. Die Logik steckt in den Fachklassen, die POJOs sind, und lässt sich als **reiner Unit-Test** prüfen.
  - Das ist **schnell**, unabhängig von Infrastruktur und deterministisch. Fehler lassen sich eindeutig der Logik zuordnen.
  - Integrationstests mit DB bzw. Spring-Kontext kommen separat dazu (z. B. `@SpringBootTest`, `@DataJpaTest`).

**c) (2 P.)** Ein Sonderfall, z. B. keine freigegebene Position:

```java
@Test
void noItemApproved_returnsEmptyList() {
    Student hugo = new Student("hugo@bosch.de", "secret", 1, "Bosch", "Hugo", null, null);
    Application app = hugo.createApplication("WS 2019/2020", "WS 2019/2020", "C1", "...");
    app.createApplicationItem(new HostUniversity("U Wyoming", "Laramie", new Country("USA")), 1);
    // keine Position freigegeben

    List<ApplicationItem> approved =
        new LearningAgreementController().getApprovedApplicationItems(hugo);

    assertThat(approved).isEmpty();
}
```

Alternativ: gar keine Bewerbung vorhanden ergibt eine leere Liste, oder zwei Positionen mit nur einer freigegebenen ergeben genau diese eine. Jeder Testfall ist unabhängig. Das Framework erzeugt pro Testfall ein eigenes Objekt der Testklasse, gemeinsame Testdaten kommen in eine `@BeforeEach`-Methode.

### D5 – Persistenz und Plattform (9 P.)

**a) (3 P.)**
- **Annotationen (1 P.):**
  - `@Entity`: Die Klasse ist persistent und wird auf eine Tabelle abgebildet. Sie braucht einen parameterlosen Konstruktor (POJO bzw. JavaBean).
  - `@Id`: Primärschlüssel.
  - `@GeneratedValue(AUTO)`: Der Persistenz-Provider bzw. die DB erzeugt die Werte (Surrogatschlüssel).
  - `@ManyToOne student`: Viele Bewerbungen gehören zu einem Studenten.
- **Tabellen (1 P.):**
  - `APPLICATION` mit Spalte `ID` und Fremdschlüssel `STUDENT_ID`.
  - `APPLICATIONITEM` mit Fremdschlüssel `APPLICATION_ID`.
  - Die Namen folgen „Configuration by Exception“: ohne `@Table`/`@Column` heißen Tabellen und Spalten wie Klassen und Attribute.
- **`mappedBy` und `cascade` (1 P.):**
  - `mappedBy = "application"`: Die Beziehung ist **bidirektional**. Der Fremdschlüssel wird auf der Seite von `ApplicationItem` (Attribut `application`, Owning Side) verwaltet, es gibt keine Join-Tabelle.
  - `cascade PERSIST/REMOVE`: Speichern bzw. Löschen einer Bewerbung wird an ihre Positionen weitergereicht. Das passt zur Komposition.

**b) (2 P.)**
- **`countryName` (1 P.):** Eher **nein**. Das ist ein **fachlicher Schlüssel**, und der kann sich ändern (Birma → Myanmar). Dann müssten alle Fremdschlüssel angepasst werden. Besser ist ein **Surrogatschlüssel** (generierte ID oder UUID), der Name kann `unique` sein.
- **`posNo` (1 P.):** **Nein.** Die Positionsnummer ist nur **innerhalb einer Bewerbung** eindeutig. Möglich wäre ein zusammengesetzter Schlüssel (Bewerbung + posNo), einfacher ist eine generierte ID.

**c) (2 P.)**
- **Zustände (1 P.):**
  - **transient/new:** neu erzeugt, noch nicht vom EntityManager verwaltet, keine DB-Identität.
  - **managed:** nach `persist` bzw. `find`/`merge` im Persistenzkontext. Änderungen werden beim Commit bzw. Flush synchronisiert. `find` greift nur auf die DB zu, wenn das Objekt noch nicht im Kontext ist.
  - **detached:** Der Kontext ist geschlossen, das Objekt existiert noch, wird aber nicht mehr verwaltet (wieder anbinden per `merge`).
  - **removed:** zum Löschen vorgemerkt.
- **ACID (1 P.):**
  - **Atomarität:** alles oder nichts.
  - **Konsistenz:** Integritätsbedingungen bleiben erhalten.
  - **Isolation:** Parallele Transaktionen beeinflussen sich nicht.
  - **Dauerhaftigkeit:** Nach dem Commit sind die Daten persistent.

**d) (2 P.)**
- `CascadeType.REMOVE` greift nur, wenn der **Parent gelöscht** wird. Hier wird nur die **Beziehung gekappt**. Lösung: `@OneToMany(mappedBy = "agreement", orphanRemoval = true)`. Das löscht das Kind in beiden Fällen und entspricht der **Komposition** (1 P.).
- Bei `@ManyToMany` kann ein Kind mehrere Eltern haben. Wann es „verwaist“ ist, wäre nicht sinnvoll definiert (1 P.).

---

## Teil E – Sicherheit und Deployment (13 P.)

### E1 – Passwörter und Login (6 P.)

**a) (3 P.)**
- **Fehler (1,5 P.):**
  - Die Datenbank enthält den Hash, die Abfrage vergleicht mit dem **Originalpasswort**. Der Login schlägt fehl, oder Passwörter müssten im Klartext gespeichert sein. Richtig: Nutzer per E-Mail laden, dann `matches(eingabe, gespeicherterHash)`.
  - `@Size(min = 8)` prüft den **Hash**, und der ist immer lang genug. Richtig: Länge am DTO vor dem Hashen prüfen.
  - Auch richtig: SHA-256 ohne Salt an sich.
- **BCrypt (1 P.):** Ein zufälliger **Salt** je Passwort sorgt dafür, dass gleiche Passwörter verschiedene Hashes haben. Rainbow Tables nützen nichts. Der **Cost-Faktor** 10 (2¹⁰ Runden) macht jeden Rateversuch teuer.
- **Salt-Spalte (0,5 P.):** Version, Cost-Faktor und Salt stehen **im String selbst**. `matches()` liest sie dort aus und rechnet neu.

**b) (3 P.)**
- **CORS (0,75 P.):** Der Server erlaubt dem Browser gezielt, dass Skripte einer anderen Origin seine Antworten lesen. Eine kontrollierte Lockerung der Same-Origin-Policy.
- **CSRF (0,75 P.):** Angriff. Eine fremde Seite löst im Namen des angemeldeten Nutzers einen Request aus, das Cookie wird automatisch mitgeschickt. Schutz: CSRF-Token, `SameSite`. CORS schützt davor nicht.
- **Entscheidung (1,5 P.):** **Session-Cookie** (`HttpOnly`, `Secure`, `SameSite`). Zwei Kriterien, z. B.: Abmelden und Sperren wirken sofort; `HttpOnly` verhindert Auslesen per XSS; nur ein Backend, daher kein Skalierungsvorteil durch JWT. **JWT** ist mit guter Begründung auch richtig (zustandslos, mehrere Dienste, spätere App), dann mit kurzer Laufzeit.

### E2 – Einführung eines Buchungssystems (7 P.)

**a) (2 P.)**
- **Big Bang**, hier besonders riskant: volle Belegung, ungeübtes Personal, bei Fehlern stehen alle sieben Plätze still (0,5 P.).
- **Empfehlung Step-by-Step (1,5 P.):** unkritische Teile zuerst (Marketing/Website, Kiosk), dann Buchung und Platzverwaltung an **einem Pilotplatz in der Nebensaison**, danach die übrigen Plätze nacheinander. Begründung: Fehler bleiben lokal, das Team lernt, das Risiko eines Totalausfalls sinkt. Preis: längere Dauer und zeitweiser Parallelbetrieb.

**b) (3 P.)**

```mermaid
flowchart LR
    subgraph T["Knoten: Tablet des Platzwarts"]
        A["«artifact» Web-Oberfläche (Browser)"]
    end
    subgraph W["Knoten: Webserver"]
        B["«artifact» Buchungs-Komponente (JAR)"]
    end
    subgraph D["Knoten: Datenbankserver"]
        E["«artifact» Datenbank-Schema (PostgreSQL)"]
    end
    A ---|HTTPS| B
    B ---|JDBC| E
```

- Drei Knoten mit passenden Artefakten (1 P.), Pfade mit HTTPS und JDBC (0,5 P.). In UML werden Knoten als Quader gezeichnet.
- **Altes Schema (1,5 P.):** Der neue Code greift auf Spalten oder Tabellen zu, die es nicht gibt → Laufzeitfehler oder fehlgeschlagener Start, im schlimmsten Fall falsch gespeicherte Buchungen. Code und Schema müssen **zusammen** ausgerollt werden: versionierte Migration, Backup, abwärtskompatible Zwischenschritte, vorher auf einer produktionsähnlichen Umgebung testen.

**c) (2 P.)**
- **CI:** mindestens täglich automatisch bauen und testen. **Continuous Deployment:** zusätzlich nach erfolgreichen Tests automatisch in die Zielumgebung einspielen (1 P.).
- **Train the Trainer:** zuerst KeyUser schulen, sie schulen die übrigen Anwender, hier z. B. ein Platzwart je Campingplatz (0,5 P.).
- **Abnahmeprotokoll:** Die Unterschrift des Auftraggebers beendet den Auftrag und entlastet den Auftragnehmer. Offene Punkte stehen in der Mängelliste (0,5 P.).

---

## Anhang – Lösungen der Zusatzaufgaben

### Z1 – Zielausprägung

- **Nominal:** Das Ziel ist erfüllt oder nicht (ja/nein). Beispiel: „Kann man Rechte für unterschiedliche Benutzergruppen vergeben?“
- **Kardinal:** Das Ziel ist messbar auf einer Skala. Beispiele: Lernbarkeit („Wie lange dauert es, die Geschäftstransaktionen selbstständig abzuwickeln?“), Analysierbarkeit („Wie lange dauert es, fremde Software zu verstehen, um einen Fehler zu beheben?“).

### Z2 – V-Modell XT

- Das V-Modell XT ist Standard bei **deutschen öffentlichen Auftraggebern**.
- **Tailoring** (eXtreme Tailoring) heißt, das Modell projektspezifisch zuzuschneiden. Man wählt passend zum Projekttyp weitere Vorgehensbausteine aus, z. B. bei „Auftragnehmerprojekt mit Entwicklung“ inkrementell, komponentenbasiert oder prototypisch.
- **Pflichtbausteine:** Projektmanagement, Qualitätssicherung, Problem- und Änderungsmanagement, Konfigurationsmanagement.
- Das V steht für die Zuordnung von Entwurfsstufen (links) zu Teststufen (rechts).

### Z3 – Unified Process

- Iterativ-inkrementell.
- Risiken (technisch, Missverständnisse) werden früh abgeschwächt.
- Zyklisches, frühes Feedback und Einbeziehung der Nutzer.
- Komplexität ist beherrschbar, weil die Analysen überschaubar sind.
- Er ist flexibler als der Wasserfall, aber ein umfassendes, formalisiertes Regelwerk.

### Z4 – Säulen von Scrum

- **Transparenz**, z. B. Jira-Board.
- **Inspektion**, z. B. Burndown-Chart bzw. Kanban-Board.
- **Adaption:** Fehler korrigieren, Chancen nutzen, z. B. in der Retrospektive.

### Z5 – Story bewerten

- **Schwächen:**
  - Keine Anwenderrolle („Entwickler“).
  - Kein fachlicher Nutzen („damit …“ fehlt).
  - Sie beschreibt eine **Lösung bzw. Technik** statt einer Anforderung.
  - Sie ist nicht aus Anwendersicht testbar, kein Wert für den Auftraggeber.
- **Verbesserung:** Fachlich formulieren, z. B. „Als Stationsmitarbeiter möchte ich angelegte Transportaufträge später wiederfinden, damit …“. Die Tabelle ist dann eine **Teilaufgabe** dieser Story. Ist es wirklich eine technische Notwendigkeit, wird daraus eine **Technical Story** mit Begründung, z. B. ein technischer Durchstich.

### Z6 – Aussagen zu GRASP

1. **Richtig.** Das ist die Definition des Experten-Musters.
2. **Falsch.** Gerade umgekehrt: Neue Unterklassen bzw. Implementierungen kommen hinzu, ohne dass die verwendenden Klassen geändert werden. Sie arbeiten gegen die Abstraktion.
3. **Falsch.** Die Klasse erzeugt B, die B-Objekte enthält, aggregiert, eng nutzt bzw. kennen muss oder die Initialisierungsdaten hat. Mit Vererbung hat das nichts zu tun.
4. **Richtig.** Der Controller ist das erste Objekt hinter der UI, das eine System-Operation entgegennimmt und ihren Ablauf steuert.
5. **Richtig.** GRASP-Erzeuger ist ein Prinzip zur **Verantwortungszuweisung** („wer erzeugt?“). Die GoF-Erzeugungsmuster (Fabrik, Singleton …) **kapseln, wie** erzeugt wird. Eine sauber begründete Gegenposition bekommt Teilpunkte.

### Z7 – Muster erkennen

**Schablonenmethode:** Die Oberklasse `Monatsbericht` legt in `erstelle()` den invarianten Ablauf fest (laden → aufbereiten → formatieren → versenden). Unterklassen je Abo-Typ überschreiben nur `aufbereiten()`. Das vermeidet doppelten Code und erzwingt den Standardablauf. Strategie wäre auch denkbar, wenn das Aufbereiten zur Laufzeit wechseln soll. Die Aufgabe beschreibt aber einen festen Rahmen mit variablem Teilschritt.

### Z8 – Regel von Demeter

- **Regel von Demeter:** Der Controller greift verschachtelt auf „Fremde“ zu (Student → Application → ApplicationItem). Ein Objekt soll nur mit sich selbst, seinen Attributen und den Argumenten seiner Methoden kommunizieren („Reden Sie nicht mit Fremden“). Hier ist die Kopplung hoch und die Wartbarkeit schlecht.
- **Verbesserung:** Nach dem Experten-Prinzip delegieren:

```java
// Controller
return student.getApprovedApplicationItems();
// Student
for (Application a : applications) result.addAll(a.getApprovedApplicationItems());
// Application filtert die eigenen Positionen (extractApplicationItems2List(true))
```

### Z9 – Plattformen

| | Java SE | Jakarta EE (früher Java EE) | Spring Boot |
|---|---|---|---|
| Was | Basisplattform: JVM und Kernbibliotheken (Collections, Concurrency, Netzwerk) | **Spezifikationen bzw. Standards** für Unternehmensanwendungen (Servlets, JPA, EJB, JMS, CDI, JAX-RS), umgesetzt von verschiedenen Anbietern | **Framework** auf Basis von Spring, nutzt viele Jakarta-APIs (z. B. JPA, Servlet) |
| Laufzeit | JVM | **Application Server** (WildFly, GlassFish) | eigenständige, ausführbare JAR mit **eingebettetem Server** (Tomcat, Jetty, Undertow) |
| Konfiguration | – | Standard-Deployment-Deskriptoren bzw. Annotationen | „**Konvention vor Konfiguration**“, Autokonfiguration, wenig Boilerplate |
| Typisch für | Konsolen- und Desktop-Tools | große, verteilte, transaktionssichere Mehrschichtanwendungen | Microservices und Web-Apps, Dependency Injection, produktionsreif mit Health-Checks und Metriken |
