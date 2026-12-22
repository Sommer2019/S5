### Abschnitt 2 – Folien 162–167: Pilotgestützte Kanalschätzung

**Kernidee:** Die Entzerrung (ZF/MMSE, KP6) braucht den Kanalfaktor H[k], der Empfänger kennt ihn aber nicht. Lösung: bekannte Piloten (Referenzsignale) im Raster → dort Ĥ = Y/X, dazwischen in Zeit und Frequenz interpolieren. Grenze: Pilotdichte gegen Nutzdaten.

**F1: Nach der FFT gilt Y[k] = H[k]·X[k] + W[k]. Warum braucht der Empfänger trotzdem Piloten?**
✅ Der Empfänger kennt H[k] nicht; nur wo X bekannt ist (Pilot), kann er Ĥ = Y/X bilden und damit entzerren.
- Falle „Piloten erhöhen das SNR“: Piloten erzeugen kein SNR, sie machen den Kanal nur beobachtbar.
- Falle „Piloten ersetzen das zyklische Präfix“: CP schützt gegen ISI, Piloten dienen der Kanalschätzung – zwei verschiedene Aufgaben.
- Falle „ohne Piloten trennt die FFT die Unterträger nicht“: Die FFT trennt die Träger über die Orthogonalität, unabhängig von Piloten.

**F2: Gitter jeder 6. Unterträger / jedes 8. Symbol → beide Abstände halbieren (3 / 4). Pilotanteil?**
✅ Er vervierfacht sich: 1/(6·8) = 1/48 ≈ 2,1 % → 1/(3·4) = 1/12 ≈ 8,3 %.
- Falle „verdoppelt sich“: nur eine Richtung gerechnet; beide halbiert → Faktor 2 · 2 = 4.
- Falle „bleibt gleich“: dichtere Piloten = mehr Pilot-Kästchen.
- Falle „halbiert sich“: halber Abstand bedeutet mehr, nicht weniger Piloten.

**F3: Schneller Lieferwagen, Piloten zeitlich weiter auseinander als die Schwundlöcher (≈ λ/(2v)). Was passiert?**
✅ Die Interpolation verpasst die Schwundlöcher, der Kanal wird falsch geschätzt und die Entzerrung scheitert – auch bei hohem SNR.
- Falle „Entzerrer gleicht das aus“: Der Entzerrer kann nur mit dem geschätzten Ĥ arbeiten; ist Ĥ falsch, wird falsch entzerrt.
- Falle „nur das Rauschen steigt um 3 dB“: Der Schätzfehler ist ein systematischer Fehler, keine Rauschzunahme.
- Falle „dichter in Frequenzrichtung“: Bewegung wirkt über der Zeit → dichter in Zeitrichtung.

**Aufgabe (Folien 165–167): Pilotabstände wählen**
Kanal A: geringe Bewegung, große Verzögerungsspreizung. Kanal B: schnelle Bewegung, kleine Verzögerungsspreizung.

- **Modellwahl:** **Mehrwegkanal** mit Verzögerungsspreizung (wirkt über der Frequenz) und Doppler-Effekt durch Bewegung (wirkt über der Zeit), KP3. ✏️ *Korrektur: „Mehrwegkanal“, nicht „Mehrkanal“ – es ist ein Kanal mit vielen Wegen.*
- **Kanal A:** braucht dichtere Piloten in **Frequenzrichtung**, weil die große Verzögerungsspreizung schnelle Änderungen im Frequenzgang erzeugt. Die geringe Bewegung erlaubt größere zeitliche Abstände, weil sich der Kanal durch den Doppler-Effekt nur langsam ändert.
  ➕ Bezug KP3: Einbrüche etwa alle 1/τ, kleine Kohärenzbandbreite B_c ≈ 1/(5·τ_rms) → Pilotabstand in Frequenz deutlich kleiner als dieser Abstand.
- **Kanal B:** braucht dichtere Piloten in **Zeitrichtung**: schnelle Bewegung → großer Doppler → der Kanal schwankt über der Zeit (Schwund etwa alle λ/(2v) = 1/(2·f_D)). Die kleine Verzögerungsspreizung ergibt eine große Kohärenzbandbreite, daher reichen größere Frequenzabstände.
  ✏️ *Korrektur: In der Prüfung nicht nur „gleiche Argumente, invertiert“, sondern die Begründung für B ausdrücklich hinschreiben.*
- **Kosten:** Wo ein Pilot sitzt, steht kein **Ressourcenelement** für Daten zur Verfügung → geringere Übertragungsrate. ✏️ *Präzisierung: pro Pilot fehlt ein Ressourcenelement, nicht ein ganzer Datenblock.* ➕ Gitter: Pilotanteil = 1/(Abstand_f · Abstand_t).
- **Gültigkeitsgrenzen:** Keine exakte Pilotzahl angeben, weil diese Angaben fehlen:
  1. konkrete **Kanalstatistik**,
  2. **zulässiger Schätzfehler** (Zielqualität),
  3. ➕ **Korrelationskriterium** (ab welchem Abstand gilt der Kanal zwischen zwei Piloten nicht mehr als gleich).
  ➕ Außerdem erlaubt der Standard nur bestimmte **Referenzsignal-Konfigurationen**; die Faustregeln 1/τ und λ/(2v) sind nur Anhaltspunkte; mit Rauschen ist Ĥ selbst verrauscht (mehr Piloten helfen dann auch beim Mitteln).

**Formelkarten (Kurzform)**

| Formel | Wann | Einheiten | Falle |
|---|---|---|---|
| Ĥ[k_p] = Y[k_p] / X[k_p] | Kanal am Pilot schätzen (für ZF/MMSE) | komplex, ohne Einheit | komplex teilen (Konjugierte oder Betrag teilen / Winkel abziehen); gilt nur am Pilot; mit Rauschen Ĥ = H + W/X |
| Pilotabstand_f ≪ 1/τ_max (B_c ≈ 1/(5·τ_rms)) | Wie dicht in Frequenzrichtung? | τ in s → Hz; ÷ Δf → Unterträger | Echos → Frequenz, nicht Zeit |
| Pilotabstand_t ≪ λ/(2v) = 1/(2·f_D) | Wie dicht in Zeitrichtung? | λ in m, v in m/s → s; ÷ Symboldauer → Symbole | Bewegung → Zeit, nicht Frequenz; nur Faustregel |
| Pilotanteil = 1/(Abstand_f · Abstand_t) | Was kostet die Pilotdichte? | Abstände in Kästchen | beide Abstände halbieren → ×4; gilt nur für das Gittermuster |
