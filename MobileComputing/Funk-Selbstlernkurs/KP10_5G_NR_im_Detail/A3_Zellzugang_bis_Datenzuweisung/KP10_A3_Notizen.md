### Abschnitt 3 – Folien 236–242: Vom Einschalten bis zur Datenzuweisung

**F1 (Quiz): Warum sendet die Basisstation mehrere SSB nacheinander in verschiedene Richtungen?**
✅ Ein noch nicht verbundenes Gerät ist unbekannt. Die Basisstation kann nicht gezielt strahlen, also schwenkt sie die Strahlen wie ein Leuchtturm, und das Gerät wählt den stärksten. Der SSB-Index ist dann der Strahl des Geräts.
- Falle „andere Zelle je SSB“: Alle SSB des Schwenks gehören zur selben Zelle.
- Falle „mehr Layer, mehr Rate“: SSB tragen keine Nutzdaten.
- Falle „FR-Wechsel“: Das hat damit nichts zu tun.

**F2 (Quiz): Zwei Roboter wählen dieselbe Präambel – wo wird das aufgelöst?**
✅ Bei Msg4. Die Basisstation wiederholt die Identität, die sie bei Msg3 verstanden hat.
- Falle „Msg1“: Gleiche Präambeln sind nicht unterscheidbar.
- Falle „Msg2 mit eigener Zuteilung je Roboter“: Beide lesen dieselbe RAR.
- Falle „fest vergeben“: Beim contention-based Zugriff wählen die Geräte die Präambel zufällig.

**F3 (Quiz): 26 GHz, Phase driftet von Symbol zu Symbol – welches Referenzsignal hilft?**
✅ PT-RS. Es sitzt in vielen Symbolen auf wenigen Trägern und führt die Phase nach.
- Falle „nur DM-RS“: Das DM-RS ist in der Zeit zu dünn.
- Falle „CSI-RS“: Es dient Messung und Rückmeldung, nicht der Demodulation.
- Falle „SSB“: Der SSB dient zum Finden der Zelle.

**F4 (Anwenden, Teil 1): Roboter R7 geht ans Netz – Ablauf mit Richtung und Wissensstand**

| Nr. | Signal / Kanal | Richtung | Was weiß R7 bzw. die Basisstation danach? |
|---|---|---|---|
| 1 | PSS / SSS | ↓ | R7: Zeitlage und Zellkennung, Frequenzlage des SSB. ✏️ *Korrektur: Die Kanalbandbreite kennt R7 noch nicht. Sie kommt später aus der Systeminformation.* |
| 2 | PBCH | ↓ | R7: grundlegende Systeminformation (z. B. Rahmennummer, wo die weitere Systeminformation liegt). Daraus kennt er später auch die Zugangs-(RACH-)Konfiguration. |
| 3 | SSB-Messung und -Auswahl | ↓ gemessen, Auswahl lokal | R7: Index des stärksten SSB, also seinen Strahl. ➕ Es wird nichts gesendet. Die Basisstation kennt den Strahl noch **nicht**. |
| 4 | Msg1 Präambel | ↑ | Basisstation: Ein noch unbekanntes UE will Kontakt aufnehmen. ✏️ *Ergänzt (fehlte):* Über die an den SSB gekoppelte Zugangsgelegenheit kennt sie seinen **Strahl**, und sie misst die **Laufzeit** (→ Timing Advance). |
| 5 | Msg2 RAR | ↓ | R7: erste Uplink-Zuteilung für Msg3. ✏️ *Ergänzt (fehlte):* außerdem **Timing Advance** (Vorlauf 2d/c) und eine **vorläufige Kennung**. |
| 6 | Msg3 | ↑ | Basisstation: kennt die Identität von R7. ➕ R7 sendet schon mit TA. Bei einer Konkurrenz versteht die Basisstation eventuell nur eines der Geräte. |
| 7 | Msg4 | ↓ | R7: findet seine eigene Identität wieder, also **Konkurrenzauflösung**: gewonnen, Verbindung geklärt. |
| 8 | PDCCH / DCI im CORESET | ↓ | ✏️ *Korrektur (Definition statt Wissensstand):* Das CORESET ist vorher konfiguriert. R7 weiß jetzt aus der an ihn adressierten DCI, **welche Ressourcen** (RB, Symbole) er bekommt und **wie** er empfangen oder senden soll (Modulation/Code-Rate, HARQ-Angaben). |
| 9 | PDSCH ↓ / PUSCH ↑ | ↓ / ↑ | ✏️ *Korrektur (Definition statt Ergebnis):* Nutzdaten fließen auf den zugewiesenen Ressourcen. Das DM-RS darin dient zur Kanalschätzung für genau diese Übertragung. Danach folgt ACK/NACK (HARQ). |

**F5 (Anwenden, Teil 2): R8 wählt dieselbe Präambel wie R7**
1. **Warum merkt die Basisstation es bei Msg1 nicht?** Beide senden dasselbe Signal in derselben Gelegenheit, die Basisstation kann sie nicht unterscheiden. ➕ Sie sieht *einen* Zugangswunsch, und Msg1 enthält noch keine Identität.
2. **Wo prallen sie zusammen?** Bei Msg3, weil dort beide ihre Identität senden. ✏️ *Ergänzt (fehlte), warum genau dort:* Beide halten dieselbe RAR (Msg2) für ihre eigene und senden deshalb auf **derselben Uplink-Ressource zur selben Zeit**. Der Timing Advance passt nur zu einem.
3. **Wo wird es aufgelöst?** Bei Msg4: Die Basisstation sagt, welche Identität sie verstanden hat, und R7 erkennt seine. ➕ R8 erkennt eine fremde Identität und weiß damit, dass er verloren hat.
4. **Was macht R8?** Er sendet eine neue Präambel und wiederholt den Ablauf, das kostet Zeit und Strom. ➕ Er startet erst nach einer **zufälligen Wartezeit (Backoff)**, damit es nicht wieder zur Kollision kommt. ➕ Weitere Kosten: Die Msg3-Ressource war doppelt belegt und damit verschwendet.

**F6 (Anwenden, Teil 3): Ein DM-RS-Symbol mehr, 12 → 11 Datensymbole**
→ **Modell:** Ratenbudget R ≈ N_RB · 12 · N_sym · Q_m · L · r · η / T_slot mit den Werten aus A2 (849 Mbit/s bei 12 Datensymbolen). ➕ Kürzer geht es so: Wenn sich sonst nichts ändert, ist R_neu = R_alt · 11/12. Die Annahme „sonst alles gleich“ ausdrücklich hinschreiben.
→ **Rechnung:** R₂ = (273 · 12 · 11 · 8 bit · 2 · 0,75 · 0,9) / (0,5·10⁻³ s) ≈ **778 Mbit/s**. Das Verhältnis ist 11/12 = 0,917, der Verlust also **8,3 % ≈ 71 Mbit/s**. ✏️ *Korrektur: nicht 0,9166 (11/12 = 0,9167 → 0,917), und 70,76 sinnvoll auf 71 Mbit/s runden.*
→ **Was bringt es?** DM-RS sind Piloten zur Kanalschätzung. Häufigere Piloten ergeben eine aktuellere Kanalschätzung.
✏️ *Ergänzt (fehlte), mit Zahl und Folge:*
- Bei 3,75 GHz ist λ = 8 cm. Bei 20 m/s ändert sich der Kanal etwa alle λ/(2v) = 2 ms deutlich.
- Mit einem DM-RS am Slotanfang veraltet die Schätzung zum Slotende hin. Ein zweites in der Mitte halbiert den Abstand.
- Die Folge ist weniger BLER oder eine höhere MCS. Der Goodput G ∝ (1 − BLER) kann **trotz −8 % Datensymbolen steigen**.

→ **Grenzen:**
- CRC und Wiederholungen sind nicht einbezogen ✅.
- ✏️ *Korrektur:* „Steuersymbole nicht einbezogen“ stimmt nicht. Sie stecken schon in „12 von 14“, sonst würde doppelt abgezogen.
- Bei schneller Kanaländerung braucht man mehr Piloten, sonst weniger ✅. ➕ Konkret: Ein Roboter mit 2 m/s hat λ/(2v) = 20 ms. Dort bringt das zusätzliche DM-RS nichts und kostet 8 % umsonst.
- ➕ Je nach Konfiguration liegen im DM-RS-Symbol auch Daten, der echte Verlust ist dann kleiner als 8,3 %.

---

**Formelkarten (Kurzform)**

| Formel | Wann | Einheiten | Falle |
|---|---|---|---|
| B_SSB = 240 · Δf_SSB (4 Symbole) | Passt der SSB in Kanal oder BWP? | Δf in kHz → MHz | 240 Träger = 20 RB; SSB-Δf ≠ Daten-Δf möglich |
| TA = 2d/c (mit Msg2) | Vorlauf für den Uplink | d in m, c = 3·10⁸ m/s → s | Faktor 2; Vorlauf, keine Verzögerung |
| R_neu ≈ R_alt · N_Daten,neu / N_Daten,alt | Was kostet mehr Steuerung oder Referenz? | Verhältnis ohne Einheit | Overhead nicht doppelt abziehen; Nutzen (BLER, Goodput) mitdenken |
