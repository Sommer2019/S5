### Abschnitt 2 – Folien 79–84 + 87–90: 16-QAM bauen (Gitter, Normierung, Gray-Mapping)

**F1: Durch welchen Faktor teilt man die Koordinaten der 16-QAM (Pegel −3, −1, +1, +3, mittlere Energie 10), damit die mittlere Energie 1 wird?**
→ ✅ Durch √10, weil die Energie mit dem Quadrat der Amplitude wächst: a²·10 = 1 → a = 1/√10 ≈ 0,316.
- Falle „durch 10“: Das teilt die Amplitude durch 10 und die Energie durch 100, die Energie wäre dann 0,1.
- Falle „durch √5“: Damit normiert man nur eine Achse. I und Q zusammen hätten dann noch die Energie 2.
- Falle „durch 3“: Der größte Pegel hat nichts mit der mittleren Energie zu tun.

**F2: Welche Energie hat ein Eckpunkt der normierten 16-QAM, z. B. (3 + 3j)/√10?**
→ ✅ |s|² = (9 + 9)/10 = 1,8.
- Falle „1, weil normiert“: Die Normierung setzt nur den Mittelwert auf 1. Innen ist die Energie 0,2, am Rand 1,0, in den Ecken 1,8.
- Falle „18“: Das ist die Energie ohne Normierung.

**F3 (Aufgabe Folien 87–90): Welches normierte Symbol entsteht aus 0110? Betrag, Phase, Symbolenergie?**
- **Modellwahl:** 16-QAM mit Gray-Lehrmapping pro Achse (00 → −3, 01 → −1, 11 → +1, 10 → +3) und gleich wahrscheinlichen Symbolen.
- **Zerlegen:** 0110 → (01) für I, (10) für Q.
- **Tabelle:** 01 → I = −1, 10 → Q = +3.
- **Unnormiert:** s_roh = −1 + 3j, |s_roh|² = (−1)² + 3² = 10.
- **Normiert:** s = (−1 + 3j)/√10 ≈ −0,316 + 0,949j.
  ➕ Die √10 kommt aus der mittleren Energie des **ganzen Alphabets** und nicht aus diesem Punkt. Dass hier beides 10 ist, ist Zufall.
- **Betrag:** |s| = √((−1)² + 3²)/√10 = √(10/10) = **1**
  ✏️ *Korrektur: Ich hatte „|s|² = √(10/10)“ geschrieben. Die Wurzel gehört zum Betrag |s|, die Energie |s|² hat keine Wurzel. Hier ist beides 1, bei einer Ecke wäre |s| ≈ 1,342, aber |s|² = 1,8.*
- **Phase:** I < 0, Q > 0 → **2. Quadrant** (links oben). ✏️ *Korrektur: nicht Q4. Der 4. Quadrant liegt rechts unten (I > 0, Q < 0).*
  φ = 180° − arctan(3/1) = 180° − 71,6° ≈ **108,4°**
  ➕ Plausibel: Der Punkt liegt zwischen 90° und 180° und näher an der Q-Achse, weil |Q| > |I|.
- **Symbolenergie:** |s|² = 10/10 = **1**. Das ist ein Randpunkt, er hat zufällig die mittlere Energie. Das gilt nicht für jeden Punkt (innen 0,2, Ecken 1,8).
- ➕ **Gültigkeitsgrenzen:**
  - Es ist das ideale Sendesymbol ohne Rauschen, Kanal und Phasenfehler. Beim Empfänger liegt der Punkt verschoben und gedreht.
  - √10 gilt nur bei gleich wahrscheinlichen Symbolen.
  - Es ist ein Lehrmapping. Die 3GPP-Tabelle ordnet die Bits anders zu.

**Zwischenfrage: Von wo wird der Winkel gemessen?**
→ ➕ Immer von der **positiven I-Achse** (0°, nach rechts) aus, **gegen den Uhrzeigersinn** positiv. Der Taschenrechner liefert mit α = arctan(|Q|/|I|) nur den kleinen Dreieckswinkel (hier 71,6° zur negativen I-Achse). Je nach Quadrant gilt:
- 1. Quadrant (I+, Q+): φ = α
- 2. Quadrant (I−, Q+): φ = 180° − α
- 3. Quadrant (I−, Q−): φ = 180° + α (= −180° + α)
- 4. Quadrant (I+, Q−): φ = −α (= 360° − α)
- Den Taschenrechner auf DEG stellen.

#### Formelkarten (Kurzform)
| Formel | Wann | Einheiten | Falle |
|---|---|---|---|
| I, Q ∈ {−3, −1, +1, +3}, M = 4·4 = 16 | Punkt aus 4 Bits bestimmen (2 Bits für I, 2 Bits für Q) | ohne Einheit | Abstand 2, Gitter symmetrisch um 0 |
| E[I²] = (9+1+1+9)/4 = 5, E[\|s\|²] = 10 | Mittlere Energie vor der Normierung | ohne Einheit | Quadrate mitteln, nicht Beträge; nur bei gleich wahrscheinlichen Symbolen |
| s = (I + jQ)/√10 | Faire Normierung auf mittlere Energie 1 | ohne Einheit | durch √10, nicht 10; einzelne Punkte haben 0,2 / 1,0 / 1,8 |
| Gray: 00 → −3, 01 → −1, 11 → +1, 10 → +3 | Bits ↔ Achsenpegel | – | nicht binär zählen; Nachbarn unterscheiden sich in 1 Bit |
| \|s\| = √(I² + Q²), \|s\|² = I² + Q², φ ab +I-Achse | Betrag, Energie, Phase eines Symbols | φ in ° | Betrag ≠ Energie; Quadrant prüfen (arctan nur −90° bis +90°) |
