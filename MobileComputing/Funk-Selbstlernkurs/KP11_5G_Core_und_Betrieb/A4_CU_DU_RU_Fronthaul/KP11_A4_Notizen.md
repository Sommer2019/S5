### Abschnitt 4 – Folien 266–270 (+ CU von 260): CU, DU, RU und Fronthaul

**Begriffe**
- **CU (Central Unit):** zentrale RAN-Einheit für die höheren Protokollfunktionen (PDCP, SDAP). Weniger zeitkritisch.
- **DU (Distributed Unit):** verteilte Einheit für die zeitkritischeren Funkprotokoll- und Basisbandfunktionen (RLC, MAC mit Scheduling und HARQ).
- **RU (Radio Unit):** Funkeinheit mit HF-Hardware und Wandlern (ADC/DAC), je nach Split auch mit weiteren physiknahen Funktionen.
- **Backhaul / Midhaul / Fronthaul:** Kern ↔ CU / CU ↔ DU / DU ↔ RU.
- **Split:** die Stelle, an der die Funktionen aufgeteilt werden. Sie bestimmt Transport- und Timinganforderungen.
- Backhaul und Midhaul tragen **Pakete** (skalieren mit den Nutzdaten). Ein Fronthaul mit **Rohsamples** trägt immer die volle Rate, auch in einer leeren Zelle.
- **Bringt / kostet:** Die RU wird klein, billig und sparsam, die Rechenleistung lässt sich zentral bündeln. Dafür braucht man einen sehr schnellen Fronthaul mit strengen Zeitvorgaben (HARQ-Takt).

---

**F1 (Quiz): Wer übernimmt Scheduling und HARQ?**
→ ✅ die DU.
- ❌ CU: Sie macht die höheren Schichten (PDCP, SDAP).
- ❌ RU: Sie enthält die HF-Hardware.
- ❌ UPF: Sie leitet Nutzdaten im Kern weiter.

**F2 (Quiz): Die Halle ist nachts leer. Was trägt ein Fronthaul mit Rohsamples?**
→ ✅ weiter die volle Sample-Rate. Abgetastet wird im festen Takt, unabhängig von der Last.
- ❌ „fast nichts“ / „halbe Rate“: Das gilt nur für Pakete (Midhaul/Backhaul).
- ❌ „nur ein Strom“: Alle Antennenströme werden weiter übertragen.

**F3 (Quiz): f_s = 50 MS/s, je 10 bit, ein Strom?**
→ ✅ 50·10⁶ · 20 bit = 1,0 Gbit/s.
- ❌ 2 · 50·10⁶ · 20 bit: I/Q doppelt gezählt.
- ❌ 50·10⁶ · 10 bit: Q vergessen.
- ❌ 50·10³: Mega als 10³ gelesen.

**F4 (Folienaufgabe 268–270): Transportrechnung für I/Q-Samples**
Gegeben: f_s = 100 Millionen komplexe Samples/s, je 16 bit für I und Q, 4 unabhängige Antennenströme, unkomprimiert.

✏️ *Ergänzt (fehlte am Anfang): **Modellwahl:** Rohsamples im Zeitbereich, unkomprimiert, 4 unabhängige Ströme → R = N · f_s · (b_I + b_Q).*

- **a) Rechenweg:**
  - b_Sample = 16 bit + 16 bit = 32 bit (I und Q).
  - f_s zählt schon komplexe Samples und wird **nicht** noch einmal verdoppelt.
  - R₁ = 100·10⁶ 1/s · 32 bit = 3,2·10⁹ bit/s = 3,2 Gbit/s.
  - R₄ = 4 · 3,2 Gbit/s = **12,8 Gbit/s**.
  - ✏️ *Korrektur Schreibweise: „bit/S“ heißt „bit pro Sample“. Das Ergebnis ist exakt (=), nicht „≈“.*
- ✏️ *Ergänzt (fehlte): **Plausibilität:** 12,8 Gbit/s passen nicht durch einen 10-Gbit/s-Port und sind etwa das 15-Fache der Zellrate aus KP10 (≈ 849 Mbit/s). Der Sample-Transport braucht also viel mehr Bitrate als die späteren Anwendungsdaten.*
- **b) Fehlende Aufwände / Gültigkeitsgrenzen:**
  - Das Ergebnis ist nur die unkomprimierte Sample-Nutzlast. Rahmung, Steuerung und Synchronisation kommen dazu, deshalb gilt R_Transport ≥ 12,8 Gbit/s.
  - Die Rechnung gilt nur ohne Kompression und nur für unabhängige Ströme.
  - Ein anderer Split überträgt eventuell gar keine Rohsamples, dann beschreibt diese Rechnung die Schnittstelle nicht.
  - ➕ Neben der Bitrate braucht der Fronthaul auch sehr kleine und gleichmäßige Laufzeiten (HARQ-Takt der DU).

---

**Formelkarte (Kurzform)**
- **b_Sample = b_I + b_Q · R₁ = f_s · b_Sample · R_N = N · R₁ · R_Transport ≥ R_N**
- **Wann:** Mindest-Bitrate DU ↔ RU, wenn der Split Rohsamples im Zeitbereich überträgt.
- **Einheiten:** f_s in komplexen Samples/s (MS/s = 10⁶/s), b in bit, Ergebnis in bit/s (Gbit/s = 10⁹).
- **Fallen:** I/Q doppelt zählen (f_s nochmal ×2) · N vergessen · Präfixe M/G · bit vs. Byte · glauben, die Rate hänge von der Last ab.
- **Grenzen:** unkomprimiert, ohne Rahmung/Steuerung/Sync (deshalb ≥) · nur unabhängige Ströme · nur dieser Split.
