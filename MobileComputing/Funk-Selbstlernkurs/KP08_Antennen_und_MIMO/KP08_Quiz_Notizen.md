# KP08 – Abschlussquiz Antennen und MIMO

**1. Eine Antennenplatte ist 30 cm breit, f = 3,5 GHz, Elementabstand λ/2. Wie viele Elemente passen in eine Zeile?**
- 7 (Lücken gezählt statt Elemente: 30 cm / 4,29 cm ≈ 7 Lücken, also 8 Elemente)
- **8 ✅** (λ = 8,57 cm, d = 4,29 cm, 7 Lücken + 1)
- 3 (mit λ statt λ/2 gerechnet)
- 70 (Einheiten vermischt, z. B. cm und mm)

**2. Das Array soll den Strahl auf θ₀ = +30° schwenken, d = λ/2. Welcher Phasenschritt Δφ?**
- **−90° ✅** (−2π · 0,5 · sin 30° = −π/2)
- +90° (Vorzeichen der Formel vergessen)
- −45° (Faktor 2 in 2π vergessen)
- −1,57° (Bogenmaß −1,57 rad als Grad gelesen)

**3. Ein Array mit 32 Elementen, gleiche Gesamtleistung. Gewinn in Hauptrichtung gegenüber einem Element?**
- **≈ 15 dB ✅** (10·lg 32)
- ≈ 30 dB (20·lg N, gilt nur bei 32-facher Gesamtleistung)
- 32 dB (Faktor direkt als dB geschrieben)
- 3,2 dB (Faktor durch 10 statt Logarithmus)

**4. Der Strahl soll auf 40° schwenken. Bei welchem Elementabstand droht eine Gitterkeule?**
- 0,25 λ (unkritisch, aber Kopplung)
- 0,4 λ (unkritisch)
- 0,5 λ (unkritisch: 0,5 · (1 + sin 40°) ≈ 0,82 < 1)
- **0,8 λ ✅** (0,8 · (1 + sin 40°) ≈ 1,31 ≥ 1, also zweite gleich starke Keule)

**5. Kanalmatrix H = [[2, 1], [4, 2]]. Was gilt?**
- Rang 2, weil alle vier Einträge ≠ 0 sind (Einträge ≠ 0 sagen nichts über den Rang)
- det = 8, gut invertierbar (Rechenfehler: 2·2 − 1·4 = 0)
- Invertierbar, nur mit etwas mehr Rauschen (das gilt für kleines, nicht für det = 0)
- **det = 0, Spalten parallel → Rang 1, nur 1 Layer ✅** (Spalte 2 = ½ · Spalte 1)

**6. Die SVD liefert σ₁ = 2 und σ₂ = 0,2. Wie viel schwächer ist das SNR auf Mode 2 bei gleicher Leistung pro Mode?**
- 10 dB (σ-Verhältnis 10 wie eine Leistung behandelt)
- **20 dB ✅** (σ² -Verhältnis 100 → 10·lg 100)
- 6 dB (Faustregel für halbes σ falsch übertragen)
- 1,8 dB (Differenz 2 − 0,2 als dB gelesen)

**7. Zwei gleich starke, orthogonale Einheitsrohre, Gesamt-SNR ρ = 100 (linear), Leistung 50/50. C/B?**
- 6,66 bit/s/Hz (log₂(101): nur ein Rohr)
- **≈ 11,3 bit/s/Hz ✅** (2 · log₂(1 + 50))
- ≈ 13,3 bit/s/Hz (2 · log₂(101): Leistung nicht geteilt)
- ≈ 6,9 bit/s/Hz (ρ in dB eingesetzt: 2 · log₂(1 + 20/2))

**8. Beide Roboter-Antennen haben gerade 10 dB SNR. SNR nach MRC?**
- 20 dB (dB-Werte addiert)
- 10 dB (keinen Gewinn angenommen)
- **13 dB ✅** (10 + 10 = 20 linear → 10·lg 20 ≈ 13 dB)
- 11,5 dB (geraten)

**9. Die zwei Roboter-Antennen sitzen nur 1 cm auseinander (3,5 GHz, λ ≈ 8,6 cm). Was bringt MRC?**
- Die Aussetzer halbieren sich auf jeden Fall (nur bei unabhängigen Pfaden)
- Maximale Diversität, weil die Antennen nah am selben Ort messen (genau umgekehrt)
- Sicher Rang 2 (Diversität ≠ Multiplexing; dicht = korreliert = eher Rang 1)
- **Hohe Korrelation: kaum weniger Aussetzer, im Wesentlichen nur ≈ +3 dB mehr Pegel ✅** (1 cm ≈ 0,12 λ ≪ λ/2)

**10. Ein UE meldet im CSI-Bericht RI = 2, bekommt aber dauerhaft nur 1 Layer. Wo suchst du zuerst?**
- Antennenkorrelation im Kanal (das UE sieht ja zwei brauchbare Richtungen)
- Interferenz durch Nachbarzellen (dann würde das UE selbst RI = 1 melden)
- Das Gerät kann nur 1 Layer (dann würde es kaum RI = 2 melden)
- **System: Netzkonfiguration bzw. Scheduler, also gemeldetes RI mit den zugeteilten Layern und der Zellenlast vergleichen ✅**
