### Abschnitt 2 – Folien 186–194: Matrixkanal und 2×2-MIMO

**F1 (Quiz): Was beschreibt h₂₁?** → **Weg von Sendeantenne 1 zu Empfangsantenne 2 ✅**
Erster Index = Zeile = Empfänger, zweiter Index = Spalte = Sender.
Fallen: „Sender 2 → Empfänger 1“ (Indizes vertauscht, die häufigste Verwechslung) · „Summe beider Wege“ (jeder Eintrag ist genau ein Weg) · „2 → 2“ (das wäre h₂₂).

**F2 (Quiz): 4 Sendeantennen, 2 Empfangsantennen. Wie viele Layer höchstens?** → **2 ✅**
L ≤ rank(H) ≤ min(N_t, N_r) = min(4, 2) = 2. Der Empfänger hat nur 2 Gleichungen und kann höchstens 2 Unbekannte trennen.
Fallen: 4 (nur die Sendeseite gezählt) · 8 (Produkt) · 6 (Summe). Auch 2 gibt es nur, wenn die Spalten unterscheidbar sind.

**F3 (Quiz): Spalten von H fast parallel (freie Sicht, Antennen dicht). Was passiert beim Entmischen?** → **Die Inverse existiert, aber das Rauschen wird stark verstärkt ✅**
det ist klein, aber ≠ 0, also ist 1/det groß, und x̂ = x + H⁻¹·n bekommt viel Rauschen (im Widget ×90 ≈ +20 dB).
Fallen: „exakt“ (gilt nur ohne Rauschen) · „Inverse existiert nicht“ (erst bei exakt parallelen Spalten, det = 0) · „besser wegen hohem Pegel“ (Pegel hilft nicht, wenn beide Ströme denselben Fingerabdruck haben).

**Aufgabe 2×2-MIMO: H = [[1, 1/2], [1/2, 1]], x = (1, −1)**

*Modellwahl:* lineares MIMO-Modell y = H·x + n, flacher Kanal (z. B. ein OFDM-Unterträger), H bekannt und während des Blocks konstant, H quadratisch und invertierbar → Entmischen mit der Inversen (Zero-Forcing). Reelles Lehrbeispiel.

1. Als zwei Mischungen lesen: y₁ = x₁ + ½·x₂, y₂ = ½·x₁ + x₂
2. Einsetzen: y₁ = 1 − ½ = ½, y₂ = ½ − 1 = −½ → **y = (½, −½)** ✅
3. det H = 1·1 − ½·½ = **¾ ≠ 0 → invertierbar** ✅
4. Regel: [[a, b], [c, d]]⁻¹ = 1/(ad − bc) · [[d, −b], [−c, a]]
5. **H⁻¹ = 4/3 · [[1, −½], [−½, 1]]**
   ✏️ *Korrektur zum ersten Versuch: Der Faktor 1/det = 1/(3/4) = 4/3 fehlte. Ohne ihn kam x̂ = (¾, −¾) heraus, und das passt nicht zum gesendeten x.*
6. x̂₁ = 4/3 · (1·½ + (−½)·(−½)) = 4/3 · (½ + ¼) = 4/3 · ¾ = **1**
7. x̂₂ = 4/3 · ((−½)·½ + 1·(−½)) = 4/3 · (−¼ − ½) = **−1** → **x̂ = (1, −1) = x ✓** (Probe bestanden)
8. Mit Rauschen: **x̂ = x + H⁻¹·n**. Das Rauschen wird mit H⁻¹ multipliziert.
   ➕ Konkret: pro Strom Rauschleistung × (4/3)² · (1 + ¼) ≈ ×2,2 ≈ **+3,5 dB**, und die Rauschanteile beider Ströme sind danach korreliert. Exakte Rekonstruktion gilt also nur ohne Rauschen.

*Gültigkeitsgrenzen:*
1. **Flacher, konstanter Kanal:** ✅ Bei OFDM ist jeder Unterträger flach (schmaler als die Kohärenzbandbreite), also gibt es **ein H pro Unterträger**. H muss während des Blocks konstant bleiben. Bei schneller Bewegung braucht man zeitlich dichtere Piloten.
2. **H wird geschätzt:** ✅ Piloten messen H immer wieder.
   ➕ Ein Schätzfehler bedeutet Entmischen mit der falschen Inverse, also Übersprechen (Rest von Strom 2 in Strom 1). Bei kleinem det ist das besonders stark. Piloten kosten außerdem Ressourcen.
3. **Sender nicht mehr unterscheidbar:** ✅
   ➕ Präziser: Die Spalten von H (Fingerabdrücke) werden fast parallel, det wird klein, das Rauschen stark verstärkt. Hier mit det = ¾ sind es harmlose +3,5 dB, im Widget bei dichten Antennen +20 dB. Bei det = 0 ist der Rang 1, also nur 1 Layer, **egal wie hoch der Pegel ist**.

#### Formelkarten A2 (Kurzform)

| Formel | Wann | Einheiten / Größen | Falle |
|---|---|---|---|
| y = H·x + n | jeder MIMO-Link | x: N_t, y: N_r, H: N_r × N_t; hᵢⱼ = Empfänger i ← Sender j | Indizes vertauscht; ein H nur pro flachem Unterträger |
| L ≤ rank(H) ≤ min(N_t, N_r) | maximale Zahl der Layer | Rang = Zahl unterscheidbarer Spalten | Antennenzahl = Layerzahl; hoher Pegel = hoher Rang |
| H⁻¹ = 1/(ad − bc)·[[d, −b], [−c, a]]; x̂ = x + H⁻¹·n | Entmischen (2×2, det ≠ 0) | det = ad − bc = Fläche zwischen den Spalten | Faktor 1/det vergessen; Minus auf die falsche Diagonale; kleines det → große Rauschverstärkung |

Merkbild: **Spalte = Fingerabdruck eines Stroms.** Verschiedene Fingerabdrücke lassen sich trennen, ähnliche nur mit verstärktem Rauschen, gleiche gar nicht (Rang 1). Entmischen mit H⁻¹ ist das Matrix-Gegenstück zum Zero-Forcing Y/H aus KP6.
