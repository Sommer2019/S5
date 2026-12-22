# KP10 – 5G NR im Detail (Folien 229–250): Zusammenfassung

**Roter Faden:** LTE hatte einen festen Parametersatz. NR behält OFDM, lässt aber Raster, Strahlen, Referenzen und Teilbandbreiten wählen. Jede Wahl hat einen Preis, deshalb braucht Flexibilität Planung.

## 1. Numerologie (229–232)
- Jede Stufe µ verdoppelt Δf und halbiert Nutzsymbol, Slot und CP. Die Kachelfläche Δf·T_u = 1 bleibt gleich, also gibt es **keine zusätzliche Kapazität**.
- Großes µ: kleineres ε (weniger ICI), kurze Slots. Preis: kürzeres CP.
- Kleines µ: verträgt lange Echos, ist aber empfindlich gegen Frequenzfehler, besonders bei hoher f_c.
- Campus: Lagerhalle (450 m Echo, 3,75 GHz, 0,2 ppm, 10 m/s) → **µ = 1**.

## 2. Frequenzbereich, Raster, Datenrate (233–235, 247–250)
- FR1 410 MHz–7,125 GHz, FR2-1 24,25–52,6 GHz, FR2-2 52,6–71 GHz. Ein Frequenzbereich ordnet HF-Anforderungen, er ist **keine Zuteilung**. Band, Bandbreite, Duplex und Region müssen gemeinsam geprüft werden.
- Belegt ist nur das Raster aus N_RB · 12 Trägern, der Rest ist Schutzband (100 MHz, 30 kHz → 273 RB → 98,28 MHz).
- Rate = Ressourcenbudget / Zeit als Obergrenze. Beispiel: 273 RB, 12 Datensymbole, 256-QAM, 2 Layer, r = 0,75, η = 0,9 → **≈ 849 Mbit/s**.

## 3. Vom Einschalten bis zur Datenzuweisung (236–242)
- **SSB** (PSS + SSS + PBCH, 4 Symbole × 240 Träger) wird als **Strahlschwenk** gesendet. Das Gerät wählt den stärksten SSB und kennt damit Zeitlage, Zelle und Strahl.
- **Random Access:**
  - Msg1 Präambel (an den SSB gekoppelt → die Basisstation kennt Strahl und Laufzeit)
  - Msg2 RAR (TA, Uplink-Zuteilung, vorläufige Kennung)
  - Msg3 Identität
  - Msg4 Konkurrenzauflösung. Der Verlierer startet nach einem Backoff neu.
- **Referenzsignale:** DM-RS (Kanalschätzung für genau diese Übertragung), CSI-RS (Messung → RI/PMI/CQI), PT-RS (Phasendrift, vor allem FR2).
- **Zuweisung:** Im CORESET liegt der PDCCH. Eine DCI sagt, wo und wie Daten auf PDSCH oder PUSCH laufen.
- Jede Steuer- und Referenzkachel fehlt den Daten. Beispiel: +1 DM-RS → 849 → 778 Mbit/s.

## 4. Energie und Latenz (243–246)
- **BWP:** ein Teilbereich des Trägers mit eigener Numerologie, er spart Verarbeitungsaufwand. Preis: Konfiguration, Umschaltzeit, kleinere Spitzenrate.
- **Latenz:** T_E2E ist eine Summe. Slot und Mini-Slot verkürzen nur den Funkanteil (Lehrbilanz: 0,5 von 20 ms). Der größte Hebel liegt am beeinflussbaren Engpass (z. B. Edge statt Mini-Slot).
- Für kritische Befehle zählt der schlechte Fall (HARQ-Wiederholungen), nicht der Mittelwert.

## Formelsammlung (Formel – wann – Einheiten)
| Formel | Wann | Einheiten |
|---|---|---|
| Δf = 15 · 2^µ kHz | Raster zu µ | µ ohne Einheit → kHz |
| T_slot = 1/2^µ ms; T_u = 1/Δf | Zeitauflösung | Slot in ms; Δf in Hz → T_u in s |
| T_CP ≈ 4,69 µs / 2^µ; τ = Umweg/c ≤ T_CP | Passt das Echo? | µs; 300 m ≙ 1 µs |
| ε = (ppm·10⁻⁶·f_c + f_D)/Δf; ICI ≈ 1 − sinc²(ε) | Frequenzfehler bewerten | Hz; ε ohne Einheit; RAD |
| B_grid = N_RB · 12 · Δf | Belegte Breite | N_RB aus Tabelle; kHz → MHz |
| R ≈ N_RB · 12 · N_sym · Q_m · L · r · η / T_slot | Kapazitätsschätzung | Q_m in bit, T in s → bit/s |
| B_SSB = 240 · Δf_SSB | Passt der SSB in Kanal oder BWP? | kHz → MHz |
| TA = 2d/c | Uplink-Vorlauf (Msg2) | m, m/s → s |
| R_neu ≈ R_alt · N_Daten,neu / N_Daten,alt | Kosten zusätzlicher Steuerung/Referenzen | Verhältnis |
| B_BWP = N_RB,BWP · 12 · Δf | BWP dimensionieren | kHz → MHz |
| T_E2E = T_Warten + T_Funk + T_Verarb. + T_Transport + T_App | Dienstziel prüfen | ms; T_Funk = Symbole/14 · 1/2^µ ms |
| ΔT = T_Anteil · (1 − 1/k) | Wo verbessern? | ms |
| HARQ-Zuschlag ≈ (E[N] − 1) · T_Wdh, E[N] = 1/(1−p) | Mittlere Zusatzzeit | ms |

## Typische Fallen
- 2^µ ≠ 2·µ. CP-**Anteil** und **absolute** CP-Dauer verwechseln, für Echos zählt die absolute Dauer.
- Im sinc das π vergessen oder den Rechner auf DEG lassen.
- Kanalbandbreite ≠ belegte Rasterbreite ≠ BWP-Breite ≠ Abtastrate. Die 12 Träger pro RB vergessen.
- Exponent und Präfix beim Umrechnen in Mbit/s (8,49·10⁸ bit/s = 849 Mbit/s, nicht 8,49). Ohne Plausibilität (bit/s/Hz) fällt das nicht auf.
- Overhead doppelt abziehen (Datensymbole **und** η für dasselbe). Layer zweimal zählen.
- Begriffe-Definition statt der gefragten Wirkung („Was weiß das Gerät danach?“).
- Eine kürzere Funkzeit als kürzere E2E-Zeit verkaufen. E[N] auf die ganze E2E-Zeit statt nur auf die Wiederholungskosten anwenden.
- Gültigkeitsgrenzen zu allgemein („simples Modell“) statt konkret mit Zahl und Bezug zur Aufgabe.
