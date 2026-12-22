### Abschnitt 4 – Folien 62–66: Frequenzselektivität, Verzögerungsspreizung, Doppler

**F1: Ein Echo kommt mit 0,25 µs Verspätung an (Zweipfadkanal). In welchem Abstand liegen die Einbrüche?**
→ ✅ **alle 4 MHz**, denn Δf = 1/τ = 1/(0,25·10⁻⁶ s) = 4·10⁶ Hz.
Warum die Fallen falsch sind: „0,25 MHz“: τ wurde direkt als Frequenz gelesen. „4 kHz“: µs mit ms verwechselt. „Hängt nur von a ab“: a bestimmt die Tiefe der Einbrüche, nicht ihren Abstand.

**F2: Was beschreibt die RMS-Verzögerungsspreizung τ_rms (ein sehr schwaches Echo bei 3 µs, alle anderen innerhalb von 0,3 µs)?**
→ ✅ Die leistungsgewichtete Streuung der Verspätungen um den Mittelwert. Das schwache späte Echo zählt kaum.
Warum die Fallen falsch sind: „Größte Verspätung (3 µs)“: RMS ist ausdrücklich nicht der Maximalwert. „Einfacher Mittelwert“: Das ist keine Streuung und nicht gewichtet. „Kehrwert der Signalbandbreite“: τ_rms ist eine Eigenschaft des Kanals, nicht des Signals.

**F3: Gleiche Geschwindigkeit, Wechsel von 3,5 auf 28 GHz. Was passiert mit dem Doppler?**
→ ✅ Er wird etwa **8-mal so groß**, weil λ 8-mal kleiner ist (f_D = v/λ · cos θ).
Warum die Fallen falsch sind: „Bleibt gleich“: λ steht in der Formel. „8-mal kleiner“: Es ist umgekehrt. „+18 dB“: Der Doppler ist eine Frequenz in Hz, kein Verlust in dB.

**F4a: τ_rms = 100 ns in der Werkhalle. Wie groß ist B_c? Ist der Kanal für 100 kHz bzw. 40 MHz flach?**
→ B_c ≈ 1/(5·τ_rms) = 1/(5·100·10⁻⁹ s) = 2·10⁶ Hz = **2 MHz**
- **100 kHz: flach.** Das Signal ist etwa 20-mal schmaler als B_c und sieht deshalb nahezu überall denselben Kanalfaktor.
- **40 MHz: frequenzselektiv.** Das Band ist etwa 20 Kohärenzbandbreiten breit, und der Kanal ändert sich darüber rund 20-mal deutlich. Entzerrung ist nötig (später: OFDM).
✏️ *Korrektur: nicht „ca. 20 Täler“. 40/2 = 20 ist die Zahl der Kohärenzbandbreiten. Die genaue Zahl der Täler hängt von der Echostruktur ab, abzählbar ist sie nur beim Zweipfadkanal über 1/τ.*

**F4b: Der Roboter fährt mit 7,2 km/h direkt auf die Station zu (θ = 0°). Wie groß ist der Doppler bei 3,5 und bei 28 GHz?**
- v = 7,2 km/h ÷ 3,6 = **2 m/s**
- 3,5 GHz: λ = 3·10⁸ m/s / (3,5·10⁹ Hz) = 0,0857 m = **85,7 mm**, also f_D = 2 / 0,0857 · cos 0° = **23,3 Hz**
  ✏️ *Korrektur: 3,5 GHz = 3,5·10⁹ Hz, nicht 10⁶. Das Ergebnis 85,7 mm war richtig, nur die Zeile davor nicht.*
- 28 GHz: λ = 3·10⁸ / (28·10⁹) = 0,0107 m = **10,7 mm**, also f_D = 2 / 0,0107 = **187 Hz** (= 8 · 23,3 Hz ✓)
  ✏️ *Korrektur: λ = 10,7 mm, nicht 1,07 mm (und 28·10⁹ Hz, nicht 10⁶).*

**F4c: Wie groß ist der Doppler, wenn der Roboter quer zur Welle fährt?**
→ Quer heißt θ = 90°, cos 90° = 0, also **f_D = 0 Hz** bei beiden Frequenzen.
✏️ *Korrektur: Gerechnet war mit 45° statt 90°, und zusätzlich stand der Taschenrechner auf Radiant: cos(45 rad) = 0,525 ergab 12,3 Hz bzw. 98 Hz. Zur Kontrolle: Bei 45° in Grad wären es cos 45° = 0,707, also 16,5 Hz bzw. 132 Hz. Für Winkel in Grad den Rechner auf DEG stellen.*

---

**Formelkarten (Kurzform)**

- **Zweipfadkanal** `H(f) = 1 + a·e^(−j2πfτ)`
  - Wann: um zu verstehen, warum ein Echo einzelne Frequenzen auslöscht und wo die Einbrüche liegen.
  - Einheiten: a dimensionslos, τ in s, f in Hz.
  - Daraus folgt: Einbrüche im Abstand Δf = 1/τ. |H| schwankt zwischen 1 − a und 1 + a.
  - Falle: 1/µs ergibt MHz. |H| ist eine Amplitude, 0,3 entspricht −10 dB in Leistung.
  - Grenze: zwei Pfade, statisch. Reale Kanäle sind unregelmäßig.

- **Kohärenzbandbreite** `B_c ≈ 1/(5·τ_rms)`
  - Wann: Entscheidung flach (Signalbandbreite < B_c) oder frequenzselektiv (Signalbandbreite > B_c).
  - Einheiten: τ_rms in s, B_c in Hz.
  - Falle: τ_rms ist die leistungsgewichtete Streuung, nicht die größte Verspätung.
  - Grenze: grobe Faustregel, der Faktor hängt von der Definition ab.

- **Doppler** `f_D = (v/λ)·cos θ`
  - Wann: um abzuschätzen, wie schnell sich der Kanal ändert.
  - Einheiten: v in m/s (km/h ÷ 3,6), λ in m, θ in Grad (Rechner auf DEG), f_D in Hz.
  - Falle: km/h nicht umgerechnet. cos θ vergessen (quer ergibt 0). Taschenrechner auf Radiant. Pegel-Einbrüche kommen etwa alle λ/2.
  - Grenze: gilt für einen Pfad. Viele Pfade ergeben eine Doppler-Spreizung.

- **Begriffe:** RMS = quadratischer Mittelwert bzw. Streuung. AWGN = additives, weißes (gleich stark über alle Frequenzen), gaußsches Rauschen.
