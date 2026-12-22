### Abschnitt 4 – Folien 92–94: Pulsformung und Bandbreite

**F1: Was unterscheidet das Nyquist-Kriterium für ISI-Freiheit vom Abtasttheorem?**
→ ✅ Das Nyquist-Kriterium verlangt, dass alle anderen Pulse an den Symbolabtastzeitpunkten null sind. Das Abtasttheorem verlangt eine Abtastrate über dem Doppelten der höchsten Frequenz.
- Falle „beide sagen dasselbe“: Das Abtasttheorem regelt die Rekonstruktion eines Signals, das Nyquist-Kriterium die Pulsform.
- Falle „Pulse dürfen sich nie überlappen“: Sie dürfen überlappen, nur an den Abtastzeitpunkten der anderen Symbole müssen sie null sein.
- Falle „nur für QAM bzw. QPSK“: Beides gilt unabhängig von der Modulation.

**F2: Was passiert bei fester Symbolrate, wenn man α von 0,25 auf 0 verkleinert?**
→ ✅ Die Bandbreite sinkt um 20 % (von 1,25·R_s auf R_s). Dafür klingt der Puls (sinc) lange nach, und ein Timingfehler erzeugt mehr ISI.
- Falle „Bandbreite sinkt und das Signal wird robuster“: Es ist ein Tausch, kein Gratisgewinn.
- Falle „Bandbreite verdoppelt sich“: Das Rechteckspektrum ist das schmalste, nicht das breiteste.
- Falle „ISI an den exakten Abtastzeitpunkten“: Bei exaktem Timing ist die ISI auch für α = 0 null.

**F3: Kanal B = 20 MHz, α = 0,35. a) Größte Symbolrate? b) Codierte Bitrate mit 64-QAM? c) Grenzen?**
→ a) R_s,max = B/(1 + α) = 20·10⁶ Hz / 1,35 ≈ **14,8·10⁶ Sym/s = 14,8 Msym/s**
  ➕ Auf etwa 3 Stellen runden, die Formel ist nur ein „≈“. Plausibel, weil der Wert knapp unter 20 Msym/s liegt: Die Flanke kostet Bandbreite.
→ b) R_coded = R_s · log₂ 64 = 14,8·10⁶ Sym/s · 6 bit/Symbol ≈ **88,9·10⁶ bit/s = 88,9 Mbit/s** (codiert)
→ c) Grenzen:
  - Code-Rate und Fehlerrate (BLER) sind nicht enthalten, also ist das nicht der Goodput.
  - Mehrwegeechos im Kanal verschmieren die Pulse und erzeugen trotzdem ISI.
  - ➕ **Timing:** Ein Taktversatz erzeugt ISI, denn das Nyquist-Kriterium gilt nur am exakten Abtastzeitpunkt.
  - ➕ **SNR:** 64-QAM braucht etwa 6 dB mehr als 16-QAM. Am Campusrand wählt die Linkadaption eventuell eine kleinere Modulation.
  - ➕ **Overhead** (Referenzsignale, Steuerung) und **reale Filter**: endliche Filterlänge, etwas Spektrum außerhalb, daher das „≈“.

#### Formelkarten (Kurzform)
| Formel | Wann | Einheiten | Falle |
|---|---|---|---|
| Nyquist-ISI-Kriterium: andere Pulse an den Abtastzeitpunkten = 0 | Erzeugt eine Pulsform ISI? | – | ≠ Abtasttheorem; gilt für die Gesamtkette (Sender + Empfänger), exaktes Timing, ohne Mehrwege |
| B_RF ≈ (1 + α)·R_s ↔ R_s,max = B/(1 + α) | Bandbreite aus Symbolrate oder größte Symbolrate bei festem Kanal | R_s in Sym/s → B in Hz; α ohne Einheit (0…1) | B ist die Funkbandbreite (beide Seiten), im Basisband ±(1+α)R_s/2; α ist kein Prozentwert |
| Roll-off α: klein = schmal, aber timingempfindlich; groß = breit, aber robust | Pulsform auswählen | – | α = 0 ist praktisch nicht baubar; typisch 0,2–0,35 |
