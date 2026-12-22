### Abschnitt 4 – Folien 216, 222–228: Dienstgüte, Handover, CA/DC und Diagnose „gutes RSRP, schlechte Rate“

**Quiz (Antippen)**

**F1: Versorger −95 dBm, Nachbar seit 1 s −93 dBm, Hyst 3 dB, TTT 320 ms. Wird gewechselt?**
✅ Nein, weil −93 dBm nicht stärker ist als −95 + 3 = −92 dBm.
- (Ja, weil der Nachbar stärker ist – falsch: Er muss um die Hysterese stärker sein.)
- (Ja, weil > 320 ms – falsch: Die TTT läuft erst, wenn die Pegelbedingung erfüllt ist.)
- (Nein, weil 1 s < TTT – falsch: 1 s ist länger als 320 ms.)

**F2: Eigene Zelle −70 dBm, voll ausgelastete Nachbarzelle −72 dBm, Rauschen vernachlässigbar. SINR?**
✅ ≈ 2 dB (dBm − dBm = dB)
- (−70 dBm „sehr gut“ – falsch: Das ist ein Pegel, keine Qualität. 2 dBm – falsch: Die Differenz ist ein Verhältnis in dB. 142 dB – falsch: Die Beträge wurden addiert.)

**F3: CA vs. DC?**
✅ CA bündelt mehrere Träger an *einem* Knoten mit einem Scheduler. DC verbindet mit *zwei* Knoten, die je einen eigenen Scheduler haben.
- (Vertauscht / „dasselbe“ – falsch. „Verdoppelt automatisch“ – falsch: Es hängt von UE und Netz ab.)

**F4: Volle Zelle, Bearer Steuerbefehle (GBR, hohe Priorität) und Kartendownload (Non-GBR)?**
✅ Die Steuerbefehle bekommen ihre zugesicherte Rate zuerst, der Download bekommt, was übrig bleibt.
- (Gleich viel für beide – falsch: Die Priorität kommt vor der Fairness.)
- (GBR gilt immer – falsch: Eine Zusage braucht Zulassung und freie Ressourcen.)
- (QCI ändert die Modulation – falsch: Die Modulation wählt die Linkadaption nach Kanalqualität.)

**Aufgabe: gutes RSRP, schlechte Rate**
Beobachtung: Der Referenzsignalpegel ist stark, viele RB in der Zelle sind belegt, der Goodput ist niedrig. Gesucht ist eine Messfolge, die Funkstörung, geringe Ressourcenzuweisung und Transportengpass unterscheidet.

**Modellwahl** ✏️ *Ergänzt (fehlte):* Ich nutze die Ratenkette mit dem Engpassprinzip: Goodput ≤ min(Funkrate · (1 − BLER), Transport, Kern/Server). Die Funkrate ist dabei zugeteilte RB · 168 · log₂M · r · L · η pro ms. Jede Messung prüft ein Glied dieser Kette, von unten nach oben.

**Messfolge**
1. **Pegel (RSRP)** → Leistung, die beim Gerät ankommt. ✏️ *Präziser: Empfangsleistung der Referenzsignale pro Ressourcenelement, keine Gesamtleistung.* ➕ RSRP sagt nichts über Störung, Qualität, Zuweisung oder Rate, ist also nur eine Versorgungsbeobachtung.
2. **Qualität (SINR, alternativ RSRQ/CQI)** ✅ ➕ Ist das SINR schlecht trotz hohem Pegel, spricht das für **Funkstörung (Interferenz)**. Ist es gut, weiter mit Schritt 3.
3. **Zuweisung an diesen Roboter** ✅ Viele belegte RB können heißen, dass die Zelle voll ist und für den Roboter wenig übrig bleibt. Gemessen werden die RB, die der Scheduler *ihm* zuteilt. ➕ Wenig Zuweisung hat zwei mögliche Gründe: Vorrang anderer Bearer (Priorität/QCI, Last) oder nichts zu senden. Das klärt Schritt 5.
4. **Nutzung der Zuweisung** ✅ MCS (Modulation, Code-Rate), RI, BLER. ➕ Eine niedrige MCS oder eine BLER ≫ 10 % *bei gutem SINR* zeigt eine **niedrige MCS** (Linkadaption, z. B. veraltete CQI bei schneller Fahrt). RI = 1 bei gutem SINR zeigt **wenige Layer** (Korrelation, KP8).
5. **Puffer und Transport** ✅ Engpass oberhalb der Basisstation: Puffer, RTT. ➕ Gemeint ist der **Sendepuffer an der Basisstation** (Downlink).
   - Puffer voll → Engpass im Funk, bei wenig RB also **geringe Zuweisung**.
   - Puffer leer, obwohl der Funk mehr könnte → **Transportengpass**: Backhaul-Auslastung und RTT prüfen, dann Kern, dann Server.

```
Pegel hoch ──▶ nur Versorgung, keine Qualität
   │
SINR schlecht? ──ja──▶ Funkstörung (Interferenz)
   │ nein
Zuweisung für DIESEN Roboter klein?
   ├─ ja + Puffer voll ──▶ geringe Ressourcenzuweisung (Priorität/Last)
   ├─ ja + Puffer leer ──▶ Transportengpass (kommt nichts nach)
   │ nein
MCS/BLER/RI auffällig? ──ja──▶ niedrige MCS (Linkadaption) bzw. wenige Layer
   │ nein
Funk plausibel ──▶ Transport, Kern, Anwendung prüfen
```

| Ursache | Unterscheidende Messung | Was man sieht |
|---|---|---|
| Interferenz | SINR / RSRQ | SINR niedrig trotz hohem RSRP |
| Wenig Zuweisung | zugeteilte RB + Puffer | wenige RB, Puffer voll |
| Niedrige MCS | MCS, BLER bei gutem SINR | MCS niedrig, BLER ≫ 10 % |
| Wenige Layer | RI bei gutem SINR | RI = 1 |
| Transportengpass | Puffer + Backhaul/RTT | Puffer leer, Backhaul ausgelastet, RTT hoch |

**Gültigkeitsgrenzen** ✏️ *Ergänzt (fehlte):*
- Die Beobachtungen allein beweisen keine Ursache. Mehrere Ursachen können gleichzeitig wirken (z. B. Interferenz *und* volle Zelle), und eine Ursache kann eine andere auslösen (Interferenz → niedrige MCS).
- Die Messungen sind Momentaufnahmen. Fährt der Roboter oder ändert sich die Last, gehören Messungen zu verschiedenen Zeitpunkten nicht zusammen. Deshalb gleichzeitig bzw. zeitlich gemittelt messen.
- Die Kette ist ein Obergrenzen-Modell. TCP-Verhalten, Protokoll-Header und Serverlast stecken nur grob im Glied „Transport/Kern/Server“.

---

**Formelkarten (Kurzform)**

| Formel | Wann | Einheiten | Falle |
|---|---|---|---|
| Wechsel, wenn RSRP_N > RSRP_V + Hyst für TTT | Handover-Auslösung | dBm, dB, ms | Stärker allein reicht nicht; TTT erst ab erfüllter Pegelbedingung; feste TTT = längere Strecke bei schneller Fahrt |
| SINR ≈ RSRP_eigen − RSRP_Nachbar | Qualität trotz hohem Pegel | dBm − dBm = dB | Nur bei dominanter, voll ausgelasteter Nachbarzelle und vernachlässigbarem Rauschen, sonst in mW addieren |
| R_gesamt ≈ Σ R_Träger (Carrier Aggregation) | Was ein zusätzlicher Träger bringt | RB pro Träger | CA ≠ DC; nur wenn UE und Netz die Kombination können |
| Goodput ≤ min(Funk · (1 − BLER), Transport, Kern/Server) | Diagnose niedriger Rate | Mbit/s | Zellbelegung ≠ Zuweisung an diesen Roboter; kleine Zuweisung kann „nichts zu senden“ heißen |

- **Bearer/QoS:** Ein EPS Bearer ist ein Rohr mit QCI-Etikett (Priorität, Verzögerungsbudget, Verlustrate). GBR braucht Zulassung und Ressourcen.
- **Handover-Ablauf:** messen → auslösen → Ziel vorbereiten → UE wechselt → Pfad umschalten (MME → S-GW, siehe A1). Hyst/TTT sind der Kompromiss zwischen Ping-Pong und zu spätem Wechsel (SINR im Wechselmoment ≈ −Hyst).
- **CA vs. DC:** mehr Bandbreite (ein Knoten, ein Scheduler) vs. mehr Knoten (zwei Scheduler mit Abstimmung).
