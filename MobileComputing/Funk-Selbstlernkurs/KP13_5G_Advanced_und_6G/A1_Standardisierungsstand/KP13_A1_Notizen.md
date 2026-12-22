### Abschnitt 1 – Folien 313, 314, 321, 323 (+ Begriffe 317, 322): Standardisierungsstand

*Wie vereinbart ohne Rechenaufgabe; Check nur als Quiz. Im Abschnitt gab es keine Zwischenfragen.*

**F1: Im November 2026 sagt ein Anbieter: „Unser Campusnetz ist 6G-fähig, Lieferung 2027.“ Wie ordnest du das ein?**
- ✅ Eine normative 6G-Spezifikation kommt frühestens mit Release 21 (Plan: Functional Freeze 12/2028, ASN.1/OpenAPI-Freeze 03/2029). 2027 kann es höchstens ein Vorstandard oder ein Testsystem sein.
- ✗ „Stimmt, Release 20 enthält 6G“: Die 6G-Spur in Release 20 liefert nur Studien, also technische Berichte und keine Norm.
- ✗ „Stimmt, ITU-R M.2160 hat IMT-2030 schon 2023 festgelegt“: M.2160 legt Ziele und Szenarien fest, aber keine Technik.
- ✗ „6G ist nicht für Campusnetze vorgesehen“: Dafür gibt es keine Grundlage. Das Problem ist der Zeitpunkt, nicht der Einsatzort.

**F2: Im Datenblatt eines Campus-Routers steht „Release 18 (5G-Advanced)“. Was folgt daraus?**
- ✅ Der Router bezieht sich auf den Stand von Release 18. Welche Funktionen er wirklich kann und ob die Basisstation sie freischaltet, musst du getrennt prüfen.
- ✗ „Alle Funktionen aus Release 18 sind nutzbar“: Viele Funktionen sind optional. Die Release-Nummer garantiert keine einzelne Funktion.
- ✗ „Er kann schon 6G-Funktionen“: 5G-Advanced bereitet 6G vor, ist aber kein 6G.
- ✗ „Er ist automatisch ein RedCap-Gerät“: RedCap ist eine eigene Geräteklasse. Das muss im Datenblatt stehen.

**F3: Was unterscheidet den Functional Freeze vom ASN.1/OpenAPI-Freeze?**
- ✅ Beim Functional Freeze stehen Funktionen und Abläufe fest. Beim ASN.1/OpenAPI-Freeze steht die bitgenaue Codierung der Nachrichten und Schnittstellen fest. Erst danach können Hersteller kompatibel implementieren.
- ✗ „Zwei Namen für denselben Termin“: Bei Release 21 liegen laut Plan drei Monate dazwischen (12/2028 → 03/2029).
- ✗ „Der ASN.1-Freeze kommt zuerst“: Die Reihenfolge ist umgekehrt. Erst der Bauplan, dann die Norm für Stecker und Schrauben.
- ✗ „OpenAPI legt die Bits auf der Luftschnittstelle fest“: OpenAPI beschreibt HTTP-Schnittstellen im Kern (SBA-Dienste). Die Funknachrichten (z. B. RRC) sind in ASN.1 beschrieben.

**F4: Welche drei IMT-2030-Szenarien sind gegenüber 5G neu?**
- ✅ Ubiquitous Connectivity, AI and Communication, Integrated Sensing and Communication.
- ✗ „Immersive, Hyper Reliable Low Latency, Massive“: Das sind die Weiterentwicklungen von eMBB, URLLC und mMTC.
- ✗ Die gemischten Antworten enthalten jeweils eine Weiterentwicklung (Hyper Reliable Low Latency bzw. Massive).

➕ *Quiz-Ergebnisse sehe ich nicht. Wenn eine Frage unklar war, ergänze ich das hier.*

---

**Begriffskarten in Kurzform**

| Begriff | Was es ist / wann ich es brauche | Woran erkennen | Falle / Grenze |
|---|---|---|---|
| Release | Paket von 3GPP-Spezifikationen; Rel-18/19 = 5G-Advanced, Rel-20 = 5G-Advanced + 6G-Studien (nur Berichte), Rel-21 = erste 6G-Norm (Plan) | Versionsnummer vX.Y.Z, X = Release | Release-Nummer ≠ Funktion im Gerät |
| Freeze (eingefroren) | danach nur noch Fehlerkorrekturen; Rel-19 eingefroren 12/2025 | 3GPP-Release-Plan | Plantermin ≠ Liefertermin |
| Functional Freeze | Funktionen und Abläufe stehen fest (Rel-21: Plan 12/2028) | – | allein noch nicht implementierbar |
| ASN.1 / OpenAPI-Freeze | bitgenaue Codierung von Protokollnachrichten (ASN.1) und Kern-Schnittstellen (OpenAPI) steht fest (Rel-21: Plan 03/2029) | – | erst danach kompatible Produkte möglich |
| ITU / ITU-R | UN-Fernmeldeunion bzw. ihr Funksektor; legt die Rahmen für Mobilfunkgenerationen fest | Empfehlungen „ITU-R M.xxxx“ | Rahmen ≠ technische Spezifikation |
| IMT-2030 (M.2160) | 6G-Rahmen mit sechs Szenarien: 3 weiterentwickelt (Immersive ← eMBB, HRLLC ← URLLC, Massive ← mMTC), 3 neu (Ubiquitous, AI and Communication, ISAC) | – | Ziel ≠ Nachweis |

**Faustregel fürs Campusnetz:** Es gibt drei getrennte Ampeln: Standard fertig? Gerät kann es? Netz schaltet es frei? Nutzbar ist eine Funktion erst, wenn alle drei grün sind.
**Grenze:** Die Termine entsprechen dem Planungsstand von Oktober 2026. Den aktuellen Stand immer mit Release, Version und Abrufdatum belegen.
