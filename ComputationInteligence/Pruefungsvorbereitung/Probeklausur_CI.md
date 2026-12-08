# Probeklausur Computational Intelligence

**Modul:** Computational Intelligence (Prof. Dr. Susanne Rosenthal)
**Bearbeitungszeit:** 15 Minuten
**Format:** 3 offene Inhaltsfragen, **keine Formeln und keine Rechnungen**. Antworten in ganzen Sätzen oder klaren Stichpunkten.
**Punkte:** 3 × 5 = 15 Punkte
**Hilfsmittel:** keine

Es gibt drei Varianten (A, B, C). Jede ist eine vollständige 15-Minuten-Klausur. Zusammen decken sie alle sieben Vorlesungen ab: Clustering, Evolutionäre Algorithmen, MOEA, Künstliche Neuronale Netze, CNN und Fuzzy-Logik. Zum Üben pro Durchgang **eine** Variante mit Stoppuhr schreiben. Die Musterlösung steht in [`Probeklausur_CI_Loesung.md`](Probeklausur_CI_Loesung.md).

Faustregel für die Zeit: etwa 5 Minuten pro Frage. Gefragt ist Verständnis: Begriffe richtig verwenden, Zusammenhänge erklären, ein passendes Beispiel nennen.

---

## Variante A

**Aufgabe A1 – Clustering (5 Punkte)**
Erklären Sie, was unüberwachtes Lernen von überwachtem Lernen unterscheidet. Beschreiben Sie anschließend in Worten den Ablauf des k-means-Algorithmus. Nennen Sie zwei Schwächen des Verfahrens und erläutern Sie, wie man eine geeignete Clusteranzahl k findet.

**Aufgabe A2 – Evolutionäre Algorithmen (5 Punkte)**
Beschreiben Sie das Grundprinzip und den Ablauf eines Evolutionären Algorithmus. Erklären Sie dabei die Rollen von Selektion, Rekombination und Mutation. Warum spricht man von einer Balance zwischen „Exploration“ und „Exploitation“, und wie lässt sich der Selektionsdruck sinnvoll über die Generationen steuern?

**Aufgabe A3 – Fuzzy-Logik (5 Punkte)**
Welches Problem der klassischen, zweiwertigen Logik löst die Fuzzy-Logik? Erklären Sie den Begriff der Fuzzy-Menge. Beschreiben Sie dann die drei Verarbeitungsschritte eines Fuzzy-Regelungssystems am Beispiel einer Regelung, die die Badewassertemperatur über den Zufluss von warmem und kaltem Wasser steuert.

---

## Variante B

**Aufgabe B1 – Multikriterielle Optimierung (5 Punkte)**
Erklären Sie anhand eines Alltagsbeispiels (z. B. Gebrauchtwagenkauf), warum es bei mehreren Zielen meist nicht *die eine* beste Lösung gibt. Erläutern Sie die Begriffe Pareto-Dominanz und Pareto-Front. Welche zwei Qualitätsziele muss ein MOEA erfüllen, und wie berücksichtigt NSGA-II diese beiden Ziele?

**Aufgabe B2 – Künstliche Neuronale Netze (5 Punkte)**
Beschreiben Sie den Aufbau eines mehrschichtigen Perzeptrons (MLP) und die Aufgabe von Gewichten und Aktivierungsfunktion. Warum kann ein einzelnes Perzeptron nicht jedes Klassifikationsproblem lösen? Erklären Sie in Worten, wie ein Netz mit Backpropagation lernt, und nennen Sie zwei typische Nachteile neuronaler Netze.

**Aufgabe B3 – Hierarchisches Clustering (5 Punkte)**
Vergleichen Sie hierarchisches Clustering mit k-means. Erläutern Sie die Bottom-up- und die Top-down-Strategie und wie man das Ergebnis als Baum (Dendrogramm) darstellt. Beschreiben Sie in Worten, wie sich Single-Linkage, Complete-Linkage und das Ward-Verfahren bei der Fusion von Clustern unterscheiden.

---

## Variante C

**Aufgabe C1 – Convolutional Neural Networks (5 Punkte)**
Warum eignen sich CNNs besonders für Bilddaten? Beschreiben Sie die drei typischen Schichtarten eines CNN und ihre Aufgabe. Erklären Sie, was Pooling bewirkt und was „Translationsinvarianz“ bedeutet. Wozu teilt man die Daten beim Training in Trainings-, Validierungs- und Testmenge auf?

**Aufgabe C2 – Heuristiken und Kodierung (5 Punkte)**
Warum setzt man bei Problemen wie dem Handlungsreisenden (TSP) oder dem Rucksackproblem Heuristiken statt exakter Verfahren ein? Erklären Sie den Unterschied zwischen Genotyp und Phänotyp an einem dieser Probleme. Nennen Sie zwei Anforderungen an eine gute Kodierung und erklären Sie, wozu Elitismus und Nischentechniken dienen.

**Aufgabe C3 – Einordnung der Verfahren (5 Punkte)**
Ordnen Sie Clustering, Evolutionäre Algorithmen, Neuronale Netze und Fuzzy-Logik jeweils einer typischen Problemart zu und nennen Sie je ein Anwendungsbeispiel. Was haben die Verfahren als „Computational Intelligence“ gemeinsam, und wo liegt bei allen eine grundsätzliche Grenze?
