# KP08 – Antennen und MIMO (Folien 181–205) · Zusammenfassung

**Roter Faden:** Mit denselben Antennen kann man **bündeln** (Reichweite), **mehrere Ströme senden** (Rate) oder **absichern** (Robustheit). Welches Ziel geht, entscheidet der **Kanal**, nicht die Antennenzahl. Der Mast erfährt es über die **CSI-Rückmeldung**.

## 1. Bündeln: Gewinn und Phasensteuerung (A1)
- Gewinn heißt Bündelung, nicht Verstärkung: Die Energie wird nur räumlich umverteilt. Gleiche Fläche bei höherer Frequenz ergibt mehr Gewinn (∝ 1/λ²).
- Ein Array aus N Elementen mit einer Phasenrampe Δφ addiert die Beiträge am Ziel gleichphasig (Zeigerbild). So schwenkt der Strahl elektronisch.
- Gewinn in Hauptrichtung 10·lg N, Strahlbreite ≈ 100°/N. Elementabstand d ≤ λ/2, sonst entstehen Gitterkeulen. Unter λ/2 bestimmt die Plattenbreite den Gewinn (Kopplung).

## 2. Trennen: Matrixkanal und Rang (A2)
- Bei MIMO hört jede Empfangsantenne eine Mischung aller Ströme: y = H·x + n. Die Spalte j von H ist der **Fingerabdruck** von Strom j.
- Höchstens rank(H) ≤ min(N_t, N_r) Layer. Parallele Spalten bedeuten Rang 1.
- Entmischen mit H⁻¹ (Zero-Forcing als Matrix): Exakt nur ohne Rauschen. Kleines det (ähnliche Fingerabdrücke) verstärkt das Rauschen stark.

## 3. Zählen: Singulärwerte und Kapazität (A3)
- Die SVD H = U·Σ·Vᴴ zerlegt den Kanal in parallele Rohre der Stärke σᵢ: V präcodiert am Sender, Uᴴ kombiniert am Empfänger. Bild: Kreis wird Ellipse.
- Für jedes Rohr gilt Shannon, die Kapazitäten addieren sich, die Leistung wird geteilt.
- Zwei Ströme lohnen sich nur bei ausreichend starkem σ₂ und hohem SNR (Verhältnis → ×2). Bei schwachem σ₂ oder niedrigem SNR ist es besser zu bündeln.

## 4. Absichern und Melden: Diversität, MU-MIMO, CSI (A4)
- Diversität: dieselbe Info über unabhängig schwankende Pfade. MRC addiert die SNRs, braucht Antennenabstand ≳ λ/2 (in der Halle) und bringt keinen zusätzlichen Strom.
- MU-MIMO: mehrere Geräte auf denselben Ressourcen, wenn sie räumlich trennbar sind und gute CSI vorliegt. Ergänzt OFDMA um die Raumdimension.
- CSI-Kreislauf: Referenzsignal → UE misst → Bericht (RI = Layer, PMI = Präcoder, CQI → MCS) → Scheduler entscheidet → Daten.
- **Hoher Pegel ≠ hoher Rang.** Rang 1 kann von der Physik kommen (Korrelation, schwaches σ₂, Interferenz) oder vom System (Gerät, Konfiguration, Scheduler). Zu jeder Ursache gehört eine unterscheidende Messung.

## Formelsammlung

| Formel | Wann | Einheiten / Größen |
|---|---|---|
| G = 4π·A_eff/λ² | Gewinn **einer** Antenne mit bekannter Fläche | A in m², λ in m; dBi = 10·lg G |
| Δφ = −2π·(d/λ)·sin θ₀ | Phasenschritt für die Strahlrichtung θ₀ | d/λ ohne Einheit; θ₀ ab Lot; Ergebnis in rad (·180/π → Grad) |
| AF(θ) = Σ wₙ·e^(j2πn·d·sinθ/λ); G_Array = 10·lg N | Richtwirkung eines Arrays; Gewinn bei gleicher Gesamtleistung | N Elemente; gilt bis d = λ/2 |
| Strahlbreite ≈ 100°/N; Fernfeld ab ≈ 2D²/λ | Faustregeln Array | D = Plattenbreite in m |
| y = H·x + n | jeder MIMO-Link | H: N_r × N_t; hᵢⱼ = Empfänger i ← Sender j; ein H pro Unterträger |
| L ≤ rank(H) ≤ min(N_t, N_r) | maximale Layerzahl | Rang = Zahl unterscheidbarer Spalten |
| H⁻¹ = 1/(ad−bc)·[[d, −b], [−c, a]]; x̂ = x + H⁻¹·n | Entmischen 2×2 | det = Fläche zwischen den Spalten |
| H = U·Σ·Vᴴ | nutzbare Ströme und ihre Stärke | σ₁ ≥ σ₂ ≥ 0; SNRᵢ ∝ σᵢ² |
| C/B = Σ log₂(1 + σᵢ²·pᵢ·ρ) | Kapazität paralleler Rohre | ρ linear; Σpᵢ = 1; bit/s/Hz |
| MRC: z = hᴴ·y, SNR = Σ SNRᵢ | Diversität mit mehreren Empfangsantennen | SNR linear addieren |

## Typische Fallen
- **10·lg vs. 20·lg:** Gewinn und SNR sind Leistungen (10·lg). Array-Gewinn bei gleicher Gesamtleistung 10·lg N, nicht 20·lg N.
- **dB vs. linear:** SNRs linear addieren (6 + 6 dB ≈ 9 dB); ρ im log₂ immer linear („ρ = 5“, nicht „5 dB“).
- **σ ist ein Amplitudenfaktor:** halbes σ heißt −6 dB SNR, nicht −3 dB.
- **Δφ ≠ θ₀:** θ₀ ist die Richtung (Eingabe), Δφ die Phase pro Element (Ergebnis). θ₀ wird ab dem Lot gemessen.
- **Modellwahl:** G = 4π·A/λ² gilt für eine Antenne mit bekannter Fläche; für ein Array nimmt man 10·lg N.
- **Inverse:** den Faktor 1/det nicht vergessen und immer die Probe machen (kommt x wieder heraus?).
- **Indizes:** hᵢⱼ heißt Empfänger i ← Sender j (Zeile = Empfänger).
- **Begriffe:** ähnliche Fingerabdrücke = korreliert (nicht orthogonal); Antennenzahl ≠ Layerzahl; Pegel ≠ Rang; RI ist ein Symptom, keine unterscheidende Messung.
- **Grenzen konkret statt Liste:** eine Grenze mit Zahl, bezogen auf die Situation (z. B. Fernfeld ≈ 10 m bei 64 cm Platte).
