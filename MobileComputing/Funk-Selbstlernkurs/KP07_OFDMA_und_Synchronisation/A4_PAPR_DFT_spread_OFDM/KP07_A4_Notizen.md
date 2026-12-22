### Abschnitt 4 – Folien 171–173: PAPR und DFT-spread OFDM

**Kernidee:** Viele unabhängige OFDM-Träger addieren sich gelegentlich in Phase → hohe Leistungsspitzen (PAPR). Der Verstärker braucht Reserve (Backoff) → schlechter Wirkungsgrad; zu wenig Reserve → Clipping → Verzerrung im Band (EVM) und Abstrahlung in Nachbarkanäle. Lösung im Uplink: DFT vor der Unterträgerabbildung → einträgerartiges Signal, ca. 3 dB weniger PAPR. Preis: zusammenhängende Blöcke, in NR nur eine Schicht.

**Begriff:** **PAPR** (Peak-to-Average Power Ratio) = Spitzenleistung / mittlere Leistung.

**F1: Spitzenleistung 10-mal so groß wie die mittlere Leistung – PAPR in dB?**
✅ 10 dB, weil Leistungsverhältnis → 10·lg(10).
- Falle „20 dB (20·lg 10)“: 20·lg nur für Amplitudenverhältnisse.
- Falle „3,16 dB“: √10 ≈ 3,16 ist der Crest-Faktor als Faktor, nicht in dB (20·lg 3,16 = 10 dB).
- Falle „1 dB (lg 10)“: Faktor 10 vor dem lg vergessen.

**F2: Verstärker mit zu wenig Reserve – was passiert?**
✅ Spitzen werden abgeschnitten (Clipping): Verzerrung im eigenen Band (EVM steigt) und Abstrahlung in Nachbarkanäle.
- Falle „nichts Schlimmes, Spitzen sind selten“: Schon seltenes Clipping erzeugt messbare EVM und Außerbandabstrahlung.
- Falle „nur der Wirkungsgrad sinkt“: Der Wirkungsgrad sinkt bei mehr Reserve, nicht bei weniger.
- Falle „PAPR steigt“: Abschneiden senkt die PAPR des Ausgangssignals – auf Kosten der Signalqualität.

**F3: Warum DFT-spread OFDM vor allem im Uplink?**
✅ Endgeräte mit Akku und kleinem Verstärker profitieren von niedriger PAPR; die Basisstation hat einen großen, netzbetriebenen Verstärker und bedient viele Nutzer mit verstreuten Blöcken.
- Falle „Downlink braucht keinen CP“: CP gibt es in beiden Richtungen.
- Falle „höhere Datenrate pro Block“: Die Rate pro Block steigt nicht.
- Falle „im Uplink keine Piloten nötig“: Piloten bleiben in beiden Richtungen.

**Aufgabe (eigene Aufgabe): 16 Träger gleicher Amplitude**

- **Modellwahl** ✏️ *Korrektur: fehlte.* ➕ Schlimmster Fall: alle 16 Träger mit gleicher Amplitude gleichzeitig in Phase (kohärente Addition der Amplituden); mittlere Leistung aus unkorrelierter Addition (KP1). Wirkungsgrad nach dem Lehrmodell η ≈ η_max · 10^(−Backoff/20).

**a) PAPR im schlimmsten Fall** ✅
- Spitzenamplitude 16a → Spitzenleistung (16a)² = 256a²
- mittlere Leistung 16 · a² = 16a²
- PAPR = 256a² / 16a² = **16 → 10·lg 16 ≈ 12 dB**

**b) Crest-Faktor**
- Crest-Faktor = √PAPR = √16 = **4** (Amplitudenverhältnis)
- in dB: 20·lg 4 ≈ **12 dB** ✏️ *Korrektur: nicht 24 dB – das Leistungsverhältnis 16 wurde mit 20·lg umgerechnet (doppelt gezählt). Leistungs- und Amplitudenverhältnis desselben Signals ergeben denselben dB-Wert. Plausibilität: 24 dB wären Faktor 250 in der Leistung, bei 16 Trägern geht maximal 16.*

**c) Wirkungsgradvorteil DFT-s-OFDM**
- Backoff-Differenz: 12 dB − 4 dB = 8 dB ✅
- Faktor: 10^(8/20) ≈ **2,5** ✏️ *Korrektur: nicht 6,3 – das Lehrmodell skaliert mit der Amplitude (/20), nicht mit der Leistung (/10).*
- Probe mit η_max = 50 %: OFDM 50 % · 10^(−12/20) ≈ 12,6 %; DFT-s 50 % · 10^(−4/20) ≈ 31,5 % → 31,5 / 12,6 ≈ 2,5.

**d) Warum Uplink, nicht Downlink – und was kostet es?**
- Das Endgerät (z. B. Roboter, UE) hat Akku und einen kleinen Verstärker → niedrige PAPR spart Energie bzw. erlaubt mehr Sendeleistung am Zellrand → DFT-s-OFDM sinnvoll. ✅
- Die **Basisstation (gNB)** ist feste Infrastruktur mit Netzstrom und großem Verstärker und muss im Downlink mit allen Nutzern gleichzeitig „reden“. ✏️ *Korrektur: nicht „die Antenne“ – der Verstärker gehört zur Basisstation, die Antenne strahlt nur ab.*
  ➕ Genauer: Der gNB bedient viele Nutzer mit **verstreuten** Blöcken; DFT-s-OFDM bräuchte **zusammenhängende** Blöcke.
- **Kosten** ✏️ *Korrektur: fehlten.* ➕ Zusammenhängende Zuweisung → Scheduler weniger frei (weniger Frequenzdiversität); in NR nur **eine Schicht (Layer)** → keine MIMO-Spitzenraten; zusätzliche DFT/IDFT-Verarbeitung.

- **Gültigkeitsgrenzen** ✏️ *Korrektur: fehlten.*
  ➕ Der schlimmste Fall (alle in Phase) tritt praktisch fast nie auf; real dimensioniert man nach einer Überschreitungswahrscheinlichkeit (z. B. 0,1 % oder 1 %) – deshalb deutlich weniger als 12 dB Backoff nötig.
  ➕ Das Wirkungsgrad-Modell ist schematisch: Der echte Wirkungsgrad hängt von der Verstärkerklasse ab und wird durch Vorverzerrung (DPD) und Spitzenbegrenzung (Crest Factor Reduction) verbessert.
  ➕ Analoge Spitzen zwischen den Samples werden nur mit Überabtastung richtig erfasst.

**Formelkarten (Kurzform)**

| Formel | Wann | Einheiten | Falle |
|---|---|---|---|
| PAPR = max\|x\|² / E[\|x\|²]; dB = 10·lg | Wie viel Reserve braucht der Verstärker? | Verhältnis ohne Einheit | Leistung → 10·lg; schlimmster Fall PAPR = N (N Träger in Phase), praktisch per Überschreitungswahrscheinlichkeit |
| Crest-Faktor = √PAPR; dB = 20·lg | Spitze/Effektivwert der Amplitude | Verhältnis ohne Einheit | Gleicher dB-Wert wie die PAPR; nie Leistungsverhältnis mit 20·lg rechnen |
| η ≈ η_max · 10^(−Backoff/20) (Lehrmodell) | Was kostet die Reserve? | Backoff in dB, η in % | /20, nicht /10; Vergleich zweier Backoffs: Faktor = 10^(ΔBackoff/20); nur schematisch |
| QAM → M-DFT → RB-Abbildung → N-IFFT → CP (DFT-s-OFDM) | Uplink mit niedriger PAPR (Akku, Zellrand) | M zugewiesene Unterträger < N | Raster, Piloten, CP bleiben; nur mit zusammenhängenden Blöcken; in NR nur eine Schicht |
