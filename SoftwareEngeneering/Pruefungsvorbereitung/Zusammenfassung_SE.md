# Zusammenfassung Software Engineering

**Modul:** Software Engineering (Prof. Dr. Johannes Mauer)
**Grundlage:** Foliensatz `00_FolienSoftwareEngineering` (nach Rau/Schuster 2021 *Agile objektorientierte Software-Entwicklung* und Brandt-Pook/Kollmeier 2020) sowie die Handouts: Fallstudie `MedLogX`, `Glossar und Begriffsmodell`, „Ist iterative Softwareentwicklung zwingend auch inkrementell?“, das Märchen „Das Königreich der lebendigen Maschinen“, „Java SE / Jakarta EE / Spring Boot“ und die Code-Beispiele.
**Prüfung:** Klausur 120 Minuten, 120 Punkte.

> **So nutzt du dieses Dokument:** Teil A und B sind Verständnis- und Prozesswissen, Teil C das Anforderungshandwerk (mit der Fallstudie MedLogX), Teil D der objektorientierte Entwurf samt GRASP, Entwurfsmustern, TDD und Persistenz. Zum Üben: [`Probeklausur_SE.md`](Probeklausur_SE.md) mit [Musterlösung](Probeklausur_SE_Loesung.md).
>
> Ergänzungen, die nicht auf den Folien stehen, sind mit *(ergänzt)* markiert. **Folienfehler** sind ausdrücklich gekennzeichnet.

**Gewichtung in der Probeklausur** (eigene Annahme): Grundlagen/Agilität 18 · Rollen/Verträge/Schätzung 29 · Anforderungen 24 · Architektur/Entwurf/Tests/Persistenz 36 · Sicherheit/Deployment 13 Punkte.

**Neu aus den letzten Folien (ab 284):** Passwörter und Login (Abschnitt 15), `CascadeType.REMOVE` und `orphanRemoval` (14.1), Kapitel 10 „Deployment“ (Abschnitt 16).

---

## Inhalt

**Teil A: Grundlagen und Vorgehen**
1. [Was ist Software Engineering?](#1-was-ist-software-engineering)
2. [Vorgehens- und Prozessmodelle](#2-vorgehens--und-prozessmodelle)
3. [Agile Grundlagen: Manifest, Scrum, DAD](#3-agile-grundlagen-manifest-scrum-dad)

**Teil B: Projektmanagement**
4. [Verträge](#4-verträge)
5. [Schätzen und Planen](#5-schätzen-und-planen)
6. [Priorisierung](#6-priorisierung)

**Teil C: Anforderungen**
7. [Funktionale Anforderungen](#7-funktionale-anforderungen)
8. [Nicht-funktionale Anforderungen](#8-nicht-funktionale-anforderungen)
9. [Glossar und Begriffsmodell](#9-glossar-und-begriffsmodell)

**Teil D: Entwurf und Implementierung**
10. [Mehrschichtenarchitektur](#10-mehrschichtenarchitektur)
11. [GRASP: verantwortungsorientierter Entwurf](#11-grasp-verantwortungsorientierter-entwurf)
12. [Entwurfsmuster (GoF)](#12-entwurfsmuster-gof)
13. [Testgetriebene Entwicklung](#13-testgetriebene-entwicklung)
14. [Persistenz (JPA) und Plattform](#14-persistenz-jpa-und-plattform)

**Teil E: Sicherheit und Einführung**
15. [Sicherheit der Webanwendung](#15-sicherheit-der-webanwendung)
16. [Deployment](#16-deployment)

**Anhang**
17. [Glossar](#17-glossar)
18. [Kontrollfragen zum Selbsttest](#18-kontrollfragen-zum-selbsttest)

---

# Teil A: Grundlagen und Vorgehen

## 1. Was ist Software Engineering?

### 1.1 Definition

> **Software-Engineering / Software-Technik (NATO-Konferenz 1968, Garmisch-Partenkirchen):** „zielorientierte Bereitstellung und systematische Verwendung von **Prinzipien, Methoden und Werkzeugen** für die **arbeitsteilige, ingenieurmäßige** Herstellung und Anwendung von Software-Systemen.“

### 1.2 Wann ist Software erfolgreich?

- **Effektiv**, wenn sie die **Anforderungen** erfüllt, d. h. die Wünsche aller **Stakeholder** (→ Funktionalität) und die nicht-funktionalen Anforderungen (Performance, Sicherheit, langfristiger Betrieb, Erweiterbarkeit).
- **Projekterfolg** klassisch: **Zeit, Budget, Funktionalität** eingehalten.
- Wichtiger als die reine Spezifikationstreue ist aber:
  - die **tatsächlichen** Anforderungen erfüllen (nicht die ursprünglich aufgeschriebenen),
  - **Rentabilität (ROI)** statt nur Budgettreue,
  - **fertig bei Auslieferung** statt nur Termintreue.
- Leitsatz: lieber eine **verbesserte Lösung schnell** als eine perfekte zu spät.

### 1.3 Warum scheitern Projekte?

Beispiele der Folien: **ROBASO** der Bundesagentur für Arbeit (60 Mio. € versenkt, 14 Anwendungen auf einer Plattform, klassische Methode, fünf Jahre „Labor“ ohne echte Tests), CHEOPS. Typische Ursachen:
- sequenzielles Vorgehen, Anforderungen früh festgeschrieben,
- Feedback und Tests **zu spät** (Programmierer-Witz: „Ich bin fertig, muss nur noch testen.“),
- Mängel spät entdeckt, zu großer Umfang ohne stufenweise Realisierung,
- nicht-funktionale Anforderungen („Housekeeping“, saubere Architektur) wegpriorisiert.

**Maßnahmen:** Muss-/Kann-Anforderungen unterscheiden und **priorisieren**; **Konsens** mit allen Stakeholdern (in Scrum über Review, Refinement, Planning); Risiken früh abschätzen; **stufenweise realisieren**; interdisziplinär arbeiten.

### 1.4 Stakeholder

Alle Betroffenen und Nutznießer mit berechtigtem Interesse: **Insider** (Team, Architekten, DB-Admins, Sicherheits-/Netzwerkspezialisten, Marketing), **Investoren/Sponsoren/Entscheidungsträger**, **Endanwender**, **Partner** (Systembetrieb, Trainer, Rechtsexperten, Host-Betreiber, Drittsystementwickler). Sie geben Rückmeldung und teilen ihre Anforderungen mit.

### 1.5 Zielkategorien

| Kategorie | Frage | Beispiel |
|---|---|---|
| **Geschäftsprozesse** | Was soll im Betrieb billiger/schneller werden? | „90 % der Aufträge in höchstens 3 Tagen“ (x-%-Quantil, 100 % wäre oft zu teuer) |
| **Systementwicklungsprozess** | Kosten, Termine, Projektdurchführung | Projekt im Budget abschließen |
| **Software-Qualitätsmerkmale** (Produktziele) | Funktionalität, Zuverlässigkeit, Benutzbarkeit, Effizienz, Wartbarkeit, Übertragbarkeit (ISO 9126/25010) | „Rechte für Benutzergruppen vergeben“ |

**Nominale Ziele** sind ja/nein erfüllt („Kann man Rechte vergeben?“), **kardinale Ziele** sind auf einer Skala messbar (Lernbarkeit: „Wie lange bis zur selbstständigen Bedienung?“, Analysierbarkeit: „Wie lange bis ein Fremder einen Fehler behebt?“). Kardinale Ziele sind für nicht-funktionale Anforderungen wichtig.

---

## 2. Vorgehens- und Prozessmodelle

### 2.1 Wasserfallmodell (klassisch, sequenziell)

**Phasen:** Systemanalyse → Software-Spezifikation → Architekturentwurf → Feinentwurf und Codierung → Integration und Test → Installation und Abnahme → Betrieb und Wartung.

- Linear („Pfeil statt Kreis“), Phasen können sich überlappen, aber kaum rückkoppeln.
- **Nachteile:** Anforderungen müssen am Anfang vollständig klar sein (unrealistisch); Mängel werden **spät** entdeckt; Änderungen sind teuer; der Kunde sieht lange nichts Lauffähiges; Risiken überraschen.

### 2.2 V-Modell XT

- Standard bei **deutschen öffentlichen Auftraggebern**.
- Das **V** ordnet Entwurfsstufen (links) den zugehörigen Teststufen (rechts) zu.
- **Tailoring (eXtreme Tailoring):** das Modell projektspezifisch zuschneiden; passend zum Projekttyp werden Vorgehensbausteine gewählt (z. B. inkrementell, komponentenbasiert, prototypisch).
- **Pflichtbausteine:** Projektmanagement, Qualitätssicherung, Problem- und Änderungsmanagement, Konfigurationsmanagement.
- Kann iterativ-inkrementell konfiguriert werden, Risiken früh mindern, ist aber ein umfassendes, formalisiertes Regelwerk.

### 2.3 Spiralmodell

**Risikogetrieben:** In jedem Umlauf werden Risiken analysiert, **Prototypen** bauen sie früh ab („man sieht früher, dass etwas nicht passt“). Aktivitäten laufen sequenziell oder parallel. In Reinform unpraktisch, weil **komplex** und mit hohem Management-Aufwand.

### 2.4 Iterativ vs. inkrementell

| | Bedeutung |
|---|---|
| **Iterativ** | Das Produkt wird in wiederholten **Zyklen** entwickelt, getestet und verbessert; das ganze System wird schrittweise verfeinert — aber nicht zwingend entsteht nach jedem Zyklus etwas Auslieferbares. |
| **Inkrementell** | Nach jedem Schritt entsteht ein **funktionsfähiges, auslieferbares Teilprodukt** (Inkrement), das das bestehende erweitert (Kernsystem → Ausbaustufen). |

- **Iterativ ≠ inkrementell:** Ein Prototyp wird mehrfach überarbeitet und erst nach mehreren Iterationen als nutzbares Inkrement ausgeliefert → iterativ, aber nicht inkrementell.
- **Inkrementell ≠ zwingend iterativ**, in der Praxis aber meist kombiniert.
- **Scrum kombiniert beides:** Jede Iteration liefert ein **getestetes, integriertes, ausführbares Inkrement**, keinen Wegwerf-Prototyp.

> **Merkbild (Märchen „Königreich der lebendigen Maschinen“):** Der „Weg des großen Wasserfalls“ ist klar und vorhersagbar, bricht aber nicht um, wenn sich der Wunsch des Königs auf halbem Weg ändert. Der „Weg der kleinen Kreise“ (iterativ) atmet und verzeiht Irrtümer, solange man sie früh bemerkt. „Das falsche Bauen dauert viele Sommer und kostet das Doppelte.“

---

## 3. Agile Grundlagen: Manifest, Scrum, DAD

### 3.1 Agiles Manifest: 4 Werte

Jeweils: das Linke **mehr als** das Rechte (Prioritäten, keine Verbote).

1. **Individuen und Interaktionen** mehr als Prozesse und Werkzeuge
2. **Funktionierende Software** mehr als umfassende Dokumentation
3. **Zusammenarbeit mit dem Kunden** mehr als Vertragsverhandlung
4. **Reagieren auf Veränderung** mehr als das Befolgen eines Plans

> „Obwohl wir die Werte auf der rechten Seite wichtig finden, schätzen wir die Werte auf der linken Seite höher ein.“ → **Agil heißt diszipliniert, nicht regellos.** Prozesse, Doku, Pläne und Verträge bleiben nötig, nur nicht als Selbstzweck.

### 3.2 Die 12 Prinzipien (Kurzform)

1. höchste Priorität: **frühe und kontinuierliche Auslieferung** wertvoller Software · 2. **Änderungen willkommen**, auch spät · 3. **häufige Auslieferung** (Wochen bis Monate, kürzer bevorzugt) · 4. Fachleute und Entwickler arbeiten **täglich** zusammen · 5. Projekte um **motivierte Individuen** bauen · 6. **persönliches Gespräch** (face-to-face) ist am effizientesten · 7. **funktionierende Software** ist das wichtigste Fortschrittsmaß · 8. **nachhaltiges Tempo** · 9. **technische Exzellenz und gutes Design** · 10. **Einfachheit** (die Kunst, unnötige Arbeit wegzulassen) · 11. die besten Architekturen entstehen in **selbstorganisierten Teams** · 12. regelmäßige **Reflexion und Anpassung** (Retrospektive).

- P1 und P3 spielen auf **Continuous Delivery** / inkrementelle, frühe, häufige Auslieferung an.
- Zuordnung zu Scrum-Terminen: Sprint/Iteration (P3), Sprint Review (P7, P1/P2), Daily Scrum (P4/P6), Retrospektive (P12), Refinement/Planning (P2).

### 3.3 Scrum: 3 Säulen, Rollen, Artefakte

**3 Säulen (empirische Prozesssteuerung):**
- **Transparenz** (z. B. Jira-Board),
- **Inspektion** (z. B. Burndown-Chart, Kanban-Board),
- **Adaption** (Fehler korrigieren, Chancen nutzen, z. B. in der Retrospektive).

**Rollen:**

| Rolle | Aufgaben |
|---|---|
| **Product Owner (PO)** | Schnittstelle Kunde ↔ Team; vertritt die Kundenbedürfnisse; hält das **Backlog** aktuell; verhandelt Prioritäten, Umfang, Finanzierung, Zeitplan; entscheidet zeitgerecht; führt **Akzeptanztests** durch. |
| **Scrum Master** | unterstützt Prozess und Team; **beseitigt Hindernisse**; „dienender Anführer“ (Servant Leader), kein Chef. |
| **Architekturverantwortlicher** | klassischer Softwarearchitekt; reduziert **technische Risiken**; achtet auf Standards, Frameworks, Muster, Subsysteme; hält Software durch Design und **Refactoring** einfach; legt in der Vorbereitung initialen Scope und Lösungsarchitektur inkl. NFR fest; programmiert ggf. selbst. |
| **Teammitglieder** | Designer, Entwickler, Tester; **spezialisierte Generalisten**; Selbstorganisation, Eigenverantwortung; verwandeln Backlog-Elemente in nutzbare Inkremente. Fachliche Fragen → PO, technische Fragen → Architekturverantwortlicher. |
| **Sekundäre Rollen** | in größeren Projekten: fachliche/technische Experten, externe Tester, Integrationsverantwortliche. |

**Termine/Events** (aus den Prinzipien): **Sprint/Iteration** (feste kurze Länge), **Daily Scrum**, **Sprint Review** (funktionierende Software + Feedback), **Retrospektive**, **Refinement/Planning**.

### 3.4 Disciplined Agile Delivery (DAD)

- **Rahmen, um angepasstes agiles Vorgehen zu gestalten**, flexibel bzgl. Projektumfeld (Web/Enterprise), Projektgröße und Verteilung der Entwickler. „Delivery“ = Lösung für die Probleme des Auftraggebers.
- Erweitert Scrum (organisatorisch, Sprints) und XP (technische Praktiken).
- **Drei Phasen:** **Vorbereitung (Inception)** → **Entwicklung (Construction)** → **Einführung (Transition)**.
- **Ergebnisse der Vorbereitungsphase:** gemeinsame Vision/Projektauftrag, Problemstellung, Liste bedeutender Annahmen, Teamstruktur/Verantwortlichkeiten/Budget/Eskalation, **Modell des Projektgegenstands** (funktionale + nicht-funktionale Anforderungen, Glossar/Begriffsmodell), Benutzergruppen, **initiale Architektur**, priorisierter Arbeitsvorrat bzw. **Release-Plan**. Die Vorbereitungsphase endet mit dem **Release-Plan**, danach willigen die Entscheidungsträger ein (Go).

---

# Teil B: Projektmanagement

## 4. Verträge

| | Werkvertrag (klassischer Festpreis) | Time & Material | Agiler Festpreis |
|---|---|---|---|
| Gegenstand | das **Werk** wird vorab final spezifiziert (Abnahmekriterium) | **Aufwand/Leistung** geschuldet, kein Erfolg (dienstvertragsähnlich) | der **Rahmen bzw. das Vorgehen** |
| Risiko | beim **Auftragnehmer** (aber Change Requests gefährden Budgetsicherheit) | beim **Auftraggeber** (muss steuern, braucht Kompetenz, Transparenz) | **geteilt** (Risk Share) |
| Rechtsgrundlage | **§§ 631 ff. BGB** | **§§ 611 ff. BGB** (Dienstvertrag) | Rahmenvertrag |
| geeignet für | Routineprojekte mit Standardinhalt (z. B. übliche ERP-Einführung) | kleine Projekte, vertraute Geschäftsbeziehungen | **innovative, komplexe, große** Projekte |

> **Folienfehler:** Die Folien nennen für beide Verträge „BGB § 631 ff.“ und „HGB § 631 ff.“. Im **HGB gibt es keinen § 631**. Richtig: Werkvertrag = **§§ 631 ff. BGB**, Dienstvertrag = **§§ 611 ff. BGB**.

**Agiler Festpreis — Stufen:**
1. Vertragsgegenstand aus Anwendersicht **grob, aber vollständig** beschreiben (Geschäftsprozesse, Projektziele, Anwendungsfälle, Akteure).
2. Einen repräsentativen Anwendungsfall/Epic in User Stories zerlegen und per **Analogiemethode** schätzen.
3. Im Workshop Gesamtaufwand, Implementierungsrisiko und Nutzen schätzen → **vorläufiger Maximalpreis**.
4. **Checkpoint-Phase** mit vertrauensvoller Zusammenarbeit; danach wird der Maximalpreis zum echten Festpreis.
5. Verantwortlichkeiten und **Scope Governance** festlegen.

**Schutzmechanismen:** Checkpoint-Phase mit **Ausstiegsmöglichkeit**; **Ausstiegspunkte** (bei iterativ-inkrementellem Vorgehen gibt es für jede Zahlung einen Gegenwert); **Risk Share** (nur z. B. 30–70 % des Mehraufwands vergütet); **Scope Governance** (bei Mehraufwand wird vereinfacht oder verschoben, innerhalb des Maximalpreises).

---

## 5. Schätzen und Planen

### 5.1 Story Points und Planning Poker

- **Story Points (SP):** relative, teamspezifische Maßzahl für **Umfang/Komplexität** einer User Story. **Relativ schätzen** ist leichter und genauer („B ist etwa doppelt so groß wie A“) und unabhängig davon, wer umsetzt. Umrechnung in Zeit über die **Velocity**. „Die Teammitglieder können am besten schätzen.“
- **Planning Poker:**
  1. PO stellt eine Story vor, das Team stellt Fragen.
  2. Jeder wählt **verdeckt** eine Karte aus der **Fibonacci-Folge** (0, 1, 2, 3, 5, 8, 13, 21 …), alle decken gleichzeitig auf.
  3. Bei Abweichung begründen **höchste und niedrigste** Schätzung, dann erneut, bis **Konsens**.
  - Vorteile: Identifikation, Commitment, Wissensaustausch. Nachteil: dauert.
- **Karte „?“:** Die Anforderung ist unklar oder zu groß → klären bzw. **zerlegen**.

### 5.2 Velocity und Hochrechnung

- **Velocity** = durchschnittlich erledigte SP pro Iteration. Beispiel: (18 + 22 + 20)/3 = **20 SP/Iteration**. Bei 150 SP: 150/20 = 7,5 → **8 Iterationen** (bei 2 Wochen = 16 Wochen).
- Man plant nur **50–80 %** der Zeit als produktiv (Meetings, Support, Urlaub, Krankheit, Unsicherheit).
- Erfahrungswerte taugen nur bei ähnlichem **Tech-Stack, Anwendungsbereich, Teamstruktur, PO und Werkzeugen**.

### 5.3 Burndown-Chart

- **Erledigt = Rest zu Beginn + neu hinzugekommen − Rest zu Beginn der nächsten Iteration.**
  - Beispiel: It1: 60 + 0 − 50 = **10**; It2: 50 + 4 − 44 = **10**; It3: 44 + 8 − 45 = **7**; It4: 45 + 0 − 35 = **10**.
- **Anstieg der Restarbeit** (z. B. It3→4: 7 erledigt, aber 8 neu) ist **kein schlechtes Zeichen**, sondern agil (Änderungen willkommen, Wert 4 / P2) — aber im Review transparent machen.
- **Ideallinie:** gleichmäßige Produktivität bei unverändertem Umfang.
- Ab einer Iteration ohne neue SP werden nur noch bestehende abgebaut → Projektende absehbar.

### 5.4 Definition of Done (DoD)

- Gemeinsames Verständnis, **wann ein Arbeitspaket als fertig gilt**. Gilt für **alle** Stories, kann verschärft werden, beeinflusst die Iterationsplanung (jede Iteration soll ein **einsetzbares Inkrement** liefern).
- **Externe Qualität** („die richtigen Dinge tun“, effektiv): Anforderungen und Akzeptanzkriterien erfüllt, PO bestätigt „done“.
- **Interne Qualität** („die Dinge richtig tun“, effizient): Unit-Tests grün, Namenskonventionen, GRASP, Mehrschichtenarchitektur, Corporate Identity, Sprache, Hilfetexte.
- **Abgrenzung:** **Akzeptanzkriterien** sind story-spezifisch und aus Anwendersicht; die **DoD** ist übergreifend.

### 5.5 Release-Plan und Iterationsplanung

- Die **Vorbereitungsphase endet mit dem Release-Plan** (u. a. Anzahl und Dauer der Iterationen). Ein **Release kann mehrere Iterationen** erfordern; der Zeitplan ergibt sich aus Priorität und Velocity.
- **Iterationsplanung** zu Beginn jeder Iteration: „Schaffen wir die Arbeitspakete in dieser Iteration?“ Wird es aufwendiger als erwartet: **vereinfachen** oder **auf spätere Iterationen verteilen**.

---

## 6. Priorisierung

### 6.1 Kriterien

- **Risiko** („schlechter, teurer, später“): technisch, organisatorisch, prozessorientiert.
- **Kosten** (aus Kapazität und Zeit).
- **Nutzen** (finanziell: Kosten senken, Umsatz; qualitativ: Reaktionszeit, Kundenzufriedenheit).
- **Sachlogik** (Reihenfolge des Geschäftsprozesses).

**Sachlogik allein reicht nicht:** Die Prozessreihenfolge entspricht nicht unbedingt Nutzen, Risiko oder schneller Nutzenrealisierung. Leitfragen: Was wirkt unmittelbar auf Anwender? Was ist rechtlich zwingend? Wo drückt der Schuh? Wo gibt es noch keine digitale Lösung? Was ist überlastet?

### 6.2 DEEP (Eigenschaften eines guten Backlogs)

- **D**etailed appropriately — passend detailliert (oben fein, unten grob)
- **E**mergent — wird laufend ergänzt, geändert, entfernt
- **E**stimated — geschätzt
- **P**rioritized — priorisiert, der höchste Wert oben

### 6.3 Typische Reihenfolge

1. Architektur / technische Basis / Abbau technischer Risiken (ohne sie geht nichts),
2. dringendster Bedarf des Auftraggebers (Muss-Anforderung, „wo drückt der Schuh“),
3. gutes Nutzen-Kosten-Verhältnis (Quick Wins),
4. Kann-Anforderung / „nice to have“ ans Ende.

Beispiel (MedLogX-ähnlich): DSGVO-Einwilligung (rechtlich zwingend) → riskante Fremdsystem-Anbindung (technischer Durchstich) → Kernnutzen → günstige Breitennutzen-Funktion → Dark Mode zuletzt. **Bewertet wird die Begründung, nicht die exakte Reihenfolge.** *(ergänzt: MoSCoW — Must/Should/Could/Won't — ist eine gängige Priorisierungsskala, die zu „Muss-/Kann-Anforderung“ passt.)*

---

# Teil C: Anforderungen

## 7. Funktionale Anforderungen

### 7.1 Vom Geschäftsprozess zum Use Case

**Hierarchie: Geschäftsprozess → GAF → SAF.**

| Begriff | Bedeutung |
|---|---|
| **Geschäftsprozess** | betrieblicher Prozess, Aktivitäten mit Wert fürs Unternehmen. Ein **Prozesshierarchiediagramm** zeigt dem Dienstleister, wie der Betrieb organisiert ist und wo die Lösung hilft. |
| **GAF** (Geschäftsanwendungsfall) | durch ein **Ereignis ausgelöste Aktivitätsfolge**, die ein verwertbares Teilergebnis mit geschäftlichem Wert liefert. **Brücke zwischen Betriebsablauf und Software**; man prüft Formalisierbarkeit/Programmierbarkeit. |
| **SAF** (Systemanwendungsfall / Use Case) | aus dem GAF abgeleitet; hat **Akteure**, Bezeichnung „**Substantiv + Verb**“, beschreibt das Systemverhalten aus Akteurssicht mit messbarem Nutzen; basiert auf einer Aktion des Aktivitätsdiagramms. |

### 7.2 User Story vs. Use Case

- **User-Story-Schablone:** „**Als** <Rolle> **möchte ich** <Funktion>, **damit/um** <Nutzen>.“
- Die **User Story** ist knapp, ein **Platzhalter für Gespräche** (wer, was, warum grob). Der **Use Case** ist detaillierter (Ablauf, Varianten, Akteure). Heute dominiert die User Story.
- **Akzeptanzkriterien** je Story machen sie testbar (z. B. „Auftrag ohne Ziel kann nicht gespeichert werden“, „Statusänderung nach max. 10 s sichtbar“, „ohne Netz wird gepuffert“).

### 7.3 Stories schneiden (Splitting)

Große Stories sinnvoll zerlegen entlang:
1. **Qualitätseigenschaften:** wird wirklich alles sofort gebraucht? (erst manuelle Anerkennung, später automatische Plausibilitätsprüfung),
2. **Geschäftsregeln/Zustände:** nach Zuständen aufspalten (z. B. **Notenumrechnung je Land/Notensystem**),
3. **Was reicht?** mit der einfachsten ausreichenden Lösung beginnen (erst Browser-Druck, später PDF, noch später beliebiger Export).

### 7.4 Gute vs. schlechte Stories

Schlecht ist eine Story, die eine **technische Lösung** statt einer Anforderung beschreibt, ohne Anwenderrolle und ohne fachlichen Nutzen (nicht aus Anwendersicht testbar). Besser: fachlich formulieren; eine reine Technik wird zur begründeten **Technical Story** (z. B. ein **technischer Durchstich**).

---

## 8. Nicht-funktionale Anforderungen

### 8.1 Kategorien

1. **Qualitätsanforderungen** (ISO/IEC 9126 bzw. 25010),
2. **Mensch-System-Interaktion** (benutzerbezogen, wichtig für Akzeptanz),
3. **Technologische Anforderungen** (Lösungsvorgaben, technische Randbedingungen),
4. **Rechtliche/vertragliche Anforderungen** (Inhalt und Entstehungsprozess).

Nicht-funktionale Anforderungen betreffen meist **mehrere** funktionale Anforderungen und sollten **kardinal** (messbar) formuliert werden.

### 8.2 Qualitätsmerkmale (ISO 9126/25010)

Funktionalität (inkl. **Sicherheit**, Konformität) · Zuverlässigkeit (Fehlertoleranz, Verfügbarkeit) · **Benutzbarkeit** (erlernbar, verständlich, bedienbar) · **Effizienz** (Zeit- und Verbrauchsverhalten) · Wartbarkeit (Analysierbarkeit, Änderbarkeit) · Übertragbarkeit (Portabilität).

### 8.3 Fallstudie MedLogX

Patiententransport-System im Klinikverbund: Weboberfläche für Aufträge, mobile App für Fahrer.

| Aussage im Text | Qualitätsmerkmal | Erfüllt? |
|---|---|---|
| Ungeübte arbeiten schnell | Benutzbarkeit (erlernbar, verständlich) | **ja** |
| Verzögerung in Stoßzeiten | Effizienz (Zeitverhalten), Skalierbarkeit | **nein** |
| Langsam auf älteren Smartphones | Effizienz (Ressourcen), Übertragbarkeit (Hardware) | **nein** |
| Übermittlung sensibler Daten nicht nach Standard | Funktionalität: Sicherheit/Vertraulichkeit, Konformität (DSGVO, Stand der Technik) | **nein** |
| Benutzbar trotz Netzproblemen | Zuverlässigkeit (Fehlertoleranz, Verfügbarkeit) | **ja** |

**Priorisierung:** Zuerst die **Sicherheit der Übertragung** (Patientendaten besonders schützenswert, DSGVO, Reputation) — vertretbar ist auch Performance zuerst (Verzögerungen gefährden die Versorgung). Es zählt die Begründung.

**Zielkonflikt Sicherheit ↔ Benutzbarkeit** und **Usable Security:** Mehr Sicherheit (starke Passwörter, häufige Re-Auth, 2FA, kurze Sitzungen) behindert Fahrer (Handschuhe, Zeitdruck, alte Geräte). Ausgleich: **TLS 1.3** und verschlüsselte Speicherung (unsichtbar), **Biometrie/PIN** statt Passwort, **Gerätebindung**, Sitzungsdauer passend zur Schicht, **Datenminimierung**.

**Technical Story (kardinal):** „Das System muss sensible Daten ausschließlich per **TLS 1.3** übertragen … Akzeptanz: 100 % der Endpunkte, per Scan geprüft.“ / „Ein neuer Auftrag muss bei **200 gleichzeitigen Nutzern innerhalb von 2 s** beim Fahrer erscheinen (95. Perzentil).“

---

## 9. Glossar und Begriffsmodell

- **Zweck des Glossars:** gemeinsames Verständnis der **Fachbegriffe** zwischen Auftraggeber, Fachexperten und Entwicklern; vermeidet Missverständnisse, Synonyme und Homonyme; Grundlage für Begriffsmodell und Klassendiagramm.
- **Spalten:** Begriff · semantische Definition · **englischer Begriff**. Die englischen Begriffe werden direkt zu **Klassen- und Attributnamen** (`Application`, `HostUniversity`, `LearningAgreement`, `HomeCourse`). Teils sind englische Fachbegriffe üblich (z. B. „Learning-Agreement“ statt „Lernvereinbarung“).
- **Begriffsmodell** (Beispiel Auslandssemester): `Student` stellt `Bewerbung`en; eine `Bewerbung` enthält `Bewerbungsposition`en (**Komposition**, Listen-Muster, existieren nicht ohne Bewerbung); eine Position verweist auf eine `Partnerhochschule` (liegt in einem `Land`); der `Hochschulbeauftragte` betreut mehrere Partnerhochschulen; eine Position hat optional ein `LearningAgreement` mit Positionen, die auf `HostCourse` und `HomeCourse` verweisen.

```mermaid
classDiagram
    direction LR
    Student "1" --> "1..*" Bewerbung : stellt
    Bewerbung "1" *-- "1..*" Bewerbungsposition : enthält
    Bewerbungsposition "*" --> "1" Partnerhochschule
    Partnerhochschule "*" --> "1" Land
    Hochschulbeauftragter "1" --> "1..*" Partnerhochschule : betreut
    Bewerbungsposition "1" -- "0..1" LearningAgreement
    LearningAgreement "1" *-- "1..*" LAPosition
    LAPosition "*" --> "1..*" HostCourse
    LAPosition "*" --> "1..*" HomeCourse
```

---

# Teil D: Entwurf und Implementierung

## 10. Mehrschichtenarchitektur

**Warum Schichten?** Eine Story des Betreibers verlangt eine **portable, mehrschichtige Architektur**, damit (1) späte Änderungen **lokal** bleiben, (2) Teile durch **alternative Implementierungen** austauschbar sind und (3) Subsysteme **getrennt** entwickelt werden können. Entwurfsprinzipien dahinter: **lose Kopplung**, **Un-/Veränderliches trennen**, **auf Schnittstellen programmieren**.

| Schicht | Aufgabe | Spring-Annotation |
|---|---|---|
| **Präsentation – Frontend** | UI im Browser (Design, Layout, Navigation), Steuerung von Eingaben und Ereignissen | z. B. Vue.js |
| **Präsentation – Backend** | HTTP-Requests/Responses, delegiert an Dienste; REST-Controller, DTOs, Validierung | `@RestController` |
| **Anwendungsschicht** | anwendungsfallspezifische **Ablaufsteuerung**, Transaktionen; **keine eigene Fachlogik**, bleibt „dünn“, kann Fassaden anbieten; oft in die Fachkonzeptschicht integriert | (Controller im GRASP-Sinn) |
| **Fachkonzeptschicht (Domäne)** | **Kern**: Geschäftslogik in Fachklassen (`Student`, `Application`) | `@Entity`, `@Service` |
| **Datenhaltung – Backend** | persistiert Geschäftsobjekte, Repositories | `@Repository` |
| **Datenbank** | z. B. auf DB-Server | — |

Jede Schicht nutzt nur die **darunterliegende** → Austauschbarkeit, Testbarkeit, Wartbarkeit.

- **Technischer Durchstich:** ein **vertikaler Schnitt durch alle Schichten** mit minimaler Funktionalität (DB mit einer Tabelle, Backend mit einem Abruf, Frontend mit einem Button). Prüft früh, ob Architektur und Tech-Stack zusammenspielen, baut technische Risiken ab, ist Basis für weitere Stories.
- **Dependency Inversion:** Ohne sie hängt das Fachkonzept direkt von konkreter Datenhaltung ab (`Student` → `MySqlStudentDao`). Lösung: Das Fachkonzept definiert ein **Interface** (`StudentRepository` mit `findById`/`save`), die Datenhaltung **implementiert** es (`JpaStudentRepository implements StudentRepository`), zur Laufzeit wird die Implementierung per **Dependency Injection** polymorph eingesetzt. Folge: Die Abhängigkeit zeigt von der Datenhaltung zum Fachkonzept, die DB ist austauschbar und im Test durch einen Mock/eine In-Memory-Implementierung ersetzbar.

---

## 11. GRASP: verantwortungsorientierter Entwurf

**GRASP** = General Responsibility Assignment Software Patterns. Grundgrößen:

- **Kohäsion:** Wie eng gehören die Verantwortlichkeiten **innerhalb** einer Klasse zusammen?
- **Kopplung:** Wie stark hängen Klassen **voneinander** ab?
- **Ziel: hohe Kohäsion + lose Kopplung** → wartbar, verständlich, wiederverwendbar, testbar.

| Muster | Frage / Regel | Beispiel |
|---|---|---|
| **Informations-Experte** | Wer hat die Informationen, um die Aufgabe zu erledigen? Der erledigt sie. | `Angebotsposition` berechnet ihren Positionsbetrag (Menge × Preis); `Angebot` summiert seine Positionen; `Kunde` summiert über seine Angebote (hangelt sich nicht durch fremde Objekte). |
| **Erzeuger (Creator)** | Wer erzeugt B? Die Klasse, die B **enthält/aggregiert**, eng nutzt oder die Initialisierungsdaten hat. | `Angebot` erzeugt `Angebotsposition` (Komposition, Listen-Muster). Hat nichts mit Vererbung zu tun. |
| **Controller** | Wer nimmt eine **System-Operation** aus der UI entgegen und steuert den Ablauf? Ein Objekt **außerhalb** der Präsentationsschicht. | `AngebotController` bzw. Use-Case-Controller. |
| **Polymorphismus** | Fallunterscheidung nach Typ statt `if`/`switch`. | Interface `MitarbeiterKategorie.ermittleBruttoEntgelt()`, implementiert von `Sachbearbeiter`, `Verkäufer`, `LeitenderAngestellter`; `Mitarbeiter` delegiert. |

Weitere GRASP-Muster *(ergänzt)*: Geringe Kopplung, Hohe Kohäsion, **Indirektion**, **Reines Erfinden** (Pure Fabrication), **Varianten schützen** (Protected Variations).

**Regel von Demeter** („Reden Sie nicht mit Fremden“): Ein Objekt soll nur mit sich selbst, seinen Attributen und den Argumenten seiner Methoden kommunizieren. Verschachtelte Zugriffe (`student.getApplication().getItem()…`) sind hohe Kopplung → nach dem **Experten** delegieren (`student.getApprovedApplicationItems()`, Student fragt seine Applications, Application filtert ihre Positionen).

---

## 12. Entwurfsmuster (GoF)

### 12.1 Einteilung

| Zweck | Muster (Beispiele) |
|---|---|
| **Erzeugungsmuster** | Objekterzeugung kapseln: **Fabrik(methode)**, **Singleton** |
| **Strukturmuster** | Klassen/Objekte zu größeren Einheiten zusammensetzen: **Kompositum** |
| **Verhaltensmuster** | Zusammenarbeit, Kommunikation, Verantwortung: **Zustand**, **Strategie**, **Schablonenmethode**, **Beobachter** |

**Alternative Einteilung:**
- **Klassenmuster:** über Vererbung, statisch zur Compile-Zeit (z. B. Fabrikmethode, Schablonenmethode).
- **Objektmuster:** über Objektbeziehungen/Delegation, zur Laufzeit änderbar (z. B. Singleton, Strategie, Kompositum).

### 12.2 Zustand vs. Strategie (häufige Prüfungsfrage)

| Kriterium | **Zustand (State)** | **Strategie (Strategy)** |
|---|---|---|
| Ziel | Verhalten je nach **innerem Zustand/Lebenszyklus** anpassen; verhindert große `if`/`switch` | **austauschbare Algorithmen** kapseln; verhindert starre Vererbung |
| Wechsel der Logik | **automatisch** über Zustandsübergänge; Zustände kennen einander, referenzieren ggf. den Kontext | **explizit durch den Client** gewählt; Strategien kennen einander nicht |
| Sicht des Clients | verborgen (kennt die Zustandsobjekte nicht) | der Client kennt und wählt die Strategie |
| Beispiel | Warenkorb leer → aktiv → bezahlt; Ampel; Verkaufsautomat | Versandkosten, Sortierverfahren, Zahlungsart |

### 12.3 Kompositum (Composite)

Teil-Ganzes-Hierarchien / Baumstrukturen. Beispiel Speisekarte:

```mermaid
classDiagram
    class SpeisekartenKomponente {
      <<abstract>>
      +getName()
      +getPreis()
      +drucke()
    }
    SpeisekartenKomponente <|-- Gericht
    SpeisekartenKomponente <|-- Speisekarte
    Speisekarte o-- "*" SpeisekartenKomponente : enthält
```

- **Komponente** (abstrakt) · **Blatt** = `Gericht` · **Kompositum** = `Speisekarte` (hält eine Liste von Komponenten, delegiert z. B. `drucke()` rekursiv an die Kinder).
- **Vorteil:** Der Client (Kellnerin) behandelt einzelne Gerichte und ganze (Unter-)Speisekarten **einheitlich**; neue Ebenen ohne Client-Änderung.

### 12.4 Schablonenmethode (Template Method)

Die Oberklasse legt den **invarianten Ablauf** fest (`erstelle()`: laden → aufbereiten → formatieren → versenden), Unterklassen überschreiben nur den variierenden Schritt (`aufbereiten()`). Vermeidet doppelten Code und erzwingt den Standardablauf. Strategie wäre denkbar, wenn der Schritt zur **Laufzeit** wechseln soll; hier ist der Rahmen fest.

### 12.5 GRASP-Erzeuger vs. GoF-Erzeugungsmuster

GRASP-**Erzeuger** ist ein Prinzip der **Verantwortungszuweisung** („wer erzeugt?“). Die GoF-Erzeugungsmuster (Fabrik, Singleton …) **kapseln, wie** erzeugt wird.

---

## 13. Testgetriebene Entwicklung

### 13.1 Zyklus (Red-Green-Refactor)

1. **Rot:** einen Test schreiben, der **scheitert** (Funktionalität fehlt noch).
2. **Grün:** nur so viel Code ergänzen, bis der Test gelingt.
3. **Refactor:** Struktur verbessern, wiederholen.

- **Warum zuerst scheitern?** Beweis, dass der Test wirklich etwas prüft (nicht zufällig grün). Der Test ist **ausführbare Spezifikation** und Dokumentation; jeder Code ist systematisch getestet.
- **Was prüft ein Test?** Die **Vor- und Nachbedingungen** aus der Spezifikation der System-Operation: Vorbedingungen → **Setup**, Nachbedingungen → **Verifikation**.

### 13.2 Aufbau (Given–When–Then / AAA)

- **Given/Setup:** Objekte und Vorbedingungen herstellen (z. B. Student, Bewerbung, freigegebene Position).
- **When:** die zu testende Operation ausführen.
- **Then/Verifikation:** mit `assert*` (JUnit) bzw. AssertJ (`assertThat(...).containsExactly(...)`) die Nachbedingung prüfen.
- **Reine Unit-Tests ohne Spring/DB:** Wenn die Fachklassen **POJOs** sind und der Controller nur weiterreicht, lässt sich die Logik schnell, deterministisch und infrastrukturunabhängig testen. Integrationstests (`@SpringBootTest`, `@DataJpaTest`) kommen separat dazu.
- Jeder Testfall ist **unabhängig**; das Framework erzeugt pro Testfall ein eigenes Objekt; gemeinsame Daten in `@BeforeEach`. Auch **Sonderfälle** testen (leere Liste, keine Bewerbung, genau eine von mehreren).

---

## 14. Persistenz (JPA) und Plattform

### 14.1 JPA-Annotationen

| Annotation | Bedeutung |
|---|---|
| `@Entity` | Klasse ist persistent, wird auf eine Tabelle abgebildet; braucht einen **parameterlosen Konstruktor** (POJO/JavaBean) |
| `@Id` | Primärschlüssel |
| `@GeneratedValue(AUTO)` | Provider/DB erzeugt die Werte (**Surrogatschlüssel**) |
| `@ManyToOne` / `@OneToMany` | Beziehungen (viele Bewerbungen zu einem Studenten) |
| `mappedBy` | Beziehung ist **bidirektional**; der Fremdschlüssel wird auf der **Owning Side** verwaltet (keine Join-Tabelle) |
| `cascade = PERSIST/REMOVE` | Speichern/Löschen wird an abhängige Objekte weitergereicht (passt zur **Komposition**) |

- **Configuration by Exception:** ohne `@Table`/`@Column` heißen Tabellen und Spalten wie Klassen und Attribute (z. B. Tabelle `APPLICATION` mit Fremdschlüssel `STUDENT_ID`).

**`CascadeType.REMOVE` vs. `orphanRemoval`:** Ein Kind kann seinen Parent auf zwei Wegen verlieren: Der Parent wird gelöscht, oder die Beziehung wird gekappt.

| | `CascadeType.REMOVE` | `orphanRemoval = true` |
|---|---|---|
| Leitfrage | Was passiert mit den Kindern, wenn ich den **Parent lösche**? | Darf ein Kind **ohne diesen Parent** überhaupt existieren? |
| Parent gelöscht | Kinder werden gelöscht | Kinder werden gelöscht (auch ohne `CascadeType.REMOVE`) |
| Kind aus der Liste entfernt | Kind **bleibt** in der DB | Kind wird **gelöscht** |
| Entspricht | – | **Komposition** in UML (private ownership) |

`orphanRemoval` gibt es nur bei `@OneToOne` und `@OneToMany`. Bei `@ManyToMany` kann ein Kind mehrere Eltern haben, eine „Waise“ ist dort nicht sinnvoll definiert. **Beispiel SemA:** Ein `LearningAgreementItem` wird per Papierkorb aus der Liste entfernt → `orphanRemoval = true`, sonst bleibt der Datensatz in der Datenbank zurück.

**Fachregel Learning-Agreement:** Bei der Anerkennung sind **1:n und n:1 erlaubt, n:m ist verboten**, weil sonst unklar ist, welche Lehrveranstaltung wofür anerkannt wird.

### 14.2 Schlüsselwahl

- **Fachlicher Schlüssel als PK? Eher nein:** ein Name (z. B. Ländername) kann sich ändern (Birma → Myanmar) → alle Fremdschlüssel müssten angepasst werden. Besser **Surrogatschlüssel** (ID/UUID), Name ggf. `unique`.
- Eine **Positionsnummer** ist nur **innerhalb** einer Bewerbung eindeutig → zusammengesetzter Schlüssel oder (einfacher) generierte ID.

### 14.3 Entity-Lebenszyklus und ACID

- **transient/new** (noch nicht verwaltet) → **managed** (nach `persist`/`find`/`merge` im Persistenzkontext, Änderungen werden beim Commit/Flush synchronisiert) → **detached** (Kontext geschlossen; per `merge` wieder anbinden) → **removed** (zum Löschen vorgemerkt).
- **ACID:** **A**tomarität (alles oder nichts) · **C**onsistency (Integritätsbedingungen bleiben) · **I**solation (parallele Transaktionen stören sich nicht) · **D**urability (nach Commit persistent).

### 14.4 Plattformen: Java SE / Jakarta EE / Spring Boot

| | **Java SE** | **Jakarta EE** (früher Java EE) | **Spring Boot** |
|---|---|---|---|
| Was | Basisplattform: JVM + Kernbibliotheken (Collections, Concurrency, Netzwerk, JDBC) | **Spezifikationen/Standards** für Unternehmensanwendungen (Servlet, JPA, EJB, JMS, CDI, JAX-RS), von mehreren Anbietern umgesetzt | **Framework** auf Basis von Spring, nutzt viele Jakarta-APIs (JPA über Hibernate, Servlet über Tomcat) |
| Laufzeit | JVM | **Application Server** (WildFly, GlassFish, Open Liberty) | eigenständige, ausführbare **JAR mit eingebettetem Server** (Tomcat/Jetty) |
| Konfiguration | – | Deployment-Deskriptoren/Annotationen | **„Konvention vor Konfiguration“**, Autokonfiguration, wenig Boilerplate |
| Typisch für | Konsolen-/Desktop-Tools | große, verteilte, transaktionssichere Mehrschichtanwendungen | **Microservices**, Web-Apps, DI, produktionsreif (Health-Checks, Metriken per Actuator) |

**Schichtenbild (Annotationen):** `@Override` (Java-SE-Sprachmittel, JSR 175) · `@Entity` (jakarta.persistence), `@Inject` (jakarta.inject / JSR 330, CDI) · `@Autowired` (Spring, ältere DI; Spring versteht auch `@Inject`) · `@SpringBootApplication` (Meta-Annotation = `@SpringBootConfiguration` + `@EnableAutoConfiguration` + `@ComponentScan`).

**Zentrale Einsicht:** Eine `@Entity`-Klasse funktioniert auf **beiden Wegen** identisch — über einen Application Server (CDI, `@Inject`) **oder** über Spring Boot (eingebetteter Server, `@Autowired`/`@Inject`). **Spring Boot und Jakarta EE sind keine Gegensätze.**

---

# Teil E: Sicherheit und Einführung

## 15. Sicherheit der Webanwendung

### 15.1 Passwörter speichern

**Was ist am Referenzcode von Rau/Schuster inkonsistent?**
- Konstruktor und **ein** Setter von `User` hashen das Passwort. Die **JPQL-Abfrage** beim Login vergleicht aber mit dem **Originalpasswort** aus dem Request.
- Die `min`-Längenprüfung sitzt auf dem **gehashten** Wert. Ein SHA-256-Hash ist immer lang genug, also rutschen zu kurze Passwörter durch.
- **Lösung** *(ergänzt)*: Länge am **DTO** prüfen, dann an genau **einer** Stelle im Service hashen. Beim Login den Nutzer per Benutzername laden und mit `matches()` vergleichen.

| | SHA-256 ohne Salt (Rau/Schuster) | BCrypt (Variante der Vorlesung) |
|---|---|---|
| Gleiches Passwort | **gleicher** Hash → Rainbow Tables, Gleichheit erkennbar | **unterschiedliche** Hashes durch zufälligen Salt |
| Geschwindigkeit | sehr schnell, gut für Angreifer *(ergänzt)* | absichtlich langsam, Kosten einstellbar |
| Speicherung | nur der Hash | ein String `$2a$10$<Salt><Hash>` |

- `$2a$` = BCrypt-Version, `10` = Cost-Faktor → **2¹⁰ = 1024 Runden** (Spring-Standard). Cost 11 verdoppelt den Aufwand.
- **Keine eigene Salt-Spalte nötig:** `matches()` liest den Salt aus dem gespeicherten String und rechnet damit neu.

### 15.2 Übertragung, CORS und CSRF

- **Klartext-Passwort in Request und Response:** Gegen Mitlesen hilft **HTTPS/TLS**. In die **Response** gehört das Passwort nie, auch nicht gehasht → Response-DTO ohne dieses Feld *(ergänzt)*. Hashen im Browser ersetzt TLS nicht: Der Hash wäre dann selbst das Passwort.
- **CORS** (Cross-Origin Resource Sharing): Der Browser blockiert per **Same-Origin-Policy**, dass Skripte Antworten einer anderen Origin (Schema + Host + Port) lesen. CORS-Header des Servers **lockern** das gezielt für erlaubte Origins.
- **CSRF** (Cross-Site Request Forgery): Eine fremde Seite löst im Browser des **angemeldeten** Nutzers einen ungewollten Request aus. Der Browser schickt das Session-Cookie automatisch mit. Schutz: **CSRF-Token**, `SameSite`-Cookies.
- **Merksatz:** CORS ist eine kontrollierte Öffnung, CSRF ein Angriff. **CORS schützt nicht vor CSRF.**
- **Frontend und Backend auf verschiedenen Ports** (z. B. 5173 und 8080): entweder **Vite-Proxy** (der Browser sieht nur eine Origin, nur für die Entwicklung) oder **CORS-Konfiguration im Backend** (nur die eigene Frontend-Origin erlauben, nicht `*`).

### 15.3 Login-Status: Session-Cookie oder JWT?

| Kriterium | Session-Cookie | JWT |
|---|---|---|
| Zustand | beim **Server**, der Client hat nur die Session-ID | **zustandslos**, das signierte Token trägt die Angaben selbst |
| Abmelden/Sperren | sofort, Session löschen | schwierig bis zum Ablauf → kurze Laufzeit, Refresh-Token |
| Skalierung | gemeinsamer Session-Speicher nötig | jeder Server kann die Signatur prüfen |
| Hauptrisiko | **CSRF** | Diebstahl per **XSS**, wenn im `localStorage` |
| Passt zu | klassische Webanwendung mit einem Backend | mehrere Dienste, mobile Apps, APIs |

**Empfehlung für SemA** *(eigene Begründung)*: **Session-Cookie** mit `HttpOnly`, `Secure`, `SameSite`, weil es nur ein Backend gibt, das Abmelden sofort wirkt und Spring Security es mitbringt. Ein JWT ist **signiert, nicht verschlüsselt** → keine geheimen Daten hineinschreiben.

---

## 16. Deployment

### 16.1 Einordnung

> **Deployment (Einführung):** Phase, in der das System das „Labor“ des Entwicklers verlässt und beim Kunden produktiv geht. Dazu gehören Installation, Konfiguration und Bereitstellung auf der Zielplattform.

- **Ziel: Go Live.** Das System unterstützt das reale Geschäft des Kunden.
- **„No-surprise-Software“:** Das Verhalten in der Kundenumgebung ist vorhersehbar.
- **Vorher prüfen:** Sind Benutzerdokumentation und Schulungen vollständig und verständlich?
- Deployment ist **nicht trivial**, besonders über Ländergrenzen hinweg (Sprache, Kultur, Recht).

### 16.2 Strategien

| Strategie | Idee | Vorteil | Nachteil |
|---|---|---|---|
| **Big Bang** | alles an **einem Stichtag** | kurze Umstellung, kein Parallelbetrieb *(ergänzt)* | radikaler Umbruch, hohes Risiko eines Totalausfalls |
| **Step-by-Step** | Baugruppen **nacheinander** | Fehler in Teilmodulen leichter abzufangen | dauert länger, Übergangsschnittstellen *(ergänzt)* |
| **Release-Zyklen** | inkrementelle Releases | Nutzen früh sichtbar | erfordert Automatisierung und Routine |

**Übung Campingplatz-Kette (7 Plätze), möglicher Plan:**
1. **Risiken eines Big Bang am Sommerwochenende:** Ausfall bei voller Belegung, Doppelbuchungen, Schlangen an der Rezeption, ungeübtes Personal, kaum Support, kein einfacher Rückweg.
2. **Reihenfolge:** erst **Marketing** (Website, unkritisch) → **Kiosk** an einem Platz → **Platzverwaltung und Buchung** an **einem Pilotplatz in der Nebensaison** → übrige sechs Plätze nacheinander.
3. **Begründung:** Der Kern (Buchung) hat den größten Nutzen, aber auch das größte Risiko. Deshalb kommt er erst, wenn Technik und Team Routine haben.

### 16.3 Umgebungen und Abstufung der Abnahme

- **Entwicklungsumgebung:** Rechner des IT-Dienstleisters, die „Werkstatt“.
- **Produktionsumgebung (Echtumgebung):** Rechner, auf denen das tatsächliche Geschäft läuft.
- **Schulungsumgebung:** eigene Infrastruktur, der Produktion ähnlich.
- **Ablauf laut Folie:** **vorläufige Abnahme** (Entwicklungsumgebung) → **Überführung in den produktiven Betrieb** → **Schlussabnahme** (Produktionsumgebung) → **Freischaltung des Systems**.

### 16.4 UML-Verteilungsdiagramm

Bindeglied zwischen Entwurf und Installation. Frage: **Welches Artefakt läuft auf welchem Knoten?**

| Element | Bedeutung | Darstellung |
|---|---|---|
| **Knoten** (Node) | Hardware-Ressource (Server, Client) | Quader |
| **Artefakt** | konkrete Einheit, z. B. Datenbank oder ausführbare Datei | Rechteck im Knoten |
| **Kommunikationspfad** | Verbindung zwischen Knoten | Linie mit Protokoll, z. B. «HTTPS», «JDBC», «SMB» |

**Übung WeserTourist (Campingplatzverwaltung):**

```mermaid
flowchart LR
    subgraph T["Knoten: Tablet des Platzwarts"]
        A["«artifact» Browser / Web-Oberfläche"]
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

**Webserver neu, Datenbank mit altem Schema?** Der neue Code erwartet Spalten oder Tabellen, die es nicht gibt → Laufzeitfehler bei Buchungen, Start der Anwendung schlägt fehl oder Daten werden falsch geschrieben. **Abhilfe** *(ergänzt)*: Schema-Migrationen versionieren (Flyway, Liquibase) und mit ausliefern, vorher Backup, erst **abwärtskompatibel erweitern**, dann Code umstellen, zuletzt Altes entfernen.

**Analogie Hausbau:** Einrichtungsplan ≙ Verteilungsdiagramm, Leitungen ≙ Protokolle, Ziegel ≙ Code-Zeilen. Bewohnbar ist das Haus erst, wenn der Strom fließt und die Bewohner die Heizung bedienen können (Schulung, Go Live).

### 16.5 Anwender, Schulung, Abnahme

- **KeyUser** (Schlüsselanwender) **früh** einbeziehen, ab der Konzeption. Anwender entscheiden über Erfolg oder Misserfolg.
- **Train the Trainer:** Zuerst werden Multiplikatoren (KeyUser) geschult, sie geben ihr Wissen an die Masse der Anwender weiter.
- **Benutzerhandbuch** nach Vorwissen der Zielgruppe. **Technische Systemdokumentation** richtet sich an Entwickler für spätere Wartung und ist oft detaillierter.
- **Abnahmeprotokoll:** Die Unterschrift des Auftraggebers besiegelt das Ende des Auftrags und entlastet den Auftragnehmer. Die **Mängelliste** dokumentiert nötige Nacharbeiten.
- **Archivierung:** Dokumente und Programme nach dem Go Live **revisionssicher** sichern.

### 16.6 Automatisierung und DevOps

- **Continuous Integration (CI):** Das System wird mindestens täglich automatisch **gebaut und getestet**. Alle arbeiten mit der neuesten getesteten Version.
- **Continuous Deployment:** erweitert CI. Nach erfolgreichen Tests wird **automatisch in die Zielumgebung eingespielt**. Vorteil: weniger manuelle, fehleranfällige Schritte. *(Ergänzt: Bei Continuous **Delivery** ist die Software auslieferbar, die Freigabe erfolgt aber von Hand.)*
- **Build-Management:** Maven oder Ant automatisieren vom Kompilieren bis zum fertigen Archiv. Kette der Folie: Push → Git → Jenkins → Maven → Tests (JUnit, Selenium).
- **DevOps** = Development + Operations: Silos überwinden, **gemeinsame Verantwortung** für das laufende System. Profil **T-Shape**: Tiefenwissen im eigenen Feld, Breitenwissen im anderen. Nutzen: schnellere Releases und höhere Stabilität.
- **Rollout-Tipps** (Eilebrecht/Starke): eine **Single Source of Truth** für Version und Anleitung · **oft ausrollen** (kleiner Umfang, Routine) · **Roll-Forward vor Rollback**, weil ein Rollback als Scheitern gilt und ein neues Rollout nötig macht.

---

# Anhang

## 17. Glossar

| Begriff | Bedeutung |
|---|---|
| **Akzeptanzkriterium** | story-spezifische, aus Anwendersicht prüfbare Bedingung für „erfüllt“ |
| **ACID** | Atomarität, Konsistenz, Isolation, Dauerhaftigkeit (Transaktionen) |
| **Backlog** | priorisierte Liste aller Anforderungen (DEEP) |
| **Burndown-Chart** | zeigt verbleibende Arbeit über die Iterationen |
| **BCrypt** | langsame Passwort-Hashfunktion mit eingebautem Salt und Cost-Faktor |
| **Big Bang / Step-by-Step** | Einführung an einem Stichtag / in Etappen |
| **CDI** | Contexts and Dependency Injection (Jakarta EE) |
| **DAD** | Disciplined Agile Delivery: Rahmen für angepasstes agiles Vorgehen |
| **DEEP** | Detailed appropriately, Emergent, Estimated, Prioritized |
| **Dependency Injection** | Abhängigkeiten werden von außen eingesetzt (Spring-Container) |
| **DoD** | Definition of Done: übergreifendes „fertig“-Kriterium |
| **CI / Continuous Deployment** | automatisch bauen und testen / zusätzlich automatisch einspielen |
| **CORS / CSRF** | kontrollierte Öffnung der Same-Origin-Policy / untergeschobener Request im Namen des Nutzers |
| **DevOps** | Entwicklung und Betrieb mit gemeinsamer Verantwortung |
| **DTO** | Data Transfer Object (Datenübertragung zwischen Schichten) |
| **GAF / SAF** | Geschäftsanwendungsfall / Systemanwendungsfall (Use Case) |
| **GRASP** | General Responsibility Assignment Software Patterns |
| **JPA** | Jakarta Persistence API (ORM, z. B. Hibernate) |
| **JWT** | signiertes, zustandsloses Token (nicht verschlüsselt) |
| **KeyUser** | Schlüsselanwender, Multiplikator bei Schulungen |
| **Kohäsion / Kopplung** | Zusammenhalt in einer Klasse / Abhängigkeit zwischen Klassen |
| **ORM** | Object-Relational Mapping |
| **orphanRemoval** | löscht ein Kind, sobald es seinen Parent verliert (Komposition) |
| **POJO** | Plain Old Java Object (einfache Klasse, kein Framework-Zwang) |
| **Refactoring** | verhaltenserhaltende Strukturverbesserung |
| **Story Point / Velocity** | relatives Umfangsmaß / erledigte SP pro Iteration |
| **Technischer Durchstich** | vertikaler Schnitt durch alle Schichten mit minimaler Funktion |
| **TDD** | Test Driven Development (Red-Green-Refactor) |
| **User Story** | „Als <Rolle> möchte ich <Funktion>, damit <Nutzen>“ |
| **Verteilungsdiagramm** | UML: Artefakte auf Knoten, verbunden über Protokolle |
| **V-Modell XT** | zuschneidbares Vorgehensmodell (öffentliche Auftraggeber) |

## 18. Kontrollfragen zum Selbsttest

*(Abschnittsverweise in Klammern.)*

**Grundlagen und Vorgehen**
1. Nenne die NATO-Definition von Software Engineering. Wann ist ein Projekt erfolgreich? (1.1, 1.2)
2. Welche drei Zielkategorien gibt es? Unterscheide nominale und kardinale Ziele. (1.5)
3. Nenne die Phasen des Wasserfalls und drei Nachteile. (2.1)
4. Was ist Tailoring beim V-Modell XT, und welche Bausteine sind Pflicht? (2.2)
5. Warum ist das Spiralmodell risikogetrieben und in Reinform unpraktisch? (2.3)
6. Erkläre iterativ vs. inkrementell. Ist iterativ zwingend inkrementell? (2.4)
7. Nenne die vier Werte des agilen Manifests. Warum sind es Prioritäten, keine Verbote? (3.1, 3.2)
8. Auf welchen Begriff spielen P1 und P3 an? Ordne drei Scrum-Termine Prinzipien zu. (3.2)
9. Nenne die drei Säulen von Scrum und die Aufgaben von PO, Scrum Master und Architekturverantwortlichem. (3.3)
10. Welche drei Phasen und welche Vorbereitungsergebnisse hat DAD? (3.4)

**Projektmanagement**
11. Vergleiche Werkvertrag, Time & Material und agilen Festpreis (Risiko, Rechtsgrundlage). Wo liegt der Folienfehler? (4)
12. Beschreibe die Stufen und Schutzmechanismen des agilen Festpreises. (4)
13. Was sind Story Points, und wie läuft Planning Poker ab? Was bedeutet „?“? (5.1)
14. Berechne aus drei Iterationen die Velocity und die Dauer für 150 SP. Warum nur 50–80 % produktiv? (5.2)
15. Berechne „erledigt“ pro Iteration aus einem Burndown. Ist ein Anstieg der Restarbeit schlecht? (5.3)
16. Was ist die DoD? Grenze externe und interne Qualität sowie Akzeptanzkriterien ab. (5.4)
17. Nenne vier Priorisierungskriterien und erkläre DEEP. (6)

**Anforderungen**
18. Erkläre die Hierarchie Geschäftsprozess → GAF → SAF. (7.1)
19. Nenne die User-Story-Schablone und grenze User Story und Use Case ab. (7.2)
20. Nach welchen drei Gesichtspunkten schneidet man große Stories? (7.3)
21. Woran erkennt man eine schlechte Story, und wie verbessert man sie? (7.4)
22. Nenne die vier NFR-Kategorien und fünf Qualitätsmerkmale. (8.1, 8.2)
23. Ordne die MedLogX-Aussagen Qualitätsmerkmalen zu. Was ist Usable Security? (8.3)
24. Wozu dient das Glossar, und welche Spalten hat es? (9)

**Entwurf und Implementierung**
25. Nenne die Schichten der Web-Architektur und ihre Spring-Annotationen. (10)
26. Was ist ein technischer Durchstich? Erkläre Dependency Inversion. (10)
27. Definiere Kohäsion und Kopplung. Nenne vier GRASP-Muster mit Beispiel. (11)
28. Was besagt die Regel von Demeter, und wie behebt man einen Verstoß? (11)
29. Nenne die drei GoF-Kategorien mit je einem Muster. (12.1)
30. Vergleiche Zustand und Strategie in drei Kriterien. (12.2)
31. Beschreibe Aufbau und Vorteil des Kompositums. (12.3)
32. Wann Schablonenmethode statt Strategie? (12.4)
33. Erkläre den TDD-Zyklus und warum der Test zuerst scheitern muss. (13.1)
34. Was prüft ein Test (Vor-/Nachbedingung)? Warum reine Unit-Tests ohne Spring/DB? (13.1, 13.2)
35. Erkläre `@Entity`, `@Id`, `mappedBy` und `cascade`. Was heißt Configuration by Exception? (14.1)
36. Warum kein fachlicher Schlüssel als PK? (14.2)
37. Nenne die vier Entity-Zustände und ACID. (14.3)
38. Unterscheide Java SE, Jakarta EE und Spring Boot. Warum sind EE und Spring Boot keine Gegensätze? (14.4)

**Sicherheit und Deployment**

39. `CascadeType.REMOVE` oder `orphanRemoval`: Was passiert, wenn ein Kind aus der Liste entfernt wird? (14.1)
40. Welche zwei Fehler hat der Passwort-Code von Rau/Schuster? (15.1)
41. Was steht in `$2a$10$…`, und warum braucht man keine Salt-Spalte? (15.1)
42. Unterscheide CORS und CSRF. Wozu dient ein Vite-Proxy? (15.2)
43. Session-Cookie oder JWT? Nenne drei Kriterien. (15.3)
44. Was bedeutet „No-surprise-Software“? (16.1)
45. Warum wählen viele Firmen Step-by-Step, obwohl es länger dauert? (16.2)
46. Nenne die Stufen der Abnahme und die jeweilige Umgebung. (16.3)
47. Woraus besteht ein Verteilungsdiagramm? Skizziere WeserTourist. (16.4)
48. Was passiert bei neuem Webserver und altem Datenbankschema? (16.4)
49. Was bedeutet „Train the Trainer“? Welche Wirkung hat das Abnahmeprotokoll? (16.5)
50. Unterscheide CI und Continuous Deployment. Was ist ein T-Shape-Profil? (16.6)

---

*Viel Erfolg in der Klausur! Zum Üben: [Probeklausur](Probeklausur_SE.md) · [Musterlösung](Probeklausur_SE_Loesung.md).*
