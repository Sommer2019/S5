### Abschnitt 2 – Folien 130–136: IFFT/FFT und Vierpunkt-Beispiel

**F1 (Quiz): Die Basisstation hat 1024 QAM-Symbole für 1024 Unterträger. Was liefert die IFFT im Sender?**
→ ✅ 1024 Zeitsamples, von denen jedes eine Mischung aller 1024 Träger ist.
- Falle „pro Träger ein eigenes Zeitsignal, nacheinander gesendet“: Die Träger laufen gleichzeitig, jedes Sample ist eine Summe aller Zeiger.
- Falle „Frequenzwerte aus empfangenen Samples“: Das macht die FFT im Empfänger.
- Falle „Sample n enthält das Symbol von Träger n“: Es gibt keine solche Zuordnung, jedes Symbol ist über den ganzen Block verteilt.

**F2 (Quiz): Die IFFT rechnet mit 1/N (N = 4), der Empfänger teilt nach der FFT noch einmal durch N. Was passiert bei 16-QAM?**
→ ✅ Alle Symbole sind um den Faktor 4 zu klein. Die Punkte rutschen nach innen, die Entscheidung mit festen Schwellen (0, ±2/√10) wird falsch.
- Falle „kürzt sich immer heraus“: Die Normierung darf in dieser Konvention nur einmal vorkommen.
- Falle „90° gedreht“: Ein reeller Faktor ändert nur den Betrag, nicht den Winkel.
- Falle „gespiegelte Träger“: Das passiert bei einem falschen Vorzeichen im Exponenten, nicht bei falscher Normierung.

**Zwischenfrage: Wie rechne ich e^(−j2π·k·n/4) aus?**
→ ➕ e^(−j2π·k·n/4) = (−j)^(k·n): Jede Einheit von k·n ist eine Vierteldrehung **im Uhrzeigersinn** (−90°). Es zählt nur der Rest von k·n geteilt durch 4:

| Rest von k·n / 4 | 0 | 1 | 2 | 3 |
|---|---|---|---|---|
| FFT-Drehfaktor e^(−j2π·kn/4) | 1 | −j | −1 | +j |
| IFFT-Drehfaktor e^(+j2π·kn/4) | 1 | +j | −1 | −j |

Beim Multiplizieren gilt j² = −1, Beispiel: (−j)·(2+3j) = −2j − 3j² = 3 − 2j.

**F3 (Aufgabe, Folien 133–136): Gegeben x = [0, (1+j)/2, 0, (1−j)/2]. a) Vorwärts-DFT ohne Vorfaktor: Welche vier X[k]? b) Warum bedeuten die Nullsamples keinen Symbolverlust?**

*Modellwahl:* ➕ DFT **ohne** Vorfaktor und mit **minus** im Exponenten, weil der Sender die IFFT **mit** 1/N und **plus** gerechnet hat. Nur dann ergibt Hin- und Rücktransformation die Identität.

*Rechenweg:*
1. X[k] = Σₙ x[n] · e^(−j2πkn/4), N = 4
2. x[0] = x[2] = 0, x[1] = (1+j)/2, x[3] = (1−j)/2. Die Nullsamples fallen aus der Summe heraus.
3. X[0] = (1+j)/2 · 1 + (1−j)/2 · 1 = 2/2 = **1**
4. X[1] = (1+j)/2 · (−j) + (1−j)/2 · (+j) = (1−j)/2 + (1+j)/2 = 2/2 = **1**
5. X[2] = (1+j)/2 · (−1) + (1−j)/2 · (−1) = −(1+j)/2 − (1−j)/2 = −2/2 = **−1**
6. X[3] = (1+j)/2 · (+j) + (1−j)/2 · (−j) = (−1+j)/2 + (−1−j)/2 = −2/2 = **−1**
   ✏️ *Korrektur: Das zweite Produkt ist (−1−j)/2 und wird **addiert**. Geschrieben war „− (−1−j)/2“, das ergäbe j statt −1.*

→ **X = [1, 1, −1, −1]** = Lehrbelegung. Vorzeichen und Normierung passen zusammen.

b) Ein Nullsample bedeutet keinen Informationsverlust: Dort summieren sich alle Zeiger zu 0.
➕ Jedes Trägersymbol ist über **alle** Samples des Blocks verteilt, kein Sample gehört zu nur einem Träger. Ein Nullsample ist nur eine Auslöschung in der zeitlichen Summe. Dass alle vier X[k] zurückkommen, belegt, dass kein Frequenzkoeffizient verloren ging.

*Gültigkeitsgrenzen:* ➕ Die exakte Rückgewinnung gilt nur ohne Kanal und Rauschen, bei exakt ausgerichtetem FFT-Fenster und ohne Frequenzversatz. Im echten Empfänger kommt Y[k] = H[k]·X[k] + W[k] heraus (A4).

---

**Formelkarten A2 (Kurzform)**

| Formel | Wann | Einheiten | Falle |
|---|---|---|---|
| x[n] = (1/N)·Σₖ X[k]·e^(+j2πkn/N) (IDFT/IFFT) | Sender: QAM-Symbole → Zeitblock; Samples von Hand prüfen | X[k] komplex, ohne Einheit; k, n = 0 … N−1 | **Plus** im Exponenten; 1/N steht (in dieser Konvention) hier |
| X[k] = Σₙ x[n]·e^(−j2πkn/N) (DFT/FFT) | Empfänger: Samples → Trägersymbole; IFFT prüfen | wie oben | **Minus**, kein Vorfaktor; doppeltes 1/N → Symbole um Faktor N zu klein; falsches Vorzeichen → gespiegelte Träger |
| e^(∓j2πkn/4) = (∓j)^(kn) | Rechnen von Hand bei N = 4 | k·n ganzzahlig, nur der Rest /4 zählt | FFT: Uhrzeigersinn (−j); j² = −1; Abkürzung gilt nur für N = 4 |
| Aufwand FFT ≈ N·log₂N statt N² | Begründen, warum OFDM mit Tausenden Trägern machbar ist | Anzahl Operationen | N = 1024: ≈ 10⁴ statt ≈ 10⁶ |
