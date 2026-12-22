# KP09 – LTE als vollständiges System (Folien 206–228)

**Roter Faden:** Ausgangspunkt ist ein funktionierender Funklink. Das Problem sind Zugang, Mobilität und Paketweg. Die Lösung ist LTE als Gesamtsystem (EPS = LTE-Funkzugang + Evolved Packet Core). Die Grenze lautet: Rasterrate ≠ Goodput.
**Leitfrage:** Warum kann die Anwendung langsam sein, obwohl der Pegel gut ist? → Pegel ≠ Qualität ≠ Zuweisung ≠ Goodput. Das schwächste Glied der Kette entscheidet.

## 1. Architektur (A1)
- **eNodeB:** Funk und Scheduling im 1-ms-Takt.
- **MME:** Anmeldung, Mobilität, Zellwechsel. **HSS:** Teilnehmerdaten.
- **S-GW:** Nutzdaten-Anker beim Zellwechsel. **P-GW:** Tor ins Datennetz, vergibt die IP-Adresse.
- **Nutzdatenweg:** UE → eNodeB → S-GW → P-GW → Datennetz. Die Kontrollebene (MME/HSS) trägt keine Nutzdaten.
- **Fällt die MME aus:** Laufende Datenströme fließen weiter. Neue Anmeldungen und Zellwechsel gehen nicht mehr (der Zellwechsel braucht die MME für die Pfadumschaltung, nicht „wegen der Anmeldung“).
- **Warum die Trennung:** Beide Ebenen lassen sich unabhängig skalieren, ein Steuerungsausfall stoppt keine laufenden Daten, und der Anker bleibt beim Zellwechsel gleich. **Kosten:** mehr Knoten, Signalisierung vor dem ersten Bit.

## 2. Raster, Abtastrate, Wellenform, Ratenbudget (A2)
- 15 kHz Unterträgerabstand; ein Rahmen dauert 10 ms, ein Subframe 1 ms, ein Slot 0,5 ms mit 7 Symbolen (normaler CP), also 14 Symbole pro ms.
- RB = 12 Unterträger × 7 Symbole (180 kHz × 0,5 ms). Ein RB-Paar über 1 ms hat 168 RE.
- 20 MHz: 100 RB, 1200 Unterträger, 18 MHz belegt. Mit FFT 2048 ist f_s = 30,72 MS/s. Kanalbandbreite, belegte Bandbreite und Abtastrate sind drei verschiedene Grenzen.
- **Downlink:** OFDMA, die RBs eines Nutzers dürfen verstreut liegen. **Uplink:** DFT-s-OFDM/SC-FDMA, etwa 3 dB weniger PAPR (Verstärker, Akku), dafür ein zusammenhängender RB-Block pro Nutzer.

## 3. Zellzugang und Protokollstapel (A3)
- **Ablauf:** Sync (Takt, Frequenz, Zell-ID) → MIB (Bandbreite, Rahmennummer) → SIB (Zugangsregeln, wann und wo rufen) → Random Access (Präambel; Antwort mit TA-Vorlauf und erster Zuteilung) → RRC (Funkverbindung mit der eNodeB) → NAS (Anmeldung bei der MME, die eNodeB reicht nur durch; IP-Adresse, Bearer).
- **Stapel:** PDCP (Kopfkompression, Verschlüsselung, Sequenznummer) → RLC (Segmentierung, ARQ) → MAC (Multiplex, HARQ) → PHY (Codierung, QAM, RE).
- **Wiederholungen auf Zeitskalen:** HARQ (MAC, ≈ 8 ms, Soft Combining) → RLC-ARQ (einige 10 ms; fängt aufgegebenes HARQ und NACK→ACK-Fehler ab) → TCP (≥ ≈ 200 ms). **Kosten:** Rückkanal, Puffer, Wartezeit bzw. Jitter durch Umsortieren, Ressourcen.

## 4. Betrieb und Diagnose (A4)
- **EPS Bearer** = Rohr mit QCI-Etikett (Priorität, Verzögerungsbudget, Verlustrate). Eine zugesicherte Rate (GBR) braucht Zulassung und Ressourcen; Non-GBR bekommt den Rest.
- **Handover:** messen → auslösen → Ziel vorbereiten → UE wechselt → Pfad umschalten. Hysterese und TTT sind ein Kompromiss zwischen Ping-Pong und zu spätem Wechsel (SINR-Einbruch). Eine feste TTT entspricht bei schneller Fahrt einer längeren Strecke.
- **Carrier Aggregation:** mehrere Träger an einem Knoten mit einem Scheduler, die RB addieren sich. **Dual Connectivity:** zwei Knoten mit je eigenem Scheduler. Beides hängt von UE und Netz ab.
- **RSRP** = Leistung der Referenzsignale pro RE. Keine Gesamtleistung, keine Qualität, keine Rate.
- **Diagnose-Messfolge:** Pegel → SINR (schlecht: Interferenz) → Zuweisung an *diesen* Roboter + Sendepuffer (wenige RB und Puffer voll: geringe Zuweisung; Puffer leer: Transportengpass) → MCS, BLER, RI bei gutem SINR (niedrige MCS bzw. wenige Layer) → Transport, Kern, Anwendung. Beobachtungen allein beweisen keine Ursache; Momentaufnahmen können täuschen.

## Formelsammlung (Formel – wann – Einheiten)

| Formel | Wann | Einheiten |
|---|---|---|
| B_RB = 12 · Δf; N_RE = N_RB · 12 · 14 pro ms | Platz im Raster | kHz; 14 Symbole/ms (normaler CP) |
| B_belegt = N_RB · 12 · Δf | Wie breit das Signal wirklich ist | MHz |
| f_s = N_FFT · Δf | Abtastrate des Basisbandmodells | MS/s |
| R_roh = N_RB · 12 · 14 · log₂M · L | Rohbudget | bit/ms → × 1000 → bit/s |
| R_info = R_roh · r · η | Obergrenze der Informationsrate | r, η ohne Einheit |
| TA = 2d/c | Uplink-Vorlauf | m, m/s → s → µs |
| Zusatzverzögerung ≈ (E[N] − 1) · T_HARQ, E[N] = 1/(1−p) | Verzögerung durch HARQ | p ohne Einheit, T_HARQ ≈ 8 ms |
| Wechsel, wenn RSRP_N > RSRP_V + Hyst für TTT | Handover-Auslösung | dBm, dB, ms |
| SINR ≈ RSRP_eigen − RSRP_Nachbar | Qualität trotz hohem Pegel | dBm − dBm = dB |
| R_CA ≈ Σ R_Träger | Carrier Aggregation | RB pro Träger |
| Goodput ≤ min(Funk · (1 − BLER), Transport, Kern/Server) | Diagnose | Mbit/s |

## Typische Fallen
- Die MME im Nutzdatenweg einzeichnen. S-GW (innen) und P-GW (außen) verwechseln.
- Kanalbandbreite, belegte Bandbreite und Abtastrate gleichsetzen. Slot (7) mit Subframe (14) verwechseln.
- Die Layer doppelt zählen, wenn das Rohbudget sie schon enthält. bit/ms mit bit/s verwechseln. Den Overhead doppelt abziehen.
- „Genau halbiert bei 1 Layer“ gilt nur bei gleicher MCS; mit 1 Layer ist oft eine höhere MCS möglich.
- Bei TA den Faktor 2 vergessen. Einen Roboter einzeln mit dem CP vergleichen statt den Abstand der Ankünfte (plus Echos).
- TA als „Verzögerung“ bezeichnen statt als Vorlauf. Random Access mit Anmeldung verwechseln. RRC (Funk) mit NAS (Kern) verwechseln.
- HARQ (MAC, Transportblock, Soft Combining) mit ARQ (RLC, Segmente) verwechseln.
- RSRP als Qualität oder Rate lesen. Zellbelegung als Zuweisung an diesen Roboter lesen. Wenig Zuweisung kann „nichts zu senden“ heißen.
- dB vs. dBm: Die Differenz zweier Pegel ist ein Verhältnis in dB. 6 dB entsprechen Leistung × 4 bzw. Amplitude × 2.
- Modellwahl, konkrete Gültigkeitsgrenzen und „Was kostet es?“ weglassen.
