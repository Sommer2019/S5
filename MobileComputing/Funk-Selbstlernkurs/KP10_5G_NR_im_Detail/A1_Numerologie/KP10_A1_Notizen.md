### Abschnitt 1 – Folien 229–232: Numerologie

**F1 (Quiz): Wechsel von µ = 1 auf µ = 2 (normaler CP) – was stimmt?**
✅ Δf = 60 kHz, Slot = 0,25 ms, Schutzintervall halbiert sich auf ca. 1,17 µs.
- Falle „45 kHz, CP gleich“: Das wäre 15·(µ+1). Richtig ist 15·2^µ.
- Falle „CP bleibt gleich, weil der Anteil gleich bleibt“: Der Anteil bleibt gleich, aber die absolute Dauer halbiert sich, und für Echos zählt die absolute Dauer.
- Falle „Slot bleibt 1 ms“: Ein Slot hat immer 14 Symbole (normaler CP). Kürzere Symbole ergeben also einen kürzeren Slot.

**F2 (Quiz): Warum hilft bei 28 GHz (0,1 ppm ≙ 2,8 kHz) ein größeres µ?**
✅ Der Fehler in Hz bleibt gleich, aber relativ zum breiteren Trägerabstand wird ε kleiner und damit auch das ICI.
- Falle „Oszillator wird genauer“: Der Zähler von ε bleibt gleich, nur der Nenner Δf wächst.
- Falle „CP wird länger“: Das CP schützt gegen Echos (Zeit), nicht gegen Frequenzversatz, und es wird mit größerem µ sogar kürzer.
- Falle „Doppler sinkt“: f_D = v·f_c/c hängt nicht von µ ab.

**F3 (Quiz): Ressourcenelemente in 1 ms × 240 kHz bei µ = 0 und µ = 2?**
✅ Gleich viele: 16 Träger × 14 Symbole = 4 Träger × 56 Symbole = 224.
- Fallen „×4“, „÷4“ und „×2“: Die Kachel wird breiter und kürzer, aber ihre Fläche Δf·T_u = 1 bleibt gleich. µ bringt keine zusätzliche Kapazität.

**F4 (Anwenden): Numerologie für eine Lagerhalle wählen.** Gegeben sind: längster relevanter Echo-Umweg 450 m, f_c = 3,75 GHz, Restfehler 0,2 ppm, Fahrzeug 10 m/s, ICI-Grenze 1 %. µ aus {0, 1, 2} wählen. Was bringt die Wahl gegenüber µ = 0, was kostet sie?

→ **Modellwahl:** Echo gegen CP (T_CP ≈ 4,69 µs / 2^µ, Prüfregel τ ≤ T_CP) und Frequenzversatz ε = (ppm·10⁻⁶·f_c + f_D)/Δf mit ICI ≈ 1 − sinc²(ε).
✏️ *Ergänzt (fehlte):* Das erste Modell prüft den Zeitbereich, das zweite den Frequenzbereich. Die beiden Kriterien ziehen in entgegengesetzte Richtungen: Ein größeres µ senkt das ICI, verkürzt aber das CP.

→ **Echo:** τ = 450 m / (3·10⁸ m/s) = 1,5 µs.

→ **CP je µ:** µ = 0: 4,69 µs; µ = 1: 2,34 µs; µ = 2: 1,17 µs.
✏️ *Korrektur:* Gerundet 2,34 µs statt 2,345 µs (4,6875/2 = 2,344). Die Schreibweise „µ2 < τ < µ1“ vergleicht Stufen mit Zeiten. Sauber ist: T_CP(µ=2) = 1,17 µs < τ = 1,5 µs ≤ T_CP(µ=1) = 2,34 µs. **→ µ = 2 fällt wegen des Echos heraus.**

→ **Frequenzfehler:** f_D = v·f_c/c = (10 m/s · 3,75·10⁹ Hz)/(3·10⁸ m/s) = 125 Hz.
✏️ *Ergänzt (fehlte):* Oszillatorfehler 0,2·10⁻⁶ · 3,75·10⁹ Hz = 750 Hz, Summe 875 Hz. Diese Summe ist der Zähler von ε und für alle µ gleich.

→ **ε und ICI:**
- µ = 0: ε = 875/15 000 = 0,058, ICI = 1,11 % (> 1 %, knapp zu viel)
- µ = 1: ε = 875/30 000 = 0,029, ICI = 0,28 %
- µ = 2: ε = 875/60 000 = 0,0146, ICI = 0,07 % ✏️ *Korrektur: 0,000699 = 0,07 %, nicht 0,079 %. Diese Rechnung war unnötig, weil µ = 2 schon am Echo scheitert.*

→ **Wahl: µ = 1.**
✏️ *Ergänzt (fehlte), die Begründung:* µ = 0 scheitert knapp am ICI (1,11 % > 1 %), µ = 2 am Echo (1,17 µs < 1,5 µs). µ = 1 erfüllt beides: CP 2,34 µs ≥ 1,5 µs (Reserve 0,84 µs ≙ ca. 250 m Umweg) und ICI 0,28 % < 1 %.

→ **Gewinn und Preis gegenüber µ = 0:**
- ✏️ *Ergänzt (fehlte), Gewinn:* Das ICI wird etwa viermal kleiner (1,11 → 0,28 %). Der Slot dauert 0,5 ms statt 1 ms, die Reaktion wird also schneller.
- Preis: Das CP ist absolut halb so lang (4,69 → 2,34 µs). Die Echo-Reserve sinkt dadurch von 3,19 µs auf 0,84 µs.
- ➕ Kein Kapazitätsverlust: Es gibt halb so viele, dafür doppelt so breite Träger bei gleicher Kachelfläche.
- ✏️ *Korrektur:* „Geräte an näheren Positionen profitieren nicht so“ trifft es nicht. Im Modell hat der Roboter **nah an der Basisstation** den längsten Umweg über die Rückwand. Die 450 m sind bereits dieser schlimmste Fall, und für ihn ist die Reserve am knappsten.

→ **Gültigkeitsgrenzen:**
✏️ *Korrektur:* Die Liste von der Formelkarte ist zu allgemein. Konkret für diese Aufgabe gilt:
- Die Entscheidung gegen µ = 0 hängt an 0,11 Prozentpunkten über der 1-%-Grenze. Mit 0,15 ppm Restfehler wäre µ = 0 zulässig (ε ≈ 0,045, ICI ≈ 0,7 %).
- Die 450 m müssen das längste **starke** Echo sein. Ein starkes Echo mit mehr als ca. 700 m Umweg (über 2,34 µs) sprengt auch µ = 1.
- Für den Doppler ist cos θ = 1 angenommen (schlimmster Fall). Das ICI-Modell gilt für kleine, gleichmäßige ε, hier ist ε ≤ 0,06, das passt. Die 4,69 µs stammen aus der Norm und gelten für den normalen CP.

---

**Formelkarten (Kurzform)**

| Formel | Wann | Einheiten | Falle |
|---|---|---|---|
| Δf = 15 · 2^µ kHz | Raster zu µ (15/30/60/120 kHz) | µ ohne Einheit → kHz | 2^µ ≠ 2·µ |
| T_slot = 1/2^µ ms (14 Symbole), T_u = 1/Δf | Zeitauflösung, Symboldauer | Δf in Hz → T_u in s; Slot in ms | µs vs. ms; Klammern 1/(60·10³) |
| T_CP ≈ 4,69 µs / 2^µ, τ = Umweg/c ≤ T_CP | Passt das längste Echo? | µs; 300 m ≙ 1 µs | absolute Dauer zählt, nicht der Anteil |
| ε = (ppm·10⁻⁶·f_c + f_D)/Δf, ICI ≈ 1 − sinc²(ε) | Frequenzfehler/Doppler bewerten | alles in Hz, ε ohne Einheit | π im sinc, Rechner auf RAD; Probe ε = 1 → 0 |
