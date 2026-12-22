# KP04 – I/Q und QAM (Folien 73–97): Zusammenfassung

**Kapitelfrage (Campusnetz):** Die Bandbreite ist fest. Lohnt sich eine höhere QAM-Ordnung, um mehr Kameradaten zu übertragen?
**Antwort:** Nur wenn die zusätzlichen Bits trotz Kanalfehlern ankommen. Entscheidend ist der Goodput und nicht die Punktzahl.

## Themenblöcke
1. **I/Q-Prinzip.** Cosinus und Sinus derselben Frequenz sind orthogonal. Deshalb kann ein Symbol zwei Zahlen tragen, I und Q. Zusammen bilden sie einen Zeiger (Länge = Amplitude, Winkel = Phase). Der Empfänger mischt mit cos und −sin, der Tiefpass entfernt den Anteil bei 2f_c. Das funktioniert nur kohärent, also phasen- und frequenzsynchron. Ein Phasenfehler dreht die I/Q-Ebene.
2. **Alphabet und Bitrate.** M Punkte tragen log₂M codierte Bits. Die codierte Rate R_s · log₂M ist nicht die Nutzdatenrate. QPSK hat 4 gleich lange Punkte (±1 ± j)/√2.
3. **16-QAM bauen.** 16-QAM besteht aus zwei 4-PAM-Achsen (−3, −1, +1, +3), die mittlere Energie ist 10. Geteilt durch √10 ergibt sich die mittlere Energie 1 und damit ein fairer Vergleich. Einzelne Punkte haben 0,2 / 1,0 / 1,8. Beim Gray-Mapping (00, 01, 11, 10) unterscheiden sich Nachbarn in nur 1 Bit.
4. **Entscheiden.** Der Empfänger wählt den nächsten Punkt. Die Schwellen liegen in der Mitte zwischen den Punkten (optimal bei AWGN und gleich wahrscheinlichen Symbolen). Ein Fehler entsteht, wenn das Rauschen den Wert über eine Grenze schiebt.
5. **Mindestabstand.** Bei gleicher Leistung bedeuten mehr Punkte einen kleineren Abstand. Vierfache Punktzahl bringt +2 Bit, halbiert aber den Abstand, das kostet etwa 6 dB SNR.
6. **Goodput.** Die Informationsbits sind m · r. Es zählt aber G ∝ m · r · (1 − BLER). Die Linkadaption wählt Modulation und Code-Rate nach der Kanalqualität.
7. **Pulsformung.** Jedes Symbol gewichtet einen Puls. Raised-Cosine-Pulse erfüllen das Nyquist-ISI-Kriterium. Der Roll-off α tauscht Bandbreite gegen Robustheit beim Timing. Es bleiben Timing- und Mehrwegeprobleme, dafür kommt später OFDM.

## Formelsammlung
| Formel | Wann | Einheiten |
|---|---|---|
| s(t) = I·cos(2πf_c t) − Q·sin(2πf_c t) | zwei Zahlen in einer Schwingung | I, Q ohne Einheit; f_c in Hz |
| LP{2·s(t)·cos(2πf_c t)} = I; Q mit −2·sin | I/Q im Empfänger zurückgewinnen | – |
| m = log₂ M | Bits pro Symbol | bit/Symbol |
| R_coded = R_s · log₂ M | codierte Bitrate | Sym/s → bit/s |
| QPSK: (±1 ± j)/√2 | 4 Punkte, mittlere Energie 1 | – |
| E[I²] = 5, E[\|s\|²] = 10 → s = (I + jQ)/√10 | Normierung 16-QAM | – |
| \|s\| = √(I² + Q²), \|s\|² = I² + Q², φ ab +I-Achse | Betrag, Energie, Phase | φ in ° |
| ŝ = arg min \|r − s\|²; Schwellen 0, ±2/√10 | Entscheidung 16-QAM | – |
| d²_min = 6/(M − 1) | Robustheit vergleichen | – (normiert) |
| b = log₂M · r; R = R_s · log₂M · r | Informationsbits bzw. -rate | bit/Symbol; bit/s |
| G ∝ m · r · (1 − BLER) | Lohnt sich ein Verfahren? | – |
| B_RF ≈ (1 + α) · R_s ↔ R_s,max = B/(1 + α) | Bandbreite ↔ Symbolrate | Hz ↔ Sym/s |

**Phasenwinkel nach Quadrant** (α = arctan(|Q|/|I|)):
- 1. Quadrant: φ = α
- 2. Quadrant: φ = 180° − α
- 3. Quadrant: φ = 180° + α
- 4. Quadrant: φ = −α

## Typische Fallen
- **Amplitude oder Energie:** Man teilt durch √10, nicht durch 10. Halber Abstand bedeutet ≈ 6 dB, nicht 3 dB (20·lg).
- **Betrag ≠ Energie:** |s| hat eine Wurzel, |s|² nicht. j wird nie quadriert.
- **Quadranten:** arctan liefert nur −90° bis +90°. Den Quadranten zuerst bestimmen, gezählt gegen den Uhrzeigersinn ab rechts oben. Den Taschenrechner auf DEG stellen.
- **Normierung:** Nur der Mittelwert ist 1, die einzelnen Punkte nicht. Normierte und unnormierte Schwellen nicht mischen.
- **log₂:** Doppelt so viele Punkte bringen nur +1 Bit.
- **Codiert ≠ Nutzdaten ≠ Goodput:** Code-Rate, Overhead und BLER berücksichtigen. r = ¾ heißt ¾ Information.
- **Nyquist-ISI-Kriterium ≠ Abtasttheorem.** Die Pulse dürfen sich überlappen.
- **α ist ein Faktor (0,25),** kein Prozentwert. B_RF ist die Bandbreite beider Seiten.
- **Gültigkeitsgrenzen immer nennen:** ideales Sendesymbol, AWGN, gleich wahrscheinliche Symbole, Lehrmapping, exaktes Timing, kein Mehrwegekanal.
- **Sinnvoll runden:** 14,8 Msym/s, nicht 14,8148.
