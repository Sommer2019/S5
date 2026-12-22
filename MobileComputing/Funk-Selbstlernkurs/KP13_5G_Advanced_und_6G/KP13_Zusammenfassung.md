# KP13 – 5G-Advanced und 6G (Folien 313–340) · Zusammenfassung

**Roter Faden:** Die nächste Ausbaustufe am Campus kritisch bewerten. Zu jedem Versprechen gehört die Prüffrage: nachgewiesen? Unter welchen Bedingungen? Mit welchen Kosten?

## Themenblöcke
1. **Standardisierungsstand (A1)**
   - Release 18 und 19 bilden 5G-Advanced. Release 19 ist seit 12/2025 eingefroren.
   - Release 20 = 5G-Advanced + 6G-Studien. Für 6G liefert es nur Berichte, keine Norm.
   - Release 21 soll die erste normative 6G-Spezifikation bringen (Plan: Functional Freeze 12/2028, ASN.1/OpenAPI-Freeze 03/2029).
   - IMT-2030 (ITU-R M.2160) ist ein Zielrahmen mit sechs Szenarien:
     - drei weiterentwickelt: Immersive ← eMBB, HRLLC ← URLLC, Massive ← mMTC
     - drei neu: Ubiquitous, AI and Communication, ISAC
   - Drei getrennte Ampeln: Standard, Gerät, Netz.
2. **5G-Advanced konkret (A2)**
   - Vier Arbeitsfelder: MIMO und Mobilität; Energie und einfache Endgeräte; KI/ML; NTN, Positionierung und industrielle Dienste.
   - RedCap: ≤ 20 MHz, 1–2 Rx, ≤ 2 Layer. eRedCap: ≈ 5 MHz, ≈ 10 Mbit/s. Die Anwendung bestimmt die Geräteklasse.
   - NTN: Laufzeit in ms statt µs, Doppler im Bereich ganzer Unterträger. Deshalb rechnet das Gerät TA und Frequenz aus GNSS-Position und Bahndaten vor.
   - Energie wird als Energie pro **erfolgreichem** Nutzbit unter einem genannten Lastprofil gemessen.
3. **ISAC (A3)**
   - Echos werden zur Messgröße: Laufzeit → Entfernung, Doppler → Bewegung.
   - Die Bandbreite bestimmt die Trennbarkeit zweier Ziele. Die Genauigkeit eines einzelnen Ziels hängt zusätzlich von SNR, Verfahren und Umgebung ab.
   - Preis: Ressourcen, Interferenz, Datenschutz.
4. **KI und Forschungskandidaten (A4)**
   - Kreislauf: Messdaten → Modell → Vorhersage → Entscheidung → Validierung.
   - Einen Einsatz beschreibt man über Aufgabe, Eingaben, Ausgaben, Betriebsgrenzen und überprüfbaren Nutzen.
   - Bei Verteilungswechsel braucht es ein Rückfallverfahren. Training und Pflege kosten Daten und Energie.
   - Sub-THz bringt viel Bandbreite, aber schwierige HF-Technik und Strahlen von etwa 1°.
   - RIS lenkt die Reflexion passiv.
   - Cell-free MIMO macht aus Störern Mitsender. Es braucht dafür Synchronisation, Kanalwissen und eine zentrale Einheit.
   - Alle drei sind Forschungskandidaten, keine Pflichtmerkmale.
5. **6G-Behauptung prüfen und offene Fragen (A5)**
   - Vorgehen: zerlegen → Bezug → Evidenz → Messbedingungen → Gleichzeitigkeit → messbare Forderung statt „perfekt“ → fehlende Nachweise und reproduzierbarer Vergleich.
   - Offene Felder: hohe Frequenzen, verteilte Kooperation, KI und Sensing, nachweisbarer Systemgewinn.
   - Regel: prüfbare Hypothese und faire Vergleichsbasis.

## Formelsammlung
| Formel | Wann | Einheiten |
|---|---|---|
| τ = d/c | Laufzeit der Funkstrecke (z. B. zum Satelliten), eine Richtung | d = **schräge** Entfernung in m, c = 3·10⁸ m/s → s |
| TA = 2d/c | Vorlauf beim Senden; NTN: ms ≫ CP | wie oben |
| f_D = (v/λ)·cos θ, ε = f_D/Δf | Doppler am Satelliten, Bruchteil eines Unterträgers | v in m/s, λ = c/f in m → Hz |
| E_bit = E_gesamt/N_erfolgreich = P/R_erfolgreich | Energieeffizienz vergleichen | P in W, R in Mbit/s → µJ/bit; R_erfolgreich = R·(1 − BLER) |
| τ = 2R/c ⇔ R = c·τ/2 | Entfernung aus der Echolaufzeit (monostatisch) | τ in s → m |
| ΔR ≈ c/(2B) | ideale Trennbarkeit zweier Ziele | B in **Hz** → m (100 MHz → 1,5 m; 1 GHz → 0,15 m) |
| σ_R ≈ ΔR/√(2·SNR) *(Zusatz, nicht auf den Folien)* | Streuung eines einzelnen Ziels | SNR linear → m |
| ΔL_FS = 20·lg(f₂/f₁) | Mehrdämpfung bei höherer Frequenz und **gleichem Gewinn** | dB (3,7 → 140 GHz: +31,6 dB) |
| G = 4π·A/λ² | Gewinn einer Antenne mit **gleicher Fläche** | A in m², λ in m → linear, dann 10·lg |
| N = −174 dBm/Hz + 10·lg B + NF | Rauschen bei großer Bandbreite | dBm |
| B_nötig = R/η | Plausibilität einer versprochenen Rate | R in bit/s, η in bit/s/Hz → Hz |
| T_Slot = 1 ms/2^µ | passt die Rahmenstruktur ins Latenzziel? | ms |

## Typische Fallen
- Plantermin (Freeze 2028/2029) als Liefertermin lesen. Release-Nummer als vorhandene Funktion lesen. IMT-2030-Ziel als Norm lesen.
- Höhe statt schräger Entfernung einsetzen. Einweg und Rundlauf verwechseln. Den Feeder Link vergessen. ms und µs verwechseln.
- Faktor 2 vergessen, bei TA wie beim Echo (R = c·τ/**2**).
- B in MHz statt Hz einsetzen. Auflösung als Genauigkeit ausgeben.
- Brutto statt erfolgreicher Bits rechnen. Leistung bei Volllast statt Lastprofil nehmen. Kehrwert (Bit/J) mit µJ/bit verwechseln.
- 10·lg statt 20·lg beim Frequenzverhältnis. „Gleiche Fläche“ mit „gleichem Gewinn“ verwechseln.
- Trefferquote auf den Trainingsdaten als Nachweis nehmen. Verteilungswechsel übersehen. Gegen eine schlecht eingestellte Vergleichsbasis messen.
- Rekordwerte aus verschiedenen Versuchen als „zugleich“ werten. „Perfekte Abdeckung“ als messbare Größe akzeptieren.
