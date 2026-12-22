### Abschnitt 2 – Folien 284–287: QAM unter Rauschen – Punktwolke, Symbolfehlerrate, statistische Absicherung

**Q1 (Quiz): 16-QAM, E[|s|²] = 1, SNR 12 dB (linear ≈ 15,8) – Standardabweichung des Rauschens pro Achse?**
→ ✅ **≈ 0,178.** Rechenweg: N₀ = 1/15,8 ≈ 0,063 → pro Achse 0,063/2 ≈ 0,0316 → σ = √0,0316 ≈ 0,178.
- 0,063 ist falsch: Das ist N₀, die gesamte Varianz.
- 0,251 ist falsch: Das ist √N₀, die Halbierung fehlt.
- 0,032 ist falsch: Das ist die Varianz pro Achse, nicht σ.

**Q2 (Quiz): 20 dB, 0 Fehler in 2 000 unabhängigen Symbolen – welche Aussage stimmt?**
→ ✅ **Mit 95 % Vertrauen liegt die Symbolfehlerrate unter ≈ 1,5·10⁻³** (Dreierregel: 3/N = 3/2000).
- „Die Rate ist 0“ ist falsch: Null Fehler beweisen keine Fehlerfreiheit.
- „< 5·10⁻⁴“ ist falsch: Das wäre 1/N, also zu optimistisch.
- „Sicher (100 %) < 1,5·10⁻³“ ist falsch: Eine Stichprobe gibt keine Sicherheit, nur ein Vertrauensniveau.

**Q3 (Quiz): Punkte ±1, ±3 ohne Teilen durch √10, aber N₀ = 1/γ_s – wie sieht die Fehlerkurve aus?**
→ ✅ **Um etwa 10 dB zu gut (nach links verschoben).** Die mittlere Energie ist 10, also ist das tatsächliche SNR 10·γ_s. Die Energiekontrolle (E[|s|²] soll 1 sein) deckt das auf.
- „Korrekt, weil relativ entschieden wird“ ist falsch: Das Verhältnis von Signal zu Rauschen stimmt nicht.
- „10 dB zu schlecht“ ist falsch: Das ist die falsche Richtung.
- „3 dB wegen Halbierung pro Achse“ ist falsch: Das ist eine andere Falle.

---

**Laboraufgabe: QAM unter AWGN**

Gegeben/Annahmen: 16-QAM mit gleich wahrscheinlichen Symbolen und mittlerer Symbolenergie 1, komplexes weißes Rauschen, unabhängige Versuche, Entscheidung auf den nächsten Punkt.

**Modellwahl:** ✏️ *Ergänzt (fehlte als erster Satz; oben stand nur der Aufgabentext):* „Ich modelliere den Kanal als AWGN mit normierter Symbolenergie 1, also N₀ = 1/γ_s, und entscheide auf den nächsten Punkt. Bei gleich wahrscheinlichen Symbolen und AWGN ist das optimal, und das Ergebnis lässt sich mit der Theoriekurve prüfen.“

**(a) Normierung – deine Antwort:** Durch √10 teilen, damit die durchschnittliche Energie der Symbole 1 ist ✅
- ➕ Warum 10: Pro Achse ist die mittlere Energie (1² + 3²)/2 = (1 + 9)/2 = 5, mal 2 Achsen ergibt 10. Nur bei E[|s|²] = 1 gilt N₀ = 1/γ_s.

**(b) Rauschstärke und Punktwolke – deine Werte** (halber Punktabstand 1/√10 ≈ 0,32)

Rechenweg (mit deinen Werten):
- **6 dB:** γ_s = 10^(6/10) = **3,98** → N₀ = 1/3,98 = **0,25** → σ = √(N₀/2) = √(0,25/2) = √0,126 = **0,35** ✅
  - Deine Deutung: 0,35 > 0,32 → Wolke chaotisch.
  - ➕ Genauer: σ ist größer als der halbe Abstand, die Wölkchen überlappen. Etwa jedes zweite Symbol wird falsch entschieden (Theorie ≈ 0,48).
- **18 dB:** γ_s = 10^(18/10) = **63,1** ✏️ *(du hattest 63,01; 10^1,8 = 63,1)* → N₀ = 1/63,1 = **0,016** → σ = √(0,016/2) = √0,0079 = **0,089** ✅
  - Deine Deutung: 0,089 < 0,32 (deutlich kleiner) → geordnete Wolke nach Punkten, kaum Fehler.
  - ➕ Genauer: Die Grenze liegt 0,32/0,089 ≈ 3,6·σ entfernt. Es gibt etwa 6 Fehler auf 10 000 Symbole (≈ 6·10⁻⁴).

| SNR (dB) | γ_s linear | N₀ | σ pro Achse | Wolke |
|---|---|---|---|---|
| 6 | 3,98 | 0,25 | 0,35 | 0,35 > 0,32: Wölkchen überlappen, ≈ jedes zweite Symbol falsch |
| 18 | 63,1 | 0,016 | 0,089 | 0,089 ≪ 0,32: getrennte Wölkchen, ≈ 6 Fehler auf 10 000 |

**(c) 24 dB, 0 Fehler in 50 000 Symbolen – deine Rechnung:**
- 3/50 000 = 0,6·10⁻⁴ = **6·10⁻⁵** ✅
- **Aussage: Mit 95 % Vertrauen liegt die Symbolfehlerrate unter ≈ 6·10⁻⁵.** Null Fehler heißen nicht, dass sie null ist.
- ✏️ *Korrektur: Du hattest danach „< 3·10⁻⁴ (95 %)“ geschrieben. Das ist das Formelkarten-Beispiel für N = 10 000, nicht der Wert dieser Aufgabe.*

**(d) Versuchsplanung für p < 10⁻⁵ – deine Rechnung:**
- N ≈ 3/p = 3/10⁻⁵ = **300 000 Versuche** ✅
- Probe: 3/300 000 = 1·10⁻⁵ ✅
- ➕ Das gilt nur, wenn dabei kein einziger Fehler auftritt. Taucht einer auf, braucht man mehr Versuche.

**(e) Dokumentation – deine Antwort:** Seed + Parameter (16-QAM, SNR, …) ✅
✏️ *Ergänzt (fehlte):*
- die Zahl der Versuche N pro Messpunkt **und** die gezählten Fehler k (nicht nur die Rate),
- die Energiekontrolle: gemessenes E[|s|²] ≈ 1,
- die Rauschkontrolle: gemessene Rauschleistung ≈ N₀,
- der Entscheider (nächster Punkt) und die SNR-Definition (pro Symbol).

Die Kontrollen hätten zum Beispiel einen Normierungsfehler sofort aufgedeckt (siehe Q3).

**(f) Gültigkeitsgrenzen**
Deine Antwort (inhaltlich richtig, aber wörtlich von der Formelkarte): nur unabhängige Versuche mit gleicher Fehlerwahrscheinlichkeit; gebündelte Fehler im Schwundloch; reines AWGN, gleich wahrscheinliche Symbole, perfekte Synchronisation, kein Schwund, keine Interferenz, kein Phasen- oder Frequenzfehler.
✏️ *Ergänzt, konkret auf den Versuch bezogen:*
- Die Kurve gilt für einen stehenden Roboter mit flachem Kanal. In der Halle mit Schwund ist die Fehlerrate bei gleichem **mittleren** SNR deutlich höher.
- Gezählt werden Symbolfehler, keine Blockfehler (BLER) nach der Kanalcodierung. Für die Zusage zählt am Ende BLER bzw. Goodput.

---

**Formelkarten (Kurzform)**

| Formel | Wann | Einheiten | Falle |
|---|---|---|---|
| γ_s = 10^(γ_dB/10); N₀ = 1/γ_s (bei E[\|s\|²] = 1); σ² pro Achse = N₀/2; n = √(N₀/2)·(u + jv) | Rauschen für ein vorgegebenes SNR erzeugen bzw. angeben | dB → linear (Leistung /10); alles normiert auf die Symbolenergie, ohne Einheit | /20 statt /10; σ und σ² verwechselt; Halbierung pro Achse vergessen (3 dB); nicht über das Alphabet normiert (16-QAM: durch √10) |
| P̂_s = k/N | gezählte Fehlerrate | k Fehler, N unabhängige Versuche | Symbol-, Bit- und Blockfehler vermischt; relative Streuung ≈ ±2/√k (95 %) |
| 0 Fehler: (1 − p)ᴺ = 0,05 → p_oben ≈ 3/N; Planung N ≈ 3/p_Ziel | Obergrenze bei null Fehlern; nötige Versuchszahl | ohne Einheit, 95 % einseitig | „P = 0“ behauptet; 1/N statt 3/N; gilt nur für unabhängige Versuche (nicht bei gebündelten Fehlern) |
