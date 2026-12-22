### Abschnitt 1 – Folien 48–51: Mehrwegmodell und Freiraumdämpfung

**F1: Der Roboter fährt bei freier Sicht von 150 m auf 300 m. Um wie viel steigt die Freiraumdämpfung?**
→ ✅ um 6 dB, denn 20·log₁₀(2) ≈ 6,02 dB.
Warum die Fallen falsch sind: „3 dB“ wäre 10·log, die Leistung fällt aber mit d², nicht mit d. „Verdoppelt sich (80 → 160 dB)“: dB ist schon logarithmiert, dort wird addiert und nicht multipliziert. „20 dB“ gehört zum zehnfachen Abstand.

**F2: Warum ist die Freiraumdämpfung bei 3,5 GHz größer als bei 700 MHz, obwohl im Freiraum nichts im Weg ist?**
→ ✅ Eine Rundstrahl-Empfangsantenne hat bei kleinerer Wellenlänge eine kleinere wirksame Fangfläche (∝ λ²) und fängt deshalb weniger Leistung ein. Im Bild: Der Eimer wird kleiner.
Warum die Fallen falsch sind: „Luft absorbiert mehr“: Absorption ist ein Zusatzeffekt und steht nicht in der Freiraumformel. „Breiten sich langsamer aus“: Alle Frequenzen laufen mit c. „Sender strahlt weniger ab“: Die Sendeleistung kommt in der Formel gar nicht vor.

**F3: Was beschreibt a_ℓ(t) im Mehrwegmodell?**
→ ✅ Einen komplexen, zeitabhängigen Faktor, also einen Zeiger: Der Betrag skaliert die Amplitude der Kopie, die Phase dreht sie.
Warum die Fallen falsch sind: „Leistung in dBm“: a ist eine Amplitude, die Leistung ist |a|². „Verzögerung“: Die steckt in τ_ℓ. „Rauschanteil“: Der steckt in n(t).

**F4a: Ein Echo legt 240 m mehr zurück. Um wie viel kommt es später an?**
→ Δτ = 240 m / (3·10⁸ m/s) = 8·10⁻⁷ s = **800 ns = 0,8 µs**.
➕ Plausibilität: Nach der Faustregel sind 300 m ≙ 1 µs, also sind 240 m etwas weniger als 1 µs.

**F4b: Freiraumdämpfung des direkten Wegs, 400 m bei 3,5 GHz?**
→ L_FS = 32,45 + 20·log₁₀(3500) + 20·log₁₀(0,4) = 32,45 + 70,88 − 7,96 = **95,37 dB**
➕ Plausibilität: 200 m ergeben 89,35 dB, der doppelte Abstand also +6,02 dB, macht 95,37 dB. ✓
➕ Die Einheit ist dB (ein Verlust, also ein Verhältnis), nicht dBm.

**F4c: Welche Annahme ist hinter der Ecke verletzt, und was folgt daraus für b)?**
→ Die freie Sicht ist verletzt, weil der direkte Weg blockiert ist. Der Wert aus b) ist dann nur eine optimistische untere Grenze, der echte Verlust ist größer.
➕ Die Formel nimmt freie Sicht, Fernfeld und Rundstrahlantennen an. Hinter der Ecke kommt Energie nur über Beugung, Reflexion und Streuung an, mit oft 10 bis 20 dB und mehr Zusatzverlust. Für die Modellwahl braucht man dann ein Modell ohne Sichtverbindung, zum Beispiel ein empirisches Ausbreitungsmodell.
➕ Feinheit: Lokal können sich Echos gleichphasig addieren und kurz über dem Freiraumwert liegen, bei zwei Pfaden um bis zu etwa 6 dB. Im Mittel ist der Verlust aber deutlich größer.

---

**Formelkarten (Kurzform)**

- **Mehrwegmodell** `y(t) = Σ a_ℓ(t)·x(t − τ_ℓ) + n(t)`
  - Wann: um zu erklären, warum Pegel und Qualität ohne Konfigurationsänderung schwanken. Es ist auch die Grundlage für Kanalschätzung und Entzerrung.
  - Einheiten: a_ℓ ist dimensionslos (ein komplexer Zeiger), τ_ℓ = Weglänge / c in s, mit der Faustregel 300 m ≙ 1 µs.
  - Falle: a ist eine Amplitude und keine Leistung (Leistung = |a|²). Vorsilben beachten: ns, µs und ms unterscheiden sich jeweils um den Faktor 1000.

- **Freiraumdämpfung** `L_FS = 32,45 + 20·log₁₀(f/MHz) + 20·log₁₀(d/km)` in dB
  - Wann: erste Abschätzung des Streckenverlusts bei freier Sicht, als Baustein des Linkbudgets.
  - Einheiten: f als Zahlenwert in MHz, d als Zahlenwert in km, Ergebnis in dB.
  - Falle: Doppelter Abstand kostet +6 dB, nicht +3 dB. Die Konstante passt nur zu MHz und km. Der Frequenzeffekt kommt von der Antennenfläche und nicht von Absorption.
  - Grenze: nur Fernfeld, freie Sicht und Rundstrahlantennen. Gebäude, Körper, Gelände und Regen sind nicht enthalten.

- **Frequenzvergleich** `ΔL = 20·log₁₀(f₂/f₁)` in dB
  - Wann: Mehrverlust einer anderen Frequenz bei gleichem Abstand und gleichen Antennengewinnen.
  - Beispiel: 700 MHz → 3,5 GHz ergibt 13,98 dB.
  - Falle: Das Ergebnis ist ein Verlustunterschied und kein Empfangspegel.
