# KP13 – Abschlussquiz 5G-Advanced und 6G (Notizen)

*Alle Fragen mit allen Antwortoptionen. Richtig ist mit ✅ markiert, bei falschen Optionen steht in Klammern, warum sie falsch sind.*

**1. Ein Campus-Router wird im November 2026 als „6G-ready (Release 20)“ beworben. Wie ordnest du das ein?**
- a) Der Router kann 6G, denn Release 20 enthält 6G. *(Release 20 liefert für 6G nur Studien bzw. Berichte, keine Norm.)*
- b) ✅ Release 20 enthält für 6G nur Studien (Berichte). Eine 6G-Norm, die der Router erfüllen könnte, gibt es noch nicht. „6G-ready“ ist höchstens ein Werbebegriff. Man sollte nach konkreten Funktionen aus Release 18/19 fragen.
- c) Der Router kann 6G ab dem Functional Freeze von Release 20. *(Auch nach dem Freeze enthält Release 20 für 6G nur Berichte. Die erste 6G-Norm ist für Release 21 geplant: FF 12/2028, ASN.1/OpenAPI 03/2029.)*
- d) Release 20 ist reines 6G ohne 5G-Advanced-Anteil. *(Release 20 hat zwei Spuren: 5G-Advanced und 6G-Studien.)*

**2. LEO in 600 km Höhe, 30° Erhebung, schräge Entfernung ≈ 1 075 km. Laufzeit in eine Richtung über den Service Link?**
- a) 2,0 ms *(Höhe statt schräger Entfernung eingesetzt.)*
- b) ✅ ≈ 3,6 ms: τ = d/c = 1,075·10⁶ m / (3·10⁸ m/s) ≈ 3,6·10⁻³ s
- c) ≈ 7,2 ms *(Das ist der Rundlauf bzw. TA = 2d/c.)*
- d) ≈ 3,6 µs *(Präfixfehler: 10⁻³ s ist eine ms.)*

**3. 6 km/s in Sichtlinie, 2 GHz (λ = 0,15 m), Δf = 15 kHz. Doppler und ε ohne Vorkompensation?**
- a) f_D = 40 Hz, ε ≈ 0,003 *(v = 6 statt 6 000 m/s eingesetzt, km/s nicht umgerechnet.)*
- b) f_D = 400 Hz, ε ≈ 0,03 *(λ = 15 cm als 15 statt 0,15 m eingesetzt.)*
- c) ✅ f_D = v/λ = 6 000 m/s / 0,15 m = 40 kHz, also ε = 40/15 ≈ 2,7 Unterträger
- d) f_D = 80 kHz, ε ≈ 5,3 *(Der Faktor 2 gilt nur für Echos beim monostatischen Sensing, nicht für die Funkstrecke zum Satelliten.)*

**4. Station A: 60 W bei 120 Mbit/s (BLER 0 %). Station B: 150 W bei brutto 600 Mbit/s (BLER 10 %). Welche ist effizienter pro erfolgreichem Nutzbit?**
- a) A, weil sie weniger Leistung braucht. *(Die absolute Leistung bewertet die Effizienz nicht.)*
- b) ✅ B: R_erfolgreich = 600·(1 − 0,1) = 540 Mbit/s → E_bit = 150 W / 540 Mbit/s ≈ 0,28 µJ/bit. A: 60/120 = 0,5 µJ/bit.
- c) B: 150/600 = 0,25 µJ/bit. *(BLER vergessen, gerechnet mit Brutto statt erfolgreichen Bits.)*
- d) Beide gleich. *(Falsch, siehe Rechnung.)*

**5. Zwei Roboter stehen 30 cm hintereinander. Welche Bandbreite braucht ISAC im idealen Modell mindestens?**
- a) ≈ 50 MHz *(Exponentenfehler.)*
- b) ✅ ≈ 500 MHz: B ≈ c/(2·ΔR) = 3·10⁸ / (2·0,3) Hz = 5·10⁸ Hz
- c) ≈ 1 GHz *(Faktor 2 vergessen: c/ΔR.)*
- d) Keine bestimmte Bandbreite, nur mehr SNR *(Das SNR verbessert die Genauigkeit, nicht die Trennbarkeit.)*

**6. Monostatisches Echo nach 40 ns. Entfernung des Objekts?**
- a) 12 m *(Das ist der ganze Weg, Faktor 2 vergessen.)*
- b) ✅ 6 m: R = c·τ/2 = 3·10⁸ · 4·10⁻⁸ / 2 m = 6 m
- c) 6 cm *(Präfixfehler.)*
- d) 3 m *(Zweimal halbiert.)*

**7. Welche Aussage zu Auflösung und Genauigkeit bei ISAC stimmt?**
- a) Mit mehr SNR lassen sich zwei verschmolzene Ziele trennen. *(Die Trennbarkeit bestimmt die Bandbreite.)*
- b) Die Auflösung c/(2B) ist automatisch der Messfehler jeder Entfernungsmessung. *(Auflösung ist Trennbarkeit, nicht Messfehler. Folie 329.)*
- c) ✅ Die Bandbreite bestimmt die Trennbarkeit zweier Ziele. Die Genauigkeit eines einzelnen Ziels hängt zusätzlich von SNR, Verfahren und Umgebung ab. Bei verschmolzenen Zielen kann eine Messung genau, aber falsch sein.
- d) Die Trägerfrequenz bestimmt die Entfernungsauflösung. *(Im idealen Modell zählt die Bandbreite, nicht die Trägerfrequenz.)*

**8. 28 GHz → 280 GHz, gleicher Abstand, gleicher Antennengewinn. Änderung der Freiraumdämpfung?**
- a) +10 dB *(10·lg statt 20·lg.)*
- b) ✅ +20 dB: ΔL = 20·lg(280/28) = 20·lg 10 = 20 dB
- c) −20 dB, weil der Gewinn mit der Frequenz steigt *(Falsches Modell: Mehr Gewinn gibt es nur bei gleicher Fläche, G = 4πA/λ². Vorgegeben war aber gleicher Gewinn.)*
- d) +10-fach, also +100 dB *(Faktor und dB verwechselt.)*

**9. Welcher Nachweis ist für eine KI-gestützte Strahlwahl wissenschaftlich brauchbar?**
- a) 99 % Trefferquote auf den Trainingsdaten. *(Verteilungswechsel bleiben unsichtbar.)*
- b) ✅ Vergleich mit einem gut eingestellten Strahlschwenk in derselben Halle bei gleicher Last, mit Trefferquote, Messaufwand und Pegelverlust, auch nach einer Änderung der Halle, mit dokumentiertem Rückfallverfahren.
- c) Die Funktion ist in Release 19 spezifiziert, also nützlich. *(Spezifiziert heißt nicht nachgewiesen nützlich.)*
- d) Vergleich mit einem absichtlich langsam eingestellten Strahlschwenk. *(Unfaire Vergleichsbasis, der Gewinn wird künstlich aufgebläht.)*

**10. 0,5 ms Rundlauf Ende zu Ende gefordert, Server 100 km entfernt. Was sagt die Plausibilitätsrechnung?**
- a) Passt: 100 km / c ≈ 0,33 ms < 0,5 ms. *(Nur eine Richtung gerechnet.)*
- b) ✅ Passt nicht: 2·100 km / c = 2·10⁵ m / (3·10⁸ m/s) ≈ 0,67 ms > 0,5 ms, noch ohne Funk, Warten und Verarbeitung. Der Server muss näher (Edge).
- c) Passt: 2·100 km / c ≈ 0,67 µs. *(Präfixfehler.)*
- d) Passt mit µ = 4, weil kürzere Slots die Ausbreitung verkürzen. *(Die Numerologie verkürzt nur den Funkanteil, nicht die Lichtlaufzeit.)*

✏️ *Korrektur zum Quiz-Widget:* In Frage 3 stand dort zweimal der Tippfehler „Unterräger“. Gemeint ist „Unterträger“ bzw. „Unterträgerabstand“.
