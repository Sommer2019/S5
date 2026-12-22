# KP09 – Abschlussquiz mit Lösungen

**1. Die MME fällt aus. Ein Roboter sendet sein Kamerabild und fährt dabei von Halle A in Halle B. Was passiert?**
- a) Nichts, Nutzdaten laufen ja nicht über die MME. (Nur die halbe Wahrheit: Für den Zellwechsel wird die MME gebraucht.)
- b) ✅ Das Bild läuft, bis der Zellwechsel nötig wird. Dann reißt die Verbindung ab, weil niemand den Pfad am S-GW umschaltet.
- c) Das HSS übernimmt die Aufgaben der MME. (Das HSS ist nur eine Teilnehmerdatenbank.)
- d) Das Bild stoppt sofort. (Die MME trägt keine Nutzdaten.)

**2. 20-MHz-LTE, Δf = 15 kHz, f_s = 30,72 MS/s. Wie viele Abtastwerte hat ein Nutzsymbol (ohne CP)?**
- a) 1200 (Das ist die Zahl der belegten Unterträger.)
- b) 1333 (20 MHz statt der Abtastrate eingesetzt: falsches Modell.)
- c) ✅ 2048, denn T_u = 1/Δf ≈ 66,7 µs und 30,72·10⁶ · 66,7·10⁻⁶ = 2048 = N_FFT.
- d) 100 (Das ist die RB-Zahl.)

**3. 10 MHz (50 RB), 16-QAM, 2 Layer, r = 0,5, η = 0,8. Informationsrate (Obergrenze)?**
- a) ✅ ≈ 26,9 Mbit/s, denn 50·12·14·4·2 = 67.200 bit/ms = 67,2 Mbit/s und · 0,5 · 0,8 = 26,88 Mbit/s.
- b) ≈ 53,8 Mbit/s (Layer doppelt gezählt.)
- c) ≈ 26,9 kbit/s („pro ms“ vergessen.)
- d) ≈ 13,4 Mbit/s (7 statt 14 Symbole: Slot statt Subframe.)

**4. Was ist der Preis für DFT-spread OFDM im LTE-Uplink?**
- a) Die Datenrate halbiert sich. (Die Rate ändert sich nicht.)
- b) ✅ Jeder Roboter bekommt einen zusammenhängenden RB-Block statt verstreuter Blöcke.
- c) Die PAPR steigt um ≈ 3 dB. (Umgekehrt: Sie sinkt, das ist der Gewinn.)
- d) Das CP muss doppelt so lang sein. (Kein Zusammenhang.)

**5. Ein Roboter ist 1,2 km von der Basisstation entfernt. Welchen Timing Advance braucht er?**
- a) 4 µs (Faktor 2 vergessen, nur der Hinweg.)
- b) ✅ 8 µs = 2·1200 m / (3·10⁸ m/s)
- c) 8 ms (Präfix falsch.)
- d) 0,8 µs (Zehnerpotenz falsch.)

**6. RRC und NAS – welche Aussage stimmt?**
- a) ✅ RRC läuft zwischen Roboter und eNodeB (Funkverbindung), NAS zwischen Roboter und MME (Anmeldung beim Kern).
- b) Beide sind Funkprotokolle der eNodeB. (NAS endet im Kern.)
- c) NAS läuft vor dem Random Access. (NAS braucht eine bestehende Funkverbindung.)
- d) Die eNodeB beantwortet NAS selbst. (Sie reicht NAS nur durch.)

**7. p = 0,2, HARQ-Wiederholung 8 ms. Mittlere Zusatzverzögerung?**
- a) 1,6 ms (p · 8 ms: falsches Modell, mehrfache Wiederholungen fehlen.)
- b) ✅ 2 ms, denn E[N] = 1/(1−0,2) = 1,25 Versuche, also 0,25 · 8 ms.
- c) 10 ms (E[N] · 8 ms: Der erste Versuch ist mitgezählt.)
- d) 40 ms (Das ist die RLC-Zeitskala.)

**8. RSRP eigen −80 dBm, Nachbar (voll ausgelastet) −86 dBm. SINR und Leistungsverhältnis?**
- a) ✅ 6 dB, Leistung × 4 (10^(6/10) ≈ 4)
- b) 6 dB, Leistung × 2 (× 2 ist das Amplitudenverhältnis, 20·lg.)
- c) 6 dBm, Leistung × 4 (Eine Differenz ist ein Verhältnis in dB, nicht dBm.)
- d) −80 dBm, also sehr gut (Das ist ein Pegel, keine Qualität.)

**9. Sehr große Hysterese und TTT, schneller Roboter. Folge?**
- a) Ping-Pong (Das entsteht bei zu *kleinen* Werten.)
- b) ✅ Zu später Wechsel: Die neue Zelle stört schon, das SINR bricht ein, die Verbindung kann abreißen.
- c) Keine Auswirkung. (Gerade bei Fahrt wirkt es; eine feste TTT ergibt eine längere Strecke.)
- d) Höhere Rate durch weniger Wechsel. (Das SINR sinkt, also sinkt auch die Rate.)

**10. SINR 22 dB, 64-QAM, RI = 2, nur 8 von 100 RB, Sendepuffer an der Basisstation fast leer, Backhaul 100 %. Ursache?**
- a) Der Scheduler bevorzugt andere (geringe Zuweisung). (Dann würden Daten im Puffer warten.)
- b) ✅ Transportengpass oberhalb der Basisstation: Es kommen keine Daten nach.
- c) Interferenz (Das SINR ist gut.)
- d) Wenige Layer (RI = 2.)
