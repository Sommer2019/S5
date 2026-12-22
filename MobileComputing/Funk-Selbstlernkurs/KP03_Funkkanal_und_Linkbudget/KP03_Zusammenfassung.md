# KP03 – Funkkanal und Linkbudget (Folien 48–72): Zusammenfassung

**Leitfrage:** Ein Roboter fährt hinter eine Gebäudeecke, und Pegel und Datenrate schwanken. Ist zu wenig Signal da, oder ist der Kanal ungünstig geformt?

## Themenblöcke

1. **Mehrweg und Freiraumdämpfung (48–51):** Der Empfänger sieht eine Summe verzögerter, gewichteter Kopien (Reflexion, Beugung, Streuung). Die Freiraumdämpfung gibt den Verlust bei freier Sicht an: doppelter Abstand kostet +6 dB, und die höhere Frequenz kostet mehr, weil die Antennenfläche ∝ λ² schrumpft.
2. **Linkbudget und Rauschen (52–56):** Das Linkbudget ist ein Kontoauszug in dB: Einnahmen sind Sendeleistung und Gewinne, Ausgaben sind die Verluste, das Ergebnis ist der Empfangspegel. Das Rauschen wächst mit der Bandbreite, dazu kommt die Rauschzahl. Daraus folgen SNR, Mindestpegel und Reserve.
3. **Empfang, Reserve und SINR (57–61):** Die Rechnung nach dem Prüfungsschema (Modellwahl – Rechenweg – Gültigkeitsgrenzen). Mit fremden Sendern zählt das SINR. Ein starker Pegel garantiert keine gute Verbindung, und in einem interferenzbegrenzten System hilft mehr Leistung nicht.
4. **Frequenzselektivität und Doppler (62–66):** Ein Echo dreht den Zeiger frequenzabhängig, so entsteht ein Kamm aus Bergen und Tälern. Ist die Signalbandbreite größer als die Kohärenzbandbreite, ist der Kanal selektiv und muss entzerrt werden (später OFDM). Bewegung verschiebt die Frequenz (Doppler), und der Kanal muss laufend nachgeführt werden.
5. **Shannon-Grenze (67–72):** C = B·log₂(1+SNR) ist die Obergrenze. Bandbreite wirkt linear, das SNR logarithmisch. Bei fester Leistung bringt doppelte Bandbreite weniger als den Faktor 2. Reale Systeme liegen wegen Overhead darunter.

## Formelsammlung

| Formel | wann | Einheiten |
|---|---|---|
| y(t) = Σ aℓ(t)·x(t − τℓ) + n(t) | Mehrweg beschreiben | a dimensionslos (Zeiger), τ = Umweg/c in s |
| L_FS = 32,45 + 20·lg(f/MHz) + 20·lg(d/km) | Streckenverlust bei freier Sicht | f in MHz, d in km, Ergebnis in dB |
| ΔL = 20·lg(f₂/f₁) | Mehrverlust einer anderen Frequenz | gleiche Einheit für beide f, Ergebnis in dB |
| P_r = P_t + G_t + G_r − L | Empfangspegel | dBm, dBi, dB, Ergebnis in dBm |
| N = −174 + 10·lg(B/1 Hz) + NF | Rauschpegel | B in Hz, NF in dB, Ergebnis in dBm |
| SNR = P_r − N;  M = P_r − (N + SNR_gef) | reicht der Link? | dBm − dBm ergibt dB |
| SINR = P_S / (P_I + P_N) | mit fremden Sendern | Leistungen in mW addieren |
| H(f) = 1 + a·e^(−j2πfτ), Einbrüche alle 1/τ | Echo im Frequenzbild | τ in s, ergibt Hz |
| B_c ≈ 1/(5·τ_rms) | flach oder selektiv? | τ_rms in s, ergibt Hz |
| f_D = (v/λ)·cos θ | wie schnell ändert sich der Kanal? | v in m/s, λ in m, θ in Grad, Ergebnis in Hz |
| C = B·log₂(1 + SNR) | Obergrenze der Datenrate | B in Hz, SNR linear, Ergebnis in bit/s |

## Typische Fallen

- **dB vs. dBm:** dBm ± dB = dBm, dBm − dBm = dB. Zwei dBm-Werte **nie addieren**, Leistungen in mW addieren (−90 dBm + −90 dBm = −87 dBm).
- **20·log vs. 10·log:** Der Abstand geht quadratisch ein (2× d = +6 dB), die Bandbreite linear (2× B = +3 dB). Amplitude ↔ Leistung: |H| = 0,3 entspricht −10 dB.
- **Einheiten:** B in **Hz** (nicht MHz), v in **m/s** (km/h ÷ 3,6), GHz = 10⁹ Hz, Faktor 1000 zwischen ns, µs und ms. Taschenrechner bei Winkeln in Grad auf **DEG**.
- **Shannon:** SNR **linear** einsetzen, log₂ verwenden (log₁₀ x / 0,301). Faktor 1,49 bedeutet +49 %.
- **Antennengewinn** ist Bündelung und erzeugt keine Leistung. Weggedreht kann eine Richtantenne schlechter sein als ein Rundstrahler.
- **Modellwahl:** Ist der Pfadverlust vorgegeben, ist das nicht automatisch „Freiraum“. Freiraum gilt nur bei freier Sicht im Fernfeld, hinter der Ecke ist es eine optimistische Schätzung.
- **τ_rms** ist nicht die größte Verspätung, sondern die leistungsgewichtete Streuung. **B_c** ist eine grobe Faustregel.
- **Starker Pegel ≠ gutes SINR.** Ein interferenzbegrenztes System profitiert nicht von mehr Leistung.
- **Kapazität ≠ Nutzdatenrate:** Sie gilt für AWGN mit idealer Codierung. Real kommen Overhead, Schwund und Interferenz dazu.
