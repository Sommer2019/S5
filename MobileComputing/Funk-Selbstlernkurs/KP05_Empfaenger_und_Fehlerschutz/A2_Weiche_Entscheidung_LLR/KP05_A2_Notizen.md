### Abschnitt 2 – Folien 103–109: Harte Entscheidung und weiche Information (LLR)

**F1 (Quiz): Bit 0 steht im Zähler. Bit A hat LLR −0,2, Bit B hat LLR +6. Was stimmt?**
→ ✅ **A ist eher eine 1, aber fast ein Münzwurf (≈ 55 %); B ist sehr sicher eine 0 (≈ 99,8 %).** Das Vorzeichen ist das Bit, der Betrag die Sicherheit.
- Falle „A zu 0,2 % eine 1, B zu 6 % eine 0“: Der Betrag ist keine Prozentzahl, sondern der ln eines Verhältnisses.
- Falle „A eher 0, weil der Betrag klein ist“: Das Bit bestimmt nur das Vorzeichen.
- Falle „beide gleich sicher“: Der Betrag unterscheidet sich (0,2 vs. 6).

**F2 (Quiz): BPSK/AWGN, gleiches r, die Rauschvarianz σ² verdoppelt sich. Was passiert mit dem LLR?**
→ ✅ **Es halbiert sich**, weil σ² im Nenner von L = 2r/σ² steht. Derselbe Empfangswert ist dann weniger aussagekräftig.
- Falle „Faktor √2“: Im Nenner steht die Varianz σ², nicht σ.
- Falle „bleibt gleich“: Das Vorzeichen bleibt, die Sicherheit (der Betrag) sinkt.
- Falle „verdoppelt sich“: Mehr Rauschen bedeutet weniger Information, nicht mehr.

**F3 (Folienaufgabe 106–109): BPSK (Bit 0 → +1, Bit 1 → −1), gleich wahrscheinliche Bits, reelles Gaußsches Rauschen mit Varianz 0,2, empfangen r = 0,3. LLR? Bedeutung von Vorzeichen und Betrag? P(Bit 0)?**

1. **Konvention:** Bit 0 steht im Zähler → L > 0 bevorzugt Bit 0.
2. **Modellwahl:** BPSK ±1, reelles AWGN, gleich wahrscheinliche Bits, bekannte Varianz.
   ➕ Begründung: Bei gleicher Varianz kürzen sich die Vorfaktoren der Gaußdichten, und gleiche Priors liefern keinen Prior-Term. Beim Logarithmieren fallen die quadratischen Terme weg ((r+1)² − (r−1)² = 4r). Es bleibt L = 2r/σ².
3. **Rechnung:** L = 2r/σ² = (2 · 0,3)/0,2 = **3**
4. ➕ **Kontrolle:** 0,2 ist bereits die Varianz σ² und wird direkt eingesetzt. Mit σ = 0,2 (σ² = 0,04) käme fälschlich L = 15 heraus.
5. **Vorzeichen:** + → **Bit 0**.
6. **Betrag:** p(r|0)/p(r|1) = e³ ≈ **20,1**
   ➕ Deutung: Der Empfangswert 0,3 ist unter „Bit 0 gesendet“ etwa 20-mal wahrscheinlicher als unter „Bit 1 gesendet“. Der Betrag 3 ist selbst keine Wahrscheinlichkeit.
7. **Wahrscheinlichkeit:** P(b=0 | r) = e³/(1 + e³) = 1/(1 + e⁻³) ≈ **95 %**
   ➕ Die harte Entscheidung meldet nur „0“, die weiche „0 mit ≈ 5 % Restzweifel“. Diese Information nutzt der Decoder.
   ➕ Plausibilität: r = 0,3 liegt nah an der Schwelle, aber σ = √0,2 ≈ 0,45 ist klein gegen den Abstand 1 zu den Sendepunkten, also ist das Ergebnis recht sicher.
8. ➕ **Gültigkeitsgrenzen** ✏️ *Korrektur: In der Antwort fehlten sie.*
   - Die Formel gilt nur für BPSK ±1, reelles AWGN und gleich wahrscheinliche Bits.
   - σ² muss richtig geschätzt sein, sonst sind die Sicherheiten falsch kalibriert, auch wenn das Vorzeichen stimmt.
   - Bei Schwund mit Kanalgewinn oder bei QAM mit mehreren Bits pro Symbol braucht man eine erweiterte bzw. genäherte Formel.

---

#### Formelkarten (Kurzform)

| Formel | Wann | Einheiten | Falle |
|---|---|---|---|
| L(b) = ln [Pr(b=0\|r) / Pr(b=1\|r)]; P(b=0\|r) = 1/(1+e^(−L)) | weiche Information für den Decoder; Vorzeichen = Bit, Betrag = Sicherheit | dimensionslos | Betrag ≠ Wahrscheinlichkeit; ln statt lg; Konvention (welches Bit im Zähler) |
| L = 2r/σ² | BPSK ±1, reelles AWGN, gleiche Priors | r in Einheiten des Mappings, σ² = Varianz pro Achse | σ² statt σ; doppeltes σ² → halbes L; σ² muss geschätzt werden |
| L_gesamt = L₁ + L₂ + … | mehrere unabhängige Beobachtungen desselben Bits (Decoder, Soft Combining) | – | nur bei unabhängigen Beobachtungen; harte Mehrheit ≠ weiche Summe |
