### KP3 – Abschlussquiz: Funkkanal und Linkbudget

**1. Die Zelle sendet mit 20 dBm, die Antenne der Basisstation hat 10 dBi, die des Roboters 2 dBi. Der Pfadverlust beträgt 100 dB, Kabel und Körper kosten 2 dB. Wie groß ist der Empfangspegel?**
- ✅ −70 dBm (20 + 10 + 2 − 100 − 2)
- −70 dB (falsche Einheit: Ein absoluter Pegel steht in dBm)
- −94 dBm (Antennengewinne abgezogen statt addiert)
- +70 dBm (Vorzeichenfehler bei den Verlusten)

**2. IoT-Empfänger mit 10 MHz Bandbreite und 6 dB Rauschzahl. Wie groß ist sein Rauschpegel (bei etwa 290 K)?**
- ✅ −98 dBm (−174 + 10·lg(10⁷) + 6 = −174 + 70 + 6)
- −158 dBm (B in MHz statt Hz eingesetzt)
- −28 dBm (20·log statt 10·log)
- −104 dBm (Rauschzahl vergessen)

**3. Bei freier Sicht fährt der Roboter von 100 m auf 400 m. Um wie viel steigt die Freiraumdämpfung?**
- ✅ um etwa 12 dB (20·lg 4, also zwei Verdopplungen à 6 dB)
- um etwa 6 dB (nur eine Verdopplung gezählt)
- um etwa 24 dB (das wäre 40·log)
- um 300 % (Die Freiraumdämpfung wird in dB angegeben, nicht in Prozent)

**4. Nutzsignal −70 dBm, Interferenz −80 dBm, Rauschen −95 dBm. Wie groß ist das SINR ungefähr?**
- ✅ etwa 10 dB (I + N in mW ≈ −79,9 dBm, die Interferenz dominiert)
- 25 dB (das ist das SNR ohne Interferenz)
- 105 dB (dBm-Werte addiert: −80 + (−95) = −175)
- 0 dB (dafür müsste die Interferenz so stark sein wie das Signal)

**5. Ein Echo legt 150 m mehr zurück (Zweipfadkanal). In welchem Frequenzabstand liegen die Einbrüche?**
- ✅ alle 2 MHz (τ = 150 m / c = 500 ns, 1/τ = 2 MHz)
- alle 0,5 MHz (τ in µs direkt als MHz gelesen)
- alle 2 kHz (ns mit µs verwechselt)
- alle 150 MHz (Umweg direkt als Frequenz genommen)

**6. τ_rms = 50 ns, ein Dienst nutzt 1,4 MHz. Ist der Kanal für ihn flach oder selektiv?**
- ✅ flach, weil B_c ≈ 1/(5·50 ns) = 4 MHz > 1,4 MHz
- selektiv, weil 1/τ_rms = 20 MHz (Faktor 5 vergessen, und selbst dann wäre 1,4 < 20 flach)
- selektiv, weil jedes Mehrwegsignal selektiv ist (Es entscheidet das Verhältnis der Bandbreiten)
- ohne Empfangspegel nicht entscheidbar (Der Pegel spielt dafür keine Rolle)

**7. Ein Fahrzeug fährt mit 36 km/h direkt auf die Basisstation zu (3,5 GHz, λ ≈ 8,57 cm). Wie groß ist der Doppler?**
- ✅ etwa 117 Hz (v = 10 m/s, 10 / 0,0857 m)
- etwa 420 Hz (km/h nicht umgerechnet)
- etwa 0,12 Hz (λ in mm eingesetzt)
- 0 Hz, weil die Station steht (Es zählt die Relativbewegung)

**8. SNR = 0 dB bei 10 MHz. Wie groß ist die Shannon-Kapazität?**
- ✅ 10 Mbit/s (0 dB sind linear 1, log₂(2) = 1 bit/s/Hz)
- 0 bit/s (0 dB heißt Signal gleich Rauschen, nicht „kein Signal“)
- etwa 3 Mbit/s (log₁₀ statt log₂)
- 10 bit/s (B nicht in Hz eingesetzt)

**9. Bei einer Frequenz ist |H| = 0,5. Wie stark sinkt die empfangene Leistung dort?**
- ✅ um etwa 6 dB (Leistung ∝ |H|² = 0,25, also 20·lg 0,5)
- um etwa 3 dB (das gilt für einen Leistungsfaktor von 0,5, hier ist aber die Amplitude halbiert)
- um 50 % (gleicher Fehler: Amplitude und Leistung verwechselt)
- um 0,5 dB (Faktor mit dB verwechselt)

**10. Hinter der Ecke liefert die Freiraumformel 90 dB, gemessen werden 110 dB. Beste Erklärung?**
- ✅ keine freie Sicht: Die Freiraumformel ist nur eine optimistische Grenze, der Rest ist Zusatzverlust durch Beugung und Abschattung
- Messfehler, die Formel ist exakt (exakt ist sie nur unter ihren Annahmen)
- die Luft absorbiert 20 dB (bei 3,5 GHz auf Campusdistanzen vernachlässigbar)
- GHz statt MHz eingesetzt (das ergäbe rund 60 dB Unterschied, nicht 20 dB)

**11. Starker Pegel (−55 dBm), aber sehr niedrige Datenrate und SINR = 2 dB. Wahrscheinlichste Ursache?**
- ✅ Interferenz durch eine fremde Zelle: genug Signal, aber ungünstige Störlage
- zu wenig Signal, mehr Sendeleistung nötig (Der Pegel ist hoch, und mehr Leistung hebt auch die Störer)
- zu hohe Rauschzahl (bei −55 dBm ohne Bedeutung)
- Shannon-Grenze bei −55 dBm erreicht (Shannon ist keine Pegelgrenze)
