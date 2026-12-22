### Abschnitt 5 – Folien 335–338, 340: eine 6G-Behauptung prüfen und offene Herausforderungen

*Wie vereinbart ohne Rechenaufgabe; Check nur als Quiz. Im Abschnitt gab es keine Zwischenfragen. Die Aufgabe von den Folien steht unten als Musterlösung, sie stammt nicht von dir.*

**F1: Ein Anbieter sagt: „6G liefert 1 Tbit/s, 0,1 ms und perfekte Abdeckung zugleich.“ Was ist der erste sinnvolle Schritt?**
- ✅ Die Behauptung in Datenrate, Latenz und Abdeckung zerlegen und für jede Größe Bezug und Evidenz verlangen.
- ✗ „Gesamturteil: klingt übertrieben, also ablehnen“: Pauschale Skepsis ist genauso unwissenschaftlich wie pauschaler Optimismus (Folie 338).
- ✗ „3GPP-Mitgliedschaft prüfen“: Das sagt nichts über den Nachweis.
- ✗ „Den höchsten Wert nachmessen, die anderen folgen“: Die drei Werte sind unabhängig und können sich sogar gegenseitig ausschließen.

**F2: Der Anbieter belegt die drei Werte mit drei verschiedenen Versuchen. Was folgt für „zugleich“?**
- ✅ „Zugleich“ ist nicht belegt. Die Werte können sich gegenseitig ausschließen (viel Bandbreite → hohe Frequenz → kleine Reichweite). Nötig ist ein gemeinsamer Versuch unter denselben Bedingungen (Folie 337, Schritt 5).
- ✗ „Belegt, weil jeder Wert einzeln gemessen wurde“: Rekordwerte sind nicht kombinierbar (Folie 313).
- ✗ „Belegt, wenn die Versuche im selben Jahr waren“: Gleiches Jahr heißt nicht gleiche Bedingungen.
- ✗ „Nur der Bestwert zählt“: Für den Campus zählt, was gleichzeitig erreicht wird.

**F3: Wie ersetzt man „perfekte Abdeckung“ durch eine messbare Forderung?**
- ✅ Zum Beispiel „Auf ≥ 99 % der Hallen- und Außenfläche mindestens 50 Mbit/s Uplink bei Volllast, gemessen über eine Woche“. Dazu gehören Gebiet, Mindestrate, Erfolgswahrscheinlichkeit und Bedingungen (Last, Zeitraum).
- ✗ „100 % überall, immer“: Das bleibt eine Absolutaussage und ist nicht messbar.
- ✗ „RSRP > −100 dBm an einem Messpunkt“: Ein Punkt ist nicht die Fläche, und RSRP ist keine Rate (KP9).
- ✗ „So viele Zellen wie möglich“: Das ist eine Maßnahme, keine Forderung.

**F4: Welche Bandbreite bräuchte man für 1 Tbit/s bei η = 10 bit/s/Hz (alle Layer)?**
- ✅ 100 GHz:
  B = R/η = 10¹² bit/s / (10 bit/s/Hz) = 10¹¹ Hz = 100 GHz
  So viel Spektrum gibt es nur im Sub-THz-Bereich, wo die Abdeckung schwer ist.
- ✗ 10 GHz: Exponentenfehler.
- ✗ 1 THz: η vergessen.
- ✗ 100 MHz: Das ist das heutige Campusband.

**F5: „Unsere KI spart 30 % Energie im Funknetz.“ Was brauchst du, um das wissenschaftlich zu prüfen?**
- ✅ Eine prüfbare Hypothese (Energie pro erfolgreichem Nutzbit unter genanntem Lastprofil) und eine faire Vergleichsbasis: gleiche Halle, gleiche Last, gut eingestelltes Verfahren ohne KI, reproduzierbar dokumentiert (Folie 340).
- ✗ „Demo mit dem besten Ergebnis“: Ein Bestwert ist kein Nachweis.
- ✗ „Vergleich mit einem Netz ohne Schlafzustände“: Eine schwache Vergleichsbasis bläht den Gewinn künstlich auf.
- ✗ „Parameterzahl des Modells“: Die Modellgröße sagt nichts über den Nutzen.

➕ *Quiz-Ergebnisse sehe ich nicht. Wenn eine Frage unklar war, ergänze ich das hier.*

---

**Beispiel von den Folien – Musterlösung „6G-Behauptung bewerten“ (335–338)**
- **Modellwahl:** Gefragt ist keine physikalische Formel, sondern ein Bewertungsschema mit drei getrennt prüfbaren Größen.
- **Rechenweg (7 Schritte):**
  1. Zerlegen: Datenrate, Latenz, Abdeckung.
  2. Bezugsrahmen je Größe: pro Nutzer oder System? Einweg oder Rundlauf (nur Funk oder Ende zu Ende)? Welches Gebiet? Welche Erfolgswahrscheinlichkeit?
  3. Evidenz einordnen: Forschungsziel – normativer Rahmen – Laborresultat – tatsächlich verfügbare Fähigkeit.
  4. Messbedingungen verlangen: Bandbreite, Leistung, Antennen, Entfernung, Mobilität, Last, Hardware.
  5. Gleichzeitigkeit prüfen: alle Werte im selben Versuch und unter denselben Bedingungen?
  6. „Perfekte Abdeckung“ zurückweisen und durch eine messbare Versorgungsforderung ersetzen.
  7. Fehlende Nachweise nennen und einen reproduzierbaren Vergleich entwerfen, statt nur optimistisch oder skeptisch zu urteilen.
- **Ergänzend: Plausibilität**
  - 1 Tbit/s bei 10 bit/s/Hz → 100 GHz Bandbreite → nur im Sub-THz-Bereich.
  - In 0,1 ms kommt Licht 30 km weit.
  - Bei µ = 3 dauert ein Slot 0,125 ms, also mehr als das ganze Ziel.
  - Folge: Die Rekordwerte ziehen in verschiedene Richtungen.
- **Gültigkeitsgrenze:** Das Ergebnis ist keine Ja/Nein-Antwort. Es ist eine Liste fehlender Nachweise und ein Versuchsplan. Die Plausibilitätsrechnung ersetzt keine Messung.

---

**Formelkarte in Kurzform – Plausibilitätsrechnung**

| Formel | Wann | Einheiten | Falle / Grenze |
|---|---|---|---|
| B_nötig = R/η | Welche Bandbreite braucht eine versprochene Rate? | R in bit/s, η in bit/s/Hz (alle Layer) → Hz | Exponenten (Tera = 10¹², Giga = 10⁹); η ohne Layer oder Code-Rate doppelt |
| T_Ausbreitung = d/c | Wie weit darf der Server höchstens weg sein? | d in m, c = 3·10⁸ m/s → s | Einweg vs. Rundlauf; 0,1 ms ≙ 30 km einfach |
| T_Slot = 1 ms/2^µ | Passt die Rahmenstruktur ins Latenzziel? | µ ohne Einheit → ms | Warten, Verarbeitung und Wiederholungen kommen dazu (Latenzbudget KP10/11) |
| Grenze | | | zeigt nur, ob die Werte zusammenpassen *können*; kein Nachweis |

**Begriffskarte in Kurzform – offene Herausforderungen (Folie 340)**

| Feld | Offene Fragen | Bezug im Kapitel |
|---|---|---|
| Hohe Frequenzen | Verluste, Phasenrauschen, effiziente Hardware | A4 Sub-THz |
| Verteilte Kooperation | Kanalwissen, Synchronisation, Skalierung | A4 Cell-free |
| KI und Sensing | Robustheit (Verteilungswechsel), reproduzierbare Daten, Datenschutz | A3 ISAC, A4 KI |
| Nachweisbarer Systemgewinn | Energie, Kosten, Zuverlässigkeit | A2 Energie pro Nutzbit |

**Regel:** Jede Verbesserung braucht eine prüfbare Hypothese und eine faire Vergleichsbasis: gleiche Halle, gleiche Last, gleiche Messgrößen, und das alte Verfahren gut eingestellt.
