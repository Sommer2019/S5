### Abschnitt 1 – Folien 276–283: Vom Bitbudget zum gültigen Transportblock (TBS)

**Q1 (Quiz): N_info = 1000,3 bit, kleiner Zweig, Raster 2³ = 8 bit, Tabellenausschnitt … 928, 984, 1032, 1064 … – welche TBS?**
→ ✅ **1032 bit.** Quantisiert: 8 · ⌊1000,3/8⌋ = 8 · 125 = 1000 bit, dann der kleinste Tabellenwert ≥ 1000.
- 1000 bit ist falsch: Das ist erst N′_info, noch nicht die TBS.
- 984 bit ist falsch: Das ist der nächstkleinere Wert, also die falsche Richtung.
- 1016 bit ist falsch: Das sind 1000 + 16 bit CRC, und der CRC zählt nicht zur TBS.

**Q2 (Quiz): TBS = 120 bit – „mit 16-bit-CRC übertragen wir 136 bit Nutzinformation“?**
→ ✅ **Falsch.** Die Nutzinformation bleibt 120 bit. Der CRC ist eine Prüfsumme (ACK/NACK für HARQ) und kostet zusätzliche Kanalbits: 136 bit gehen in den Codierer.
- „CRC zählt zur Information“ ist falsch: Er trägt keine Nutzdaten.
- „CRC wird abgezogen, also 104 bit“ ist falsch: Er wird angehängt, nicht abgezogen.
- „Stimmt nur bei 2 Layern“ ist falsch: Die Layer haben damit nichts zu tun.

**Q3 (Quiz): 2 Layer statt 1, sonst gleich – was passiert mit der TBS?**
→ ✅ **Sie verdoppelt sich ungefähr.** N_info verdoppelt sich exakt, danach wird neu quantisiert und eine neue Tabellenstufe gewählt. Beispiel: 464,6 → 929,3 bit, die TBS geht von 480 auf 928 bit und nicht auf 960.
- „Exakt doppelt“ ist falsch: Quantisierung und Tabellenstufen verschieben den Wert.
- „Bleibt gleich, Layer stecken in N_RE“ ist falsch: Die Layer zählen genau einmal, als Faktor ν.
- „Vierfach“ ist falsch: Die Layer werden doppelt gezählt; Q_m ändert sich nicht.

---

**Aufgabe: TBS für einen kleinen Block**

| Gegeben | Wert |
|---|---|
| N_RE (Daten-RE, DM-RS schon abgezogen) | 120 |
| Modulation | QPSK |
| Code-Rate r | ½ |
| Layer ν | 1 |
| Tabellenausschnitt 5.1.3.2-1 | … 96, 104, 112, 120, 128, 136 … |

**Modellwahl:** ✏️ *Ergänzt (fehlte):* „Ich rechne zuerst das Informationsbudget aus dem Ressourcenprodukt. Weil N_info ≤ 3824 bit ist, wende ich danach die Quantisierung und Tabelle 5.1.3.2-1 aus TS 38.214 an (kleiner Zweig).“

**(a) Informationsbudget – deine Rechnung:**
- Formel: N_info = N_RE · Q_m · r · ν
- Eingesetzt: N_info = 120 · log₂(4) · 0,5 · 1
- Q_m = log₂(4) = 2, also N_info = 120 · 2 · 0,5 · 1 = **120 bit** ✅

**Zweig – deine Prüfung:** 120 < 3824, also kleiner Zweig (Tabelle) ✅
✏️ *Korrektur: Die Schranke ist 3824 bit, nicht 38224.*

**(b) Quantisierter Zwischenwert – deine Rechnung:**
- 2⁶ < 120 < 2⁷, also 64 < 120 < 128 ✅
- ✏️ *Ergänzt (fehlte):* Daraus folgt ⌊log₂ 120⌋ = 6.
- ✏️ *Ergänzt (fehlte):* n = max(3, 6 − 6) = max(3, 0) = 3, also 2ⁿ = 2³ = 8.
- ✏️ *Ergänzt (fehlte):* N′_info = max(24, 8 · ⌊120/8⌋) = max(24, 8 · 15) = max(24, 120) = **120 bit**.

**(c) TBS – deine Antwort:** „120 steht in der Tabelle → TBS = 120 bit“ ✅
- Kleinster Tabellenwert ≥ N′_info = 120 ist **TBS = 120 bit**.
- ✏️ *Korrektur zur Reihenfolge: Die Tabelle wird mit N′_info durchsucht, nicht mit N_info. Hier ist beides zufällig gleich, weil 120 durch 8 teilbar ist. Bei N_info = 125 bit wäre N′_info = 8 · ⌊125/8⌋ = 8 · 15 = 120 und die TBS 120, nicht 128.*

**(d) Gültigkeitsgrenzen**
Deine Antwort: „Das ist nur ein Lehrbudget und noch kein gültiger Block. Pro RB zählt der Standard höchstens 156 Daten-RE.“
✏️ *Korrektur: Das ist fast wörtlich die Formelkarte. Die 156-RE-Grenze spielt hier keine Rolle, weil N_RE schon vorgegeben ist.* Auf die Aufgabe bezogen:
- ➕ Der 16-bit-CRC kommt zusätzlich dazu. Die Nutzinformation bleibt 120 bit, durch den Codierer gehen 120 + 16 = 136 bit.
- ➕ Die Tabelle gilt nur, weil 120 ≤ 3824 ist. Darüber gilt die Formel des großen Zweigs.
- ➕ Die 120 RE müssen schon nach den Normregeln ermittelt sein (DM-RS und Overhead abgezogen). Ein Fehler dort zieht sich bis zur TBS durch.
- ➕ Die TBS ist eine Größe pro Slot und keine Datenrate. Für die Rate fehlen Wiederholungen (BLER/HARQ), der Zeitanteil und Protokollköpfe.

---

**Formelkarten (Kurzform)**

| Formel | Wann | Einheiten | Falle |
|---|---|---|---|
| N_info = N_RE · Q_m · r · ν | Budget vor der Rundung, Rate-Überschlag R ≈ N_info/T | N_RE ohne Einheit (Daten-RE nach DM-RS, ≤ 156 pro RB), Q_m bit pro Symbol, r ohne Einheit, ν Layer → bit | DM-RS oder Layer doppelt zählen; Q_m mit M verwechseln (16-QAM: Q_m = 4) |
| n = max(3, ⌊log₂ N_info⌋ − 6); N′_info = max(24, 2ⁿ · ⌊N_info/2ⁿ⌋); TBS = kleinster Tabellenwert ≥ N′_info | „exakte“ Blockgröße laut Norm, nur wenn N_info ≤ 3824 bit | bit; n ganzzahlig; ⌊ ⌋ = abrunden | Zweig nicht geprüft; runden statt abrunden; N′_info für die TBS gehalten; Tabelle mit N_info statt N′_info durchsucht; nächstgelegenen statt nächstgrößeren Tabellenwert genommen; CRC (16 bit, über 3824 bit: 24 bit) addiert |
| R ≤ TBS / T_slot | Obergrenze der Rate bei Zuteilung in jedem Slot | bit/s (T_slot = 1/2^µ ms) | ist keine Nutzdatenrate: BLER/HARQ, TDD-Anteil und Header fehlen |
