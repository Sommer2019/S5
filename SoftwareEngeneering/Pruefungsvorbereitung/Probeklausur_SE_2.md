# Probeklausur 2 Software Engineering

**Modul:** Software Engineering (Prof. Dr. Johannes Mauer)
**Bearbeitungszeit:** 120 Minuten · **Gesamtpunkte:** 120

> **Hinweise zum Üben**
> - Neue Aufgaben mit neuem Beispiel, ergänzend zu [`Probeklausur_SE.md`](Probeklausur_SE.md). Neu dabei ist ein eigener Teil zu **Entwurfsmustern**. Aufgabenform und Punkteverteilung sind eine **eigene Annahme**.
> - Du schreibst **keinen eigenen Code**. Du beurteilst Code, findest Fehler und ergänzt höchstens eine Zeile.
> - Antwortmuster: *Stelle → Problem (Fachbegriff) → Folge → Behebung.*
> - Als Richtwert gilt **1 Punkt ≈ 1 Minute**. Lösung: [`Probeklausur_SE_2_Loesung.md`](Probeklausur_SE_2_Loesung.md).

| Teil | Thema | Punkte | [Zusammenfassung](Zusammenfassung_SE.md) |
|---|---|---|---|
| A | Agiles Manifest | 14 | Abschnitt 1 |
| B | Funktionale Anforderungen | 16 | Abschnitt 2 |
| C | Priorisierung und Planung | 12 | Abschnitt 3, D.4 |
| D | Backend | 36 | Abschnitte 4–6, 9 |
| E | Entwurfsmuster | 18 | Abschnitt 7 |
| F | Tests | 10 | Abschnitt 8 |
| G | Frontend | 14 | Abschnitte 10–11 |

**Durchgehendes Beispiel:** Die Werkstatt **FixIt** repariert Elektrogeräte. Sie lässt eine Software für Reparaturaufträge entwickeln. Ein Auftrag (`RepairOrder`) gehört zu einer Kundin oder einem Kunden (`Customer`) und besteht aus Positionen (`OrderItem`). Jede Position erledigt eine Fachkraft (`Technician`). Backend: Spring Boot, Frontend: vue.js.

---

## Teil A – Agiles Manifest (14 Punkte)

### A1 Fallstudie (11 P.)

> Das Team von FixIt nennt sich agil. Alle zwei Wochen gibt es eine neue, lauffähige Version, die FixIt sofort benutzt. Der Werkstattleiter sitzt im selben Raum und beantwortet Fragen direkt.
>
> Die Geschäftsführung verteilt jeden Morgen die Aufgaben an die einzelnen Entwickler und kontrolliert abends die geschriebenen Codezeilen. Wer weniger als 200 Zeilen schafft, muss das begründen.
>
> Ein Entwickler hat „für später“ schon eine Mehrsprachigkeit und ein Bonusprogramm eingebaut. Bestellt hat das niemand.
>
> Die Klasse `RepairOrder` hat inzwischen 3000 Zeilen. Auf den Hinweis, dass jede Änderung drei Tage dauert, heißt es: „Aufräumen bringt dem Kunden nichts.“

a) Nennen Sie **zwei** Dinge, die gut laufen, und das jeweils passende Prinzip oder den passenden Wert. (2 P.)

b) Nennen Sie **drei** Probleme, jeweils mit Fachbegriff (1 P.), verletztem Wert oder Prinzip (1 P.) und Verbesserung (1 P.). (9 P.)

### A2 Welcher Termin hilft? (3 P.)

Nennen Sie zu jeder Situation den passenden Scrum-Termin. (je 1 P.)

1. Zwei Entwickler arbeiten seit gestern unbemerkt an derselben Aufgabe.
2. Im letzten Sprint gab es zum dritten Mal Streit über unklare Zuständigkeiten.
3. Die Werkstatt soll sagen, ob die neue Auftragsübersicht so brauchbar ist.

---

## Teil B – Funktionale Anforderungen (16 Punkte)

### B1 Vom Prozess zum Use Case (4 P.)

> Eine Kundin gibt ein defektes Gerät ab. Die Annahme erfasst Gerät und Fehlerbeschreibung und gibt einen Abholschein aus. Eine Fachkraft untersucht das Gerät und erstellt einen Kostenvoranschlag. Stimmt die Kundin zu, wird repariert. Am Ende holt sie das Gerät ab und bezahlt.

a) Wie heißt der **Geschäftsprozess**, welches **Ereignis** löst ihn aus? (1 P.)

b) Nennen Sie einen **Geschäftsanwendungsfall** mit seinem Teilergebnis. (1 P.)

c) Leiten Sie **zwei Systemanwendungsfälle** mit Akteur ab. Beachten Sie die Namensregel. (2 P.)

### B2 User Stories beurteilen (6 P.)

Beurteilen Sie jede Story. Verbessern Sie sie, wenn nötig. (je 2 P.)

1. „Als Fachkraft möchte ich auf den blauen Speichern-Button oben rechts klicken.“
2. „Als Kunde möchte ich den Stand meiner Reparatur online sehen, damit ich nicht anrufen muss.“
3. „Als Werkstattleiter möchte ich Aufträge, Lager, Rechnungen und Personal verwalten, damit alles digital ist.“

### B3 System-Operation (4 P.)

Die System-Operation `hinzufuegenPosition(auftrag, beschreibung, preis)` fügt einem Auftrag eine Position hinzu. Das geht nur, solange der Auftrag nicht abgeschlossen ist.

a) Nennen Sie **eine Vorbedingung** und **zwei Nachbedingungen**. (3 P.)

b) Ein Kollege schreibt als Nachbedingung: „Der Benutzer gibt die Position ein.“ Was ist daran falsch? (1 P.)

### B4 Glossar (2 P.)

Im Team sagt die Annahme „Auftrag“ zur Reparatur, der Einkauf nennt so eine Bestellung von Ersatzteilen. Erklären Sie das Problem und die Abhilfe.

---

## Teil C – Priorisierung und Planung (12 Punkte)

### C1 Reihenfolge festlegen (8 P.)

| | User Story | Aufwand |
|---|---|---|
| **A** | Als Annahme möchte ich einen Auftrag anlegen, damit kein Zettel mehr verloren geht. | 5 SP |
| **B** | Als Fachkraft möchte ich Ersatzteile direkt beim Großhändler bestellen, damit ich Zeit spare. *(Die Schnittstelle ist kaum dokumentiert, mehrere Firmen sind daran gescheitert.)* | 13 SP |
| **C** | Als Kunde möchte ich per SMS erfahren, dass mein Gerät fertig ist, damit ich nicht nachfragen muss. *(Heute rufen täglich etwa 30 Personen an.)* | 3 SP |
| **D** | Als Annahme möchte ich die Farben der Oberfläche ändern, damit sie mir gefällt. | 3 SP |

Legen Sie eine Reihenfolge fest (4 P.) und begründen Sie jede Position mit **Risiko, Kosten, Nutzen** oder **Sachlogik** (4 P.).

### C2 Release planen (4 P.)

Das Team hat in den letzten drei Iterationen 18, 22 und 20 Story Points geschafft. Im Arbeitsvorrat liegen noch 110 SP. Eine Iteration dauert zwei Wochen.

a) Wie groß ist die Velocity? Wie viele Iterationen und Wochen braucht das Team noch? (2 P.)

b) Die Messe, auf der FixIt die Software zeigen will, ist in 10 Wochen. Der Termin steht fest. Was schlagen Sie vor, und wer entscheidet mit? (2 P.)

---

## Teil D – Backend (36 Punkte)

### D1 Falsche Schicht? (8 P.)

Was ist an jeder Lösung problematisch? Wohin gehört die Aufgabe? (je 2 P.)

1. Die Vue-Komponente berechnet den Rabatt und schickt den Endpreis ans Backend. Das Backend speichert ihn ungeprüft.
2. `OrderRepository` hat eine Methode `saveAndNotifyCustomer(order)`, die speichert und eine SMS verschickt.
3. Die Entity `RepairOrder` hat eine Methode `writePdf(HttpServletResponse response)`.
4. `OrderController` ruft `OrderRepository` direkt auf. Begründung: „Der Service würde ja nur durchreichen.“

### D2 Vier Fehler mit Annotationen (6 P.)

Die Kundin soll einen Auftrag über `POST /api/orders` mit JSON anlegen können. Leere Gerätenamen sollen abgelehnt werden.

```java
 1  @Controller
 2  @RequestMapping("/api/orders")
 3  public class OrderController {
 4      private final OrderService orderService;
 5      public OrderController(OrderService orderService) { this.orderService = orderService; }
 6
 7      @GetMapping
 8      public OrderResponse create(@RequestBody OrderRequest request) {
 9          return orderService.create(request);
10      }
11  }
12
13  public record OrderRequest(@NotBlank String device, @NotBlank String problem) {}
14
15  public class OrderService { /* … */ }
```

Nennen Sie die **vier** Fehler mit Folge und Behebung. (je 1,5 P.)

### D3 Beziehungen und Datenbank (10 P.)

```java
@Entity
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class Person { @Id @GeneratedValue private Long id; private String name; }

@Entity public class Customer extends Person { private String email; }
@Entity public class Technician extends Person { private String skill; }

@Entity
public class RepairOrder {
    @Id @GeneratedValue private Long id;
    private String device;
    @ManyToOne private Customer customer;

    @OneToMany(mappedBy = "repairOrder", cascade = CascadeType.ALL)
    private List<OrderItem> items = new ArrayList<>();

    public void removeItem(OrderItem item) { items.remove(item); }
}

@Entity
public class OrderItem {
    @Id @GeneratedValue private Long id;
    private int posNumber;                    // 1, 2, 3 … innerhalb eines Auftrags
    @ManyToOne private RepairOrder repairOrder;
    @ManyToOne private Technician technician;
}
```

a) Welche Tabellen entstehen? Welche Fremdschlüssel haben die Tabellen von `RepairOrder` und `OrderItem`? (3 P.)

b) Eine Position wird mit `removeItem` entfernt und die Transaktion abgeschlossen. Was steht danach in der Datenbank? Was fehlt, wenn die Beziehung eine **Komposition** sein soll? (2 P.)

c) Jemand schlägt `posNumber` als Primärschlüssel vor. Beurteilen Sie das. (2 P.)

d) Ein Auftrag wird geladen, die Transaktion endet. Danach ruft jemand `getItems().size()` auf. Was passiert, und warum? (2 P.)

e) Nennen Sie einen Vorteil von `SINGLE_TABLE` gegenüber `JOINED`. (1 P.)

### D4 Code-Review (12 P.)

Der Service soll fertige Aufträge liefern und den Gesamtpreis berechnen.

```java
 1  @Service
 2  public class OrderService {
 3      private final OrderRepository orders;
 4      private String currentUser;
 5
 6      public OrderService(OrderRepository orders) { this.orders = orders; }
 7
 8      public List<RepairOrder> finishedOrders(HttpServletRequest http) {
 9          currentUser = http.getParameter("user");
10          List<RepairOrder> result = null;
11          for (RepairOrder order : orders.findAll()) {
12              if (order.getStatus() == "DONE") {
13                  if (result == null) result = new ArrayList<>();
14                  result.add(order);
15              }
16          }
17          System.out.println(currentUser + " hat fertige Aufträge abgefragt");
18          return result;
19      }
20
21      public double total(RepairOrder order) {
22          double sum = 0;
23          for (OrderItem item : order.getItems())
24              sum += item.getPart().getPrice() * item.getQuantity();
25          return sum;
26      }
27  }
```

a) Nennen Sie **vier** verschiedene Probleme. Geben Sie jeweils Zeile, Folge und Behebung an. (4 × 2 P.)

b) Verteilen Sie die Berechnung aus `total` nach dem **Experten-Muster**: Welche Klasse macht was? (2 P.)

c) Nennen Sie **zwei** Dinge, die am Service gut gelöst sind. (2 P.)

---

## Teil E – Entwurfsmuster (18 Punkte)

### E1 Muster erkennen (8 P.)

Nennen Sie zu jedem Ausschnitt das **Muster** und die **Kategorie** (Erzeugungs-, Struktur- oder Verhaltensmuster). (je 2 P.)

```java
// (1)
public class Assembly implements Part {
    private List<Part> parts = new ArrayList<>();
    public BigDecimal getPrice() {
        return parts.stream().map(Part::getPrice).reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}

// (2)
public abstract class Repair {
    public final void execute() { open(); fix(); close(); testDevice(); }
    protected abstract void fix();
    // open(), close() und testDevice() sind fertig implementiert
}

// (3)
public static Device create(String type) {
    return switch (type) {
        case "PHONE"  -> new Phone();
        case "LAPTOP" -> new Laptop();
        default       -> throw new IllegalArgumentException(type);
    };
}

// (4)
invoice.setDiscount(new StudentDiscount());     // oder new LoyaltyDiscount(), wählt die Kasse
BigDecimal total = invoice.total();             // ruft discount.apply(sum) auf
```

### E2 Auftragsstatus (5 P.)

Ein Auftrag ist erst `NEW`, dann `IN_REPAIR`, dann `DONE`. Stornieren ist kostenlos, kostet 30 € oder ist verboten, je nach Status. Heute steht in `cancel()`, `addItem()`, `printLabel()` und sechs weiteren Methoden jeweils ein `switch(status)`.

a) Welches Muster passt? Beschreiben Sie den Aufbau mit **drei** beteiligten Typen. (2 P.)

b) Eine Kollegin möchte stattdessen Unterklassen `NewOrder`, `OrderInRepair` und `DoneOrder` von `RepairOrder`. Was spricht dagegen? (1 P.)

c) Es kommt der Status „wartet auf Ersatzteil“ dazu. Vergleichen Sie den Änderungsaufwand mit `switch` und mit Ihrem Muster. Welches Prinzip steckt dahinter? (2 P.)

### E3 GRASP (3 P.)

a) Welche Klasse soll nach GRASP ein `OrderItem` erzeugen? Nennen Sie Muster und Begründung. (1,5 P.)

b) Der `FixItController` hat 45 Methoden: Aufträge, Lager, Rechnungen, Personal. Welches Entwurfsziel ist verletzt, und wie teilen Sie ihn auf? (1,5 P.)

### E4 Singleton reparieren (2 P.)

```java
public class LabelPrinter {
    private static LabelPrinter instance;
    public LabelPrinter() {}
    public static LabelPrinter getInstance() {
        return new LabelPrinter();
    }
}
```

Finden Sie die **zwei** Fehler und nennen Sie die Behebung. (je 1 P.)

---

## Teil F – Tests (10 Punkte)

### F1 Testfälle ableiten (5 P.)

`RepairOrder.finish()` hat diese Spezifikation:
- **Vorbedingung:** Der Auftrag hat mindestens eine Position und ist nicht abgeschlossen. Sonst wirft die Methode `IllegalStateException`.
- **Nachbedingungen:** Der Status ist `DONE`. Das Abschlussdatum ist gesetzt.

a) Beschreiben Sie den **Normalfall** als Given – When – Then in Worten. (2 P.)

b) Nennen Sie **zwei Sonderfälle**, die Sie zusätzlich testen. (2 P.)

c) Sie gehen testgetrieben vor. Der erste Test ist geschrieben, `finish()` ist noch leer. Welche Farbe hat der Test, und warum ist das gewollt? (1 P.)

### F2 Assertions verbessern (5 P.)

Was ist jeweils schwach oder falsch? Geben Sie eine bessere Zeile an.

a) Erwartet wird genau die Position `display`: `assertThat(order.getItems()).isNotNull();` (1 P.)

b) Der Status soll `DONE` sein: `assertEquals(order.getStatus(), Status.DONE);` (1 P.)

c) Ein zweites `finish()` soll scheitern: (1 P.)
```java
try { order.finish(); } catch (IllegalStateException e) { /* ok */ }
```

d) Ein Test für die Preisberechnung in `RepairOrder` startet mit `@SpringBootTest` die ganze Anwendung samt Datenbank. Beurteilen Sie das. (2 P.)

---

## Teil G – Frontend (14 Punkte)

### G1 Vue-Komponente beurteilen (8 P.)

Beim Öffnen der Seite sollen alle Aufträge erscheinen. Ein neuer Auftrag soll sofort in der Liste stehen. `GET /api/orders` liefert ein Array wie `[{"id": 1, "device": "Toaster"}]`.

```vue
 1  <script setup>
 2  import { ref } from 'vue'
 3  const orders = ref([])
 4  const device = ref('')
 5
 6  async function loadOrders() {
 7    const response = await fetch('/api/orders')
 8    orders = await response.json()
 9  }
10
11  async function createOrder() {
12    await fetch('/api/orders', {
13      method: 'POST',
14      body: { device: device.value }
15    })
16  }
17  </script>
18
19  <template>
20    <input v-model="device" />
21    <button @click="createOrder">Anlegen</button>
22    <ul>
23      <li v-for="order in orders" :key="order.id">{{ order.value.device }}</li>
24    </ul>
25  </template>
```

Nennen Sie **vier** Fehler mit Zeile, Folge und Behebung. (4 × 2 P.)

### G2 Fehler eingrenzen (4 P.)

Sie sehen in den Devtools diese Antworten. Nennen Sie jeweils eine wahrscheinliche Ursache. (je 1 P.)

1. `POST /api/orders` → **405**
2. `POST /api/orders` → **400**, gesendet wurde `{"geraet": "Toaster"}`
3. `GET /api/order` → **404**, andere Aufrufe funktionieren
4. `GET /api/orders/total?id=99` → **500**, einen Auftrag 99 gibt es nicht

### G3 Login-Status (2 P.)

FixIt hat **ein** Backend. Wer entlassen wird, soll sofort keinen Zugriff mehr haben. Session-Cookie oder JWT? Begründen Sie.

---

# Anhang: Zusatzaufgaben (ohne Punkte)

**Z1 – Fehlerbehebungsrate.** Während der Entwicklung wurden 45 Fehler gefunden, im Betrieb noch 5. Berechnen Sie die Rate. Was bedeutet der Wert 1?

**Z2 – Burndown.** Am Anfang der Iteration waren 60 SP offen, 8 SP kamen neu dazu, am Ende sind 50 SP offen. Wie viel hat das Team geschafft? Warum sieht das im Diagramm nach weniger aus?

**Z3 – Messbar machen.** Formulieren Sie „Die Software soll schnell und leicht zu lernen sein“ als zwei messbare nicht-funktionale Anforderungen.

**Z4 – Vertrag wählen.** FixIt weiß grob, was die Software können soll, möchte aber unterwegs dazulernen und das Kostenrisiko begrenzen. Welche Vertragsform passt, und was passiert in der Checkpoint-Phase?

**Z5 – MVC.** Zwei Ansichten zeigen denselben Auftrag. Eine ändert ihn, die andere soll sofort aktuell sein. Welches Muster steckt dahinter, und wer benachrichtigt wen?

**Z6 – Fassade, Fabrik oder Singleton?**
1. `CheckoutService.pay(order)` ruft intern Rechnung, Kasse, Lager und SMS-Dienst auf.
2. Spring erzeugt `OrderService` einmal und setzt dasselbe Objekt überall ein.
3. Eine Methode mit `@Bean` baut den `PasswordEncoder` und liefert ihn zurück.
