### Abschnitt 3 – Folien 288–295: OFDM-Laborversuche – zu kurzes CP und Frequenzversatz (CFO/ICI)

**Q1 (Quiz): Echo 8 Samples, Präfix 4 Samples, kein Rauschen, Kanal exakt bekannt – warum ist der EVM trotzdem deutlich > 0?**
→ ✅ **4 Samples des Vorgängers ragen ins FFT-Fenster, und die Faltung ist nicht mehr zyklisch.** Damit gilt Y = H·X pro Träger nicht mehr (ISI + ICI), und auch exakte Kanalkenntnis hilft nicht.
- „H[k] wird null“ ist falsch: |H| ≥ 1 − 0,5 = 0,5.
- „QPSK erzeugt bei Echos Rauschen“ ist falsch: Im Versuch gibt es kein Rauschen.
- „Das CP kostet Leistung“ ist falsch: Ohne Rauschen ändert das nichts am Fehler.

**Q2 (Quiz): ε = 0,05, ausreichendes CP, gemeinsame Drehung mit Piloten entfernt – was bleibt?**
→ ✅ **Ein Nebel um jeden Punkt durch Übersprechen (ICI)**: 1 − sinc²(0,05) ≈ 0,8 % der Leistung, das entspricht einem EVM ≈ 9 %.
- „Nichts, exakt“ ist falsch: Das ICI hängt von den Nachbardaten ab und ist durch die gemeinsame Drehung nicht korrigierbar.
- „18° Drehung pro Nutzteil“ ist falsch: Genau die wurde entfernt.
- „Nur bei 64-QAM“ ist falsch: ICI tritt bei jeder Modulation auf, stört bei 64-QAM nur stärker.

**Q3 (Quiz): Kontrollversuch mit Rückdrehung e^(−j2πεn/N), EVM nicht ≈ 0, Phasensprünge von Symbol zu Symbol – Ursache?**
→ ✅ **Der Sampleindex startet je Symbol neu bei 0 statt fortlaufend.** Das ist ein Implementierungsfehler.
- „ICI ist nicht korrigierbar“ ist falsch: Mit exakt bekanntem ε verschwindet auch das ICI.
- „CP zu kurz“ ist falsch: 16 ≥ 8.
- „ε zu groß“ ist falsch: Für die exakte Rückdrehung spielt die Größe keine Rolle.

**Zwischenfrage: Woher kommt d in H[k] = 1 + a·e^(−j2πkd/N)?**
→ d ist die **Verzögerung des Echos in Samples** (hier 8), a die Echo-Amplitude (hier 0,5). Herkunft: Allgemein gilt H[k] = Σ h[ℓ]·e^(−j2πkℓ/N), und ℓ ist der Tap-Index, also die Verzögerung. Nur zwei Taps sind nicht null:
- ℓ = 0 mit h = 1 liefert 1,
- ℓ = 8 mit h = 0,5 liefert 0,5·e^(−j2πk·8/64).

Bild dazu: Der Echo-Zeiger dreht von Träger zu Träger weiter, bei d = 8 und N = 64 alle 64/8 = 8 Träger einmal herum. Das ist das Gegenstück zu „Einbrüche alle 1/τ“ aus KP3.

---

**Aufgabe 1: OFDM und zu kurzes CP**

| Gegeben | Wert |
|---|---|
| N, aktive Träger, Modulation | 64, 48, QPSK |
| Kanal | h[0] = 1, h[8] = 0,5 |
| Präfixlängen | 0, 4, 16 Samples |
| Annahmen | kein Rauschen, Kanal exakt bekannt, Entzerrung durch Division |

**Modellwahl:** ✏️ *Ergänzt (fehlte):* „Ich beschreibe den Kanal als Tap-Modell auf dem Sample-Raster (h[0] = 1, h[8] = 0,5) und prüfe die Präfixbedingung N_CP ≥ L_h − 1. Nur wenn sie erfüllt ist, gilt pro Träger Y = H·X, und die Entzerrung durch Division ist exakt.“

**(a) Mindestpräfix – deine Antwort:** „Präfix mindestens 8 Samples (längstes Echo) → Kandidat 3, 16 Samples“ ✅
- ✏️ *Ergänzt:* L_h = 9 Taps (Verzögerungen 0 bis 8, direkter Pfad mitgezählt), daraus N_CP ≥ L_h − 1 = 9 − 1 = 8.
- ✏️ *Ergänzt:* Prüfung jedes Kandidaten: 0 < 8 ✗, 4 < 8 ✗, 16 ≥ 8 ✓.

**(b) Kanalfaktor – deine Antwort:** „k = 4: k. A.“
✏️ *Ergänzt (fehlte):*
- Formel: H[k] = 1 + 0,5·e^(−j2πk·8/64)
- **k = 4:** k·d/N = 4·8/64 = 32/64 = ½ → Winkel −2π·½ = −π (−180°) → e^(−jπ) = −1 → H[4] = 1 + 0,5·(−1) = **0,5**
- **k = 8:** k·d/N = 8·8/64 = 64/64 = 1 → Winkel −2π (= 0°) → e^(−j2π) = +1 → H[8] = 1 + 0,5·(+1) = **1,5**
- Kleinster Betrag: |H| ≥ 1 − 0,5 = **0,5**, denn der Echo-Zeiger der Länge 0,5 kann den Zeiger 1 höchstens um 0,5 verkürzen.
- Zusatz k = 2 (freiwillig): 2·8/64 = ¼ → e^(−jπ/2) = −j → H[2] = 1 − 0,5j, |H| = √(1² + 0,5²) = √1,25 ≈ 1,12.

**Kann die Division scheitern?** Deine Antwort: „Durch null wäre ein Problem.“
✏️ *Ergänzt:* **Nein.** |H| ≥ 0,5 > 0, also teilt man nie durch null. Erst bei einer Echo-Amplitude nahe 1 würde |H| fast null, und ZF würde stark verstärken.

**(c) Wann verschwindet der Fehler? – deine Antwort:** „0, 4 → Problem durch ISI, 16 ok“ ✅
- ➕ Bei 0 bzw. 4 ragen 8 − 0 = 8 bzw. 8 − 4 = 4 Samples des Vorgängers ins Fenster (ISI), und der Block ist nicht mehr zyklisch (ICI). Damit gilt Y = H·X nicht mehr, und selbst ohne Rauschen bleibt ein Fehler (im Widget ≈ 27 % bzw. ≈ 21 % EVM).
- ➕ Bei 16 stammt der Echo-Anteil im Fenster nur aus dem eigenen Präfix. Die Faltung ist zyklisch, und der EVM ist ≈ 0 (nur Rechengenauigkeit).

**(d) Warum mehrere unterschiedliche Blöcke?** ✏️ *Ergänzt (fehlte):* Der Fehler hängt vom Inhalt des Vorgängers ab. Mit nur einem Block gibt es keinen Vorgänger. Mit lauter gleichen Blöcken sieht das Ende des Vorgängers wie ein Präfix aus, und der Fehler wird unterschätzt.

**(e) Gültigkeitsgrenzen:** ✏️ *Ergänzt (fehlte):*
- Das Echo liegt genau auf dem Sample-Raster. Echte Echos liegen dazwischen und verteilen sich auf mehrere Taps.
- Ohne Rauschen ist „EVM = 0“ nur eine Implementierungskontrolle, keine Leistungsaussage.
- Perfektes Timing angenommen. Real teilt sich das CP die Echos mit Laufzeitunterschieden (KP7).

---

**Aufgabe 2: Frequenzversatz und Übersprechen**

| Gegeben | Wert |
|---|---|
| Oszillatorfehler | 0,3 ppm |
| Trägerfrequenz | 3,7 GHz |
| Unterträgerabstand | 30 kHz |
| Modell | wie Aufgabe 1, CP 16 (reicht), kein Rauschen, kein Doppler |

**Modellwahl:** ✏️ *Ergänzt (fehlte als erster Satz):* „Ich beschreibe den Oszillatorfehler als festen relativen Versatz ε = Δf_Fehler/Δf und schätze seine Wirkung mit der ICI-Näherung 1 − sinc²(ε). Die gemeinsame Drehung (360°·ε pro Nutzteil) behandle ich getrennt, weil Piloten sie korrigieren.“

**(a) Frequenzfehler und ε – deine Rechnung:**
- Δf_Fehler = ppm·10⁻⁶·f_c = 0,3·10⁻⁶ · 3,7·10⁹ Hz = **1110 Hz** ✅
- ε = Δf_Fehler/Δf = 1110 Hz / (30·10³ Hz) = **0,037** ✅

**(b) Drehung pro Nutzteil – deine Rechnung:**
- 360° · 0,037 = 13,32° ≈ **13,3°** ✅

**(c) ICI und EVM – deine Rechnung:**
- ICI = 1 − sinc²(ε) = 1 − sinc²(0,037) = **0,004496** ≈ 0,45 % der Leistung ✅
  - ➕ Zwischenschritt: sinc(0,037) = sin(π·0,037)/(π·0,037) = sin(0,1162)/0,1162 ≈ 0,99775 → sinc² ≈ 0,99550.
- EVM = √(ICI/(1 − ICI)) = √(0,004496/0,995504) = **0,0672 = 6,72 %** < 8 % (64-QAM) ✅
- ➕ Deutung: Das reicht, verbraucht aber den größten Teil des Budgets. Unabhängige Fehler addieren sich quadratisch: Für Rauschen, PA und Phasenrauschen bleiben nur √(8² − 6,7²) = √(64 − 44,9) ≈ 4,4 %.
- ➕ Das ist der schlechteste Fall ohne Frequenzkorrektur. Real synchronisiert sich das Gerät auf die Basisstation (SSB), und der Restversatz ist viel kleiner.

**(d) Was zeigt der Kontrollversuch?**
Deine Antwort: „Drehung korrigiert, ICI bleibt.“
✏️ *Korrektur: Das beschreibt die Pilotkorrektur der gemeinsamen Drehung, nicht den Kontrollversuch.* Richtig ist:
- **Kontrollversuch:** Mit dem exakt bekannten ε zurückdrehen (ỹ[n] = r[n]·e^(−j2πεn/N)). Die Exponenten heben sich auf, deshalb verschwindet auch das ICI, und der EVM muss ≈ 0 sein. Ist er es nicht, steckt ein Implementierungsfehler im Programm, keine Physik.
- **Dieselben Daten für jedes ε:** So wird die Änderung nicht mit einer anderen Zufallsstichprobe verwechselt.
- **Fortlaufender Sampleindex:** Der Versatz dreht über alle Symbole und Präfixe weiter. Ein Neustart je Symbol erzeugt künstliche Phasensprünge.

**(e) Gültigkeitsgrenzen**
Deine Antwort (inhaltlich richtig, aber wörtlich von der Formelkarte): fester Versatz ohne Phasenrauschen; ICI-Formel ist eine Näherung für viele gleich starke Träger; im Versuch etwas größer, weil ZF schwache Träger verstärkt; gilt nur, wenn das CP ausreicht.
✏️ *Ergänzt, konkret:*
- Die 0,3 ppm werden als konstant angenommen (keine Temperaturdrift).
- Doppler vernachlässigt. Das ist berechtigt: Bei 2 m/s und 3,7 GHz ist f_D = v/λ = 2 m/s / 0,081 m ≈ 25 Hz, das ändert ε nur um 25/30 000 ≈ 0,001.

---

**Formelkarten (Kurzform)**

| Formel | Wann | Einheiten | Falle |
|---|---|---|---|
| N_CP ≥ L_h − 1; T_CP ≥ τ_max (T_s = T_u/N) | Reicht das Präfix fürs Echo? | Samples bzw. s; L_h zählt den direkten Pfad mit | direkten Pfad nicht gezählt; Samples und Zeit gemischt; TA-Anteil vergessen |
| H[k] = Σ h[ℓ]·e^(−j2πkℓ/N); Zweipfad H = 1 + a·e^(−j2πkd/N), \|H\| ≥ 1 − a; X̂ = Y/H | Kanalfaktor pro Träger, Entzerrung | a ohne Einheit, d (Verzögerung) in Samples, k Trägerindex | Vorzeichen, k·d/N nicht gekürzt; nur bei ausreichendem CP gültig; ZF verstärkt Rauschen mit 1/\|H\|² |
| ε = Δf_Fehler/Δf; Drehung 360°·ε pro Nutzteil; ICI ≈ 1 − sinc²(ε); EVM ≈ √(ICI/(1 − ICI)); Kontrolle ỹ = r·e^(−j2πεn/N) | Wirkung von Oszillatorfehler (ppm) oder Doppler | Δf_Fehler = ppm·10⁻⁶·f_c (+ f_D) in Hz; sinc im Bogenmaß; n fortlaufend | DEG oder π vergessen (Probe ε = 1 → 0); Drehung (korrigierbar) und ICI (bleibt) verwechselt; ICI = Leistung, EVM = Amplitude; Index-Reset |
