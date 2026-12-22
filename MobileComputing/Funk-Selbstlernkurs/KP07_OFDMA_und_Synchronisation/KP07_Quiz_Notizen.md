# KP07 – Abschlussquiz OFDMA und Synchronisation

**1. Δf = 30 kHz, einem Gerät werden 5 Ressourcenblöcke zugewiesen. Welche Bandbreite belegt es?**
- ✅ 1,8 MHz
- 360 kHz (nur ein einziger Block gerechnet)
- 150 kHz (Faktor 12 Unterträger pro Block vergessen: 5 · 30 kHz)
- 18 MHz (Präfix-Fehler: 1800 kHz = 1,8 MHz, nicht 18 MHz)

**2. 6 RB, 10 Datensymbole, 64-QAM, Code-Rate ½, 1 Layer, Rasterdauer 0,5 ms. Datenrate (idealisiert)?**
- ✅ 4,32 Mbit/s (72 Unterträger · 10 = 720 RE · 6 bit · ½ = 2160 bit / 0,5·10⁻³ s)
- 8,64 Mbit/s (Code-Rate vergessen)
- 46,1 Mbit/s (M = 64 statt log₂M = 6 eingesetzt)
- 4,32 kbit/s (ms nicht in s umgerechnet)

**3. Der Roboter steht fast still in einer großen Halle mit weit entfernten Regalwänden (lange Echos). Wo braucht er dichtere Piloten?**
- ✅ In Frequenzrichtung – lange Echos machen den Kanal frequenzselektiv, die Bewegung ist gering
- In Zeitrichtung (Echos und Bewegung verwechselt: Bewegung → Zeit)
- In beiden Richtungen gleich dicht (unnötiger Overhead in Zeitrichtung)
- Gar keine, weil er steht (der Kanal ist trotzdem unbekannt und frequenzabhängig)

**4. Pilot X = 1, empfangen Y = 0,5j. Was ist Ĥ?**
- ✅ Betrag 0,5 (−6 dB), Phase +90°
- Betrag 0,5 (−3 dB), Phase +90° (Amplitude mit 10·lg statt 20·lg umgerechnet)
- Betrag 0,25 (−6 dB), Phase 0° (Betrag quadriert und Phase vergessen)
- Betrag 0,5 (−6 dB), Phase −90° (Vorzeichen des Winkels falsch: +j liegt bei +90°)

**5. Eine Kamera steht 1,2 km vom Mast entfernt. Welchen Timing Advance braucht sie?**
- ✅ 8 µs (2 · 1200 m / 3·10⁸ m/s)
- 4 µs (nur einfache Laufzeit d/c)
- 8 ms (Präfix-Fehler)
- 0,8 µs (Zehnerpotenz falsch)

**6. Oszillatorfehler 0,2 ppm bei 3,5 GHz, Gerät steht, Δf = 15 kHz. Wie groß ist ε?**
- ✅ ≈ 0,047 (700 Hz / 15 000 Hz)
- ≈ 46,7 (Hz durch kHz geteilt: 700 / 15)
- ≈ 0,47 (ppm als 10⁻⁵ statt 10⁻⁶ gerechnet)
- ≈ 0,023 (mit 30 kHz statt 15 kHz gerechnet)

**7. Nach der Korrektur der gemeinsamen Drehung mit Piloten bleibt bei einem kleinen Frequenzversatz noch ein Fehler übrig. Welcher?**
- ✅ Übersprechen zwischen den Unterträgern (ICI), weil die Orthogonalität verletzt bleibt
- Keiner – Piloten korrigieren den Frequenzversatz vollständig (die ICI bleibt)
- Intersymbolinterferenz, weil das CP zu kurz ist (das ist ein Zeitproblem, kein Frequenzproblem)
- Eine Bin-Verschiebung auf den Nachbarträger (nur beim ganzzahligen Anteil von ε)

**8. 32 Träger gleicher Amplitude stehen alle in Phase. PAPR?**
- ✅ 32 → ≈ 15 dB (10·lg 32)
- ≈ 30 dB (Leistungsverhältnis mit 20·lg gerechnet)
- ≈ 5,7 dB (√32 als dB-Wert gelesen – das ist der Crest-Faktor als Faktor)
- 32 dB (linearen Wert als dB übernommen)

**9. OFDM braucht 10 dB Backoff, DFT-spread OFDM nur 4 dB. Um welchen Faktor ist der Wirkungsgrad mit DFT-s besser (Lehrmodell η ∝ 10^(−Backoff/20))?**
- ✅ ≈ 2 (10^(6/20))
- ≈ 4 (mit /10 statt /20 gerechnet)
- 6 (dB-Differenz als Faktor gelesen)
- ≈ 0,5 (Richtung vertauscht: DFT-s ist besser, nicht schlechter)

**10. A erreicht [5, 1], B erreicht [3, 4] Mbit/s auf Block 1/2, jeder Block an höchstens einen Nutzer. B muss mindestens 6 Mbit/s erhalten. Was stimmt?**
- ✅ Ohne Nebenbedingung AB = 9 Mbit/s; mit R_B ≥ 6 ist nur BB = 7 Mbit/s zulässig → Preis 2 Mbit/s
- AB = 9 Mbit/s erfüllt die Mindestrate, also kostet sie nichts (B bekäme nur 4 Mbit/s – Zulässigkeit nicht geprüft)
- BB = 7 Mbit/s ist auch ohne Nebenbedingung optimal (AB = 9 ist größer)
- AA = 6 Mbit/s, weil A den besten Einzelwert hat (B bekäme 0 – verletzt die Bedingung, und die Summe ist kleiner)
