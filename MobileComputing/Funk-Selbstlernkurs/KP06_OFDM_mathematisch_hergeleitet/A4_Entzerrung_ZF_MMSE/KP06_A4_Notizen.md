### Abschnitt 4 – Folien 140, 145–150: Ein Faktor je Träger, Entzerrung mit ZF und MMSE

**F1 (Quiz): In der Halle gibt es mehrere Echos. Warum braucht der OFDM-Empfänger trotzdem pro Unterträger nur einen komplexen Entzerrerkoeffizienten?**
→ ✅ Mit dem Präfix ist die Faltung im Fenster zirkulär, und die FFT macht daraus pro Träger eine einzige Multiplikation: Y[k] = H[k]·X[k] + W[k].
- Falle „das Präfix löscht die Echos“: Die Echos bleiben, sie stecken jetzt in H[k].
- Falle „alle Träger sehen denselben Kanal“: H[k] ist für jeden Träger anders (frequenzselektiv, Einbrüche alle 1/τ). Deshalb gibt es einen Koeffizienten *je* Träger.
- Falle „Rauschen nach der FFT verschwunden“: W[k] bleibt.

**F2 (Quiz): Ein Träger liegt im Einbruch, |H| = 0,1. Was macht Zero Forcing?**
→ ✅ Es verstärkt die Rauschamplitude um den Faktor 10, also die Rauschleistung um +20 dB. Das SNR dieses Trägers bleibt schlecht.
- Falle „rauschfrei wiederhergestellt“: ZF entfernt nur den Kanaleinfluss, nicht das Rauschen.
- Falle „+10 dB“: Amplitude vs. Leistung, richtig ist 20·lg(10) = 20 dB.
- Falle „schaltet den Träger ab“: Das tut ZF nicht (MMSE dämpft ihn eher).

**F3 (Anwenden): Träger A |H_A| = 0,25, Träger B |H_B| = 1,0, Eₛ/N₀ = 10 dB. a) |G| mit ZF und MMSE, b) Rauschverstärkung durch ZF auf A in dB, c) SNR auf A nach der Entzerrung, d) Warum MMSE auf A, was kostet es, Modellwahl und Grenzen?**

*Modellwahl:* ➕ Y[k] = H[k]·X[k] + W[k] pro Träger. Das gilt, weil das Präfix reicht, der Kanal im Block konstant ist und die Synchronisation stimmt. Außerdem ist angenommen, dass H und N₀/Eₛ exakt bekannt sind.

*dB → linear:* Eₛ/N₀ = 10^(10/10) = 10 → N₀/Eₛ = 0,1

a) ✏️ *Korrektur Bezeichnungen: G_ZF und G_MMSE getrennt benennen (nicht beide „|G_A|“); im Zähler |H| (Betrag, |H*| = |H|).*
- |G_ZF,A| = 1/|H_A| = 1/0,25 = **4**
- |G_MMSE,A| = |H_A| / (|H_A|² + N₀/Eₛ) = 0,25 / (0,0625 + 0,1) = 0,25 / 0,1625 ≈ **1,54**
- |G_ZF,B| = 1/1 = **1**
- |G_MMSE,B| = 1 / (1 + 0,1) ≈ **0,91**
- ➕ Bei starkem Kanal (B) sind ZF und MMSE fast gleich, bei schwachem Kanal (A) verstärkt MMSE deutlich weniger.

b) |G_ZF,A|² = 16 → 10·lg(16) = 20·lg(4) ≈ **+12 dB** ✏️ *Korrektur: nicht +9 dB. Faktoren multiplizieren → dB addieren: 16 = 4·4 → 6 dB + 6 dB = 12 dB.*
➕ Merkhilfe: ×2 ≈ 3 dB, ×4 ≈ 6 dB, ×10 = 10 dB, ×16 ≈ 12 dB, ×100 = 20 dB.

c) ➕ *(war offen)* ZF verstärkt Signal und Rauschen gleich, die Entzerrung ändert das SNR also nicht. Der Kanal hat es schon festgelegt:
SNR_A = |H_A|² · Eₛ/N₀ = 0,0625 · 10 = 0,625 → 10·lg(0,625) ≈ **−2 dB**
(oder: 10 dB + 20·lg(0,25) = 10 dB − 12 dB = −2 dB)
➕ Das Signal ist auf Träger A schwächer als das Rauschen. Kein Entzerrer repariert das.

d) MMSE verursacht im Bereich kleiner Kanalbeträge deutlich weniger Rauschverstärkung als ZF.
➕ *Warum besser:* MMSE minimiert den *gesamten* Fehler. Grob: EVM_ZF ≈ √(0,1·16) ≈ 126 %, EVM_MMSE ≈ √((1−0,38)² + 0,1·1,54²) ≈ 78 %. Beide sind schlecht, Träger A ist bei 10 dB praktisch unbrauchbar. Gerettet werden seine Bits durch die Codierung über viele Träger (LDPC, LLRs aus KP5). MMSE liefert dem Decoder weniger falsche „Sicherheit“.
➕ *Kosten:* Das Ergebnis ist verzerrt (Bias). G·H ≈ 1,54 · 0,25 ≈ 0,38, das Symbol hat nur etwa 38 % seiner Sollgröße, die Punkte rutschen nach innen. Bei QPSK ist das egal, bei 16-QAM muss man vor der Entscheidung nachskalieren. MMSE braucht außerdem eine Schätzung von N₀.

*Gültigkeitsgrenzen:* ➕ Schätzfehler in H werden mit entzerrt. Doppler oder ein Frequenzversatz koppeln die Träger wieder, dann gilt die Gleichung pro Träger nicht mehr (KP7). Ein zu kurzes Präfix führt zum selben Problem.

---

**Formelkarten A4 (Kurzform)**

| Formel | Wann | Einheiten | Falle |
|---|---|---|---|
| Y[k] = H[k]·X[k] + W[k] | Was kommt pro Träger an, wie korrigiert man es | alles komplex, normiert; H[k] = DFT der Taps (KP3: H(f) = 1 + a·e^(−j2πfτ)) | H ist komplex (Betrag und Phase) und für jeden Träger anders; gilt nur mit CP, konstantem Kanal, Synchronisation |
| ZF: X̂ = Y/H = X + W/H, Rauschleistung × 1/\|H\|² | Einfachste Entzerrung, Rauschverstärkung berechnen | \|G\| = 1/\|H\|; dB: 20·lg\|G\| | Amplitude vs. Leistung; ZF ändert das SNR nicht; explodiert bei \|H\| → 0 |
| MMSE: G = H*/(\|H\|² + N₀/Eₛ) | Entzerrung bei nicht vernachlässigbarem Rauschen | N₀/Eₛ = 1/SNR **linear** | dB nicht direkt einsetzen; H* konjugieren; Bias (G·H < 1) vor 16-QAM-Entscheidung nachskalieren |
| SNR_k = \|H[k]\|²·Eₛ/N₀ (in dB: SNR + 20·lg\|H\|) | SNR auf einem Träger nach dem Kanal | linear bzw. dB | gilt vor *und* nach ZF gleich; Entzerrer erzeugt kein SNR |
