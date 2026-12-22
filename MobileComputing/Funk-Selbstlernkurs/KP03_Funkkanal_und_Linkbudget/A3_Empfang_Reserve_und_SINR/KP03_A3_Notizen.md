### Abschnitt 3 – Folien 57–61: Empfang, Reserve und SINR

**F1: Interferenz −90 dBm und Rauschen −90 dBm – wie groß sind beide zusammen?**
→ ✅ **−87 dBm**. Leistungen werden in mW addiert, doppelte Leistung ergibt +3 dB.
Warum die Fallen falsch sind: „−180 dBm“: dBm-Werte addiert, das ist Unsinn, denn zwei Störungen sind nie leiser als eine. „−90 dBm“: Die zweite Quelle wird ignoriert. „−45 dBm“: Den dBm-Wert zu halbieren ergibt keinen Sinn.

**F2: Zwischen zwei Zellen gilt SNR = 25 dB und SINR = 0 dB. Beide Stationen werden um 10 dB lauter. Was passiert?**
→ ✅ Das SNR steigt um etwa 10 dB, das SINR bleibt fast gleich. Das System ist interferenzbegrenzt, denn Nutzsignal und Interferenz steigen gleich stark, und das Rauschen spielt im Nenner kaum eine Rolle.
Warum die Fallen falsch sind: „Beide +10 dB“: Das gälte nur, wenn der Nenner des SINR vom Rauschen bestimmt wäre. „SINR +10, SNR gleich“: Es ist genau umgekehrt. „Beide gleich“: Das Rauschen ändert sich nicht, also muss das SNR steigen.

**F3: „Der Roboter empfängt −60 dBm, weit über dem Rauschen, also ist die Verbindung gut.“ Stimmt das?**
→ ✅ Nein. Kommt eine ähnlich starke Interferenz an, ist das SINR trotzdem schlecht (etwa 0 dB). Ein starker Empfangspegel garantiert kein gutes SINR.
Warum die Fallen falsch sind: „Nur bei großer Rauschzahl“: Bei −60 dBm spielt die Rauschzahl praktisch keine Rolle. „SINR ≥ SNR“: Es ist umgekehrt, SINR ≤ SNR.

**F4: Rechenaufgabe „Empfang und Reserve“**
Gegeben: P_t = 30 dBm, G_t = 8 dBi, G_r = 0 dBi, L_Pfad = 110 dB, L_weitere = 3 dB, B = 20 MHz, NF = 5 dB, SNR_gef = 10 dB, −174 dBm/Hz.

*Modellwahl:* Leistungsbilanz in dB mit vorgegebenem Pfadverlust, thermisches Rauschen bei etwa 290 K plus Rauschmaß, keine Interferenz und keine Störer.
✏️ *Korrektur: nicht „Freiraum“. Der Pfadverlust ist vorgegeben, das Ausbreitungsmodell dahinter ist offen. 110 dB bei 3,5 GHz im Freiraum wären etwa 2,2 km, es könnte aber auch eine kürzere Strecke mit Hindernissen sein.*

*Rechenweg:*
- P_r = 30 dBm + 8 dBi + 0 dBi − 110 dB − 3 dB = **−75 dBm**
- N_th = −174 dBm/Hz + 10·log₁₀(20·10⁶ Hz / 1 Hz) = −174 + 73,01 = **−100,99 dBm**
- N = −100,99 dBm + 5 dB = **−95,99 dBm** ✏️ *Korrektur: Im Zwischenschritt stand „−100,99 dB“, richtig ist dBm.*
- P_min = N + 10 dB = **−85,99 dBm**
- Reserve M = P_r − P_min = −75 − (−85,99) = **10,99 dB ≈ 11 dB**
- Probe: SNR = P_r − N = −75 − (−95,99) = 20,99 dB, und 20,99 dB − 10 dB = 10,99 dB = M ✓
➕ Zum Runden: Die Eingaben sind ganze dB-Werte. Sinnvoll ist deshalb **Reserve ≈ 11 dB**, mehr Nachkommastellen täuschen Genauigkeit vor.

*Gültigkeitsgrenzen:* Die Reserve gilt nur unter den angenommenen Verlusten (vorgegebener Pfadverlust), thermischem Rauschen bei etwa 290 K und ohne Interferenz; Schwundeinbrüche, Körper, Wände oder fremde Zellen verkleinern sie direkt.

**F5 (Zusatz): Interferenz genau so stark wie N kommt hinzu. Wie ändert sich die Reserve?**
Interferenz = N heißt I + N = N + 3 dB (Leistungen in mW addiert) → P_min = −82,99 dBm → Reserve ≈ 11 − 3 = **8 dB**.

---

**Formelkarten (Kurzform)**

- **SINR** `SINR = P_S / (P_I + P_N)`
  - Wann: sobald fremde Sender auf derselben Frequenz im Spiel sind. Ohne Interferenz gilt SINR = SNR.
  - Einheiten: Leistungen im Nenner **in mW addieren**, das Ergebnis in dB als 10·log₁₀(…).
  - Falle: dBm-Werte addieren. Faustregel: Gleich starke Leistungen ergeben +3 dB, und ist eine mehr als 10 dB stärker, kann man die andere vernachlässigen. Es gilt immer SINR ≤ SNR.
  - Grenze: Interferenz wird wie Rauschen behandelt und als konstant angenommen. In der Realität schwankt sie mit Last und Schwund.
  - Merksatz: Ist das System rauschbegrenzt, hilft mehr Leistung. Ist es interferenzbegrenzt, hilft nur Koordination (Frequenz, Zeit, Antennenausrichtung).

- **Linkbudget-Rechenweg (Prüfungsschema)**
  - P_r = P_t + G_t + G_r − L → N_th = −174 + 10·log₁₀(B/1 Hz) → N = N_th + NF → P_min = N + SNR_gef → M = P_r − P_min → Probe: (P_r − N) − SNR_gef = M
  - Einheiten: Pegel in dBm, Gewinne in dBi, Verluste und Verhältnisse in dB, B in Hz.
  - Falle: B in MHz eingesetzt, dB mit dBm verwechselt, die Probe vergessen, zu viele Nachkommastellen.
