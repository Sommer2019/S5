# Musterlösung Probeklausur Computational Intelligence

Zu [`Probeklausur_CI.md`](Probeklausur_CI.md). Jede Aufgabe hat 5 Punkte. Die Stichpunkte sind ein **Erwartungshorizont**: Eine Antwort in eigenen Worten mit den genannten Kernpunkten bekommt die volle Punktzahl. Formeln werden nicht erwartet. Die Begriffe folgen den Vorlesungsfolien.

---

## Variante A

### A1 – Evolutionäre Algorithmen (5 P.)

- **Grundprinzip (1 P.):** EA sind Metaheuristiken, die die biologische Evolution nachahmen (Darwin). Auf eine Menge von Lösungskandidaten (Population) werden Selektion, Rekombination und Mutation angewendet, um eine hinreichend gute, nicht unbedingt optimale Lösung zu finden. Einsatz bei Problemen ohne effizientes exaktes Verfahren.
- **Ablauf (1 P.):** Startpopulation erzeugen → Fitness jedes Individuums bewerten → Eltern auswählen → durch Rekombination und Mutation Nachkommen erzeugen → Nachkommen bewerten → Überlebende für die nächste Generation auswählen → wiederholen bis zu einem Abbruchkriterium (Generationszahl, Zeit, Lösungsqualität, Stagnation).
- **Operatoren (2 P.):**
  - **Selektion:** Bessere Individuen (höhere Fitness) haben eine höhere Chance, sich fortzupflanzen bzw. zu überleben. Beispiele: fitnessproportional (Glücksrad), rangbasiert, Turnierauswahl. Sie treibt die Population in Richtung guter Lösungen.
  - **Rekombination (Crossover):** kombiniert das Erbgut zweier Eltern neu (Ein-/Zwei-/n-Punkt, Uniform). Sie bringt nichts grundsätzlich Neues, setzt aber gute Teile neu zusammen.
  - **Mutation:** kleine zufällige Änderung eines Individuums (Bit kippen, Gauß-Rauschen, Tausch). Sie bringt neue Varianten und wirkt wie eine lokale Suche.
- **Exploration/Exploitation (1 P.):** Exploration heißt, den Suchraum breit zu durchsuchen, damit man nicht in einem lokalen Optimum hängen bleibt. Exploitation heißt, gute Bereiche gezielt zu verfeinern. Ist der Selektionsdruck zu hoch, konvergiert der EA zu früh, ist er zu niedrig, sucht er ziellos. Sinnvoll ist ein **zeitabhängiger Selektionsdruck**: am Anfang gering (breit suchen, Teilpopulationen in allen vielversprechenden Bereichen), später höher (die besten Varianten herausarbeiten).

### A2 – Multikriterielle Optimierung (5 P.)

- **Beispiel (1 P.):** Beim Gebrauchtwagen will man einen niedrigen Preis, wenig Kilometer und viel Ausstattung. Diese Ziele widersprechen sich: Das billigste Auto hat meist mehr Kilometer. Es gibt deshalb keine Lösung, die in allen Zielen gleichzeitig die beste ist, sondern viele **Kompromisse**.
- **Pareto-Dominanz (1 P.):** Eine Lösung dominiert eine andere, wenn sie in **keinem** Ziel schlechter und in **mindestens einem** Ziel besser ist.
- **Pareto-Menge/-Front (1 P.):** Die Pareto-Menge enthält alle nicht dominierten Lösungen, also die besten Kompromisse. Ihr Abbild im Zielraum heißt **Pareto-Front**. Die Auswahl aus der Front trifft am Ende ein Mensch nach seinen Präferenzen.
- **Zwei Qualitätsziele (1 P.):** **Konvergenz**: möglichst nah an die wahre Pareto-Front herankommen. **Diversität**: die Front möglichst gleichmäßig und breit abdecken, damit es eine echte Auswahl gibt.
- **NSGA-II (1 P.):** **Nicht-dominierte Sortierung** teilt die Population in Fronten (Ränge) ein, Lösungen der besten Front werden bevorzugt. Das sorgt für Konvergenz. Die **Crowding Distance** bevorzugt innerhalb einer Front Lösungen in dünn besiedelten Bereichen. Das sorgt für Diversität und kommt ohne extra Parameter aus. **Elitismus**: Eltern und Nachkommen werden gemeinsam sortiert, und die besten bilden die nächste Generation, sodass gute Lösungen nicht verloren gehen. Vergleichen lassen sich MOEAs z. B. mit Hypervolumen oder IGD, die Konvergenz und Diversität gleichzeitig bewerten.

### A3 – Fuzzy-Logik (5 P.)

- **Problem der klassischen Logik (1 P.):** Klassische Logik kennt nur wahr oder falsch bzw. „gehört zur Menge“ oder „gehört nicht dazu“. Menschen denken und sprechen aber in unscharfen Begriffen wie „warm“, „schnell“ oder „etwa 17 Uhr“. Eine scharfe Grenze (z. B. 120 km/h = schnell, 119 km/h = nicht schnell) ist willkürlich. Fuzzy-Logik will diese natürlich-sprachliche, unscharfe Informationsverarbeitung für Maschinen nutzbar machen.
- **Fuzzy-Menge (1 P.):** Statt „drin oder nicht drin“ hat jedes Element einen **Zugehörigkeitsgrad** zwischen 0 und 1. Eine Temperatur kann z. B. gleichzeitig zu einem Teil zu „warm“ und zu einem Teil zu „heiß“ gehören. Begriffe wie „warm“ sind **linguistische Terme** einer **linguistischen Variable** (Badewassertemperatur: kalt, kühl, angenehm, warm, heiß). Für die Werte 0 und 1 verhalten sich die Fuzzy-Operatoren wie die klassischen.
- **Fuzzy-Regler, drei Schritte (3 P.):**
  1. **Fuzzifizierung:** Der scharfe Messwert (z. B. 56 °C) wird in Zugehörigkeitsgrade übersetzt, z. B. „warm“ zu 0,31 und „heiß“ zu einem Restanteil.
  2. **Inferenz (Regelauswertung):** Expertenwissen als Wenn-dann-Regeln, z. B. „Wenn Temperatur heiß, dann Kaltwasser stark und Warmwasser aus“. Jede Regel feuert so stark, wie ihre Bedingung erfüllt ist.
  3. **Defuzzifizierung:** Die Ergebnisse aller Regeln werden zusammengefasst und in einen scharfen Stellwert übersetzt, z. B. Ventilöffnung 70 %.
  - Vorteil: Regeln sind für Menschen verständlich, und es braucht kein exaktes mathematisches Modell der Strecke. Nachteil: Die Optimalität lässt sich selten nachweisen.

---

## Variante B

### B1 – Optimierungsprobleme und Encoding (5 P.)

- **TSP (1 P.):** Gesucht ist die kürzeste oder günstigste Rundreise, die jede Stadt genau einmal besucht und zum Start zurückkehrt. Anwendung: Tourenplanung, Bohren von Leiterplatten.
- **Rucksackproblem (1 P.):** Aus Gegenständen mit Gewicht und Nutzen wird die Auswahl mit dem größten Gesamtnutzen gesucht, ohne das erlaubte Gewicht zu überschreiten. Anwendung: Beladung, Projektauswahl bei festem Budget.
- **Warum heuristisch (1 P.):** Beide sind NP-schwer, und die Zahl der Möglichkeiten wächst explosionsartig. Exakte Verfahren dauern bei realen Größen zu lange. Heuristiken liefern in vertretbarer Zeit gute, zulässige Lösungen, garantieren das Optimum aber nicht.
- **Kodierung (1 P.):** TSP als **Permutation** der Städte, Rucksack als **Bitstring** (1 = eingepackt). Der Genotyp ist die Kodierung, der Phänotyp die tatsächliche Rundreise bzw. Packliste.
- **Kriterien (1 P.):** Ähnlich kodierte Lösungen haben ähnliche Fitness · die Kodierung bildet den gesamten Suchraum ab und nur diesen · der Suchraum ist unter den genetischen Operatoren abgeschlossen, sie erzeugen also wieder gültige Lösungen.

### B2 – Künstliche Neuronale Netze (5 P.)

- **Aufbau MLP (1 P.):** Eingabeschicht, eine oder mehrere versteckte Schichten, Ausgabeschicht. Verbindungen gibt es nur zwischen benachbarten Schichten und nur vorwärts (Feed-Forward, ohne Rückkopplung).
- **Gewichte und Aktivierungsfunktion (1 P.):** Jede Verbindung hat ein Gewicht, das den Einfluss des vorderen Neurons angibt. Ein Neuron summiert die gewichteten Eingänge. Die **Aktivierungsfunktion** (z. B. Sigmoid, ReLU) bestimmt daraus die Ausgabe. Nur eine **nichtlineare** Aktivierungsfunktion erlaubt es, nichtlineare Probleme zu lösen. Für Backpropagation muss sie differenzierbar sein.
- **Grenze des Perzeptrons (1 P.):** Ein einzelnes Perzeptron (Schwellenwertelement) trennt die Eingaben mit einer Geraden bzw. Hyperebene. Es kann nur **linear trennbare** Klassen unterscheiden, z. B. UND und ODER, aber nicht XOR bzw. die Biimplikation. Dafür braucht man mehrere Schichten.
- **Lernen mit Backpropagation (1 P.):** Die Gewichte starten zufällig. Ein Trainingsbeispiel läuft vorwärts durch das Netz, die Ausgabe wird mit dem gewünschten Wert verglichen. Der Fehler wird von der Ausgabeschicht schichtweise zurück zu den vorderen Schichten propagiert, und jedes Gewicht wird ein kleines Stück in die Richtung geändert, die den Fehler verringert (Gradientenabstieg auf der Fehlerfläche). Das wiederholt sich über viele Durchläufe. Das ist überwachtes Lernen.
- **Nachteile (1 P., zwei davon):** Blackbox: Die Entscheidung ist kaum nachvollziehbar · braucht viele, gute Trainingsdaten · man weiß nie, ob das globale Optimum erreicht ist (lokale Minima) · bei mathematisch beschreibbaren Problemen oft nicht besser als ein numerisches Verfahren · Gefahr von Overfitting.

### B3 – NSGA-II und SPEA2 (5 P.)

- **Gemeinsamkeit (1 P.):** Beide sind elitäre MOEA auf Basis der Pareto-Dominanz. Eltern und Nachkommen konkurrieren gemeinsam um die Plätze der nächsten Generation, die Eltern werden per Turnier mit zwei Teilnehmern gewählt.
- **Bewertung (1 P.):** NSGA-II sortiert in **Fronten** und vergibt Ränge. SPEA2 zählt, wie viele Lösungen jede Lösung dominiert (**Stärke**), und summiert für jede Lösung die Stärken derer, von denen sie dominiert wird. Dazu kommt ein Wert für die **Dichte**. Null bei der Rohfitness heißt nicht dominiert.
- **Elitismus (1 P.):** NSGA-II füllt die neue Population Front für Front auf. SPEA2 übernimmt alle nicht dominierten Lösungen aus Eltern und Nachkommen und füllt bei Bedarf nach Fitness auf (im Originalpaper mit einem Archiv fester Größe).
- **Diversität (1 P.):** NSGA-II bevorzugt innerhalb der letzten Front Lösungen mit großer **Crowding Distance**, also in dünn besiedelten Bereichen. SPEA2 nutzt den Abstand zum **k-ten nächsten Nachbarn** und löscht bei Überfüllung schrittweise Lösungen an dichten Stellen.
- **Metrik (1 P., eine davon):** **Hypervolumen:** dominierter Raum bis zu einem Referenzpunkt, größer ist besser. **IGD/IGD+:** mittlerer Abstand der wahren Front zur gefundenen Lösungsmenge, kleiner ist besser. Beide erfassen Konvergenz und Diversität.

---

## Variante C

### C1 – Convolutional Neural Networks (5 P.)

- **Warum für Bilder (1 P.):** CNNs funktionieren grundsätzlich wie neuronale Netze (Gewichte, Aktivierungsfunktionen, Backpropagation), sind aber auf die räumliche Struktur von Bildern zugeschnitten. Statt jedes Pixel einzeln mit jedem Neuron zu verbinden, laufen kleine Filter (Kernel) über das Bild. Das spart sehr viele Parameter und findet lokale Muster wie Kanten egal wo im Bild. Ein CNN **lernt seine Merkmale selbst**, statt sie von Hand vorzugeben.
- **Drei Schichtarten (2 P.):**
  - **Convolutional Layer (Faltung):** Kernel (z. B. 3×3) wandern schrittweise (Stride) über das Bild und erzeugen Feature Maps. Jeder Filter reagiert auf ein Merkmal, frühe Schichten auf Kanten, spätere auf komplexere Formen.
  - **Pooling Layer:** verdichtet die Feature Maps, meist Max-Pooling (2×2 → größter Wert). Breite und Höhe werden kleiner, die Tiefe bleibt.
  - **Fully Connected Layer:** Die Feature Maps werden zu einem Vektor „geflacht“ (Flattening). Ein klassisches MLP übernimmt dann die eigentliche Klassifikation. Die Ausgabeschicht hat so viele Neuronen wie Klassen.
  - Faltung und Pooling wiederholen sich mehrfach, sie übernehmen die Merkmalsextraktion.
- **Pooling und Translationsinvarianz (1 P.):** Pooling reduziert die Datenmenge und Parameterzahl, verallgemeinert und senkt so die Gefahr von Overfitting. **Translationsinvarianz**: Ein Merkmal (z. B. ein Auge) wird auch dann erkannt, wenn es um einige Pixel verschoben, leicht gedreht oder verzerrt ist.
- **Datenaufteilung (1 P.):** Mit der **Trainingsmenge** werden die Gewichte gelernt. Mit der **Validierungsmenge** wird das Modell während des Trainings bewertet, um Hyperparameter (Filtergröße, Schichtzahl) zu wählen und Overfitting zu erkennen. Mit der **Testmenge** wird das fertige Modell einmal am Ende auf ungesehenen Daten bewertet, z. B. bei einer Aufteilung 80/10/10. Problem bei kleinen Datensätzen (z. B. Medizin): wenig Daten für alle drei Mengen.

### C2 – Selektion (5 P.)

- **Fitnessproportional (1 P.):** Glücksrad, jedes Individuum bekommt einen Sektor passend zu seiner Fitness. Einfach, aber ein „Superindividuum“ kann dominieren. Liegen alle Werte nah beieinander, verschwindet der Selektionsdruck.
- **Rangbasiert (1 P.):** Nach Fitness sortieren und die Wahrscheinlichkeit nach dem **Rang** vergeben. Nur die Reihenfolge zählt, nicht der absolute Wert. Das vermeidet das Dominanzproblem, kostet aber Sortieraufwand und konvergiert langsamer.
- **Truncated (1 P.):** Nur die besten x % überleben, der Rest scheidet sicher aus. Einfach und deterministisch, aber hoher Selektionsdruck und schneller Verlust an Diversität.
- **Elitismus (1 P.):** Das beste oder die k besten Individuen kommen **unverändert** in die nächste Generation. So geht die beste gefundene Lösung nicht durch Zufall, Mutation oder Rekombination verloren. Eine Alternative ist ein Archiv.
- **Zu hoher Selektionsdruck (1 P.):** Wenige gute Individuen verdrängen alle anderen, die Diversität geht verloren, und der EA bleibt in einem lokalen Optimum hängen (**vorzeitige Konvergenz**). Besser ist ein Druck, der anfangs gering ist und später steigt.

### C3 – Aktivierungsfunktionen und Propagation (5 P.)

- **Wozu (1 P.):** Das Neuron summiert die gewichteten Eingänge, die Aktivierungsfunktion macht daraus seine Ausgabe. Ist sie nur linear, bleibt das ganze Netz trotz vieler Schichten eine einzige lineare Abbildung und kann keine nicht-linearen Probleme lösen.
- **Drei Funktionen (2 P.):**
  - **Sigmoid:** Werte zwischen 0 und 1, glatt. Gut für kleine MLP und als Ausgabe bei zwei Klassen. In tiefen Netzen verschwindet der Gradient.
  - **tanh:** Werte zwischen −1 und 1, um 0 zentriert. Gut für verdeckte Schichten kleiner Netze.
  - **ReLU:** negative Werte werden 0, positive bleiben. Sehr schnell, Standard in tiefen Netzen und CNN.
  - (Auch möglich: Sprungfunktion für einfache Schwellenwertelemente, Softmax für die Ausgabe bei mehreren Klassen.)
- **Forward und Backward (1 P.):** **Forward:** Die Eingabe läuft Schicht für Schicht durch das Netz bis zur Ausgabe. **Backward:** Die Abweichung vom gewünschten Wert wird von hinten nach vorne auf die Gewichte verteilt, und jedes Gewicht wird ein kleines Stück so geändert, dass der Fehler sinkt.
- **Sprungfunktion (1 P.):** Sie ist am Sprung nicht differenzierbar und überall sonst flach (Steigung 0). Es gibt also keine Richtung, in die man die Gewichte verbessern könnte.

---

## Variante D

### D1 – Mutation und Rekombination (5 P.)

- **Aufgaben (1 P.):** Die **Mutation** verändert ein einzelnes Individuum leicht und zufällig. Sie bringt Neues ein und wirkt wie eine lokale Suche. Die **Rekombination** mischt das Erbgut zweier Eltern und kann gute Teillösungen zusammenführen, erzeugt aber keine neuen Genwerte.
- **Mutationen (1 P., zwei davon):** Bit-Flip (Bit kippen) · Gaußmutation (kleine Zufallszahl addieren) · Tausch zweier Positionen · Inversion (Abschnitt umdrehen).
- **Rekombinationen (1 P., zwei davon):** Ein-/Zwei-Punkt-Crossover (Abschnitte tauschen) · Uniform Crossover (für jedes Gen zufällig ein Elter) · Ordnungsrekombination (Abschnitt von Elter 1, Rest in der Reihenfolge von Elter 2) · Kantenrekombination (möglichst nur Kanten der Eltern übernehmen).
- **Kein Ein-Punkt-Crossover beim TSP (1 P.):** Er kann Städte doppelt und andere gar nicht enthalten. Das Kind ist dann keine gültige Rundreise. Der Suchraum wäre unter dem Operator nicht abgeschlossen.
- **Inversion statt Tausch (1 P.):** Eine Mutation soll nur wenig ändern. Beim Tausch zweier nicht benachbarter Städte ändern sich vier Kanten, bei der Inversion nur zwei.

### D2 – Steady-State-MOEA (5 P.)

- **Unterschied (1 P.):** Generationell heißt, dass viele Nachkommen auf einmal entstehen und die Population pro Generation neu gebildet wird (z. B. NSGA-II). Steady-State heißt, dass pro Schritt nur **ein** Nachkomme entsteht und sofort eingeordnet wird.
- **ε-MOEA (2 P.):** Es gibt eine **Population** und ein **Archiv**. Je ein Elternteil kommt aus beiden, zusammen erzeugen sie einen Nachkommen. In die Population kommt er, wenn er dort jemanden dominiert. Ins Archiv kommt er nach der **ε-Dominanz**: Der Zielraum ist in Kästchen eingeteilt, und pro Kästchen bleibt höchstens eine Lösung.
- **SMS-EMOA (1 P.):** Zwei zufällige Eltern erzeugen einen Nachkommen. Danach muss ein Individuum weichen: das am häufigsten dominierte oder, wenn keines dominiert ist, das mit dem **kleinsten Beitrag zum Hypervolumen**.
- **Diversität (1 P.):** ε-MOEA über das **Gitter**, weil sich Lösungen nicht in einem Kästchen häufen können. SMS-EMOA über das **Hypervolumen**, weil dicht beieinander liegende Lösungen kaum etwas beitragen und deshalb zuerst wegfallen.

### D3 – Schwellenwertelement und Netz (5 P.)

- **Vorbild (1 P.):** Eine Nervenzelle sammelt über die Dendriten Signale. Überschreitet die Spannung einen Schwellwert, feuert sie und gibt über das Axon einen Impuls weiter.
- **Funktionsweise (1 P.):** Die Eingaben werden gewichtet und summiert. Erreicht die Summe den Schwellwert, ist die Ausgabe 1, sonst 0. So lassen sich z. B. UND, ODER und NICHT umsetzen.
- **Linear separierbar (1 P.):** Zwei Klassen lassen sich durch eine **einzige** Gerade (allgemein Hyperebene) trennen. Bei XOR liegen gleiche Ausgaben auf den Diagonalen, dafür gibt es keine solche Gerade.
- **Lösung (1 P.):** Mehrere Elemente in Schichten verbinden. Zwei Elemente ziehen je eine Trenngerade, ein drittes verknüpft die Ergebnisse. Das ist die Idee des MLP.
- **Netzarten (1 P.):** Im **Feed-Forward-Netz** fließt die Information nur vorwärts, ohne Zyklen. Im **rekurrenten Netz** gibt es Rückkopplungen zu sich selbst, zur eigenen oder zu früheren Schichten. Es hat dadurch eine Art Gedächtnis und eignet sich für Folgen wie Sprache oder Handschrift.
