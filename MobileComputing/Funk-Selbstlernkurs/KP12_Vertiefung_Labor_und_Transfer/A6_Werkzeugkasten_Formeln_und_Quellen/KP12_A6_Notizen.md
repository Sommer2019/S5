### Abschnitt 6 – Folien 310–312: Werkzeugkasten – Formeln mit Gültigkeitsgrenzen und Quellenweg

**Q1 (Quiz): C = 20 MHz · log₂(1 + 15) = 80 Mbit/s bei SNR = 15 dB – was ist falsch?**
→ ✅ **Das SNR muss linear eingesetzt werden** (15 dB = 10^(15/10) ≈ 31,6). Richtig ist C = 20 MHz · log₂(32,6) ≈ **100,6 Mbit/s**.
- „Nichts falsch“ ist falsch: Die dB-Zahl wurde als lineares SNR eingesetzt.
- „20·lg statt log₂“ ist falsch: Shannon nutzt log₂.
- „Bandbreite in dB“ ist falsch: B geht linear in Hz ein.

**Q2 (Quiz): Welche Quellenangabe reicht für einen exakten Tabellenwert?**
→ ✅ **„TS 38.214 v18.4.0, Abschnitt 5.1.3.2, Tabelle 5.1.3.2-1, abgerufen am 17.11.2026“**, alle vier Bausteine.
- „Laut 3GPP-Standard“ ist falsch: kein Dokument genannt.
- „TS 38.214 + Titel“ ist falsch: Die Version fehlt, und Tabellen können sich ändern.
- „Wikipedia“ ist falsch: keine Primärquelle für exakte Werte.

**Q3 (Quiz): Was bedeutet „v18.4.0“?**
→ ✅ **Release 18; 4 = technische Überarbeitung; 0 = redaktionelle Korrektur.** Ein Release bündelt viele Dokumente, jedes hat eine eigene Version.
- „2018, Kapitel 4“ ist falsch: Das ist keine Jahreszahl.
- „18. Version von Release 4“ ist falsch: Die Reihenfolge ist vertauscht.
- „Seite 18, Abschnitt 4.0“ ist falsch: Das ist keine Fundstelle im Dokument.

✏️ *Tippfehler in meiner Quiz-Erklärung zu Q3: „bindelt“ statt „bündelt“.*

---

**Eigene Anwenden-Aufgabe: Drei Aussagen aus dem Planungsteam prüfen**
(Fundstellen zur Auswahl: TS 38.211 §5.1 Modulation Mapper; TS 38.211 §5.3.1 OFDM-Basisbandsignal/CP; TS 38.214 §5.1.3.2 TBS; Tse/Viswanath Kap. 5 Kapazität; 3GPP-Dokumente in v18.4.0, abgerufen am 17.11.2026)

**Aussage 1: „Ein 64-QAM-Symbol trägt 6 Informationsbits.“**
- Deine Rechnung: m = log₂ M = log₂ 64 = **6 Bits** ✅ (das sind codierte Bits)
- Deine Antwort: zuerst „ja“, dann begründet: „Ein 64-QAM-Symbol trägt 6 Bits; ob das Informationsbits sind oder nicht (welcher Teil), kann ich ohne Code-Rate nicht sagen.“ ✅ Die Begründung ist richtig.
- ✏️ *Korrektur zur Bewertung:* Die Aussage ist **falsch**. In NR wird immer kanalcodiert (r < 1, höchste 64-QAM-Code-Rate ≈ 0,93). Also sind die Informationsbits = 6 · r **< 6**, z. B. bei r = 0,65: 6 · 0,65 ≈ 3,9. Sie würde nur ohne Kanalcodierung (r = 1) stimmen.
- Grenze: m zählt codierte Bits; Information erst nach × r.
- Quelle: TS 38.211 v18.4.0, Abschnitt 5.1 (Modulation Mapper), abgerufen am 17.11.2026; für die Code-Rate TS 38.214 v18.4.0, Abschnitt 5.1.3.1 (MCS-Tabellen).

**Aussage 2: „Präfix 2,3 µs reicht, das längste Echo kommt nach 1,5 µs – alle Roboter sind also sicher.“**
- Deine Rechnung: N_CP ≥ L_h − 1, in Zeit T_CP ≥ τ_max: 2,3 µs > 1,5 µs, für diesen Fall ja ✅
- Deine Grenze: Ob das direkt auf alle Roboter verallgemeinert werden kann, ist fraglich, es könnte an anderen Stellen noch längere Echos geben. ✅
- ➕ Bewertung: **nur eingeschränkt richtig**, das zu starke Wort ist „alle sicher“.
- ➕ Das Präfix teilt sich mit den Laufzeitunterschieden der Geräte (Timing Advance). Es bleiben nur 2,3 µs − 1,5 µs = 0,8 µs Puffer.
- ➕ „Sicher“ gilt nur für die Echos (ISI). Frequenzversatz, Rauschen und Last sind nicht abgedeckt.
- Quelle: TS 38.211 v18.4.0, Abschnitt 5.3.1 (OFDM-Basisbandsignal, CP-Längen), abgerufen am 17.11.2026.

**Aussage 3: „Mit 40 statt 20 MHz verdoppelt sich die Uplink-Rate.“** (feste Leistung, 15 dB bei 20 MHz)
- Deine Antwort: **Nein** ✅
- Deine Rechnung:
  - Formel: C = B · log₂(1 + SNR)
  - C₁ = 20 MHz · log₂(1 + 10^(15/10)) = 20 MHz · log₂(1 + 31,6) = 20 MHz · log₂(32,6) ≈ **100,6 Mbit/s** ✅
  - C₂ = 40 MHz · log₂(1 + 10^((15 + 10·log₁₀(20/40))/10)) ✅
    - Im Exponenten: 15 dB + 10·log₁₀(0,5) = 15 dB − 3,01 dB ≈ 12 dB (feste Leistung, doppelte Bandbreite → SNR −3 dB)
    - 10^(12/10) ≈ 15,8 → C₂ = 40 MHz · log₂(16,8) ≈ 40 MHz · 4,07 ≈ **162,9 Mbit/s** ✅
- ➕ Faktor: C₂/C₁ = 162,9/100,6 ≈ **1,62 statt 2**.
- Deine Grenze: Das ist eine theoretische Maximalrate, die keine Protokolle, Steuerung, Wiederholungen und CRC berücksichtigt. ✅
- ➕ Zusätzlich: nur AWGN, flacher Kanal, keine Interferenz.
- Quelle: Tse/Viswanath, *Fundamentals of Wireless Communication*, Cambridge University Press 2005, Kapitel 5. Bei einem Buch ersetzt Auflage/Jahr die Version; ein Abrufdatum nur bei einer Online-Fassung.

**(d) Quellenangaben / (e) TBS-Tabelle**
Deine Antwort: „unklare Frage“. *Die Frage war von mir unklar gestellt, daher folgt eine Musterlösung, keine Korrektur.* Die Quellen stehen oben bei den Aussagen.
(e) **TS 38.214 v18.4.0, Abschnitt 5.1.3.2, Tabelle 5.1.3.2-1, abgerufen am 17.11.2026**

---

**Werkzeugkarte (Kurzform)**

| Formel | Wann | Einheiten | Falle | Grenze |
|---|---|---|---|---|
| P_r = P_t + G_t + G_r − Σ L_i | Reicht der Pegel? | dBm, dBi, dB | mW/dBm gemischt | Mittelwerte; kein Schwund und keine Interferenz |
| C = B · log₂(1 + SNR) | Höchstrate? | B in Hz, SNR linear | SNR in dB; altes SNR mit neuer Bandbreite | AWGN; Obergrenze ≠ Nutzrate |
| m = log₂ M | Bits je Symbol | M Punkte | m für Informationsbits gehalten | codierte Bits; Info = m·r |
| Δf = 1/T_u; N_CP ≥ L_h − 1 | Unterträgerabstand; reicht das CP? | s, Taps mit direktem Pfad | Taps falsch gezählt | ideale Sync; CP teilt sich mit TA |
| R ≈ N_RE·Q_m·r·ν / T | Wie viel passt ungefähr hinein? | RE, bit, s | für die exakte TBS gehalten | vor Quantisierung → TBS nach TS 38.214 |

**Begriffe:**
- **3GPP:** Standardisierungspartnerschaft (auch für LTE, 5G, 6G).
- **TS:** Technical Specification.
- **Release:** abgestimmter Stand vieler Dokumente. **Version vX.Y.Z:** X = Release, Y = technisch, Z = redaktionell.
- **Quellenangabe:** Spezifikationsnummer + Version + Abschnitt + Abrufdatum.
- **Quellenweg:** Theorie Tse/Viswanath, TUM-LNT · LTE 36.211, 36.300, 23.401 · NR 38.211, 38.212, 38.214, 38.300 · 5GC/Sicherheit 23.501, 33.501.
