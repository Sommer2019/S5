### Abschnitt 4 – Folien 43–47: Funkkette – Anpassung, Mischer, Filter zwischen QAM und Antenne

**F1: 50-Ω-Kabel an 75-Ω-Last – Γ und reflektierter Leistungsanteil?**
→ Γ = (75 − 50)/(75 + 50) = 25/125 = **1/5**; |Γ|² = 1/25 = **4 %** reflektiert.
➕ 96 % kommen an → 10·lg(0,96) ≈ −0,18 dB (bei 100 Ω: 11,1 % zurück, −0,5 dB).
➕ Γ ohne Einheit; Γ = Amplitude, |Γ|² = Leistung. Sonderfälle: Z_L = Z₀ → 0; offen → 1; Kurzschluss → −1.
➕ Praxis: 75 Ω ist TV-Kabel-Standard, 50 Ω Funk-Standard.

**F2: Campusnetz 3,7 GHz, Oszillator 3,6 GHz – welche Frequenzen entstehen, welche behält das Filter?**
→ **7,3 GHz** (Summe) und **100 MHz** (Differenz); der Empfänger filtert die 100 MHz zum Abtasten heraus.
➕ Die 100 MHz sind die **Zwischenfrequenz**.
➕ **Spiegelfrequenz:** Auch 3,5 GHz ergibt mit 3,6 GHz genau 100 MHz → muss **vor** dem Mischer weggefiltert werden.
➕ Beim Senden umgekehrt: hochmischen, Filter wählt die Summe.

**F3: Warum erst heruntermischen statt einen 20-MHz-Kanal direkt bei 3,5 GHz zu filtern?**
→ Q₁ = 3,5·10⁹ / 20·10⁶ = **175** bei 3,5 GHz; Q₂ = 100·10⁶ / 20·10⁶ = **5** bei 100 MHz.
➕ ✏️ *Ergänzt – Deutung fehlte:* Q = 175 ist mit realen L-C-Bauteilen kaum erreichbar (jeder Verlust senkt Q) und klingt lange nach; Q = 5 ist einfach und schnell. → Für dieselbe absolute Bandbreite braucht man bei niedriger Frequenz viel weniger Güte.
➕ Zusatzvorteil: feste Zwischenfrequenz; Kanalwechsel nur über den Oszillator.

**F4 (Aufgabe, Folien 45–47): Warum kann ein engeres Filter das Nutzsignal verzerren?**
→ Drei Mechanismen:
- Frequenzbereich: zu kleine Bandbreite (Q zu hoch) dämpft Teile des Nutzsignals.
- Zeitbereich: Nachklang des vorigen Symbols vermischt sich mit dem neuen.
- Phase: Nicht alle Frequenzen kommen gleich schnell durch.
➕ Fachbegriff für das Vermischen: **Intersymbolinterferenz (ISI)**.
➕ Eine *gleiche* Verzögerung aller Frequenzen ist harmlos; schädlich ist eine **ungleiche Gruppenlaufzeit** über dem Nutzband – auch bei flachem Amplitudengang.

**F5 (Aufgabe): Anforderungen an Filter und Leistungsverstärker bei hoher QAM-Ordnung?**
→ Höheres QAM braucht genaue, unverzerrte Werte. PA möglichst linear → unter der Maximalleistung betreiben (dort kaum linear), obwohl er dort am effizientesten wäre. Filter: keine Dämpfung im Nutzband, alle Frequenzen gleich schnell.
➕ ✏️ *Ergänzt – geometrischer Grund:* Bei gleicher mittlerer Energie liegen mehr Punkte dichter, also auch die Entscheidungsgrenzen → derselbe Fehler überschreitet häufiger eine Grenze.
➕ Filter: Zeitantwort kurz genug, damit keine ISI entsteht.
➕ PA: Äußere QAM-Punkte (große Amplitude) werden zuerst gestaucht; mehr Reserve = mehr Wärme (Campus-Kameras: Verbrauch, Abwärme).

**F6 (Aufgabe): Warum gibt es kein einzelnes optimales Filter?**
→ Hängt von Anforderungen und Kontext ab: Kosten, Kanalbreite, Frequenz, QAM-Stufe.
➕ Außerdem: Störsituation (wie stark/nah der Nachbarkanal), Zeitbudget (Symboldauer, Schutzzeit), Zielqualität (zulässige EVM/Fehlerrate aus dem Standard), Energiebudget (PA-Effizienz).
➕ Filtergang, Zeitantwort, EVM und Verstärkerbetrieb gemeinsam bewerten. Gültigkeitsgrenze: qualitative Betrachtung; konkrete Auslegung braucht Normwerte und Messungen.

**Zwischenfrage: Heißt es wirklich „Zeitantwort“?**
→ Ja, kein Tippfehler: Antwort eines Systems im Zeitbereich (Gegenstück: Frequenzgang). Spezialfälle: Impulsantwort (Nachklingen) und Sprungantwort (Einschwingen); umgangssprachlich „Zeitverhalten“.

**Antwort auf die Präsenzfrage des Kapitels:** Ein stärker selektives Filter (hohes Q) dämpft die Ränder des eigenen Kanals, klingt länger nach (ISI) und verzerrt über ungleiche Gruppenlaufzeit. Bei hoher QAM-Ordnung führen schon kleine Fehler zu falschen Symbolentscheidungen.

**Formelkarten (kurz)**
| Formel | Wann | Einheiten | Falle |
|---|---|---|---|
| Γ = (Z_L − Z₀)/(Z_L + Z₀) | Reflexion an Fehlanpassung | Ω → ohne Einheit | Γ = Amplitude |
| \|Γ\|² | reflektierte Leistung | % | auch ohmsche Last reflektiert |
| Z_L = ωL, Z_C = 1/(ωC) | Frequenzabhängigkeit | Ω | Anpassung wirkt nur um eine Frequenz |
| cos a·cos b = ½[cos(a−b)+cos(a+b)] | Mischer-Ausgang | Hz | zwei Frequenzen + Spiegelfrequenz |
| Q = f₀/Δf | warum heruntermischen | – | gleiche Bandbreite, kleineres f₀ → kleineres Q |
