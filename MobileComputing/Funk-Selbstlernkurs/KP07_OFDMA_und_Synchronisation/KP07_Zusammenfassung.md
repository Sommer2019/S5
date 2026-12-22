# KP07 – OFDMA und Synchronisation (Folien 154–180) – Zusammenfassung

**Roter Faden (Campus):** Kameras, Roboter und Sensoren teilen sich ein Zeit-Frequenz-Raster. Der Mast muss **verteilen** (A1), den Kanal jedes Geräts **messen** (A2), alle **im Takt halten** (A3), die Sender-Spitzen **zähmen** (A4) und **entscheiden**, wer welche Blöcke bekommt (A5).

## Themenblöcke

1. **OFDMA-Raster (A1):** OFDM = Wellenform, OFDMA = Zugriffsverfahren; ein OFDM-Symbol kann mehrere Nutzer tragen. RE = 1 Unterträger × 1 Symbol (trägt 1 QAM-Symbol); RB = 12 Unterträger (Zeitbezug systemspezifisch). Ressourcenbudget: Kästchen × Bits pro Kästchen × Code-Rate ÷ Zeit = idealisierte Obergrenze.
2. **Pilotgestützte Kanalschätzung (A2):** Der Empfänger kennt H nicht → bekannte Piloten, dort Ĥ = Y/X, dazwischen interpolieren. Echos (Verzögerungsspreizung) → Piloten dicht in Frequenz; Bewegung (Doppler) → dicht in Zeit. Grenze: Pilotdichte gegen Nutzdaten.
3. **Synchronisation (A3):** Zeit – Uplink-Ankünfte müssen ins CP passen → Timing Advance TA = 2d/c. Frequenz – normierter Versatz ε erzeugt gemeinsame Drehung (mit Piloten korrigierbar) und ICI (bleibt); ganzzahliger Anteil = Bin-Verschiebung. Duplex – FDD (getrennte Frequenzen, Filter) vs. TDD (Schutzzeit G ≥ 2d/c, Nachbarzellen synchron, sonst Cross-Link-Interferenz).
4. **PAPR und DFT-spread OFDM (A4):** Viele Träger addieren sich zeitweise in Phase → hohe PAPR → Verstärker braucht Backoff (Wirkungsgrad sinkt) oder clippt (EVM, Außerbandabstrahlung). DFT vor der Unterträgerabbildung → einträgerartiger Uplink, ca. 3 dB weniger PAPR. Preis: zusammenhängende Blöcke, in NR eine Schicht.
5. **Scheduler (A5):** Max-Rate (Summe max., Schwache verhungern), Round Robin (reihum, Summe kleiner), Proportional Fair M = R/R̄ (Kompromiss). Zuweisung als Optimierung; Mindestrate = Nebenbedingung, kostet nur, wenn sie bindet. Leitfrage: Summenrate und Dienstzusagen sind verschiedene Ziele.

## Formelsammlung

| Formel | Wann | Einheiten |
|---|---|---|
| B_RB = 12 · Δf | Bandbreite von Blöcken | Δf in kHz → kHz |
| N_RE = N_RB · 12 · N_sym | Daten-Kästchen | N_sym nur Datensymbole |
| N_info = N_RE · log₂M · r · Layer; R = N_info / T | Informationsbits, Datenrate | log₂M in bit/Symbol; T in s → bit/s |
| Ĥ[k_p] = Y[k_p] / X[k_p] | Kanal am Pilot | komplex, ohne Einheit |
| Pilotabstand_f ≪ 1/τ_max; Pilotabstand_t ≪ λ/(2v) | Pilotdichte (Faustregel) | τ in s, v in m/s, λ in m |
| Pilotanteil = 1/(n_f · n_t) | Kosten der Piloten (Gitter) | Abstände in Kästchen |
| τ = d/c; TA = 2d/c | Vorlauf, Ankunftsversatz | c = 3·10⁸ m/s; 300 m ≙ 1 µs |
| ε = (ppm·10⁻⁶·f_c + v/λ) / Δf | normierter Frequenzversatz | alles in Hz |
| Drehung ≈ 360° · ε · (N+N_CP)/N | Phasenlauf pro Symbol | Grad |
| ICI ≈ 1 − sinc²(ε); EVM ≈ √(ICI/(1−ICI)) | Reicht der Versatz? | sinc(x) = sin(πx)/(πx), Bogenmaß |
| G ≥ 2·d_max/c (+ Umschaltzeit) | TDD-Schutzzeit | µs |
| PAPR = max\|x\|² / E[\|x\|²]; Crest = √PAPR | Verstärkerreserve | PAPR: 10·lg; Crest: 20·lg (gleicher dB-Wert) |
| η ≈ η_max · 10^(−Backoff/20) (Lehrmodell) | Preis der Reserve | Backoff in dB |
| M_u = R_u / R̄_u | Proportional Fair | Mbit/s / Mbit/s → ohne Einheit |
| max Σ r_{u,b}·x_{u,b}, Σ_u x_{u,b} ≤ 1, x ∈ {0,1}, opt. R_u ≥ R_min | Zuweisung, Preis einer Mindestrate | Mbit/s; U^B Möglichkeiten |

## Typische Fallen

- **Q_m = log₂M**, nicht M; **Code-Rate** nicht vergessen; **ms → s**; Overhead nicht **doppelt** abziehen.
- Richtungen nicht verwechseln: **Echos → Frequenz**, **Bewegung → Zeit**.
- **Komplexe Division**: Betrag teilen, Winkel abziehen (oder Konjugierte).
- Vorlauf = **Rundlauf 2d/c**, nicht d/c; den **Abstand der Ankünfte** mit T_CP vergleichen, nicht jedes Gerät einzeln.
- **ppm = 10⁻⁶**; Hz und kHz nicht mischen; gleicher Fehler in Hz → größeres Δf → kleineres ε.
- **sinc mit π und im Bogenmaß** (Probe: ε = 1 → 0); Taschenrechner auf **RAD**.
- **dB: Leistung → 10·lg, Amplitude → 20·lg**; im Wirkungsgrad-Modell steht /20.
- Drehung (korrigierbar) ≠ ICI (bleibt).
- PF: R̄ = bisher **erhaltene** Rate; Verhältnis, keine Differenz. Mindestrate: **Zulässigkeit** prüfen.
- Immer **Modellwahl – Rechenweg – Gültigkeitsgrenzen** und bei „Was kostet es?“ den Preis nennen.
