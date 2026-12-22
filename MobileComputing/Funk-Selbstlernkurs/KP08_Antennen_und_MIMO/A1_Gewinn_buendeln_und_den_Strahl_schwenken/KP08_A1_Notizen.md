### Abschnitt 1 – Folien 181–185: Gewinn bündeln und Strahl schwenken

**F1 (Quiz): Gleiche Platte, 3,5 → 7 GHz. Wie ändert sich der Gewinn in Hauptrichtung?** → **+6 dB ✅**
Doppelte Frequenz → halbe Wellenlänge → λ² wird ein Viertel → G = 4π·A_eff/λ² wird 4-mal so groß → 10·lg 4 = +6 dB.
Fallen: +3 dB (das wäre nur Faktor 2) · +12 dB (20·lg 4 gerechnet, obwohl G ein Leistungsverhältnis ist) · „gar nicht“ (entscheidend ist die Fläche *im Verhältnis zu λ²*, nicht die Fläche allein).

**F2 (Quiz): Abstand 0,9 λ, Strahl auf 30°. Was passiert?** → **Ein zweiter, gleich starker Strahl in eine andere Richtung (Gitterkeule) ✅**, hier bei etwa −38°.
Grund: Bei d > λ/2 tastet das Array den Raum zu grob ab (wie Unterabtastung beim Abtasttheorem).
Fallen: „nur schmaler“ (Nebeneffekt, nicht das Problem) · „20·lg N“ (Gewinn bleibt 10·lg N) · „springt auf 0°“ (die Richtung legt allein die Phasenrampe fest).

**F3 (Rechnen): Roboter bei −25°, 16 Elemente, d = λ/2, f = 3,5 GHz**

*Modellwahl:* ideales lineares Array im Fernfeld, schmalbandig, gleiche Amplituden, gleiche Gesamtleistung → Formelkarten ② und ③.

a) Phasenschritt:
d/λ = 0,5 (direkt aus „Abstand λ/2“), θ₀ = −25°, sin(−25°) ≈ −0,423
Δφ = −2π · 0,5 · sin(−25°) = −π · (−0,423) ≈ **+1,33 rad ≈ +76°**
✏️ *Korrektur zum ersten Versuch: λ = 8,57 cm wird für a) nicht gebraucht, es zählt nur d/λ = 0,5. Und Δφ ist nicht der Richtungswinkel θ₀ = −25°, sondern die Phasenverschiebung von Element zu Element (eine andere Größe). θ₀ wird eingesetzt.*
Vorzeichen-Probe: θ₀ negativ, Minus vor der Formel → Minus mal Minus → Δφ positiv.
Elementphasen n·Δφ für n = 0…3: **0°, 76°, 152°, 228°**
➕ Phasen wiederholen sich alle 360°: 228° ist dasselbe wie −132°.

b) Gewinn in Strahlrichtung: G = 10·lg N = 10·lg 16 ≈ **12 dB** (gegenüber einem Element, bei gleicher Gesamtleistung, in Hauptrichtung)
✏️ *Korrektur zum ersten Versuch: G = 4π·A_eff/λ² ist hier das falsche Modell. Diese Formel gilt für eine Antenne mit bekannter Fläche, und eine Fläche ist nicht gegeben. Für ein Array aus N Elementen nimmt man 10·lg N.*
➕ Strahlbreite ≈ 100°/N ≈ 6°.

c) Plattenbreite: 16 Elemente haben **15 Lücken** (Zaunpfahl-Prinzip) → 15 · d = 15 · (8,57 cm / 2) ≈ **64 cm**
➕ Real etwas breiter, weil die äußeren Elemente selbst Platz brauchen. Plausibel: Im Widget passen bei 60 cm genau 15 Elemente drauf.

d) Gültigkeitsgrenze, konkret auf die Situation bezogen:
**Fernfeld:** Grenze ≈ 2·D²/λ = 2 · 0,64² / 0,086 ≈ **10 m**. Fährt der Roboter näher als etwa 10 m am Mast vorbei, stimmt die einfache Phasenrampe nur noch ungefähr. Hier nicht relevant: Gitterkeulen (d = λ/2) und Schwenkgrenze (−25° liegt weit innerhalb von ±60°).
✏️ *Korrektur: Die erste Antwort war die komplette Liste von der Formelkarte, also zu allgemein. In der Prüfung reicht eine Grenze, die mit einer Zahl auf die Situation bezogen ist.*

**Zwischenfrage: Was ist die Platte, was sind die Elemente, was bewirkt der Abstand?**
- **Platte** = Antennenpanel am Mast (weißer Kasten). Unter der Abdeckung sitzt ein Raster aus vielen kleinen Antennen, in Spalten und Zeilen, dadurch schwenkbar nach links/rechts **und** oben/unten.
- **Element** = eine dieser Einzelantennen (bei 3,5 GHz wenige cm groß). Jedes bekommt sein Signal **einzeln mit eigener Phase**, nur so ist die Phasenrampe möglich.
- **Abstand d** (bei gleicher Zahl Elemente):
  - zu eng (d < λ/2) → Array kurz → breiter Strahl, Elemente koppeln
  - d = λ/2 → längstes Array mit nur einer Hauptkeule (Faustregel)
  - zu weit (d > λ/2) → beim Schwenken eine zweite, gleich starke Keule (Gitterkeule)
- Bei **fester Plattenbreite** bringt ein Abstand unter λ/2 keinen schmaleren Strahl, sondern nur mehr Elemente (mehr Hardware).
  ✏️ *Korrektur zu meiner Erklärung im Chat: Der Gewinn steigt dabei **nicht** um 3 dB. Das Lehrmodell 10·lg N gilt nur bis d = λ/2. Darunter koppeln die Elemente, und der Gewinn hängt praktisch nur von der Plattenbreite ab (≈ wie bei λ/2).*

**Zwischenfrage: Warum ist Δφ ≠ −25°?** → θ₀ ist die **Richtung** des Strahls (Eingabe), Δφ die **Phasenverschiebung pro Element** (Ergebnis). Zwei verschiedene Größen, beide in Grad.

#### Formelkarten A1 (Kurzform)

| Formel | Wann | Einheiten | Falle |
|---|---|---|---|
| G = 4π·A_eff/λ² | Gewinn **einer** Antenne mit bekannter Fläche | A in m², λ in m; dBi = 10·lg G | cm/m mischen; 20·lg statt 10·lg; Gewinn ≠ Verstärkung (Energie nur umverteilt) |
| Δφ = −2π·(d/λ)·sin θ₀ | Phasenschritt für Wunschrichtung θ₀ | d/λ ohne Einheit; θ₀ ab Lot; Ergebnis rad → ·180/π | Winkel ab Platte statt ab Lot; DEG/rad; Δφ mit θ₀ verwechseln |
| AF(θ) = Σ wₙ·e^(j2πn·d·sinθ/λ); Gewinn Hauptrichtung = 10·lg N | Wie stark strahlt das Array in Richtung θ; Gewinn eines Arrays | N Elemente, gleiche Gesamtleistung | 20·lg N nur bei N-facher Gesamtleistung; d > λ/2 → Gitterkeulen; gilt nur bis d = λ/2 |

Faustregeln: Strahlbreite ≈ 100°/N (bei λ/2, geradeaus) · d ≤ λ/2 · Fernfeld ab ≈ 2·D²/λ · Schwenken sinnvoll bis ≈ ±60°.
Grenzen des Modells: Fernfeld, schmale Bandbreite (feste Phase gleicht Laufzeit nur bei einer Frequenz aus), ideale ungekoppelte Elemente, Lehrmodell statt Messung.
