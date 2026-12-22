### Abschnitt 1 – Folien 1–9: Systembild – Paketweg, fünf Ebenen, Generationen

**F1: Das Handy zeigt „5G“ an. Warum heißt das nicht automatisch, dass man das komplette 5G-System nutzt?**
→ ✅ 5G besteht aus zwei Teilen: der Funktechnik **NR (New Radio)** und dem Kernnetz **5G Core**. Die beiden müssen nicht gleichzeitig aufgebaut werden. Das Symbol bezieht sich nur auf die Funkstrecke.
- ➕ NR mit altem LTE-Kernnetz = **NSA (Non-Standalone)**; NR mit 5G Core = **SA (Standalone)** (Kapitel 11).

**F2: Was ist das UE, was das RAN? Ist HF ein Teil davon?**
→ ✅ **UE (User Equipment):** das Endgerät, z. B. Handy, Kamera, Roboter. **RAN (Radio Access Network):** alles zwischen Endgerät und Kernnetz, also Antennen, Basisstation und ihre Funktechnik. Das RAN verteilt auch die Funkressourcen.
- ➕ **HF** ist kein Ort im Netz, sondern eine **Technikebene**. Es gibt sie auf **beiden** Seiten der Funkstrecke, im UE und im RAN.

**F3: Ein Roboter reagiert zu spät, obwohl sein Funksignal sehr stark ist. Wo kann die Verzögerung trotzdem entstehen?**
→ ✅
- **Transport:** Die Glasfaser zwischen Antenne und Kernnetz ist überlastet.
- **Core ↔ Datennetz:** Die Verbindung vom Kernnetz zum Server/Internet ist der Engpass.
- **RAN überlastet:** Viele Geräte konkurrieren um die Ressourcen, der Roboter wartet auf einen Slot.
- ➕ **Signalstärke ≠ zugeteilte Ressourcen** („laut sein heißt nicht dran sein“).
- ➕ Auch der **Server/die Anwendung** kann langsam sein, dann ist das Netz unschuldig.

**F4: Welche Anforderung ist für Kamera und Roboter am wichtigsten?**
→ ✅ **Kamera:** **Datenrate**; ein fehlendes Bild oder 1 s Verzögerung ist verkraftbar. **Roboter:** **Verlusttoleranz** (kein Befehl darf verloren gehen) und **Frist**; die Datenmenge ist gering.
- ➕ Frist und Verlust hängen zusammen: Ein zu später Befehl ist so schlimm wie ein verlorener. Wiederholen kostet Zeit → **Zielkonflikt** Zuverlässigkeit vs. Schnelligkeit (Kapitel 5).

**F5: Welche Informationen braucht man, bevor man eine Funktechnik auswählt? (Präsenzfrage)**
→ ✅ Anzahl der Geräte je Art · Größe des Campus, drinnen/draußen · was schon installiert ist · Budget · Netz- und Stromanschlüsse.
- ➕ Anforderungen je Geräteart **als Zahlen** (z. B. 8 Mbit/s pro Kamera, Frist für Roboterbefehle).
- ➕ **Welche Frequenzen dürfen genutzt werden?** Funk ist gesetzlich geregelt; für Campusnetze gibt es in Deutschland eigens zugeteilte Bereiche.

**F6: „5G ist einfach 4G, nur schneller.“ Was entgegnest du?**
→ ✅ 5G kann schneller sein, vor allem ändert sich aber die Architektur (NR + 5G Core), und 5G ist flexibler.
- ➕ Jede Generation ändert vor allem die **Ressourcenorganisation**: GSM (Zeit + Frequenz) → UMTS (Code) → LTE (OFDMA-Raster) → 5G (flexibles Raster: große Kästchen für Kameras, kleine schnelle für Roboter) → 6G (IMT-2030, in Arbeit).

**Zwischenfrage: Wie hängen Paketweg (Folie 6) und fünf Ebenen (Folie 7) zusammen?**
→ Orte (Spalten) × Ebenen (Zeilen). Jede Störung sitzt in einem Kästchen; erst das Kästchen finden, dann reparieren. Gilt für Uplink (Gerät → Netz) und Downlink (Netz → Gerät); die Reaktionszeit des Roboters ist Hinweg + Rückweg (später RTT).

| Störfall | Ort | Ebene |
|---|---|---|
| Roboter hinter Wand, Signal zu schwach | Endgerät + Antenne | HF und Kanal |
| 30 Kameras senden, Paket wartet auf Slot | Antenne | RAN-Protokolle |
| Glasfaser überlastet | Transport | IP / Transport |
| Server zu langsam | Server | Anwendung |

Lehr-Zeitbudget (Normalfall): 0,5 ms Funk + 2 ms Warten + 1,5 ms RAN-Verarbeitung + 8 ms Leitung + 8 ms Server = **20 ms**. Der Funk ist der kleinste Anteil.

#### Formelkarten (Kurzform)
Kapitel-Einstieg ohne Formeln. Merksätze der Folien:

| Merksatz | Was er heißt |
|---|---|
| UE → RAN → Transport → Core → Datennetz | Paketweg, in beide Richtungen; Ende-zu-Ende zählt der ganze Weg |
| Anforderung ≠ Funkparameter ≠ beobachtete Dienstgüte | Was der Dienst will, was man einstellt und was passiert, sind drei verschiedene Dinge |
| Eine Generation ist mehr als eine höhere Spitzenrate | Generationen ändern Ressourcenorganisation und Architektur |
