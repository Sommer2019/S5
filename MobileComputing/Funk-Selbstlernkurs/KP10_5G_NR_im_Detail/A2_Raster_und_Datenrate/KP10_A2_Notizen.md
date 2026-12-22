### Abschnitt 2 – Folien 233–235 + 247–250: Frequenzbereich, Raster und Datenrate

**F1 (Quiz): Ein 100-MHz-Kanal (30 kHz, 273 RB) belegt nur 98,28 MHz. Was ist mit den restlichen 1,72 MHz?**
✅ Das sind Schutzbänder an den Rändern, kein zusätzlicher Datenbereich. Sie halten Abstand zu den Nachbarkanälen (Filterflanken, Außerbandabstrahlung).
- Falle „Steuerkanäle“ oder „Pilotträger“: Beide liegen innerhalb des Rasters auf Ressourcenelementen.
- Falle „Rundungsfehler“: 273 · 12 · 30 kHz = 98,28 MHz ist exakt.

**F2 (Quiz): Campusnetz bei 3,75 GHz – welche Aussage stimmt?**
✅ 3,75 GHz liegt in FR1. Ob und wie gefunkt werden darf, hängt aber vom konkreten Band, der Bandbreite, dem Duplex und der Region ab. In Deutschland gibt es die lokale Zuteilung 3,7–3,8 GHz.
- Falle „FR2, weil über 3 GHz“: FR1 reicht bis 7,125 GHz.
- Falle „jedes FR1-Band erlaubt“: Standardisiert heißt nicht zugeteilt.
- Falle „120 kHz üblich“: Das ist typisch für FR2. In FR1 nimmt man für Daten 15, 30 oder 60 kHz.

**F3 (Anwenden, Folien 247–250): NR-Datenrate schätzen.** Gegeben sind 273 RB, je 12 Unterträger und 12 Datensymbole in 0,5 ms, 2 Layer, 256-QAM, r = 0,75 und ein Faktor η = 0,90.

→ **Modellwahl:** Ratenbudget R ≈ N_RB · 12 · N_sym · Q_m · L · r · η / T_slot.
✏️ *Ergänzt (fehlte):* Es ist ein Ressourcenbudget und nicht Shannon, weil die Rate gefragt ist, die dieses Raster mit dieser MCS trägt, nicht die physikalische Kanalgrenze.

→ **Rechenweg:** R ≈ (273 · 12 · 12 · log₂(256) bit · 2 · 0,75 · 0,9) / (0,5·10⁻³ s)
✏️ *Ergänzt, Zwischenwerte:*
- N_f = 273 · 12 = 3276 Unterträger
- N_RE = 3276 · 12 = 39 312 Ressourcenelemente je Layer
- N_mod = 39 312 · 8 · 2 = 628 992 Modulationsbits
- 628 992 · 0,75 = 471 744 bit, dann · 0,90 = 424 569,6 bit pro Slot

→ **Ergebnis:** R = 424 569,6 bit / (5·10⁻⁴ s) = 8,49·10⁸ bit/s = **849 Mbit/s** ✏️ *Korrektur: nicht 8,49 Mbit/s. 8,49·10⁸ bit/s = 849·10⁶ bit/s. Der Faktor 100 ist ein Exponenten- und Präfixfehler (Mega = 10⁶).*

→ ✏️ *Ergänzt (fehlte), Plausibilität:*
- 849 Mbit/s / 98,28 MHz ≈ 8,6 bit/s/Hz, mit 2 Layern ≈ 4,3 pro Layer.
- Das liegt unter Q_m · r = 6. Plausibel, denn CP, 12 statt 14 Symbole und η ziehen noch ab.
- 8,49 Mbit/s wären nur 0,09 bit/s/Hz. Das ist unrealistisch wenig für 256-QAM.

→ **Gültigkeitsgrenzen:** Das Ergebnis ist eine Obergrenze vor der Transportblock-Quantisierung, vor CRC, BLER und höheren Protokollen und vor der Aufteilung auf mehrere Nutzer. Bei TDD teilen sich Uplink und Downlink die Slots.
➕ Konkreter:
- Der nicht ganzzahlige Zwischenwert 424 569,6 bit zeigt, dass es eine Schätzung ist. Die echte Transportblockgröße legt die Norm fest.
- Bei TDD 3:1 (Downlink:Uplink) bleibt für Kamera-Uplinks nur ca. ein Viertel, grob 200 Mbit/s.
- 2 Layer setzen Rang 2 und eine passende UE Capability voraus (KP8).
- Die Rate gilt nur, wenn *ein* Gerät alle 273 RB bekommt.
- Die 12 Datensymbole und η stehen für *verschiedene* Aufwände. Den Overhead also nicht doppelt abziehen.

---

**Formelkarten (Kurzform)**

| Formel | Wann | Einheiten | Falle |
|---|---|---|---|
| FR1 410 MHz–7,125 GHz; FR2-1 24,25–52,6 GHz; FR2-2 52,6–71 GHz | Frequenz einordnen, passendes Δf begründen | GHz | standardisiert ≠ zugeteilt; Band, Bandbreite, Duplex und Region prüfen |
| B_grid = N_RB · 12 · Δf | Welcher Teil des Kanals belegt ist | N_RB aus Normtabelle, Δf in kHz → MHz | 12 vergessen; kHz/MHz; Kanalbreite ≠ belegt ≠ Abtastrate |
| R ≈ N_RB · 12 · N_sym · Q_m · L · r · η / T_slot | Kapazitätsschätzung | Q_m in bit, T in s → bit/s | T in s; Layer nur einmal; Overhead nicht doppelt; Exponent beim Umrechnen in Mbit/s (10⁶); Plausibilität über bit/s/Hz |
