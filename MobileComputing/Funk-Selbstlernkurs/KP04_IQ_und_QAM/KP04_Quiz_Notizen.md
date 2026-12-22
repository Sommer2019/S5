# KP04 – Abschlussquiz I/Q und QAM (Notizen)

**1. Warum kann ein Signal auf einer Trägerfrequenz zwei unabhängige Zahlen I und Q tragen?**
- ✅ Cosinus und Sinus derselben Frequenz sind orthogonal, das Produkt ist über ganze Perioden gemittelt null.
- I und Q auf zwei leicht unterschiedlichen Frequenzen (falsch: Beide liegen auf derselben Frequenz.)
- I in der ersten Symbolhälfte, Q in der zweiten (falsch: Beide werden gleichzeitig gesendet.)
- I bestimmt die Leistung, Q die Frequenz (falsch: I und Q sind zwei Gewichte für cos und sin.)

**2. Ein kleiner Frequenzfehler im Empfänger. Was zeigt das I/Q-Diagramm über viele Symbole?**
- ✅ Die Punktwolke dreht sich immer weiter, weil der Phasenfehler mit der Zeit wächst.
- Einmalige feste Drehung (falsch: Das wäre ein reiner Phasenfehler.)
- Nichts, der Tiefpass entfernt das (falsch: Der Tiefpass entfernt nur den Anteil bei 2f_c.)
- Die Punkte werden größer (falsch: Ein Frequenzfehler dreht die Punkte, er skaliert sie nicht.)

**3. 20 Msym/s mit 256-QAM: Wie hoch ist die codierte Bitrate?**
- ✅ 160 Mbit/s (20·10⁶ · log₂256 = 20·10⁶ · 8).
- 5,12 Gbit/s (falsch: mit M statt mit log₂M gerechnet.)
- 80 Mbit/s (falsch: Das wären 4 Bit, also 16-QAM.)
- 160 Mbit/s Goodput (falsch: Das ist die codierte Rate, der Goodput ist kleiner wegen Code-Rate, Overhead und BLER.)

**4. Warum teilt man 16-QAM durch √10?**
- ✅ Die mittlere Energie ist 5 + 5 = 10. Durch √10 wird sie 1, weil die Energie quadratisch mit der Amplitude geht.
- Damit jeder Punkt die Energie 1 hat (falsch: Nur der Mittelwert ist 1, die Punkte haben 0,2 / 1,0 / 1,8.)
- Weil die Ecke den Betrag √10 hat (falsch: Die Ecke 3 + 3j hat den Betrag √18.)
- Weil es 10 Amplitudenstufen gibt (falsch: Es gibt 4 Stufen pro Achse.)

**5. Lehrmapping (00→−3, 01→−1, 11→+1, 10→+3; erste 2 Bits I): Welches Symbol ergibt 1100?**
- ✅ (+1 − 3j)/√10, 4. Quadrant, Phase ≈ −71,6° (= 288,4°).
- (−3 + 1j)/√10, 2. Quadrant (falsch: I und Q vertauscht.)
- (+3 − 3j)/√10, weil 11 binär 3 ist (falsch: binär gezählt statt nach der Gray-Tabelle.)
- (+1 − 3j)/√10, Phase ≈ +71,6° (falsch: Vorzeichen bzw. Quadrant ignoriert, Q < 0 liegt unten.)

**6. Wozu dient das Gray-Mapping?**
- ✅ Nachbarpunkte unterscheiden sich in nur 1 Bit, eine typische Verwechslung kostet dann nur 1 Bitfehler.
- Es vergrößert d_min (falsch: Lage und Abstand der Punkte bleiben gleich.)
- Es senkt die Sendeleistung (falsch: Es ändert nur die Zuordnung der Bits.)
- Es verhindert Symbolfehler (falsch: Symbolfehler passieren genauso oft, sie kosten nur weniger Bits.)

**7. Empfangen r = 0,55 − 0,70j (normierte 16-QAM, Schwellen 0 und ±0,632). Wie wird entschieden?**
- ✅ I = +1/√10, Q = −3/√10 (0,55 liegt zwischen 0 und 0,632; −0,70 liegt unter −0,632).
- I = +3/√10, Q = −3/√10 (falsch: 0,55 liegt noch unter der Schwelle 0,632.)
- I = +1/√10, Q = −1/√10 (falsch: −0,70 liegt schon jenseits von −0,632.)
- I = +3/√10, Q = −1/√10 (falsch: beide Achsen falsch eingeordnet.)

**8. Wechsel von 64-QAM auf 256-QAM bei gleicher Leistung: Was stimmt?**
- ✅ +2 Bit pro Symbol, d_min halbiert sich etwa (0,309 → 0,153), also rund 6 dB mehr SNR nötig.
- +4 Bit, Abstand bleibt gleich (falsch: 8 − 6 = 2 Bit; gerade die Normierung lässt die Punkte zusammenrücken.)
- Nur 3 dB mehr (falsch: Der Abstand ist eine Amplitude, also 20·lg 2 ≈ 6 dB.)
- Die Rate vervierfacht sich (falsch: Sie steigt nur um den Faktor 8/6 ≈ 1,33.)

**9. 16-QAM mit r = ¾ gegen 64-QAM mit r = ½ am Campusrand: Was gilt ohne weitere Angaben?**
- ✅ Beide tragen 3 Informationsbits pro Symbol. Der Goodput hängt von SNR und Fehlerkurven (BLER) ab.
- 64-QAM gewinnt immer (falsch: Die Code-Rate ½ und der kleinere Abstand werden ignoriert.)
- 16-QAM gewinnt immer (falsch: Der stärkere Code von 64-QAM wird ignoriert.)
- 64-QAM: 3, 16-QAM: 4 Informationsbits (falsch: Bei 16-QAM fehlt die Code-Rate, 4·¾ = 3.)

**10. Kanal 10 MHz, α = 0,25: Wie hoch ist die größte Symbolrate, und was gilt für ISI?**
- ✅ 8 Msym/s (10 MHz / 1,25). Bei exaktem Timing gibt es keine ISI durch die Pulsform, Mehrwege und Taktversatz können aber trotzdem ISI erzeugen.
- 12,5 Msym/s (falsch: multipliziert statt dividiert.)
- 20 Msym/s nach dem Abtasttheorem (falsch: falsche Formel, das Abtasttheorem ist nicht das Nyquist-ISI-Kriterium.)
- 8 Msym/s, ISI in jedem Kanal ausgeschlossen (falsch: Das Kriterium hilft nicht gegen Mehrwegeechos.)
