### Abschnitt 4 – Folien 243–246: Energie und Latenz

**F1 (Quiz): 20-MHz-BWP im Ruhebetrieb innerhalb eines 100-MHz-Trägers – was stimmt?**
✅ Der Roboter verarbeitet nur den Teilbereich und spart Aufwand. Der Träger bleibt 100 MHz für andere Geräte. Dafür sinkt seine Spitzenrate, und das Umschalten braucht Konfiguration und Zeit.
- Falle „Kanalbandbreite sinkt auf 20 MHz“: Der BWP ist ein Teil des Trägers, der Träger bleibt gleich.
- Falle „spart ohne Nachteil“: Der Preis sind Spitzenrate, Signalisierung und Umschaltzeit.
- Falle „gleiche Numerologie wie SSB nötig“: Ein BWP kann eine eigene Numerologie haben.

**F2 (Quiz): Lehrbilanz 20 ms, Funk 0,5 → 0,125 ms (µ = 3). Neue E2E-Zeit?**
✅ 19,625 ms, nur ≈ 2 % weniger.
- Falle „5 ms“: Der Faktor 4 gilt nur für den Slot.
- Falle „0,125 ms“: Das ist nur der Funkanteil.
- Falle „18 ms“: Warten bzw. Scheduling ist in der Bilanz ein eigener, fester Anteil.

**F3 (Anwenden): Not-Stopp in ≤ 10 ms.** Gemessen sind: Warten 1,5 ms, Funk 0,5 ms (Slot, µ = 1), RAN-Verarbeitung 1 ms, Transport 5 ms, Anwendung 4 ms.

→ **Modellwahl:** Latenzsumme T_E2E = T_Warten + T_Funk + T_Verarbeitung + T_Transport + T_App, gültig nur ohne Überlappung der Anteile.

→ **1. Summe:** 1,5 + 0,5 + 1 + 5 + 4 = **12 ms** > 10 ms, das Ziel wird um **2 ms** verfehlt. ✏️ *Korrektur: nicht 13 ms und 3 ms zu viel – Ablesefehler beim Übernehmen der Werte (kein Rechenfehler). Probe durch schrittweises Aufsummieren: 1,5 → 2 → 3 → 8 → 12.*

→ **2. Optionen:**
- **A (Mini-Slot 2 Symbole):** 2/14 · 1/2¹ ms ≈ 71 µs. Das spart 500 µs − 71 µs ≈ 429 µs, neue Summe 11,57 ms. Reicht nicht.
- **B (Edge-Server):** Transport 5 → 1 ms, das spart 4 ms (ca. 9-mal so viel wie A). Reicht.
- ✏️ *Ergänzt (fehlte):* Neue Summe mit B: 12 − 4 = **8 ms**, also **2 ms Reserve** zum Ziel.

→ **3. Kosten von B:** In den Funkressourcen keine. Die Anwendung muss aber auf Hardware direkt am Campus laufen, und die Kosten dafür sind offen.
➕ Konkret: Edge-Server (Hardware, Betrieb, Wartung, Redundanz für einen sicherheitskritischen Dienst). Außerdem muss der Nutzdatenverkehr lokal aus dem Kernnetz ausgeleitet werden (lokaler Nutzdatenanker → KP11).
➕ Zum Vergleich A: mehr Steueraufwand, und das Gerät muss den PDCCH öfter überwachen (Energie).

→ **4. HARQ (10 %, +1 ms je Wiederholung):**
✏️ *Korrektur:* „Durchschnitt 1/(1−0,1) · 13 ms = 14,4 ms“ ist falsch. E[N] = 1/(1−p) zählt die **Übertragungen** und multipliziert nur die **Wiederholungskosten**, nicht die ganze E2E-Zeit. Transport und Anwendung werden nicht wiederholt. (Hinweis: Die Aufgabe hat nicht gesagt, ob mit oder ohne Option B zu rechnen ist – das war unklar gestellt. Sinnvoll ist die gewählte Option B mit 8 ms; der Modellfehler gilt unabhängig davon.)
- Mittelwert: 8 ms + (E[N] − 1) · 1 ms = 8 + 0,11 ≈ **8,1 ms**.
- Schlechter Fall: 1 Wiederholung → 9 ms ✓, 2 Wiederholungen → 10 ms (genau auf der Grenze), 3 Wiederholungen → 11 ms ✗.
- Wahrscheinlichkeit: ≥ 2 Wiederholungen ≈ p² = 1 %, ≥ 3 Wiederholungen ≈ 0,1 %.
- Schlussfolgerung ✅: Im Durchschnitt passt es, der schlechte Fall kann aber deutlich länger sein. Für kritische Befehle zählt der schlechte Fall.
- ➕ Gegenmittel: mehr Reserve, eine robustere MCS bzw. niedrigere Ziel-BLER oder Kopien sofort mitsenden (KP5: Redundanz sofort statt späterer Wiederholung).

→ **5. Ruhe-BWP und Not-Stopp:** Nicht unbedingt. Ein kleiner Befehl passt in den BWP, nur bei großen Datenmengen muss umgeschaltet werden.
➕ Den PDCCH überwacht der Roboter im Ruhe-BWP ohnehin. Muss doch umgeschaltet werden, kommt die Umschaltzeit zur E2E-Summe hinzu.

→ **6. Gültigkeitsgrenzen:** Die Latenzen dürfen sich nicht überlappen ✅.
✏️ *Korrektur:* „Idealisierte Werte im simplen Modell“ ist zu allgemein. Konkret:
- Die **Messgrenzen** müssen zum Ziel passen, also von der Leitstand-Anwendung bis zur Motorsteuerung, nicht nur Funk.
- Die Werte sind **Mittelwerte**. Das Warten (1,5 ms) schwankt mit der Last, für den schlechten Fall braucht man Höchstwerte oder Perzentile.
- Die 1 ms Transport bei Edge gilt nur, wenn die Nutzdaten tatsächlich lokal ausgeleitet werden.

---

**Formelkarten (Kurzform)**

| Formel | Wann | Einheiten | Falle |
|---|---|---|---|
| B_BWP = N_RB,BWP · 12 · Δf_BWP; Aufwand ∝ B_BWP (Lehrmodell) | Reicht der Ruhe-BWP, wie viel Aufwand spare ich? | kHz → MHz | BWP ≠ Kanalbreite; eigene Numerologie; Umschalten kostet Zeit |
| T_E2E = T_Warten + T_Funk + T_Verarb. + T_Transport + T_App | Wird das Dienstziel erreicht? | alles in ms; T_Funk = Symbole/14 · 1/2^µ ms | nur ohne Überlappung; Funkzeit ≠ Gesamtzeit; ms vs. µs; Summe nachrechnen |
| ΔT = T_Anteil · (1 − 1/k) | Wo bringt eine Verbesserung am meisten? | ms | Ersparnis am Anteil ≠ Ersparnis an der Gesamtzeit |
| HARQ-Zuschlag ≈ (E[N] − 1) · T_Wdh, E[N] = 1/(1−p) | Mittlere Zusatzzeit durch Wiederholungen | ms | nur die Wiederholungskosten multiplizieren, nicht die ganze E2E-Zeit; schlechten Fall getrennt prüfen |
