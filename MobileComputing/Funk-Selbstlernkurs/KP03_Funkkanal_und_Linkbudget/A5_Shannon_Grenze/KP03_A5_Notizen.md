### Abschnitt 5 – Folien 67–72: Shannon-Grenze und spektrale Effizienz

**F1: 30 dB SNR bei 20 MHz. Welche Rechnung für die Shannon-Kapazität ist richtig?**
→ ✅ C = 20·10⁶ Hz · log₂(1 + 1000) ≈ **199 Mbit/s**, denn 30 dB sind linear 1000 und log₂(1001) ≈ 9,97 bit/s/Hz.
Warum die Fallen falsch sind: „log₂(1 + 30)“: Das SNR wurde in dB statt linear eingesetzt. „log₁₀(1 + 1000)“: falsche Basis. „20 · log₂(…) = 199 bit/s“: B nicht in Hz umgerechnet.

**F2: Bei 25 dB SNR: Leistung verdoppeln (+3 dB) oder Bandbreite verdoppeln bei gleichem SNR?**
→ ✅ **Die Bandbreite verdoppeln.** Die Kapazität steigt um 100 %, während +3 dB nur etwa +1 bit/s/Hz bringen (8,3 → 9,3 bit/s/Hz, rund +12 %). B wirkt linear, das SNR nur logarithmisch.
Warum die Fallen falsch sind: „Doppelte Leistung ergibt doppelte Kapazität“: Das SNR steht im Logarithmus. „Beides gleich, Faktor 2“: B steht davor, das SNR darin. „Kapazität ausgeschöpft“: Sie steigt immer weiter, nur langsam.
➕ Gleiches SNR bei doppelter Bandbreite braucht in der Praxis auch doppelte Leistung, siehe Rechenaufgabe.

**F3: Shannon ergibt 1,2 Gbit/s. Bekommt der Roboter 1,2 Gbit/s Nutzdaten?**
→ ✅ **Nein.** Die Kapazität ist eine Modellgrenze für AWGN mit idealer Codierung. Real gehen Overhead (Codierung, Referenzsignale, Steuerkanäle), Schwund und Interferenz ab.
Warum die Fallen falsch sind: „Shannon legt die 5G-Rate fest“: Die Folie sagt ausdrücklich, dass sie keine LTE- oder NR-Nutzdatenrate beschreibt. „Nur bei freier Sicht“: Freie Sicht beseitigt den Overhead nicht. „Real höher wegen MIMO“: MIMO kommt in einem späteren Kapitel und hebt die Grenze eines einzelnen Datenstroms nicht auf.

**F4: Rechenaufgabe „Bandbreite verdoppeln“** (10 dB SNR, Bandbreite ×2; Fall A: SNR konstant, Fall B: Empfangsleistung konstant, weißes Rauschen dominiert)

*Modellwahl:* Shannon-Kapazität für einen bandbegrenzten Kanal mit weißem gaußschem Rauschen (AWGN). B bleibt symbolisch und kürzt sich im Quotienten.
➕ *Ergänzt, fehlte in der Antwort.*

*Rechenweg:*
1. SNR linear: γ₀ = 10^(10/10) = **10** ➕ *Ergänzt: Das ist der Schritt mit der dB-Falle.*
2. Bezug: **C₀ = B · log₂(1 + 10) = B · log₂(11)**
3. Fall A: **C_A = 2B · log₂(11)**, also C_A/C₀ = **2**, das sind **+100 %**
4. Fall B: Bei doppelter Bandbreite verdoppelt sich die Rauschleistung: N₁ = 2N₀, also γ₁ = 10/2 = **5**
5. **C_B = 2B · log₂(1 + 5) = 2B · log₂(6)**
6. C_B/C₀ = 2·log₂(6)/log₂(11) = 2·2,585/3,459 ≈ **1,494**, das sind **+49,4 %**

✏️ *Korrektur der Bezeichnungen: In der Antwort hieß die alte Kapazität „C_A“ und das Ergebnis von Fall A „C_B“, und Fall B hieß danach ebenfalls „C_B“. Richtig: C₀ (Bezug), C_A (Fall A), C_B (Fall B).*
✏️ *Korrektur: nicht „1,4944 = 49,44 %“. Der Faktor 1,494 bedeutet +49,4 % Zuwachs (149,4 % der alten Kapazität).*

*Begründung:* Fall B fällt kleiner aus, weil doppelte Bandbreite doppelte Rauschleistung bedeutet.
➕ Die gleiche Leistung verteilt sich auf doppelt so viele Hertz, deshalb halbiert sich das SNR. Der Bandbreitengewinn steht vor dem Logarithmus, der SNR-Verlust darin. Er frisst nur einen Teil des Gewinns. Bei fester Leistung sättigt die Kapazität, wenn man die Bandbreite immer weiter erhöht.

*Gültigkeitsgrenzen:* Das Ergebnis ist ein theoretisches Maximum, das in der Praxis nicht erreicht wird.
➕ Die Formel gilt nur für AWGN, also ohne Schwund und ohne Interferenz, mit idealer Codierung. Fall B setzt voraus, dass Rauschen dominiert (nicht interferenzbegrenzt). Fall A setzt in der Praxis voraus, dass auch die Sendeleistung verdoppelt wird.

**F5: Präsenzfrage: Welche Beobachtung unterscheidet zu wenig Signal von einer ungünstigen Kanalstruktur?**
→ Antwort als Fragen: Freiraum oder Echos? Andere Zelle bzw. Störung (SINR)? Wie groß ist die Bandbreite? Wie schnell bewegt sich der Roboter? Wie ist er relativ zur Antenne gedreht?
➕ Als Beobachtungen formuliert:
- **Empfangspegel niedrig**, SNR gleichmäßig schlecht über das ganze Band, besser beim Annähern: **zu wenig Signal** (Abstand, Ecke, Antenne weggedreht).
- **Pegel ok, aber SINR schlecht**: **Interferenz** durch eine fremde Zelle.
- **Pegel im Mittel ok, aber tiefe Einbrüche über der Frequenz**: **Echos**, frequenzselektiv (Signalbandbreite > B_c).
- **Pegel schwankt schnell in der Zeit**, stärker bei mehr Tempo bzw. höherer Frequenz: **Bewegung, Doppler**.
➕ Kernaussage: Zu wenig Signal erkennt man am mittleren Pegel. Eine ungünstige Kanalstruktur erkennt man daran, dass der Pegel eigentlich reicht, aber das SINR schlecht ist oder die Qualität über Frequenz und Zeit stark schwankt.

---

**Formelkarten (Kurzform)**

- **Shannon-Kapazität** `C = B · log₂(1 + SNR)`
  - Wann: Obergrenze der Datenrate, Vergleich von Bandbreite und SNR.
  - Einheiten: B in Hz, SNR linear (10^(dB/10)), C in bit/s. C/B ist die spektrale Effizienz in bit/s/Hz.
  - Falle: SNR in dB eingesetzt. log₁₀ statt log₂ (log₂ x = log₁₀ x / 0,301). Prozent: Faktor 1,49 bedeutet +49 %, nicht 49 %.
  - Faustregel: Bei hohem SNR bringen +3 dB etwa +1 bit/s/Hz. B wirkt linear, das SNR logarithmisch.
  - Grenze: AWGN, ideale Codierung. Keine LTE- oder NR-Nutzdatenrate, real gehen etwa ¼ bis ⅓ für Overhead weg.

- **Bandbreite verdoppeln**
  - SNR fest: Faktor 2. Leistung fest: Das SNR halbiert sich, der Zuwachs ist kleiner (bei 10 dB etwa +49 %).
