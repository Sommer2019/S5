# KP02 – Schwingkreise und HF-Technik (Folien 23–47) · Zusammenfassung

**Roter Faden:** Der erste Campus-Prototyp funktioniert in der Simulation, am echten Funkgerät wird das Signal schlechter. Filter, Anpassung und Verstärker sind Teil des Problems. Sie beruhen auf Schwingkreisen: Die wählen Frequenzen aus, brauchen dafür aber Zeit.
**Leitfrage:** Warum kann ein stärker selektives Filter unser Nutzsignal verschlechtern?
→ Hohes Q heißt **schmal und langsam** (Δf · τ = 1/π). Das Filter dämpft die Ränder des eigenen Kanals, klingt ins nächste Symbol nach (ISI) und verschmiert über ungleiche Gruppenlaufzeit. Bei hoher QAM-Ordnung liegen die Punkte dichter, deshalb kippt derselbe Fehler öfter eine Entscheidung.

## Themenblöcke

1. **Speichern (A1, 23–27):** Kondensator = Tank (Energie im elektrischen Feld, u springt nicht), Spule = Schwungrad (Energie im Magnetfeld, i springt nicht). u = q/C ist linear, die Energie wächst mit dem Quadrat. Bei GHz zählen pF, nH und parasitäre Effekte von Leitungen.
2. **Schwingen (A2, 28–36):** Im LC-Ring pendelt die Energie zwischen C und L. Die Spule trägt über den Ausgleich hinaus, deshalb schwingt der Kreis. Nur eine Frequenz erfüllt die Maschenregel: ω₀ = 1/√(LC). Die Energie im Kondensator schwingt doppelt so schnell wie q. Aufgabe: 2 nH und 1 pF → 3,56 GHz, ein idealer Richtwert, Parasiten verschieben ihn nach unten.
3. **Dämpfen (A3, 37–42):** R macht Wärme, die Amplitude klingt mit e^(−αt) ab. Die Güte Q bestimmt gleichzeitig die Bandbreite Δf = f₀/Q und die Ein-/Ausschwingzeit τ = Q/(πf₀). Die Resonanzkurve zeigt den eingeschwungenen Zustand bei Dauerton. Aufgabe: 100 MHz, Q = 50 → 2 MHz und 159 ns; bei Q = 100 → 1 MHz und 318 ns.
4. **Funkkette (A4, 43–47):** Fehlanpassung reflektiert |Γ|² der Leistung, Anpassnetzwerke aus L und C wirken nur um eine Frequenz. Der Mischer erzeugt Summe und Differenz, das Filter wählt die Zwischenfrequenz; die Spiegelfrequenz muss vorher weg. Heruntermischen spart Güte (20-MHz-Kanal: Q 175 bei 3,5 GHz vs. Q 5 bei 100 MHz). Filter vor der QAM-Entscheidung: drei Verzerrungswege, PA-Reserve kostet Effizienz, kein Optimum ohne Anforderungen.

## Formelsammlung

| Formel | Wann | Einheiten |
|---|---|---|
| u = q/C; i = C·du/dt | Kondensator: Ladung ↔ Spannung, warum u nicht springt | C, F, V |
| u_L = L·di/dt | Spule: warum i nicht springt | H, A/s → V |
| W_C = ½·C·u²; W_L = ½·L·i² | gespeicherte Energie | J |
| ω₀ = 1/√(LC); f₀ = ω₀/(2π) | Eigen-/Resonanzfrequenz | H·F = s² → rad/s → Hz |
| W_C + W_L = konst. | Energieaustausch (ideal) | J |
| α = R/(2L) = ω₀/(2Q); Amplitude ∝ e^(−αt) | Abklingen | 1/s |
| Q = ω₀L/R = f₀/Δf | Güte, Bandbreite (−3 dB) | ohne Einheit; Hz |
| τ_A = 2Q/ω₀ = Q/(π·f₀); Δf·τ_A = 1/π | Ein-/Ausschwingzeit, Kontrolle | s |
| Γ = (Z_L − Z₀)/(Z_L + Z₀); \|Γ\|² | Reflexion (Amplitude, Leistung) | Ω → ohne Einheit |
| Z_L = ωL; Z_C = 1/(ωC) | Frequenzabhängigkeit von L und C | Ω |
| cos a·cos b = ½[cos(a−b) + cos(a+b)] | Mischer-Ausgang | Hz |

**Rechenwege (Beispiele):**
- *Resonanzfrequenz:* LC = 2·10⁻⁹ · 1·10⁻¹² = 2·10⁻²¹ s² → √ = √20·10⁻¹¹ ≈ 4,47·10⁻¹¹ s → ω₀ ≈ 2,24·10¹⁰ rad/s → f₀ = ω₀/2π ≈ **3,56 GHz**.
- *Güte:* f₀ = 100 MHz, Q = 50 → Δf = **2 MHz**; τ_A = 50/(π·10⁸) ≈ 1,59·10⁻⁷ s = **159 ns** (≈ 16 Perioden à 10 ns).
- *Reflexion:* 50 Ω → 75 Ω: Γ = 25/125 = 0,2 → |Γ|² = **4 %**, Ankunft 96 % ≈ −0,18 dB.
- *Filter im Kanal:* 3,5 GHz, Q = 100 → Δf = 35 MHz = ±17,5 MHz; Kanal ±50 MHz → 2 × 32,5 = **65 MHz** gedämpft. Kanal passt erst bei Q ≤ 35.

## Typische Fallen

- **ω und f:** ω₀ in rad/s, f₀ in Hz – Faktor 2π (sonst ≈ 6,3-fach falsch).
- **Exponenten und Präfixe:** 10⁻⁹ · 10⁻¹² = 10⁻²¹ (Vorzeichen!); 10⁻⁷ s = 100 ns, nicht ms. Vor der Wurzel den Exponenten gerade machen.
- **Quadrat nur bei Energie und Leistung:** u = q/C ist linear; W ∝ u²; |Γ|² statt Γ.
- **Amplitude oder Leistung:** nach τ 36,8 % Amplitude, aber 13,5 % Energie; Δf bezieht sich auf die Leistung (−3 dB).
- **Wurzel bei f₀:** +10 % C ≈ −5 % f₀; halbe Frequenz braucht 4-faches L oder C.
- **Bandbreite um die Mitte:** Δf ist die ganze Breite → ±Δf/2 mit ±Kanalbreite/2 vergleichen.
- **Q doppelt belegt:** Q = Güte (ohne Einheit), q/Q₀ = Ladung.
- **„Hohe Güte ist immer besser“:** falsch – schmal und langsam.
- **Mischer:** erzeugt immer zwei Frequenzen; filtert nicht selbst; Spiegelfrequenz vor dem Mischer entfernen.
- **Gruppenlaufzeit:** konstante Verzögerung ist harmlos, nur ungleiche verzerrt.
- **Gültigkeit:** ideale, lineare Bauteile; Parasiten, frequenzabhängige Verluste (Skin-Effekt) und Last verschieben f₀ und senken Q. Ergebnisse sind Richtwerte, keine Hardwareauslegung.
