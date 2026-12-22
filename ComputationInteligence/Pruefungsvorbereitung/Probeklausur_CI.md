# Probeklausur Computational Intelligence

**Modul:** Computational Intelligence (Prof. Dr. Susanne Rosenthal)
**Bearbeitungszeit:** 15 Minuten je Variante
**Format:** 3 offene Verständnisfragen, **keine Formeln, keine Rechnungen, kein Programmcode**. Antworten in ganzen Sätzen oder klaren Stichpunkten.
**Punkte:** 3 × 5 = 15 Punkte (eigene Annahme, die echte Punkteverteilung ist nicht bekannt)
**Hilfsmittel:** nur ein Stift

Die vier Varianten (A–D) richten sich nach dem offiziellen [Hinweisblatt zur Befragung](CI_Hinweise_Befragung_und_Projektarbeit.pdf) und decken zusammen **alle dort genannten Themen** ab. Clustering steht nicht auf dem Hinweisblatt und kommt deshalb hier nicht vor. Pro Durchgang **eine** Variante mit Stoppuhr schreiben, etwa 5 Minuten pro Frage. Danach mit der [Musterlösung](Probeklausur_CI_Loesung.md) vergleichen.

| Thema des Hinweisblatts | Aufgabe |
|---|---|
| Knapsack und TSP | B1 |
| Prinzipien und Ablauf eines EA | A1 |
| Encoding | B1 |
| Selektion, Elitismus | C2 |
| Mutation und Rekombination | D1 |
| Pareto-Front, Dominanz | A2 |
| State-of-the-Art-MOEA | A2, B3, D2 |
| Schwellenwertelement und KNN | B2, D3 |
| Aktivierungsfunktionen | C3 |
| Forward- und Backward-Propagation | B2, C3 |
| CNN | C1 |
| Fuzzy-Logik und Regler | A3 |

---

## Variante A

**Aufgabe A1 – Evolutionäre Algorithmen (5 Punkte)**
Beschreiben Sie das Grundprinzip und den Ablauf eines generischen Evolutionären Algorithmus. Erklären Sie dabei die Rollen von Selektion, Rekombination und Mutation. Warum spricht man von einer Balance zwischen „Exploration“ und „Exploitation“, und wie lässt sich der Selektionsdruck sinnvoll über die Generationen steuern?

**Aufgabe A2 – Multikriterielle Optimierung (5 Punkte)**
Erklären Sie anhand eines Alltagsbeispiels (z. B. Gebrauchtwagenkauf), warum es bei mehreren Zielen meist nicht *die eine* beste Lösung gibt. Erläutern Sie die Begriffe Pareto-Dominanz und Pareto-Front. Welche zwei Qualitätsziele muss ein MOEA erfüllen, und wie berücksichtigt NSGA-II diese beiden Ziele?

**Aufgabe A3 – Fuzzy-Logik (5 Punkte)**
Welches Problem der klassischen, zweiwertigen Logik löst die Fuzzy-Logik? Erklären Sie den Begriff der Fuzzy-Menge. Beschreiben Sie dann die drei Verarbeitungsschritte eines Fuzzy-Regelungssystems am Beispiel einer Regelung, die die Badewassertemperatur über den Zufluss von warmem und kaltem Wasser steuert.

---

## Variante B

**Aufgabe B1 – Optimierungsprobleme und Encoding (5 Punkte)**
Erläutern Sie Zielsetzung und je eine Anwendung des Traveling Salesman Problems und des Rucksackproblems. Warum löst man beide in der Praxis meist heuristisch? Wie würden Sie die Lösungen jeweils für einen EA kodieren? Nennen Sie die drei Kriterien für ein gutes Encoding.

**Aufgabe B2 – Künstliche Neuronale Netze (5 Punkte)**
Beschreiben Sie den Aufbau eines mehrschichtigen Perzeptrons (MLP) und die Aufgabe von Gewichten und Aktivierungsfunktion. Warum kann ein einzelnes Perzeptron nicht jedes Klassifikationsproblem lösen? Erklären Sie in Worten, wie ein Netz mit Backpropagation lernt, und nennen Sie zwei typische Nachteile neuronaler Netze.

**Aufgabe B3 – NSGA-II und SPEA2 (5 Punkte)**
Vergleichen Sie NSGA-II und SPEA2. Wie bewerten die beiden Verfahren ihre Lösungen, und wie werden Elitismus und Diversität umgesetzt? Nennen Sie eine Metrik, mit der man die Ergebnisse vergleichen kann, und sagen Sie, was sie aussagt.

---

## Variante C

**Aufgabe C1 – Convolutional Neural Networks (5 Punkte)**
Warum eignen sich CNNs besonders für Bilddaten? Beschreiben Sie die drei typischen Schichtarten eines CNN und ihre Aufgabe. Erklären Sie, was Pooling bewirkt und was „Translationsinvarianz“ bedeutet. Wozu teilt man die Daten beim Training in Trainings-, Validierungs- und Testmenge auf?

**Aufgabe C2 – Selektion (5 Punkte)**
Erklären Sie die fitnessproportionale, die rangbasierte und die Truncated Selection und nennen Sie jeweils einen Vor- oder Nachteil. Was versteht man unter Elitismus, und warum setzt man ihn ein? Was passiert, wenn der Selektionsdruck zu hoch ist?

**Aufgabe C3 – Aktivierungsfunktionen und Propagation (5 Punkte)**
Wozu braucht ein Neuron eine Aktivierungsfunktion, und warum sollte sie nicht-linear sein? Nennen Sie drei Aktivierungsfunktionen und wann sie empfehlenswert sind. Was passiert bei der Forward- und was bei der Backward-Propagation, und warum ist die Sprungfunktion für die Backward-Propagation ungeeignet?

---

## Variante D

**Aufgabe D1 – Mutation und Rekombination (5 Punkte)**
Welche unterschiedlichen Aufgaben haben Mutation und Rekombination? Beschreiben Sie zwei Mutations- und zwei Rekombinationsmethoden. Warum darf man beim TSP keinen einfachen Ein-Punkt-Crossover verwenden, und warum ist die invertierende Mutation dort besser als das Vertauschen zweier Städte?

**Aufgabe D2 – Steady-State-MOEA (5 Punkte)**
Was unterscheidet einen Steady-State-EA von einem generationellen EA? Beschreiben Sie das zentrale Prinzip und den Ablauf von ε-MOEA und SMS-EMOA. Wie sichern beide Verfahren die Diversität?

**Aufgabe D3 – Schwellenwertelement und Netz (5 Punkte)**
Beschreiben Sie das biologische Vorbild und die Funktionsweise eines Schwellenwertelements. Was bedeutet „linear separierbar“, und warum scheitert ein einzelnes Element an XOR? Wie lässt sich das Problem lösen? Grenzen Sie Feed-Forward-Netze von rekurrenten Netzen ab.
