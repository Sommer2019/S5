# Musterlösung zur Probeklausur 2 Software Engineering

Gehört zu [`Probeklausur_SE_2.md`](Probeklausur_SE_2.md). Zum Nachlesen: [`Zusammenfassung_SE.md`](Zusammenfassung_SE.md) (Abschnitte in Klammern).

> Bei offenen Aufgaben zählt die **Begründung**. Andere Antworten sind richtig, wenn sie Fachbegriff, Folge und Behebung nennen. Das Verhalten des Codes in D2, D3, D4 (Vergleich mit `==`) und G1 wurde mit Spring Boot 3.5 und Vue 3.5 ausprobiert.

---

## Teil A – Agiles Manifest (14 P.)

### A1 Fallstudie (11 P.) → (1)

a) Zwei Punkte, je 1 P.:
- Alle zwei Wochen eine nutzbare Version: **P1, P3** (kontinuierliche Auslieferung), auch W2 und P7.
- Der Werkstattleiter ist täglich erreichbar: **P4, P6**, auch W1 und W3.

b) Drei der folgenden Probleme, je 3 P.:

| Textstelle | Fachbegriff (1) | Wert / Prinzip (1) | Verbesserung (1) |
|---|---|---|---|
| Aufgaben werden täglich zugeteilt | **Mikromanagement**, keine **Selbstorganisation** | P5, P11 | Team zieht sich die Aufgaben selbst (**Pull**) |
| Codezeilen als Maßstab | falsche **Fortschrittsmessung** | P7 (P5) | fertige Stories nach der **Definition of Done** zählen |
| Funktionen „für später“ | **Verschwendung (waste)** | P10 | nur umsetzen, was im Backlog oben steht |
| 3000 Zeilen, „Aufräumen bringt nichts“ | **technische Schulden**, geringe **Kohäsion** | P9 | **Refactoring** fest einplanen, Klasse aufteilen |

### A2 Termine (3 P.) → (1.2)

1. **Daily** · 2. **Retrospektive** · 3. **Sprint Review**

---

## Teil B – Funktionale Anforderungen (16 P.)

### B1 Vom Prozess zum Use Case (4 P.) → (2.1)

a) „Gerät reparieren“ (oder „Reparatur abwickeln“). Auslöser: Die Kundin gibt ein defektes Gerät ab.

b) Zum Beispiel „Gerät annehmen“ mit dem Teilergebnis **erfasster Auftrag und Abholschein**. Oder „Kosten schätzen“ mit dem Ergebnis Kostenvoranschlag.

c) Je 1 P., Name aus **Substantiv + Verb**, z. B.:
- „Reparaturauftrag anlegen“, Akteur Annahme
- „Kostenvoranschlag erstellen“, Akteur Fachkraft
- „Kostenvoranschlag annehmen“, Akteur Kundin

### B2 User Stories (6 P.) → (2.3)

1. **Ungeeignet:** beschreibt ein Bedienelement, kein Ziel, kein Nutzen. Besser: „Als Fachkraft möchte ich meine Arbeitszeit am Auftrag speichern, damit sie abgerechnet werden kann.“ Farbe und Position gehören in den Dialogentwurf.
2. **Gut:** echte Rolle, fachliche Funktion, klarer Nutzen, klein. Akzeptanzkriterien klären, welche Status angezeigt werden.
3. **Ungeeignet:** viel zu groß (**Epic**), Nutzen nichtssagend. Aufteilen, z. B. „Als Werkstattleiter möchte ich alle offenen Aufträge sehen, damit ich die Arbeit verteilen kann.“

### B3 System-Operation (4 P.) → (2.5)

a) **Vorbedingung** (1 P.): Der Auftrag existiert und ist nicht abgeschlossen.
**Nachbedingungen** (je 1 P.): Eine neue Position mit Beschreibung und Preis **wurde angelegt**. Sie **ist** mit dem Auftrag **verbunden**.

b) Das ist eine **Tätigkeit** des Benutzers. Eine Nachbedingung beschreibt **deklarativ den Zustand danach** (1 P.).

### B4 Glossar (2 P.) → (2.5)

**Ein Begriff mit zwei Bedeutungen** ist der schlimmste Fall: Team und Fachbereich reden aneinander vorbei, falsche Funktionen entstehen (1 P.). Abhilfe: **Glossar** mit eindeutigen Begriffen und englischen Namen, z. B. Reparaturauftrag = `RepairOrder`, Teilebestellung = `PartsOrder` (1 P.).

---

## Teil C – Priorisierung und Planung (12 P.)

### C1 Reihenfolge (8 P.) → (3)

| Platz | Story | Begründung |
|---|---|---|
| 1 | **A** Auftrag anlegen | **Kernnutzen**, und alles andere setzt Aufträge voraus (**Sachlogik**), geringe Kosten |
| 2 | **B** Großhändler | **höchstes technisches Risiko**. Früh mit einem **Durchstich** klären, ob es überhaupt geht |
| 3 | **C** SMS | **viel Nutzen, geringe Kosten**, „Wo drückt der Schuh?“, setzt Aufträge voraus |
| 4 | **D** Farben | kaum Nutzen, „nice to have“ |

**Bewertung:** je Platz 1 P., je Begründung 1 P. **A–C–B–D** ist auch richtig, z. B.: „30 Anrufe am Tag fallen für nur 3 SP weg. Bestellt wird bis dahin wie bisher.“ Dann sollte B wenigstens als Durchstich früh geprüft werden. **B–A–C–D** geht ebenfalls, wenn das Risiko die Begründung ist.

### C2 Release planen (4 P.) → (D.4)

a) Velocity = (18 + 22 + 20) / 3 = **20 SP** (1 P.). 110 / 20 = 5,5 → **6 Iterationen = 12 Wochen** (1 P.).

b) 10 Wochen sind 5 Iterationen, also etwa **100 SP**. Rund **10 SP** passen nicht (1 P.). Termin fest → **Umfang** anpassen: Die unwichtigsten Stories streichen oder verschieben. Der **Product Owner** stimmt das mit den **Stakeholdern** ab (1 P.). Überstunden wären ein Verstoß gegen P8.

---

## Teil D – Backend (36 P.)

### D1 Falsche Schicht? (8 P.) → (4)

Je 1 P. für Problem und richtigen Ort:

1. **Geschäftsregel nur im Frontend:** Der Preis lässt sich mit curl oder Devtools **manipulieren**. Berechnung in die **Fachkonzeptschicht**, das Frontend zeigt ihn nur an.
2. **Datenhaltung verschickt Nachrichten:** geringe Kohäsion, Speichern geht nicht mehr ohne SMS. Das Repository speichert nur, der **Service** koordiniert beides.
3. **Domäne hängt an HTTP**, also an der Präsentation: nicht ohne Webserver nutzbar oder testbar. Die HTTP-Antwort gehört in den **Controller**.
4. **Schicht übersprungen:** Der Controller hängt an der Datenhaltung. Kommt eine Regel oder Transaktion dazu, landet sie im Controller. Aufruf über den **Service**. *(Als bewusste Vereinfachung bei reinem Lesen vertretbar, wenn das begründet wird.)*

### D2 Annotationen (6 P.) → (5)

| Zeile | Fehler | Folge | Behebung |
|---|---|---|---|
| 1 | `@Controller` | Spring hält die Rückgabe nicht für den Body, sondern sucht eine Seite → **404** | `@RestController` |
| 7 | `@GetMapping` | `POST` auf diese URL ergibt **405** | `@PostMapping` |
| 8 | `@Valid` fehlt | `@NotBlank` wird nicht geprüft, **leere Gerätenamen** kommen durch | `@Valid @RequestBody` |
| 15 | `@Service` fehlt | keine Bean für den Konstruktor, Anwendung **startet nicht** | `@Service` |

### D3 Beziehungen (10 P.) → (6)

a) Tabellen (1 P.): `person`, `customer`, `technician`, `repair_order`, `order_item`. Bei `JOINED` bekommt auch die abstrakte Oberklasse eine Tabelle.
Fremdschlüssel: `repair_order` → `customer_id` (1 P.), `order_item` → `repair_order_id` und `technician_id` (1 P.). Sie stehen immer auf der „many“-Seite. Eine Verknüpfungstabelle gibt es wegen `mappedBy` nicht.

b) Die Position ist **noch da**, der Fremdschlüssel unverändert (1 P.). `ALL` enthält nur `REMOVE`, das wirkt beim Löschen des **Auftrags**. Es fehlt **`orphanRemoval = true`** (1 P.).

c) **Ungeeignet** (1 P.): Die Nummer ist nur **innerhalb eines Auftrags** eindeutig, jeder Auftrag hat eine Position 1. Richtig ist der **Surrogatschlüssel** `id` (1 P.).

d) **`LazyInitializationException`** (1 P.). Listen werden erst beim Zugriff geladen (**Lazy Loading**), nach der Transaktion ist der Auftrag **detached** (1 P.). Abhilfe: in der Transaktion laden und als DTO zurückgeben.

e) Keine **Joins** nötig, einfachere Abfragen (1 P.).

### D4 Code-Review (12 P.) → (4.4, 7, 9)

a) Vier der folgenden Probleme, je 2 P.:

| Zeile | Problem und Folge | Behebung |
|---|---|---|
| 4, 9 | **Zustand in einer Singleton-Bean:** Alle Anfragen teilen sich `currentUser`, bei gleichzeitigen Zugriffen steht der falsche Name im Log | lokale Variable oder Parameter |
| 8 | `HttpServletRequest` im Service: Fachschicht hängt an der **Präsentation**, schwer testbar | Controller liest die Anfrage, übergibt nur Werte |
| 8, 18 | liefert **Entities**: Landen sie im JSON, gehen Interna nach außen, bei Rückverweisen droht eine Endlosschleife | DTO |
| 10, 18 | ohne fertige Aufträge kommt **`null`** zurück → `NullPointerException` beim Aufrufer | `new ArrayList<>()`, also leere Liste |
| 11 | lädt **alle** Aufträge und filtert in Java → langsam bei vielen Daten | Abfrage mit Bedingung, z. B. JPQL `WHERE o.status = :status` |
| 12 | `==` vergleicht **Referenzen**: Bei aus der DB geladenen Strings ist das `false`, die Liste bleibt leer | `"DONE".equals(...)`, besser ein **Enum** |
| 17 | `System.out.println` statt Logger | Logger verwenden |
| 21–25 | `double` für Geld → Rundungsfehler | `BigDecimal` |
| 24 | `item.getPart().getPrice()` verletzt die **Regel von Demeter**, Fachlogik am falschen Ort | siehe b) |

b) **`OrderItem`** berechnet den Positionsbetrag (Preis × Menge), denn sie kennt Teil und Menge (1 P.). **`RepairOrder`** summiert ihre Positionen (1 P.). Der Service ruft nur noch `order.total()` auf.

c) Je 1 P.: **Konstruktor-Injektion** mit `final`-Feld · Zugriff über das **Repository**, kein `EntityManager` und kein SQL im Service · Klasse ist als `@Service` in der richtigen Schicht.

---

## Teil E – Entwurfsmuster (18 P.)

### E1 Muster erkennen (8 P.) → (7.4)

| | Muster (1) | Kategorie (1) | Erkennbar an |
|---|---|---|---|
| (1) | **Kompositum** | Strukturmuster | `Assembly` ist ein `Part` und enthält eine Liste von `Part` |
| (2) | **Schablonenmethode** | Verhaltensmuster | `final`-Ablauf, ein abstrakter Schritt |
| (3) | **Fabrik** | Erzeugungsmuster | liefert je nach Eingabe eine andere Unterklasse |
| (4) | **Strategie** | Verhaltensmuster | der Client wählt den Algorithmus und setzt ihn ein |

### E2 Auftragsstatus (5 P.) → (7.8, 7.9)

a) **Zustand** (1 P.). Aufbau (1 P.): `RepairOrder` (Kontext) hat ein Attribut vom Typ des Interfaces `OrderState` und **delegiert** `cancel()` dorthin. `NewState`, `InRepairState` und `DoneState` implementieren es jeweils anders.

b) Ein Objekt kann seine **Klasse nicht wechseln**. Bei jedem Statuswechsel müsste der Auftrag samt Beziehungen zerstört und neu erzeugt werden (1 P.).

c) Mit `switch`: **neun Methoden** ändern, eine vergessene fällt nicht auf. Mit dem Muster: **eine neue Klasse** und der Übergang dorthin, `RepairOrder` bleibt gleich (1 P.). **Open-Closed-Prinzip:** offen für Erweiterung, geschlossen für Änderung (1 P.).

> **Typischer Punktverlust:** „Strategie“ antworten. Den Status wählt nicht der Client frei aus, er ergibt sich aus dem Lebenszyklus des Auftrags.

### E3 GRASP (3 P.) → (7.2)

a) **`RepairOrder`**, nach dem **Erzeuger-Muster**: Der Auftrag enthält die Positionen, sie hängen existenziell von ihm ab (Listen-Muster). Vorteil: Er kann gleich beide Seiten der Beziehung setzen.

b) Geringe **Kohäsion**: Die Klasse hat viele nicht zusammengehörige Aufgaben. Aufteilen in **Anwendungsfall-Controller**, z. B. `OrderController`, `StockController`, `InvoiceController`.

### E4 Singleton (2 P.) → (7.6)

1. Konstruktor ist `public`: Jeder kann mit `new` weitere Objekte erzeugen → `private`.
2. `getInstance()` erzeugt bei **jedem** Aufruf ein neues Objekt → `if (instance == null) instance = new LabelPrinter(); return instance;`

---

## Teil F – Tests (10 P.)

### F1 Testfälle (5 P.) → (8.1)

a) **Given:** ein nicht abgeschlossener Auftrag mit einer Position. **When:** `finish()` wird aufgerufen. **Then:** Status ist `DONE` und das Abschlussdatum ist gesetzt. (1 P. für Given und When, 1 P. für **beide** Nachbedingungen)

b) Je 1 P.: Auftrag **ohne Position** → `IllegalStateException` · Auftrag **schon abgeschlossen** → `IllegalStateException`.

c) **Rot.** Das beweist, dass der Test wirklich etwas prüft. Danach kommt nur so viel Code, bis er grün ist (1 P.).

### F2 Assertions (5 P.) → (8.2, 8.3)

a) Zu schwach: Auch eine leere oder falsche Liste ist nicht `null`. Besser: `assertThat(order.getItems()).containsExactly(display);`

b) Reihenfolge vertauscht: Bei JUnit steht der **erwartete** Wert zuerst, sonst ist die Fehlermeldung irreführend. `assertEquals(Status.DONE, order.getStatus());`

c) Der Test ist auch grün, wenn **keine** Ausnahme kommt. `assertThrows(IllegalStateException.class, () -> order.finish());`

d) **Unnötig aufwendig** (1 P.): Die Berechnung braucht weder Spring noch Datenbank. Ein **Unit-Test** mit `new RepairOrder()` ist schnell und zeigt die Fehlerstelle genauer. `@SpringBootTest` ist für **Integrationstests** gedacht, z. B. ob das Speichern klappt (1 P.).

---

## Teil G – Frontend (14 P.)

### G1 Vue-Komponente (8 P.) → (10.2, 10.3)

Vier der folgenden Fehler, je 2 P.:

| Zeile | Fehler | Folge | Behebung |
|---|---|---|---|
| 6 | `loadOrders()` wird **nie aufgerufen** | Liste bleibt beim Öffnen leer | beim Start aufrufen, z. B. in `onMounted` *(ergänzt)* |
| 8 | `.value` fehlt, `orders` ist `const` | Zuweisung scheitert mit einem `TypeError`, keine Anzeige | `orders.value = await response.json()` |
| 14 | `JSON.stringify` fehlt | gesendet wird der Text `[object Object]` | `body: JSON.stringify({ device: device.value })` |
| 12–15 | `Content-Type` fehlt | Backend antwortet **415** | `headers: { 'Content-Type': 'application/json' }` |
| 7, 12 | `response.ok` wird nicht geprüft | Fehler bleiben unbemerkt | prüfen und Meldung anzeigen |
| 15 | Liste wird nach dem Anlegen nicht aktualisiert | neuer Auftrag erscheint erst nach dem Neuladen | `await loadOrders()` am Ende |
| 23 | `order.value.device` | Listenelemente sind keine Refs → `TypeError`, die Liste wird nicht dargestellt | `{{ order.device }}` |

### G2 Fehler eingrenzen (4 P.) → (10.4)

1. Zur URL gibt es keinen `@PostMapping`, z. B. nur einen `@GetMapping`.
2. JSON-Schlüssel passt nicht zum DTO: `device` ist `null`, `@NotBlank` mit `@Valid` schlägt an.
3. Tippfehler in der URL, richtig ist `/api/orders`.
4. Der fehlende Auftrag wird nicht behandelt, z. B. `NullPointerException`. Besser wäre **404**.

### G3 Login-Status (2 P.) → (11)

**Session-Cookie** (1 P.): Der Zustand liegt beim Server, die Sitzung lässt sich **sofort beenden**. Bei nur einem Backend ist das kein Nachteil. Ein JWT bliebe ohne Zusatzaufwand bis zum Ablauf gültig (1 P.).

---

# Lösungen zu den Zusatzaufgaben

**Z1** 45 / (45 + 5) = **0,9**, also 90 %. Bei 1 wurden alle bekannten Fehler vor dem Betrieb gefunden. → (D.1)

**Z2** 60 + 8 − 50 = **18 SP**. Im Diagramm sinkt der Rest nur um 10, weil 8 SP neu dazukamen. → (D.4)

**Z3** Zum Beispiel: „95 % der Suchanfragen werden in unter 1 Sekunde beantwortet.“ · „Neue Mitarbeitende legen nach 30 Minuten Einweisung selbstständig einen Auftrag an.“ → (D.3)

**Z4** **Agiler Festpreis.** In der Checkpoint-Phase arbeiten beide Seiten probeweise zusammen. Danach wird der vorläufige Maximalpreis zum echten Festpreis, oder man steigt aus. → (D.2)

**Z5** **Beobachter** innerhalb von **MVC**: Das **Model** benachrichtigt alle angemeldeten **Views**, sie holen sich die neuen Daten. → (10.6)

**Z6** 1. **Fassade** · 2. **Singleton**, vom Container verwaltet · 3. **Fabrik** (Fabrikmethode). → (7.4, 7.11)
