### Abschnitt 4 – Folien 114–116, 121–122, 117–120: CRC, HARQ, CQI/AMC und Goodput

**F1 (Quiz): Welche Aufgabe hat die CRC im HARQ-Ablauf?**
→ ✅ **Sie prüft, ob der decodierte Block fehlerfrei ist, und entscheidet damit über ACK oder NACK.**
- Falle „korrigiert Restfehler“: Die CRC erkennt nur, korrigieren tut der Kanaldecoder (LDPC).
- Falle „liefert den CQI“: Der CQI kommt aus Kanalmessungen.
- Falle „kombiniert Softinformation“: Das macht der HARQ-Empfänger mit seinem Soft-Puffer.

**F2 (Quiz): 16-QAM (r = 0,75, BLER = 0,10) gegen 64-QAM (r = 0,50, BLER = 0,20). Welches Schema liefert mehr Goodput?**
→ ✅ **16-QAM:** 4 · 0,75 · 0,9 = **2,7** gegen 6 · 0,5 · 0,8 = **2,4** Informationsbit/Symbol.
- Falle „64-QAM, weil mehr Punkte“: Mehr Modulation ist nicht automatisch mehr Goodput, die BLER gibt den Ausschlag.
- Falle „beide gleich (je 3)“: Das gilt nur ohne Fehler (log₂M · r); die BLER ist vergessen.
- Falle „64 · 0,5 · 0,8 = 25,6“: Hier wurde M statt log₂M eingesetzt.

**F3 (Begründung, Folie 103/115): Wann ist mehr Redundanz von Anfang an besser als eine spätere Wiederholung?**
→ *(nicht beantwortet, Musterantwort)*
➕ **Mehr Redundanz sofort** (niedrigere Code-Rate) ist besser, wenn …
  - die **Frist knapp** ist (Fahrbefehl, Steuerung, URLLC) und keine Zeit für eine Rundreise bleibt,
  - die Rundreise (Senden → Prüfen → ACK/NACK → erneut senden) **lang** ist,
  - der Kanal **dauerhaft schlecht** ist, also Fehler häufig wären und man ohnehin oft wiederholen müsste.
➕ **Spätere Wiederholung** (HARQ) ist besser, wenn …
  - Fehler **selten** und sporadisch auftreten und die Frist Luft lässt: Redundanz kostet nur dann etwas, wenn sie gebraucht wird.
  - Eine niedrige Code-Rate kostet dagegen **immer** Datenrate, auch wenn gar kein Fehler kommt.
➕ In der Praxis kombiniert man beides: Die Linkanpassung zielt auf eine moderate BLER beim ersten Versuch (≈ 10 %), HARQ mit Soft Combining fängt den Rest ab.

**F4 (Folienaufgabe 117–120): Unabhängige Fehlversuche mit p = 0,1, unbegrenzt viele Wiederholungen, gleich lange Versuche mit gleicher Informationsmenge. Mittlere Zahl der Versuche? Goodput-Anteil?**

1. p = 0,1 (Fehlerwahrscheinlichkeit), q = 1 − p = **0,9** (Erfolgswahrscheinlichkeit pro Versuch).
2. **Modell:** Lehrmodell mit unabhängigen Versuchen, gleicher Dauer und gleicher Informationsmenge.
   ➕ Genauer: **geometrische Verteilung** (Versuche bis zum ersten Erfolg), unbegrenzte Wiederholungen, **kein Combining** (jeder Versuch hat dasselbe p).
3. E[N] = 1/(1 − p) = 1/0,9 ≈ **1,11 Versuche** ✏️ *Korrektur: auf 2 Nachkommastellen runden statt 1,11111.*
   ➕ Plausibilität: E[N] ≥ 1, weil mindestens ein Versuch nötig ist. Nur 11 % mehr, weil nur jeder zehnte Versuch scheitert. 100 Pakete brauchen im Mittel ≈ 111 Versuche.
4. G/G_ideal = 1/E[N] = **0,9 = 90 %**
   ➕ Begründung: Jeder Versuch kostet dieselbe Zeit, also braucht ein Paket im Mittel das 1,11-Fache der idealen Zeit.
   ➕ Das entspricht dem Faktor (1 − BLER) in der AMC-Formel.
5. **Gültigkeitsgrenzen:** einfaches Wiederholungsmodell mit den festen Werten der Aufgabe. ✏️ *Korrektur: zu allgemein, konkret ist zu nennen:*
   - **Soft Combining:** Spätere Versuche scheitern seltener als p → weniger Versuche, Goodput > 90 %.
   - **Abbruchgrenze/Frist:** Nach der Höchstzahl gehen Pakete verloren → Rest-Fehlerrate.
   - **Wartezeiten:** Rundreise und ACK/NACK-Verzögerung kosten zusätzliche Zeit → höhere Latenz.
   - **Korrelierte Fehler** (z. B. Roboter hinter Regal): Die Unabhängigkeit ist verletzt, Wiederholungen scheitern öfter.
   - **Signalisierungs-Overhead** von ACK/NACK ist nicht enthalten.

---

#### Formelkarten (Kurzform)

| Formel | Wann | Einheiten | Falle |
|---|---|---|---|
| BLER = fehlerhafte Blöcke / alle Blöcke | Häufigkeit von NACK | Bruch (0,1), nicht „10“ | BLER ≠ Bitfehlerrate; 1. Versuch vs. Rest-BLER nach HARQ |
| G ≈ R_Ressourcen · log₂M · r · (1 − BLER) | Modulations- und Codierschemata vergleichen (AMC) | R in Symbolen/s, log₂M in bit/Symbol → bit/s | M statt log₂M; Code-Rate vergessen; Lehrmodell ohne Combining/Overhead |
| Soft Combining: Chase (Energie/LLRs addieren, 2 Kopien ≈ +3 dB), Incremental Redundancy (neue Prüfbits, niedrigere wirksame Rate) | Wiederholung nach NACK | – | kostet Zeit (Rundreise), Speicher, Ressourcen; Frist begrenzt die Versuche |
| E[N] = 1/(1 − p); G/G_ideal = 1/E[N] = 1 − p | mittlere Versuche bei unabhängigen Fehlversuchen | p als Bruch | p = Fehler-, nicht Erfolgswahrscheinlichkeit; nur ohne Combining, Abbruch und Wartezeit |
| CQI | Rückmeldung für die Linkanpassung | quantisierter Index | keine SNR-Skala, keine garantierte Rate; Scheduler berücksichtigt mehr |
