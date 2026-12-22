### Abschnitt 3 – Folien 260–262: QoS-Flows, 5QI und Network Slicing

**Begriffe**
- **QoS-Flow:** Einheit der Dienstgüte innerhalb einer PDU-Sitzung. Eine Sitzung kann mehrere QoS-Flows enthalten.
- **QFI:** Kennung eines QoS-Flows, also nur ein Name bzw. eine Nummer.
- **5QI:** verweist auf festgelegte QoS-Eigenschaften, z. B. das Verzögerungsbudget oder die erlaubte Fehlerrate. Beispiele: 5QI 82 = industrielle Steuerung mit 10 ms, 5QI 9 = Standard für Daten mit 300 ms. Das Gegenstück in LTE ist der QCI aus KP9.
- **SDAP:** NR-Schicht, die QoS-Flows den Datenfunkträgern zuordnet. Das kann n:1 sein (mehrere Flows auf einem DRB) oder 1:1.
- **DRB:** Datenfunkträger, der die Nutzdaten über den Funk trägt.
- **Kette:** IP-Fluss → QoS-Flow (QFI/5QI) → SDAP → DRB → Scheduler → Ressourcenblöcke. Erst der Scheduler macht aus der Kennung echten Vorrang.
- **Network Slicing:** logische Netzfähigkeiten für bestimmte Anforderungen auf möglicherweise gemeinsamer Infrastruktur. **Ein Slice-Name reserviert noch keine Funkkapazität.** Isolation, Zulassung, Kapazitätsplanung und Überwachung müssen technisch umgesetzt werden.

---

**F1 (Quiz): Reihenfolge der Kette?**
→ ✅ IP-Fluss → QoS-Flow (QFI/5QI) → SDAP → DRB → Scheduler.
- ❌ DRB vor dem QoS-Flow: SDAP ordnet den QoS-Flow erst einem DRB zu.
- ❌ „Slice → 5QI → Scheduler, ohne Funkträger“: Ohne DRB gibt es keine Übertragung, und ein Slice ist kein Glied dieser Kette.
- ❌ Scheduler am Anfang: Er setzt die Behandlung um, deshalb steht er am Ende.

**F2 (Quiz): QFI vs. 5QI?**
→ ✅ Der QFI kennzeichnet einen QoS-Flow in der PDU-Sitzung. Der 5QI verweist auf festgelegte QoS-Eigenschaften.
- ❌ „QFI = Priorität, 5QI = Funkträger“: Der Funkträger heißt DRB.
- ❌ „5QI garantiert eine Rate“: Der 5QI verweist nur auf Eigenschaften, umsetzen muss sie der Scheduler.
- ❌ „Beides dasselbe für LTE/5G“: Das LTE-Gegenstück zum 5QI ist der QCI.

**F3 (Quiz): Slice „Industrie“ ohne Regeln. Was bekommt die Steuerung?**
→ ✅ Nichts Messbares. Sie konkurriert weiter im gemeinsamen Pool.
- ❌ „Automatisch ein fester RB-Anteil“, ❌ „eigener physischer Kanal“, ❌ „automatischer Vorrang“: Nichts davon entsteht ohne technisch umgesetzte Regeln.

**F4 (Anwenden): Steuerung schützen, aber wie?**
Gegeben: Steuerung 2 % (Ziel ≤ 10 ms), 6 Kameras 66 %, Update 20 %, zusammen 88 %. Heute laufen alle in einem Standard-Flow und werden der Reihe nach bedient.

✏️ *Ergänzt (fehlte): Modellwahl: Alle Dienste teilen sich einen Ressourcenpool der Zelle. Der Scheduler entscheidet anhand der QoS-Flows bzw. der Slice-Regeln, wer zuerst drankommt.*

- **a)** Der Name allein reicht nicht. Man müsste auch Kapazität reservieren und/oder Priorität vergeben. ➕ Laut Folie gehören außerdem Isolation, Zulassung (neue Flüsse bei Engpass ablehnen), Kapazitätsplanung und Überwachung dazu. Die Steuerpakete müssen außerdem dem Slice zugeordnet werden.
- **b) Option 1 (QoS-Flow mit 5QI 82, eigener DRB, Priorität):**
  - Bringt: höchste Priorität für die Steuerung, ohne Reservierung. Sie nimmt nur, was sie braucht, also etwa 2 % der Kapazität.
  - Kostet: ➕ Bei hoher Last wartet zuerst der Dienst mit der niedrigsten Priorität (das Update). Bei 88 % Last ist das noch unkritisch. ➕ Dazu kommt Konfigurationsaufwand: QoS-Regel über PCF/SMF, eigener QoS-Flow und DRB.
- **b) Option 2 (Slice A mit 20 % Reservierung, ohne Prioritäten):**
  - Bringt: Die Steuerung ist garantiert geschützt, auch ganz ohne Prioritäten.
  - Kostet: Den anderen werden unnötig Ressourcen weggenommen. Es bleiben nur 100 % − 20 % = **80 %**, gebraucht werden aber 66 % + 20 % = **86 % > 80 %**. Slice B läuft also über. ➕ Die Steuerung nutzt nur 2 % von 20 %, **18 % bleiben leer**.
  - ✏️ *Korrektur: Nicht nur das Update leidet „wegen geringster Priorität“. In Option 2 gibt es keine Prioritäten, Kamerabilder und Update werden in Slice B der Reihe nach bedient. Beide geraten in den Stau.*
- **Fazit:** Option 1. ➕ Wer zusätzlich harte Isolation braucht, kombiniert QoS-Flow und eine kleine Reservierung (z. B. 5 %).
- **c) Messung:** DRB-Zuteilung. ✏️ *Korrektur: Die DRB-Zuteilung prüft nur die Konfiguration (eigener DRB ja/nein), nicht die tatsächliche Behandlung. Eine Messung, die das unterscheidet: Verzögerung und Paketverlust pro QoS-Flow (QFI) bzw. pro Dienst, also die Laufzeit der Steuerpakete gegen das 10-ms-Ziel im Vergleich zum Kamerabild. Ergänzend den Pufferstand je DRB ansehen (wer wartet?). Die DRB-Zuordnung ist dann der Vorab-Check, wenn die Verzögerung schlecht ist.*
- **Gültigkeitsgrenze:** Priorität hilft nur, solange die bevorzugten Dienste zusammen nicht mehr Last erzeugen, als die Zelle schafft. Bei 20 Steuer-Robotern stauen sich auch die. Deshalb braucht man eine Zulassung. ➕ Außerdem betrachtet das Lehrmodell nur die Warteschlange im Funk, nicht Transport und Anwendung (→ A5).

---

**Begriffskarte (Kurzform)**
- **Kette:** IP-Fluss → QoS-Flow (QFI = Name, 5QI = Eigenschaften) → SDAP → DRB → Scheduler → RB. Wann: Ein Dienst verfehlt sein Verzögerungsziel, weil andere Dienste die Zelle füllen. Falle: QFI ↔ 5QI verwechseln; „5QI garantiert eine Rate“.
- **Priorität vs. Reservierung:** Priorität nimmt nur, was gebraucht wird, und der Niedrigste wartet. Reservierung schützt fest, aber ungenutzte Reserve fehlt den anderen. Falle: die Kosten der Reserve vergessen.
- **Slice:** Name ≠ Kapazität. Schutz entsteht erst durch Isolation, Zulassung, Planung und Überwachung.
- **Messen:** pro QoS-Flow bzw. Dienst (Verzögerung, Verlust, Pufferstand), nicht nur die Gesamtrate. Die Konfiguration (DRB-Zuordnung) ist ein Vorab-Check, kein Wirkungsnachweis.
