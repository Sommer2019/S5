### Abschnitt 2 – Folien 315, 316, 318, 319, 320 (+ XR von 317): 5G-Advanced konkret – RedCap, NTN, Energie pro Nutzbit

*Wie vereinbart ohne Rechenaufgabe; Check nur als Quiz. Im Abschnitt gab es keine Zwischenfragen.*

**F1: Ein LEO-Satellit fliegt in 1 200 km Höhe genau über dem Campus. Wie lange braucht das Signal in eine Richtung über den Service Link? (c = 3·10⁸ m/s)**
- ✅ 4 ms: τ = d/c = 1,2·10⁶ m / (3·10⁸ m/s) = 4·10⁻³ s = 4 ms. Bei flachem Winkel wird es mehr, weil die schräge Entfernung länger ist als die Höhe (30° Erhebung: ≈ 2 000 km → ≈ 6,7 ms).
- ✗ 4 µs: Präfixfehler, 10⁻³ s als 10⁻⁶ s gelesen.
- ✗ 8 ms: Das wäre der Rundlauf (TA = 2d/c). Gefragt war eine Richtung.
- ✗ 0,4 ms: Exponentenfehler.

**F2: Warum muss ein Endgerät am Satelliten den Vorlauf (TA) vorab selbst ausrechnen, statt ihn wie in der Campuszelle von der Basisstation zu bekommen?**
- ✅ TA = 2d/c beträgt hier einige Millisekunden (600 km → 4 ms). Das CP bei 30 kHz ist nur ≈ 2,3 µs lang, TA ist also über 1 000-mal länger. Schon die erste Übertragung käme völlig daneben an. Das Gerät rechnet TA aus seiner GNSS-Position und den Bahndaten des Satelliten vor, und die Basisstation korrigiert nur noch den Rest.
- ✗ „Satelliten unterstützen kein Timing Advance“: Doch. Nur reicht das Nachregeln allein nicht aus.
- ✗ „Der Doppler verlängert das CP“: Der Doppler verschiebt die Frequenz. Er betrifft ε und ICI, nicht die Länge des CP.
- ✗ „Das Gateway darf den TA nicht weiterleiten“: Dafür gibt es keine Grundlage.

**F3: Eine Basisstation braucht konstant 100 W und überträgt brutto 200 Mbit/s bei 20 % Blockfehlerrate. Wie groß ist die Energie pro erfolgreichem Nutzbit?**
- ✅ ≈ 0,63 µJ:
  R_erfolgreich = 200 Mbit/s · (1 − 0,2) = 160 Mbit/s
  E_bit = P / R_erfolgreich = 100 W / 160 Mbit/s = 0,625 µJ/bit ≈ 0,63 µJ/bit
  (W/(Mbit/s) = µJ/bit; Kehrwert 1,6 Mbit/J)
- ✗ 0,5 µJ: Die BLER wurde vergessen, gerechnet wurde mit Brutto statt mit erfolgreichen Bits.
- ✗ ≈ 0,63 mJ: Präfixfehler.
- ✗ 1,6 µJ: Das ist der Kehrwert. 1,6 sind Mbit pro Joule, nicht µJ pro Bit.

**F4: Für welchen Campus-Dienst ist RedCap (Release 17) sinnvoll, und was spart es?**
- ✅ Für eine Überwachungskamera mit einigen Mbit/s. Das Gerät braucht weniger Bandbreite (≤ 20 MHz), weniger Antennen (1–2 Rx) und weniger Rechenleistung (≤ 2 Layer). Dadurch ist es billiger, kleiner und sparsamer.
- ✗ „Für die XR-Brille, weil RedCap die Latenz senkt“: Die XR-Brille braucht hohe Rate mit Reserve. RedCap senkt die Latenz nicht.
- ✗ „Für alle Geräte, weil RedCap die Reichweite erhöht“: Weniger Antennen erhöhen die Reichweite nicht, eher ist das Gegenteil der Fall.
- ✗ „Für die Basisstation“: RedCap ist eine Endgeräteklasse und keine Netzfunktion.

➕ *Quiz-Ergebnisse sehe ich nicht. Wenn eine Frage unklar war, ergänze ich das hier.*

➕ *Hinweis zu den Zahlen:* Die Doppler- und Schrägentfernungswerte sind aus der Kreisbahn-Geometrie berechnet, ohne Erdrotation. Die Eckwerte für RedCap und eRedCap sind Größenordnungen. Das Leerlauf- und Schlafmodell im Energie-Widget ist ein ergänztes Lehrmodell. Auf der Folie steht nur das Modell mit konstant 100 W.

---

**Formelkarten in Kurzform**

| Formel | Wann | Einheiten | Falle / Grenze |
|---|---|---|---|
| τ = d/c | Laufzeit der Funkstrecke zum Satelliten (eine Richtung) | d in m (**schräge** Entfernung), c = 3·10⁸ m/s → s | Höhe statt Schrägentfernung; Rundlauf ×2; Feeder Link dazu; ms vs. µs. Nur Ausbreitung, ohne Verarbeitung und Weg zum Kern |
| TA = 2d/c | Vorlauf beim Senden (aus KP7/KP9) | wie oben | NTN: ms ≫ CP (µs) → Vorkompensation aus GNSS-Position + Bahndaten |
| f_D = (v/λ)·cos θ, ε = f_D/Δf | Frequenzverschiebung durch Bewegung des Satelliten | v in m/s, λ = c/f in m → Hz | km/s nicht umgerechnet, λ in cm; f_D wandert beim Überflug von + nach −. GEO: ≈ 0 Doppler, aber > 0,5 s Rundlauf |
| E_bit = E_gesamt/N_erfolgreich = P/R_erfolgreich | Energieeffizienz vergleichen | P in W, R in Mbit/s → µJ/bit; Kehrwert Bit/J | R_erfolgreich = R·(1 − BLER); Lastprofil, Leerlauf und Schlafzustände nennen; mehr spektrale Effizienz spart nur bei mehr Verkehr. Folienkurve = Lehrmodell mit konstant 100 W |

**Begriffskarten in Kurzform**

| Begriff | Was es ist | Falle / Grenze |
|---|---|---|
| 5G-Advanced (Rel-18/19) | vier Arbeitsfelder: MIMO und Mobilität; Energiesparen und einfachere Endgeräte; KI/ML; NTN, Positionierung und industrielle Dienste | Release-Nummer ≠ Funktion im Gerät |
| RedCap / eRedCap | NR-Geräteklasse mit reduzierten Fähigkeiten: Rel-17 ≤ 20 MHz, 1–2 Rx, ≤ 2 Layer, Größenordnung 150 Mbit/s; Rel-18 ≈ 5 MHz, ≈ 10 Mbit/s | Spitzenrate ≠ Zusage am Zellrand; das Netz muss RedCap zulassen |
| NTN | nichtterrestrisches Netz (Satellit, Höhenplattform) | ergänzt die Abdeckung, ändert aber Laufzeit und Frequenz stark |
| Service Link / Feeder Link | UE ↔ Satellit bzw. Satellit ↔ Gateway | beim transparenten Satelliten zählen beide Strecken zur Laufzeit |
| XR | erweiterte, virtuelle und gemischte Realität | braucht hohe Rate **und** kurze Latenz → volle NR-Ausstattung |
