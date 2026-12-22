# KP05 – Empfänger und Fehlerschutz (Folien 98–122) · Zusammenfassung

**Roter Faden:** Der Roboter sendet, der Funkmast empfängt. Vom verrauschten, verdrehten Punkt über die weiche Entscheidung, den Decoder und die Prüfung mit Wiederholung bis zur Rückmeldung, mit der der Sender beim nächsten Mal passend sendet.
**Leitfrage:** Wann ist mehr Redundanz besser als eine spätere Wiederholung?

## Themenblöcke

1. **Empfangen (A1, 98–102):** Jeder Punkt kommt als Wolke an: r = s + n, pro Achse N₀/2. Die EVM misst die mittlere Abweichung vom Ideal. Ein Phasenfehler dreht die Konstellation einmal, ein Frequenzversatz dreht sie fortlaufend. Das Matched Filter sammelt die Pulsenergie, danach folgen Timing, Entzerrung und Detektion.
2. **Weich entscheiden (A2, 103–109):** Die harte Entscheidung wirft die Information über die Sicherheit weg. Das LLR liefert sie mit: Vorzeichen = Bit, Betrag = Sicherheit. Für BPSK mit AWGN gilt L = 2r/σ². Unabhängige LLRs darf man addieren.
3. **Decodieren (A3, 110–113):** Prüfbits schaffen Regeln (XOR = 0). Eine Regel erkennt Fehler, mehrere gekoppelte Regeln korrigieren sie. r = K/N ist der Informationsanteil. NR nutzt LDPC für die Daten (DL-SCH/UL-SCH) und Polar-Codes für Steuerung, LTE nutzt Turbo-Codes.
4. **Prüfen und wiederholen (A4, 114–120):** Die CRC erkennt Fehler und löst ACK oder NACK aus. Die BLER ist der Anteil fehlerhafter Blöcke. HARQ kombiniert die weichen Werte der Versuche (Chase / Incremental Redundancy), kostet aber Zeit und Ressourcen.
5. **Anpassen (A4, 121–122):** Der CQI meldet die Kanalqualität. Der Scheduler wählt Modulation und Code-Rate für maximalen Goodput bei einer Ziel-BLER von ≈ 10 % im ersten Versuch.

## Formelsammlung

| Formel | Wann | Einheiten |
|---|---|---|
| r = s + n, E[\|n\|²] = N₀, pro Achse N₀/2 | Streuung der Empfangspunkte | Es = 1, Es/N₀ dB → linear |
| EVM_rms = √(Σ\|r−s\|²/Σ\|s\|²); nur Rauschen: EVM ≈ 1/√SNR_lin | Modulationsqualität (16-QAM ≤ 12,5 %, 64-QAM ≤ 8 %) | % |
| r(t) = s(t)·e^(j(2πΔf·t + φ)); Drehung pro Symbol = 360°·Δf·T | Phasen- und Frequenzfehler | Hz, s, ° bzw. rad |
| h_MF(t) ∝ p*(T − t) | maximales SNR am Abtastzeitpunkt (AWGN) | – |
| L = ln[P(b=0\|r)/P(b=1\|r)]; P(b=0\|r) = 1/(1+e^(−L)) | weiche Bitentscheidung | dimensionslos |
| L = 2r/σ² (BPSK ±1, AWGN, gleiche Priors) | LLR berechnen | σ² = Varianz pro Achse |
| r = K/N; R_info = r·R_coded; Redundanz 1 − r; Mehraufwand N/K − 1 | Code-Rate, Informationsrate | Anzahlen, bit/s |
| H·xᵀ = 0 in GF(2) | Paritätsprüfung, Syndrom | XOR |
| BLER = fehlerhafte / alle Blöcke | Fehlerhäufigkeit | Bruch |
| E[N] = 1/(1 − p); G/G_ideal = 1 − p | Wiederholungen ohne Combining | p als Bruch |
| G ≈ R_Ressourcen · log₂M · r · (1 − BLER) | Goodput, Vergleich der Schemata (AMC) | Symbole/s → bit/s |

## Typische Fallen

- **Rauschen:** Faktor ½ pro Achse vergessen. Varianz und Standardabweichung verwechseln. Die SNR-Konvention bringt ±3 dB Unterschied.
- **EVM:** Sie ist ein Amplitudenmaß (Wurzel!). Sie erfasst *alle* Fehler, nicht nur Rauschen. Unabhängige Fehler addieren sich quadratisch.
- **Offsets:** Hz und rad/s (2π) verwechseln, µs und ms verwechseln. Ein Phasenfehler dreht fest, ein Frequenzversatz dreht fortlaufend.
- **LLR:** σ² statt σ einsetzen. ln statt lg. Der Betrag ist keine Wahrscheinlichkeit. Die Konvention, welches Bit im Zähler steht, muss klar sein.
- **Code-Rate:** r ≤ 1. Redundanzanteil (1 − r) und Mehraufwand (N/K − 1) verwechseln. R_info ist noch kein Goodput.
- **Parität:** 1 ⊕ 1 = 0. Eine einzelne Parität übersieht gerade Fehlerzahlen. Erkennen ist nicht Korrigieren.
- **Goodput:** M statt log₂M einsetzen. Die Code-Rate vergessen. Die BLER als Bruch einsetzen. Mehr Modulation ist nicht automatisch mehr Goodput.
- **HARQ-Modell:** p ist die Fehlerwahrscheinlichkeit. Das Modell gilt nur ohne Combining, Abbruch, Wartezeit und korrelierte Fehler.
- **CQI:** Er ist keine SNR-Skala und keine garantierte Rate.
