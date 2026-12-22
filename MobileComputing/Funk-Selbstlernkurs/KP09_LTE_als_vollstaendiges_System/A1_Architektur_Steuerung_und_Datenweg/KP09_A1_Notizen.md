### Abschnitt 1 – Folien 206–209 (+ HSS 207, EPS 214): LTE-RAN und Evolved Packet Core

**Quiz (Antippen)**

**F1: Der Roboter steht in Halle A und sendet sein Kamerabild. Die MME fällt aus. Was passiert?**
✅ Das Kamerabild läuft weiter, aber neue Anmeldungen und Zellwechsel gehen nicht mehr.
- (Bild stoppt sofort – falsch: Nutzdaten laufen nicht über die MME.)
- (Bild läuft über das HSS weiter – falsch: Das HSS ist eine Datenbank und trägt keine Nutzdaten.)
- (Nichts ändert sich, die MME wird nur beim Einschalten gebraucht – falsch: Sie steuert auch jeden Zellwechsel.)

**F2: Welche Kette ist der Nutzdatenweg?**
✅ UE → eNodeB → S-GW → P-GW → Datennetz
- (Kette mit MME bzw. HSS – falsch: Die gehören zur Kontrollebene und nicht zum Datenweg.)
- (P-GW vor S-GW – falsch: Reihenfolge von innen nach außen ist S-GW, dann P-GW.)

**F3: Wo wird entschieden, wer im nächsten 1-ms-Takt welche Ressourcenblöcke bekommt?**
✅ Im eNodeB (Scheduler an der Basisstation).
- (MME, P-GW, HSS – falsch: Das Scheduling muss im Millisekundentakt mit aktueller Kanalinformation (CQI) passieren. Ein Umweg über das Kernnetz wäre zu langsam.)

**F4: Der Roboter wechselt von Basisstation 1 zu 2. Was ändert sich am Datenweg?**
✅ Nur die Funkstrecke und das Stück Basisstation ↔ S-GW; S-GW, P-GW und IP-Adresse bleiben.
- (S-GW, P-GW und IP-Adresse neu – falsch: Das S-GW ist der Anker beim Zellwechsel.)
- (Gar nichts – falsch: Der Roboter muss die Basisstation wechseln, sonst reißt die Funkverbindung ab.)
- (Nur das P-GW wechselt – falsch: Das P-GW ist das äußere Tor und bleibt gleich.)

**Anwenden**

**F5a: Warum trennt LTE die Steuerung (MME, HSS) vom Nutzdatenweg (S-GW, P-GW)?**
→ Steuerung und Datenweg lassen sich unabhängig skalieren. Fällt nur die MME oder das HSS aus, laufen bereits angemeldete Datenflüsse weiter.
➕ Dritter Grund: Beim Zellwechsel bleibt der Anker gleich. S-GW, P-GW und IP-Adresse bleiben dieselben, nur das Stück Basisstation ↔ S-GW wird umgeschaltet. Die Anwendung merkt davon fast nichts.

**F5b: Die MME fällt aus. Was läuft weiter, was nicht?**
→ Neue Anmeldungen gehen nicht mehr, Zellwechsel auch nicht. Sonst läuft alles weiter.
✏️ *Korrektur: Der Zellwechsel scheitert nicht wegen der fehlenden Anmeldung. Er scheitert, weil die MME ihn selbst steuert: Sie sagt dem S-GW, über welche Basisstation die Daten jetzt laufen. Gegentest: Fällt nur das HSS aus, sind keine Anmeldungen möglich, aber der Zellwechsel klappt.*

| Roboter | MME aus |
|---|---|
| steht und sendet | läuft weiter, solange er in seiner Zelle bleibt |
| fährt in die andere Halle | Verbindung reißt beim Wechsel ab und kann nicht neu aufgebaut werden |
| wird neu eingeschaltet | keine Anmeldung möglich |

**F5c: Was kostet die Trennung?**
→ Mehr Knoten und damit mehr Hardware, dazu Steuerprotokolle.
➕ Die Steuerprotokolle kosten vor allem Zeit: Erst läuft die Signalisierung, dann fließt das erste Datenbit. Das gilt für jede Anmeldung und jeden Zellwechsel. Außerdem bedeuten mehr Schnittstellen mehr mögliche Fehlerstellen.

---

**Rollenkarte (Kurzform)**

| Baustein | Aufgabe | Ebene | Falle |
|---|---|---|---|
| eNodeB | Funkverarbeitung, Scheduling im 1-ms-Takt | Funk | Das Scheduling macht die Basisstation, nicht der Kern |
| MME | Anmeldung, Mobilität, Zellwechsel steuern | Kontrolle | Trägt keine Nutzdaten |
| HSS | Teilnehmerdaten: wer darf rein, welches Profil | Kontrolle | Wird nur bei der Anmeldung gefragt; kein Router |
| S-GW | Nutzdaten zwischen RAN und Kern, Anker beim Zellwechsel | Nutzdaten | Liegt innen |
| P-GW | Tor ins Datennetz, vergibt die IP-Adresse | Nutzdaten | Liegt außen |
| EPS | LTE-Funkzugang + Evolved Packet Core | – | – |

- **Nutzdatenweg:** UE → eNodeB → S-GW → P-GW → Datennetz (die MME kommt darin nicht vor).
- **Gültigkeitsgrenze:** Das ist ein vereinfachter Ausschnitt. In der Realität kommen das Transportnetz, Funktionen für Regeln und Abrechnung sowie mehrere Exemplare jedes Knotens dazu.
- **Bezug zur Präsenzfrage:** Ein guter Funkpegel sagt nichts über Transportnetz, S-GW, P-GW und Datennetz. Jedes Stück kann der Engpass sein.
