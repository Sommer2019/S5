# Zusammenfassung Computational Intelligence

**Modul:** Computational Intelligence (Prof. Dr. Susanne Rosenthal)
**Grundlage:** Vorlesungen 01–07 (Clustering, Evolutionäre Algorithmen, MOEA, KNN, CNN, Fuzzy-Logik), Übungen (wine.csv, Titanic, berlin52/jMetal) und die Literatur im Ordner `Literatur/`.
**Prüfung:** Portfolioprüfung: Projektarbeit in Gruppen von 2–3 Personen (Konzeption eines Benchmarkproblems aus NN, EA oder Fuzzy-Logik), Präsentation (ca. 15 min) und schriftliche Prüfung mit **3 Fragen in ca. 15 min**.

> **Hinweis zur Befragung:** Laut dem offiziellen [Hinweisblatt](CI_Hinweise_Befragung_und_Projektarbeit.pdf) müssen **keine Formeln** gelernt werden, und es wird **kein Programmcode** erfragt oder gegeben. Gefragt ist ein **Grundverständnis**. Die **Kurzübungen in den Folien** sind Hinweise auf mögliche Fragen, die Antworten stehen in [Abschnitt 11](#11-kurzübungen-aus-den-folien-mit-antworten). Formeln sind hier nur selten und mit *(Hintergrund)* markiert. Zum Üben: [`Probeklausur_CI.md`](Probeklausur_CI.md) mit [Musterlösung](Probeklausur_CI_Loesung.md). **Stift mitbringen.**

### Was laut Hinweisblatt drankommen kann

| Thema auf dem Hinweisblatt | Vorlesung | Hier |
|---|---|---|
| Klassische Optimierungsprobleme: Ziel und Anwendung von **Knapsack** und **TSP** | EA | 3.4 |
| Grundlagen und Prinzipien der EA, **Ablauf eines generischen EA** | EA | 4.1–4.3 |
| **Encoding** (Kriterien für ein gutes Encoding) | EA | 4.4 |
| **Selektion:** fitnessproportional, truncated, rangbasiert, Elitismus | EA | 4.5 |
| Methoden der **Mutation** und **Rekombination** | EA | 4.6, 4.7 |
| Grundprinzipien MOEA: **Pareto-Fronten, Dominanzkriterien** | MOEA | 5.1–5.3 |
| State-of-the-Art-MOEA (Unterschiede, zentrale Prinzipien, Ablauf): **NSGA-II, Steady-State-EA, ε-MOEA, SMS-EMOA, SPEA2** | MOEA | 5.6–5.10 |
| Neuronale Netze: **Schwellenwertelement und KNN** | KNN | 6.2, 6.3 |
| **Aktivierungsfunktionen:** Arten und wann empfehlenswert | KNN | 6.4 |
| **Forward- und Backward-Propagation** | KNN | 6.6 |
| Grundprinzipien CNN: **Ablauf, Faltung, Pooling** | CNN | 7.3–7.6 |
| Grundprinzipien Fuzzy-Logik, **Funktionsweise von Reglersystemen** | Fuzzy | 8.2, 8.5, 8.7, 8.8 |

**Clustering (Abschnitt 2) steht nicht auf dem Hinweisblatt.** Ausdrücklich ausgeschlossen ist es dort aber auch nicht. Deshalb zuletzt lernen, außer es kommt in eurem Projekt vor. Zum Projekt selbst siehe [Abschnitt 10](#10-projektarbeit-und-experimentelles-vorgehen).

---

## Inhalt

1. [Einordnung: Was ist Computational Intelligence?](#1-einordnung-was-ist-computational-intelligence)
2. [Unüberwachtes Lernen und Clustering](#2-unüberwachtes-lernen-und-clustering)
3. [Optimierungsprobleme und Heuristiken](#3-optimierungsprobleme-und-heuristiken)
4. [Evolutionäre Algorithmen (EA)](#4-evolutionäre-algorithmen-ea)
5. [Multikriterielle Optimierung mit EA (MOEA)](#5-multikriterielle-optimierung-mit-ea-moea)
6. [Künstliche Neuronale Netze (KNN)](#6-künstliche-neuronale-netze-knn)
7. [Convolutional Neural Networks (CNN)](#7-convolutional-neural-networks-cnn)
8. [Fuzzy-Logik](#8-fuzzy-logik)
9. [Querschnitt: Vergleich der Verfahren](#9-querschnitt-vergleich-der-verfahren)
10. [Projektarbeit und experimentelles Vorgehen](#10-projektarbeit-und-experimentelles-vorgehen)
11. [Kurzübungen aus den Folien mit Antworten](#11-kurzübungen-aus-den-folien-mit-antworten)
12. [Glossar](#12-glossar)
13. [Kontrollfragen zum Selbsttest](#13-kontrollfragen-zum-selbsttest)

---

## 1. Einordnung: Was ist Computational Intelligence?

Computational Intelligence (CI) fasst **naturinspirierte Verfahren** zusammen. Sie lösen Probleme, für die es kein effizientes exaktes Verfahren gibt oder die sich nur unscharf beschreiben lassen. Die Modulinhalte sind:

| Säule | Vorbild aus der Natur | Typische Problemart | Beispiel |
|---|---|---|---|
| **Neuronale Netze** (KNN, CNN) | Nervensystem, Gehirn, Sehrinde | Klassifikation, Mustererkennung, Funktionsapproximation | Ziffern erkennen (MNIST), Titanic-Überleben vorhersagen |
| **Evolutionäre Algorithmen** (EA, MOEA) | Darwins Evolution | Optimierung, vor allem kombinatorisch und NP-schwer | Rundreise (TSP), Rucksackproblem, Flügelprofil |
| **Fuzzy-Logik** | menschliches, unscharfes Denken und Sprechen | Regelung, Entscheiden mit vagem Wissen | Badewassertemperatur, Expertensysteme in der Medizin |
| **Clustering** (unüberwachtes Lernen) | Gruppenbildung | Strukturen in Daten ohne Labels finden | Weinsorten aus Messwerten gruppieren |

**Lernstile im maschinellen Lernen:**
- **Überwachtes Lernen:** Trainingsdaten mit bekanntem Ergebnis (Label). Das Modell lernt die Zuordnung Eingabe → Ausgabe (z. B. MLP mit Backpropagation).
- **Unüberwachtes Lernen:** keine Labels. Das Verfahren sucht selbst Strukturen. Zwei Kategorien laut Vorlesung: **Clusteralgorithmen** (z. B. k-means) und **Hauptkomponentenanalyse (PCA)**.
- **Bestärkendes Lernen** (nur zur Abgrenzung): Ein Agent lernt durch Belohnung und Bestrafung.

**Gemeinsamkeiten aller CI-Verfahren:**
- Sie liefern **gute, aber nicht beweisbar optimale** Lösungen (Heuristik bzw. Approximation).
- Sie sind **robust** gegenüber Rauschen, unvollständigen Daten und unscharfem Wissen.
- Sie haben viele **Parameter bzw. Hyperparameter** (k, Populationsgröße, Mutationsrate, Schichten, Kernelgröße, Zugehörigkeitsfunktionen), die man durch Experimente einstellen muss.
- Laut **No-Free-Lunch-Theorem** (Wolpert & Macready 1997) ist gemittelt über *alle* Probleme kein Optimierungsverfahren besser als ein anderes. Ein Verfahren ist nur für eine bestimmte Problemklasse besser, deshalb braucht man Benchmarks und Problemwissen.

---

## 2. Unüberwachtes Lernen und Clustering

> Steht nicht auf dem Hinweisblatt zur Befragung, deshalb nachrangig lernen.

### 2.1 Motivation

- **Ziel:** Gruppen (**Cluster**) verwandter bzw. ähnlicher Objekte in einem Datensatz finden, ohne dass vorher bekannt ist, welche Gruppen es gibt.
- **Wichtig:** Die Merkmale, nach denen gruppiert werden soll, **müssen in den Daten enthalten sein**. Beispiel Emoticons: Gruppiert man nach dem Gesichtsausdruck, entsteht „glücklich vs. traurig“. Nimmt man die Merkmale Farbe (orange/gelb) oder Bart (mit/ohne), entsteht ein ganz anderes Clustering. Das Ergebnis hängt also von der Wahl der Merkmale ab.
- **Innerhalb eines Clusters** sollen die Objekte möglichst ähnlich sein (Homogenität). **Zwischen den Clustern** sollen sie möglichst verschieden sein (Heterogenität).

### 2.2 Arten von Clusterverfahren

| Kriterium | Ausprägungen |
|---|---|
| Struktur | **flach/partitionierend** (k-means: eine Aufteilung in k Gruppen) vs. **hierarchisch** (Baum von Clustern, Dendrogramm) |
| Zuordnung | **hart** (jeder Punkt gehört genau zu einem Cluster) vs. **weich/unscharf** (Zugehörigkeitsgrade, z. B. Fuzzy-c-means) |
| Richtung (hierarchisch) | **Top-down/divisiv** vs. **Bottom-up/agglomerativ** |

### 2.3 k-means-Clustering

**Idee:** Einfacher iterativer Algorithmus (**Lloyd 1957**). Er teilt N Datenpunkte in **k disjunkte Teilmengen** ein, sodass die **Summe der quadrierten Abstände** der Punkte zu ihrem Clusterzentrum (Varianz innerhalb der Cluster) minimal wird.

**Ablauf:**
1. **Initialisierung:** k Datenpunkte zufällig oder manuell als Startzentren wählen.
2. **Zuordnung:** Jeden Datenpunkt dem Cluster zuordnen, dessen Zentrum am nächsten liegt, sodass die Varianz minimal ist.
3. **Aktualisierung:** Jedes Zentrum als **Schwerpunkt** („gravity point“, Mittelwert) seiner zugeordneten Punkte neu berechnen.
4. **Wiederholung** ab Schritt 2, bis sich die Zuordnung bzw. die Lage der Zentren nicht mehr ändert (bzw. unter einer Toleranzschwelle bleibt).

**Distanzmaße:**

| Distanz | Bedeutung | Einsatz |
|---|---|---|
| **Euklidisch** | Luftlinie, kürzester Weg | Standard bei metrischen Merkmalen |
| **Manhattan** | Summe der Beträge je Achse („Häuserblöcke“) | diskrete, ordinale Merkmale; robuster gegen Ausreißer |
| **Minkowski** | Verallgemeinerung mit Parameter p (p = 1 Manhattan, p = 2 Euklid) | hohe Dimensionen |

**Herausforderungen und Schwächen:**
- **Empfindlich gegenüber den Startzentren und der Wahl von k.** Unterschiedliche Startpunkte können zu unterschiedlichen Ergebnissen führen (lokales Optimum). In der Praxis rechnet man mehrere Läufe (`n_init`) oder nimmt k-means++ für eine bessere Initialisierung.
- **Empfindlich gegenüber der Skalierung:** Ein Merkmal mit großen Zahlenwerten wird stärker gewichtet. Deshalb vorher **normieren bzw. standardisieren**.
- **Zentren sind „rund“:** k-means findet kompakte, kugelförmige Cluster. Bei Formen wie **Halbmonden** oder Ringen versagt es (dort helfen dichtebasierte oder hierarchische Verfahren).
- **Ausreißer** verschieben die Schwerpunkte.
- k muss **vorgegeben** werden.

### 2.4 Wahl von k: Ellbogenkriterium und Silhouettenkoeffizient

**Ellbogenkriterium:**
- Für k = 1, 2, 3, … wird die **TWSS** (Total Within-cluster Sum of Squares, in scikit-learn `inertia_`) berechnet: die Summe der quadrierten Abstände aller Punkte zu ihrem Clusterzentrum.
- Kleine TWSS bedeutet ähnliche Punkte innerhalb der Cluster. Die TWSS **sinkt grundsätzlich mit wachsendem k** (bei k = N ist sie 0), deshalb sucht man einen **Trade-off**.
- Man wählt das k, an dem die Kurve einen **Knick („Ellbogen“)** hat, ab dem weitere Cluster kaum noch Verbesserung bringen.
- **Problem:** Oft ist kein klarer Knick erkennbar. Die Entscheidung erfolgt „nach Augenmaß“. Dann braucht man ein anderes Maß.

**Silhouettenkoeffizient:**
- Für jeden Punkt werden zwei Werte verglichen:
  - **a** = durchschnittlicher Abstand zu allen anderen Punkten **im eigenen Cluster**
  - **b** = durchschnittlicher Abstand zu allen Punkten im **nächstgelegenen Nachbarcluster**
- Der Wert liegt zwischen **−1 und 1**:
  - **nahe 1:** b ist deutlich größer als a. Der Punkt liegt tief im eigenen Cluster und weit weg von anderen, ist also gut zugeordnet.
  - **nahe 0:** a ≈ b. Der Punkt liegt an der Grenze zwischen zwei Clustern.
  - **negativ:** a ist größer als b. Der Punkt liegt näher an einem fremden Cluster und ist eher falsch zugeordnet.
- Der **Gesamtscore** ist der Durchschnitt über alle Punkte. Man wählt das k mit dem höchsten Durchschnitt.
- *(Hintergrund)* s(i) = (b − a) / max(a, b)

**Vergleich:** Beide Maße sind **interne Validierung** (ohne Labels). Das Ellbogenkriterium ist einfach und schnell zu berechnen, aber nicht immer eindeutig. Der Silhouettenkoeffizient liefert eine **belastbarere Entscheidung**, ist aber aufwendiger, weil er paarweise Abstände braucht.

### 2.5 Hierarchisches Clustering

**Strategien:**
- **Top-down (divisiv):** Man startet mit einem einzigen Cluster aus allen Punkten. Der vom Zentrum am weitesten entfernte Punkt wird zum zweiten Zentrum, alle Punkte werden dem näheren Zentrum zugeordnet, und das wird fortgesetzt.
- **Bottom-up (agglomerativ):** Man startet mit jedem Punkt als eigenem Cluster. In jedem Schritt werden die beiden **nächstliegenden Cluster** fusioniert, bis nur noch ein Cluster übrig ist.
- Beide lassen sich als **Baum (Dendrogramm)** darstellen. Die Höhe einer Verzweigung zeigt den Abstand, bei dem fusioniert wurde. Schneidet man den Baum auf einer bestimmten Höhe, erhält man eine konkrete Clusteranzahl.

**Vor- und Nachteile (laut Folien):**
- **Vorteile:** gut für detaillierte Datenanalyse, mehr Information als ein flaches Clustering, hierarchische Beziehungen zwischen Clustern leicht erkennbar.
- **Nachteile:** hohe Zeitkomplexität (alle paarweisen Abstände, mindestens quadratisch in N), die Anzahl der Cluster muss für die finale Aufteilung festgelegt werden, und einmal getroffene Fusionen werden nicht mehr rückgängig gemacht.

**Fusionsverfahren (Linkage), also wie der Abstand zwischen zwei Clustern definiert wird:**

| Verfahren | Clusterabstand = … | Eigenschaft | Voraussetzung |
|---|---|---|---|
| **Single-Linkage** („Nearest Neighbor“) | **kleinster** Abstand zwischen zwei Objekten der beiden Cluster | neigt zur **Kettenbildung** (lange, dünne Cluster), erkennt aber auch ungewöhnliche Formen | auch nominale Merkmale |
| **Complete-Linkage** („Furthest Neighbor“) | **größter** Abstand zwischen zwei Objekten der beiden Cluster | bildet **kompakte**, ähnlich große Cluster und ist empfindlich gegenüber Ausreißern | auch nominale Merkmale |
| **Average-Linkage** | **mittlerer** (arithmetischer) Abstand aller Objektpaare | Kompromiss zwischen Single und Complete | auch nominale Merkmale |
| **Zentroid-/Medianverfahren** | Abstand der **Clusterschwerpunkte** | – | metrische Merkmale |
| **Ward-Verfahren** | fusioniert die Cluster, deren Zusammenlegung die **Streuung innerhalb der Klassen am wenigsten erhöht** | sehr homogene, ähnlich große Cluster; in der Praxis beliebt | metrische Merkmale |

In jedem Schritt werden die Clusterabstände neu bestimmt und die beiden Cluster mit dem **minimalen** Clusterabstand fusioniert.

**Übungsbeispiel (5 Objekte A–E, Lösung aus der Vorlesung):** Bei allen drei Verfahren ist die Fusionsreihenfolge gleich: erst {B, D}, dann C dazu, dann A, zuletzt E. Die **Fusionshöhen** unterscheiden sich aber und damit das Dendrogramm:

| Schritt | Single | Complete | Average |
|---|---|---|---|
| {B, D} + C | 2 | 3 | 2,5 |
| {B, C, D} + A | 5 | 10 | 8 |
| {A, B, C, D} + E | 7 | 11 | 9,25 |

Merke: Single nimmt immer das Minimum, Complete das Maximum und Average den Mittelwert der Einzelabstände. Deshalb liegen die Average-Werte immer zwischen den beiden anderen.

### 2.6 Modellgüte: interne und externe Validierung

- **Interne Validierung** (ohne Labels): TWSS bzw. Summe der quadrierten Abstände zu den Zentren, Silhouettenkoeffizient.
- **Externe Validierung** (nur möglich, wenn ungewöhnlicherweise doch Labels vorliegen, z. B. bei wine.csv): Man vergleicht das Clustering mit den echten Klassen.
  - **Adjusted Rand Index (ARI):** misst die Übereinstimmung zweier Aufteilungen und ist um den Zufall bereinigt. **1** = perfekte Übereinstimmung, **≈ 0** = nicht besser als Zufall, negativ = schlechter als Zufall. Vorteil: Die Nummerierung der Cluster spielt keine Rolle.
  - **„Mapped Accuracy“:** Jede Clusternummer wird dem häufigsten echten Label in diesem Cluster zugeordnet, danach zählt man die Treffer. Das ist anschaulich, aber nicht garantiert eindeutig (keine Bijektivität).

### 2.7 Praxis mit Python (scikit-learn)

- `KMeans(n_clusters=k).fit(X)` bzw. `k_means(X, n_clusters=k)` liefern Zentren (`cluster_centers_`), Labels (`labels_`), Iterationen (`n_iter_`) und TWSS (`inertia_`).
- `silhouette_score(X, labels)`, `adjusted_rand_score(y, labels)`
- `AgglomerativeClustering(n_clusters=k, linkage="single" | "complete" | "average" | "ward")`
- **Übung wine.csv:** 178 chemisch analysierte italienische Weine aus einer Region, erste Spalte = Label (3 Sorten) und **nicht Teil des Clusterings**. Ablauf: k-means für k = 2…15 rechnen, das optimale k per Ellbogen oder Silhouette bestimmen, extern gegen das Label validieren, hierarchisch mit Euklid/Manhattan und Single/Complete/Average vergleichen. Erkenntnis: Ohne Standardisierung dominieren Merkmale mit großen Werten (z. B. Prolin), und das Ergebnis wird schlechter.

### 2.8 PCA (Hauptkomponentenanalyse), kurz

Die PCA ist die zweite Kategorie des unüberwachten Lernens. Sie **reduziert die Dimension**, indem sie die Daten auf wenige neue Achsen (Hauptkomponenten) projiziert, die möglichst viel Varianz erklären. Typischer Einsatz: Visualisierung in 2D und Vorverarbeitung vor dem Clustering.

### 2.9 Ausblick: AutoML

- **Ziel:** keine individuellen Einzelentwicklungen mehr, sondern ein **generisches, selbstoptimierendes Werkzeug**, das Modellwahl und Hyperparameter automatisch bestimmt, auch für **Nicht-Experten**.
- **Herausforderungen:** Definition des Suchraums, **Transparenz** der Entscheidungsfindung, **Effizienz** des Suchprozesses.
- **Beispiel:** DeepMol (2024) für molekulare Optimierung. Bekannte Open-Source-Werkzeuge sind z. B. auto-sklearn, TPOT, AutoGluon und H2O AutoML. Die Suche dort erfolgt oft selbst mit EA oder Bayes-Optimierung.

---

## 3. Optimierungsprobleme und Heuristiken

### 3.1 Exakte und heuristische Verfahren

- **Analytische bzw. exakte Verfahren** liefern die optimale, exakte und vollständige Lösung, sind aber **rechen- und zeitintensiv** und versagen bei komplexen Problemen aus der Praxis.
- **Heuristische Verfahren** ermitteln **zulässige**, gute und zuverlässige Lösungen, ohne formale Garantie, das Optimum zu finden. Sie arbeiten meist iterativ. Oft genügt ein Ergebnis **nahe am Optimum**.
- **Einsatz:** vor allem bei **NP-schweren Problemen** der kombinatorischen Optimierung (Reihenfolge-, Zuordnungs- und Gruppierungsprobleme).

### 3.2 Komplexitätsklassen (in Worten)

- **P:** in polynomialer Zeit lösbar (z. B. Sortieren).
- **NP:** Eine gegebene Lösung lässt sich in polynomialer Zeit **überprüfen**.
- **NP-vollständig:** die „schwersten“ Probleme in NP. Jedes NP-Problem lässt sich in polynomialer Zeit darauf zurückführen. Könnte man eines davon effizient lösen, dann alle NP-Probleme.
- **NP-schwer:** mindestens so schwer wie NP-vollständige Probleme, aber **nicht unbedingt selbst in NP**. Schon das Prüfen einer Lösung kann lange dauern (z. B. „Ist diese Rundreise die kürzeste?“). Beispiele: TSP (Optimierungsvariante), Rucksackproblem.

### 3.3 Klassifikation heuristischer Verfahren

1. **Eröffnungsverfahren (erste zulässige Lösung):** z. B. eine **Greedy-Heuristik**, die beim TSP immer den besten Nachfolger wählt (statisches Prioritätsregelverfahren, Nearest Neighbor).
2. **Lokale Such- und Verbesserungsverfahren:** Die Nachbarschaft einer Lösung x wird über mehrere Iterationen zufällig oder systematisch nach einer besseren Lösung x′ durchsucht, z. B. durch Vertauschen oder Verschieben.
3. **Schrankenverfahren:** Man bestimmt globale untere bzw. obere Schranken für die Zielfunktion (z. B. beim Rucksackproblem durch Relaxation, also Variablen zwischen 0 und 1 statt genau 0 oder 1).
4. **Begrenzung der Rechenzeit:** Die Schranken dienen dann zur Beurteilung der Lösungsgüte.

**Metaheuristiken** (wie EA) sind allgemeine, problemunabhängige Suchstrategien. Sie definieren eine abstrakte Folge von Operationen, die man auf beliebige Probleme anwenden kann.

### 3.4 Klassische Benchmarkprobleme

**Traveling Salesman Problem (TSP, Problem des Handlungsreisenden):**
- Ein Reisender besucht eine Liste von Städten, die paarweise verbunden sind. Er startet in einer beliebigen Stadt, besucht **jede Stadt genau einmal** und kehrt zum Start zurück. Gesucht ist die Reihenfolge mit **minimalen Gesamtkosten**.
- Es ist ein kombinatorisches Optimierungsproblem. Bei n Städten gibt es (n − 1)!/2 verschiedene Rundreisen, wenn man Startpunkt und Fahrtrichtung nicht unterscheidet (6 Städte: 60; laut Folie n! = 720 ohne diese Reduktion). Die Anzahl **explodiert** mit n.
- **Nearest-Neighbor-Heuristik:** Von der aktuellen Stadt immer zur nächstgelegenen, noch nicht besuchten Stadt gehen. Das ist schnell, aber das Ergebnis hängt von der Startstadt ab und ist oft nicht optimal (Übung „Rheinlandproblem“ mit 6 Städten und Start in Frankfurt, Köln oder Aachen).
- **Anwendungen:** Touren- und Lieferplanung, Bohren von Leiterplatten, Wege von Lagerrobotern, also überall, wo eine günstige **Reihenfolge** gesucht ist.
- Benchmarkinstanz in der Übung: **berlin52** (52 Orte in Berlin, TSPLIB).

**0-1-Rucksackproblem (Knapsack):**
- n Gegenstände mit Gewicht aᵢ und Wert (Nutzen) wᵢ. Jeder Gegenstand wird ganz oder gar nicht eingepackt (xᵢ ∈ {0, 1}).
- **Zielfunktion:** Gesamtwert maximieren. **Nebenbedingung:** Gesamtgewicht ≤ Kapazität.
- *(Hintergrund)* max Σ wᵢ·xᵢ unter Σ aᵢ·xᵢ ≤ C
- **Vorlesungsbeispiel:** 10 Gegenstände, a = (3, 7, 4, 12, 8, 10, 9, 14, 10, 12), w = (3, 5, 2, 11, 4, 6, 2, 15, 12, 9), Kapazität 60 kg.
  - Die vorgeschlagene Lösung mit den Gewichten 3, 12, 8, 9, 14, 12 entspricht dem **Individuum (1, 0, 0, 1, 1, 0, 1, 1, 0, 1)**: Gewicht 58 kg, Wert 44.
  - Das Optimum (per Durchprobieren aller 1024 Kombinationen) ist (1, 1, 0, 1, 0, 0, 0, 1, 1, 1) mit 58 kg und dem **Wert 55**. Das zeigt: Eine zulässige Lösung ist noch lange keine gute.
- **Anwendungen:** Beladung von Lkw und Containern, Auswahl von Projekten bei festem Budget, also überall, wo aus vielen Dingen eine **Auswahl** unter einer Obergrenze gesucht ist.
- **Merksatz zum Unterschied:** Beim TSP sucht man die beste **Reihenfolge** (Permutation, Kosten minimieren), beim Rucksack die beste **Auswahl** (Bitstring, Nutzen maximieren).
- **Zulässigkeit prüfen:** Eine potenzielle Lösung ist nur zulässig, wenn die Nebenbedingung erfüllt ist. Für unzulässige Individuen braucht ein EA eine Strategie: Straffunktion (Fitness verringern), Reparatur (Gegenstände entfernen) oder Verwerfen.

**Weitere Benchmarkprobleme:** Pack- und Schnittprobleme (cutting stock), Anordnungs- und Standortprobleme (Warehouse Location), Strategieprobleme (Gefangenendilemma, Spieltheorie), Bioinformatik, Ingenieurwesen (Parameteroptimierung, z. B. Krümmung von Flugzeugflügeln, Wasserqualität).

---

## 4. Evolutionäre Algorithmen (EA)

### 4.1 Biologisches Vorbild

**Charles Darwin, „Über die Entstehung der Arten“ (1859):** „Vorteilhafte Eigenschaften, die aus zufälliger Variation hervorgehen, werden durch natürliche Auslese bevorzugt.“

| Biologisches Prinzip | Bedeutung |
|---|---|
| **Mutation** | Fehler bei der DNA-Verdopplung (Austausch, Einfügen oder Verlust von Basen). **Quelle echter Neuerungen.** |
| **Rekombination (Crossover)** | Bei der Paarung wird das genetische Material der Eltern neu kombiniert. Chromosomen brechen und werden kreuzweise neu zusammengesetzt. **Keine Neuerung**, nur Neukombination von Vorhandenem. |
| **Fitness** | Überlebens- und Fortpflanzungschance eines Lebewesens in seiner Umwelt |
| **Selektion** | Nicht alle Nachkommen überleben und pflanzen sich fort. Gründe: Ressourcenknappheit, Nachkommenüberschuss, Variation der Nachkommen. |
| **Selektionsdruck** | Stärke des Ausleseprozesses |

**Kernprinzipien:** **Variation** (Mutation und Rekombination) und **Selektion**.
**Weitere Prinzipien, die in EA einfließen:**
- **Diversität:** Lebewesen sind genetisch sehr verschieden, auch innerhalb einer Art.
- **Vererbung:** Varianten im Erbgut werden vererbt, erworbene Eigenschaften nicht.
- **Zufälligkeit:** Variationen sind zufällig und nicht auf bestimmte Merkmale ausgerichtet.
- **Evolutionsstrategisches Prinzip:** Nicht nur die Organismen werden optimiert, sondern auch die Mechanismen der Evolution selbst (Mutationsrate, Lebensdauer usw.). In EA entspricht das der **Selbstadaption** der Parameter.
- **Ökologische Nische:** Konkurrierende Arten tolerieren einander in unterschiedlichen Lebensräumen, was Artenvielfalt ermöglicht. In EA entspricht das den **Nischentechniken**.

### 4.2 Begriffe und Übertragung auf EA

| Biologie | EA | Beispiel 0-1-Rucksack |
|---|---|---|
| Lebewesen, Individuum | Lösungskandidat | eine Packliste |
| Chromosom, Genotyp | **Kodierung** des Kandidaten | Bitstring (1, 0, 0, 1, 1, 0, 1, 1, 0, 1) |
| Gen | eine Position im Kodierungsvektor | Bit 4 = „Gegenstand 4 dabei?“ |
| Allel | Wert eines Gens | 0 oder 1 |
| Phänotyp | die **decodierte**, tatsächliche Lösung im Problemraum | „Gegenstände 1, 4, 5, 7, 8, 10 im Rucksack“ |
| Fitness | Güte laut **Fitness- bzw. Zielfunktion** | Gesamtwert (mit Strafe, wenn zu schwer) |
| Population | Menge von Lösungskandidaten | z. B. 4 Packlisten |
| Generation | ein Iterationsschritt | – |
| Eltern / Nachkommen (Offspring) | Ausgangs- und neu erzeugte Kandidaten | – |

**Genotyp vs. Phänotyp:** Der Genotyp ist die interne Darstellung, auf der die Operatoren arbeiten. Der Phänotyp ist die Lösung, die bewertet und am Ende verwendet wird. Beim TSP ist der Genotyp eine Permutation von Städtenummern und der Phänotyp die konkrete Rundreise auf der Karte.

### 4.3 Grundprinzip und Ablauf

EA sind die beliebtesten, ältesten und am besten erforschten **Metaheuristiken**. Sie liefern **unvollständige, approximative, aber ressourcengünstige** Lösungen. Die Hauptaufgabe beim Entwurf ist die geeignete **Übersetzung des Problems** (Kodierung) und die Definition passender Operatoren.

```
1. Initialisierung: Startpopulation erzeugen (meist zufällig)
2. Bewertung: Fitness jedes Individuums berechnen
3. Wiederhole bis Abbruchkriterium erfüllt:
   a) Elternselektion: Individuen für die Fortpflanzung auswählen
   b) Rekombination: aus je zwei Eltern Nachkommen erzeugen (mit Wahrscheinlichkeit p_c)
   c) Mutation: Nachkommen leicht verändern (mit Wahrscheinlichkeit p_m)
   d) Bewertung der Nachkommen
   e) Umweltselektion (Survival Selection): wer bildet die nächste Generation?
4. Bestes gefundenes Individuum ausgeben
```

**Sieben Bausteine eines EA (Folie):** Kodierung · Methode für die Anfangspopulation · Fitnessfunktion · Selektionsmethode · genetische Operatoren · Abbruchkriterium · Parameterwerte.

**Abbruchkriterien:** feste Anzahl Generationen oder Fitnessauswertungen (in jMetal „Evaluations“), Zeitlimit, ausreichende Lösungsqualität, Stagnation (keine Verbesserung mehr).

### 4.4 Kodierung

- **Binär** (Bitstring): GA, Rucksack, OneMax
- **Reellwertig** (Vektor reeller Zahlen): ES, Parameteroptimierung
- **Permutation:** TSP, Reihenfolgeprobleme
- **Baum:** GP (Programme, Formeln)

**Anforderungen an eine gute Kodierung (Encoding):** Sie muss zum Problem passen und gut mit den genetischen Operatoren zusammenspielen.
1. **Ähnlich kodierte** Kandidaten sollten **ähnliche Fitness** haben (Kausalität bzw. Lokalität). Kleine Änderungen am Genotyp sollen kleine Änderungen der Lösung bewirken.
2. Die Kodierung sollte den **gesamten Suchraum** abbilden und **nur diesen** (möglichst keine unzulässigen Lösungen).
3. Der Suchraum sollte unter den genetischen Operatoren **abgeschlossen** sein: Mutation und Crossover erzeugen wieder gültige Kandidaten. Beim TSP würde ein einfacher 1-Punkt-Crossover auf Permutationen doppelte Städte erzeugen, deshalb braucht man spezielle Operatoren.

### 4.5 Selektion

**Grundprinzip:** Bessere Individuen (höhere Fitness) haben bessere Chancen, sich fortzupflanzen. Wie stark sie bevorzugt werden, heißt **Selektionsdruck**.

**Exploration vs. Exploitation:** Ziel der Selektion ist eine Balance zwischen
- **Exploration** (den Suchraum breit erkunden, nicht in lokalen Optima hängen bleiben) und
- **Exploitation** (gute Bereiche gezielt verfeinern).

Ist der Selektionsdruck zu hoch, kommt es zu **vorzeitiger Konvergenz** (Diversitätsverlust, lokales Optimum). Ist er zu niedrig, wird die Suche ziellos und langsam.
**Beste Strategie laut Vorlesung: zeitabhängiger Selektionsdruck.** In frühen Generationen ist er gering, damit Teilpopulationen in allen aussichtsreichen Bereichen entstehen. In späteren Generationen ist er höher, um die besten (lokalen) Varianten herauszuarbeiten.

| Verfahren | Funktionsweise | Bewertung |
|---|---|---|
| **Fitnessproportional (Glücksrad, Roulette Wheel)** | Die Auswahlwahrscheinlichkeit ist proportional zur Fitness, also ein Sektor auf dem Glücksrad je nach Fitness. | Einfach umzusetzen. Probleme: Ein „Superindividuum“ dominiert früh, das führt zu vorzeitiger Konvergenz. Liegen die Fitnesswerte nah beieinander, **verschwindet der Selektionsdruck**. Abhängig von Verschiebungen der Fitnessfunktion. |
| **Rangbasiert** | Individuen nach Fitness sortieren, jedem Rang eine Wahrscheinlichkeit zuordnen (bessere Ränge höher), dann Glücksradauswahl auf die Ränge. | **Fitnesswert und Selektionswahrscheinlichkeit sind entkoppelt.** Nur die Reihenfolge zählt, nicht der absolute Wert. So bleibt der Selektionsdruck kontrollierbar, und die Diversität bleibt eher erhalten. Nachteile: Sortieren nötig, langsamere Konvergenz. |
| **Turnierauswahl** | k Individuen (k = 2 … Populationsgröße) zufällig ziehen, das beste gewinnt (bei Gleichstand zufällig). | Der Selektionsdruck lässt sich über die Turniergröße k steuern (großes k = hoher Druck). Einfach und parallelisierbar. Binäres Turnier (k = 2) ist Standard, z. B. in NSGA-II. |
| **Truncated Selection (Truncation, Abschneiden)** | Nach Fitness sortieren und nur die besten x % behalten (Übung: 50 % aus Eltern und Kindern). Der Rest scheidet sicher aus. | Einfach und deterministisch. Hoher Selektionsdruck, deshalb geht **Diversität schnell verloren** und vorzeitige Konvergenz droht. Der Druck lässt sich über x steuern (kleines x = hoher Druck). |
| **Deterministisch (μ, λ) / (μ + λ)** | aus der Evolutionsstrategie, siehe 4.9 | – |

**Elitismus:** Das beste Individuum (bzw. die k besten) wird **unverändert** in die nächste Generation übernommen. So geht die beste bisher gefundene Lösung nie verloren und wird nicht durch genetische Operatoren zerstört. Alternativ führt man ein **Archiv**. Kopien der Elite durchlaufen trotzdem weiter die normale Variation, in der Hoffnung auf Verbesserung.

**Nischentechniken:** Sie vermeiden **Übervölkerung (Crowding)**, also einen Mangel an Diversität, weil sich viele ähnliche Individuen in einer Nische des Suchraums sammeln.
- Die lokale Dichte der Individuen in einzelnen Gegenden des Suchraums wird gering gehalten.
- Dafür braucht man ein **Ähnlichkeits- bzw. Abstandsmaß**: bei Binärkodierung den **Hamming-Abstand**, sonst kodierungsspezifische Maße.
- Varianten: **deterministisches Crowding** (ein Nachkomme ersetzt den ähnlichsten Elter, wenn er besser ist) und **Sharing** (die Fitness wird auf ähnliche Individuen aufgeteilt, sodass dicht besiedelte Nischen weniger attraktiv sind).

### 4.6 Mutationsoperatoren (Ein-Elter-Operatoren)

Sie bringen ein Element **lokaler Suche** ein: Die Nachkommen sind ihrem Elter (sehr) ähnlich.

| Operator | Kodierung | Funktionsweise |
|---|---|---|
| **Bitmutation (Bit-Flip)** | binär | Jede Stelle kippt mit Wahrscheinlichkeit 1/Länge, im Mittel also ein Bit pro Individuum. |
| **Gaußmutation** | reellwertig | Zu jedem Gen wird eine normalverteilte Zufallszahl addiert (Mittelwert 0, Streuung σ = Schrittweite). |
| **Selbstadaptive Mutation** | v. a. ES | Die Mutationsrate bzw. Schrittweite steht selbst im Individuum und wird mit evolviert. Gute Schrittweiten setzen sich durch. |
| **Permutation (Tausch, Swap)** | Permutation | Zwei zufällige Positionen werden vertauscht. |
| **Invertierende Mutation** | Permutation | Die Sequenz zwischen zwei Zufallspositionen wird umgedreht. |
| **Einfügen / Verschieben** | Permutation, DNA | Ein Element wird entnommen und an anderer Stelle eingefügt. |
| **Deterministisch-dynamisch** | alle | Die Anzahl der Mutationen hängt über eine feste Funktion von der Generation ab (z. B. sinkend). |

**Beispiele aus der Kurzübung:**
- Permutation mit z₁ = 2, z₂ = 5 auf A-C-G-T-T-A-G-G-C ergibt **A-T-G-T-C-A-G-G-C** (Positionen 2 und 5 getauscht).
- Invertierende Mutation mit z₁ = 2, z₂ = 5 auf (3, 2, 7, 1, 6, 4, 5) ergibt **(3, 6, 1, 7, 2, 4, 5)** (Abschnitt 2–5 umgedreht).

**Warum beim TSP die Inversion besser ist:** Eine Mutation soll nur **kleine** Veränderungen bewirken. Beim Tausch zweier nicht benachbarter Städte ändern sich **vier Kanten** der Rundreise. Bei der Inversion ändern sich nur **zwei Kanten** (die Tour wird an zwei Stellen aufgeschnitten und das Mittelstück umgedreht, die inneren Kanten bleiben erhalten). Die Inversion ist also die „kleinere“ Änderung und wird deshalb bevorzugt.

### 4.7 Rekombinationsoperatoren (Crossover, Zwei-Elter-Operatoren)

| Operator | Funktionsweise |
|---|---|
| **Ein-Punkt-Crossover** | Ein zufälliger Schnittpunkt, die Genfolgen dahinter werden zwischen den Eltern getauscht. |
| **Zwei-Punkt- / n-Punkt-Crossover** | 2 bzw. n Schnittpunkte. Die Abschnitte werden abwechselnd getauscht und beibehalten. |
| **Uniform Crossover** | Für jedes Gen wird einzeln (z. B. per Münzwurf) entschieden, von welchem Elter es kommt. |
| **Shuffle Crossover (Misch-Crossover)** | Die Gene werden zufällig gemischt, dann wird ein anderer Crossover angewendet, danach wird wieder entmischt. Das verhindert eine Abhängigkeit von der Position der Gene. |
| **Ordnungsrekombination (Order Crossover)** | Permutation: Das Kind übernimmt eine beliebig lange Sequenz von Elter 1, die übrigen Städte kommen **in der Reihenfolge von Elter 2**. Ergebnis: immer eine gültige Permutation, aber es können Kanten entstehen, die kein Elter hat (laut Folie 2 neue Kanten). |
| **Kantenrekombination (Edge Recombination)** | Permutation: Das Ziel ist, nur **Kanten der Eltern** zu übernehmen. Man startet bei einem Knoten und wählt iterativ den Nachbarknoten (laut Adjazenzliste beider Eltern) mit den **wenigsten weiteren Wahlmöglichkeiten** (kleinster Grad). Gibt es keine passende Kante mehr, nimmt man einen beliebigen freien Knoten. |
| **Deterministisch-dynamisch** | Die Anzahl der Kreuzungspunkte hängt von der Generation ab. |

**Beispiele (DNA-Stränge C-G-G-T-A-C-T-G-C und A-A-G-T-C-C-A-C-G):**
- 1-Punkt nach Stelle 3: **C-G-G**-T-C-C-A-C-G und **A-A-G**-T-A-C-T-G-C
- 2-Punkt nach Stelle 4 und 7: C-G-G-T-**C-C-A**-G-C und A-A-G-T-**A-C-T**-C-G

**Rolle der Rekombination:** Sie nutzt Information aus **beiden Eltern** und kann gute Teillösungen („Bausteine“) zusammenführen. Sie kann aber auch starke Eingriffe in die Struktur bewirken und ist rechenaufwendiger als Mutation. Im TSP-Beispiel der Vorlesung werden deshalb nur 30 % der Individuen rekombiniert und mutiert, 70 % nur mutiert.

### 4.8 Durchgerechnetes Beispiel: EA für den Handlungsreisenden

1. **Kodierung:** intuitiv als Zahlenfolge der Städte (Permutation)
2. **Fitness:** Summe der Wegkosten, gesucht ist das Minimum
3. **Mutation:** invertierende Mutation statt Tausch (kleinere Veränderung, siehe 4.6)
4. **Rekombination:** Ordnungs- oder Kantenrekombination
5. **Selektion:** einfache deterministische Selektion (die besten überleben)
6. **Parameter:** Populationsgröße z. B. 10, 40 Nachkommen pro Generation, 30 % mit Rekombination und Mutation, 70 % nur Mutation, Abbruch nach 2000 Generationen

**Übungen:** Rheinlandproblem mit Kantenrekombination und Inversion gegen Permutation und Ordnungsrekombination vergleichen. Eine alternative Selektion entwerfen, die **Diversität** stärker berücksichtigt (z. B. Turnier, Crowding, Duplikate verbieten).

### 4.9 Die vier Strömungen des Evolutionary Computing

| | **Genetische Algorithmen (GA)** | **Evolutionsstrategien (ES)** | **Evolutionäre Programmierung (EP)** | **Genetische Programmierung (GP)** |
|---|---|---|---|---|
| Darstellung | **binär** | **reellwertig** | natürliche Darstellung gemäß Problem | **Bäume** (Programme, Ausdrücke) |
| Elternwahl | stochastisch, **fitnessproportional** | **zufällig** | jeder Elter erzeugt Nachkommen | meist Turnier |
| Selektionsdruck | über die Elternselektion | **deterministisch**: nur die besten überleben | Turnier: die k besten werden übernommen | – |
| Hauptoperator | **Rekombination** (laut Theorie besonders wichtig), Bit-Flip-Mutation | historisch zuerst **nur Mutation**, später auch Rekombination, **selbstadaptive** Steuerung | **keine Rekombination**, selbstadaptive Mutation | Teilbaum-Crossover und -Mutation |
| Herkunft | Holland (USA, 1970er) | Rechenberg/Schwefel (Berlin, 1960er) | Fogel (USA, 1960er) | Koza (1990er) |

**Varianten der Generationsfolge:**
- **Generationeller GA:** Die ganze Population wird pro Generation ersetzt.
- **Steady-State-GA (ssGA):** Pro Schritt entsteht **nur ein** (oder wenige) Nachkomme, der ein schlechtes Individuum ersetzt. In jMetal wird das z. B. für das TSP genutzt.
- **(μ, λ)-ES:** μ Eltern erzeugen λ Nachkommen, die nächsten μ Eltern werden **nur aus den Nachkommen** gewählt. Die Eltern sterben also immer, deshalb gibt es **keinen Elitismus**, aber man entkommt leichter lokalen Optima.
- **(μ + λ)-ES:** Die neuen Eltern werden aus **Eltern und Nachkommen** gewählt, das ist **elitär**.
- **(1 + 1)-EA:** ein Elter, ein Nachkomme. Der bessere überlebt. Das ist die einfachste Form (Übung: OneMax mit 50 Bit).

### 4.10 Benchmark-Fitnessfunktionen

| Funktion | Eigenschaft | Optimum |
|---|---|---|
| **OneMax** | Bitstring, Fitness = Anzahl der Einsen | String nur aus Einsen |
| **Sphere** | unimodal, konvex, „Schüssel“, einfachster Test | Minimum im Nullpunkt |
| **Rastrigin** | stark **multimodal** (sehr viele lokale Minima in Gitteranordnung). Testet, ob ein Verfahren lokalen Optima entkommt. | Minimum im Nullpunkt |
| **Rosenbrock** | schmales, gekrümmtes Tal („Bananenfunktion“). Das Tal ist leicht zu finden, das Minimum darin schwer. | Minimum bei (1, …, 1) |

### 4.11 jMetal

- **jMetal** (Metaheuristic Algorithms in Java, Version 4.5) ist ein objektorientiertes Java-Framework für **ein- und mehrkriterielle Optimierung** mit Metaheuristiken. Es erlaubt Studien mit klassischen und aktuellen Algorithmen sowie eigene Algorithmen für Benchmark- und eigene Probleme.
- Übungen: `TSPGA_main.java` (Steady-State-GA auf berlin52), `GA_main.java`, Umbau zu einem (1 + 1)-EA für OneMax. Parameterstudien zu Mutations- und Rekombinationswahrscheinlichkeit und zur Anzahl der Evaluationen.
- **Evaluationen** = Anzahl der Fitnessauswertungen. Sie sind das übliche **Budget bzw. Abbruchkriterium** und machen Algorithmen unabhängig von der Hardware vergleichbar.

### 4.12 Vor- und Nachteile von EA

- **Vorteile:** problemunabhängig einsetzbar (nur eine Fitnessfunktion nötig, keine Ableitungen), robust bei verrauschten, multimodalen und unstetigen Zielfunktionen, leicht parallelisierbar, liefern eine **Population** von Lösungen (wichtig für die multikriterielle Optimierung), mit Problemwissen kombinierbar (Hybridverfahren).
- **Nachteile:** keine Optimalitätsgarantie, viele Parameter mit Tuningaufwand, viele Fitnessauswertungen (teuer bei Simulationen), Gefahr der vorzeitigen Konvergenz, Ergebnisse sind zufallsabhängig (daher viele Läufe und Statistik).

---

## 5. Multikriterielle Optimierung mit EA (MOEA)

### 5.1 Motivation

**Beispiel Gebrauchtwagenkauf:** Man möchte einen **niedrigen Preis** und gleichzeitig **wenig Kilometer, viel Leistung und ein junges Baujahr**. Diese Ziele **widersprechen sich**: Ein billigeres Auto ist meist älter oder hat mehr Kilometer. Es gibt deshalb **nicht die eine beste Lösung**, sondern eine Menge von **Kompromisslösungen**. Welche man nimmt, entscheidet am Ende der Mensch (der Entscheider) nach seinen Präferenzen.

### 5.2 Pareto-Begriffe

- **Pareto-Dominanz:** Lösung A **dominiert** Lösung B, wenn A in **keinem** Ziel schlechter und in **mindestens einem** Ziel echt besser ist als B.
- **Nicht dominiert (Pareto-optimal):** Keine andere Lösung dominiert sie. Man kann kein Ziel verbessern, ohne ein anderes zu verschlechtern.
- **Pareto-Menge:** alle Pareto-optimalen Lösungen im **Entscheidungsraum** (die Parameter, z. B. die konkreten Autos).
- **Pareto-Front:** die Bilder dieser Lösungen im **Zielraum** (Preis gegen Kilometer). Sie bildet die „Kante“ der erreichbaren Kompromisse.
- **Ein MOEA** sucht nicht einen Punkt, sondern eine **Approximation der gesamten Pareto-Front** in einem einzigen Lauf. Das funktioniert, weil EA mit einer Population arbeiten.

### 5.3 Die zwei Qualitätsziele eines MOEA

1. **Konvergenz:** Die gefundenen Lösungen sollen **möglichst nah an der echten Pareto-Front** liegen.
2. **Diversität (Verteilung):** Die Lösungen sollen **gleichmäßig und möglichst breit** über die ganze Front verteilt sein, damit der Entscheider echte Auswahl hat.

Die Umsetzung: **Elitismus** sichert die Konvergenz (gute, nicht dominierte Lösungen gehen nicht verloren), ein **Diversitätsmechanismus** sichert die Verteilung (Crowding Distance, Dichteschätzung, Hypervolumenbeitrag, ε-Boxen).

### 5.4 Alternative (klassische) Ansätze

- **Gewichtete Summe (Skalarisierung):** Alle Ziele werden mit Gewichten zu einem Ziel zusammengefasst. Nachteile: Die Gewichte sind vorab schwer festzulegen, pro Lauf entsteht nur ein Punkt, und **nicht-konvexe (konkave) Teile der Front sind nicht erreichbar**.
- **ε-Constraint:** Ein Ziel wird optimiert, die anderen werden als Nebenbedingungen mit Schranken ε behandelt.
- **Lexikographisch:** Die Ziele werden nach Priorität nacheinander optimiert.
- Vorteil der MOEA gegenüber diesen Ansätzen: Sie liefern die ganze Front in einem Lauf und brauchen keine Vorab-Präferenzen.

### 5.5 Historie der EMOA (Evolutionary Multi-Objective Algorithms)

- **1. Generation (1985–1990er):** VEGA (Schaffer 1985), MOGA, NSGA, NPGA, also Pareto-basierte Rangvergabe mit Nischen und noch **ohne Elitismus**.
- **2. Generation (ab ca. 1999):** **elitär** mit Archiv bzw. (μ + λ)-Selektion: SPEA (1999), **SPEA2 (2001)**, **NSGA-II (2002)**, PAES, **ε-MOEA (2003)**.
- **3. Generation:** **indikatorbasiert** (SMS-EMOA 2007/2008, IBEA) und **zerlegungsbasiert** (MOEA/D), dazu Many-Objective-Verfahren (NSGA-III) für mehr als 3 Ziele.

### 5.6 NSGA-II (Non-dominated Sorting Genetic Algorithm II)

- **Kalyanmoy Deb et al., 2002.** Eines der meistzitierten Paper der Evolutionären Optimierung (laut Folie über 53 000 Zitate). Deb hat die Konferenz EMO (Evolutionary Multi-Criterion Optimization) mitbegründet.
- **Eigenschaften:** Elitismus-Strategie, **schneller nicht-dominierter Sortieralgorithmus** (Rang = Pareto-Front-Nummer), **parameterfreier Diversitätsmechanismus** (Crowding Distance), Unterstützung von Nebenbedingungen.

**Ablauf einer Generation:**
1. Aus der Elternpopulation P (Größe N) werden über **binäre Turnierselektion** mit Crossover und Mutation N Nachkommen Q erzeugt.
2. **P und Q vereinigen** (2N Individuen). Das ist der Elitismus, weil die Eltern konkurrieren mit.
3. **Nicht-dominierte Sortierung:** Front 1 = alle nicht dominierten Lösungen, Front 2 = die nicht dominierten nach Entfernen von Front 1 usw.
4. Die neue Population wird **frontweise aufgefüllt**, bis N erreicht ist.
5. Die letzte Front, die nicht mehr ganz hineinpasst, wird nach **Crowding Distance** sortiert. Lösungen in **dünn besiedelten** Bereichen (großer Abstand zu den Nachbarn) werden bevorzugt.

- **Crowded-Comparison-Operator:** Beim Vergleich zweier Lösungen gewinnt die mit dem **besseren Rang**. Bei gleichem Rang gewinnt die mit der **größeren Crowding Distance**. Er wird für das Turnier und die Survival Selection genutzt.
- **Crowding Distance (in Worten):** Für jede Lösung der Front wird pro Ziel der Abstand zwischen dem linken und rechten Nachbarn aufsummiert, also der Umfang des „Quaders“ um die Lösung. Die Randlösungen bekommen den Wert unendlich, damit die Extrempunkte erhalten bleiben.

### 5.7 Steady-State-EA und ε-MOEA

**Steady-State-EA (Grundprinzip):**
- Ein **generationeller** EA erzeugt viele Nachkommen und ersetzt die Population pro Generation auf einmal (z. B. NSGA-II).
- Ein **Steady-State-EA** erzeugt pro Schritt nur **einen** (oder sehr wenige) Nachkommen. Er wird sofort eingeordnet und verdrängt höchstens ein schlechteres Individuum, Schreibweise **(μ + 1)**.
- **Ablauf:** Eltern wählen → ein Nachkomme durch Rekombination und Mutation → bewerten → entscheiden, wer aus der Population fällt → wiederholen.
- **Vorteile:** Gute Lösungen stehen sofort als Eltern bereit, und gute bleiben erhalten (elitär). **Nachteile:** höherer Selektionsdruck, also Gefahr von Diversitätsverlust, und schlechter parallelisierbar.
- Vertreter unter den MOEA: **ε-MOEA** und **SMS-EMOA**.

**ε-MOEA:**

- **Deb et al., 2003.** **Steady-State**-Verfahren mit **zwei Populationen**: der normalen Population P und einem **Archiv E** mit den ε-nicht-dominierten Lösungen.
- Ablauf: Ein Individuum p aus P (binäres Turnier nach Pareto-Dominanz) und ein Individuum e aus E erzeugen Nachkommen λ.
  - λ kommt in P, wenn es mindestens ein Individuum dominiert. Das dominierte wird (zufällig) gelöscht.
  - λ kommt in E, wenn es Archivmitglieder **ε-dominiert**. Alle dominierten werden gelöscht.
- **ε-Dominanz und Hyperboxen:** Der Zielraum wird in ein Gitter aus Kästchen der Kantenlänge ε eingeteilt. **Pro Kästchen bleibt höchstens ein Individuum** im Archiv. Das sichert **Diversität** und begrenzt die Archivgröße. ε bestimmt die Auflösung der Front. Die ε-Dominanz gilt **nur im Archiv**, in der normalen Population gilt die gewöhnliche Pareto-Dominanz.

### 5.8 SMS-EMOA (S-Metric Selection EMOA)

- **Beume, Naujoks, Rudolph (2007/2008).** **Indikatorbasiert:** Die Selektion nutzt direkt die **S-Metrik = Hypervolumen**.
- **Hypervolumen:** die Fläche bzw. das Volumen im Zielraum, das die Lösungsmenge gegenüber einem **Referenzpunkt** dominiert. Größer ist besser. Es misst Konvergenz und Diversität gleichzeitig.
- **Ablauf (Steady-State, (μ + 1)):**
  1. Zwei Eltern **zufällig gleichverteilt** wählen und durch Rekombination und Mutation **einen** Nachkommen erzeugen.
  2. Aus den μ + 1 Individuen muss eines weichen. **Gibt es dominierte Individuen,** fliegt das mit der **höchsten Dominanzzahl** raus, also das, das von den meisten anderen dominiert wird.
  3. **Sind alle nicht dominiert,** fliegt das mit dem **kleinsten Beitrag zum Hypervolumen** raus.
  - Das ist die ausführliche Fassung der Folien. Die Kurzfassung dort nennt nur „ersetze das Individuum mit kleinstem S-Metrik-Beitrag“. In anderen Quellen wird stattdessen zuerst nicht-dominiert sortiert und dann in der schlechtesten Front nach Hypervolumenbeitrag entfernt.
- Das Hypervolumen der Population kann dadurch **nur steigen oder gleich bleiben**. Parameter sind nur die Populationsgröße und die Variationsoperatoren.
- **Vorteil:** sehr gute Approximationen. **Nachteil:** Die Hypervolumenberechnung ist bei vielen Zielen sehr teuer.

### 5.9 SPEA2 (Strength Pareto Evolutionary Algorithm 2)

- **Zitzler, Laumanns, Thiele 2001.** Grundsätzlich ähnlich wie NSGA-II aufgebaut, aber mit anderer **Fitnessberechnung und Selektion**.
- **Elternwahl:** binäres Turnier mit Zurücklegen. **Überlebensauswahl:** Plus-Selektion (μ + λ) aus Eltern **und** Nachkommen, das ist der **Elitismus**.
- Die Folien beschreiben SPEA2 mit **einer** Population. Im Originalpaper übernimmt ein **Archiv fester Größe** diese Rolle, die Idee ist dieselbe.
- **Fitness:**
  - **Stärke S(i):** wie viele Lösungen i dominiert
  - **Rohfitness R(i):** Summe der Stärken aller Lösungen, **die i dominieren**. R = 0 heißt nicht dominiert. Die Fitness wird **minimiert**.
  - **Dichte D(i):** aus dem Abstand zum **k-ten nächsten Nachbarn**. Dicht besiedelt bedeutet schlechter.
  - *(Hintergrund)* F(i) = R(i) + D(i), mit D(i) = 1/(σᵢᵏ + 2), sodass D < 1 ist und nur bei gleicher Rohfitness den Ausschlag gibt.
- **Überlebensauswahl in drei Schritten:**
  1. **Alle nicht dominierten** Lösungen aus Eltern und Nachkommen übernehmen.
  2. Sind es **zu wenige**, mit den besten dominierten Lösungen (nach Fitness) auffüllen.
  3. Sind es **zu viele**, nacheinander die Lösung mit dem **geringsten Abstand zu ihren nächsten Nachbarn** löschen. So werden dichte Stellen ausgedünnt, und die Randlösungen bleiben erhalten.

### 5.10 Vergleich der State-of-the-Art-MOEA

| | Elitismus | Diversität | Typ |
|---|---|---|---|
| **NSGA-II** | Vereinigung von Eltern und Nachkommen, (μ + λ) | **Crowding Distance** | generationell, Pareto-Rang |
| **SPEA2** | (μ + λ), alle nicht dominierten Lösungen bleiben (Original: **Archiv** fester Größe) | **k-nächster-Nachbar-Dichte**, Archiv-Truncation | generationell, Stärke-Fitness |
| **SMS-EMOA** | (μ + 1), nur das schlechteste Individuum fliegt raus | **Hypervolumenbeitrag** | steady-state, indikatorbasiert |
| **ε-MOEA** | **ε-Archiv** | **ε-Gitter**, ein Individuum pro Hyperbox | steady-state |

**In einem Satz:**
- **NSGA-II:** Fronten sortieren, dann dünn besiedelte Stellen bevorzugen.
- **SPEA2:** Zählen, wie stark die dominierenden Lösungen sind, dazu die Dichte. Zu dichte Stellen ausdünnen.
- **ε-MOEA:** ein Nachkomme pro Schritt, Archiv mit Gitter, höchstens eine Lösung pro Kästchen.
- **SMS-EMOA:** ein Nachkomme pro Schritt, es geht, wer am wenigsten zum Hypervolumen beiträgt.

### 5.11 Gütemaße (Vergleichbarkeit von MOEA)

| Metrik | Misst | Bewertung |
|---|---|---|
| **GD** (Generational Distance) | mittlerer Abstand der gefundenen Lösungen **zur** echten Front | nur **Konvergenz**, kleiner ist besser |
| **IGD** (Inverted GD) | mittlerer Abstand **von** Referenzpunkten der echten Front zur nächsten gefundenen Lösung | **Konvergenz und Diversität**, kleiner ist besser. Braucht eine bekannte Referenzfront. |
| **IGD+** | modifizierte IGD (Ishibuchi et al. 2015), zählt nur Abstandsanteile, in denen die Lösung schlechter ist | **schwach Pareto-kompatibel**, also widerspricht sie der Dominanz nicht. Kleiner ist besser. |
| **Hypervolumen (HV, S-Metrik)** | dominiertes Volumen bis zum Referenzpunkt | Konvergenz und Diversität, **größer ist besser**, Pareto-kompatibel, keine Referenzfront nötig, aber teuer und vom Referenzpunkt abhängig |
| Spread / Spacing | Gleichmäßigkeit der Verteilung | nur Diversität |

Laut Folie: Sowohl IGD als auch HV geben umfassend Auskunft über Konvergenz und Diversität. **Niedrigere IGD bzw. größeres HV bedeutet eine bessere Approximation der gesamten Pareto-Front.**

### 5.12 Testprobleme

- **ZDT-Funktionen** (Zitzler, Deb, Thiele), 2 Ziele, mit unterschiedlichen Schwierigkeiten:
  - **ZDT1:** konvexe Front
  - **ZDT2:** konkave (nicht-konvexe) Front
  - **ZDT3:** **unzusammenhängende** Front aus mehreren Stücken
  - **ZDT4:** multimodal, viele lokale Fronten („multifrontal“)
  - **ZDT6:** ungleichmäßig verteilte Lösungen und Verzerrung (bias)
- **DTLZ** (skalierbar auf beliebig viele Ziele) und das **WFG-Toolkit** (Huband et al. 2006, Literatur im ILIAS: skalierbares Test-Toolkit, empfohlen S. 12–17).
- **Übung:** NSGA-II, SPEA2 und SMS-EMOA in jMetal auf ZDT1–3 anwenden, mit IGD+ bewerten, 30 Läufe pro Algorithmus, **Boxplots** vergleichen, Parametereinfluss untersuchen.

---

## 6. Künstliche Neuronale Netze (KNN)

### 6.1 Biologisches Vorbild

- Das Nervensystem besteht aus einem **sensorischen System** (sammelt Informationen) und einem **motorischen System** (steuert Bewegung). Die Verarbeitung findet überwiegend im Gehirn statt, teils aber auch vorher (z. B. in der Netzhaut).
- **Neuronen** (ca. 100 Milliarden) sind die Grundbausteine. Kurze **Dendriten** empfangen Signale, der **Zellkörper** sammelt die Spannung, ein langes **Axon** leitet das Signal weiter, an den **Synapsen** (Endköpfchen) werden **Neurotransmitter** ausgeschüttet.
- **Prinzip:** Überschreitet die gesammelte Spannung einen **Schwellwert**, „feuert“ das Neuron und gibt einen Impuls über das Axon weiter (Aktionspotential).

### 6.2 Schwellenwertelement und Perzeptron

- **McCulloch & Pitts (1943):** erstes mathematisches Neuronenmodell mit binären Ein- und Ausgaben. Es heißt **Schwellenwertelement** bzw. **Perzeptron** (Rosenblatt 1958 machte es lernfähig).
- **Funktionsweise:** Die Eingaben xᵢ werden mit **Gewichten** wᵢ multipliziert und aufsummiert. Ist die Summe ≥ dem **Schwellwert θ**, ist die Ausgabe 1, sonst 0.
- **Boolesche Funktionen:** **AND**, **OR**, **NOT** und die **Implikation** lassen sich mit einem einzigen Perzeptron realisieren (Nachweis per Wahrheitstafel). Beispiel AND: w₁ = w₂ = 1, θ = 2. OR: w₁ = w₂ = 1, θ = 1. Implikation x₁ → x₂: w₁ = −2, w₂ = 2, θ = −1.
- **Geometrische Deutung:** Die Bedingung „gewichtete Summe ≥ θ“ beschreibt eine **Gerade** (bei 2 Eingängen), eine **Ebene** (bei 3) bzw. eine **Hyperebene** (bei n). Auf der einen Seite liegt Ausgabe 1, auf der anderen 0.
- **Grenze:** Ein einzelnes Perzeptron kann nur **linear separierbare** Muster trennen, also solche, die durch **eine** Hyperebene trennbar sind. **Gegenbeispiele: XOR und die Biimplikation (↔).** Dort liegen die Einsen auf einer Diagonalen und die Nullen auf der anderen, eine einzelne Gerade kann sie nicht trennen.
- **Lösung: mehrere Schichten.** Die Biimplikation ist logisch äquivalent zu (x₁ → x₂) ∧ (x₂ → x₁). Zwei Schwellenwertelemente bilden die Trenngeraden g₁ und g₂, ein drittes verknüpft beide per AND. Damit wird das nicht linear separierbare Problem lösbar.

### 6.3 Aufbau neuronaler Netze

**Arten:**
1. **Feed-Forward-Netze (FNN):** Die Information fließt schichtweise nur von der Eingabe- zur Ausgabeschicht (azyklischer Graph, keine Rückkopplung). Unterarten: **Single-Layer-Perzeptron** und **Multi-Layer-Perzeptron (MLP)**. Sie sind sehr erfolgreich bei Klassifikation, Mustererkennung und Funktionsapproximation. In der Vorlesung liegt der Fokus darauf.
2. **Rekurrente Netze (RNN):** Informationen werden auch an vorherige Schichten bzw. an sich selbst zurückgegeben, der Graph enthält **Zyklen**. Das Netz hat dadurch ein „Gedächtnis“. Häufig eingesetzt für Handschrift- und Spracherkennung (Sequenzen).

**Multi-Layer-Perzeptron (MLP):**
- Mindestens Eingabe- und Ausgabeschicht, dazwischen beliebig viele **verdeckte Schichten (Hidden Layer)**.
- **Streng geschichtet:** Verbindungen gibt es nur zwischen **benachbarten** Schichten.
- Statt eines scharfen Schwellwerts nutzt es **komplexere, meist sigmoide Aktivierungsfunktionen**.

**Was in einem Neuron passiert:**
1. **Propagierungsfunktion (Netzeingabe, net):** Linearkombination aus Gewichten und den Ausgaben der vorherigen Schicht (gewichtete Summe, oft plus Bias bzw. minus Schwellwert).
2. **Aktivierungsfunktion:** bestimmt aus net die Aktivierung. Für **nicht-lineare Probleme muss sie nicht-linear sein**, sonst wäre das ganze Netz nur eine lineare Abbildung, egal wie viele Schichten es hat.
3. **Ausgabefunktion:** bestimmt den Output des Neurons, meist die Identität. Der Output geht gewichtet an die nächste Schicht.

Die **Gewichte** geben den **Einfluss** der verbundenen Neuronen an. Zu Beginn werden sie **zufällig** initialisiert.

### 6.4 Aktivierungsfunktionen

**Wünschenswerte Eigenschaften laut Vorlesung:** streng monoton steigend, **differenzierbar** (nötig für Backpropagation, die Sprungfunktion ist es nicht), nach oben und unten **beschränkt** (die lineare Funktion ist es nicht), Werte zwischen −1 und 1 oder 0 und 1, Wendepunkt bei 0.

| Funktion | Wertebereich | Kommentar |
|---|---|---|
| **Sprungfunktion (Heaviside)** | {0, 1} | klassisches Perzeptron, nicht differenzierbar, daher ungeeignet für Backpropagation |
| **Semi-linear** | [0, 1] | wie die Sprungfunktion, aber mit linearer Rampe statt Sprung |
| **Linear / Identität** | unbeschränkt | keine Nichtlinearität, nur für die Ausgabeschicht bei Regression |
| **Sigmoid (logistisch)** | (0, 1) | glatt, differenzierbar, klassisch für MLP. Schwelle Θ und „Temperatur“ T steuern Lage und Steilheit. Problem bei tiefen Netzen: **verschwindender Gradient** |
| **tanh** | (−1, 1) | wie Sigmoid, aber um 0 zentriert |
| **ReLU** | [0, ∞) | max(0, x): sehr schnell, kein verschwindender Gradient für x > 0, **Standard in tiefen Netzen und CNN**. Verletzt formal die Beschränktheit, funktioniert in der Praxis aber am besten. |
| **Softmax** | Wahrscheinlichkeiten, Summe 1 | Ausgabeschicht bei Mehrklassen-Klassifikation |

**Wann ist welche empfehlenswert?**

| Situation | Empfehlung | Warum |
|---|---|---|
| einfache Ja/Nein-Logik, einzelnes Schwellenwertelement | **Sprungfunktion** | klare Entscheidung, aber kein Lernen mit Backpropagation |
| kleines MLP, verdeckte Schicht | **tanh** oder **Sigmoid** | glatt, beschränkt, überall differenzierbar; tanh ist um 0 zentriert und lernt meist schneller |
| tiefes Netz oder CNN, verdeckte Schichten | **ReLU** | schnell, kaum verschwindende Gradienten |
| Ausgabe bei zwei Klassen | **Sigmoid** | Wert zwischen 0 und 1, als Wahrscheinlichkeit lesbar |
| Ausgabe bei mehreren Klassen | **Softmax** | Wahrscheinlichkeiten, die zusammen 1 ergeben |
| Ausgabe bei Regression | **linear** | beliebige Zahlenwerte möglich |

Die KNN-Folien zeigen Sprungfunktion, semi-lineare Funktion, Sigmoid und tanh. ReLU nennt die CNN-Vorlesung als Standard. Softmax und die lineare Ausgabe sind Zusatzwissen.

### 6.5 Matrixdarstellung

- Die Übergänge zwischen Schichten lassen sich als **Matrix-Vektor-Produkt** schreiben: Ausgabe = f(W · Eingabe).
- Im Gewicht w_uv steht **zuerst das Zielneuron** u, dann das Quellneuron v. Deshalb stehen alle Gewichte, die **zu einem Neuron führen, in einer Zeile**, und die **Spalten** sind die Neuronen, von denen die Verbindungen ausgehen (Adjazenzmatrix).
- **Diagonalelemente ≠ 0** bedeuten, dass ein Neuron mit sich selbst verbunden ist. Einträge „rückwärts“ bedeuten Rückkopplung, also ein **rekurrentes** Netz. Ein Feed-Forward-Netz hat eine (Block-)Dreiecksstruktur.
- Vorteil: kompakte Rechnung, effizient auf GPUs.

### 6.6 Lernen in neuronalen Netzen

- **Überwachtes Lernen:** Das Netz wird so verändert, dass es zu einer Eingabe die **gewünschte Ausgabe** liefert.
- **Unüberwachtes Lernen:** Das Netz soll Cluster in den Eingaben erkennen. Lernregel ist die **Hebbsche Lernregel**: Verbindungen zwischen gleichzeitig aktiven Neuronen werden verstärkt („what fires together, wires together“).

**Forward- und Backward-Propagation:** Vorwärts wird **gerechnet** (Eingabe → Ausgabe), rückwärts wird **gelernt** (Fehler → Gewichte). Ein fertig trainiertes Netz braucht nur noch den Forward Pass.

**Backpropagation (Fehlerrückführung):**
1. **Forward Pass:** Die Trainingsdaten durchlaufen das Netz, man erhält die Ausgabe.
2. **Fehler berechnen:** Abweichung zwischen vorhergesagter und tatsächlicher Ausgabe (Loss, z. B. quadratischer Fehler oder Cross-Entropy).
3. **Backward Pass:** Der Fehler wird von der Ausgabeschicht **Schicht für Schicht zurück** bis zur Eingabeschicht propagiert. Jedes Gewicht bekommt seinen Anteil am Fehler (Kettenregel).
4. **Gewichtsanpassung:** Jedes Gewicht wird ein Stück in Richtung des **negativen Gradienten** verändert. Das ist ein **Gradientenabstieg auf der Fehleroberfläche**: Der Gradient zeigt in Richtung des steilsten Anstiegs, also geht man in die Gegenrichtung. Die Schrittweite ist die **Lernrate**.
5. Viele Wiederholungen über alle Trainingsdaten (**Epochen**), bis der Fehler klein genug ist oder nicht mehr sinkt.

**Typische Probleme beim Gradientenabstieg:** **lokale Minima**, flache Plateaus (sehr langsames Lernen), eine zu große Lernrate (Überspringen bzw. Oszillieren) oder eine zu kleine (sehr langsam), verschwindende Gradienten bei Sigmoid in tiefen Netzen.

### 6.7 Probleme und Grenzen von KNN

- **Black Box:** Man kann nicht nachvollziehen, **warum** ein Netz eine Entscheidung trifft. Oft ist selbst die geeignete Struktur unbekannt.
- **Datenhunger:** Für allgemeingültige gute Ergebnisse braucht man **viele, qualitativ gute Trainingsdaten**.
- Ist das Problem **mathematisch beschreibbar**, sind KNN oft schlechter oder höchstens gleich gut wie eine numerische Lösung.
- **Keine Optimalitätsgarantie:** Man weiß nie, ob das globale Optimum gefunden wurde.
- **Überanpassung (Overfitting):** Das Netz lernt die Trainingsdaten (inklusive Rauschen) auswendig und generalisiert schlecht. Man erkennt es daran, dass der **Trainingsfehler weiter sinkt, während der Testfehler steigt**. Gegenmittel: mehr Daten, kleineres Netz, Regularisierung, Dropout, Early Stopping. Das Gegenteil heißt **Unteranpassung (Underfitting)**: Das Netz ist zu einfach, beide Fehler bleiben hoch.

### 6.8 Praxis

- **Neural Network Playground (TensorFlow):** MLPs mit 1–4 verdeckten Schichten und 2–7 Neuronen auf den Datensätzen **Circle** und **Spiral**, jeweils mit ReLU, tanh und Sigmoid.
  - Die Aktivierungsfunktion beeinflusst die **Form der Entscheidungsgrenze** (ReLU: stückweise linear, eckig; tanh/Sigmoid: glatt, rund) und die **Lerngeschwindigkeit** (ReLU meist am schnellsten, Sigmoid am langsamsten).
  - Der Kreis braucht wenige Neuronen. Die Spirale braucht deutlich mehr Kapazität (mehrere Schichten).
  - Mit **Noise 15** und einem großen Netz wird Overfitting sichtbar: Der Trainingsverlust sinkt weiter, der Testverlust steigt, und die Grenze „umschlingt“ einzelne Rauschpunkte.
- **Titanic mit `MLPClassifier` (scikit-learn):** Überleben vorhersagen. ML-Workflow:
  1. **Datenvorverarbeitung** auf Trainings- **und** Testdaten gleich anwenden: fehlende Werte füllen (z. B. Alter), kategoriale Merkmale kodieren (Geschlecht, Einstiegshafen), skalieren, irrelevante Spalten entfernen (Name, Ticket)
  2. **Training und Test**
  3. **Evaluation und Optimierung** (Feature Selection, Hyperparameter). Der Kaggle-Testdatensatz enthält keine Zielgröße.
- **MLPClassifier vs. PyTorch:**

| | MLPClassifier (scikit-learn) | PyTorch |
|---|---|---|
| Abstraktion | „Black-Box“-Modell, Bedienung wie andere sklearn-Verfahren | volle Kontrolle über Architektur, Training und Optimierung |
| Architektur | nur Anzahl und Größe der Hidden Layer, z. B. `hidden_layer_sizes=(100, 50)` | beliebig: eigene Layer, CNN, RNN, Transformer, Residualverbindungen |
| Aktivierung | vordefiniert (relu, tanh, logistic) | frei wählbar bzw. selbst definierbar |
| Loss / Optimizer | fest (Log-Loss), intern Adam oder LBFGS | frei (CrossEntropy, MSE, eigene; SGD, Adam, RMSprop) |
| Training | `.fit(X, y)` | eigene Trainingsschleife (`for epoch in …`) |
| Hardware | meist CPU, kein Batch-Handling | GPU/TPU, Mini-Batching, DataLoader, Multi-GPU |
| Einsatz | Standard-ML, kleine bis mittlere Daten | Forschung, Deep Learning |

---

## 7. Convolutional Neural Networks (CNN)

### 7.1 Motivation

- In der heutigen Form eingeführt von **Yann LeCun (1989)**. Ein CNN funktioniert grundsätzlich wie ein KNN (Gewichte, Neuronen, Aktivierungsfunktionen), ist aber auf **Mustererkennung in Bilddaten** spezialisiert. Der Aufbau ist an die Bildkodierung angepasst (2D-Gitter, Farbkanäle).
- **Warum kein normales MLP für Bilder?** Jedes Pixel wäre ein Eingang, was bei großen Bildern **riesig viele Gewichte** ergibt. Außerdem geht die **räumliche Nachbarschaft** verloren, und ein verschobenes Objekt müsste neu gelernt werden.
- **CNN-Idee:** **lokale** Filter, die über das ganze Bild geschoben werden (**geteilte Gewichte**). Das CNN „**erzeugt seine eigenen Features**“, statt dass man sie von Hand definiert.

### 7.2 Biologisches Vorbild: Hubel und Wiesel

- **David Hubel und Torsten Wiesel (1959)** untersuchten Einzelneuronen im **primären visuellen Kortex** narkotisierter Katzen (Nobelpreis 1981). Einfache Lichtpunkte lösten kaum Reaktionen aus. Erst eine zufällig über die Leinwand huschende Schattenkante (beim Einschieben eines Glasplättchens) ließ ein Neuron stark feuern.
- **Einfache Zellen (Simple Cells):** reagieren auf **Kanten bzw. Linien einer bestimmten Ausrichtung** an einer **exakten Position**. Im CNN entspricht das den **Convolution-Filtern**.
- **Komplexe Zellen (Complex Cells):** sind den einfachen Zellen nachgeschaltet. Sie reagieren auf die gleiche Ausrichtung, aber **unabhängig von der genauen Position**. Im CNN entspricht das dem **Pooling**.
- **Hierarchische Verarbeitung:** Niedrige Schichten erkennen lokale Merkmale (Kanten), höhere setzen sie zu komplexen Formen und Objekten zusammen.
- **Neocognitron (Kunihiko Fukushima, 1980):** erstes künstliches Netz nach diesem Vorbild. **LeCun** entwickelte das Konzept Ende der 1980er und in den 1990er Jahren zum CNN weiter (LeNet, Postleitzahlen bzw. Handschrift).

### 7.3 Architektur

Typischer Zyklus aus drei Schichtarten:

```
Bild → [Convolution → ReLU → Pooling] × n → Flattening → Fully Connected (MLP) → Ausgabe (z. B. Softmax)
        └────────── Feature Extraction ──────────┘      └──────── Klassifikation ────────┘
```

- **Convolutional Layer** und **Pooling Layer** sind für die **Merkmalsextraktion** zuständig.
- **Flattening:** Die letzten Feature Maps werden in einen **1D-Vektor** umgewandelt.
- **Fully Connected Layer:** ein klassisches **MLP**, das die eigentliche **Klassifikation** ausführt.

### 7.4 Convolutional Layer (Faltung)

- Ein **Kernel (Filter)** ist eine kleine Gewichtsmatrix (Standard **3×3**, auch 5×5 oder 7×7). Er wird nach dem **Sliding-Window-Prinzip** über das Bild geschoben. An jeder Position werden die Werte elementweise multipliziert und aufsummiert. So entsteht eine **Feature Map**, die zeigt, wo das Muster des Filters im Bild vorkommt.
- Es werden **lineare** (Faltung) und **nicht-lineare** Operationen (Aktivierung) kombiniert.
- **Die Kernel-Einträge sind die Gewichte, die gelernt werden.** Im Training findet das Netz selbst heraus, welche Filter für die Aufgabe nützlich sind (Kanten-, Ecken-, Texturdetektoren usw.).
- **Hyperparameter des Convolutional Layer:** **Kernelgröße**, **Anzahl der Filter**, **Stride** (Schrittweite, Standard 1) und **Padding**.
- **Randproblem:** Ohne Polsterung ist die Feature Map **kleiner** als das Bild, und Information am Rand geht verloren. Bei kleinen Bildern ist das unerwünscht. Die Lösung ist **(Zero-)Padding**: Das Bild wird mit einem Rand aus Nullen aufgefüllt (z. B. Breite 1 bei einem 3×3-Kernel), sodass die Größe erhalten bleibt.
- Ein **größerer Stride** verkleinert die Ausgabe ebenfalls.
- *(Hintergrund)* Ausgabegröße = (N − K + 2P)/S + 1. Beispiel: 28×28-Bild, 3×3-Kernel, P = 1, S = 1 ergibt wieder 28×28.
- **Anzahl der Filter:** Jeder Filter arbeitet eine andere Eigenschaft heraus. Die Anzahl der Filter bestimmt die **Tiefe** (Kanalzahl) der Ausgabe.
- **Mehrkanalige Eingaben (n-dimensionale CNN):** RGB-Bilder haben 3 Kanäle, Maschinendaten mehrere Sensoren. Ein Filter hat dann **dieselbe Tiefe wie die Eingabe** und summiert über alle Kanäle.
- **Dünnbesetzte Wechselwirkung:** Jeder Ausgabewert hängt nur von einem kleinen Bildausschnitt ab (**rezeptives Feld**). Als Matrix betrachtet ist die Faltung eine dünnbesetzte Matrix mit geteilten Gewichten. Das ergibt deutlich weniger Parameter als ein MLP.
- **Aktivierung nach der Faltung:** Auf die Feature Map wird eine nicht-lineare Funktion angewendet, meist **ReLU** (Sigmoid und tanh sind möglich).

### 7.5 Pooling Layer

- **Problem:** Viele Filter auf mehreren Kanälen führen zu einem starken Anstieg der Datenmenge.
- **Lösung:** **Informationsverdichtung und Verallgemeinerung** durch Pooling, also eine **Dimensionsreduktion** der Feature Maps. Hyperparameter sind Kernelgröße, Stride und Padding. Pooling hat **keine lernbaren Gewichte**.
- **Max-Pooling** (am häufigsten): Aus jedem Fenster wird nur der **größte Wert** übernommen, der Rest wird verworfen. Das neurologische Vorbild ist die **laterale Hemmung** (eine erregte Nervenzelle hemmt ihre Nachbarn). Standard ist **2×2 mit Stride 2**: Breite und Höhe werden **halbiert**, die **Tiefe** (Anzahl der Feature Maps) **bleibt gleich**.
- **Average-Pooling:** Mittelwert des Fensters.
- **Global (Average) Pooling:** Extremfall, bei dem eine ganze Feature Map auf **einen Wert (1×1)** gemittelt wird. Meist nur einmal ganz am Ende vor dem Fully Connected Layer. Vorteile: deutlich **weniger Parameter**, und das CNN kommt mit **unterschiedlich großen Eingaben** zurecht.
- **Wirkungen von Pooling:**
  - **Translationsinvarianz:** Merkmale werden robuster. Ein Objekt (z. B. ein Auge oder eine Kante) wird auch erkannt, wenn es um ein paar Pixel **verschoben**, leicht gedreht oder verzerrt ist.
  - **Weniger Overfitting:** Durch die Datenreduktion lernt das Modell weniger auswendig.
  - **Weniger Rechenaufwand** in den Folgeschichten.

### 7.6 Fully Connected Layer, Loss und Hyperparameter

- Nach den Zyklen aus Faltung und Pooling werden die Feature Maps per **Flattening** in einen 1D-Vektor umgewandelt. Er ist die Eingabe eines **MLP**.
- Die **Ausgabeschicht hat so viele Neuronen wie Klassen** (bei MNIST 10, meist mit Softmax). In den verdeckten Schichten ist **ReLU** Standard.
- **Loss-Funktion** (Kostenfunktion, Differenz zwischen Vorhersage und Label): **Cross-Entropy** für Klassifikation (kategoriale Labels), **Mean Squared Error (MSE)** für kontinuierliche Werte (Regression). Die Auswahl richtet sich nach der Anwendung.
- **In der Praxis:** Faltung und Pooling werden **mehrfach wiederholt**. Die große Herausforderung ist das **Layer-Design** (Anzahl der Wiederholungen, Filter, Kernelgrößen). Designfreiheit gibt es nur bei Faltung und Pooling, der **Abschluss ist immer ein MLP**.

| Bereich | Hyperparameter |
|---|---|
| Convolution | Kernelgröße, Anzahl der Filter, Stride, Padding, Aktivierungsfunktion |
| Pooling | Art (Max/Average/Global), Fenstergröße, Stride |
| Architektur | Anzahl der Conv/Pool-Blöcke, Größe und Anzahl der FC-Schichten |
| Training | Lernrate, Optimizer, Batchgröße, Epochen, Loss-Funktion, ggf. Dropout |

### 7.7 Training und Daten

- **Aufteilung der Daten** z. B. 80/10/10:
  - **Trainingsmenge:** Gewichte lernen (Forward Pass und Backpropagation)
  - **Validierungsmenge:** das Modell **während** des Trainings bewerten, **Hyperparameter** und Feature Selection bestimmen, Overfitting erkennen (Early Stopping)
  - **Testmenge:** **einmalige, finale Bewertung** am Ende mit noch nie gesehenen Daten. Würde man damit tunen, wäre die Bewertung zu optimistisch.
- **Benchmark-Datensätze:**
  - **MNIST:** Handschriftliche Ziffern, **60 000 Trainings- und 10 000 Testbilder** (keine separate Validierungsmenge), **28×28 Pixel** (784), Graustufen 0–255, normalisiert und zentriert, **10 Klassen** (Ziffern 0–9).
  - **Fashion-MNIST:** gleiches Format (28×28 Graustufen, 70 000 Bilder), aber mit Kleidungsstücken. Eine anspruchsvollere Alternative.
- **Problem kleiner Datensätze** (z. B. Medizin: wenige und teure radiologische Aufnahmen): **Transfer Learning**.
  - Man nimmt ein Modell, das auf einem **sehr großen, generischen** Bilddatensatz vortrainiert wurde: **AlexNet, VGG, ResNet, Inception, DenseNet**.
  - **Idee:** Generische Merkmale (Kanten, Texturen, Formen) aus den ersten Schichten lassen sich auf scheinbar ganz andere Datensätze übertragen. Typisch: die frühen Schichten einfrieren und nur die letzten Schichten bzw. den Klassifikator neu trainieren (Fine-Tuning).
- **Praxis:** ConvNetJS (Karpathy, im Browser), MNIST von Kaggle (als Bilddatensatz oder als CSV).

---

## 8. Fuzzy-Logik

### 8.1 Motivation: Arten von Unsicherheit

| Art | Bedeutung | Werkzeug |
|---|---|---|
| **Stochastische Unsicherheit** | Ob ein Ereignis eintritt, ist zufällig. | Wahrscheinlichkeitsrechnung |
| **Informationale Unsicherheit** | Es gibt zu viele Eigenschaften, um sie gleichzeitig zu verarbeiten. Man wählt aus und bildet subjektive Kategorien. | – |
| **Linguistische Unsicherheit** | **Unschärfe der Sprache** bzw. fehlende Definitionen („A hat mehr Kompetenzen als B“) | **Fuzzy-Logik** |

- Die **klassische Logik** kennt nur **wahr oder falsch**, mit strikten Regeln. Ihr Vorteil: keine Missinterpretationen, und Zusammenhänge lassen sich beweisen. Sie passt aber schlecht zur natürlichen Realität.
- **Ziel der Fuzzy-Logik:** die **natürlich-sprachliche Informationsverarbeitung des Menschen** nachahmen und für Automatisierung nutzbar machen. Beispiel: Der Rat „Beim Anfahren weniger Gas geben“ ist für Menschen verständlich. Eine Maschine braucht konkrete Werte („Gaspedal mit 1 cm pro Sekunde herunterdrücken“).
- **Fuzzy-Systeme:** Sie bilden die Realität komplexitätsreduzierend ab und haben solide mathematische Grundlagen. **Nachteil:** Ihre **Optimalität lässt sich selten nachweisen**.

### 8.2 Fuzzy-Mengen

- **Problem scharfer Mengen:** Begriffe wie „schnell“, „sehr groß“ oder „kurz“ sind **unscharf** und **kontextabhängig** („schnell“ bei einem Flugzeug ≠ „schnell“ bei einem Auto). Eine scharfe Grenze (z. B. 200 km/h = schnell, 199 km/h = nicht schnell) ist willkürlich. Davor und danach gibt es eine Grauzone.
- **Idee:** Die **zweiwertige Zugehörigkeit** (Element ist drin oder nicht) wird aufgegeben. Stattdessen gibt es eine **graduelle Zugehörigkeit**.
- **Definition:** Eine Fuzzy-Menge über einer Grundmenge X ist durch eine **Zugehörigkeitsfunktion** μ: X → [0, 1] gegeben. μ(x) = 1 bedeutet volle Zugehörigkeit, 0 keine Zugehörigkeit, Werte dazwischen bedeuten teilweise Zugehörigkeit. Die Grundmenge kann **kontinuierlich oder diskret** sein.
- Statt [0, 1] sind auch andere linear geordnete Mengen möglich (**L-Fuzzy-Mengen**), in der Praxis aber selten.
- **Interpretationsprobleme:** Es gibt keine einheitliche Semantik. Ob der Unterschied zwischen 0,7 und 0,8 bedeutsam ist, bleibt fraglich. Zugehörigkeitsgrade verschiedener Personen oder Modelle sind **nicht vergleichbar** (wie Noten verschiedener Prüfer). Ein Grad drückt nur aus, dass ein Element **eher** zu einer Menge gehört als ein anderes.
- **Linguistische Variable:** eine Größe (z. B. „Badewassertemperatur“), deren Werte **linguistische Terme** sind (kalt, kühl, angenehm, warm, heiß). Jeder Term ist eine Fuzzy-Menge.

### 8.3 Zugehörigkeitsgrad ist keine Wahrscheinlichkeit

**Flaschenbeispiel:** Ein Durstiger darf zwischen zwei Flaschen wählen.
- Flasche A gehört **mit Wahrscheinlichkeit 0,9** zur Menge der ungiftigen Flüssigkeiten. Sie stammt z. B. aus 10 Flaschen, von denen eine **tödlich vergiftet** ist. Das Risiko ist ein Alles-oder-nichts-Ereignis.
- Flasche B hat den **Zugehörigkeitsgrad 0,9** zu „ungiftig“. Sie ist „ziemlich ungiftig“, z. B. ein Saft knapp nach dem Haltbarkeitsdatum.
- **Er sollte B nehmen.** Wahrscheinlichkeit beschreibt die Unsicherheit, **ob** etwas eintritt. Der Zugehörigkeitsgrad beschreibt, **wie sehr** eine Eigenschaft zutrifft (Gradualität).

### 8.4 Darstellung und Niveaumengen

- **Darstellung:** als **Funktion** (Dreieck, Trapez, Gauß-Glocke, Sigmoid) oder bei endlicher, diskreter Grundmenge als Liste „Element / Zugehörigkeitsgrad“.
- **Kern:** alle Elemente mit voller Zugehörigkeit (1). **Träger:** alle Elemente mit einer Zugehörigkeit über 0. **Höhe:** der größte vorkommende Zugehörigkeitsgrad.
- **Niveaumengen (α-Schnitte):** alle Elemente mit einer Zugehörigkeit von **mindestens α**. Mit ihnen lassen sich Operationen auf Fuzzy-Mengen auf gewöhnliche Mengenoperationen zurückführen.
- **Konvexität:** Eine Fuzzy-Menge über den reellen Zahlen ist genau dann **konvex**, wenn **alle** ihre Niveaumengen Intervalle sind (eine „Hügelform“ ohne Einbuchtungen).

### 8.5 Fuzzy-Logik und Operatoren

**Drei Bedeutungen des Begriffs „Fuzzy-Logik“:**
1. **Im weiten Sinne:** alle Anwendungen und Theorien, in denen Fuzzy-Mengen vorkommen.
2. **Approximatives Schließen:** Inferenzmechanismen wie in Expertensystemen und Reglern.
3. **Im engen Sinne:** eine **mehrwertige Logik** mit Kalkül und Deduktionsmechanismen.

**Beispiel für Unschärfe:** Wer verspricht, um 17:00 Uhr zu kommen, und um 17:01 Uhr eintrifft, hat streng genommen etwas Falsches gesagt. Umgangssprachlich war die Aussage „fast wahr“. Je größer die Verspätung, desto „weniger wahr“. Eine scharfe Grenze für „ca. 17 Uhr“ gibt es nicht.

**Übertragung der Junktoren:** Wahrheitswerte liegen in [0, 1]. **Mindestanforderung:** Für die Werte 0 und 1 müssen die Fuzzy-Operatoren **dieselben Ergebnisse wie die klassischen** liefern.

| Junktor | häufigste Wahl | Alternative |
|---|---|---|
| **Konjunktion (UND)** | **Minimum** min(a, b) | Produkt a · b (t-Normen) |
| **Disjunktion (ODER)** | **Maximum** max(a, b) | a + b − a·b (t-Conormen) |
| **Negation (NICHT)** | **1 − a** | – |
| **Implikation** | wahlweise, z. B. Łukasiewicz min(1, 1 − a + b) | Gödel, Kleene-Dienes max(1 − a, b) |

Für Fuzzy-Mengen entspricht das dem Schnitt (min), der Vereinigung (max) und dem Komplement (1 − μ). **Achtung:** Gesetze wie „A ∧ ¬A = falsch“ (Satz vom ausgeschlossenen Widerspruch) gelten nicht mehr: min(0,5; 0,5) = 0,5 ≠ 0.

### 8.6 Anwendungen

- **Fuzzy-Expertensysteme:** verarbeiten **vage Informationen** gut, wie sie in der Praxis häufig sind (Medizin: „hohes Fieber“). Sie durchlaufen keine starren Entscheidungsbäume wie klassische Expertensysteme. Regeln werden **teilweise aktiviert** und zu einem Gesamtergebnis **verschmolzen**. Dadurch lässt sich die Anzahl der Regeln um den **Faktor 100 bis 1000** reduzieren.
- **Fuzzy-Regelungssysteme (Regler):** z. B. Waschmaschine, Kamera-Autofokus, U-Bahn-Steuerung, Klimaanlage und das Badewasserbeispiel.

### 8.7 Aufbau eines Fuzzy-Reglers

```
scharfer Messwert → [1. Fuzzifizierung] → Zugehörigkeitsgrade
                  → [2. Inferenz mit Regelbasis WENN … DANN …] → unscharfe Ausgabemenge
                  → [3. Defuzzifizierung] → scharfer Stellwert
```

1. **Fuzzifizierung:** Jedem Eingangswert werden seine **Zugehörigkeitsgrade** zu den linguistischen Termen zugeordnet.
2. **Inferenz:** Die einprogrammierten **Regeln** (Expertenwissen in Wenn-dann-Form) werden ausgewertet. Jede Regel **feuert so stark, wie ihre Bedingung erfüllt ist** (mehrere Bedingungen über UND = Minimum). Die Ausgabemenge der Regel wird in dieser Höhe **abgeschnitten** (Mamdani, Clipping). Die Ergebnisse aller Regeln werden per **Maximum** zusammengefasst (Aggregation).
3. **Defuzzifizierung:** Die zusammengefasste Fuzzy-Menge wird in einen **scharfen Ausgangswert** umgewandelt. Standard ist die **Schwerpunktmethode**: Man bestimmt den Flächenschwerpunkt und projiziert ihn auf die x-Achse. Alternativen sind z. B. Mittelwert der Maxima oder Maximum.

### 8.8 Beispiel Badewasserregler

- **Aufgabe:** Abhängig von der aktuellen Badewassertemperatur wird der Zufluss geregelt, damit das Wasser immer angenehm warm ist.
- **Eingang:** linguistische Variable „Badewassertemperatur“ mit den Termen **kalt, kühl, angenehm, warm, heiß** (Messfühler in der Wanne).
- **Ausgänge:** Öffnung des **blauen** (kalten) und des **roten** (warmen) Ventils, also „Temperaturzufuhr_blau“ bzw. „_rot“ mit den Termen **stark, mittel, aus**.
- **Fuzzifizierung:** Ein Messwert von **56 °C** gehört zu „warm“ mit **0,31** und zu „heiß“ mit **0,675**. Der Vektor (kalt, kühl, angenehm, warm, heiß) ist also (0; 0; 0; 0,31; 0,675). Das Wasser ist „zwischen warm und heiß, eher heiß“.
- **Inferenz:** z. B. Regel 1: „Wenn Temperatur heiß, dann blau stark und rot aus“. Sie ist nur zu 0,675 erfüllt, deshalb wird die Ausgabemenge „stark“ für blau in der Höhe 0,675 abgeschnitten. Regel 2 für „warm“ (0,31) funktioniert analog. Für rot ergibt sich „aus“ in der Höhe max(0,675; 0,31) = 0,675.
- **Defuzzifizierung (Schwerpunkt):** Das **rote Ventil bleibt geschlossen** (der Schwerpunkt liegt direkt über „geschlossen“), das **blaue Ventil** öffnet zu ungefähr **86 %**.

### 8.9 Probleme und Hybridsysteme

- **Problem:** Die **Aufstellung der Regelbasis** und die geeignete **Modellierung der Zugehörigkeitsfunktionen** sind schwierig und werden oft per Hand und Erfahrung gemacht.
- **Lösung: Kombination mit neuronalen Netzen.**
  - **Adaptive Fuzzy-Systeme:** Beide Teile existieren **nebeneinander**. Der Fuzzy-Regler liefert dem NN Beispieldaten, das NN erstellt daraus eine **optimierte Regelbasis**. Die Regeln verlieren ihren starren Charakter, das System passt sich an Veränderungen an und ist so auch in sicherheitskritischen Bereichen einsetzbar.
  - **Neuro-Fuzzy-Systeme** (z. B. ANFIS): Beide Systeme **verschmelzen**. Das NN übernimmt die Optimierung der Regelbasis und den Inferenzprozess.
  - Auch **EA** können Zugehörigkeitsfunktionen und Regeln optimieren (Genetic Fuzzy Systems).

### 8.10 Vor- und Nachteile der Fuzzy-Logik

- **Vorteile:** verständliche, sprachliche Regeln (**interpretierbar**, im Gegensatz zum NN), kein exaktes mathematisches Modell der Regelstrecke nötig, robust, weiche Übergänge statt Sprüngen, Expertenwissen direkt nutzbar, wenige Regeln.
- **Nachteile:** Optimalität ist nicht nachweisbar, die Regeln und Zugehörigkeitsfunktionen müssen von Hand entworfen werden (subjektiv), schlecht skalierbar bei vielen Eingangsgrößen (Regelexplosion), **lernt nicht von selbst** (dafür braucht es Hybride).

---

## 9. Querschnitt: Vergleich der Verfahren

| | Clustering | EA / MOEA | KNN / CNN | Fuzzy-Logik |
|---|---|---|---|---|
| **Aufgabe** | Gruppen finden (ohne Labels) | Optimieren (Suche im Lösungsraum) | Lernen aus Beispielen: Klassifikation, Regression | Schließen und Regeln mit vagem Wissen |
| **Eingabe** | ungelabelte Daten | Fitnessfunktion und Kodierung | gelabelte Daten (viele) | Expertenwissen als Regeln |
| **Ergebnis** | Clusterzuordnung | (Menge von) guten Lösungen | trainiertes Modell | scharfer Stellwert |
| **Erklärbarkeit** | mittel | mittel (Lösung sichtbar, Weg zufällig) | gering (**Black Box**) | **hoch** (lesbare Regeln) |
| **Hauptschwäche** | k und Skalierung, runde Cluster | keine Optimalitätsgarantie, Parametertuning | Datenhunger, Overfitting, lokale Minima | Regelbasis per Hand, keine Optimalität |
| **Typischer Einsatz** | Kundensegmente, Weinsorten | TSP, Rucksack, Designoptimierung | Bilderkennung, Prognose | Regelung, Medizin-Expertensysteme |

**Gemeinsame Grenze:** Alle Verfahren liefern **Näherungen ohne Optimalitätsbeweis**, hängen stark von **Parametern und Daten** ab und müssen **empirisch** (viele Läufe, Statistik, Benchmarks) bewertet werden. Nach dem **No-Free-Lunch-Theorem** gibt es kein universell bestes Verfahren.

**Kombinationen (Hybride):** EA optimieren Gewichte oder Architekturen von NN (Neuroevolution) bzw. Hyperparameter (AutoML). NN lernen Fuzzy-Regeln (Neuro-Fuzzy). EA optimieren Fuzzy-Regler. Clustering dient der Vorverarbeitung für überwachtes Lernen.

---

## 10. Projektarbeit und experimentelles Vorgehen

- **Projektarbeit:** Konzeption eines **Benchmarkproblems** aus NN, EA oder Fuzzy-Logik in Gruppen (2–3 Personen), dazu eine Präsentation (ca. 15 min). Sie ist kombinierbar mit dem Bachelorprojekt (separate Bewertung der Praxisarbeit, Erweiterung zur kleinen Bachelorarbeit durch Theorieteil und Beschreibung).
- **Abgabe:** Projektarbeit und Präsentationsfolien **am Prüfungstag bis 18 Uhr** in die „Übung“ im ILIAS-Ordner hochladen, auch erst nach der Prüfung. Eine Person pro Gruppe reicht.

### 10.1 Bewertungskriterien (laut Hinweisblatt)

Übergeordnet: **Konsistenz und hinreichende Ausführung des Entwicklungsprozesses.**

- [ ] **Datensatz:** Herkunft, Umfang, Merkmale, Datenstruktur und Vorverarbeitung beschrieben
- [ ] **Problem:** Problemstellung, Zielsetzung und Lösungsstrategie nachvollziehbar
- [ ] **Verfahren:** Algorithmus bzw. Modell fachlich korrekt erklärt und die Wahl begründet
- [ ] **Darstellung:** Entwicklungs- und Lösungsprozess visualisiert (Flowchart, Ablaufdiagramm, Pseudocode)
- [ ] **Experimente:** Konfigurationen transparent, Parametervariation dokumentiert, Performance analysiert
- [ ] **Innovation:** eigener konzeptioneller, methodischer oder technischer Beitrag erkennbar
- [ ] **Evaluation:** Methoden und Kennzahlen begründet, Ergebnisse kritisch interpretiert, Schwächen und Grenzen benannt

### 10.2 Häufige Fehler (laut Hinweisblatt)

| Fehler | So vermeiden |
|---|---|
| Metrik steht da, kann aber nicht erklärt werden | Zu jeder Metrik drei Sätze können: Was misst sie? Was ist gut? Was heißt unser Wert? |
| Abbildung nicht selbsterklärend | Überschrift, Beschriftung von x- und y-Achse, Parameter in der Legende |
| y-Achse automatisch skaliert, kleine Unterschiede wirken riesig („Lügen mit Zahlen“) | Achse selbst setzen, möglichst bei 0 beginnen oder den Ausschnitt deutlich kennzeichnen, Zahlenwerte dazuschreiben |
| Schritte des Verfahrens oder der Entwicklung nicht erklärbar | **Jede Person** kann jeden Schritt erklären, auch den Teil der anderen |
| Eigene Leistung nicht vom Stand der Technik abgegrenzt | Klar trennen: Das gab es schon (Bibliothek, Paper), das ist von uns |

### 10.3 Mögliche Fragen zum Projekt

*(Abgeleitet aus den Kriterien, nicht offiziell. Mit euren eigenen Zahlen beantworten.)*

1. Woher stammt euer Datensatz bzw. Benchmarkproblem, und was habt ihr vorverarbeitet?
2. Warum dieses Verfahren und nicht ein anderes aus der Vorlesung?
3. Erklärt den Ablauf eures Algorithmus an eurem Diagramm.
4. Welche Parameter habt ihr variiert, und welche Wirkung hatte das?
5. Was sagt eure Metrik aus, und warum ist sie geeignet?
6. Ist die Verbesserung wirklich groß, oder sieht sie nur im Diagramm so aus?
7. Was ist euer eigener Beitrag gegenüber fertigen Lösungen?
8. Wo sind die Grenzen, und was würdet ihr als Nächstes verbessern?

### 10.4 Vorgehen bei Experimenten

- **Empfohlene Dokumentation (laut Vorlesung):**
  - **Algorithmus** benennen (z. B. Steady-State-GA, SMS-EMOA)
  - **Pseudocode oder Flowchart**
  - **Komponenten und Parameter** benennen (Kodierung, Operatoren, Selektion, Raten, Populationsgröße, Abbruch)
  - **Testfälle** als Tabelle (z. B. Test 1–3 mit unterschiedlicher Populationsgröße, Mutations- und Rekombinationsrate)
  - **Metrik** festlegen (Fitness, IGD+, HV, Accuracy …)
  - **Mindestens 30 Läufe pro Testfall**, weil EA zufallsabhängig sind
  - **Statistische Auswertung und Visualisierung** (Boxplots, Konvergenzkurven)
  - **Interpretation im Sinne von Hypothesen** („Höhere Mutationsrate verbessert … weil …“)

---

## 11. Kurzübungen aus den Folien mit Antworten

Laut Hinweisblatt zeigen die Kurzübungen, in welche Richtung die Fragen gehen. Rechnungen sind in der Befragung nicht zu erwarten, die Ergebnisse stehen hier zum Nachvollziehen. Die Antworten sind selbst erarbeitet, es gibt keine offizielle Musterlösung dazu.

### 11.1 Evolutionäre Algorithmen

**Erläutern Sie Mutation, Rekombination, Fitness und Selektion in der darwinschen Theorie.**
- **Mutation:** zufälliger Fehler beim Kopieren der DNA, Quelle echter Neuerungen.
- **Rekombination:** Das Erbgut der Eltern wird neu gemischt, es entsteht nichts grundsätzlich Neues.
- **Fitness:** wie gut ein Lebewesen angepasst ist, also seine Chance zu überleben und sich fortzupflanzen.
- **Selektion:** Weil Ressourcen knapp sind, setzen sich besser Angepasste häufiger durch.

**DNA-Strang C-T-G-A-G-T-G:** Punktmutation an Stelle 5 ersetzt das G durch eine andere Base, z. B. C-T-G-A-**A**-T-G. Einfügen von T nach Stelle 3 ergibt C-T-G-**T**-A-G-T-G. Die Ergebnisse der Rekombination stehen in 4.7.

**Rucksack mit 6 Gegenständen** (Nutzen 8, 8, 6, 10, 12, 12; Gewicht 1, 2, 2, 4, 6, 10; Kapazität 12): Ziel ist maximaler Nutzen, Nebenbedingung ist ein Gewicht von höchstens 12.

| Lösung | Gewicht | Nutzen | zulässig? |
|---|---|---|---|
| (0, 1, 1, 0, 1, 1) | 20 | 38 | nein |
| (1, 0, 1, 0, 1, 0) | 9 | 26 | **ja** |
| (1, 1, 1, 1, 1, 1) | 25 | 56 | nein |

**Welche Nachteile haben Permutationsmutation und Ordnungsrekombination?**
- **Permutationsmutation (Tausch):** Beim TSP ändern sich bis zu vier Kanten, die Veränderung ist also eher groß. Eine Mutation soll aber nur wenig verändern. Besser ist die Inversion mit nur zwei neuen Kanten.
- **Ordnungsrekombination:** Es können Kanten entstehen, die **kein Elter** hatte. Gute Teilstrecken gehen verloren. Besser ist die Kantenrekombination.

**Beispiel Uniform Crossover:** Eltern 1-1-1-1 und 0-0-0-0, Münzwurf je Stelle „E1, E2, E2, E1“ ergibt die Kinder 1-0-0-1 und 0-1-1-0.
**Beispiel Misch-Crossover (Shuffle):** Beide Eltern gleich durchmischen, z. B. Stellen in der Reihenfolge 3-1-4-2, dann einen 1-Punkt-Crossover ausführen und die Stellen zurücksortieren. So hängt das Ergebnis nicht davon ab, welche Gene nebeneinander stehen.

**Gaußmutation auf (2,7; 2,1; 3,0; 1,8; 1,9):** Zu jedem Wert kommt eine kleine normalverteilte Zufallszahl, z. B. (2,8; 2,0; 3,0; 1,9; 1,7). Kleine Änderungen sind häufig, große selten.

### 11.2 MOEA

**Welche zwei Qualitätsziele gibt es? Beschreiben Sie sie an einer Abbildung.** Konvergenz und Diversität. Skizze: zwei Achsen f₁ und f₂ (beide minimieren), eine Kurve als wahre Pareto-Front. Punkte **nah an der Kurve** zeigen Konvergenz, Punkte **gleichmäßig entlang der ganzen Kurve** zeigen Diversität. Schlechte Fälle: Punkte weit weg von der Kurve oder alle auf einem Haufen.

**Vergleichen Sie NSGA-II und SPEA2 bei Elitismus und Diversität.**

| | NSGA-II | SPEA2 |
|---|---|---|
| **Elitismus** | Eltern und Nachkommen gemeinsam sortieren, beste Fronten übernehmen | alle nicht dominierten Lösungen aus Eltern und Nachkommen übernehmen (Original: Archiv) |
| **Bewertung** | Rang der Front | Summe der Stärken der dominierenden Lösungen plus Dichte |
| **Diversität** | Crowding Distance (Abstand zu den direkten Nachbarn je Ziel) | Abstand zum k-ten Nachbarn, dichte Stellen werden schrittweise ausgedünnt |

**Welche Metriken gibt es?** Hypervolumen (S-Metrik), GD, IGD und IGD+. Einzelheiten in 5.11.

**Was besagt das No-Free-Lunch-Theorem?** Über alle denkbaren Probleme gemittelt ist kein Optimierungsverfahren besser als ein anderes. Deshalb wählt man das Verfahren passend zum Problem und vergleicht es mit Benchmarks.

**Pareto-optimale Lösungen** (zwei Kriterien, beide minimieren; in Klammern, wie viele andere die Lösung dominiert):

| Front | Lösungen |
|---|---|
| 1 (Pareto-Front) | (10, 34) [9] · (66, 15) [3] · (82, 7) [1] |
| 2 | (32, 67) [6] · (37, 49) [6] |
| 3 | (33, 84) [3] · (70, 79) [0] · (78, 72) [0] · (94, 65) [0] |
| 4 | (47, 84) [1] · (46, 92) [0] |
| 5 | (64, 85) [0] |

**Problem bei vielen Zielen:** Je mehr Ziele, desto seltener ist eine Lösung in allen mindestens gleich gut. Fast alle Lösungen sind dann nicht dominiert, und die Pareto-Dominanz kann kaum noch auswählen. Außerdem braucht man viel mehr Punkte für die Front, sie lässt sich schlecht darstellen, und das Hypervolumen wird sehr teuer.

### 11.3 Neuronale Netze

**Schwellenwertelemente** (Ausgabe 1, wenn die gewichtete Summe ≥ θ ist):

| Aufgabe | Lösung |
|---|---|
| w₁ = 2, w₂ = −4, θ = −1 | berechnet **NICHT x₂** |
| x₁ ODER x₂ | w = (1, 1), θ = 1 |
| x₁ UND NICHT x₂ | w = (1, −1), θ = 1 |
| x₁ UND NICHT x₂ UND NICHT x₃ | w = (1, −1, −1), θ = 1 |
| (x₁ UND x₂) ODER NICHT x₃ | w = (1, 1, −2), θ = 0 |
| (x₁ ODER x₂) UND x₃ | w = (1, 1, 2), θ = 3 |

**Netz aus drei Schwellenwertelementen (Übung 2):** Das erste feuert bei „x₁ und nicht x₂“, das zweite bei „x₂ und nicht x₁“, das dritte verknüpft beide mit ODER. Das Netz berechnet **XOR**, was ein einzelnes Element nicht kann.

**Tabelle mit Sigmoid-Neuronen (Kurzübung):**

| x₁ | x₂ | N1 Eingabe → Ausgabe | N2 Eingabe → Ausgabe | N3 Eingabe → Ausgabe |
|---|---|---|---|---|
| 0 | 0 | 0 → 0,5 | 0 → 0,5 | 1 → 0,731 |
| 0 | 1 | 1 → 0,731 | −1 → 0,269 | 1 → 0,731 |
| 1 | 0 | 1 → 0,731 | −1 → 0,269 | 1 → 0,731 |
| 1 | 1 | 2 → 0,881 | −2 → 0,119 | 1 → 0,731 |

Die Ausgabe ist immer gleich, weil sich N1 und N2 genau zu 1 ergänzen. Mit diesen Gewichten unterscheidet das Netz also nichts, es müsste erst **trainiert** werden.

**Adjazenzmatrix, Eingabe (1, 1):** Die Zeilen sind die Zielneuronen S₁ bis S₅: (0,1 0,9), (0,1 0,3), (0,5 0,7), (0,9 0,3), (0,9 0,9). Die Eingaben der S-Neuronen sind damit **1,0 / 0,4 / 1,2 / 1,2 / 1,8**.

**Um welche Netze handelt es sich?**
1. Neuronen 3, 4 und 5 mit Schleife auf sich selbst: **rekurrent** (direkte Rückkopplung).
2. Alle Pfeile zeigen nach oben, einige überspringen eine Schicht: **Feed-Forward** mit Abkürzungen (Shortcut-Verbindungen). Kein streng geschichtetes MLP.
3. Verbindungen zwischen den Neuronen 3, 4 und 5 derselben Schicht: **rekurrent** (seitliche, laterale Rückkopplung).

**Erläutern Sie das MLP und das Prinzip der Backpropagation.** Siehe 6.3 und 6.6.

### 11.4 CNN

- **Ausgabegröße** bei 32×32, Filter 6×6, Padding 2, Stride 2: **16×16**. Mit Filter 5×5 und Stride 3 geht die Rechnung nicht auf (11,33). In der Praxis wird abgerundet, also **11×11**. Merke: Ein größerer Stride macht die Ausgabe kleiner.
- **Wie viel Padding hält die Größe gleich?** Bei Stride 1 an jedem Rand (Filtergröße − 1) / 2 Reihen, also 1 bei 3×3 und 2 bei 5×5. Das geht glatt nur bei ungeraden Filtern.
- **Pooling mit 2×2 und Stride 2** auf die 6×6-Matrix der Folie:

| Max-Pooling | Average-Pooling | L2-Norm-Pooling |
|---|---|---|
| 6 · 7 · 8 | 3,25 · 3,75 · 4,75 | 7,94 · 9,43 · 10,63 |
| 3 · 4 · 3 | 1,5 · 1,75 · 1 | 3,74 · 4,36 · 3,16 |
| 4 · 7 · 8 | 1,25 · 3 · 4,5 | 4,12 · 7,62 · 10,30 |

- **Warum Pooling, welche Vorteile?** weniger Daten und Rechenaufwand, weniger Overfitting, unempfindlicher gegen kleine Verschiebungen.
- **Warum meist Max-Pooling?** Es behält das stärkste Signal, also die Information „Merkmal ist hier vorhanden“. Der Mittelwert verwässert es. Außerdem ist es sehr einfach zu berechnen.

### 11.5 Fuzzy-Logik

**Kern, Träger, Höhe und α-Schnitt (Übung 1):**

| | A | B |
|---|---|---|
| **Kern** (Zugehörigkeit 1) | 2 bis 3 | nur 5 |
| **Träger** (Zugehörigkeit > 0) | 2 bis unter 8 | zwischen 0 und 6 |
| **Höhe** | 1 | 1 |
| **α-Schnitt 0,5** (≥ 0,5) | 2 bis 7 | 3,5 bis 5,5 |
| **strenger α-Schnitt** (> 0,5) | 2 bis unter 5 | zwischen 3,5 und 5,5 |

**Zeichnerisch:** Komplement = Kurve an der Höhe 0,5 spiegeln. Durchschnitt = immer die **untere** der beiden Kurven. Vereinigung = immer die **obere**.

**Übung 2b:** Die zweite Funktion auf der Folie passt nicht zur Zeichnung in 2a. Vermutlich sind die Werte 1 und 0 außen vertauscht: „POS“ müsste links von −1 den Wert 0 und rechts von 1 den Wert 1 haben.

---

## 12. Glossar

| Begriff | Erklärung |
|---|---|
| **Adjusted Rand Index (ARI)** | externes Gütemaß für Clustering, um den Zufall bereinigt (1 = perfekt, ≈ 0 = Zufall) |
| **Aktivierungsfunktion** | bildet die Netzeingabe eines Neurons auf seine Aktivierung ab (Sigmoid, tanh, ReLU) |
| **Backpropagation** | Lernverfahren für MLP: Der Fehler wird rückwärts durch das Netz geführt, die Gewichte werden per Gradientenabstieg angepasst. |
| **Crossover** | Rekombination zweier Eltern zu Nachkommen |
| **Crowding Distance** | Diversitätsmaß in NSGA-II (Abstand zu den Nachbarn auf der Front) |
| **Defuzzifizierung** | Umwandlung einer Fuzzy-Ausgabemenge in einen scharfen Wert (z. B. Schwerpunkt) |
| **Dendrogramm** | Baumdarstellung des hierarchischen Clusterings |
| **Elitismus** | Die besten Individuen werden unverändert übernommen. |
| **Ellbogenkriterium** | Wahl von k am Knick der TWSS-Kurve |
| **Exploration / Exploitation** | breit suchen vs. gute Bereiche verfeinern |
| **Feature Map** | Ergebnis eines Faltungsfilters in einem CNN |
| **Fitness** | Güte eines Lösungskandidaten |
| **Forward / Backward Pass** | Berechnung der Ausgabe bzw. Rückführung des Fehlers zu den Gewichten |
| **Fuzzifizierung** | Übersetzung eines scharfen Werts in Zugehörigkeitsgrade |
| **Genotyp / Phänotyp** | kodierte Darstellung vs. tatsächliche Lösung |
| **Hypervolumen (S-Metrik)** | dominiertes Volumen im Zielraum bis zu einem Referenzpunkt |
| **IGD / IGD+** | Abstand der Referenzfront zur gefundenen Front (kleiner ist besser) |
| **Kernel / Filter** | kleine Gewichtsmatrix, die im CNN über das Bild geschoben wird |
| **Linguistische Variable** | Größe, deren Werte sprachliche Terme (Fuzzy-Mengen) sind |
| **Linkage** | Definition des Abstands zwischen Clustern (single, complete, average, Ward) |
| **Metaheuristik** | allgemeine, problemunabhängige Suchstrategie |
| **MLP** | mehrschichtiges Perzeptron (Feed-Forward-Netz mit verdeckten Schichten) |
| **Mutation** | kleine zufällige Änderung eines Individuums |
| **Nischentechnik** | verhindert Übervölkerung, erhält Diversität (Crowding, Sharing) |
| **No-Free-Lunch-Theorem** | Über alle Probleme gemittelt ist kein Optimierer besser als ein anderer. |
| **Overfitting** | Auswendiglernen der Trainingsdaten, schlechte Generalisierung |
| **Padding / Stride** | Randauffüllung bzw. Schrittweite des Kernels |
| **Pareto-Dominanz** | in keinem Ziel schlechter, in mindestens einem besser |
| **Pareto-Front / -Menge** | nicht dominierte Lösungen im Ziel- bzw. Entscheidungsraum |
| **Perzeptron** | Schwellenwertelement, kann nur linear separierbare Probleme lösen |
| **Pooling** | Verdichtung der Feature Maps (Max/Average), bringt Translationsinvarianz |
| **Schwellenwertelement** | einfachstes Neuron: feuert, sobald die gewichtete Summe den Schwellwert erreicht |
| **Selektionsdruck** | Stärke der Bevorzugung fitter Individuen |
| **Silhouettenkoeffizient** | internes Clustermaß von −1 bis 1 (eigener Cluster gegen Nachbarcluster) |
| **Steady-State-EA** | erzeugt pro Schritt nur einen Nachkommen (μ + 1) statt einer ganzen Generation |
| **Transfer Learning** | ein vortrainiertes Modell auf eine neue Aufgabe übertragen |
| **Translationsinvarianz** | Erkennung unabhängig von kleinen Verschiebungen |
| **Truncated Selection** | nur die besten x % überleben |
| **TWSS / Inertia** | Summe der quadrierten Abstände zu den Clusterzentren |
| **Zugehörigkeitsfunktion** | ordnet jedem Element einen Grad in [0, 1] zu |

---

## 13. Kontrollfragen zum Selbsttest

Geordnet nach dem Hinweisblatt. Erst selbst laut formulieren, dann im genannten Abschnitt nachlesen.

**Optimierungsprobleme**
1. Was ist das Ziel beim TSP, was beim Rucksackproblem? Nenne je eine Anwendung. (3.4)
2. Warum setzt man bei NP-schweren Problemen Heuristiken ein? (3.1, 3.2)
3. Wie geht ein EA mit unzulässigen Rucksacklösungen um? (3.4)

**Evolutionäre Algorithmen**

4. Nenne die Prinzipien der Evolution und ihre Entsprechung im EA. (4.1, 4.2)
5. Beschreibe den Ablauf eines generischen EA. Welche sieben Bausteine braucht er? (4.3)
6. Welche drei Kriterien erfüllt ein gutes Encoding? Nenne ein Gegenbeispiel. (4.4)
7. Vergleiche fitnessproportionale, rangbasierte und Truncated Selection. (4.5)
8. Wozu dient Elitismus, und welche Gefahr hat er? (4.5)
9. Was sind Exploration, Exploitation und zeitabhängiger Selektionsdruck? (4.5)
10. Nenne je eine Mutation für Bitstring, reelle Zahlen und Permutation. Warum ist beim TSP die Inversion besser als der Tausch? (4.6)
11. Erkläre Ein-Punkt-, Uniform-, Ordnungs- und Kantenrekombination. (4.7)

**MOEA**

12. Erkläre Pareto-Dominanz, Pareto-Menge und Pareto-Front am Autokauf. (5.1, 5.2)
13. Welche zwei Qualitätsziele hat ein MOEA? Zeichne sie. (5.3, 11.2)
14. Beschreibe den Ablauf von NSGA-II. Was macht die Crowding Distance? (5.6)
15. Was unterscheidet einen Steady-State-EA von einem generationellen EA? (5.7)
16. Was bedeutet ε-Dominanz, und wie sichert ε-MOEA die Diversität? (5.7)
17. Welches Individuum entfernt SMS-EMOA? Was ist das Hypervolumen? (5.8)
18. Woraus setzt sich die Fitness bei SPEA2 zusammen, und was passiert bei zu vielen nicht dominierten Lösungen? (5.9)
19. Vergleiche alle vier Verfahren bei Elitismus und Diversität. (5.10)
20. Was sagen Hypervolumen und IGD aus, und was ist jeweils besser? (5.11)

**Neuronale Netze**

21. Wie funktioniert ein Schwellenwertelement, und warum scheitert es an XOR? Wie löst ein MLP das? (6.2)
22. Was passiert in einem Neuron, und wozu dienen die Gewichte? (6.3)
23. Welche Aktivierungsfunktionen gibt es, und wann nimmt man welche? (6.4)
24. Warum muss die Aktivierungsfunktion nicht-linear und differenzierbar sein? (6.3, 6.4)
25. Erkläre Forward- und Backward-Propagation in Worten. (6.6)
26. Woran erkennt man Overfitting, und was hilft? (6.7)

**CNN**

27. Warum eignen sich CNN besser für Bilder als ein MLP? (7.1)
28. Beschreibe den Ablauf vom Bild bis zur Klasse. (7.3)
29. Was macht eine Faltung, und was wird dabei gelernt? Wozu Padding und Stride? (7.4)
30. Was bewirkt Pooling, und warum meist Max-Pooling? (7.5, 11.4)

**Fuzzy-Logik**

31. Was unterscheidet eine Fuzzy-Menge von einer klassischen Menge? (8.2)
32. Warum ist ein Zugehörigkeitsgrad keine Wahrscheinlichkeit? (8.3)
33. Wie werden UND, ODER und NICHT umgesetzt? (8.5)
34. Beschreibe die drei Schritte eines Fuzzy-Reglers am Badewasserbeispiel. (8.7, 8.8)
35. Was sind Vor- und Nachteile, und wie helfen neuronale Netze dabei? (8.9, 8.10)

**Nachrangig (nicht auf dem Hinweisblatt)**

36. Beschreibe k-means in vier Schritten und nenne drei Schwächen. (2.3)
37. Wie findet man ein gutes k? (2.4)
38. Erkläre Single-, Complete- und Average-Linkage. (2.5)
39. Was sagt das No-Free-Lunch-Theorem? (1, 9, 11.2)
