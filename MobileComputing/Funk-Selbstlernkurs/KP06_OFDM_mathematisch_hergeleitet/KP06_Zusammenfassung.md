# KP06 – OFDM mathematisch hergeleitet (Folien 123–153) · Zusammenfassung

**Roter Faden:** In der Halle kommen beim Roboter verzögerte Echos an. Gesucht ist eine Wellenform, deren Kanalwirkung sich einfach korrigieren lässt: viele langsame orthogonale Träger (IFFT), ein kopiertes Blockende als Schutz und nach der FFT ein einziger Kanalfaktor pro Träger.
**Leitfrage:** Welches Problem löst die lange Nutzdauer, welches erst das zyklische Präfix?
→ Die **lange Nutzdauer** macht das Echo relativ klein und jeden Träger flach. Das **Präfix** hält den Vorgänger aus dem Fenster und macht die Faltung zirkulär. Erst dann gilt exakt Y[k] = H[k]·X[k] + W[k].

## Themenblöcke

1. **Aufteilen (A1, 123–129):** Ein schneller Einzelträger (20 MHz → 50 ns pro Symbol) wird durch ein Echo von 0,7 µs über viele Symbole verschmiert. Viele schmale Träger haben lange Symbole (T_u = 1/Δf), das Echo ist dann nur noch ein kleiner Teil davon. Bei einem Abstand von genau 1/T_u sind die Träger orthogonal: Ihre sinc-Spektren überlappen sich, aber in der Mitte jedes Trägers liegen die Nullstellen der anderen. Die Projektion über T_u trennt sie.
2. **Erzeugen (A2, 130–136):** Die IFFT macht aus den QAM-Symbolen X[k] einen Zeitblock x[n]. Jedes Sample ist eine Summe gedrehter Zeiger aller Träger. Die FFT dreht zurück und liefert jedes Symbol einzeln. Vorzeichen (+ / −) und Normierung (1/N nur einmal) müssen zusammenpassen. Ein Nullsample ist eine Auslöschung in der Summe und kein verlorenes Symbol.
3. **Schützen (A3, 137–139, 141–144, 151–153):** Der Kanal faltet (lineare Faltung), dadurch ragt der Vorgänger ins Fenster. Eine Pause würde trennen, aber nicht zyklisch fortsetzen. Die Kopie des Blockendes (CP) macht beides, die Faltung im Fenster wird zirkulär. Mindestlänge N_CP ≥ L_h − 1. Kosten: Sendezeit ohne neue Daten (Beispiel: 1024/72 → 6,57 % der Gesamtzeit, 7,03 % der Nutzzeit).
4. **Entzerren (A4, 140, 145–150):** Die FFT macht aus der zirkulären Faltung pro Träger eine Multiplikation: Y[k] = H[k]·X[k] + W[k]. ZF teilt durch H und verstärkt das Rauschen bei kleinem |H|. MMSE fügt N₀/Eₛ im Nenner hinzu und dämpft dort. Das SNR eines Trägers legt der Kanal fest (|H|²·Eₛ/N₀), kein Entzerrer kann es verbessern.

## Formelsammlung

| Formel | Wann | Einheiten |
|---|---|---|
| T_u = 1/Δf (bei fester Bandbreite T_u ≈ N/B) | Symboldauer, Vergleich mit dem Echo | Hz → s |
| τ = Umweg/c (300 m ≙ 1 µs); Einzelträger T_s ≈ 1/B | Echoverzögerung, Vergleich | m, s |
| (1/T_u)∫₀^T_u e^(j2π(k−m)t/T_u) dt = δ_km | Orthogonalität begründen | k, m ganzzahlig |
| sinc(x) = sin(πx)/(πx) | Übersprechen bei Verstimmung | x = Abstand · T_u, Bogenmaß |
| x[n] = (1/N)·Σₖ X[k]·e^(+j2πkn/N) | Sender: IFFT | ohne Einheit |
| X[k] = Σₙ x[n]·e^(−j2πkn/N); N = 4: (−j)^(kn) | Empfänger: FFT; Rechnen von Hand | ohne Einheit |
| y[n] = Σ_ℓ h[ℓ]·x[n−ℓ]; mit CP: x[(n−ℓ) mod N] | Kanal im Sample-Takt | ℓ in Samples |
| N_CP ≥ L_h − 1; T_CP ≥ τ_max; T_s = T_u/N | Reicht das Präfix? | Samples bzw. s |
| η = N/(N+N_CP); α_ges = N_CP/(N+N_CP); α_u = N_CP/N | CP-Overhead | Samplezahlen |
| Y[k] = H[k]·X[k] + W[k] | Was pro Träger ankommt | komplex, normiert |
| ZF: X̂ = Y/H, Rauschleistung × 1/\|H\|² | einfachste Entzerrung | dB: 20·lg\|G\| |
| MMSE: G = H*/(\|H\|² + N₀/Eₛ) | Entzerrung mit Rauschen | N₀/Eₛ linear |
| SNR_k = \|H[k]\|²·Eₛ/N₀ | SNR auf einem Träger | linear bzw. dB |

**Rechenwege zum Entzerren (Beispiele):**
- *SNR auf einem Träger:* Eₛ/N₀ = 20 dB, |H| = 0,1 → in dB: SNR_k = Eₛ/N₀ + 20·lg|H| = 20 dB + 20·lg(0,1) = 20 − 20 = **0 dB**. Linear: 100 · 0,1² = 1 → 0 dB. ZF ändert daran nichts.
- *MMSE-Faktor:* Eₛ/N₀ = 20 dB → linear 10^(20/10) = 100 → N₀/Eₛ = 1/100 = 0,01. Bei |H| = 1: |G| = 1/(1² + 0,01) = 1/1,01 ≈ **0,99** (fast wie ZF, weil rauscharm).

## Typische Fallen

- **Kehrwert:** Mehr Träger in derselben Bandbreite → kleineres Δf → **längere** Symbole. kHz = 10³, Ergebnis in µs.
- **Orthogonalität:** Ein größerer Abstand ist **nicht** besser. Er muss genau ein ganzes Vielfaches von 1/T_u sein. sin(πx) im Bogenmaß rechnen.
- **IFFT/FFT:** Plus beim Sender, minus beim Empfänger. 1/N nur einmal. j² = −1, (−j)³ = +j. Ein Nullsample ist kein verlorenes Symbol.
- **Präfix-Länge:** L_h zählt Taps inklusive direktem Pfad → **minus 1**. Samples und Zeit über T_s = T_u/N umrechnen.
- **Overhead:** Auf den **Nenner** achten. Nur η + α_ges = 1. Das ist nur der CP-Overhead, nicht der gesamte Overhead.
- **Entzerrung:** Amplitude vs. Leistung (20·lg vs. 10·lg). Faktoren multiplizieren → dB addieren (×16 = 12 dB, nicht 9). N₀/Eₛ linear einsetzen. H* konjugieren. ZF erzeugt kein SNR. MMSE-Bias vor 16-QAM nachskalieren.
- **Bezeichnungen:** G_ZF und G_MMSE, T_s (Einzelträger) und T_u (OFDM) sauber trennen.
- **Gültigkeit:** Präfix ≥ Echo, Kanal im Block konstant, kein Frequenzversatz und kein Doppler. Sonst koppeln die Träger wieder (KP7).
