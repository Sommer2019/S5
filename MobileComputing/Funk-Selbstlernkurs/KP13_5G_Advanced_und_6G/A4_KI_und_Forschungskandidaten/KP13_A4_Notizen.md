### Abschnitt 4 – Folien 331–334, 339 (+ RIS von 322, AI/ML von 315): KI im Funknetz und Forschungskandidaten (Sub-THz, RIS, Cell-free)

*Wie vereinbart ohne Rechenaufgabe; Check nur als Quiz. Im Abschnitt gab es keine Zwischenfragen.*

**F1: Nach dem Umbau der Halle wählt die KI-Strahlwahl hinter einem neuen Regal regelmäßig falsche Strahlen. Was ist die Ursache, und was hilft?**
- ✅ Ein Verteilungswechsel: Die Halle passt nicht mehr zu den Trainingsdaten, deshalb irrt das Modell still. Hilfreich sind ein Rückfallverfahren (bei schwachem Pegel klassisch neu schwenken), Überwachung bzw. Validierung und Nachtrainieren mit neuen Messdaten. Das Nachtrainieren kostet Daten, Rechenaufwand, Energie und eine erneute Validierung.
- ✗ „Zu wenig Rechenleistung“: Das Modell bildet die alte Halle ab. Ein schnellerer Server ändert daran nichts.
- ✗ „Lernt automatisch nach, ohne Daten und Prüfung“: Nachlernen braucht neue Daten und eine Validierung.
- ✗ „Strahlschwenk ist ohnehin schlechter“: Der Strahlschwenk findet immer den besten Strahl. Er kostet nur mehr Messungen (9 statt 1).

**F2: Wie beschreibt man einen KI-Einsatz im Funknetz so, dass man ihn prüfen kann (Folie 339)?**
- ✅ Mit Aufgabe, Eingaben, Ausgaben, Betriebsgrenzen und überprüfbarem Nutzen gegenüber einer fairen Vergleichsbasis.
  Beispiel: Strahlwahl / Roboterposition / Strahlindex / nur für die trainierte Halle, mit Rückfall bei schwachem Pegel / Treffer, Overhead und Pegelverlust gegenüber dem Strahlschwenk.
- ✗ „Modellname, Parameterzahl, ‚KI-nativ‘“: Das sagt nichts über den Nutzen im Betrieb.
- ✗ „Trefferquote auf den Trainingsdaten“: Das ist kein Nachweis, denn Verteilungswechsel bleiben unsichtbar.
- ✗ „Release-Nummer“: Spezifiziert heißt nicht nachgewiesen nützlich (vgl. A1: drei Ampeln).

**F3: Um wie viel steigt die Freiraumdämpfung bei gleichem Abstand und gleichem Antennengewinn von 3,7 GHz auf 140 GHz?**
- ✅ ≈ 31,6 dB:
  ΔL_FS = 20·lg(140 GHz / 3,7 GHz) = 20·lg(37,8) ≈ 31,6 dB
- ✗ ≈ 15,8 dB: 10·lg statt 20·lg verwendet.
- ✗ ≈ 38 dB: Den Faktor 37,8 mit dB verwechselt.
- ✗ „Gar nicht“: Diese KP3-Aussage gilt nur bei fester Antennenfläche. Bei gleichem Gewinn steigt die Dämpfung. Bei gleicher Fläche bekommt jede Seite +31,6 dB Gewinn, dafür ist der Strahl nur ≈ 1° breit.

**F4: Welche Aussage zu RIS und Cell-free MIMO ist richtig?**
- ✅ Eine RIS lenkt die Reflexion über steuerbare Elemente, braucht aber Steuerung und Kanalwissen (zwei Teilstrecken). Cell-free macht Nachbarn am Zellrand zu Mitsendern, braucht aber zentrale Verarbeitung, Synchronisation und Kanalwissen aller Zugangspunkte.
- ✗ „RIS verstärkt aktiv wie ein Repeater; Cell-free braucht keine Synchronisation“: Die RIS formt die Reflexion passiv. Cell-free braucht exakte Synchronisation.
- ✗ „Feste Pflichtmerkmale ab Release 21“: Laut Folie 334 sind beides Forschungskandidaten und keine garantierten Pflichtmerkmale.
- ✗ „Keine Zugangspunkte mehr“: Es gibt viele, nur keine festen Zellgrenzen.

➕ *Quiz-Ergebnisse sehe ich nicht. Wenn eine Frage unklar war, ergänze ich das hier.*

➕ *Hinweis zu den Zahlen in den Widgets:* Die Werte sind Lehrmodelle und keine Messwerte. KI-Strahlwahl: neun Strahlen, vereinfachte Geometrie. Sub-THz: Die Hardwaregrenze von ≈ 25 dB ist eine Annahme. Cell-free: idealer Einzelnutzer. Mit vielen Nutzern ist der Gewinn deutlich kleiner.

---

**Formelkarte Sub-THz in Kurzform** *(bekannte Formeln, neu angewendet)*

| Formel | Wann | Einheiten | Falle / Grenze |
|---|---|---|---|
| λ = c/f | Wellenlänge, Elementabstand λ/2 | c = 3·10⁸ m/s, f in Hz → m | 140 GHz: λ ≈ 2,1 mm → tausende Elemente auf 10 × 10 cm |
| L_FS = 32,45 + 20·lg(f/MHz) + 20·lg(d/km) | Dämpfung bei gleichem Antennengewinn | f in MHz, d in km → dB | 20·lg, nicht 10·lg; 3,7 → 140 GHz: +31,6 dB |
| G = 4π·A/λ² | Gewinn **einer** Antenne mit fester Fläche | A in m², λ in m → linear, dann 10·lg | bei gleicher Fläche +31,6 dB je Seite; Strahl ≈ λ/D (≈ 1°) muss genau folgen |
| N = −174 dBm/Hz + 10·lg(B/Hz) + NF | Rauschleistung bei großer Bandbreite | dBm | 100 MHz → 5 GHz: +17 dB Rauschen |
| Grenzen | | | perfekte Ausrichtung und freie Sicht vorausgesetzt; nicht enthalten: Blockade durch Menschen, Phasenrauschen, Wirkungsgrad der Verstärker, Absorption; nutzbares SNR durch Hardware begrenzt |

**Begriffskarten in Kurzform**

| Begriff | Was es ist | Falle / Grenze |
|---|---|---|
| KI / AI | Oberbegriff für daten- oder modellgestützte intelligente Verfahren (KI = AI) | Einsatz immer nach Aufgabe, Eingaben, Ausgaben, Betriebsgrenzen und Nutzen beschreiben |
| ML | Ein Modell passt seine Parameter anhand von Daten an | gilt nur für die Welt der Trainingsdaten |
| Kreislauf | Messdaten → Modell → Vorhersage → Entscheidung → Validierung | ein lernender Regler braucht überprüfbare Betriebsgrenzen |
| Training / Inferenz / Modellpflege | lernen / anwenden / nachtrainieren und neu validieren | alle drei kosten Daten und Energie |
| Verteilungswechsel | Die Betriebsdaten unterscheiden sich von den Trainingsdaten (Umbau, neue Geräte, andere Last) | stille Fehlentscheidungen → Rückfallverfahren nötig |
| Rückfallverfahren | klassisches Verfahren als Sicherheitsnetz (z. B. Strahlschwenk bei schwachem Pegel) | Overhead nur dort, wo es nötig ist |
| THz / Sub-THz | 1 THz = 10¹² Hz; Sub-THz = darunter, ohne feste Grenze | immer die konkrete Trägerfrequenz nennen |
| RIS | steuerbare Oberfläche, lenkt die Reflexion passiv (ähnlich einer Phasenrampe) | kein Verstärker; braucht Steuerung, Kanalwissen über zwei Teilstrecken, Nachführen |
| Cell-free MIMO | viele verteilte Zugangspunkte bedienen ein Gerät gemeinsam | zentrale Einheit, Synchronisation, Kanalwissen, Skalierung |
| Forschungskandidat | Idee mit möglichem Nutzen und eigenem Preis | kein garantiertes 6G-Pflichtmerkmal |
