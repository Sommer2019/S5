# KP01 – System und Signalmodell (Folien 1–22): Zusammenfassung

**Kapitelfrage (Campusnetz):** Kameras, Roboter und Handys sollen ein Netz teilen. Wo verliert ein Paket Zeit und Übertragungssicherheit, und welche Informationen brauchen wir, bevor wir eine Funktechnik auswählen?
**Antwort:** Anforderungen je Dienst als Zahlen, ein Ende-zu-Ende-Budget, saubere Pegelrechnung (dB/dBm, Modell begründen) und die Grenzen der Hardware (Antennengröße, Abtastrate, ADC-Auflösung). Begründen ist wichtiger als Formeln einsetzen.

## Themenblöcke
1. **Paketweg (A1).** UE → RAN → Transport → Core → Datennetz, in beide Richtungen (Uplink/Downlink). IP = Adresse, Core = fester Anker bei Mobilität. Ende-zu-Ende zählt der ganze Weg; im Lehrbudget ist der Funk mit 0,5 von 20 ms der kleinste Anteil.
2. **Fünf Ebenen (A1).** Anwendung · IP/Transport · RAN-Protokolle · Basisband · HF und Kanal. Störung suchen als Ort × Ebene. Signalstärke ≠ zugeteilte Ressourcen; Anforderung ≠ Funkparameter ≠ beobachtete Dienstgüte.
3. **Generationen (A1).** Jede Generation ändert vor allem die Ressourcenorganisation: GSM (Zeit/Frequenz) → UMTS (Code) → LTE (OFDMA-Raster) → 5G (flexibles Raster + 5G Core; NSA vs. SA) → 6G (IMT-2030, in Arbeit).
4. **Transceiver (A2).** Senden: Basisband → DAC → Mischer → PA/Filter → Antenne; Empfangen umgekehrt mit LNA und ADC. Basisband digital, HF analog, Kanal außerhalb des Geräts. Grenzen: Takt, Linearität (Senden), Dynamikbereich (Empfangen).
5. **Wellen (A2).** λ = c/f: höhere Frequenz → kürzere Welle → kleinere Antennen (≈ λ/2), mehr Elemente pro Fläche. Amplitude = Stärke, Phase = Lage im Zyklus. Zeiger A·e^(jφ) = zwei Zahlen (I, Q); Überlagerung = Zeiger addieren.
6. **dB und dBm (A3).** dB = Verhältnis, dBm = absolute Leistung bezogen auf 1 mW. Aus Malnehmen wird Addieren (Linkbudget). +3 dB ≈ ×2, +10 dB = ×10.
7. **Leistungen addieren (A3).** Unkorreliert → mittlere Leistungen in mW addieren (2 gleiche: +3 dB, 3 gleiche: +4,8 dB). Kohärent → Phase entscheidet (gleichphasig +6 dB, gegenphasig Auslöschung).
8. **Abtastung (A4).** f_s > 2B, sonst Aliasing (nicht korrigierbar) → Anti-Aliasing-Filter vor dem ADC. Kanalbandbreite ≠ belegte Bandbreite ≠ Abtastrate.
9. **Realer ADC (A4).** SQNR ≈ 6,02·b + 1,76 dB, ≈ 6 dB pro Bit; nur Obergrenze. Der Dynamikbereich muss zur Spanne laut–leise passen; Abhilfe: Bits, Leistungsregelung, Filter.

## Formelsammlung
| Formel | Wann | Einheiten |
|---|---|---|
| λ = c / f | Wellenlänge → Antennengröße, Elementabstand | c = 3·10⁸ m/s, f in Hz → λ in m |
| s(t) = A·cos(2πft + φ) = Re{A·e^(jφ)·e^(j2πft)} | Schwingung beschreiben, Zeiger überlagern | A z. B. V, f in Hz, φ in rad |
| G_dB = 10·lg(P₂/P₁) | Verhältnis: Gewinn, Verlust, Abstand | dB |
| P_dBm = 10·lg(P / 1 mW) ⇔ P = 1 mW·10^(P_dBm/10) | absolute Leistung | mW ↔ dBm |
| dBm ± dB = dBm; dBm − dBm = dB | Linkbudget, Pegelabstand | – |
| P_Σ = Σ P_i; bei n gleichen: L_Σ = L₁ + 10·lg n | mehrere unkorrelierte Quellen | in mW addieren |
| f_s > 2B | Mindest-Abtastrate (reell) | Hz → Samples/s |
| f_s = N / T_u | Abtastrate aus OFDM-Raster (LTE: 2048 / 66,7 µs = 30,72 MS/s) | N ohne Einheit, T_u in s |
| SQNR_dB ≈ 6,02·b + 1,76 | ADC-Rundungsrauschen, Dynamikbereich | b in Bit → dB |

## Typische Fallen
- dBm-Werte mehrerer Quellen direkt addieren (−90 + −90 ≠ −180 dBm).
- dB und dBm verwechseln (SQNR ist dB, kein dBm).
- Modellwahl nicht begründen („steht da“ reicht nicht: *warum* unkorreliert → Leistungen addieren).
- Formel ohne Gültigkeitsgrenze (SQNR nur für idealen, voll ausgesteuerten Wandler; +3 dB nur unkorreliert).
- Klammern und Exponenten: c / (3,5·10⁹), GHz = 10⁹.
- Zu viele Nachkommastellen (−86,9897 → −87,0 dBm).
- Starkes Signal mit „bekommt Ressourcen“ gleichsetzen.
- Abtastrate mit Kanal- oder belegter Bandbreite verwechseln; B halbieren statt verdoppeln.
- Nutzdaten-Bits und ADC-Auflösungs-Bits verwechseln.
