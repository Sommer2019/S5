# KP10 – Abschlussquiz mit Lösungen

**1. µ = 3 (normaler CP): Wie lange dauert ein Slot?**
- ✅ 0,125 ms (1/2³ ms)
- 0,167 ms (falsch: 1/(2·µ), also 2·µ statt 2^µ)
- 0,125 µs (falsch: Präfix, Slots liegen im ms-Bereich)
- 1 ms, der Slot ist immer gleich lang (falsch: fest sind die 14 Symbole, nicht die Dauer)

**2. Längstes starkes Echo 600 m Umweg – welche µ halten es im normalen CP?**
- Nur µ = 0 (falsch: µ = 1 hat 2,34 µs ≥ 2 µs)
- ✅ µ = 0 und µ = 1 (τ = 2 µs; 4,69 und 2,34 µs ≥ 2 µs, 1,17 µs nicht)
- µ = 0, 1 und 2 (falsch: 1,17 µs < 2 µs)
- Alle, weil der CP-Anteil gleich ist (falsch: Für das Echo zählt die absolute Dauer)

**3. 28 GHz, 0,05 ppm, kein Doppler, 120 kHz: ε?**
- ✅ ε ≈ 0,012 (1400 Hz / 120 000 Hz)
- ε ≈ 0,093 (falsch: mit 15 kHz gerechnet)
- ε = 1400 (falsch: Fehler in Hz, nicht durch Δf geteilt)
- ε ≈ 1,2 (falsch: kHz und Hz vermischt, 1400/1200)

**4. 40 MHz, 30 kHz, 106 RB: belegte Rasterbreite?**
- 3,18 MHz (falsch: die 12 Träger pro RB vergessen)
- ✅ 38,16 MHz (106 · 12 · 30 kHz)
- 40 MHz (falsch: Kanalbreite ≠ belegt, der Rest ist Schutzband)
- 38,16 kHz (falsch: Einheit)

**5. 200 000 Informationsbits pro Slot, Slot 0,25 ms: Rate?**
- 8 Mbit/s (falsch: Exponentenfehler um den Faktor 100)
- 80 Mbit/s (falsch: Faktor 10)
- ✅ 800 Mbit/s (8·10⁸ bit/s; Plausibilität ≈ 8 bit/s/Hz bei ca. 100 MHz)
- 800 kbit/s (falsch: Faktor 1000)

**6. 12 Datensymbole von 14 und η = 0,9 „für weitere Aufwände“ – wie rechnen?**
- ✅ Mit 12 Symbolen und η, denn beide stehen für verschiedene Aufwände
- Zusätzlich 12/14 abziehen (falsch: dann wird doppelt abgezogen)
- 14 Symbole und η (falsch: Steuerung und DM-RS fehlen)
- Nur 12 Symbole (falsch: Die Vorgabe η wird ignoriert)

**7. Woher kennt die Basisstation nach Msg1 den Strahl eines neuen Roboters?**
- Der Roboter schreibt die Richtung in Msg3 (falsch: Msg3 enthält die Identität)
- Aus der Zellkennung (falsch: Sie ist für alle Strahlen gleich)
- ✅ Aus der Zugangsgelegenheit der Präambel, die an den gewählten SSB gekoppelt ist
- Aus der CSI-RS-Rückmeldung in Msg1 (falsch: CSI-RS gibt es erst im verbundenen Zustand)

**8. Grundlage für RI, PMI, CQI?**
- DM-RS (falsch: dient zum Demodulieren einer konkreten Übertragung)
- ✅ CSI-RS
- PT-RS (falsch: Phasennachführung)
- PSS (falsch: Synchronisation)

**9. Passt ein SSB (30 kHz, 240 Träger) in einen BWP mit 24 RB bei 30 kHz?**
- ✅ Ja: 8,64 MHz ≥ 7,2 MHz (240 Träger = 20 RB)
- Nein, 24 RB < 240 (falsch: RB mit Trägern verglichen)
- Nein, 0,72 MHz vs. 0,72 kHz (falsch: Einheiten)
- Ja, weil ein BWP immer den ganzen Träger umfasst (falsch: Ein BWP ist ein Teilbereich)

**10. 8 ms ohne Wiederholung, p = 0,2, +1 ms je Wiederholung (beliebig viele): mittlere E2E-Zeit?**
- 8 ms (falsch: Wiederholungen zählen auch im Mittel)
- ✅ 8,25 ms (E[N] = 1,25 → im Mittel 0,25 Wiederholungen · 1 ms)
- 10 ms (falsch: E[N] auf die ganze E2E-Zeit angewendet, 8 · 1,25)
- 9,6 ms (falsch: 8 · 1,2)
