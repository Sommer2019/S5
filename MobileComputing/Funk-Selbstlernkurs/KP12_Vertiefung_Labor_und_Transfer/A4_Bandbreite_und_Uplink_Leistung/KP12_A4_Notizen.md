### Abschnitt 4 – Folien 296–302: Bandbreite dimensionieren – Kamera-Uplink und Uplink-Leistung als Engpass

**Q1 (Quiz): Nutzlast 200 Mbit/s, 25 % Reserve auf die Nutzlast – Planrate?**
→ ✅ **250 Mbit/s** = 200 · (1 + 0,25).
- 50 Mbit/s ist falsch: Das ist nur der Aufschlag.
- 266,7 Mbit/s ist falsch: 200/0,75 bezieht die Reserve auf die Gesamtrate.
- 150 Mbit/s ist falsch: Hier wurde die Reserve abgezogen.

**Q2 (Quiz): Uplink-Zeitanteil 60 % → 30 %, sonst gleich – nötige Bandbreite?**
→ ✅ **Sie verdoppelt sich**, weil α_UL im Nenner steht: B ≥ R_Plan/(η·α_UL).
- „halbiert“ ist falsch: falsche Richtung.
- „gleich, weil η gleich bleibt“ ist falsch: η gilt nur während der UL-Zeit.
- „+30 %“ ist falsch: Prozentpunkte wurden mit einem Faktor verwechselt.

**Q3 (Quiz): Feste Sendeleistung, 20 → 80 MHz – was stimmt?**
→ ✅ **SNR −6 dB, die Kapazität steigt, aber um weniger als ×4.** Δγ = 10·lg(20/80) = 10·lg(¼) ≈ −6 dB.
- „−12 dB, Kapazität auf ¼“ ist falsch: 20·lg verwendet, und die Rate sinkt nicht.
- „×4, weil C ∝ B“ ist falsch: Der Logarithmus wird kleiner.
- „SNR bleibt gleich“ ist falsch: Das Rauschen wächst mit B.

---

**Aufgabe 1: Campusnetz im Gebäude**

| Gegeben | Wert |
|---|---|
| Kameras | 30, je 8 Mbit/s, gleichzeitig |
| Reserve | 40 % auf die Nutzlast |
| Effektive UL-Effizienz | 2 bit/s/Hz (Overhead enthalten) |
| UL-Zeitanteil | 60 % |

**Modellwahl:** Deine Antwort: „Labor-Zahlen, kein Rauschen usw. mit einbezogen; gilt nur für die festen theoretischen Bedingungen, die in der Aufgabe angenommen werden.“
✏️ *Korrektur: Das ist eher eine allgemeine Grenze als eine Modellwahl.* Besser als erster Satz: „Ich nutze ein lineares Kapazitätsmodell: mittlere Uplink-Rate = Bandbreite × effektive Effizienz × Uplink-Zeitanteil, und vergleiche sie mit der Kameralast plus Reserve.“

**Rechnung – dein Rechenweg** ✅
- (a) Nutzlast: 30 · 8 Mbit/s = **240 Mbit/s**
- (b) Reserve als Aufschlag: 240 Mbit/s · 1,4 = **336 Mbit/s**
- (c) Mittlere Effizienz: 2 bit/s/Hz · 0,6 = **1,2 bit/s/Hz**
  - 336 Mbit/s = B · 1,2 bit/s/Hz ⇒ B = 336 Mbit/s / 1,2 bit/s/Hz = **280 MHz**
- (d) Gegenprobe: 100 MHz · 1,2 bit/s/Hz = **120 Mbit/s < 336 Mbit/s → reicht nicht**
  - Probe: 280 MHz · 1,2 bit/s/Hz = 336 Mbit/s ✓
- ➕ Deutung: 100 MHz decken nur 120/336 ≈ 36 % des Bedarfs.

**Was tun, wenn es nicht reicht?** ✏️ *Ergänzt (fehlte):*
- Mehr Spektrum ist am deutschen Campus kaum möglich, denn 3,7–3,8 GHz sind genau 100 MHz.
- Räumliche Wiederverwendung: mehrere Zellen oder Sektoren, rechnerisch 280/100 = 2,8 → ≥ 3 Zellen (ohne Interferenz).
- Mehr Uplink-Zeit im TDD-Muster, wenn die Nachbarn mitspielen (sonst Cross-Link-Interferenz).
- Weniger Last (Kamerarate, Kompression).
- Höhere Effizienz (z. B. MU-MIMO).

**Gültigkeitsgrenzen:** Deine Antwort: „Wir nehmen konstante Raten und SNR an.“
✏️ *Ergänzt, konkret:*
- 2 bit/s/Hz ist ein Mittelwert; Roboter am Hallenrand liegen darunter.
- Kameras senden mit Spitzen (Vollbilder), nicht konstant 8 Mbit/s.
- Gerechnet ist eine Zelle ohne Wiederverwendung und ohne Interferenz.

---

**Aufgabe 2: Uplink-Leistung als Engpass**

| Gegeben | Wert |
|---|---|
| Bandbreite | 20 MHz → 100 MHz |
| Sendeleistung, Rauschdichte, Kanalgewinn | gleich; keine Interferenz |
| SNR bei 20 MHz (für Shannon) | 15 dB |

**Modellwahl:** ✏️ *Ergänzt (fehlte):* „Bei fester Sendeleistung und gleichem Kanalgewinn bleibt S gleich, und bei weißem Rauschen gilt N ∝ B. Das SNR-Verhältnis ist also B₁/B₂. Die erreichbare Rate schätze ich mit der Shannon-Grenze.“

**(a) Verhältnis – deine Rechnung:** 20/100 = **0,2** ✅

**(b) SNR-Änderung – deine Rechnung:** 10·log₁₀(20/100) = 10·log₁₀(0,2) ≈ **−7 dB** ✅ (Leistungsverhältnis, deshalb 10·lg)

**(c) Shannon-Grenze – deine Rechnung:**
- Formel: C = B · log₂(1 + SNR)
- C₁ = 20 MHz · log₂(1 + 10^(15/10)) = 20 MHz · log₂(1 + 31,6) = 20 MHz · log₂(32,6) ≈ **100,6 Mbit/s** ✅
- C₂ = 100 MHz · log₂(1 + 10^(8/10)) = 100 MHz · log₂(1 + 6,32) = 100 MHz · log₂(7,32) ≈ **287 Mbit/s** ✅
  - (8 dB = 15 dB − 7 dB; linear 31,6 · 0,2 = 6,32)
- ✏️ *Erster Versuch: C = 20 MHz · log₂(1 + 10^(8/10)) = 57,4 Mbit/s, also 20 statt 100 MHz eingesetzt. Das hätte fälschlich „die Rate sinkt“ ergeben. Selbst korrigiert.*
- ✏️ *Bezeichnung: Den zweiten Wert hattest du wieder C₁ genannt; er heißt C₂.*

**(d) Deutung – deine Rechnung:**
- Erster Versuch: 100,6/57,4 = 1,75; dann korrigiert: 100,6 Mbit/s / 287 Mbit/s = 0,35.
- ✏️ *Korrektur: 0,35 ist der Kehrwert.* Aussagekräftig ist **C₂/C₁ = 287/100,6 ≈ 2,86** gegenüber dem Bandbreitenfaktor **100/20 = 5**. Die Rate steigt also, aber **unterproportional**.
- Deine Zeile: 15 dB / 8 dB = 1,875. ✏️ *Korrektur: Das ist ohne Bedeutung. Dezibelwerte werden subtrahiert: 15 dB − 8 dB = 7 dB, linear 10^(7/10) ≈ 5 = Faktor 5.*
- SNR ≠ Gesamtrate ✅

**Warum hilft mehr Bandbreite nicht ohne Einschränkung?** ✏️ *Ergänzt (fehlte):*
1. Unterproportional mit Grenzwert: Für B → ∞ geht C → SNR₀·B₀·log₂e = 31,6 · 20 MHz · 1,44 ≈ **912 Mbit/s**.
2. Mindest-SNR: Jede MCS braucht ein Mindest-SNR. Bei −7 dB pro Ressource bleibt nur eine robustere MCS, am Rand kann die Verbindung abbrechen.
3. Spektrum kostet: Die zusätzlichen 80 MHz fehlen anderen Geräten. Die spektrale Effizienz sinkt von 100,6/20 = 5,03 auf 287/100 = 2,87 bit/s/Hz.

**Gültigkeitsgrenzen:** Deine Antwort: „Wir nehmen konstante Raten und SNR an.“
✏️ *Ergänzt, konkret:*
- Interferenz vernachlässigt; mit Nachbarzellen sinkt das SINR zusätzlich.
- Flacher Kanal über 100 MHz angenommen.
- Shannon ist eine Obergrenze, keine Nutzdatenrate.

---

**Formelkarten (Kurzform)**

| Formel | Wann | Einheiten | Falle |
|---|---|---|---|
| R_Plan = n·R_Kamera·(1 + Reserve); B ≥ R_Plan/(η_eff·α_UL) | Bandbreite aus Verkehrslast; Gegenprobe R = B·η·α | Mbit/s, Faktoren statt %, η in bit/s/Hz (Overhead enthalten), B in MHz | ×0,4 statt ×1,4; Reserve abgezogen; Zeitanteil vergessen; Overhead doppelt; Mbit/s mit MHz verglichen |
| γ₂/γ₁ = B₁/B₂; Δγ_dB = 10·lg(B₁/B₂) | Feste Sendeleistung, Bandbreite ändert sich | Verhältnis ohne Einheit, dB | 20·lg statt 10·lg; dB-Werte dividiert statt subtrahiert |
| C = B·log₂(1 + γ); B → ∞: C → γ₀·B₀·log₂e | Bringt mehr Bandbreite mehr Rate? | B in Hz, γ linear, C in bit/s | dB in Shannon eingesetzt; neue Bandbreite nicht mit dem neuen SNR kombiniert; Kehrwert als Faktor; SNR-Verlust ≠ Ratenverlust; Obergrenze ≠ Nutzrate |
