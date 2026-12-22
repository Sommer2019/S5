### Abschnitt 3 – Folien 137–139, 141–144, 151–153: Echos und zyklisches Präfix

**F1 (Quiz): Warum kopiert man das Blockende ins Schutzintervall, statt eine Pause (Nullen) zu senden?**
→ ✅ Eine Pause hält zwar den Vorgänger fern, aber im Fenster fehlen dann die zyklischen Vorgängerwerte. Die Faltung wird nicht zirkulär, und die FFT liefert keinen einzelnen Faktor je Träger.
- Falle „mehr Energie, besseres SNR“: Das Präfix wird im Empfänger ohnehin verworfen, Energie ist nicht der Grund.
- Falle „Vorgänger ragt weiter ins Fenster“: Das verhindert auch die Pause, das Problem ist das fehlende *zyklische* Echo (y[0] bekommt 0 statt d).
- Falle „Pause müsste doppelt so lang sein“: Beide brauchen dieselbe Mindestlänge.

**F2 (Quiz): 5 Taps (direkter Pfad + Echos mit 1, 2, 3, 4 Samples). Wie viele Präfix-Samples sind mindestens nötig?**
→ ✅ 4, denn N_CP ≥ L_h − 1 = 5 − 1.
- Falle „5“: Taps gezählt statt Verzögerung, der direkte Pfad braucht keinen Schutz.
- Falle „3“: zu kurz, das Echo mit 4 Samples ragt in den Vorgänger.
- Falle „10“: Es gibt keinen Sicherheitsfaktor in der Regel (Reserve ist eine Designentscheidung).

**F3 (Aufgabe, Folien 151–153): Nutzblock 1024 Samples, Präfix 72 Samples. a) Nutz- und Präfixanteil an der Gesamtzeit, b) Präfixanteil bezogen auf die Nutzzeit, c) Modellwahl, Rechenweg, Grenzen, d) Zusatz: Präfixdauer bei T_u = 66,7 µs, reicht sie für das Hallenecho (0,7 µs)?**

*Modellwahl:* ➕ Rechnen mit Samplezahlen statt Zeiten ist erlaubt, weil Präfix und Nutzteil mit **derselben Abtastzeit** T_s gesendet werden. T_s kürzt sich heraus.

*Rechenweg:*
- Gesamt: N + N_CP = 1024 + 72 = 1096 Samples
- a) α_ges = N_CP / (N + N_CP) = 72 / 1096 ≈ **6,57 %**
  η = N / (N + N_CP) = 1024 / 1096 ≈ **93,43 %** ✏️ *Korrektur: 93,43 %, nicht 93,34 % (Zahlendreher)*
- Probe: η + α_ges = 93,43 % + 6,57 % = 100 % ✅ (mit 93,34 % wären es 99,91 %, so wäre der Dreher aufgefallen)
- b) α_u = N_CP / N = 72 / 1024 = 0,0703 = **7,03 %**
  ➕ 6,57 % und 7,03 % beschreiben **dasselbe** Präfix mit verschiedenen Nennern. Nur η + α_ges = 1, α_u gehört nicht in diese Summe.
- d) T_s = T_u / N = 66,7 µs / 1024 ≈ **65,1 ns**
  T_CP = N_CP · T_s = 72 · 65,1 ns ≈ **4,69 µs** > 0,7 µs → das Präfix reicht.
  ➕ Reserve ≈ 4,69 / 0,7 ≈ 6,7-fach. Es hält Echos bis ≈ 1,4 km Umweg aus (4,69 µs · 300 m/µs), dazu Reserve für kleine Timingfehler.
  ➕ Die Werte entsprechen LTE mit 15 kHz und 10 MHz Bandbreite.

c) *Gültigkeitsgrenzen:* CP-Modell, gleichlange Blöcke, stabiler Kanal. ✏️ *Korrektur: zu allgemein. Ein stabiler Kanal ist eine Bedingung für die zirkuläre Faltung, nicht für die Overhead-Rechnung.* Konkret:
- ➕ Gezählt ist nur der Zeit-Overhead des Präfixes. Referenzsignale, Steuerkanäle und freie Randträger kosten zusätzlich, der echte Nutzanteil ist also < 93 %.
- ➕ Das Präfix ist nicht in jedem Symbol gleich lang (NR: das erste pro halber ms ist länger). Die Rechnung gilt für ein einzelnes Symbol.
- ➕ Der Overhead sagt nichts darüber, ob das Präfix **reicht**. Das hängt vom längsten Echo und von der Timing-Reserve ab, siehe d).

---

**Formelkarten A3 (Kurzform)**

| Formel | Wann | Einheiten | Falle |
|---|---|---|---|
| y[n] = Σ_ℓ h[ℓ]·x[n−ℓ] (lineare Faltung) | Mehrwege im Sample-Takt beschreiben | h[ℓ] komplex; ℓ = τ/T_s in Samples; L_h = Anzahl Taps | L_h zählt den direkten Pfad mit; Kanal im Block konstant |
| y[n] = Σ_{ℓ=0}^{L_h−1} h[ℓ]·x[(n−ℓ) mod N] (zirkulär) | Begründen, warum die FFT danach einen Faktor je Träger liefert | wie oben, N = Blocklänge | (−1) mod 4 = 3; gilt nur mit ausreichendem CP, entferntem CP und richtigem Fenster |
| N_CP ≥ L_h − 1, als Zeit T_CP ≥ τ_max, T_s = T_u/N | Prüfen, ob ein Präfix für eine Umgebung reicht | Samples bzw. s | **minus 1**; Samples und Zeit nicht mischen; Timingfehler verbrauchen Reserve |
| η = N/(N+N_CP), α_ges = N_CP/(N+N_CP), α_u = N_CP/N | Zeitkosten des Präfixes | Samplezahlen (T_s kürzt sich) | **Nenner!** Nur η + α_ges = 1; nur CP-Overhead, nicht der gesamte Overhead |
