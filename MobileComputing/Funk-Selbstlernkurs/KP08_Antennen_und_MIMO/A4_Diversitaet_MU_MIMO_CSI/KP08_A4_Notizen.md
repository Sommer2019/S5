### Abschnitt 4 – Folien 199–205: Diversität, MU-MIMO und Kanalrückmeldung

**F1 (Quiz): Beide Antennen haben 6 dB SNR. SNR nach MRC?** → **≈ 9 dB ✅**
MRC addiert **lineare** SNRs: 6 dB ≈ 4, also 4 + 4 = 8 → 10·lg 8 ≈ 9 dB (doppelte Leistung = +3 dB).
Fallen: 12 dB (dB-Werte addiert) · 6 dB (eine Antenne) · 7,5 dB (geraten).

**F2 (Quiz): Was meldet der Rank Indicator (RI)?** → **Die empfohlene Zahl der Layer ✅** (≈ wie viele starke σ es gibt)
Fallen: Empfangspegel (hoher Pegel ≠ hoher Rang) · Modulationsordnung (die wählt der Mast über CQI → MCS) · Codebuch-Index (das ist der PMI).

**F3 (Quiz): Wann bekommen Roboter und Kamera per MU-MIMO dieselben Ressourcenblöcke?** → **Wenn sie räumlich trennbar sind und gute Kanalinformation vorliegt ✅**
Fallen: „beide hoher Pegel“ (Pegel trennt nichts) · „dieselbe Richtung“ (dann haben sie denselben Fingerabdruck und stören sich, wie bei Rang 1) · „immer“ (ohne Trennbarkeit gibt es Interferenz).

**Aufgabe: Vier Antennen, nur ein Layer**
Ein UE meldet hohen Empfangspegel, aber dauerhaft Rang 1. Warum? Welche Messungen unterscheiden Kanal- und Systemursachen?

*Modellwahl:* MIMO-Kanal y = H·x + n mit Rangbegrenzung L ≤ rank(H) ≤ min(N_t, N_r); Bewertung über Singulärwerte (A3) und den CSI-Kreislauf (Messung → Bericht → Scheduling).

1. **Beobachtung zerlegen:** Pegel und Rang sind nicht dasselbe ✅. Hoher Pegel heißt, das Signal kommt mit genug Leistung an. Der Rang betrifft mehrere Datenströme und braucht zusätzlich räumliche Trennbarkeit.
   ➕ Bild aus A3: Der Pegel ist die **Größe** der Ellipse (v. a. σ₁), der Rang hängt davon ab, wie **rund** sie ist (σ₂ im Vergleich zu σ₁). Groß, aber flach heißt hoher Pegel und Rang 1.

2. **Physikalische Ursachen:**
   - **A. Pfade korreliert:** Die Fingerabdrücke (Spalten von H) sind zu ähnlich, die Ströme lassen sich nicht entmischen ✅. Ungünstiger Antennenabstand am Roboter ✅.
     ✏️ *Korrektur: Zu ähnlich heißt **korreliert**, nicht „orthogonal“. Orthogonal wäre der Idealfall perfekter Trennbarkeit. Zu dichte Antennen kosten hier vor allem **Trennbarkeit** (Spalten fast parallel, Rang sinkt), nicht nur Diversität.*
   - **B. Zweite Richtung zu schwach:** Die Aufteilung lohnt sich nicht (σ₂ ≪ σ₁), obwohl die Gesamtleistung hoch ist ✅.
   - ➕ **C. Interferenz:** Hoher Pegel ≠ hohes SINR. Nachbarzellen stören, das SINR ist niedrig, also RI = 1.
     ✏️ *„SNR-Grenzen nicht erfüllt“ gehört zur Physik bzw. zum Funkumfeld, nicht zur Konfiguration.*

3. **Systemische Ursachen:**
   - **E. Konfiguration:** Mehrere Layer sind im Netz abgestellt ✅.
   - **F. Scheduler:** Er gibt keinen zweiten Layer, z. B. weil die Zelle voll ist ✅.
   - ✏️ *Ergänzung:* **D. Gerätefähigkeit:** Das UE kann nur 1 Layer (z. B. nur eine Empfangskette, einfaches Funkmodul).

4. **Zu jeder Ursache eine unterscheidende Messung:**

| Ursache | Messung / Prüfung |
|---|---|
| A. Pfade korreliert | **Korrelation der Empfangsantennen** aus der Kanalschätzung; **an anderen Orten messen** (Rang steigt hinter Regalen, fällt bei freier Sicht → Umgebung) ✏️ *Nicht „RI“: RI = 1 ist das Symptom und bei allen Ursachen gleich* |
| B. σ₂ zu schwach | Kanalschätzung ✅ ➕ konkret **σ₂ im Vergleich zu σ₁** (Verhältnis) |
| C. Interferenz | SINR ✅ ➕ konkret **SINR/CQI im Vergleich zum RSRP**: Pegel hoch, SINR niedrig → Störer; Gegenprobe zu ruhiger Zeit |
| D. Gerät | Herstellerbeschreibung ✅ ➕ direkter: **Fähigkeitsmeldung des UE ans Netz** (UE Capability) |
| E. Konfiguration | ✏️ *Nicht „Netzkonfiguration des Roboters“, sondern die **Konfiguration im Netz bzw. am gNB** für dieses UE: max. Layer, Antennenports, CSI-Einstellungen* |
| F. Scheduler | Scheduler-Protokoll ✅ ➕ konkret: **gemeldetes RI im Vergleich zu den zugeteilten Layern**, dazu die Zellenlast |

   ➕ **Entscheidungsweg:**
   1. UE meldet RI = 2, bekommt aber 1 Layer → **System** (E/F).
   2. UE meldet selbst RI = 1 → erst **D** (Fähigkeit), dann **C** (SINR im Vergleich zum Pegel), dann **A/B** (Korrelation, σ₂/σ₁, andere Orte).

5. **Grenze / wann Rang 1 richtig ist:** ➕ Bei schwachem σ₂ oder niedrigem SNR ist ein gebündelter Strom die bessere Wahl (A3: bei 0 dB bringen 2 Ströme kaum etwas, mit schwachem σ₂ sogar weniger). Dann ist Rang 1 die **richtige** Entscheidung, kein Fehler. Kernsatz: **Hoher Pegel ≠ hoher Rang.**

#### Formel- und Begriffskarten A4 (Kurzform)

| Formel / Begriff | Wann | Einheiten / Größen | Falle |
|---|---|---|---|
| MRC: z = hᴴ·y, SNR_MRC = Σ SNRᵢ | dieselbe Info über mehrere Antennen, Robustheit | SNR **linear** addieren; h geschätzt | dB addieren (6 + 6 ≠ 12 dB, sondern ≈ 9 dB); braucht unabhängige Pfade (≳ λ/2 in der Halle); kein zusätzlicher Strom |
| Diversität vs. Multiplexing | Robustheit oder mehr Rate? | hängt von Rang, σ, SNR ab | gleiche Antennen, unterschiedliche Ziele |
| CSI: RI / PMI / CQI | Woher kennt der Mast den Kanal? | RI = Layerzahl (≈ starke σ); PMI = Präcoder aus Codebuch (Strahlrichtung); CQI → MCS (KP5) | nur Empfehlungen; veraltet bei Bewegung; Codebuch grob gestuft |
| MU-MIMO | mehrere UEs auf denselben Ressourcen | braucht räumliche Trennbarkeit, gute CSI, Hardware | gleiche Richtung → Interferenz; ergänzt OFDMA um die Raumdimension |

Kreislauf: **Referenzsignal → UE misst → CSI-Bericht (RI, PMI, CQI) → Scheduler wählt Layer, Präcoder, MCS → Datensendung**, läuft ständig neu.
