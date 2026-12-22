### Abschnitt 3 – Folien 37–42: Dämpfung und Güte

**F1: Q = 5 gegen Q = 20 – welches trennt Nachbarfrequenzen besser, welches klingt länger nach, und warum hängt das zusammen?**
→ Q = 20 trennt besser (kleinere Resonanzbandbreite), klingt aber länger nach: halbe Bandbreite → doppelte Nachklingzeit. Bei großem Q braucht der Kreis viele Perioden zum Einschwingen, und nur fast exakt f₀ baut sich auf. Dafür muss R klein sein, deshalb dauert auch das Abklingen länger.
➕ Gemeinsame Ursache: **kleines R → hohes Q** → Δf = f₀/Q schmal **und** τ = 2Q/ω₀ lang. Die beiden verursachen sich nicht gegenseitig.
➕ Δf · τ = 1/π – das Produkt ist fest. Einschwingen dauert so lange wie Ausschwingen.

**F2: f₀ = 2 GHz, Q = 40 – Halbwertsbandbreite?**
→ Δf = 2·10⁹ Hz / 40 = 5·10⁷ Hz = **50 MHz**

**F3: 5G-Kanal 100 MHz bei 3,5 GHz, Filter mit Q = 100 – was passiert mit unserem Signal?**
→ Δf = 3,5·10⁹ Hz / 100 = **35 MHz** – die Ränder unseres Kanals werden angeschnitten.
✏️ *Korrektur der Randrechnung: Kanal ±50 MHz, Filter ±17,5 MHz → pro Rand **32,5 MHz** außerhalb, zusammen **65 MHz** von 100 MHz (nicht 50 − 35 = 15 MHz; das vergleicht den halben Kanal mit der ganzen Filterbreite).*
➕ Nicht scharf abgeschnitten, sondern zunehmend gedämpft (−3 dB am Rand von Δf).
➕ Zusätzlich zu langsam für die schnellen Signaländerungen. Für Δf ≥ 100 MHz braucht man Q ≤ 35.

**F4 (Aufgabe, Folien 39–42): Serienresonator f₀ = 100 MHz, Q = 50 – Halbwertsbandbreite, Amplituden-Zeitkonstante, Wirkung der doppelten Güte?**
*Modellwahl:* hochgütiger Serien-RLC-Resonator, lineare Bauteile. Δf bezieht sich auf die **Leistung**, τ_A auf die **Amplitude**.
*Rechenweg:*
- Δf = f₀/Q = 100·10⁶ Hz / 50 = **2 MHz**
- τ_A = 1/α mit α = ω₀/(2Q) → τ_A = 2Q/(2π f₀) = **Q/(π f₀)** (die 2 kürzt sich)
- τ_A = 50 / (π·10⁸ Hz) ≈ 1,59·10⁻⁷ s = **159 ns** ✏️ *Korrektur: 1,6·10⁻⁷ s sind 160 ns, nicht 16 ms (ms = 10⁻³, µs = 10⁻⁶, ns = 10⁻⁹)*
- Plausibel: T₀ = 10 ns, der Kreis klingt etwa Q/π ≈ 16 Perioden nach → ≈ 160 ns.
- Doppelte Güte (Q = 100): Δf = **1 MHz**, τ_A ≈ **318 ns** ✏️ *Korrektur: 318 ns, nicht 32 ms (Folgefehler)*. Ohne neue Rechnung: Δf ∝ 1/Q, τ_A ∝ Q.
- Kontrolle nach einem τ_A: Amplitude e⁻¹ ≈ **36,8 %**, Energie e⁻² ≈ **13,5 %**.
- Bonus: Δf · τ_A = 2·10⁶ Hz · 1,59·10⁻⁷ s ≈ 0,318 = 1/π ✔
*Gültigkeitsgrenzen:* → Verluste im Kabel.
➕ Ausformuliert: Das Modell fasst alle Verluste in **einem konstanten R** zusammen. Reale Verluste (Kabel, Zuleitungen) sind frequenzabhängig (Skin-Effekt) und bringen parasitäre L und C mit → Q und f₀ weichen ab. Δf = f₀/Q gilt nur für Q ≫ 1; Quelle und Last (z. B. 50 Ω) senken die wirksame Güte.

**Zwischenfrage: Wie wird das Signal angelegt? Gleich lang bei beiden? Ist das ein Kabel von außen?**
→ Die Quelle hängt in Reihe mit R, L, C im Ring (Labor: Signalgenerator; Funkgerät: Antenne bzw. vorherige Stufe – das Filter sitzt in der Signalleitung). Gleichung mit Quelle: L·q̈ + R·q̇ + q/C = u_Quelle(t) („inhomogen“).
➕ Für die Resonanzkurve wird bei jedem f gleich stark und so lange angetrieben, bis sich nichts mehr ändert (eingeschwungener Zustand); die Kurve zeigt nur dieses Endergebnis. Der Weg dorthin dauert ein paar τ – bei hohem Q länger.

**Zwischenfrage: Könnte die Quelle bei kleinerem Q kürzer an sein, weil es schneller einschwingt?**
→ Beim Messen ja: nach ≈ 3τ ist der Kreis bei ≈ 95 %, nach 5τ bei > 99 %.
➕ Im Funkgerät bestimmt aber das **Signal**, wie schnell sich etwas ändert (Symbole, vom Standard vorgegeben). Die Frage lautet umgekehrt: Ist das Filter schnell genug? Schnelles Signal ↔ viel Bandbreite; schnelles Filter ↔ viel Bandbreite (Δf · τ = 1/π). Filter mindestens so breit wie der eigene Kanal.

**Formelkarten (kurz)**
| Formel | Wann | Einheiten | Falle |
|---|---|---|---|
| Δf = f₀/Q | Durchlassbreite (−3 dB) | Hz | ganze Breite = ±Δf/2 |
| τ_A = Q/(π f₀) = 2Q/ω₀ | Ein-/Ausschwingzeit | s | Präfix! 10⁻⁷ s = 100 ns |
| Δf · τ = 1/π | Schnellkontrolle | – | schmal und schnell geht nicht |
| Q = ω₀L/R, α = R/(2L) = ω₀/(2Q) | Güte aus Bauteilen | Ω, H | Q = Güte ≠ Ladung q |
| Amplitude e^(−αt) | Abklingen | – | nach τ: 36,8 % Amplitude, 13,5 % Energie |
