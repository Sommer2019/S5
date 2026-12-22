# KP05 – Abschlussquiz: Empfänger und Fehlerschutz

**1. Es = 1, Es/N₀ = 20 dB. Rauschvarianz auf der I-Achse?**
- a) 0,01 (das ist N₀ gesamt, Aufteilung auf I und Q vergessen)
- b) ✅ **0,005**: 20 dB → 100 → N₀ = 0,01 → pro Achse 0,005
- c) 0,1 (√0,01, eine Standardabweichung)
- d) 0,05 (20 dB fälschlich als Faktor 10 → N₀ = 0,1 → halbiert)

**2. SNR 26 dB, nur Rauschen. Welche EVM?**
- a) 0,25 % (1/SNR ohne Wurzel, Leistung statt Amplitude)
- b) ✅ **5 %**: 10^2,6 ≈ 400 → √400 = 20 → 1/20
- c) 2,6 % (dB-Zahl direkt übernommen)
- d) 50 % (viel zu groß, würde zu SNR ≈ 6 dB passen)

**3. Δf = 200 Hz, T = 5 µs. Drehung pro Symbol?**
- a) ✅ **0,36°**: 360° · 200 · 5·10⁻⁶
- b) 360° (5 ms statt 5 µs, Präfixfehler)
- c) 0,0063° (2π·Δf·T ist in rad, Einheit falsch beschriftet)
- d) 1,8° (5-fach zu groß, falsche Zeit eingesetzt)

**4. Was leistet das Matched Filter?**
- a) Rauschen vollständig entfernen (falsch, Rauschen bleibt, nur relativ kleiner)
- b) ✅ **SNR maximieren am richtigen Abtastzeitpunkt, bei AWGN und bekanntem Puls**
- c) Optimal auch bei Mehrwegen, ersetzt die Entzerrung (falsch, Entzerrung nötig)
- d) Korrigiert Frequenz- und Phasenfehler (falsch, dafür braucht es Schätzung und Korrektur)

**5. BPSK, σ² = 0,4, r = −0,2. Was stimmt?**
- a) ✅ **L = −1 → Bit 1 mit ≈ 73 %**: L = 2r/σ² = −0,4/0,4; P = 1/(1+e⁻¹)
- b) L = −2,5 → 92 % (0,4 als σ eingesetzt, σ² = 0,16)
- c) L = +1 → Bit 0 (Vorzeichen gedreht)
- d) L = −1 → 1 % (Betrag als Prozentzahl gelesen)

**6. K = 1.200, N = 1.800, 45 Mbit/s codiert. Informationsrate?**
- a) 67,5 Mbit/s (N/K genommen, r > 1 ist unmöglich)
- b) ✅ **30 Mbit/s**: r = 2/3 → 2/3 · 45
- c) 15 Mbit/s (Redundanzanteil 1 − r berechnet)
- d) 45 Mbit/s (codiert ≠ Information)

**7. Einzelne Parität, empfangen 0110. Schluss?**
- a) Sicher fehlerfrei (zu stark, zwei Fehler blieben unbemerkt)
- b) ✅ **Kein Fehler erkannt, aber zwei gekippte Bits wären möglich**: 0 ⊕ 1 ⊕ 1 ⊕ 0 = 0
- c) Fehler erkannt, ein Bit gekippt (die Prüfung ist erfüllt, nicht verletzt)
- d) Fehler erkannt, Bit 2 korrigieren (erfüllt; außerdem kann eine einzelne Parität nicht korrigieren)

**8. p = 0,2, unbegrenzt, kein Combining. Was stimmt?**
- a) ✅ **E[N] = 1,25, Goodput 80 %**: 1/(1 − 0,2); 1/E[N]
- b) E[N] = 5, Goodput 20 % (1/p, Fehler- und Erfolgswahrscheinlichkeit vertauscht)
- c) E[N] = 1,2, Goodput 83 % (nur 1 + p statt geometrischer Reihe)
- d) E[N] = 1,25, Goodput 125 % (Bruch umgedreht, Goodput ≤ 100 %)

**9. QPSK (r 0,5, BLER 0,01) gegen 16-QAM (r 0,5, BLER 0,4). Mehr Goodput?**
- a) QPSK, wegen der kleineren BLER (die BLER allein entscheidet nicht)
- b) ✅ **16-QAM: 4 · 0,5 · 0,6 = 1,2 gegen 2 · 0,5 · 0,99 ≈ 0,99**. Grenze: 40 % BLER bedeutet viele Wiederholungen und viel Verzögerung. Bei einer Frist wählt der Scheduler vorsichtiger (Ziel ≈ 10 %).
- c) 16-QAM mit 4,8 gegen 1,98 (M statt log₂M)
- d) Beide gleich wegen gleicher Code-Rate (Modulation und BLER ignoriert)

**10. Hoher CQI. Was folgt daraus?**
- a) Garantierte Datenrate (falsch, CQI ≠ garantierte Rate)
- b) Exakter SNR-Wert in dB (falsch, der CQI ist ein quantisierter Index unter Annahmen)
- c) ✅ **Der Scheduler kann eine höhere Modulation und Code-Rate wählen und berücksichtigt außerdem Ressourcen, Fähigkeiten und Betrieb.**
- d) Kein HARQ mehr nötig (falsch, Restfehler fängt weiterhin HARQ ab)
