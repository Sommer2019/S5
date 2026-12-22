### Abschnitt 1 – Folien 98–102: Was beim Empfänger ankommt (Rauschen, EVM, Phasen-/Frequenzfehler, Matched Filter)

**F1 (Quiz): Komplexes Rauschen mit N₀ = 0,02 – wie groß ist die Rauschvarianz auf der I-Achse?**
→ ✅ **0,01**, weil sich N₀ je zur Hälfte auf I und Q verteilt (|n|² = n_I² + n_Q²).
- Falle „0,02“: Jede Achse sieht nur die Hälfte, nicht das volle Rauschen.
- Falle „0,141“: Das ist √0,02, eine Standardabweichung, keine Varianz.
- Falle „0,005“: Es gibt zwei Achsen, nicht vier „Quadrantenanteile“.

**F2 (Quiz): Die Konstellation dreht sich langsam, aber immer weiter – welcher Fehler?**
→ ✅ **Frequenzversatz** zwischen den Oszillatoren: Im Term 2πΔf·t wächst der Winkel mit der Zeit.
- Falle „konstanter Phasenfehler“: Er dreht einmal um einen festen Winkel und bleibt dann stehen.
- Falle „Rauschen“: Es verschmiert die Punkte zu Wolken, dreht sie aber nicht.
- Falle „Timingfehler“: Er schwächt die Punkte und vermischt Nachbarsymbole (ISI), es entsteht keine Rotation.

**F3 (Quiz): Erwartete EVM aus dem SNR ≈ 3 %, gemessen 9 % – was folgt?**
→ ✅ **Neben dem Rauschen wirkt ein weiterer Fehler** (z. B. Phasenfehler, Verstärkerverzerrung).
- Falle „SNR 3-mal kleiner, 4,8 dB“: Das SNR war gemessen. Außerdem ist die EVM ein Amplitudenmaß, Faktor 3 entspräche also 9,5 dB, nicht 4,8 dB.
- Falle „immer dreimal größer“ bzw. „Messung falsch“: Die Faustregel gilt nur für reines Rauschen, und die EVM darf darüber liegen.

**F4 (Rechnung): Es/N₀ = 23 dB. a) EVM bei reinem Rauschen? b) Reicht das für 64-QAM (8 %)? c) Gemessen 9 % – Schluss?**

*Modellwahl:* AWGN, nur Rauschen, keine weiteren Fehler → Faustregel EVM ≈ 1/√SNR_lin.

a) dB → linear: SNR_lin = 10^(23/10) = 10^2,3 ≈ 200
   EVM ≈ 1/√200 ≈ 1/14,1 ≈ **7,1 %**
   ➕ Eine Nachkommastelle genügt, weil die Faustregel nur eine Näherung ist.

b) Ja, 7,1 % < 8 %, damit ist 64-QAM möglich.
   ➕ Die Reserve ist aber sehr knapp (< 1 Prozentpunkt): Jeder zusätzliche Fehler bringt die EVM über die Grenze.

c) Es muss noch ein weiterer Fehler wirken, z. B. ein Phasen- oder Frequenzfehler.
   ➕ Ein Frequenzversatz wäre meist als Rotation sichtbar und wird nachgeregelt. Typisch sind außerdem Phasenrauschen, **Verzerrung im Leistungsverstärker** (zu wenig Backoff), Timingfehler/ISI und Filtereffekte.
   ➕ Unabhängige Fehler addieren sich bei der EVM quadratisch: √(9² − 7,1²) ≈ √31 ≈ **5,6 %** stammen nicht vom Rauschen.
   ➕ Folge: 9 % > 8 %, also ist 64-QAM nicht zulässig. Entweder den Fehler beheben oder auf 16-QAM zurückgehen (Linkadaption).

---

#### Formelkarten (Kurzform)

| Formel | Wann | Einheiten | Falle |
|---|---|---|---|
| r = s + n, E[\|n\|²] = N₀, pro Achse N₀/2 | Streuung der Punkte bei gegebenem SNR | Es normiert auf 1, Es/N₀ in dB → linear | Faktor ½ pro Achse vergessen; Varianz ↔ Standardabweichung; SNR-Konvention (±3 dB) |
| EVM_rms = √(Σ\|r−s\|² / Σ\|s\|²); nur Rauschen: EVM ≈ 1/√SNR_lin | Modulationsqualität, „reicht es für M-QAM?“ | Prozent; SNR linear einsetzen | Amplitudenmaß (Wurzel!); erfasst alle Fehler; Referenz/Normierung angeben. Grenze für die Basisstation: 16-QAM 12,5 %, 64-QAM 8 % |
| r(t) = s(t)·e^{j(2πΔf·t + φ)}; Drehung pro Symbol = 360°·Δf·T | Konstellation verdreht oder rotierend | Δf in Hz, T in s, φ in ° bzw. rad | Hz ↔ rad/s (2π); µs ↔ ms; bei OFDM zusätzlich Verlust der Orthogonalität |
| h_MF(t) ∝ p*(T − t) | erste Empfängerstufe, maximiert das SNR am Abtastzeitpunkt | – | nur optimal am richtigen Abtastzeitpunkt, bei AWGN und bekanntem Puls; Mehrwege → Entzerrung |
