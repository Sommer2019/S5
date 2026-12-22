### Abschnitt 3 – Folien 168–170 + 179–180: Synchronisation in Zeit und Frequenz (Timing Advance, Frequenzversatz/ICI, FDD/TDD)

**Kernidee:** Ein gemeinsames OFDMA-Raster funktioniert nur, wenn alle Signale zur richtigen Zeit (Ankünfte innerhalb des CP) und auf der richtigen Frequenz (Träger auf dem FFT-Raster) ankommen. Zeit: Timing Advance, TDD-Schutzzeit, synchrone Nachbarzellen. Frequenz: normierter Versatz ε → gemeinsame Drehung + ICI.

**Begriffe**
- **Timing Advance (TA):** Zeitvorlauf; das Endgerät sendet um den Rundlauf 2d/c früher, nach Vorgabe des Netzes. Restfehler verbrauchen die zeitliche Toleranz.
- **ICI (Intercarrier Interference):** Übersprechen zwischen Unterträgern durch verletzte Orthogonalität.
- **FDD:** Uplink und Downlink gleichzeitig auf getrennten Frequenzen; braucht Frequenzpaar, Duplexabstand, Filter.
- **TDD:** Uplink und Downlink abwechselnd auf demselben Träger; Aufteilung an die Last anpassbar; braucht Schutzzeit G und synchrone Nachbarzellen.
- **Cross-Link-Interferenz:** Ein Mast sendet Downlink, während der Nachbar-Mast Uplink hört (unsynchronisiertes TDD).

**F1: Sensor 750 m vom Mast – wie viel Timing Advance?**
✅ 5 µs – der Rundlauf 2d/c = 2 · 750 m / (3·10⁸ m/s).
- Falle „2,5 µs (d/c)“: nur der einfache Weg; der Uplink richtet sich nach dem schon verspäteten Downlink → Hin- und Rückweg.
- Falle „5 ms“: Präfixfehler (ms statt µs).
- Falle „gar nicht, der CP fängt das ab“: CP (2,34 µs bei 30 kHz) ist zu kurz und eigentlich für die Echos da.

**F2: Was bewirkt ein kleiner Frequenzversatz ε nach der FFT?**
✅ Eine gemeinsame Drehung (mit Piloten korrigierbar) und Übersprechen zwischen den Trägern (ICI), das nach der Drehkorrektur bleibt.
- Falle „nur Drehung, Piloten korrigieren alles“: Die ICI bleibt.
- Falle „nur Übersprechen, keine Drehung“: Die Drehung ≈ 360°·ε pro Symbol gibt es sehr wohl.
- Falle „immer Verschiebung auf den Nachbarträger“: Bin-Verschiebung nur beim ganzzahligen Anteil von ε.

**F3: Unsynchronisierte TDD-Nachbarzellen – was ist das Problem?**
✅ Cross-Link-Interferenz: Der starke Nachbar-Mast überdeckt die schwachen Uplink-Signale unserer Endgeräte.
- Falle „Schutzzeit fängt beliebige Versätze ab“: G deckt nur Laufzeit und Umschalten ab, keinen Rahmenversatz.
- Falle „nur die Geräte des Nachbarn betroffen“: Gestört wird gerade unser hörender Mast (und umgekehrt).
- Falle „genauso bei FDD“: Bei FDD liegen DL und UL auf verschiedenen Frequenzen.

**Aufgabe (eigene Rechenaufgabe): Roboter 60 m, Kamera 900 m, Δf = 30 kHz, T_CP ≈ 2,34 µs, f_c = 3,5 GHz**

- **Modellwahl a/b:** Laufzeitmodell τ = d/c, nur direkter Pfad (Freiraum, keine Echos).
- **Modellwahl c:** ➕ konstanter Frequenzversatz; ICI-Näherung über sinc² bei gleich belegten Trägern; ohne Rauschen, ohne Mehrweg, Versatz nicht korrigiert. ✏️ *Korrektur: Modellwahl für c fehlte.*

**a) Ankunftsversatz ohne Vorlauf**
- Roboter: 2d/c = 2 · 60 m / (3·10⁸ m/s) = 0,4 µs
- Kamera: 2d/c = 2 · 900 m / (3·10⁸ m/s) = 6 µs
- Versatz zwischen den Geräten: 6 µs − 0,4 µs = **5,6 µs > 2,34 µs → passt nicht ins Präfix** → Symbole überlappen im FFT-Fenster.
  ✏️ *Korrektur: Nicht jedes Gerät einzeln mit dem CP vergleichen (2,34 − 0,4 bzw. 2,34 − 6), sondern den Abstand der Ankünfte. Der Mast richtet sein FFT-Fenster aus; Geräte bei 900 m und 950 m lägen z. B. nur 0,33 µs auseinander und würden passen.*
  ➕ Begriff: Ohne Vorlauf ist 2d/c die Ankunftsverzögerung; „TA“ heißt es erst als eingesetzter Vorlauf.

**b) Vorlauf der Kamera**
- TA_Kamera = 2d/c = **6 µs** ✅ ➕ Jedes Gerät bekommt seinen eigenen TA (Roboter 0,4 µs).

**c) Frequenzversatz der stehenden Kamera, 0,5 ppm**
- Frequenzfehler = 0,5 · 10⁻⁶ · 3,5·10⁹ Hz = 1750 Hz (Doppler = 0, Kamera steht)
- ε = 1750 Hz / 30·10³ Hz ≈ **0,058** ✅
- Drehung pro Symbol ≈ 360° · 0,058 ≈ **21°** ✅ (mit Piloten korrigierbar)
- sinc(ε) = sin(π·ε)/(π·ε): π · 0,0583 = 0,1833 rad → sin(0,1833) = 0,1823 → sinc ≈ 0,9944 → sinc² ≈ **0,989**
- ICI ≈ 1 − 0,989 = **0,011** ✏️ *Korrektur: erst 0,9996 (Taschenrechner auf DEG), dann 0,00113 (π vergessen, sin(ε)/ε). Probe: ε = 1 muss sinc = 0 ergeben.*
- EVM_ICI ≈ √(0,011 / 0,989) ≈ **10,6 %** ✏️ *Korrektur: nicht 57,3 bzw. 3,37 %; Einheit immer dazuschreiben.*
- **Bewertung:** 10,6 % < 12,5 % → reicht für 16-QAM, aber > 8 % → **nicht für 64-QAM**. Für 64-QAM muss der Versatz korrigiert werden.
  ➕ Plausibilität: ε ≈ 0,06 kann nicht 99,96 % der Leistung vernichten; im Widget lag ε ≈ 0,07 bei etwa 13 % EVM.
  ➕ **Woher 12,5 % / 8 %?** EVM-Grenzwerte aus KP5: 3GPP-Anforderung an die Sendequalität der Basisstation (16-QAM 12,5 %, 64-QAM 8 %), hier als Maßstab. Alle Fehlerquellen (Rauschen, Kanalschätzung, ICI, Verstärker) addieren sich quadratisch – ICI allein darf das Budget nicht aufbrauchen.

- **Gültigkeitsgrenzen** ✏️ *Korrektur: fehlten in der Antwort, gehören dazu:*
  ➕ a/b: Nur der direkte Pfad – Echos brauchen zusätzlich CP, Ankunftsversatz und Verzögerungsspreizung teilen sich die 2,34 µs. Restfehler des TA verbrauchen Toleranz; bei Bewegung muss der TA nachgeführt werden.
  ➕ c: Konstanter Versatz ohne Phasenrauschen; sinc²-Näherung setzt gleich belegte Träger voraus; ohne Rauschen, Mehrweg und Doppler; in der Praxis synchronisiert sich das Endgerät am Downlink und korrigiert den Großteil des Versatzes – nur ein Rest bleibt.

**Formelkarten (Kurzform)**

| Formel | Wann | Einheiten | Falle |
|---|---|---|---|
| τ = d/c, TA = 2d/c | Vorlauf; passen die UL-Ankünfte ins CP? | d in m, c = 3·10⁸ m/s → s (µs); 300 m ≙ 1 µs | Rundlauf (2d/c), nicht d/c; Abstand der Ankünfte mit T_CP vergleichen, nicht jedes Gerät einzeln; µs ≠ ms |
| ε = (ppm·10⁻⁶·f_c + f_D) / Δf | normierter Frequenzversatz | f_c, f_D, Δf in Hz; ppm = 10⁻⁶ | ppm ≠ % ≠ 10⁻³; Hz/kHz nicht mischen; größeres Δf → kleineres ε; ganzzahliger Anteil = Bin-Verschiebung |
| Drehung ≈ 360°·ε·(N+N_CP)/N | Phasenlauf pro OFDM-Symbol | ε ohne Einheit → Grad | Drehung mit Piloten korrigierbar, ICI nicht |
| sinc²(ε), ICI ≈ 1 − sinc²(ε), EVM ≈ √(ICI/(1−ICI)) | Reicht der Versatz für die Modulation? | sinc(x) = sin(πx)/(πx), **Bogenmaß** | DEG-Modus; π vergessen (Probe: ε = 1 → 0); Leistung sinc² vs. Amplitude sinc; Näherung ohne Rauschen |
| G ≥ 2·d_max/c (+ Umschaltzeit) | Reicht die TDD-Schutzzeit? | d in m → µs; Symbol bei 30 kHz ≈ 35,7 µs | FDD braucht keine G, aber Frequenzpaar/Filter; unsynchrone Nachbarn → Cross-Link, egal wie lang G |
