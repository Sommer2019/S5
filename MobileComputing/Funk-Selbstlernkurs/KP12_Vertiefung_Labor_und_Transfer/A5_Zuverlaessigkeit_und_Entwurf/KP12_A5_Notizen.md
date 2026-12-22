### Abschnitt 5 – Folien 303–309: Zuverlässigkeit durch Duplikation und Entwurf einer Funkstrecke

**Q1 (Quiz): Zwei unabhängige Wege, je p = 0,02 – Restfehlerwahrscheinlichkeit?**
→ ✅ **4·10⁻⁴ = 0,04 %** (0,02 · 0,02, nur wegen Unabhängigkeit).
- „0,04 = 4 %“ ist falsch: p₁ + p₂ ist die Wahrscheinlichkeit, dass irgendein Weg ausfällt.
- „2 %“ ist falsch: Das wäre ein Weg ohne Duplikation.
- „4·10⁻⁴ = 4 %“ ist falsch: Umrechnungsfehler, Prozent heißt ×100.

**Q2 (Quiz): Wie Q1, aber gemeinsames Netzteil mit Ausfall 10⁻³ – was dominiert?**
→ ✅ **Das Netzteil.** P(F) ≈ 10⁻³ + 4·10⁻⁴ ≈ 1,4·10⁻³, davon 10⁻³/1,4·10⁻³ ≈ 71 % durch das Netzteil.
- „Produkt bleibt“ ist falsch: Das Netzteil nimmt beide Wege zugleich weg.
- „10⁻³ · 4·10⁻⁴“ ist falsch: Eine gemeinsame Ursache wird addiert, nicht multipliziert.
- „Verdoppelt auf 8·10⁻⁴“ ist falsch: Das hat keinen Bezug zum Modell.

**Q3 (Quiz): Spitzenrate 550 Mbit/s, damit sind 200 Mbit/s zugesagt?**
→ ✅ **Nicht belastbar.** Position (Rand), Lastfall, TDD-Anteil, BLER und Frist fehlen. Es braucht einen Test unter Last am Versorgungsrand.
- „550 > 200, also 2,75-fache Reserve“ ist falsch: Die Spitze gilt für die ganze Zelle mit bester MCS.
- „Noch ×2 Layer“ ist falsch: Die Layer stecken schon in den 550.
- „100 MHz in DE nicht erlaubt“ ist falsch: Am Campus sind 3,7–3,8 GHz = 100 MHz möglich.

**Zwischenfrage/Hinweis: Die Ratenformel war nicht eindeutig zu lesen.**
✏️ *Fehler in meiner Erklärung: Ich hatte „R ≈ N_RB·12·N_sym·Q_m·r·L·η / T_slot → × α × (1/Geräte) × (1 − BLER)“ geschrieben. Das ließ sich so lesen, als stünden α und (1 − BLER) im Nenner.* Eindeutig:

**R_Roboter = [ N_RB · 12 · N_sym · Q_m · r · L · η / T_slot ] · α · (1/n_Geräte) · (1 − BLER)**

Nur T_slot steht im Nenner. α, 1/n und (1 − BLER) sind Faktoren < 1. Plausibilität: Ein Abzug darf das Ergebnis nie über die Spitzenrate heben.

---

**Aufgabe 1: Zuverlässigkeit und Frist**

| Gegeben | Wert |
|---|---|
| Ausfall je Weg | p₁ = p₂ = 0,01, unabhängig |
| Frist | beide Wege können rechtzeitig liefern |
| Zusatz (c) | gemeinsame Stromversorgung, Ausfall 10⁻³ |

**Modellwahl – deine Antwort:** „Zwei unabhängige Wege. Es braucht auch doppelt so viel Funkressourcen (+ Hardware).“ ✅ Steht als erster Satz, und der Preis ist gleich mit genannt.
➕ Präziser: „Ich nehme die beiden Wege als unabhängig an. Deshalb darf ich die Ausfallwahrscheinlichkeiten multiplizieren.“

**(a) Restfehler und Erfolg – deine Rechnung:**
- P(F) = 0,01² = 0,01 · 0,01 = **10⁻⁴ = 0,01 %** ✅
- Erfolg = 100 % − 0,01 % = **99,99 %** ✅

**(b) Warum Unabhängigkeit? – deine Antwort:** Man darf die Wahrscheinlichkeiten nur multiplizieren, wenn die Wege unabhängig sind; sonst wird die Ausfallwahrscheinlichkeit höher. Beispiele im Campusnetz: gemeinsamer Stromnetzanschluss, gemeinsame Anbindung an das Kernnetz, das gemeinsame Medium „Luft“ (derselbe Störer trifft beide Zellen). ✅
➕ Genauer: Höher wird sie, wenn die Ausfälle gemeinsam auftreten (positiv korreliert). Das ist im Campusnetz der typische Fall.

**(c) Gemeinsame Stromversorgung – deine Rechnung:**
- p = 10⁻³ + 10⁻⁴ = **1,1·10⁻³** ✅
- 10⁻³ > 10⁻⁴ (10×) → die Stromversorgung dominiert ✅
- ➕ Genau: P(F) = p_g + (1 − p_g)·p₁·p₂ = 10⁻³ + 0,999·10⁻⁴ ≈ 1,1·10⁻³; Anteil des Netzteils 10⁻³/1,1·10⁻³ ≈ 91 %.
- ➕ Statt Faktor 100 (10⁻² → 10⁻⁴) bringt die Duplikation nur noch 10⁻²/1,1·10⁻³ ≈ Faktor 9.

**(d) Nachweis von 10⁻⁴ – deine Rechnung:**
- N ≈ 3/p = 3/10⁻⁴ = 3·10⁴ = **30 000 Versuche** ✅
- ➕ Das gilt nur ohne einen einzigen Fehler und bei unabhängigen Versuchen.

**(e) Grenzen:** ✏️ *Ergänzt (fehlte):*
- Beide Wege müssen die Frist **auch unter Last** schaffen; die doppelte Funklast kann selbst Verzögerung erzeugen.
- p = 0,01 je Weg ist eine Annahme und muss selbst gemessen werden.

---

**Aufgabe 2: Entwurf einer Funkstrecke**

| Gegeben | Wert |
|---|---|
| Träger | 100 MHz, 30 kHz → 273 RB, Slot 0,5 ms |
| Forderung | 200 Mbit/s, Latenzgrenze offen |
| Annahmen | 12 Datensymbole, η = 0,9, α = 0,7, BLER 10 %, ein aktives Gerät |
| Mitte / Rand | 64-QAM r = 0,65, 2 Layer / QPSK r = 0,44, 1 Layer |

**Modellwahl:** Deine Antwort: „Wir setzen die Annahmen (alle aus der Aufgabe) fest auf konstante Werte“, dazu die Formeln:
R ≈ N_RB·12·N_sym·Q_m·r·L·η / T_slot → × Zeitanteil α × (1/Geräte) × (1 − BLER); Latenz T_E2E = T_Warten + T_Funk + T_Verarbeitung + T_Transport + T_App (+ HARQ ≈ (E[N] − 1)·T_Wdh); Summenlatenz nur ohne Überlappung der Anteile.
✏️ *Ergänzt:* „Ich schätze die Rate mit dem Ressourcenmodell (Spitze × Zeitanteil × Lastanteil × (1 − BLER)) für zwei Positionen, Mitte und Rand. Die Latenz schätze ich als Summe der Wegstücke ohne Überlappung.“

**(a) Was fehlt, wie prüfe ich es? – deine Tabelle mit Ergänzungen**

| Bereich | Was fehlt / was lege ich fest | Wie prüfe ich es |
|---|---|---|
| Dienst | konkrete Frist in ms ✅; ✏️ *ergänzt:* zulässige Ausfallrate, Messintervall der Rate, Lastfall | E2E unter Last per Ping ✅; ➕ besser die **Einweg-Latenz der echten Befehle** (Zeitstempel) pro QoS-Flow als Perzentil (z. B. 99,99 %); ein Ping misst nur die Rundreise mit Testpaketen |
| Physik | belastbare Empfangsqualität (SNR, SINR, BLER), Empfängerspezifikation ✅; ➕ mögliche Layerzahl (Gerätefähigkeit) | an verschiedenen Punkten der Zelle Messwerte lesen (auch unter Last) ✅; ➕ Messkarte RSRP/SINR, besonders am Rand |
| Ressourcen | Modulation und Code-Rate (belastbar), TDD ✅; ➕ normative Blockgröße statt Überschlag | „an der BS schauen, was läuft“ ✅; ➕ konkret: gNB-Statistik pro Gerät (zugeteilte RB, MCS, Rang, BLER) |
| Dienstbudget und Prüfung | Wiederholungen (HARQ) und Protokolle, Transport, Kern, Anwendung, begründete Reserven ✅ | Test unter Last am Rand, Rate und Frist gleichzeitig ✅ |

**(b) Rate Mitte und Rand – dein Rechenweg**
- Erster Versuch (wegen meiner mehrdeutigen Formel, siehe Hinweis oben):
  - R_M = (273·12·12·log₂(64)·0,65·2·0,9) / (0,5 ms · 0,7 · (1 − 0,1)) ≈ 876 Mbit/s
  - R_R = (273·12·12·log₂(4)·0,44·1·0,9) / (0,5 ms · 0,7 · (1 − 0,1)) ≈ 99 Mbit/s
  - ✏️ *Hier standen α und (1 − BLER) im Nenner. Ursache war meine Schreibweise, nicht dein Fehler. Plausibilität: 876 Mbit/s liegt über der Spitzenrate von 552 Mbit/s, das ist unmöglich.*
- Korrigiert (deine Rechnung):
  - **Mitte:** R_M = ((273·12·12·log₂(64)·0,65·2·0,9) / 0,5 ms) · 0,7 · (1 − 0,1)
    - Zwischenschritte: 273·12·12 = 39 312 RE; log₂(64) = 6; 39 312 · 6 · 0,65 · 2 · 0,9 ≈ 275 970 bit pro Slot; / 0,5 ms ≈ 552 Mbit/s; · 0,7 · 0,9 = · 0,63
    - **R_M ≈ 348 Mbit/s > 200 Mbit/s → erfüllt** ✅
  - **Rand:** R_R = ((273·12·12·log₂(4)·0,44·1·0,9) / 0,5 ms) · 0,7 · (1 − 0,1)
    - Zwischenschritte: log₂(4) = 2; 39 312 · 2 · 0,44 · 1 · 0,9 ≈ 31 135 bit pro Slot; / 0,5 ms ≈ 62 Mbit/s; · 0,63
    - **R_R ≈ 39 Mbit/s < 200 Mbit/s → nicht erfüllt** ✅
- ➕ Deutung: In der Mitte bleiben 348/200 − 1 ≈ 74 % Reserve, aber nur für ein aktives Gerät. Am Rand erreicht man nur 39/200 ≈ 20 % der Forderung. Die Zusage gilt also nur ortsabhängig. Abhilfe: eine zweite Funkeinheit für den Randbereich, oder die Zusage einschränken („200 Mbit/s im Bereich bis … m“).

**(c) Budgetieren und prüfen**
Deine Antwort: Latenz T_E2E = T_Warten + T_Funk + T_Verarbeitung + T_Transport + T_App (+ HARQ ≈ (E[N] − 1)·T_Wdh); E2E muss unter Last an unterschiedlich weit entfernten Punkten in der Zelle getestet werden. ✅ Du hattest „Frage unklar“ vermerkt.
*Die Frage war von mir unklar gestellt, deshalb folgt hier eine Musterlösung, keine Korrektur:*
- **Ratenbudget:** Spitze → × Zeitanteil → ÷ aktive Geräte → × (1 − BLER) → normative Blockgröße. Ergebnis mit Forderung plus Reserve vergleichen, für die **schlechteste** Position.
- **Latenzbudget:** Jedem Summanden einen Wert geben und mit der Frist vergleichen. Zum Beispiel Warten ≤ 1 Slot (0,5 ms), Funk ≈ 0,5 ms, HARQ (E[N] − 1)·T_Wdh, Transport, 5G-Kern/UPF, Anwendung.
- **Test unter Last:** alle geplanten Geräte gleichzeitig mit echtem Verkehr (Kameras + Befehle), Testroboter am Rand. Rate (im festgelegten Messintervall) und Einweg-Latenz gleichzeitig messen, Perzentil statt Mittelwert, genug Stichproben (für 10⁻⁴ ≥ 30 000 Befehle).

**(d) Grenzen:** ✏️ *Ergänzt (fehlte):*
- Die Raten gelten nur für die zwei angenommenen Positionen und ein einziges aktives Gerät; mit mehr Geräten teilt sich die Rate.
- Die Zuordnung SINR → MCS ist vereinfacht.
- Die Latenzsumme gilt nur ohne Überlappung der Anteile.

---

**Formelkarten (Kurzform)**

| Formel | Wann | Einheiten | Falle |
|---|---|---|---|
| Ausfall F = F₁ ∩ F₂; nur unabhängig: P(F) = p₁·p₂; Erfolg 1 − P(F); mit gemeinsamer Ursache P(F) ≈ p_g + p₁·p₂ | Duplikation, Redundanz | Wahrscheinlichkeiten 0…1; 10⁻⁴ = 0,01 % | addiert statt multipliziert; Unabhängigkeit stillschweigend angenommen; gemeinsame Ursache multipliziert statt addiert; doppelte Last vergessen |
| N ≈ 3/p | Nachweis einer kleinen Ausfallrate | Versuche ohne Fehler, 95 % | gilt nur fehlerfrei und unabhängig |
| R_Roboter = [N_RB·12·N_sym·Q_m·r·L·η / T_slot] · α · (1/n) · (1 − BLER) | Rate für ein Gerät an einer Position | T_slot = 0,5 ms bei 30 kHz; Faktoren < 1 | Faktoren in den Nenner gesetzt; Spitze als Zusage genommen; Overhead doppelt |
| T_E2E = T_Warten + T_Funk + T_Verarb. + T_Transport + T_App (+ (E[N] − 1)·T_Wdh) | Latenzbudget gegen die Frist | ms | nur den Funkanteil gezählt; ohne Frist keine Zusage; Ping (Rundreise) ≠ Einweg-Latenz |
