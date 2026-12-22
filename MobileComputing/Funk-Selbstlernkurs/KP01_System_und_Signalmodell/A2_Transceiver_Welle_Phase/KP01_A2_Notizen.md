### Abschnitt 2 – Folien 10–13: Vom Bit zur Welle – Transceiver, Wellenlänge, Phase

**F1: Warum braucht die Sendeseite einen PA, die Empfangsseite einen LNA?**
→ ✅ **Sender (PA, Leistungsverstärker):** Das Signal ist frisch und sauber und soll nur „laut hinausgerufen“ werden. **Empfänger (LNA, rauscharmer Verstärker):** Er soll nur das Signal hören, ohne zusätzliches Rauschen hinzuzufügen.
- ➕ Sender: laut machen **ohne zu verformen** (Linearität). Empfänger: Das Signal ist **extrem schwach**. Was der erste Verstärker an Rauschen hinzufügt, lässt sich nie wieder entfernen → LNA direkt hinter der Antenne.

**F2: Kamera direkt neben der Antenne kommt sehr stark an, Roboter am Campusrand sehr schwach. Welcher Begriff beschreibt das Problem, und warum?**
→ ✏️ *Korrektur: Antwort fehlte. Gesucht war der* **Dynamikbereich**: der Abstand zwischen lautestem und leisestem Signal, das der Empfänger **gleichzeitig** verarbeiten kann.
- Grenzen: **oben Übersteuerung** (ADC-Höchstwert, nicht-lineare Verstärker), **unten Rauschen** (Eigenrauschen, Rundungsfehler des ADC).
- Beide Signale kommen gleichzeitig an und werden **gemeinsam** digitalisiert; der Messbereich richtet sich nach der lauten Kamera, der leise Roboter geht im Rundungsfehler unter.
- Zahlen: Kamera −30 dBm, Roboter −90 dBm → 60 dB Abstand. Nötig ≈ 6 dB Reserve + 60 dB + 10 dB Abstand des Roboters zum Rauschen = **76 dB**. ADC ≈ 6 dB pro Bit: 8 Bit ≈ 50 dB (Roboter weg), 12 Bit ≈ 74 dB (knapp zu wenig).
- Abhilfe: mehr ADC-Bits (Energie!), **Leistungsregelung** (Kamera sendet leiser), **Filter** vor dem ADC.

**Zwischenfrage: Spielt sich der Transceiver nur auf der Ebene „HF und Kanal“ ab?**
→ Nein, er umfasst **zwei** Ebenen: **Basisband** (digital: Codierung, Modulation, Entzerrung) und **HF** (Mischer, PA, LNA, Filter, Antenne). DAC/ADC bilden die Grenze. Der **Kanal** (Weg durch die Luft) liegt **außerhalb** des Geräts. Die Ebenen darüber entscheiden, welche Bits wann gesendet werden.

**F3: 700 MHz vs. 3,5 GHz: Welches Signal schwingt öfter pro Sekunde?**
→ ✅ 3,5 GHz = 3500 MHz, also schwingt das 3,5-GHz-Signal öfter.
- ➕ 3500 ÷ 700 = **5**, also fünfmal so oft, und die Welle ist fünfmal kürzer (43 cm → 8,6 cm).

**F4: Ein Campusnetz nutzt 28 GHz statt 3,5 GHz. Um welchen Faktor ändert sich die Wellenlänge, und was heißt das für die Antennen?**
→ ✅ λ = c / f:
- 3,5 GHz: λ = 3·10⁸ m/s / (3,5·10⁹ 1/s) ≈ **8,57 cm**
- 28 GHz: λ = 3·10⁸ m/s / (28·10⁹ 1/s) ≈ **1,07 cm**
- Faktor 28 / 3,5 = **8 kleiner** → Antennen nur etwa **1/8 so groß**.
- ✏️ *Korrektur (Schreibweise): Klammern setzen, c / (3,5·10⁹), nicht c / 3,5·10⁹. Zwei Nachkommastellen reichen.*
- ➕ Ein Array ist eine **Fläche**: 8 × 8 = **64-mal so viele** Elemente auf derselben Fläche (Beamforming, Kapitel 8). Preis: Jede kleine Antenne fängt weniger Leistung auf (die Welle wird unterwegs nicht stärker gedämpft), schlechter durch Wände (Kapitel 3).

**F5: Zwei gleich starke Wellen gleicher Frequenz treffen sich: (a) gleiche Phase, (b) halbe Periode Versatz?**
→ ✅ (a) Sie verstärken sich (Berg trifft Berg). (b) Sie löschen sich aus (+1 − 1 = 0).
- ➕ Vollständige Auslöschung nur bei **gleich starken** Wellen; schwächeres Echo → Rest (1 − 0,5 = 0,5).
- ➕ Gewollt bei Noise-Cancelling-Kopfhörern, ungewollt bei Echos von einer Hallenwand.

**F6: Was beschreiben Amplitude und Phase, und warum braucht man zwei Zahlen?**
→ ✅ **Amplitude:** maximaler Ausschlag (Radius des Riesenrads, wie weit die Schaukel schwingt). **Phase:** an welcher Position im Zyklus man gerade ist bzw. gestartet ist. Auch bei gleicher Amplitude und Frequenz ist die Welle ohne Phase nicht eindeutig.
- ➕ Der Schatten (waagerechte Koordinate) allein ist mehrdeutig: Derselbe Wert kommt pro Umdrehung **zweimal** vor (aufwärts und abwärts). Erst die Höhe legt die Position fest → **I** (waagerecht) und **Q** (senkrecht) = „komplexe Samples“ (Folie 11).

**Zwischenfrage: Die Formel auf Folie 13 Stück für Stück**
A·cos(2πft + φ) = Re{A·e^(jφ)·e^(j2πft)}
- A = Amplitude, f = Frequenz, t = Zeit, φ = Phase (Startwinkel); 2πft = gedrehter Winkel (2π = eine Umdrehung = 360°); ω = 2πf heißt Kreisfrequenz.
- φ = 0: Kurve startet oben (cos 0 = 1). φ = π/2: startet bei 0, eine Viertelperiode versetzt.
- Euler: e^(jx) = cos x + j·sin x = Punkt auf dem Einheitskreis beim Winkel x.
- **A·e^(jφ)** = Zeiger (Länge A, Winkel φ); **e^(j2πft)** lässt ihn kreisen; **Re{…}** = waagerechter „Schatten“ = echte Spannung an der Antenne.
- Überlagerung = Zeiger addieren: 1 + 1 = 2 · 1 + e^(jπ) = 1 − 1 = 0 · 1 − 0,5 = 0,5.

#### Formelkarten (Kurzform)
| Formel | Wann | Einheiten | Falle / Grenze |
|---|---|---|---|
| λ = c / f | Wellenlänge → Antennengröße (typ. λ/2), Elementabstand | c = 3·10⁸ m/s, f in Hz → λ in m | Klammern; GHz = 10⁹; gilt im freien Raum (Lichtgeschwindigkeit) |
| s(t) = A·cos(2πft + φ) | eine Schwingung beschreiben | A z. B. in V, f in Hz, φ in rad | φ in rad (π/2 = 90°); Amplitude ≠ Leistung (P ∝ A²) |
| A·cos(2πft + φ) = Re{A·e^(jφ)·e^(j2πft)} | rechnen und überlagern mit Zeigern | Zeiger = zwei Zahlen (I, Q) | Zeiger addieren gilt nur bei **gleicher Frequenz** (kohärent) |
