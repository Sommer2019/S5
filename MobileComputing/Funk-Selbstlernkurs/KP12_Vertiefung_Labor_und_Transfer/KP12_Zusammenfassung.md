# KP12 – Vertiefung, Labor und Transfer (Folien 276–312): Zusammenfassung

**Leitfrage:** Mit welchem Versuch könnten wir unsere eigene Leistungszusage widerlegen? → Mit einem **Lasttest am Versorgungsrand, der Rate und Frist gleichzeitig misst**. Vorbereitet wird er durch normative Rechnung und kontrollierte Laborversuche. Widerlegbar ist eine Zusage nur, wenn Forderung, Annahmen und Quellen (bis zur Version) festgelegt sind.

## 1 Vom Bitbudget zum gültigen Transportblock (A1)
- Das **Bitbudget** N_info = N_RE·Q_m·r·ν ist nur ein Überschlag. Der Standard erlaubt nur feste **Blockgrößen (TBS)**.
- **Kleiner Zweig (N_info ≤ 3824 bit):** n = max(3, ⌊log₂ N_info⌋ − 6) → N′_info = max(24, 2ⁿ·⌊N_info/2ⁿ⌋) → **kleinster Tabellenwert ≥ N′_info** (TS 38.214, Tabelle 5.1.3.2-1). Im großen Zweig gilt stattdessen eine Formel.
- Der **CRC** (16 bit, über 3824 bit: 24 bit) kommt dazu und ist **keine Nutzinformation**.
- TBS pro Slot ist nur eine **Obergrenze** für die Rate: Wiederholungen, Zeitanteil und Header fehlen noch.

## 2 QAM unter Rauschen im Simulationslabor (A2)
- Normieren auf E[|s|²] = 1 (16-QAM: durch √10), **N₀ = 1/γ_s**, pro Achse σ² = N₀/2. Entscheiden auf den nächsten Punkt.
- Die Fehlerrate wird **gezählt** und streut (relativ ≈ ±2/√k). **0 Fehler ≠ fehlerfrei:** p < ≈ 3/N (Dreierregel, 95 %).
- Dokumentieren: Seed, N und k, **Energie- und Rauschkontrolle**. Ohne Energiekontrolle bleibt eine um 10 dB zu gute Kurve unbemerkt.

## 3 OFDM-Laborversuche: zu kurzes CP und Frequenzversatz (A3)
- **Eine** Größe ändern, ohne Rauschen und mit bekanntem Kanal. Der **Kontrollversuch** muss EVM ≈ 0 liefern, sonst steckt ein Programmfehler drin.
- **CP:** N_CP ≥ L_h − 1 (Taps mit direktem Pfad). Bei zu kurzem CP gilt Y = H·X nicht mehr (ISI + ICI), auch ohne Rauschen.
- **Kanalfaktor:** H[k] = 1 + a·e^(−j2πkd/N), |H| ≥ 1 − a. Der Echo-Zeiger dreht alle N/d Träger einmal herum.
- **CFO:** ε = Δf_Fehler/Δf. Eine gemeinsame Drehung von 360°·ε pro Nutzteil ist mit Piloten korrigierbar. Das **ICI ≈ 1 − sinc²(ε) bleibt**. Der Sampleindex muss fortlaufend sein.

## 4 Bandbreite dimensionieren und Uplink-Leistung (A4)
- R_Plan = n·R·(1 + Reserve), **B ≥ R_Plan / (η_eff·α_UL)**, Gegenprobe in Mbit/s.
- Abhilfe, wenn es nicht reicht: räumliche Wiederverwendung, mehr UL-Zeit, weniger Last, MU-MIMO. Mehr Spektrum gibt es am Campus kaum (3,7–3,8 GHz = 100 MHz).
- **Feste Sendeleistung:** γ₂/γ₁ = B₁/B₂, also Δγ = 10·lg(B₁/B₂). Die Shannon-Rate steigt trotzdem, aber **unterproportional** und mit Grenzwert γ₀B₀·log₂e.

## 5 Zuverlässigkeit und Entwurf einer Funkstrecke (A5)
- Duplikation: Ein Ausfall heißt, beide Wege fallen aus. **Nur bei Unabhängigkeit** gilt P(F) = p₁·p₂. Eine **gemeinsame Ursache** (Netzteil, Störer, Transport) wird addiert und dominiert schnell. Preis: doppelte Funklast.
- **Entwurf:** Dienstforderung vervollständigen (Frist, Ausfallrate, Messintervall, Lastfall). Physik und Ressourcen offenlegen. Dienstbudget mit HARQ, Transport, Kern und Anwendung aufstellen. **Test unter Last am Rand, Rate und Frist gleichzeitig.** Bewertung je 25 %.
- R_Roboter = [N_RB·12·N_sym·Q_m·r·L·η / T_slot] · α · (1/n) · (1 − BLER). **Die Spitzenrate ist keine Zusage:** Mitte ≈ 348, Rand ≈ 39 Mbit/s.

## 6 Werkzeugkasten: Formeln, Grenzen, Quellen (A6)
- Die Formel richtet sich nach der Frage, und zu jeder Formel gehört eine Grenze. Für eine exakte Blockgröße reicht keine Überschlagsformel.
- **3GPP**, **TS**, **Release**. Version **vX.Y.Z** (X = Release).
- **Quelle = Spezifikationsnummer + Version + Abschnitt + Abrufdatum.**
- Quellenweg: Theorie Tse/Viswanath · LTE 36.211, 36.300, 23.401 · NR 38.211, 38.212, 38.214, 38.300 · 5GC/Sicherheit 23.501, 33.501.

---

## Formelsammlung

| Formel | Wann | Einheiten |
|---|---|---|
| N_info = N_RE·Q_m·r·ν | Bitbudget vor der Quantisierung | Daten-RE (≤ 156 pro RB), bit pro Symbol, ohne Einheit → bit |
| n = max(3, ⌊log₂ N_info⌋ − 6); N′ = max(24, 2ⁿ·⌊N_info/2ⁿ⌋); TBS = kleinster Tabellenwert ≥ N′ | normative Blockgröße, N_info ≤ 3824 bit | bit; ⌊ ⌋ = abrunden |
| N₀ = 1/γ_s; σ = √(N₀/2) | Rauschen zum SNR (E = 1) | γ linear (dB/10) |
| P̂ = k/N; p_oben ≈ 3/N | gezählte Rate; 0 Fehler | 95 %, unabhängige Versuche |
| N_CP ≥ L_h − 1; H[k] = 1 + a·e^(−j2πkd/N) | CP-Bedingung; Kanalfaktor | Samples; d = Verzögerung in Samples |
| ε = Δf_F/Δf; 360°·ε; ICI ≈ 1 − sinc²(ε); EVM ≈ √(ICI/(1 − ICI)) | Frequenzversatz | Hz/Hz; sinc im Bogenmaß |
| B ≥ n·R·(1 + Res) / (η·α_UL) | Bandbreitenbedarf | Mbit/s, bit/s/Hz → MHz |
| Δγ = 10·lg(B₁/B₂); C = B·log₂(1 + γ) | feste Sendeleistung; Obergrenze | dB; γ linear |
| P(F) = p₁·p₂ (unabhängig) ≈ p_g + p₁p₂ | Duplikation | Wahrscheinlichkeit 0…1 |
| R = [N_RB·12·N_sym·Q_m·r·L·η / T_slot]·α·(1/n)·(1 − BLER) | Rate für einen Roboter | T_slot = 0,5 ms bei 30 kHz |

## Typische Fallen
- N′_info für die TBS halten · Tabellenwert nach unten statt nach oben wählen · CRC zur TBS addieren · Zweig nicht prüfen
- σ und σ² verwechseln, Halbierung pro Achse vergessen · nicht durch √10 normieren · „0 Fehler = fehlerfrei“ · 1/N statt 3/N
- Taps ohne direkten Pfad zählen · Vorzeichen und Kürzen im Exponenten von H · sinc in DEG oder ohne π · Drehung (korrigierbar) und ICI (bleibt) verwechseln · Sampleindex je Symbol neu starten
- Reserve als ×0,4 statt ×1,4 · UL-Zeitanteil vergessen · 20·lg statt 10·lg · dB-Werte dividieren statt subtrahieren · altes SNR mit neuer Bandbreite kombinieren
- p₁ + p₂ statt p₁·p₂ · gemeinsame Ursache übersehen · Spitzenrate als Zusage · Abzugsfaktoren in den Nenner setzen
- Nur Titel statt Nummer + Version + Abschnitt + Datum · m = log₂ M als Informationsbits zählen
- **Eigene Fehler in KP12:**
  - Modellwahl fehlte oft als erster Satz (in A5/Aufgabe 1 erstmals sauber vorne, gut).
  - Grenzen wörtlich von der Formelkarte statt konkret auf die Aufgabe bezogen.
  - Zwischenschritte ausgelassen (N′_info, Mindest-Taps, Kontrollversuch).
  - In A4 falsche Bandbreite in Shannon eingesetzt und dB-Werte dividiert.
  - 64-QAM-Bits als Informationsbits akzeptiert.
  - Tabelle mit N_info statt N′_info durchsucht.
  - Sehr gut: A4/Aufgabe 1 und A6/Aufgabe 3 sauber gerechnet, Unabhängigkeit mit eigenen Campus-Beispielen begründet.
