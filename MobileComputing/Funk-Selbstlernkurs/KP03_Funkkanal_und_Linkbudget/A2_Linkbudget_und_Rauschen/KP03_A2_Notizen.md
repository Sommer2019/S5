### Abschnitt 2 – Folien 52–56: Linkbudget und Rauschen

**F1: Am Roboter kommen −65 dBm an, der Rauschpegel liegt bei −91 dBm. Welche SNR-Rechnung ist korrekt?**
→ ✅ −65 dBm − (−91 dBm) = **26 dB**
Warum die Fallen falsch sind: „26 dBm“: dBm − dBm ergibt ein Verhältnis, also dB. „−65 dBm + (−91 dBm)“: Zwei dBm-Werte werden nie addiert. „−65 / −91“: dB-Werte teilt man nicht, die Division passiert nur bei linearen Werten in mW.

**F2: Die Bandbreite wird von 40 auf 80 MHz verdoppelt. Was passiert mit dem Rauschpegel?**
→ ✅ Er steigt um etwa **3 dB**, denn 10·log₁₀(2).
Warum die Fallen falsch sind: „6 dB“ wäre 20·log, das gilt für Größen im Quadrat wie den Abstand. „Bleibt gleich, weil −174 dBm/Hz konstant ist“: Das ist die Dichte, eingesammelt wird aber über doppelt so viele Hertz. „Halbiert sich“: Das Rauschen verteilt sich nicht, jedes Hertz bringt seinen eigenen Anteil mit.

**F3: Was bedeutet ein Antennengewinn von 6 dBi?**
→ ✅ Die Antenne bündelt: In der Hauptrichtung kommt etwa 4-mal so viel Leistung pro Fläche an wie beim isotropen Strahler, in anderen Richtungen weniger.
Warum die Fallen falsch sind: „Erzeugt 6 dB Leistung“: Eine Antenne erzeugt nichts, sie verteilt nur um. „Strahlt mit 6 dBm“: dBm wäre ein absoluter Pegel. „6 dB besser als ein Dipol“: Das wäre dBd, und 0 dBd ≈ 2,15 dBi.

**F4a: Hinter der Ecke bleibt etwa 1 dB Reserve. Wie ändert sich die Reserve, wenn die Bandbreite von 40 auf 20 MHz halbiert wird?**
→ **+3 dB**. Bei halber Bandbreite halbiert sich die Rauschleistung, der Rauschpegel sinkt also um 3 dB (von −91,0 auf −94,0 dBm). Das Signal bleibt gleich, weil die Basisstation dieselbe Gesamtleistung sendet, und die Reserve steigt auf etwa 4 dB.
✏️ *Korrektur: Halbiert wird die Rauschleistung in mW, nicht der Pegel in dBm. Der Pegel sinkt um 3 dB.*

**F4b: Wie ändert sich die Reserve mit einer Roboter-Antenne mit 3 dBi statt 0 dBi?**
→ **+3 dB**, aber nur, wenn die Antenne in Richtung Basisstation zeigt.
➕ Warum Gewinn auch beim Empfangen hilft: Antennen sind reziprok, sie verhalten sich beim Senden und Empfangen gleich. 3 dB Gewinn bedeuten in der Hauptrichtung die doppelte wirksame Fangfläche, also einen doppelt so großen Eimer und damit doppelt so viel eingefangene Leistung. In den anderen Richtungen ist die Fangfläche kleiner.

**F4c: Was gibt man bei Idee a) auf, und worauf muss man bei Idee b) achten?**
→ a) Kleinere Bandbreite bedeutet bei sonst gleichen Werten eine geringere Datenrate. b) Die Antenne ist direktional. Dreht sich der Roboter von der Quelle weg, funktioniert sie nicht mehr gut.
➕ a) Die Bandbreite begrenzt die Symbolrate (Abtasttheorem, KP1): Halbe Bandbreite ergibt etwa die halbe Datenrate. Die +3 dB SNR gleichen das nur logarithmisch aus, Genaueres folgt mit Shannon.
➕ b) Weggedreht kann die Richtantenne sogar schlechter sein als ein 0-dBi-Rundstrahler. Eine Lösung aus der Praxis ist, vertikal zu bündeln, also flach rundum zum Horizont, wie ein Dipol mit etwa 2 dBi. Eine andere ist, zwischen mehreren Antennen umzuschalten oder Beamforming zu nutzen (Kapitel über Antennen und MIMO).

---

**Formelkarten (Kurzform)**

- **Frequenzvergleich (Herleitung)** `ΔL = 20·log₁₀(f₂/f₁)`
  - Wann: zwei Freiraumformeln bei gleichem Abstand und gleichen Gewinnen voneinander abziehen.
  - Einheiten: beide Frequenzen in derselben Einheit, Ergebnis in dB.
  - Falle: Das Ergebnis ist ein Verlustunterschied und kein Pegel.

- **Linkbudget** `P_r = P_t + G_t + G_r − L_Pfad − L_sonst`
  - Wann: um zu berechnen, wie viel Leistung am Empfänger ankommt.
  - Einheiten: P_t und P_r in dBm, G in dBi, L in dB.
  - Falle: Zwei dBm-Werte nie addieren (dBm ± dB = dBm, dBm − dBm = dB). Antennengewinn ist Bündelung, keine zusätzliche Leistung.

- **Rauschpegel** `N ≈ −174 + 10·log₁₀(B/1 Hz) + NF`
  - Wann: um den Hintergrund zu bestimmen, gegen den sich das Signal durchsetzen muss.
  - Einheiten: B in Hz, NF in dB, N in dBm. −174 dBm/Hz gilt bei etwa 290 K.
  - Falle: B in MHz eingesetzt. 10·log statt 20·log, doppelte Bandbreite ergibt +3 dB. −174 ist eine Dichte.

- **SNR und Reserve** `SNR = P_r − N`, `Reserve = P_r − (N + SNR_benötigt)`
  - Wann: um zu prüfen, ob der Link für einen Dienst reicht.
  - Einheiten: Pegel in dBm, Ergebnis in dB.
  - Falle: Das SNR ist ein Verhältnis und wird in dB angegeben, nicht in dBm. Bei fremden Sendern zählt das SINR, und Interferenz und Rauschen werden in mW addiert.
