### Abschnitt 2 – Folien 207, 210–212, 218–221: Funkraster, Abtastrate, Wellenform und Ratenbudget

**Quiz (Antippen)**

**F1: 20-MHz-LTE (Δf = 15 kHz, FFT 2048). Welche Aussage stimmt?**
✅ Belegt sind 18 MHz; die Abtastrate beträgt 30,72 MS/s.
- (20 MHz belegt, f_s = 20 MS/s – falsch: Belegt sind 100 RB · 12 · 15 kHz = 18 MHz, der Rest ist Schutzabstand. Die Abtastrate ist N_FFT · Δf, nicht die Bandbreite.)
- (1200 Ressourcenblöcke – falsch: 1200 ist die Zahl der Unterträger; es sind 100 RB.)
- (Alle 2048 FFT-Plätze tragen Daten – falsch: Die übrigen 848 werden mit Null gefüllt.)

**F2: Warum nutzt der LTE-Uplink eine DFT vor der IFFT?**
✅ Um die Spitzenleistung (PAPR, ca. 3 dB weniger) zu senken. Das schont Verstärker und Akku im Endgerät.
- (Mehr Bits pro Symbol / weniger Bandbreite – falsch: Daran ändert die DFT nichts.)
- (Weil die Basisstation sonst keine verstreuten Blöcke empfangen kann – falsch: Umgekehrt ist es eine Folge der DFT, dass jeder Nutzer einen zusammenhängenden Block braucht.)

**F3: Wie viele RE hat ein RB-Paar über 1 ms (normaler CP)?**
✅ 168 = 12 · 14
- (84 – falsch: 12 · 7 ist nur ein Slot. 144 – falsch: 12 · 12 wäre erweiterter CP. 180 – falsch: Das ist die Breite in kHz.)

**F4: 33.600 bit pro ms = ?**
✅ 33,6 Mbit/s (× 1000)
- (33,6 kbit/s – falsch: „pro ms“ übersehen. 3,36 bzw. 336 Mbit/s – falsch: Kommastelle verschoben.)

**Rechenaufgabe: LTE-Datenrate mit expliziten Annahmen**
Gegeben: Rohbudget 201,6 Mbit/s bei 2 Layern (100 · 12 · 14 · 6 · 2 bit/ms), Code-Rate r = 0,75, verbleibender Datenressourcenanteil η = 0,80.

**Modellwahl** ✏️ *Ergänzt (fehlte):* Ich nutze das Ratenbudget aus dem LTE-Raster. Das ist ein Produkt aus Rohbudget, Code-Rate und Datenanteil und liefert eine idealisierte Obergrenze für die Informationsrate, keine Messung.

**a) 2 Layer**
→ Das Rohbudget enthält die 2 Layer bereits, also nicht noch einmal mal 2.
R_codiert→info = 201,6 Mbit/s · 0,75 = 151,2 Mbit/s
R_info,2 = 151,2 Mbit/s · 0,80 = **120,96 Mbit/s ≈ 121 Mbit/s** ✅
➕ Den Satz „Layer schon enthalten“ ausdrücklich hinschreiben. Sinnvoll gerundet sind es ≈ 121 Mbit/s.

**b) 1 Layer**
→ R_roh,1 = 201,6 / 2 = 100,8 Mbit/s; R_info,1 = 100,8 · 0,75 · 0,80 = **60,48 Mbit/s ≈ 60 Mbit/s**. Das ist genau die Hälfte. ✅
Kontrolle: Das Ergebnis liegt unter dem Rohbudget und skaliert unter den Annahmen linear mit der Layerzahl.

**c) Gültigkeitsgrenzen**
→ Das gilt nur unter den Annahmen der Aufgabe (LTE). Es ist ein theoretisches Maximum ohne Fehlerrate und Wiederholungen, und es setzt einen stabilen Kanal voraus.
✏️ *Korrektur: „nur unter Annahmen“ ist zu allgemein. Konkret:*
- **Genau halbiert** gilt nur, wenn r und η für 1 Layer gleich bleiben. Mit 1 Layer hat dieser die ganze Leistung, also höheres SINR und oft eine höhere MCS. Dann ist es mehr als die Hälfte (KP8: ρ = 10 → 2 Layer nur ×1,49).
- **2 Layer** nur bei Kanalrang ≥ 2 (RI = 2).
- **Ohne BLER/HARQ:** Goodput ≈ R_info · (1 − BLER), bei einer Ziel-BLER von 10 % etwa −10 %.
- **Ohne TBS, CRC und Protokoll-Header:** Das ist keine gemessene IP-Nutzdatenrate.
- **Stabiler Kanal:** MCS, Rang und Zuweisung bleiben konstant, und der Roboter bekommt alle 100 RB allein.
- **Normaler CP:** 14 Symbole/ms (erweiterter CP: 12).

---

**Formelkarten (Kurzform)**

| Formel | Wann | Einheiten | Falle |
|---|---|---|---|
| B_RB = 12 · Δf = 180 kHz; RB = 12 × 7 (Slot), RB-Paar = 12 × 14 = 168 RE/ms | Platz im Raster | Δf in kHz; 7 Symbole/0,5 ms, 14 Symbole/ms | Slot mit Subframe verwechseln; nur normaler CP |
| B_belegt = N_RB · 12 · Δf | Wie breit das Signal wirklich ist | MHz | ≠ Kanalbandbreite (20 → 18 MHz) |
| f_s = N_FFT · Δf | Abtastrate des Basisbandmodells | MS/s | ≠ Bandbreite; 2048 · 15 kHz = 30,72 MS/s |
| R_roh = N_RB · 12 · N_sym/ms · log₂M · L | Rohbudget der Modulationsbits | bit/ms → × 1000 → bit/s | Layer doppelt zählen; ms vs. s |
| R_info = R_roh · r · η | Obergrenze der Informationsrate | Mbit/s; r, η ohne Einheit | Overhead nur einmal abziehen; ≠ Goodput |

- **Wellenform:** Downlink OFDMA (QAM → IFFT → CP), RBs dürfen verstreut liegen. Uplink DFT-s-OFDM/SC-FDMA (QAM → DFT → Zuordnung → IFFT → CP): etwa 3 dB weniger PAPR, dafür ein zusammenhängender RB-Block pro Nutzer.
- **Begriffe:** MS/s = Millionen Abtastwerte pro Sekunde; FDMA = Nutzertrennung über die Frequenz; SC-FDMA = einzelträgerähnlicher Uplink mit DFT-Vorstufe.
