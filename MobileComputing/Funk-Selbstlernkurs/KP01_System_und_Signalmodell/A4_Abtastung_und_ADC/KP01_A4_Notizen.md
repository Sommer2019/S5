### Abschnitt 4 – Folien 21–22: Abtastung und realer ADC

**F1: Ein reelles Signal enthält Frequenzen bis 10 MHz. Reicht eine Abtastrate von 15 Mio. Samples/s?**
→ ✅ Nein. Bedingung f_s > 2B = 2 · 10 MHz → **f_s > 20 MS/s**; 15 MS/s sind zu wenig.
- ➕ *Was sonst passiert (fehlte):* **Aliasing**. Anteile oberhalb f_s/2 = 7,5 MHz erscheinen als falsche, langsamere Schwingung, z. B. 10 MHz → scheinbar 15 − 10 = **5 MHz** (rückwärts drehendes Autorad). Nachträglich **nicht korrigierbar** → **Anti-Aliasing-Filter vor dem ADC**.

**F2: Idealer 10-Bit-ADC: Welche SQNR liefert die Formel? Warum ist der echte Wert niedriger?**
→ SQNR ≈ 6,02 · 10 + 1,76 = **61,96 dB ≈ 62 dB** ✏️ *Korrektur: Einheit dB, nicht dBm. SQNR ist ein Verhältnis.*
→ ✅ Gründe:
- **Eigenrauschen** und weitere Fehler des realen Wandlers (nicht ideal),
- **nicht voll ausgesteuert** („Auslastung“): Reserve oben, oder ein schwaches Signal neben einem starken nutzt nur einen Teil des Messbereichs; jedes dB unter Vollaussteuerung fehlt direkt an SQNR,
- **ungenauer Takt**: schwankende Messzeitpunkte wirken wie Rauschen.
- ➕ Die Formel ist eine **Obergrenze**; ein realer 12-Bit-ADC verhält sich oft wie ein idealer mit 10–11 Bit.

**F3: „Unser LTE-Signal hat 20 MHz, also tasten wir mit 20 MHz ab und nutzen 20 MHz für Daten.“ Was ist durcheinander?**
→ ✅ **Kanalbandbreite** (20 MHz) ≠ **belegte Bandbreite** (≈ 18 MHz, Abstand zu den Nachbarn). Von der Datenrate kommt nur ein Teil als Nutzdaten an (Code-Rate/Redundanz, Protokolle).
→ ✏️ *Korrektur (fehlte): die* **Abtastrate** *ist eine eigene Größe: Messwerte pro Sekunde, keine Breite im Spektrum.* Sie wird mit Abstand über dem Minimum gewählt, damit das Filter Platz hat: LTE 20 MHz → **30,72 MS/s** (= N / T_u = 2048 · 15 kHz).
- Richtig wäre: Kanal 20 MHz, belegt ≈ 18 MHz, abgetastet mit 30,72 MS/s, davon nur ein Teil Nutzdatenrate.

**Zwischenfrage: Welche Bits sind in der SQNR-Formel gemeint?**
→ Die **Auflösungs-Bits des ADC**: mit wie vielen Binärstellen jeder Messwert aufgeschrieben wird (Messgenauigkeit), nicht die Nutzdaten-Bits (Bits → Symbole → Welle).
- b Bit → **2ᵇ Stufen** (3 Bit = 8, 12 Bit = 4096); jedes Bit verdoppelt die Stufen, ≈ +6 dB.
- Bild Lineal: Länge = Messbereich, Striche = Bits.
- LTE 20 MHz: 30,72·10⁶ Samples/s · 2 (I und Q) · 12 Bit ≈ **737 Mbit/s Messdaten**, Nutzdaten nur ≈ 100 Mbit/s.

#### Formelkarten (Kurzform)
| Formel | Wann | Einheiten | Falle / Grenze |
|---|---|---|---|
| f_s > 2B | Mindest-Abtastrate für reelles, tiefpassbegrenztes Signal | B in Hz → f_s in Samples/s | B verdoppeln, nicht halbieren; sonst Aliasing (nicht korrigierbar); komplexes Basisband: ≈ B komplexe Samples/s |
| f_s = N / T_u | Abtastrate aus OFDM-Raster | N Samples pro Nutzsymbol, T_u in s (T_u = 1/Δf) | LTE: 2048 / 66,7 µs = 30,72 MS/s; Abtastrate ≠ Kanalbandbreite ≠ belegte Bandbreite |
| SQNR_dB ≈ 6,02·b + 1,76 | Rundungsrauschen bzw. Dynamikbereich des ADC | b = ADC-Bits → dB | dB, nicht dBm; nur voll ausgesteuerter Sinus am idealen Wandler → Obergrenze |
