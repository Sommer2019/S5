### Abschnitt 1 – Folien 73–78: Das I/Q-Prinzip

**F1: Der Empfänger mischt mit einem Cosinus, der um 30° gegenüber dem Sendeträger verschoben ist. Was passiert mit dem empfangenen Punkt?**
→ ✅ Er wird um 30° gedreht. I und Q vermischen sich, die Zeigerlänge bleibt gleich.
- Falle „wird nur kürzer“: Ein Phasenfehler dreht den Punkt, seine Länge ändert sich nicht.
- Falle „Tiefpass filtert die Phase heraus“: Der Tiefpass entfernt nur den Anteil bei 2f_c, der Phasenfehler bleibt.
- ➕ Ab 45° landet ein QPSK-Punkt im falschen Viertel. Deshalb ist eine kohärente Demodulation nötig, also phasen- und frequenzsynchron.

**F2: Wie viele Bits trägt ein 256-QAM-Symbol, und was bringt eine Verdopplung auf 512 Punkte?**
→ ✅ 8 Bit (2⁸ = 256), mit 512 Punkten 9 Bit.
- Falle „16 Bit“: Die Bits verdoppeln sich nicht, die Bitzahl wächst nur logarithmisch.
- Falle „128 Bit“: Das wäre M/2. Richtig ist log₂ M.

**F3: Ein Roboter sendet mit 15 Msym/s. a) Codierte Bitrate für QPSK und 16-QAM? b) Warum kommen die Videodaten nicht mit dieser Rate an?**
→ a) QPSK: R_coded = 15·10⁶ Sym/s · log₂(4) = 15·10⁶ · 2 = 30·10⁶ bit/s = **30 Mbit/s**
  16-QAM: R_coded = 15·10⁶ Sym/s · log₂(16) = 15·10⁶ · 4 = 60·10⁶ bit/s = **60 Mbit/s**
  ➕ Das sind codierte Bitraten, Schutzbits eingeschlossen. Nach R_s ≈ B entsprechen sie grob 15 MHz Bandbreite. 16-QAM verdoppelt die Rate bei gleicher Bandbreite.
→ b) R_coded zählt alle übertragenen Bits. Davon gehen ab:
  - ➕ die Redundanz des Fehlerschutzes (Code-Rate, z. B. ¾ → 45 statt 60 Mbit/s); das ist meist der größte Abzug,
  - der Overhead für Referenzsignale, Steuerung und CRC,
  - ➕ Wiederholungen bei fehlerhaften Paketen.
  Was tatsächlich ankommt, heißt **Goodput**. ➕ 16-QAM funktioniert außerdem nur bei ausreichendem SNR.

#### Formelkarten (Kurzform)
| Formel | Wann | Einheiten | Falle |
|---|---|---|---|
| s(t) = I·cos(2πf_c t) − Q·sin(2πf_c t) | Wie stecken zwei Zahlen in einer Schwingung? | I, Q ohne Einheit; f_c in Hz | I, Q sind Gewichte, keine Frequenzen; gilt, wenn sich I/Q langsam gegenüber dem Träger ändern |
| LP{2·s(t)·cos(2πf_c t)} = I (Q mit −2·sin) | Wie gewinnt der Empfänger I und Q zurück? | – | Phasenfehler dreht die Ebene, Frequenzfehler dreht sie immer weiter → Synchronisation nötig |
| m = log₂ M | Bits pro Symbol | bit/Symbol | doppelt so viele Punkte = nur +1 Bit |
| R_coded = R_s · log₂ M | Codierte Bitrate | R_s in Sym/s → bit/s | codiert ≠ Nutzdaten (Code-Rate, Overhead, Wiederholungen) |
| QPSK: s ∈ {(±1 ± j)/√2} | 4 Punkte, je 2 Bit | mittlere Energie 1 | ohne √2 wäre die Energie 2; Gray-Code: Nachbarn unterscheiden sich in 1 Bit |
