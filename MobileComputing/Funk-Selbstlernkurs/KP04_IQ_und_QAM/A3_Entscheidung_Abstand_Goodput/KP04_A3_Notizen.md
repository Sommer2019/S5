### Abschnitt 3 – Folien 85–86 + 91 + 95–97: Entscheiden und abwägen

**F1: Wo liegen bei normierter 16-QAM die Schwellen auf der I-Achse, und wann ist die Regel „nächster Punkt“ optimal?**
→ ✅ Bei 0 und ±2/√10 ≈ ±0,632, also in der Mitte zwischen den Pegeln. Optimal ist die Regel bei gleich wahrscheinlichen Symbolen und isotropem gaußschem Rauschen (AWGN).
- Falle „0 und ±2“: Das sind die Schwellen des unnormierten Gitters.
- Falle „±1/√10, ±3/√10“: Das sind die Punkte selbst und keine Grenzen.
- Falle „bei jedem Kanal“: Hat der Kanal das Signal gedreht oder gedämpft, passen die Kästchen erst nach einem Ausgleich (Entzerrung).

**F2: 16-QAM (d_min ≈ 0,632) → 64-QAM (d_min ≈ 0,309) bei gleicher mittlerer Leistung. Was folgt daraus?**
→ ✅ Der Abstand halbiert sich ungefähr. Für dieselbe Fehlerrate braucht man rund 6 dB mehr SNR und bekommt dafür 2 Bit mehr pro Symbol.
- Falle „3 dB“: d_min ist eine Amplitude, halbe Amplitude bedeutet 20·lg 2 ≈ 6 dB.
- Falle „Abstand viertelt sich“: Die vierfache Punktzahl verteilt sich auf 2 Achsen, pro Achse sind es doppelt so viele Stufen, also etwa der halbe Abstand.
- Falle „nichts ändert sich, weil normiert“: Gerade weil die mittlere Energie festgehalten wird, rücken die Punkte zusammen.

**F3 (Aufgabe Folien 95–97): 16-QAM mit r = ¾ gegen 64-QAM mit r = ½, gleiche Symbolrate und gleiche mittlere Sendeleistung. Informationsbits pro Symbol? Was fehlt für einen Goodput-Vergleich?**
- ➕ **Modellwahl:** Idealisierter Vergleich bei gleicher Symbolrate R_s und gleicher normierter mittlerer Leistung, zunächst ohne Overhead und ohne Fehler.
- **a)** m₁₆ = log₂(16) = 4 → b₁₆ = 4 · ¾ = **3 bit/Symbol**
  m₆₄ = log₂(64) = 6 → b₆₄ = 6 · ½ = **3 bit/Symbol**
  → Bei gleicher Symbolrate sind die idealisierten Informationsraten gleich: R₁₆ = R₆₄ = 3 · R_s (z. B. 30 Mbit/s bei 10 Msym/s).
- **b)** Es fehlt die Blockfehlerrate (BLER), um den Goodput G ∝ m · r · (1 − BLER) zu bestimmen. Für sie braucht man:
  - ➕ die **Kanalqualität** (SNR bzw. SINR am Ort des Roboters), denn die BLER ist keine feste Zahl,
  - ➕ die **Fehlerkurven** (BLER über SNR) für beide Kombinationen aus Modulation und Code-Rate,
  - ➕ den **Ressourcenaufwand** (Overhead, Referenzsignale, Kosten für Wiederholungen),
  - ➕ die **Dienstanforderungen** (für Live-Video zählt auch die Latenz, jede Wiederholung kostet Zeit).
  ✏️ *Korrektur: „64-QAM braucht deutlich sauberere Signale“ stimmt nur halb. Der Abstand ist zwar halb so groß (≈ 6 dB schlechter), aber der stärkere Code (r = ½) holt einen Teil davon wieder auf. Wer gewinnt, hängt vom SNR ab. Ohne diese Angaben gibt es keinen eindeutigen Gewinner.*
- ➕ **Gültigkeitsgrenzen:** Gleiche nominelle Informationsbits bedeuten nicht gleichen Goodput. Eine höhere QAM-Ordnung gewinnt nur, wenn ihre zusätzlichen Bits trotz Kanalfehlern nutzbar bleiben. In echten Systemen wählt die Linkadaption laufend Modulation und Code-Rate anhand der gemessenen Kanalqualität.

#### Formelkarten (Kurzform)
| Formel | Wann | Einheiten | Falle |
|---|---|---|---|
| ŝ = arg min \|r − s\|²; 16-QAM-Schwellen 0, ±2/√10 | gestörten Empfangswert einem Symbol zuordnen | ohne Einheit (normiert) | normierte und unnormierte Schwellen nicht mischen; optimal nur bei AWGN und gleich wahrscheinlichen Symbolen |
| d²_min = 6/(M − 1) → QPSK 1,414 · 16-QAM 0,632 · 64-QAM 0,309 · 256-QAM 0,153 | Robustheit von Modulationen vergleichen | ohne Einheit | nur bei normierter quadratischer QAM; ×4 Punkte → ½ Abstand → ≈ +6 dB SNR (nicht 3 dB) |
| b = log₂M · r; R = R_s · log₂M · r | Informationsbits bzw. Informationsrate | bit/Symbol; bit/s | r = Informationsanteil (¾ Info, ¼ Schutz) |
| G ∝ m · r · (1 − BLER) | Lohnt sich ein Verfahren? | bit/Symbol bzw. bit/s | BLER hängt von SNR, Kanal und Code ab; ∝ heißt: R_s und Overhead fehlen noch |
