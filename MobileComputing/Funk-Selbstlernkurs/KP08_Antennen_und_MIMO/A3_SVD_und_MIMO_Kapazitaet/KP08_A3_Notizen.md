### Abschnitt 3 – Folien 195–198: Singulärwertzerlegung und MIMO-Kapazität

**F1 (Quiz): σ₁ = 1, σ₂ = 0,5, gleiche Leistung. Wie viel schwächer ist das SNR auf Mode 2?** → **Ein Viertel, −6 dB ✅**
σ ist ein Amplitudenfaktor, das SNR eine Leistung, also zählt σ² = 0,25 → 10·lg 0,25 = −6 dB.
Fallen: „halb, −3 dB“ (σ wie eine Leistung behandelt) · „−1,5 dB“ (geraten) · „gleich“ (gleiche Sendeleistung ≠ gleiches SNR, weil das Rohr dünner ist).

**F2 (Quiz): Was macht die Präcodierung V?** → **Sie wählt die Senderichtungen so, dass jeder Datenstrom genau in ein eigenes Rohr (Mode) geht ✅**
Fallen: „verstärkt“ (V verteilt nur um, erzeugt keine Leistung) · „entmischt am Empfänger“ (das macht Uᴴ) · „misst den Kanal“ (das machen Referenzsignale, die Messung ist Voraussetzung für V).

**F3 (Quiz): Niedriges SNR, schwacher zweiter Mode. Was bringt mehr?** → **Die ganze Leistung auf den stärksten Mode, also ein gebündelter Strom ✅**
Die halbe Leistung kostet den starken Mode mehr, als der schwache bringt. Wasserfüllen gibt Mode 2 dann nichts.
Fallen: „gleich aufteilen“ (genau das kostet) · „hängt nur von der Antennenzahl ab“ (entscheidend sind Rang und σ) · „dritter Strom“ (bei 2×2 unmöglich).

**Aufgabe: MIMO-Kapazität im Lehrmodell**
Gegeben: zwei orthogonale Einheitskanäle (σ₁ = σ₂ = 1), gleiche Leistungsverteilung, lineares Gesamt-SNR ρ = 10.

*Modellwahl:* zwei unabhängige, parallele Rohre (wie nach der SVD), Shannon pro Rohr bei reinem Rauschen (AWGN), feste Gesamtleistung, gleich aufgeteilt.

1. Normierung: ρ = 10, gleich verteilt → **ρ₁ = ρ₂ = 5 (linear)**
   ✏️ *Korrektur: Nicht „5 dB“. ρ ist linear gegeben, die Hälfte ist linear 5 (≈ 7 dB). 5 dB wären linear nur 3,16 und würden ein falsches Ergebnis liefern.*
2. Pro Rohr: Cᵢ/B = log₂(1 + 5) = log₂(6) ≈ 2,58 bit/s/Hz
3. Beide Rohre: **C_MIMO/B = 2·log₂(6) ≈ 5,17 bit/s/Hz** ✅
4. Ein Kanal mit der ganzen Leistung: **C_SISO/B = log₂(1 + 10) = log₂(11) ≈ 3,46 bit/s/Hz** ✅
5. **Δ(C/B) ≈ 1,71 bit/s/Hz**, **C_MIMO/C_SISO ≈ 1,49 (+50 %)** ✅. Das Ergebnis bleibt pro Hz, weil keine Bandbreite gegeben ist. Das Verhältnis hat keine Einheit.
6. Grenzen: Die Verbesserung beruht auf zwei orthogonalen, ausreichend starken Kanälen und der gewählten Normierung ✅
   ➕ Konkret: Reale Antennen sind oft korreliert, σ₂ ist dann deutlich kleiner als σ₁, und der Gewinn schrumpft oder kehrt sich um. Der Sender braucht Kanalkenntnis für die Präcodierung. Das Ergebnis ist eine Shannon-Obergrenze, keine Nutzdatenrate.

➕ **Abhängigkeit vom SNR** (gleiche Rechnung, anderes ρ):

| ρ linear | 2 Rohre | 1 Rohr | Verhältnis |
|---|---|---|---|
| 1 (0 dB) | 1,17 | 1,00 | ×1,17 |
| 10 (10 dB) | 5,17 | 3,46 | ×1,49 |
| 1000 (30 dB) | 17,9 | 9,97 | ×1,80 |

Bei hohem SNR geht das Verhältnis gegen ×2 (Zahl der Rohre), bei niedrigem SNR bringt der zweite Strom kaum etwas. Am Zellrand bündelt man also eher, nah am Mast nutzt man mehrere Layer.

**Antwort auf die Präsenzfrage des Kapitels:** Ein zusätzlicher Layer ist tragfähig, wenn **σ₂ groß genug** ist und das SNR stimmt, nicht wenn viele Antennen da sind.

#### Formelkarten A3 (Kurzform)

| Formel | Wann | Einheiten / Größen | Falle |
|---|---|---|---|
| H = U·Σ·Vᴴ | Wie viele nutzbare Ströme, wie stark? | σ₁ ≥ σ₂ ≥ 0 ohne Einheit; Zahl der σ > 0 = Rang; V = Präcoder (Sender), Uᴴ = Kombinierer (Empfänger) | σ ist ein Amplitudenfaktor: SNR ∝ σ², halbes σ = −6 dB; Sender braucht Kanalkenntnis |
| C/B = Σ log₂(1 + σᵢ²·pᵢ·ρ) | Lohnen sich mehrere Ströme, wie viel? | ρ **linear**; Σpᵢ = 1; Ergebnis in bit/s/Hz (× B für bit/s) | dB statt linear; log₁₀ statt log₂; Leistungsteilung vergessen (50/50 = −3 dB pro Rohr); Obergrenze ≠ Nutzdatenrate |

Merkbild: **Kreis wird Ellipse.** Die Halbachsen sind die Rohrstärken σ. Rund heißt zwei gute Rohre (Multiplexing lohnt), flach heißt ein gutes Rohr (bündeln), ein Strich heißt Rang 1.
