### Abschnitt 5 – Folien 174–178: Scheduler – Summe oder Fairness?

**Kernidee:** Der Scheduler in der Basisstation verteilt in jedem Zeitschritt knappe Ressourcenblöcke zwischen drei widersprüchlichen Zielen: Durchsatz (Summenrate), Fairness und Dienstanforderungen (z. B. Mindestrate).
- **Max-Rate:** jeder Block an das Gerät mit der aktuell höchsten Rate → maximale Summe, schwache Geräte verhungern.
- **Round Robin:** reihum → gleichmäßige Gelegenheiten, gute Kanalmomente bleiben ungenutzt, kleinere Summe.
- **Proportional Fair:** M_u(t) = R_u(t) / R̄_u(t) → jedes Gerät bekommt seine relativ guten Momente; Kompromiss.
- **Mindestrate** = Nebenbedingung; sie kann das Optimum bewusst verschieben.

**F1: PF, ein Block: Sensor R = 1,2 / R̄ = 0,6 Mbit/s, Roboter R = 4 / R̄ = 5 Mbit/s – wer bekommt den Block?**
✅ Der Sensor: M = 1,2/0,6 = 2 > 4/5 = 0,8.
- Falle „Roboter, weil 4 > 1,2“: Das ist Max-Rate, nicht PF.
- Falle „abwechselnd“: Das ist Round Robin.
- Falle „Differenzen vergleichen“: PF nutzt das Verhältnis, nicht die Differenz (und −1 < 0,6).

**F2: Max-Rate vs. Round Robin am Campus?**
✅ Max-Rate liefert die höchste Summenrate, kann ferne Geräte verhungern lassen; Round Robin verteilt Gelegenheiten gleichmäßig, nutzt gute Kanalmomente aber nicht gezielt.
- Falle „Round Robin liefert die höchste Summe“: Es ignoriert den Kanal → kleinere Summe.
- Falle „Max-Rate ist automatisch fair“: Ein Gerät mit dauerhaft schlechterem Mittel gewinnt fast nie.
- Falle „beide gleich, nur Steueraufwand verschieden“: Wirkung auf Summe und Fairness ist grundverschieden.

**F3: Wann kostet eine Mindestrate Summenrate?**
✅ Nur wenn die Zuweisung mit maximaler Summenrate die Mindestrate verletzt; dann muss eine schlechtere zulässige Zuweisung gewählt werden.
- Falle „immer“: Bindet die Nebenbedingung nicht, kostet sie nichts.
- Falle „nie“: Bindet sie, kostet sie die Differenz zum Summen-Optimum.
- Falle „nur bei Round Robin“: unabhängig vom Scheduler-Typ.

**Aufgabe (Folien 175–178): OFDMA-Zuweisung als Optimierungsaufgabe**
A erreicht [6, 2] Mbit/s, B erreicht [4, 5] Mbit/s auf Block 1 / Block 2; jeder Block höchstens an einen Nutzer.

- **Modellwahl:** Binäre Zuweisungsaufgabe: Summenrate maximieren unter der Nebenbedingung „jeder Block an höchstens einen Nutzer“ (x ∈ {0, 1}); im zweiten Teil zusätzlich R_A ≥ 8 Mbit/s. Raten bekannt und über den Block konstant.
  ✏️ *Korrektur: nicht „keine Nebenbedingung“ – „jeder Block höchstens einem Nutzer“ ist bereits eine; im ersten Teil fehlt nur die Mindestrate.*
  ➕ Jeder Block wird vergeben, weil alle Raten positiv sind (jede Vergabe erhöht die Summe).
- **Alle Zuweisungen** (1. Buchstabe = Block 1, 2. = Block 2; U^B = 2² = 4):
  - R(AA) = 6 + 2 = 8 Mbit/s
  - R(AB) = 6 + 5 = **11 Mbit/s**
  - R(BA) = 4 + 2 = 6 Mbit/s
  - R(BB) = 4 + 5 = 9 Mbit/s
- **Max. Summenrate:** Block 1 → A (6 > 4), Block 2 → B (5 > 2) → **AB = 11 Mbit/s**.
  ➕ Pro Block den besten Nutzer zu wählen ist hier exakt optimal, weil die Blöcke unabhängig zur Summe beitragen (ohne koppelnde Nebenbedingung).
- **Mit R_A ≥ 8 Mbit/s:** Mit nur einem Block erreicht A höchstens 6 oder 2 Mbit/s → nur **AA** ist zulässig → **8 Mbit/s**.
  ✏️ *Präzisierung: nicht „Block 2 an A, weil die Bedingung noch nicht erfüllt ist“ (schrittweise/gierig), sondern Zulässigkeit aller Zuweisungen prüfen – bei größeren Aufgaben kann schrittweises Vorgehen mit Nebenbedingung danebenliegen.*
- **Preis der Nebenbedingung:** 11 − 8 = **3 Mbit/s** weniger Summenrate.
  ➕ Folgerung: Maximale Summenrate und Erfüllung individueller Dienstanforderungen sind unterschiedliche Optimierungsziele; eine Nebenbedingung kann das Optimum bewusst verändern.
- **Gültigkeitsgrenzen:**
  - Raten nur geschätzt, keine zuverlässigen Werte ✅ ➕ aus CQI-Meldungen (quantisiert, verzögert); der Kanal ändert sich bis zur Übertragung → Blockfehler/HARQ möglich.
  - Nicht jede Möglichkeit testbar; bei vielen Geräten und Blöcken dauert das zu lange → Optimum nicht garantiert ✅ ➕ 3 Nutzer, 10 Blöcke: 3¹⁰ = 59 049 Zuweisungen, jede Millisekunde → Heuristiken wie PF pro Block.
  - ➕ Nur ein Zeitschritt: Steueraufwand, Latenz, HARQ und Fairness über die Zeit (R̄) sind nicht enthalten.

**Formelkarten (Kurzform)**

| Formel | Wann | Einheiten | Falle |
|---|---|---|---|
| M_u(t) = R_u(t) / R̄_u(t) (Proportional Fair) | Wer bekommt den Block bei PF? | R, R̄ in Mbit/s → M ohne Einheit | R̄ = bisher erhaltene Rate, nicht mittlerer Kanal; Verhältnis, keine Differenz; Max-Rate = nur Zähler, RR = keins; keine Mindestrate garantiert |
| max Σ_u Σ_b r_{u,b}·x_{u,b} mit Σ_u x_{u,b} ≤ 1, x ∈ {0,1}, opt. Σ_b r_{u,b}·x_{u,b} ≥ R_min,u | Beste Zuweisung, Preis einer Dienstanforderung | r in Mbit/s, x ohne Einheit; U^B Möglichkeiten | Nebenbedingung ausdrücklich prüfen (Zulässigkeit!); kostet nur, wenn sie bindet; Raten in Wirklichkeit geschätzt; Durchprobieren explodiert |
