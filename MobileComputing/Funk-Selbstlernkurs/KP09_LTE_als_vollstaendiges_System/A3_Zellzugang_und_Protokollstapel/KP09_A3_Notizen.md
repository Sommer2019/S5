### Abschnitt 3 – Folien 213–217: Zellzugang und Protokollstapel

**Quiz (Antippen)**

**F1: Reihenfolge des Zellzugangs?**
✅ Zellsuche → MIB/SIB → Random Access → RRC → NAS
- (Random Access zuerst – falsch: Ohne Takt und Frequenz kann der Roboter nicht sinnvoll senden, und ohne SIB weiß er nicht, wann und wo er rufen darf.)
- (NAS vor Random Access/RRC – falsch: NAS braucht eine bestehende Funkverbindung.)
- (Random Access vor MIB/SIB – falsch: Die Regeln für den Ruf stehen im SIB.)

**F2: Was fehlt dem Roboter vor dem Random Access, um normal im Uplink zu senden?**
✅ Die Zeitkorrektur (TA) und eine Uplink-Zuteilung.
- (IP-Adresse, PDCP-Verschlüsselung – falsch: Die kommen erst später mit NAS und sind nicht die Voraussetzung für den Funk-Uplink.)
- (MIB – falsch: Den hat er vorher schon gelesen.)

**F3: Wer zerlegt ein 1500-Byte-Paket passend zu einer Zuteilung von 200 Byte/ms?**
✅ RLC (Segmentierung mit Segmentnummern)
- (PDCP – falsch: komprimiert und verschlüsselt. MAC – falsch: packt fertige Stücke in Transportblöcke. PHY – falsch: codiert und moduliert.)

**F4: Ein Transportblock kommt mit falscher CRC an. Wer repariert zuerst?**
✅ HARQ in der MAC-Schicht, nach ≈ 8 ms (LTE FDD), mit Soft Combining
- (RLC-ARQ – falsch: erst, wenn HARQ aufgibt. TCP – falsch: erst, wenn auch RLC nicht wiederholt. PDCP – falsch: repariert keine Funkfehler.)

**Anwenden: Roboter wird 600 m von der Basisstation entfernt eingeschaltet**

**F5a: Warum erst zuhören? Was weiß er nach jedem Schritt?**
→ Er weiß nichts und würde beim einfachen Senden andere stören.
- Zellsuche: Takt, Frequenz, Zellkennung.
- MIB/SIB: Bandbreite (MIB) und Zugangsregeln (SIB). ➕ Der SIB sagt auch, *wann und wo* er rufen darf.
- Random Access: TA ✏️ *Korrektur: TA ist keine Verzögerung, sondern ein **Vorlauf**. Der Roboter sendet um TA früher.* ➕ Dazu kommt die **erste Uplink-Zuteilung**.

**F5b: Zeitkorrektur und Vergleich mit dem CP**
- **Modell:** TA = 2d/c (Rundlauf hin und zurück) ✏️ *Ergänzt: Modellwahl fehlte.*
- TA = 2 · 600 m / (3·10⁸ m/s) = **4 µs** ✏️ *Korrektur: Gerechnet war 600/(3·10⁸) = 2 µs. Der Faktor 2 aus der Formel fehlte.*
- **Vergleich** ✏️ *Korrektur: Nicht den Wert eines Roboters mit dem CP vergleichen („4,7 − 2 = 2,7 µs passt“), sondern den Abstand der Ankünfte.*
  - Naher Roboter ≈ 0 µs, Roboter in 600 m ohne TA 4 µs → Abstand 4 µs bei CP ≈ 4,7 µs.
  - Für Echos bleiben nur ≈ 0,7 µs (≈ 210 m Umweg). Das wäre ohne TA sehr knapp, bei 3 km unmöglich.
- **Ohne TA:** Die Signale kommen zu spät an und laufen aus dem CP → ISI. ➕ Außerdem liegen die FFT-Fenster der Roboter verschoben, die Orthogonalität *zwischen den Robotern* geht verloren, und ein Roboter stört die RB der anderen.
- **Grenze:** d ist der direkte Weg, Echos kommen zusätzlich dazu. Fährt der Roboter, muss TA laufend nachgeführt werden.

**F5c: Warum zwei Wiederholungsebenen, und was kosten sie?**
→ HARQ ist schnell und fordert in < 10 ms nach, das fällt kaum auf. Scheitert es, greift ARQ eine Ebene höher. Das dauert länger und ist merklich.
✏️ *Korrektur: HARQ sendet einen ganzen Transportblock neu (≈ 8 ms) und nutzt Soft Combining (KP5). ARQ (RLC) fordert die fehlenden RLC-Segmente an, nicht „einen großen Block“.*
➕ ARQ fängt ab, was HARQ nicht schafft:
- HARQ gibt nach der Höchstzahl von Versuchen auf (tiefer Schwundeinbruch).
- Ein NACK wird fälschlich als ACK gelesen (1 Bit, kaum geschützt). Dann merkt nur RLC die Lücke.

➕ **Kosten** (fehlten):

| | HARQ (MAC) | ARQ (RLC) |
|---|---|---|
| Rückkanal | ACK/NACK für jeden Transportblock | Statusberichte |
| Speicher | Soft-Puffer beim Empfänger, Sendepuffer | Sendepuffer bis zur Bestätigung |
| Zeit | ≈ 8 ms pro Versuch | einige 10 ms; nachfolgende Pakete warten (Umsortieren → Jitter) |
| Ressourcen | Wiederholung belegt RB | ebenso |

---

**Karten (Kurzform)**

| Formel / Ablauf | Wann | Einheiten | Falle |
|---|---|---|---|
| Sync → MIB/SIB → Random Access → RRC → NAS | Zellzugang | – | RRC = Funk (eNodeB), NAS = Kern (MME); Random Access ≠ Anmeldung |
| TA = 2d/c | Uplink-Vorlauf | d in m, c = 3·10⁸ m/s → s → µs | Die 2 beim Einsetzen mitnehmen; Abstand der Ankünfte + Echos ≤ CP |
| Zusatzverzögerung ≈ (E[N] − 1) · T_HARQ, E[N] = 1/(1−p) | Was eine BLER an Verzögerung kostet | p ohne Einheit, T_HARQ ≈ 8 ms | Mittelwert ≠ Obergrenze; nur bei unabhängigen Fehlern |

- **Protokollstapel:** PDCP (Kopf klein, verschlüsselt, Sequenznummer) → RLC (zerteilt, ARQ) → MAC (Multiplex, HARQ) → PHY (Codierung, QAM, RE).
- **Zeitskalen:** HARQ ≈ 8 ms, RLC-ARQ ≈ einige 10 ms, TCP ≥ ≈ 200 ms. UDP-Video wird gar nicht wiederholt.
- **Grenze:** typische Größenordnungen für LTE FDD; RLC- und TCP-Zeiten hängen von der Konfiguration ab.
