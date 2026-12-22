# KP02 – Quiz: Schwingkreise und HF-Technik

**F1: Zwei Kondensatoren tragen dieselbe Ladung q, A hat 2 pF, B hat 1 pF. Wie verhalten sich die Spannungen?**
- ✅ An B (1 pF) liegt die doppelte Spannung
- An B liegt die vierfache Spannung (Quadrat verwechselt, u = q/C ist linear)
- An A (2 pF) liegt die doppelte Spannung (falsche Richtung: großes C → niedrige Spannung)
- Beide haben dieselbe Spannung (gleiche Ladung heißt nicht gleiche Spannung)

**F2: Im idealen LC-Kreis ist C gerade entladen (u_C = 0). Warum ist die Schwingung nicht vorbei?**
- ✅ Der Spulenstrom kann nicht springen, fließt weiter und lädt C umgekehrt auf
- Die Kondensatorspannung springt auf den negativen Wert (u_C kann gerade nicht springen)
- Der Widerstand speichert die Energie zwischen (R speichert nichts, er macht Wärme)
- Eine äußere Quelle treibt den Kreis weiter (der freie Kreis hat keine Quelle)

**F3: L = 2 nH, C = 1 pF. Wie groß ist f₀?**
- ✅ ≈ 3,56 GHz
- ≈ 22,4 GHz (ω₀ in rad/s als Hz gelesen)
- ≈ 3,56 MHz (Präfixfehler)
- ≈ 0,57 GHz (zweimal durch 2π geteilt)

**F4: Eine Leiterbahn fügt 10 % zusätzliche Kapazität hinzu. Was passiert mit f₀?**
- ✅ f₀ sinkt um etwa 5 %
- f₀ sinkt um etwa 10 % (Wurzel übersehen: f₀ ∝ 1/√C)
- f₀ steigt um etwa 5 % (falsche Richtung, C steht im Nenner)
- f₀ bleibt gleich, weil nur L zählt (f₀ hängt von L und C ab)

**F5: Serienresonator f₀ = 100 MHz, Q = 50. Wie groß ist τ_A?**
- ✅ ≈ 159 ns
- ≈ 16 ms (Präfixfehler: 10⁻⁷ s liegt im ns-Bereich)
- ≈ 318 ns (gilt für Q = 100)
- 2 MHz (das ist Δf, keine Zeit)

**F6: Q wird verdoppelt (gleiches f₀). Was passiert mit Δf und τ?**
- ✅ Δf halbiert sich, τ verdoppelt sich
- Beide halbieren sich (τ ∝ Q, nicht 1/Q)
- Δf verdoppelt sich, τ halbiert sich (genau umgekehrt)
- Δf halbiert sich, τ bleibt gleich (Δf·τ = 1/π ist fest)

**F7: Wie viel Energie ist nach einem τ_A noch übrig?**
- ✅ ≈ 13,5 % (e⁻², Energie ∝ Amplitude²)
- ≈ 36,8 % (das ist die Amplitude)
- 50 % (verwechselt mit der −3-dB-Grenze)
- 0 % (exponentielles Abklingen erreicht nie genau null)

**F8: 50-Ω-Kabel an 100-Ω-Antenne (rein ohmsch). Welcher Leistungsanteil wird reflektiert?**
- ✅ ≈ 11,1 % (|Γ|² = 1/9)
- ≈ 33,3 % (das ist Γ, die Amplitude)
- 50 % (falsch gerechnet)
- 0 %, weil ohmsch (jede Abweichung von Z₀ reflektiert)

**F9: Funksignal 3,5 GHz, LO 3,4 GHz. Welche Frequenzen liegen am Mischerausgang?**
- ✅ 100 MHz und 6,9 GHz
- nur 100 MHz (der Mischer filtert nicht)
- 3,5 GHz und 3,4 GHz (das sind die Eingänge)
- 100 MHz und 3,5 GHz (Summe fehlt)

**F10: Warum mischt man vor dem schmalen Filtern auf eine Zwischenfrequenz herunter?**
- ✅ Für dieselbe absolute Bandbreite braucht man bei niedriger Frequenz viel weniger Güte
- Das Signal hat danach mehr Bandbreite (die Bandbreite bleibt beim Mischen gleich)
- Der Mischer filtert den Nachbarkanal selbst (er erzeugt nur Summe und Differenz)
- Bei niedriger Frequenz steigt die Güte automatisch (der Vorteil ist, dass man weniger Q braucht)

**F11: Eine Campus-Kamera soll mit höherer QAM-Ordnung senden. Welche Aussage stimmt?**
- ✅ Bei gleicher mittlerer Energie liegen die Punkte dichter, derselbe Fehler überschreitet eher eine Entscheidungsgrenze
- Mehr Punkte vergrößern die Abstände (bei gleicher Energie werden sie kleiner)
- Der PA ist nahe dem Maximum am linearsten (dort am effizientesten, aber am wenigsten linear)
- Eine für alle Frequenzen gleiche Gruppenlaufzeit verzerrt (konstante Verzögerung ist harmlos)
