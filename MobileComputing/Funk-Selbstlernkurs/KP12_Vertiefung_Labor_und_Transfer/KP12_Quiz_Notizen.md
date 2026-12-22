# KP12 – Abschlussquiz: Fragen mit allen Antworten

**1. Kleiner Zweig, N_info = 300 bit (Raster 2³ = 8 bit). Tabellenausschnitt: … 272, 288, 304, 320 … Welche TBS?**
- a) 296 bit (Das ist N′_info = 8·⌊300/8⌋, noch nicht die TBS.)
- b) 288 bit (Nach unten gewählt; gefordert ist der kleinste Wert ≥ N′.)
- c) ✅ 304 bit
- d) 312 bit (N′ + 16 bit CRC; der CRC gehört nicht in die TBS.)

**2. 16-QAM mit E[|s|²] = 1, SNR = 9 dB (linear ≈ 7,94). Standardabweichung des Rauschens pro Achse?**
- a) ≈ 0,126 (Das ist N₀, die gesamte Varianz.)
- b) ≈ 0,355 (√N₀, die Halbierung pro Achse fehlt.)
- c) ✅ ≈ 0,251 (√(N₀/2))
- d) ≈ 0,063 (Varianz pro Achse, nicht σ.)

**3. 0 Symbolfehler in 60 000 unabhängigen Symbolen. Was darfst du sagen?**
- a) Die Fehlerrate ist 0. (Null Fehler beweisen keine Fehlerfreiheit.)
- b) < 1,7·10⁻⁵ mit 95 % (Das ist 1/N, zu optimistisch.)
- c) ✅ < 5·10⁻⁵ mit 95 % (3/N)
- d) < 5·10⁻⁴ mit 95 % (Zehnerpotenz falsch.)

**4. Ein Echo kommt 6 Samples nach dem direkten Pfad. Wie lang muss das Präfix mindestens sein?**
- a) 7 Samples (Das ist L_h; die Bedingung lautet L_h − 1.)
- b) ✅ 6 Samples (L_h = 7, N_CP ≥ L_h − 1 = 6)
- c) 5 Samples (Ein Sample des Vorgängers ragt noch ins Fenster.)
- d) 12 Samples (Hin- und Rückweg doppelt gezählt; die Verzögerung ist schon die Differenz.)

**5. Relativer Frequenzversatz ε = 0,1, ausreichendes CP. Wie groß ist das Übersprechen (ICI)?**
- a) ≈ 0 %, weil Piloten es korrigieren. (Piloten korrigieren nur die gemeinsame Drehung.)
- b) ✅ ≈ 3,2 % der Leistung, das entspricht einem EVM ≈ 18 %
- c) ≈ 18 % der Leistung (Amplitude (EVM) mit Leistung (ICI) verwechselt.)
- d) 10 %, weil ICI = ε (falsche Formel; ICI ≈ 1 − sinc²(ε))

**6. 25 Kameras × 4 Mbit/s, 20 % Reserve auf die Nutzlast, η = 1,5 bit/s/Hz, 50 % UL-Zeit. Nötige Bandbreite?**
- a) ✅ 160 MHz (120 Mbit/s / (1,5 · 0,5))
- b) 80 MHz (UL-Zeitanteil vergessen)
- c) ≈ 133 MHz (Reserve vergessen)
- d) 40 MHz (mit dem Zeitanteil multipliziert statt dadurch geteilt)

**7. Ein Gerät mit fester Sendeleistung verbreitert von 50 auf 100 MHz (nur Rauschen). Wie ändert sich das SNR?**
- a) ✅ −3 dB (10·lg(50/100))
- b) −6 dB (20·lg, als wäre es ein Amplitudenverhältnis)
- c) +3 dB (falsche Richtung)
- d) 0 dB, weil die Sendeleistung gleich bleibt (Das Rauschen wächst mit B.)

**8. Duplikation über zwei unabhängige Wege mit je p = 0,05. Restfehlerwahrscheinlichkeit?**
- a) 10 % (p₁ + p₂ = „irgendein Weg fällt aus“)
- b) ✅ 2,5·10⁻³ = 0,25 %
- c) 0,025 % (Prozent falsch umgerechnet)
- d) 5 % (Das wäre ohne Duplikation.)

**9. Roboter am Rand: Spitzenrate 62 Mbit/s, Zeitanteil 70 %, BLER 10 %, ein aktives Gerät. Rate für ihn?**
- a) ≈ 98 Mbit/s (Abzüge in den Nenner gesetzt; Probe: über der Spitze ist unmöglich.)
- b) 62 Mbit/s (Abzüge vergessen)
- c) ≈ 55,8 Mbit/s (nur die BLER berücksichtigt)
- d) ✅ ≈ 39 Mbit/s (62 · 0,7 · 0,9)

**10. Du willst die Grenzen der Code-Rate in der MCS-Tabelle nachschlagen. Welches Dokument?**
- a) TS 38.211 (physikalische Kanäle, Modulation, Numerologie, aber keine MCS-Tabellen)
- b) ✅ TS 38.214 (Verfahren der physikalischen Schicht: MCS, TBS), mit Version + Abschnitt + Abrufdatum
- c) TS 38.300 (Gesamtüberblick, keine exakten Tabellen)
- d) TS 23.501 (5G-Kern-Architektur)
