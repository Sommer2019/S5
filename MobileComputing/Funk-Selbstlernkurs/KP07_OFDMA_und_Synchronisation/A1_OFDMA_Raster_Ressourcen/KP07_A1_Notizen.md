### Abschnitt 1 – Folien 154–161: OFDMA-Raster, Ressourcenelement/-block, Ressourcenrechnung

**Begriffe**
- **OFDM vs. OFDMA:** OFDM = Wellenform (wie gesendet wird); OFDMA = Zugriffsverfahren (wer welche Zeit-Frequenz-Kästchen bekommt). Ein OFDM-Symbol kann mehrere Nutzer tragen.
- **Ressourcenelement (RE):** 1 Unterträger in 1 OFDM-Symbol, trägt genau ein QAM-Symbol.
- **Ressourcenblock (RB):** 12 benachbarte Unterträger (LTE und NR); Zeitbezug systemspezifisch, separat festlegen.
- **gNB:** Basisstation des NR-Funkzugangs (LTE: eNB).
- **Scheduler:** in der Basisstation, entscheidet, wer welche Ressourcen erhält.

**Q1: Was unterscheidet OFDMA von OFDM?**
✅ OFDMA nutzt dieselbe OFDM-Wellenform, verteilt aber Unterträger und Symbole auf mehrere Geräte – auch innerhalb eines Symbols.
- Falle „neue Wellenform ohne CP“: falsch, die Wellenform bleibt OFDM mit CP.
- Falle „jedes Gerät ein komplettes Symbol, nur zeitlich abwechseln“: das wäre reines Zeitmultiplex, nicht das Neue an OFDMA.
- Falle „verdoppelt den Trägerabstand“: Δf hat mit der Verteilung nichts zu tun.

**Q2: Kamera behält 10 RB, fährt vom Rand dicht an den Mast – was ändert sich?**
✅ Ressourcenelemente bleiben gleich; Modulation und/oder Code-Rate steigen (Linkadaption, KP5) → mehr Informationsbits pro RE.
- Falle „mehr RE, weil Kanal besser“: die Kästchenzahl legt der Scheduler fest, nicht der Kanal.
- Falle „nichts ändert sich“: gleiche Blöcke ≠ gleiche Rate, Bits pro Kästchen hängen am Kanal.
- Falle „mehr Bandbreite für mehr Bits pro Symbol“: Bandbreite = N_RB · 12 · Δf, unabhängig von der Modulation.

**Q3: Gleiche Blockzahl, 14 Symbole, Δf 15 → 30 kHz (Raster 1 ms → 0,5 ms) – was stimmt?**
✅ Gleiche Zahl RE pro Raster, halbe Rasterdauer → doppelte Datenrate, aber auch doppelte belegte Bandbreite.
- Falle „doppelt so viele RE, gleiche Bandbreite“: B_RB = 12·Δf verdoppelt sich mit.
- Falle „gleiche Rate“: gleiche Bits in halber Zeit = doppelte Rate.
- Falle „halbe Rate, kürzere Symbole tragen weniger Bits“: Bits pro RE hängen an Q_m und r, nicht an der Symboldauer.

**Aufgabe (Folien 158–161): Ressourcenrechnung ohne versteckten Overhead**
Gegeben: 10 RB à 12 Unterträger, 12 nutzbare Symbole, 1 Layer, 16-QAM, r = ¾, Rasterdauer 1 ms.

- **Modellwahl:** Idealisiertes Ressourcenbudget (Kästchen × Bits pro Kästchen × Code-Rate ÷ Zeit). Die 12 Symbole sind laut Aufgabe bereits nutzbar, Piloten/Steuerung sind also schon heraus → kein weiterer Abzug.
  ➕ Ein pauschaler zweiter Pilotabzug wäre eine Doppelzählung.
- **Rechenweg:**
  1. N_f = 10 · 12 = 120 Unterträger
  2. N_RE = 120 · 12 = 1440 Daten-Ressourcenelemente
  3. Q_m = log₂(16) = 4 → N_codiert = 1440 · 4 · 1 (Layer) = 5760 codierte Bits ➕ Layer-Faktor ·1 ausdrücklich hinschreiben
  4. N_info = 5760 · ¾ = 4320 **Informationsbits** ✏️ *Korrektur: nicht „Nutzbits“ – Nutzdaten wären erst nach Abzug von CRC/Protokollkosten*
  5. T = 1 ms = 10⁻³ s
  6. R = 4320 bit / 10⁻³ s = 4,32 · 10⁶ bit/s = **4,32 Mbit/s** (plausibel: 10 Blöcke = kleiner Kanalanteil → einige Mbit/s)
- **Gültigkeitsgrenzen** ✏️ *Korrektur: fehlten in der Antwort, gehören zur Prüfungsantwort dazu:*
  ➕ Lehrbudget vor der **TBS-Quantisierung**: die Informationsmenge wird in echten Systemen auf eine zulässige Transportblockgröße gerundet.
  ➕ **CRC und weitere Protokollkosten** sind nicht abgezogen → Nutzdatenrate kleiner.
  ➕ **Blockfehler und HARQ-Wiederholungen** nicht berücksichtigt (Goodput ∝ 1 − BLER, KP5).
  ➕ Annahme: alle genannten Elemente tragen wirklich Daten, 1 Layer, Modulation/Code-Rate über das ganze Raster konstant.
  → 4,32 Mbit/s sind eine **Obergrenze** für diese Zuweisung, keine garantierte Rate.

**Formelkarten (Kurzform)**

| Formel | Wann | Einheiten | Falle |
|---|---|---|---|
| B_RB = 12 · Δf | Bandbreite von n Blöcken; Blöcke pro Kanal | Δf in kHz → kHz | RB ist Frequenzbegriff (12 Unterträger), Dauer separat; Schutzbänder nicht enthalten |
| N_RE = N_RB · 12 · N_sym | Zahl der Daten-Kästchen | ohne Einheit; N_sym nur Datensymbole | Overhead nicht doppelt abziehen, wenn „nutzbar“ schon gegeben |
| N_info = N_RE · Q_m · r · Layer | Informationsbits im Raster | Q_m = log₂M in bit/Symbol | Q_m = log₂M, nicht M; Code-Rate nicht vergessen (codiert ≠ Information) |
| R = N_info / T | Datenrate | T in s → bit/s | ms → s; Ergebnis = Obergrenze vor TBS, CRC, BLER |
