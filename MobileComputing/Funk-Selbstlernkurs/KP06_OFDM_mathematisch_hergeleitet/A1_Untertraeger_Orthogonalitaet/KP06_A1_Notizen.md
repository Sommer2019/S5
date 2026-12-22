### Abschnitt 1 – Folien 123–129: Viele langsame Unterträger und Orthogonalität

**F1 (Quiz): Ein OFDM-Signal hat 15 kHz Trägerabstand, die Spektren der Unterträger überlappen sich. Warum kann der Empfänger sie trotzdem trennen?**
→ ✅ In der Mitte jedes Trägers haben die sinc-Spektren der anderen Träger eine Nullstelle, und der Empfänger projiziert über genau T_u = 1/Δf.
- Falle „Schutzabstände zwischen den Trägern“: Es gibt keine Lücken, die Träger überlappen sich absichtlich.
- Falle „verschiedene Amplituden“: Die Amplitude trägt Daten (QAM) und eignet sich nicht zum Trennen.
- Falle „Filter vor der FFT“: Es gibt keine Trennfilter pro Träger. Die Trennung macht allein die Projektion bzw. die FFT.

**F2 (Quiz): Bei gleicher Bandbreite wird der Trägerabstand von 15 kHz auf 30 kHz verdoppelt, das Echo bleibt 0,5 µs. Was passiert?**
→ ✅ Die Nutzdauer halbiert sich auf ≈ 33,3 µs. Das gleiche Echo ist relativ doppelt so groß (≈ 0,75 % → 1,5 %).
- Falle „Nutzdauer verdoppelt sich“: T_u ist der *Kehrwert* von Δf.
- Falle „Nutzdauer bleibt gleich“: Sie hängt direkt an Δf.
- Falle „Echoverzögerung halbiert sich“: τ hängt nur vom Umweg ab (300 m ≙ 1 µs), nicht von der Wellenform.

**F3 (Anwenden): Campusnetz mit Δf = 60 kHz, längstes Echo 210 m Umweg. Berechne a) T_u, τ und den Echo-Anteil, b) den Vergleich mit einem Einzelträger bei 100 MHz, c) Was löst die lange Nutzdauer, was bleibt übrig?**

*Modellwahl:* Die Echoverzögerung folgt nur aus der Geometrie (Umweg / c, 300 m ≙ 1 µs). Betrachtet wird nur das längste Echo. Beim Einzelträger gilt Symbolrate ≈ Bandbreite (KP3).

a) T_u = 1/Δf = 1/(60·10³ Hz) ≈ 16,7 µs ✏️ *Korrektur: Klammern setzen, 1/(60·10³ Hz), nicht 1/60·10³ Hz*
   τ = 210 m / (3·10⁸ m/s) = 0,7 µs
   τ/T_u = 0,7 µs / 16,7 µs ≈ 0,042 = **4,2 %**
   ➕ Plausibel: Bei 15 kHz wären es nur ≈ 1 %. Ein größerer Trägerabstand bedeutet kürzere Symbole und damit mehr Empfindlichkeit für Echos.

b) T_s ≈ 1/R_s ≈ 1/B = 1/(100·10⁶ 1/s) = **10 ns** ✏️ *Korrektur: Beim Einzelträger heißt das Symboldauer T_s, es gibt dort kein T_u und kein Δf.*
   τ/T_s = 0,7·10⁻⁶ s / 10·10⁻⁹ s = **70 Symbole**
   ➕ Gültigkeitsgrenze: R_s ≈ B gilt nur ohne Roll-off. Mit α = 0,25 ist R_s = B/(1+α) = 80 MBd, T_s = 12,5 ns, das Echo überdeckt ≈ 56 Symbole. Die Aussage bleibt gleich: Dutzende Symbole werden gemischt.

c) Die lange Nutzdauer verringert die ISI durch Echo-Überlappung, löst sie aber nicht vollständig.
   ➕ *Was gelöst wird:* Das Echo ist nur noch ein kleiner Teil des Symbols (4 % statt 70 Symbole). Jeder Unterträger ist so schmal, dass der Kanal darin fast flach ist. Pro Träger reicht ein einfacher Korrekturfaktor statt eines langen Entzerrers.
   ➕ *Was übrig bleibt:* Am Anfang jedes Blocks ragt das Echo des Vorgängerblocks ins FFT-Fenster. Das Fenster enthält dann Teile von zwei Blöcken. Folge: ISI zwischen den Blöcken und verletzte Orthogonalität, also Übersprechen zwischen den Trägern.
   ➕ Das löst erst das zyklische Präfix (A3).

*Gültigkeitsgrenzen:* Eine echte Halle hat viele Echos und Nachhall (τ_rms, KP3), nicht nur ein Echo. T_u ist die Nutzdauer ohne Präfix. Der Echo-Anteil ist ein Maß für die Überlappung, keine Fehlerrate.

---

**Formelkarten A1 (Kurzform)**

| Formel | Wann | Einheiten | Falle |
|---|---|---|---|
| T_u = 1/Δf (bei fester Bandbreite T_u ≈ N/B) | Symboldauer aus Trägerabstand, Echo mit Symbol vergleichen | Δf in Hz → T_u in s | kHz = 10³; mehr Träger → *längere* Symbole; T_u ohne Präfix |
| (1/T_u)∫₀^T_u e^(j2π(k−m)t/T_u) dt = δ_km | Begründen, warum überlappende Träger trennbar sind | k, m ganzzahlig, T_u in s | δ_km = Kronecker-Delta (1/0), kein Dirac; konjugieren; gilt nur bei Fenster = T_u und exaktem Raster (kein Frequenzversatz) |
| sinc(x) = sin(πx)/(πx), sinc(0) = 1 | Übersprechen bei verstimmtem Abstand abschätzen | x = Frequenzabstand · T_u (ohne Einheit) | Bogenmaß! Bei DEG sin(x·180°) eintippen; Lehrmodell mit Rechteckpuls, keine Messung |
| τ = Umweg / c | Echoverzögerung | m, m/s → s | 300 m ≙ 1 µs; hängt nicht von der Wellenform ab |
| Einzelträger: T_s ≈ 1/B (mit Roll-off: R_s = B/(1+α)) | Vergleich mit OFDM | B in Hz → T_s in s | nicht mit T_u oder Δf verwechseln |
