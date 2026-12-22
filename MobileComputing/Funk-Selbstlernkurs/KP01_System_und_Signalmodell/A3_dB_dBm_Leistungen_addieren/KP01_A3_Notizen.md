### Abschnitt 3 – Folien 14–20: dB/dBm und Leistungen richtig addieren

**F1: Umrechnen: 20 dBm in mW, 1 W in dBm, −30 dBm in mW**
→ ✅
- 20 dBm: 1 mW · 10^(20/10) = **100 mW**
- 1 W = 1000 mW: 10·lg(1000 mW / 1 mW) = **30 dBm**
- −30 dBm: 1 mW · 10^(−30/10) = **10⁻³ mW = 1 µW**
- ➕ Merkwerte: 0 dBm = 1 mW; +10 dB = ×10; +3 dB ≈ ×2; −3 dB ≈ ×½.

**F2: Sender 20 dBm, Kabel −3 dB, Antenne +6 dB: Wie viel wird abgestrahlt?**
→ ✅ 20 − 3 + 6 = **23 dBm ≈ 200 mW**
- ➕ Gegenprobe linear: 100 mW · ½ = 50 mW, · 4 = **200 mW** ✓
- ➕ Regel: **dBm ± dB = dBm**.

**F3: Warum ist „−90 dBm + (−90 dBm) = −180 dBm“ falsch? Mehr oder weniger als −90 dBm?**
→ ✅ dBm-Werte darf man nicht direkt addieren; es kommt **mehr** als −90 dBm heraus.
- ➕ Richtig: in mW umrechnen, addieren, zurück in dBm. −180 dBm wäre eine Milliarde Mal *weniger* als ein Störer, also unsinnig (zwei Staubsauger mit je 70 dB ergeben keine 140 dB).

---

**Aufgabe (Folien 17–20):** Zwei unkorrelierte Störer liefern jeweils −90 dBm. Gesamtleistung bei zwei bzw. drei Störern? Warum keine direkte dBm-Addition? *Modellwahl, Rechenweg, Gültigkeitsgrenzen.*

**F4: Modellwahl**
→ ✅ Die Störer sind unkorreliert → mittlere Leistungen addieren.
- ➕ *Begründung (fehlte):* Unkorrelierte Quellen haben zufällig wechselnde Phasen zueinander; Verstärkung und Auslöschung mitteln sich über die Zeit heraus. Deshalb addieren sich die **mittleren Leistungen**, nicht die Amplituden: P_Σ = Σ P_i.

**F5: Rechenweg**
- a) Ein Störer: P₁ = 1 mW · 10^(−90/10) = **10⁻⁹ mW = 10⁻¹² W** ✅
- b) Zwei Störer: P_Σ,2 = 2·10⁻⁹ mW → L = 10·lg(2·10⁻⁹) = −90 + 10·lg 2 = **−87,0 dBm** ✅ ✏️ *Korrektur: sinnvoll runden, nicht −86,9897 dBm (Folie: −86,99 dBm)*
- c) Drei Störer: L = −90 + 10·lg 3 = **−85,2 dBm** ✅ ✏️ *Korrektur: nicht −85,2288 dBm (Folie: −85,23 dBm)*
- ➕ Kurzweg bei n gleich starken Störern: L_Σ = L₁ + 10·lg n.

**F6: Plausibilität und Gültigkeitsgrenze**
- a) Anstieg: −87,0 − (−90) = **+3,0 dB** (zwei Störer); −85,2 − (−90) = **+4,8 dB** (drei Störer) ✅. Größer als ein Störer, aber nur um ≈ 3 dB, nicht um 90.
- b) Kohärent und **gegenphasig**: Auslöschung, Leistung 0 ✅.
- b) Kohärent und **gleichphasig**: ✏️ *Korrektur (Antwort fehlte):* Amplituden addieren sich, a + a = 2a → Leistung ∝ (2a)² = 4a² → **4·P = +6 dB ≈ −84 dBm**.

| zwei gleich starke Signale | Leistung | Änderung |
|---|---|---|
| kohärent, gleichphasig | 4·P | +6 dB |
| kohärent, gegenphasig | 0 | Auslöschung |
| unkorreliert | 2·P (Mittel aus beiden) | +3 dB |

- ➕ Grenze: „Leistungen addieren, +3 dB pro Verdopplung“ gilt **nur für unkorrelierte Quellen**. Kohärente Felder brauchen eine Phasenbetrachtung (Auslöschung bis +6 dB). Beamforming (Kapitel 8) nutzt die gleichphasige Addition gezielt.

#### Formelkarten (Kurzform)
| Formel | Wann | Einheiten | Falle / Grenze |
|---|---|---|---|
| G_dB = 10·lg(P₂/P₁) | Verhältnis (Gewinn, Verlust, Abstand) | dB, ohne Bezug | Leistungsverhältnis → Faktor 10 (nicht 20) |
| P_dBm = 10·lg(P / 1 mW) | absolute Leistung angeben | P in mW → dBm | dBm ≠ dB; 0 dBm = 1 mW |
| P = 1 mW · 10^(P_dBm/10) | zurück in lineare Leistung | dBm → mW | vor jeder Addition mehrerer Quellen nötig |
| dBm ± dB = dBm; dBm − dBm = dB | Linkbudget-Kette, Pegelabstand | – | dBm + dBm gibt es nicht |
| P_Σ = Σ P_i (L_Σ = L₁ + 10·lg n bei n gleichen) | mehrere **unkorrelierte** Quellen | in mW addieren | kohärent: Zeiger addieren, Phase entscheidet |
