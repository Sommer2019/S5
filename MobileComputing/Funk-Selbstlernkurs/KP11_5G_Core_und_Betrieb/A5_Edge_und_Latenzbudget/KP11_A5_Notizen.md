### Abschnitt 5 – Folien 263–264 + 271–275 (+ RTT von 266): Edge, lokale UPF, Diagnosekette, Latenzbudget

**Begriffe**
- **Edge Computing mit lokaler UPF:** Eine UPF und ein Server mit der Anwendung (Edge-App) stehen im Werk, der Datenpfad wird kurz: Roboter → gNB → lokale UPF → Edge-App. Das ist möglich, weil Steuer- und Nutzdatenfunktionen getrennt sind (A2).
- **Grenze von Edge:** Ein kurzer Pfad hilft nur, wenn der Dienst dort verfügbar ist. Anwendung, Rechenleistung und Mobilität bleiben Teil des Entwurfs.
- **RTT (Round Trip Time):** Umlaufzeit von Anfrage und Antwort über den betrachteten Pfad, also hin **und** zurück.
- **Diagnosekette:** Signalstärke (RSRP) → Signalqualität (SINR, BLER) → Ressourcenzuweisung (MCS, Layer, RB) → Dienstqualität (RTT, Verlust, Goodput). **Jede Hypothese braucht eine passende Messgröße.**
  - schlechter Funk → zuerst Signalstärke/-qualität auffällig
  - überlastete Zelle → Pegel/Qualität gut, Ressourcenzuweisung schlecht
  - Transportstau → alles Funkseitige gut, nur die Dienstqualität schlecht
  - überlasteter Server → Ping ok, Antwortzeit der Anwendung hoch

---

**F1 (Quiz): Lokale UPF, aber die Anwendung läuft nur im Rechenzentrum?**
→ ✅ Kaum Gewinn, eher etwas schlechter. Die Pakete müssen trotzdem ins Rechenzentrum.
- ❌ „deutlich besser“: Ohne Dienst am Edge gibt es keinen kurzen Pfad.
- ❌ „Kontrollebene entlastet“: Die Kontrollebene liegt nicht im Nutzdatenweg.
- ❌ „Funkzeit kürzer“: Am Funk ändert sich nichts.

**F2 (Quiz): RSRP, SINR, BLER und Ressourcen gut, RTT hoch, 1 % Verlust?**
→ ✅ Das Problem liegt hinter dem Funk, z. B. ein Stau im Transportnetz.
- ❌ schlechter Funk: Dann wären RSRP/SINR/BLER schlecht.
- ❌ überlastete Zelle: Dann wäre die Ressourcenzuweisung schlecht.
- ❌ Numerologie: passt zu keiner der Messungen.

**F3 (Quiz): Budget 14 ms (eine Richtung) vs. gemessene RTT 22 ms?**
→ ✅ Die Werte sind nicht direkt vergleichbar. Die RTT enthält Hin- und Rückweg, das Budget nur eine Richtung.
- ❌ „Budget falsch“ / „Messung falsch“: Es werden einfach verschiedene Größen verglichen.
- ❌ „RTT immer genau doppelt“: Das gilt nur bei symmetrischen Wegen und gleicher Abgrenzung.

**F4 (Folienaufgabe 272–275): 20 ms trotz kurzem Slot**
Gegeben: Funk 0,5 ms · Scheduling 2 ms · RAN-Verarbeitung 1,5 ms · Transport 8 ms · Anwendung 8 ms. Die Anteile sind additiv und überlappen sich nicht.

✏️ *Ergänzt (fehlte am Anfang): **Modellwahl:** additive, nicht überlappende Anteile einer Richtung, T = T_Funk + T_Sched + T_RAN + T_Transport + T_App.*

- **a)** T = 0,5 + 2 + 1,5 + 8 + 8 = **20 ms** ✏️ *Schreibweise: führende Null mitschreiben (0,5 statt ,5).*
- **b) Option 1, Funkzeit halbieren:** ΔT = 0,5 − 0,25 = **0,25 ms** → 20 − 0,25 = **19,75 ms** → 0,25 / 20 = **1,25 %**
- **c) Option 2, Transport 8 → 2 ms:** ΔT = 8 − 2 = **6 ms** → 20 − 6 = **14 ms** → 6 / 20 = **30 %**
- **d) Vergleich:** Option 2, weil 30 % > 1,25 %.
  - ✏️ *Ergänzt (fehlte): **Deutung:** Der Funk ist nur 0,5 von 20 ms = 2,5 %. Transport und Anwendung sind zusammen 80 %. Deshalb bringt der kürzere Slot fast nichts, man sollte am größten vermeidbaren Anteil ansetzen.*
- **Gültigkeitsgrenzen:**
  - Gilt nur, wenn die Anteile nacheinander ablaufen und sich nicht überlappen.
  - Beschreibt eine Richtung und ist kein RTT-Budget.
  - Die Werte sind angenommen, nicht gemessen.
  - ➕ Ob 2 statt 8 ms Transport praktisch erreichbar sind, muss man messen.
  - ➕ Für Steuerbefehle zählt der schlechte Fall, nicht der Mittelwert.
- ✏️ *Ergänzt (fehlte, Bonus): 2 statt 8 ms Transport erreicht man mit einer **lokalen UPF + Edge-App im Werk**, aber nur, wenn der Dienst dort wirklich läuft.*

---

**Formelkarte (Kurzform)**
- **T = T_Funk + T_Sched + T_RAN + T_Transport + T_App · ΔT = T_i,alt − T_i,neu · Gewinn = ΔT / T_alt**
- **Wann:** Welche Optimierung bringt am meisten?
- **Einheiten:** alles in ms.
- **Fallen:** die Halbierung auf die ganze Zeit anwenden · Prozent auf die neue Zeit beziehen · Budget mit RTT verwechseln · falsch ablesen (schrittweise aufsummieren) · führende Null weglassen.
- **Grenzen:** keine Überlappung · eine Richtung · angenommene Werte · Erreichbarkeit messen · schlechter Fall zählt.
- **Diagnose:** die Kette RSRP → SINR/BLER → MCS/Layer/RB → RTT/Verlust/Goodput entlanggehen. Zu jeder Hypothese gehört eine passende Messgröße.
