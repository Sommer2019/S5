### Abschnitt 1 – Folien 23–27: Energiespeicher Kondensator und Spule

**F1: Gleiche Ladung auf 2 pF und auf 1 pF – wo ist die Spannung höher, und um welchen Faktor?**
→ Bei 1 pF, weil der Tankboden kleiner ist. Die Spannung ist **doppelt** so hoch. ✏️ *Korrektur: doppelt, nicht 4-fach – u = q/C ist linear.*
➕ Bei gleicher Ladung ist auch die Energie nur doppelt so groß (W = ½·q·u, nur u verdoppelt sich).
➕ Bei gleicher *Spannung* trägt der 2-pF-Kondensator die doppelte Ladung (q = C·u).

**F2: Die Spannung wird verdreifacht. Wie ändert sich die Energie?**
→ 3² = **9-fach**, weil W_C = ½·C·u² quadratisch wächst.
➕ Physikalischer Grund: dreimal so viel Ladung, gegen dreimal so hohen Druck hineingepumpt → 3 × 3 = 9.
➕ Das ½ kommt daher, dass die Spannung beim Laden von 0 auf U steigt, im Mittel also U/2 beträgt.

**F3: Was ist das Problem beim ersten Campus-Prototyp, und warum lernen wir deshalb Schwingkreise?**
✏️ *Ergänzt (Frage war offen geblieben):* In der Simulation rechnet der Computer mit perfekten Soll-Samples. Im echten Gerät laufen sie durch analoge Bauteile (Filter, Anpassung, Verstärker), die das Signal verfälschen.
➕ Diese Bauteile beruhen auf **Resonanz**. Man muss verstehen, wie ein Schwingkreis Frequenzen auswählt und wie er sich zeitlich verhält.

**F4: Spule 2 nH, Strom ändert sich in 1 ns um 20 mA. Wie groß ist u_L?**
→ u_L = L·di/dt = 2·10⁻⁹ H · (20·10⁻³ A / 10⁻⁹ s) = 0,04 V = **40 mV**
➕ Ergebnis mit Vorsilbe angeben (40 mV statt 1/25 V). Einheiten: H · A/s = V.
➕ Plausibel: doppelte Stromänderung (20 statt 10 mA) → doppelte Spannung (40 statt 20 mV).

**Zwischenfrage: Strom, Spannung, Ladung sind mir nicht vertraut – gibt es ein Bild zum Nachschlagen?**
→ Spickzettel im Wasserbild (KP02_A1_Spickzettel_Wasserbild.png): Ladung = Wassermenge, Strom = Durchfluss, Spannung = Höhenunterschied, R = enges Rohr, C = Tank, L = Schwungrad; dazu Vorsilben und Fallen.

**Formelkarten (kurz)**
| Formel | Wann | Einheiten | Falle |
|---|---|---|---|
| u = q/C | Ladung ↔ Spannung | C, F, V | linear in q, kein Quadrat; bei fester Ladung u ∝ 1/C |
| i = C·du/dt | warum u nicht springt | A, F, V/s | Sprung bräuchte ∞ Strom |
| u_L = L·di/dt | warum i nicht springt | V, H, A/s | konstanter Strom → 0 V |
| W = ½Cu², ½Li² | gespeicherte Energie | J | 3× Spannung → 9× Energie |
