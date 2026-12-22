### Abschnitt 3 – Folien 110–113: Code-Rate, Paritätsprüfung, LDPC und Polar

**F1 (Quiz): Code-Rate r = 2/3. Wie groß ist der Mehraufwand an Prüfbits bezogen auf die Infobits?**
→ ✅ **50 %**: (N − K)/K = N/K − 1 = 1,5 − 1. Auf 2 Infobits kommt 1 Prüfbit.
- Falle „33 %“: 1 − r ist der Redundanzanteil an den **gesendeten** Bits, eine andere Bezugsgröße.
- Falle „67 %“: Das ist r selbst, also der Informationsanteil.
- Falle „150 %“: N/K ist ein Faktor, kein Mehraufwand (Faktor vs. Prozent).

**F2 (Quiz): Eine einzige Paritätsprüfung (XOR aller Bits = 0). Welcher Fall bleibt unbemerkt?**
→ ✅ **Genau zwei gekippte Bits.** Jedes gekippte Bit dreht das XOR-Ergebnis um, zwei Fehler heben sich auf.
- Falle „1 bzw. 3 gekippte Bits“: Ungerade Fehlerzahlen werden erkannt.
- Falle „gekipptes Prüfbit“: Das Prüfbit ist ein normales Bit der Prüfung, sein Kippen wird erkannt.

**F3 (Quiz): Welcher Code schützt in NR die Nutzdaten im DL-SCH?**
→ ✅ **LDPC** (auch für UL-SCH).
- Falle „Turbo“: Das nutzt LTE für die Transportdaten.
- Falle „Polar“: Den nutzt NR für zentrale Steuerinformation.
- Falle „nur CRC“: Eine CRC erkennt Fehler nur, sie korrigiert nicht.

**F4 (Rechnung): K = 3.840 Infobits, N = 7.680 codierte Bits, codierte Rate 36 Mbit/s; Prüfung x₁ ⊕ x₂ ⊕ x₃ ⊕ x₄ = 0, empfangen 1101.**

a) r = K/N = 3840/7680 = **0,5**
   ✏️ *Ergänzung: In der Antwort fehlte der Redundanzanteil.* 1 − r = **50 %** der gesendeten Bits sind Prüfinformation.
   ➕ Mehraufwand bezogen auf die Infobits: N/K − 1 = **100 %** (ein Prüfbit pro Infobit).
   ➕ r = 0,5 ist eine niedrige, also robuste Rate, passend für einen schlechten Kanal (Roboter weit weg).

b) R_info = r · R_coded = 0,5 · 36 Mbit/s = **18 Mbit/s**
   ➕ Das ist die Informationsrate **vor** Blockfehlern und Wiederholungen, also noch kein Goodput (siehe A4).

c) 1 ⊕ 1 ⊕ 0 ⊕ 1 = **1 ≠ 0** → Prüfung verletzt, Fehler erkannt, Ort unbekannt.
   ➕ Genauer: Eine **ungerade** Zahl von Bits ist gekippt (1 oder 3), das lässt sich nicht unterscheiden.
   ➕ Folge: Der Empfänger kann nicht korrigieren, nur verwerfen und eine Wiederholung anfordern (→ HARQ). Zum Korrigieren braucht man mehrere gekoppelte Prüfungen.
   ➕ Umkehrschluss: Ein Ergebnis 0 hätte Fehlerfreiheit nicht bewiesen, denn zwei gekippte Bits bleiben unbemerkt.

---

#### Formelkarten (Kurzform)

| Formel | Wann | Einheiten | Falle |
|---|---|---|---|
| r = K/N; R_info = r · R_coded | Informationsanteil, Rate nach der Codierung | K, N Anzahlen; R in bit/s | K/N nicht vertauschen (r ≤ 1); Redundanzanteil 1 − r ≠ Mehraufwand N/K − 1; R_info ≠ Goodput |
| x₁ ⊕ x₂ ⊕ … = 0; H·xᵀ = 0 in GF(2); Syndrom = H·xᵀ | prüfen, ob ein Wort gültig ist | Bits 0/1, ⊕ = XOR | 1 ⊕ 1 = 0, nicht 2; eine Parität erkennt nur ungerade Fehlerzahlen; Erkennen ≠ Korrigieren |
| Codes: LTE Turbo (Daten); NR LDPC (DL-SCH/UL-SCH), Polar (Steuerung) | welcher Code für welchen Kanal | – | kanal- und releasespezifisch; LDPC wird iterativ mit LLRs decodiert |
