### Abschnitt 2 – Folien 28–36: LC-Schwingung, Energieaustausch und Resonanzfrequenz

**F1: Warum ist im LC-Kreis nicht Schluss, sobald der Kondensator leer ist?**
→ Die Energie wandert vom elektrischen Feld des Kondensators ins Magnetfeld der Spule, danach wird der Kondensator umgekehrt aufgeladen.
➕ Das *Warum*: Die **Spule** ist träge, ihr Strom kann nicht springen. Wenn der Kondensator leer ist, fließt der Strom gerade am stärksten und pumpt die Ladung auf die andere Seite.
➕ Ohne Spule (C nur an R) entlädt sich der Kondensator einfach – keine Schwingung.

**F2: Eine Leiterbahn fügt dem Filter ungewollt Kapazität hinzu. Steigt oder sinkt die Eigenfrequenz?**
→ C wird größer, also sinkt die Eigenfrequenz (C steht in ω₀² = 1/(LC) im Nenner).
➕ Wirkt nur unter der Wurzel: +10 % C → etwa −5 % Frequenz.
➕ Campusnetz: Das Filter ist zu tief abgestimmt und dämpft Teile des Nutzsignals.

**F3: Warum setzt man bei der Herleitung die Klammer null und nicht q?**
→ Wäre q immer 0, wäre keine Ladung da und nichts würde passieren (triviale Lösung). Die Klammer enthält die Schwingungsbedingung.
➕ Die Klammer (−Lω² + 1/C) enthält keine Zeit. Damit die Gleichung zu jedem Zeitpunkt gilt, muss sie null sein → Bedingung an ω → ω₀ = 1/√(LC).

**F4: ω₀ = 6,28·10⁹ rad/s – wie groß ist f₀?**
→ f₀ = ω₀/(2π) = **1 GHz**
➕ (rad/s) / (2π rad) = 1/s = Hz. Ohne 2π wäre das Ergebnis etwa 6,3-fach zu groß.

**F5: L wird vervierfacht, C bleibt gleich. Was passiert mit f₀?**
→ f₀ halbiert sich, weil √(4L) = 2·√L. ✏️ *Das Fragezeichen kann weg – die Begründung trägt.*
➕ f₀ ∝ 1/√L und ∝ 1/√C: für die halbe Frequenz braucht man das 4-fache L oder C.

**F6: Bei welchen t/T₀ steckt die Energie komplett in der Spule? Wie groß sind Strom und Spannung?**
→ Bei **0,25 und 0,75**; dort ist |i| maximal und **u_C = 0**. ✏️ *Korrektur: zwei Zeitpunkte, nicht nur 0,25; und die Spannung ist null, nicht „minimal“ – das Minimum (−u_max) liegt bei 0,5, wo die Energie ganz im Kondensator steckt.*
➕ Zeitabhängige Größen klein schreiben: u, i.

**F7: Warum schwingt die Energie W_C doppelt so schnell wie die Ladung q?**
→ In einer Periode wird der Kondensator zweimal voll geladen, einmal normal und einmal umgekehrt.
➕ Entscheidend: W_C = ½·C·u² – das Quadrat macht das Vorzeichen egal → zwei Energiemaxima pro Ladungsperiode.

**F8: Ein kleiner Widerstand kommt dazu. Wie verändert sich die Summenlinie der Energie?**
→ Die Gesamtenergie nimmt ab, sie wird im R zu Wärme, und zwar exponentiell, nicht linear.
➕ Exponentiell, weil pro Schwingung immer derselbe *Anteil* verloren geht (wie beim Abkühlen von Kaffee).

**F9 (Aufgabe, Folien 33–36): L = 2 nH, C = 1 pF – ideale Resonanzfrequenz und reale Abweichungen?**
*Modellwahl:* verlustloser, linearer LC-Kreis ohne Parasiten → ω₀² = 1/(LC).
*Rechenweg:*
- L = 2·10⁻⁹ H, C = 1·10⁻¹² F
- LC = **2·10⁻²¹ s²** ✏️ *Korrektur: 10⁻²¹, nicht 10²¹ – Exponenten addieren: (−9) + (−12) = −21*
- √(LC) = √(20·10⁻²²) s = √20·10⁻¹¹ s ≈ **4,47·10⁻¹¹ s**
- ω₀ = 1/√(LC) = √5·10¹⁰ **rad/s** ≈ 2,24·10¹⁰ rad/s ✏️ *Korrektur: Einheit rad/s, nicht Hz*
- f₀ = ω₀/(2π) ≈ 3,56·10⁹ Hz = **3,56 GHz**
- Kontrolle: H·F = s² → √ = s → 1/s = rad/s → ÷ 2π rad = Hz; nH und pF → GHz ✔
*Plausibilität:* Liegt im 5G-Bereich um 3,5 GHz, in dem auch Campusnetze funken. Mehr C → f₀ sinkt (∝ C^(−1/2)).
*Gültigkeitsgrenzen:* ✏️ *Ergänzt – konkrete Bauteileigenschaften statt nur „kein R, keine Parasiten“:*
- parasitäre C und L von Anschlüssen, Pads, Leiterbahnen → effektives C größer → f₀ sinkt (bei nur 1 pF besonders stark)
- Verluste (R) in Draht und Isolation → Dämpfung, breitere Resonanz
- Toleranzen (z. B. ±5 %), verteilte Effekte bei GHz
- Ergebnis ist ein idealer Richtwert, keine fertige Hardwareauslegung.

**Zwischenfrage: Was ist q, und was heißt q̈?**
→ q = Ladung auf dem Kondensator (Coulomb). q̈ = d²q/dt², zweimal nach der Zeit abgeleitet („Beschleunigung“ der Ladung); q̇ = dq/dt = Strom i.

**Zwischenfrage: Bitte ein Diagramm zum LC-Kreis im Wasserbild, warum er schwingt.**
→ KP02_A2_LC_Wasserbild.png: zwei Tanks (= Platten) mit Schwungrad im Verbindungsrohr, vier Phasen mit Energiebalken, Vergleich „ohne Spule: Stillstand / mit Spule: überschwingt“.

**Formelkarten (kurz)**
| Formel | Wann | Einheiten | Falle |
|---|---|---|---|
| ω₀ = 1/√(LC) | Eigenfrequenz | H, F → rad/s | ω₀ ist nicht in Hz |
| f₀ = ω₀/(2π) | Frequenz in Hz | Hz | 2π vergessen → 6,3× zu groß |
| f₀ ∝ 1/√C, 1/√L | Wirkung von Änderungen | – | +10 % C ≈ −5 % f₀ |
| W_C + W_L = konst. | Energieaustausch | J | nur ohne R; W_C schwingt doppelt so schnell |
