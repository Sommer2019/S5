# Probeklausur Mobile Computing

**Modul:** Mobile Computing (Hüfner & Krämer)
**Bearbeitungszeit:** 120 Minuten
**Punkte:** 120 (Faustregel: 1 Punkt ≈ 1 Minute)
**Hilfsmittel:** ein selbst erstelltes Blatt (DIN A4), nicht programmierbarer Taschenrechner
**Hinweise:** Antworten in Stichpunkten genügen, wenn sie vollständig und begründet sind. Bei Rechenaufgaben müssen Ansatz, Einheiten und Zwischenschritte erkennbar sein. Alle benötigten Formeln stehen in der Formelsammlung unten. Die Musterlösung steht in [`Probeklausur_MC_Loesung.md`](Probeklausur_MC_Loesung.md).

| Teil | Thema | Punkte |
|---|---|---|
| A | Apps (Betriebssysteme, Anforderungen, Muster, Monetarisierung, eigene App) | 62 |
| B | Funk (Signale, Modulation, Linkbudget, OFDM, LTE/5G) | 46 |
| C | MDM und EMM | 12 |
| | **Summe** | **120** |

**Formelsammlung (wird in der Klausur gestellt)**

Die Formeln muss man nicht auswendig können, aber sicher anwenden. Bewertet werden Ansatz, Einsetzen mit Einheiten und Interpretation.

| Thema | Formel |
|---|---|
| Wellenlänge | λ = c / f, c ≈ 3 · 10⁸ m/s |
| Abtasttheorem | f_A > 2 · f_max |
| Leistungspegel | P [dBm] = 10 · log₁₀(P / 1 mW); umgekehrt P [mW] = 10^(P [dBm] / 10) |
| Faktor aus dB | Leistungsverhältnis: 10^(x / 10); Distanzverhältnis im Freiraum (Term 20 · log₁₀ d): 10^(x / 20) |
| Bits pro Symbol | log₂(M) bei M-QAM; Informationsbits pro Symbol = log₂(M) · R (R = Code-Rate) |
| Freiraumdämpfung | FSPL [dB] = 20 · log₁₀(d / km) + 20 · log₁₀(f / MHz) + 32,45 |
| Linkbudget | P_RX [dBm] = P_TX [dBm] + G_TX [dBi] + G_RX [dBi] − L_Pfad [dB] − L_sonst [dB] |
| Rauschleistung | N [dBm] = −174 dBm/Hz + 10 · log₁₀(B / Hz) + NF [dB] (thermische Rauschdichte bei ca. 290 K) |
| SNR und Reserve | SNR [dB] = P_RX [dBm] − N [dBm]; Link Margin [dB] = SNR − SNR_erforderlich |
| Shannon-Kapazität | C = B · log₂(1 + SNR), SNR linear = 10^(SNR [dB] / 10); bei weißem Rauschen N = N₀ · B |
| OFDM-Symbol | T_Symbol = T_Nutz + T_CP |
| 5G-NR-Numerologie | Δf = 15 kHz · 2^μ; Slotdauer = 1 ms / 2^μ (14 OFDM-Symbole pro Slot bei normalem CP) |

**Hilfswerte (dürfen ohne Herleitung verwendet werden)**

| Größe | Wert |
|---|---|
| log₁₀ 2 | 0,301 |
| log₁₀ 5 | 0,699 |
| log₁₀ 7 | 0,845 |
| log₂ 6 | 2,585 |
| log₂ 11 | 3,459 |
| 10 · log₁₀(20 · 10⁶) | 73,0 |

---

## Teil A – Apps (62 Punkte)

### Aufgabe A1 – Mobile Betriebssysteme (10 Punkte)

a) Nennen Sie für Android und iOS jeweils die nativen Programmiersprachen. Nennen Sie außerdem zwei plattformübergreifende Frameworks mit ihrer Sprache. *(3 P.)*

b) Nennen und erläutern Sie drei Nachteile plattformübergreifender Sprachen bzw. Entwicklungsframeworks. *(3 P.)*

c) Was ist das Besondere an Apps unter Android? Gehen Sie auf die Sandbox, die vier App-Komponenten und die Rolle des Betriebssystems beim Lebenszyklus ein. *(4 P.)*

### Aufgabe A2 – App-Kategorien (8 Punkte)

a) Nennen Sie die Kategorien von Apps aus der Vorlesung und vergleichen Sie sie in einer Tabelle nach den Kriterien Hardwarezugriff, Performance, Verteilung (Store) und Offline-Fähigkeit. *(5 P.)*

b) Ein Stadtmuseum möchte einen Rundgang-Guide anbieten. Besucher sollen ihn ohne Installation über einen QR-Code am Eingang starten können. Im Untergeschoss gibt es kein Netz. Welche Kategorie empfehlen Sie? Begründen Sie Ihre Wahl und nennen Sie eine Einschränkung. *(3 P.)*

### Aufgabe A3 – Anforderungen, Datenhaltung, Authentifizierung (12 Punkte)

**Szenario:** Ein Heizungsbauer entwickelt eine App für seine Servicetechniker. Die Techniker sehen ihre Aufträge, lesen Anlagendaten und Wartungshistorie der Kunden, fotografieren Typenschilder und lassen sich die Arbeit vom Kunden auf dem Gerät quittieren. In vielen Heizungskellern gibt es keinen Empfang.

a) Nennen Sie fünf Anforderungen, die sich allgemein an Software für mobile Geräte ergeben, und ordnen Sie jeder eine konkrete Konsequenz für die Techniker-App zu. *(5 P.)*

b) Die Vorlesung unterscheidet drei Szenarien der Datenhaltung auf dem Gerät. Beschreiben Sie sie kurz mit Vor- und Nachteilen. Wählen Sie ein Szenario für die Techniker-App und nennen Sie zwei Gegenmaßnahmen gegen die Risiken Ihrer Wahl. *(4 P.)*

c) Schlagen Sie ein Authentifizierungskonzept für die Techniker-App vor. Es soll sicher sein und trotzdem im Keller ohne Netz funktionieren. Nennen Sie mindestens zwei Verfahren aus der Vorlesung und begründen Sie die Kombination. *(3 P.)*

### Aufgabe A4 – Architekturmuster (10 Punkte)

a) Erläutern Sie MVC, MVP und MVVM. Beschreiben Sie jeweils, wer wen kennt und wer die View aktualisiert. Eine Skizze ist erlaubt. *(6 P.)*

b) Warum eignen sich gerade Muster, die UI und Logik trennen, für mobile Apps? Nennen Sie zwei Gründe, die mit Eigenschaften mobiler Plattformen zu tun haben. *(2 P.)*

c) Nennen Sie für zwei Plattformen bzw. Frameworks je ein konkretes Beispiel, wie sich MVVM umsetzen lässt. *(2 P.)*

### Aufgabe A5 – Entwickler werden: Monetarisierung (10 Punkte)

a) Warum bucht Google das Geld zurück, wenn eine App einen Kauf nicht per `acknowledge` bestätigt? Nennen Sie auch die Frist. *(2 P.)*

b) Eine App verkauft physische T-Shirts. Darf oder muss sie dafür die Google Play Billing Library verwenden? Begründen Sie. *(2 P.)*

c) Ein Nutzer schließt auf dem iPhone ein Abo ab und möchte es auch auf seinem Android-Tablet nutzen. Ist das möglich? Was muss der Anbieter dafür technisch bereitstellen? *(3 P.)*

d) Warum sind Kaufabfragen in den Billing-APIs asynchron gestaltet? Was folgt daraus für den App-Code beim Start der App? *(3 P.)*

### Aufgabe A6 – Transfer: Ihre eigene App (12 Punkte)

Beziehen Sie sich auf die App, die Sie im Kurs vorgestellt haben. Falls Sie keine vorgestellt haben, wählen Sie eine App, die Sie gut kennen.

a) **Stakeholder-Präsentation:** Beschreiben Sie in höchstens fünf Stichpunkten Nutzen, Zielgruppe und Alleinstellungsmerkmal der App, so wie Sie es einem Geldgeber ohne IT-Hintergrund präsentieren würden. *(3 P.)*

b) **Architektur für das Entwicklungsteam:** Skizzieren Sie die Architektur (Schichten bzw. Komponenten, Datenfluss, Datenhaltung, Backend oder Kommunikation). Ordnen Sie die App einem Architekturmuster zu und begründen Sie die Zuordnung ehrlich. *(4 P.)*

c) **Sprache und Plattform:** Begründen Sie die Wahl von Sprache bzw. Framework und Zielplattformen. Nennen Sie einen Nachteil Ihrer Wahl, der im Projekt wirklich aufgetreten ist, und wie Sie ihn gelöst haben. *(3 P.)*

d) **Plattformspezifika:** Nennen Sie zwei Stellen, an denen die App Besonderheiten von Android oder iOS ausnutzt oder berücksichtigen muss, z. B. Lebenszyklus, Berechtigungen oder Hintergrundausführung. *(2 P.)*

---

## Teil B – Funk (46 Punkte)

### Aufgabe B1 – Signale (8 Punkte)

a) Was ist eine Antenne? Erklären Sie, warum die Antennengröße mit der Wellenlänge zusammenhängt. *(2 P.)*

b) Wie kann man ein Rechtecksignal annähern? Erklären Sie, was die Darstellung im Frequenzbereich zeigt, und warum ein ideales Rechteck unendlich viel Bandbreite bräuchte. *(3 P.)*

c) Erklären Sie in eigenen Worten, was das Abtasttheorem (Formelsammlung) aussagt. Was passiert, wenn es verletzt wird? Mit welcher Frequenz muss man ein Audiosignal mit Frequenzen bis 20 kHz mindestens abtasten? *(3 P.)*

### Aufgabe B2 – Modulation und QAM (8 Punkte)

a) Erklären Sie, welche drei Eigenschaften einer Trägerschwingung man modulieren kann. Nennen Sie zwei Nachteile der Amplitudenmodulation. *(3 P.)*

b) Ein System kann 16-QAM mit Code-Rate ¾ oder 64-QAM mit Code-Rate ½ verwenden. Symbolrate und mittlere Sendeleistung sind gleich. Berechnen Sie die Informationsbits pro Symbol für beide Varianten. Welche Variante ist besser, und welche Angaben fehlen für eine eindeutige Entscheidung? *(5 P.)*

### Aufgabe B3 – Rechnen mit Pegeln und Linkbudget (14 Punkte)

a) Zwei unkorrelierte Signale kommen mit je −90 dBm am Empfänger an. Wie groß ist die Summenleistung in dBm? Rechnen Sie nachvollziehbar. *(2 P.)*

b) Berechnen Sie die Freiraumdämpfung über 1 km bei 700 MHz und bei 3,5 GHz. Um wie viel dB unterscheiden sie sich? Um welchen Faktor sinkt die Reichweite im Freiraummodell, wenn das Linkbudget gleich bleibt? *(4 P.)*

c) Eine Verbindung hat folgende Werte:

| Größe | Wert |
|---|---|
| Sendeleistung | 30 dBm |
| Antennengewinn Sender | 8 dBi |
| Antennengewinn Empfänger | 0 dBi |
| Pfaddämpfung | 110 dB |
| Sonstige Verluste (Kabel, Körper) | 3 dB |
| Kanalbandbreite | 20 MHz |
| Rauschzahl des Empfängers | 5 dB |
| Benötigtes SNR für das gewählte MCS | 10 dB |

Berechnen Sie den Empfangspegel, die Rauschleistung, das SNR und die verbleibende Reserve (Link Margin). Bewerten Sie das Ergebnis kurz. *(5 P.)*

d) Eine Verbindung hat ein SNR von 10 dB. Die Bandbreite wird verdoppelt. Berechnen Sie, um welchen Faktor die Shannon-Kapazität wächst,
- Fall 1: wenn das SNR gleich bleibt,
- Fall 2: wenn die empfangene Gesamtleistung gleich bleibt und weißes Rauschen dominiert.

Erklären Sie den Unterschied. *(3 P.)*

### Aufgabe B4 – OFDM und OFDMA (8 Punkte)

a) Warum verteilt OFDM die Daten auf viele langsame Unterträger statt auf einen schnellen Einzelträger? *(2 P.)*

b) Wie wird das zyklische Präfix (CP) gebildet, und wozu dient es? *(2 P.)*

c) Ein OFDM-Nutzblock umfasst 1024 Samples, das CP 72 Samples. Berechnen Sie den Anteil des CP an der gesamten Symbolzeit und bezogen auf die Nutzzeit. *(2 P.)*

d) Erklären Sie Resource Element und Resource Block. Was unterscheidet OFDMA von OFDM? *(2 P.)*

### Aufgabe B5 – LTE und 5G (8 Punkte)

a) Erklären Sie die Numerologie in 5G NR. Ergänzen Sie die Tabelle für normales CP mit 14 OFDM-Symbolen pro Slot. *(3 P.)*

| μ | Unterträgerabstand Δf | Slotdauer |
|---|---|---|
| 0 | | |
| 1 | | |
| 2 | | |
| 3 | | |

b) Unterscheiden Sie 5G Non-Standalone (NSA) und Standalone (SA). *(2 P.)*

c) Ein Automobilzulieferer plant ein privates 5G-Campusnetz. Es soll fahrerlose Transportsysteme mit niedriger Latenz steuern und gleichzeitig Tablets der Mitarbeiter mit Breitband versorgen. Erklären Sie, wie Network Slicing und eine lokale UPF (Edge) dabei helfen. Nennen Sie eine Grenze von Slicing. *(3 P.)*

---

## Teil C – MDM und EMM (12 Punkte)

### Aufgabe C1 – Begriffe und Umsetzung (6 Punkte)

a) Was ist der Unterschied zwischen MDM und EMM? Erläutern Sie dabei MAM und MCM. *(3 P.)*

b) Nennen Sie vier Möglichkeiten zur technischen Umsetzung von MDM bzw. EMM. *(2 P.)*

c) Wie unterscheidet sich der Lebenszyklus eines Smartphones von dem eines klassischen PCs? Nennen Sie zwei Unterschiede. *(1 P.)*

### Aufgabe C2 – Szenario Pflegedienst (6 Punkte)

Ein ambulanter Pflegedienst mit 80 Pflegekräften dokumentiert Pflegeleistungen künftig auf Smartphones. Dabei werden Gesundheitsdaten verarbeitet.

a) Welche grundsätzlichen Strategien zur Zulassung mobiler Geräte kann der Pflegedienst verfolgen? Nennen Sie je einen Vor- und einen Nachteil. Empfehlen Sie eine Strategie und begründen Sie die Empfehlung. *(4 P.)*

b) Eine Pflegekraft meldet, dass ihr Diensthandy gestohlen wurde. In welcher Reihenfolge sollten Remote-Wipe und Sperrung der SIM-Karte erfolgen, und warum? Welche Sicherheitsfunktionen von iOS/Android schützen die Daten, falls der Wipe nicht ankommt? *(2 P.)*
