# Musterlösung Probeklausur Computational Intelligence

Zu [`Probeklausur_CI.md`](Probeklausur_CI.md). Jede Aufgabe hat 5 Punkte. Die Stichpunkte sind ein **Erwartungshorizont**: Eine Antwort in eigenen Worten mit den genannten Kernpunkten bekommt die volle Punktzahl. Formeln werden nicht erwartet. Die Begriffe folgen den Vorlesungsfolien.

---

## Variante A

### A1 – Clustering (5 P.)

- **Überwacht vs. unüberwacht (1 P.):** Beim überwachten Lernen gibt es Trainingsdaten mit bekanntem Ergebnis (Label), das Modell lernt die Zuordnung Eingabe → Ausgabe. Beim unüberwachten Lernen gibt es keine Labels. Das Verfahren sucht selbst Strukturen in den Daten, z. B. Gruppen ähnlicher Objekte (Cluster). Die Merkmale, nach denen gruppiert werden soll, müssen in den Daten enthalten sein.
- **Ablauf k-means (2 P.):**
  1. k Datenpunkte zufällig oder manuell als Startzentren wählen.
  2. Jeden Datenpunkt dem nächstgelegenen Zentrum zuordnen (Abstand z. B. euklidisch), sodass die Streuung im Cluster klein wird.
  3. Jedes Zentrum als Schwerpunkt seiner zugeordneten Punkte neu berechnen.
  4. Schritte 2 und 3 wiederholen, bis sich die Zuordnung bzw. die Lage der Zentren nicht mehr (oder kaum noch) ändert.
- **Schwächen (1 P., zwei davon):** empfindlich gegenüber den Startzentren und der Wahl von k · empfindlich gegenüber der Skalierung der Merkmale (große Zahlenwerte wiegen stärker, deshalb vorher normieren) · findet eher runde, kompakte Cluster, versagt bei Formen wie Halbmonden · Ausreißer verschieben die Zentren.
- **Wahl von k (1 P.):** **Ellbogenkriterium:** Die Streuung innerhalb der Cluster für verschiedene k auftragen und das k am „Knick“ wählen, also dort, wo zusätzliche Cluster kaum noch Verbesserung bringen. Der Knick ist nicht immer eindeutig. **Silhouettenkoeffizient:** Er vergleicht für jeden Punkt den Abstand zum eigenen Cluster mit dem zum nächsten Nachbarcluster. Werte nahe 1 bedeuten gut getrennt, nahe 0 an der Grenze, negativ falsch zugeordnet. Das k mit dem besten Durchschnitt ist belastbarer als der Ellbogen. Beides sind interne Validierungsmaße.

### A2 – Evolutionäre Algorithmen (5 P.)

- **Grundprinzip (1 P.):** EA sind Metaheuristiken, die die biologische Evolution nachahmen (Darwin). Auf eine Menge von Lösungskandidaten (Population) werden Selektion, Rekombination und Mutation angewendet, um eine hinreichend gute, nicht unbedingt optimale Lösung zu finden. Einsatz bei Problemen ohne effizientes exaktes Verfahren.
- **Ablauf (1 P.):** Startpopulation erzeugen → Fitness jedes Individuums bewerten → Eltern auswählen → durch Rekombination und Mutation Nachkommen erzeugen → Nachkommen bewerten → Überlebende für die nächste Generation auswählen → wiederholen bis zu einem Abbruchkriterium (Generationszahl, Zeit, Lösungsqualität, Stagnation).
- **Operatoren (2 P.):**
  - **Selektion:** Bessere Individuen (höhere Fitness) haben eine höhere Chance, sich fortzupflanzen bzw. zu überleben. Beispiele: fitnessproportional (Glücksrad), rangbasiert, Turnierauswahl. Sie treibt die Population in Richtung guter Lösungen.
  - **Rekombination (Crossover):** kombiniert das Erbgut zweier Eltern neu (Ein-/Zwei-/n-Punkt, Uniform). Sie bringt nichts grundsätzlich Neues, setzt aber gute Teile neu zusammen.
  - **Mutation:** kleine zufällige Änderung eines Individuums (Bit kippen, Gauß-Rauschen, Tausch). Sie bringt neue Varianten und wirkt wie eine lokale Suche.
- **Exploration/Exploitation (1 P.):** Exploration heißt, den Suchraum breit zu durchsuchen, damit man nicht in einem lokalen Optimum hängen bleibt. Exploitation heißt, gute Bereiche gezielt zu verfeinern. Ist der Selektionsdruck zu hoch, konvergiert der EA zu früh, ist er zu niedrig, sucht er ziellos. Sinnvoll ist ein **zeitabhängiger Selektionsdruck**: am Anfang gering (breit suchen, Teilpopulationen in allen vielversprechenden Bereichen), später höher (die besten Varianten herausarbeiten).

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

### B1 – Multikriterielle Optimierung (5 P.)

- **Beispiel (1 P.):** Beim Gebrauchtwagen will man einen niedrigen Preis, wenig Kilometer und viel Ausstattung. Diese Ziele widersprechen sich: Das billigste Auto hat meist mehr Kilometer. Es gibt deshalb keine Lösung, die in allen Zielen gleichzeitig die beste ist, sondern viele **Kompromisse**.
- **Pareto-Dominanz (1 P.):** Eine Lösung dominiert eine andere, wenn sie in **keinem** Ziel schlechter und in **mindestens einem** Ziel besser ist.
- **Pareto-Menge/-Front (1 P.):** Die Pareto-Menge enthält alle nicht dominierten Lösungen, also die besten Kompromisse. Ihr Abbild im Zielraum heißt **Pareto-Front**. Die Auswahl aus der Front trifft am Ende ein Mensch nach seinen Präferenzen.
- **Zwei Qualitätsziele (1 P.):** **Konvergenz**: möglichst nah an die wahre Pareto-Front herankommen. **Diversität**: die Front möglichst gleichmäßig und breit abdecken, damit es eine echte Auswahl gibt.
- **NSGA-II (1 P.):** **Nicht-dominierte Sortierung** teilt die Population in Fronten (Ränge) ein, Lösungen der besten Front werden bevorzugt. Das sorgt für Konvergenz. Die **Crowding Distance** bevorzugt innerhalb einer Front Lösungen in dünn besiedelten Bereichen. Das sorgt für Diversität und kommt ohne extra Parameter aus. **Elitismus**: Eltern und Nachkommen werden gemeinsam sortiert, und die besten bilden die nächste Generation, sodass gute Lösungen nicht verloren gehen. Vergleichen lassen sich MOEAs z. B. mit Hypervolumen oder IGD, die Konvergenz und Diversität gleichzeitig bewerten.

### B2 – Künstliche Neuronale Netze (5 P.)

- **Aufbau MLP (1 P.):** Eingabeschicht, eine oder mehrere versteckte Schichten, Ausgabeschicht. Verbindungen gibt es nur zwischen benachbarten Schichten und nur vorwärts (Feed-Forward, ohne Rückkopplung).
- **Gewichte und Aktivierungsfunktion (1 P.):** Jede Verbindung hat ein Gewicht, das den Einfluss des vorderen Neurons angibt. Ein Neuron summiert die gewichteten Eingänge. Die **Aktivierungsfunktion** (z. B. Sigmoid, ReLU) bestimmt daraus die Ausgabe. Nur eine **nichtlineare** Aktivierungsfunktion erlaubt es, nichtlineare Probleme zu lösen. Für Backpropagation muss sie differenzierbar sein.
- **Grenze des Perzeptrons (1 P.):** Ein einzelnes Perzeptron (Schwellenwertelement) trennt die Eingaben mit einer Geraden bzw. Hyperebene. Es kann nur **linear trennbare** Klassen unterscheiden, z. B. UND und ODER, aber nicht XOR bzw. die Biimplikation. Dafür braucht man mehrere Schichten.
- **Lernen mit Backpropagation (1 P.):** Die Gewichte starten zufällig. Ein Trainingsbeispiel läuft vorwärts durch das Netz, die Ausgabe wird mit dem gewünschten Wert verglichen. Der Fehler wird von der Ausgabeschicht schichtweise zurück zu den vorderen Schichten propagiert, und jedes Gewicht wird ein kleines Stück in die Richtung geändert, die den Fehler verringert (Gradientenabstieg auf der Fehlerfläche). Das wiederholt sich über viele Durchläufe. Das ist überwachtes Lernen.
- **Nachteile (1 P., zwei davon):** Blackbox: Die Entscheidung ist kaum nachvollziehbar · braucht viele, gute Trainingsdaten · man weiß nie, ob das globale Optimum erreicht ist (lokale Minima) · bei mathematisch beschreibbaren Problemen oft nicht besser als ein numerisches Verfahren · Gefahr von Overfitting.

### B3 – Hierarchisches Clustering (5 P.)

- **Vergleich mit k-means (1 P.):** k-means liefert eine flache Einteilung in k Cluster, k muss vorher feststehen. Hierarchisches Clustering liefert eine ganze Hierarchie von Clustern. Man sieht, welche Cluster wie eng verwandt sind, und kann die Clusteranzahl nachträglich wählen. Nachteil: hohe Rechenzeit bei vielen Datenpunkten.
- **Strategien (1 P.):** **Bottom-up (agglomerativ):** Jeder Punkt ist zuerst ein eigenes Cluster, schrittweise werden die zwei ähnlichsten Cluster verschmolzen. **Top-down (divisiv):** Alles beginnt als ein Cluster, das schrittweise geteilt wird.
- **Dendrogramm (1 P.):** Ein Baum, in dem jede Verschmelzung ein Knoten ist. Die Höhe des Knotens zeigt den Abstand, bei dem verschmolzen wurde. Schneidet man den Baum auf einer bestimmten Höhe, erhält man die Cluster. Ein großer Sprung in der Höhe deutet auf eine natürliche Clustergrenze hin.
- **Fusionsverfahren (2 P.):**
  - **Single-Linkage:** Abstand zweier Cluster = **kleinster** Abstand zwischen ihren Objekten. Findet auch lang gezogene Cluster, neigt aber zur Kettenbildung.
  - **Complete-Linkage:** Abstand = **größter** Abstand zwischen ihren Objekten. Führt zu kompakten, ähnlich großen Clustern.
  - (Average-Linkage: mittlerer Abstand aller Paare, ein Kompromiss.)
  - **Ward:** Verschmilzt die Cluster, deren Zusammenlegung die Streuung innerhalb der Cluster am wenigsten erhöht. Setzt metrische Merkmale voraus und liefert meist gut interpretierbare, homogene Gruppen.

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

### C2 – Heuristiken und Kodierung (5 P.)

- **Warum Heuristiken (1 P.):** TSP und Rucksackproblem sind NP-schwere kombinatorische Probleme. Die Zahl möglicher Lösungen wächst mit der Problemgröße explosionsartig (beim TSP jede Reihenfolge der Städte). Exakte Verfahren liefern das Optimum, brauchen aber für reale Größen zu lange. Heuristiken liefern in vertretbarer Zeit gute, zulässige Lösungen nahe am Optimum, garantieren das Optimum aber nicht.
- **Genotyp/Phänotyp (1 P.):** Der **Genotyp** ist die kodierte Darstellung, mit der der Algorithmus arbeitet. Der **Phänotyp** ist die tatsächliche Lösung, die man bewertet. Beim Rucksackproblem ist der Genotyp ein Bitstring (1 = Gegenstand eingepackt), der Phänotyp die konkrete Packliste mit Gewicht und Wert. Beim TSP ist der Genotyp eine Permutation der Städte, der Phänotyp die Rundreise mit ihrer Länge.
- **Gute Kodierung (1 P., zwei davon):** Ähnlich kodierte Lösungen sollten ähnliche Fitness haben · die Kodierung bildet den ganzen Suchraum ab und nur diesen (keine ungültigen Lösungen) · die genetischen Operatoren führen nicht aus dem Suchraum heraus. Beim TSP würde z. B. ein normales Crossover Städte doppelt erzeugen, deshalb braucht es Permutationsoperatoren.
- **Elitismus (1 P.):** Die besten Individuen werden unverändert in die nächste Generation übernommen. So geht die beste bisher gefundene Lösung nie durch Mutation oder Rekombination verloren. Alternativ führt man ein Archiv der besten Lösungen.
- **Nischentechniken (1 P.):** Sie verhindern „Übervölkerung“ (Crowding), also dass sich viele fast gleiche Individuen in einem Bereich sammeln und die Vielfalt verloren geht. Dazu braucht man ein Ähnlichkeitsmaß, bei Bitstrings z. B. den Hamming-Abstand. Das erhält die Diversität und schützt vor vorzeitiger Konvergenz.

### C3 – Einordnung der Verfahren (5 P.)

| Verfahren | Problemart | Beispiel |
|---|---|---|
| **Clustering** (unüberwacht) | Gruppen in Daten ohne Labels finden | Kundensegmentierung, Weine nach chemischen Merkmalen gruppieren (Datensatz `wine`) |
| **Evolutionäre Algorithmen** (auch MOEA) | Optimierung, wenn exakte Verfahren zu langsam sind oder mehrere Ziele im Konflikt stehen | Tourenplanung (TSP, z. B. `berlin52`), Rucksackproblem, Konstruktion mit Kosten vs. Qualität |
| **Neuronale Netze / CNN** (überwacht) | Klassifikation, Mustererkennung, Funktionsapproximation aus Beispieldaten | Überlebensvorhersage (Titanic), Bilderkennung, Handschrift, medizinische Bilder |
| **Fuzzy-Logik** | Regeln mit unscharfen, sprachlichen Begriffen; Regelung ohne exaktes Modell | Temperaturregler, Waschmaschine, Expertensysteme |

(je Zeile ca. 1 P.)

- **Gemeinsamkeit (0,5 P.):** Alle sind von der Natur oder vom Menschen inspiriert (Evolution, Gehirn, menschliches Denken in unscharfen Begriffen). Sie lösen Probleme, die sich schwer exakt formalisieren lassen, und liefern brauchbare statt beweisbar optimale Lösungen.
- **Grenze (0,5 P.):** Es gibt keine Garantie für das globale Optimum, und die Ergebnisse hängen stark von Daten, Parametern bzw. Regeln ab. Neuronale Netze sind zudem schwer erklärbar (Blackbox). Wenn ein Problem exakt und effizient lösbar ist, ist ein klassisches Verfahren meist besser.
