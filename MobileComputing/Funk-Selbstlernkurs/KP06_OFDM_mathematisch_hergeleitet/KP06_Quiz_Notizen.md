# KP06 – Abschlussquiz: OFDM mathematisch hergeleitet

**1. Ein 5G-Campusnetz nutzt Δf = 30 kHz. Wie lang ist die Nutzdauer T_u?**
- a) ✅ **33,3 µs**: 1/(30·10³ Hz)
- b) 33,3 ms (Präfix verwechselt: 1/30 statt 1/30 000)
- c) 3,33 µs (Faktor 10 daneben, das wären 300 kHz)
- d) 30 µs (kein Kehrwert gebildet, Zahl übernommen)

**2. Bandbreite fest 20 MHz, die Trägerzahl wird von 64 auf 1024 erhöht. Was passiert?**
- a) ✅ **Δf wird kleiner, T_u länger, dasselbe Echo ist relativ kleiner**: T_u ≈ N/B
- b) Δf wird größer, T_u kürzer (Richtung verdreht)
- c) T_u bleibt gleich, es passen nur mehr Daten hinein (T_u hängt an Δf)
- d) Die Echoverzögerung sinkt (τ hängt nur vom Umweg ab)

**3. Der Trägerabstand ist versehentlich 1,5/T_u statt 1/T_u. Was folgt?**
- a) „Besser, weil sich die Träger weniger überlappen“ (falsch, die Nullstellen treffen nicht mehr, die Orthogonalität geht verloren)
- b) ✅ **Übersprechen: Der Nachbar trägt ≈ |sinc(1,5)| = 1/(1,5π) ≈ 21 % bei**
- c) 0 %, weil sinc überall Nullstellen hat (nur bei ganzzahligem x)
- d) 150 % (der Faktor ist keine Übersprech-Angabe)

**4. IFFT mit N = 4, nur X[2] = 1 belegt, alle anderen 0. Welcher Zeitvektor entsteht?**
- a) [1; −1; 1; −1] (Faktor 1/N vergessen)
- b) [0,25; 0,25j; −0,25; −0,25j] (das wäre Träger 1)
- c) ✅ **[0,25; −0,25; 0,25; −0,25]**: (1/4)·j^(2n) = (1/4)·(−1)ⁿ
- d) [0,25; 0,25; 0,25; 0,25] (das wäre Träger 0, der Gleichanteil)

**5. Der Sender rechnet die IFFT richtig (+j, 1/N). Der Empfänger nutzt versehentlich +j statt −j in der FFT. Folge?**
- a) Alle Symbole sind um den Faktor N zu klein (das wäre ein Normierungsfehler)
- b) Alle Symbole sind um 90° gedreht (es entsteht keine feste Drehung)
- c) ✅ **Das Symbol von Träger k landet auf Träger N − k (gespiegelt)**
- d) Keine Folge, weil das Vorzeichen egal ist (falsch, nur −j dreht die Senderdrehung zurück)

**6. Kanal: direkter Pfad und ein Echo 3 Samples später (dazwischen nichts). Wie viele Präfix-Samples sind mindestens nötig?**
- a) 1 (Anzahl der Echos gezählt)
- b) 2 (Anzahl der von null verschiedenen Taps gezählt)
- c) ✅ **3**: Die Kanallänge reicht von ℓ = 0 bis 3, also L_h = 4 → N_CP ≥ L_h − 1 = 3
- d) 4 (L_h ohne „minus 1“)

**7. N = 2048, N_CP = 160. Welchen Anteil der gesamten Symbolzeit belegt das Präfix?**
- a) ✅ **≈ 7,25 %**: 160/2208
- b) ≈ 7,81 % (Nenner = Nutzzeit, das ist α_u)
- c) ≈ 92,75 % (das ist der Nutzanteil η)
- d) ≈ 0,0725 % (ein Bruch noch einmal durch 100 geteilt)

**8. Das Präfix ist 4,7 µs lang. Auf einem Freigelände gibt es ein Echo mit 6 µs Verzögerung (≈ 1,8 km Umweg). Was passiert?**
- a) Nichts, das Präfix löscht alle Echos (es schützt nur bis T_CP)
- b) ✅ **Ein Teil des Vorgängers gerät ins FFT-Fenster. Es entstehen Störungen zwischen Blöcken und zwischen Trägern, und Y = H·X + W gilt nicht mehr exakt.**
- c) Nur das SNR sinkt um 3 dB (es ist keine reine Rauschfrage)
- d) Der Empfänger verlängert das Präfix automatisch (die Länge legt der Sender fest)

**9. Eₛ/N₀ = 20 dB vor dem Kanal, ein Träger hat |H| = 0,1. Wie groß ist das SNR auf diesem Träger nach ZF?**
- a) 20 dB (ZF stellt das SNR nicht wieder her)
- b) 10 dB (10·lg(0,1) statt 20·lg(0,1), Amplitude vs. Leistung)
- c) ✅ **0 dB**: 20 dB + 20·lg(0,1) = 20 − 20; ZF ändert das SNR nicht
- d) −20 dB (nur die Kanaldämpfung genommen, die 20 dB vergessen)

**10. |H| = 1, Eₛ/N₀ = 20 dB. Wie groß ist |G_MMSE|?**
- a) ✅ **≈ 0,99**: N₀/Eₛ = 10⁻² = 0,01 → 1/(1 + 0,01)
- b) ≈ 0,048 (20 dB direkt als 20 eingesetzt: 1/(1 + 20))
- c) ≈ 0,91 (20 dB fälschlich als Faktor 10: 1/(1 + 0,1))
- d) 1 genau (MMSE ist nie exakt ZF, solange Rauschen da ist)
