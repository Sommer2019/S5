# KP11 – 5G Core und Betrieb (Folien 251–275): Zusammenfassung

**Leitfrage:** Der Funkweg dauert 0,5 ms, die Antwort kommt trotzdem nach 20 ms. → Das Paket wartet **außerhalb der Funkstrecke**, im Transport und in der Anwendung.

## 1 NSA und SA (A1)
- **NSA (EN-DC):** NR-Funk zusätzlich zu LTE. LTE ist der **Anker** (Steuerung über LTE → MME), dahinter steht der **EPC**. Dienstgüte über EPS-Bearer/QCI.
- **SA:** NR allein mit dem **5G-Kern**. Steuerung über die AMF, Nutzdaten über die UPF, QoS-Flows/5QI und Slicing möglich.
- Funk und Kern sind **getrennte Achsen**. Das „5G“-Symbol verrät den Kern nicht. Erkennen kann man ihn am Anmeldeort (MME oder AMF) und an der aktiven Zelle.
- **DC:** zwei Funkknoten, ein Kern (≠ CA: ein Knoten, ein Scheduler).

## 2 Funktionen des 5G Core, SBA, Registrierung, Sicherheit (A2)
- **AMF** Zugang/Mobilität · **SMF** Sitzungen · **UPF** Nutzdaten · **UDM** Teilnehmerdaten, entschlüsselt die SUCI · **AUSF** Authentisierung · **PCF** Richtlinien · **NRF** Verzeichnis.
- **SBA:** Die Kontrollfunktionen bieten standardisierte Dienste an. Die Nutzdaten laufen **nicht** über die SBA.
- **Ablauf:** Registrierung (mit SUCI) → Authentisierung → Registrierung abgeschlossen → **PDU-Sitzung** → Nutzdaten. **Registriert ≠ Datenverbindung.**
- **Ausfall:** Fällt eine Kontrollfunktion aus, läuft Bestehendes weiter, aber Neues geht nicht (Anmeldung, Sitzung, Zellwechsel). Fällt die UPF aus, stoppen die Daten, die Registrierung bleibt.
- **Sicherheit:** AS = Funkstrecke (bis zur gNB), NAS = Steuernachrichten (bis zur AMF), TLS = Ende zu Ende. Funkverschlüsselung ersetzt keine Ende-zu-Ende-Sicherheit.

## 3 QoS-Flows, 5QI, Slicing (A3)
- **Kette:** IP-Fluss → QoS-Flow (**QFI** = Name, **5QI** = Eigenschaften) → **SDAP** → **DRB** → Scheduler → RB.
- **Priorität** nimmt nur, was nötig ist, und der Dienst mit der niedrigsten Priorität wartet. **Reservierung** ist fest, und ungenutzte Reserve fehlt den anderen.
- **Slice:** logische Netzfähigkeiten auf gemeinsamer Infrastruktur. **Der Name allein reserviert keine Kapazität.** Man braucht Isolation, Zulassung, Planung und Überwachung.
- **Messen** pro QoS-Flow (Verzögerung, Verlust, Pufferstand), nicht nur die Gesamtrate.

## 4 CU, DU, RU und Fronthaul (A4)
- **CU** = höhere Schichten (PDCP, SDAP) · **DU** = zeitkritisch (RLC, MAC, HARQ, Basisband) · **RU** = HF und Wandler.
- **Backhaul** (Kern–CU) und **Midhaul** (CU–DU) tragen Pakete. Ein **Fronthaul** (DU–RU) mit Rohsamples trägt **immer die volle Rate**, auch in einer leeren Zelle.
- Der **Split** bestimmt Bitrate und Timing. Er bringt eine einfache RU und zentrale Rechenleistung, kostet aber einen sehr schnellen Fronthaul mit strengen Zeitvorgaben.

## 5 Edge, Diagnosekette, Latenzbudget (A5)
- **Lokale UPF + Edge-App** verkürzen den Transport, **aber nur, wenn der Dienst dort läuft.**
- **Diagnosekette:** RSRP → SINR/BLER → MCS/Layer/RB → RTT/Verlust/Goodput. Jede Hypothese braucht eine passende Messgröße.
- Im Folienbeispiel: Funk 0,5 von 20 ms (2,5 %), Transport und Anwendung 80 %. Halbierte Funkzeit spart 1,25 %, Transport 8 → 2 ms spart 30 %.

---

## Formelsammlung

| Formel | Wann | Einheiten |
|---|---|---|
| b_Sample = b_I + b_Q | Bits je komplexem Sample | bit |
| R₁ = f_s · b_Sample | Rohsample-Rate eines Antennenstroms | f_s in komplexen Samples/s, R in bit/s |
| R_N = N · R₁, R_Transport ≥ R_N | Mindestrate des Fronthauls bei N unabhängigen Strömen, unkomprimiert | bit/s (Gbit/s = 10⁹) |
| T = T_Funk + T_Sched + T_RAN + T_Transport + T_App | Gesamtverzögerung einer Richtung, additiv, ohne Überlappung | ms |
| ΔT = T_i,alt − T_i,neu · Gewinn = ΔT / T_alt | Was bringt eine Maßnahme? | ms, % |

## Typische Fallen
- „5G“-Symbol = 5G-Kern · „Bei NSA wird NR nicht genutzt“ · DC = zwei Kerne
- Registrierung = Datenverbindung · Nutzdaten über die SBA · AMF und UPF verwechseln · Funkschutz = Ende-zu-Ende-Schutz
- QFI und 5QI verwechseln · „5QI garantiert eine Rate“ · Slice-Name = Kapazität · Reservierung „kostet nichts“
- I/Q doppelt zählen (f_s noch einmal ×2) · N vergessen · M/G und bit/Byte verwechseln · glauben, die Fronthaul-Rate hänge von der Last ab
- Eine Maßnahme auf die ganze Zeit statt auf ihren Anteil anwenden · Prozent auf die neue Zeit beziehen · Budget einer Richtung mit RTT verwechseln
- **Eigene Fehler in KP11:** Modellwahl immer erst am Ende (als Grenze) statt vorne · Messung prüft nur die Konfiguration (DRB-Zuordnung) statt der Wirkung (Verzögerung je QoS-Flow) · Plausibilität/Deutung fehlt (z. B. 12,8 Gbit/s > 10-Gbit/s-Port, Funk nur 2,5 %) · Schreibweise (bit/S, ≈ statt =, ,5 statt 0,5) · Teilfragen ausgelassen (R8 bei UPF-Ausfall, Bonusfrage)
