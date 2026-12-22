### Abschnitt 3 – Folien 324–330 (+ ISAC von 322): ISAC – Kommunikation und Umfelderfassung, Sensing-Auflösung

*Wie vereinbart ohne Rechenaufgabe; Check nur als Quiz. Im Abschnitt gab es keine Zwischenfragen. Die Aufgabe von den Folien steht unten als Musterlösung, sie stammt nicht von dir.*

**F1: Bei monostatischer Messung kommt ein Echo 200 ns nach dem Aussenden zurück. Wie weit ist das Objekt entfernt? (c = 3·10⁸ m/s)**
- ✅ 30 m:
  R = c·τ/2 = 3·10⁸ m/s · 2·10⁻⁷ s / 2 = 60 m / 2 = 30 m
- ✗ 60 m: Faktor 2 für Hin- und Rückweg vergessen (gleiche Falle wie TA = 2d/c).
- ✗ 3 cm: Präfixfehler, ns falsch umgerechnet.
- ✗ 15 m: zweimal halbiert.

**F2: Im Campusband mit 100 MHz stehen Roboter und Person 80 cm hintereinander. Was gilt im idealen Bandbreitenmodell?**
- ✅ Sie sind nicht trennbar: ΔR = c/(2B) = 3·10⁸ / (2·10⁸) m = 1,5 m > 0,8 m. Mehr SNR hilft nicht, nötig wäre mehr Bandbreite: B ≥ c/(2·0,8 m) ≈ 190 MHz.
- ✗ „Trennbar, weil 0,8 m > 0,15 m“: 0,15 m gilt für 1 GHz, nicht für 100 MHz.
- ✗ „20 dB mehr SNR würden reichen“: Das SNR verbessert die Genauigkeit eines Ziels, aber nicht die Trennbarkeit zweier Ziele.
- ✗ „Auflösung c/B = 3 m“: Faktor 2 fehlt. Außerdem wäre bei 3 m > 0,8 m die Antwort ohnehin „nicht trennbar“.

**F3: Ein Anbieter wirbt: „Mit 1 GHz Bandbreite messen wir Entfernungen auf 15 cm genau.“ Was ist an dieser Aussage ungenau?**
- ✅ 15 cm ist die ideale Trennbarkeit zweier Ziele. Die Genauigkeit einer Einzelmessung hängt zusätzlich von SNR, Verfahren und Umgebung (Mehrwege, Kalibrierung) ab und kann besser oder schlechter sein. Man sollte Messbedingungen und einen Nachweis verlangen.
- ✗ „Auflösung und Genauigkeit sind dasselbe“: Auflösung bedeutet Trennbarkeit, nicht Messfehler.
- ✗ „Genauigkeit ist immer halb so groß wie die Auflösung“: Eine solche feste Regel gibt es nicht.
- ✗ „Hängt nur von der Trägerfrequenz ab“: Die Entfernungsauflösung bestimmt die Bandbreite, nicht die Trägerfrequenz.

**F4: Was kostet ISAC am Campus?**
- ✅ Ressourcen für Sensing fehlen der Datenrate. Das eigene Sendesignal und Nachbarzellen stören die schwachen Echos (Interferenz). Das Erkennen von Personen braucht Datenschutz und Zweckbindung.
- ✗ „Nichts, die Echos fallen ohnehin an“: Eine gute Messung braucht eigene Signale bzw. Zeit, Auswertung und Rechenleistung.
- ✗ „Nur Hardware“: Ressourcen und Datenschutz sind sehr wohl betroffen.
- ✗ „Halbiert immer die Datenrate“: Erfunden. Der Sensing-Anteil ist einstellbar.

➕ *Quiz-Ergebnisse sehe ich nicht. Wenn eine Frage unklar war, ergänze ich das hier.*

---

**Beispiel von den Folien – Musterlösung Sensing-Auflösung (326–329)**
- **Modellwahl:** monostatisches System (Senden und Empfangen am selben Ort), idealisiertes Bandbreitenmodell mit Δτ ≈ 1/B.
- **Rechenweg:**
  1. Hin- und Rückweg: τ = 2R/c
  2. Entfernungsänderung → Laufzeitänderung: Δτ = 2ΔR/c
  3. Zeitliche Auflösung im idealen Modell: Δτ ≈ 1/B
  4. Gleichsetzen: 2ΔR/c ≈ 1/B ⇒ ΔR ≈ c/(2B)
  5. 100 MHz: ΔR ≈ 3·10⁸ / (2·100·10⁶) m = **1,5 m**
  6. 1 GHz (zehnfache Bandbreite): ΔR ≈ **0,15 m**
- **Gültigkeitsgrenzen:** Die Rechnung beschreibt die idealisierte Trennbarkeit. Die Schätzgenauigkeit eines einzelnen Ziels hängt zusätzlich von Signalqualität, Verfahren und Umgebung ab.
- **Campus-Deutung:** Mit 100 MHz verschmelzen Roboter und Person, wenn sie weniger als ≈ 1,5 m hintereinander stehen.

---

**Formelkarten in Kurzform**

| Formel | Wann | Einheiten | Falle / Grenze |
|---|---|---|---|
| τ = 2R/c ⇔ R = c·τ/2 | Entfernung aus Echolaufzeit (monostatisch) | τ in s, c = 3·10⁸ m/s → m | Faktor 2 vergessen; Doppler monostatisch ebenfalls doppelt: f_D = 2v/λ. Bistatisch: Summe der Wege |
| ΔR ≈ c/(2B) | Können zwei Ziele getrennt werden? | B in **Hz** → m | MHz nicht umgerechnet; Faktor 2; Auflösung ≠ Genauigkeit. Ideal: rechteckige Bandbelegung (sinc²), gleich starke Ziele, keine Mehrwege |
| σ_R ≈ ΔR/√(2·SNR) *(Zusatz, nicht auf den Folien)* | Streuung der Entfernung eines **einzelnen** Ziels | SNR linear → m | Gilt nicht bei verschmolzenen Zielen: Dann ist die Messung genau, aber falsch |

**Begriffskarte ISAC (Kurzform):** Integrated Sensing and Communication. Kommunikation und Umfelderfassung teilen sich Signale, Hardware oder Ressourcen. Ausgewertet werden Laufzeit (→ Entfernung) und Doppler (→ Bewegung) der Echos. Zielkonflikte: Ressourcen, Interferenz, Privatsphäre. Stand 2026: IMT-2030-Szenario und Forschung, noch keine Norm.
