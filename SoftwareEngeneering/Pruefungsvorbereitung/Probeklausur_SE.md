# Probeklausur Software Engineering

**Modul:** Software Engineering (Prof. Dr. Johannes Mauer)
**Bearbeitungszeit:** 120 Minuten · **Gesamtpunkte:** 120

> **Hinweise zum Üben**
> - Zugeschnitten auf die als relevant genannten Themen, siehe [Klausur-Fahrplan](Zusammenfassung_SE.md#klausur-fahrplan). Aufgabenform und Punkteverteilung sind eine **eigene Annahme**.
> - Du schreibst **keinen eigenen Code**. Du beurteilst Code, findest Fehler und ergänzt höchstens eine Annotation oder Assertion.
> - Antwortmuster: *Stelle → Problem (Fachbegriff) → Folge → Behebung.*
> - Als Richtwert gilt **1 Punkt ≈ 1 Minute**. Lösung: [`Probeklausur_SE_Loesung.md`](Probeklausur_SE_Loesung.md).

| Teil | Thema | Punkte | Zusammenfassung |
|---|---|---|---|
| A | Agiles Manifest | 18 | Abschnitt 1 |
| B | Funktionale Anforderungen | 16 | Abschnitt 2 |
| C | Priorisierung | 14 | Abschnitt 3 |
| D | Backend | 44 | Abschnitte 4–7, 9 |
| E | Tests | 12 | Abschnitt 8 |
| F | Frontend | 16 | Abschnitte 10–11 |

**Durchgehendes Beispiel:** Die Stadt Rheinau lässt einen **Fahrradverleih** entwickeln. Kundinnen und Kunden (`Customer`) leihen Fahrräder (`Bike`) aus, jede Ausleihe ist ein `Rental`. Backend: Spring Boot, Frontend: vue.js.

---

## Teil A – Agiles Manifest (18 Punkte)

### A1 Fallstudie (12 P.)

> Die Stadt Rheinau hat für den Fahrradverleih zuerst 14 Monate lang ein Lastenheft mit 380 Seiten schreiben lassen. Im monatlichen Bericht steht: „Projekt zu 90 % fertig“, gemeint sind die Dokumente. Lauffähig ist noch nichts.
>
> Die Mitarbeitenden der Verleihstationen sollen die Software erst bei der Abnahme sehen. Fragen aus dem Entwicklungsteam sind nur über ein Formular erlaubt, die Antwort dauert etwa zwei Wochen.
>
> Inzwischen möchte die Stadt auch E-Bikes verleihen. Die Projektleitung lehnt ab: „Das steht nicht im Plan. Dafür müssen Sie einen kostenpflichtigen Änderungsantrag stellen.“
>
> Getestet werden soll in den letzten drei Wochen vor dem Start, und zwar der Ablauf „ausleihen und zurückgeben“. Das Team arbeitet seit Monaten auch am Wochenende. Die Retrospektive wurde gestrichen, weil dafür keine Zeit sei.

Nennen Sie **vier verschiedene Probleme**. Geben Sie zu jedem an:
- das Problem mit einem passenden **Fachbegriff** (1 P.),
- den verletzten **Wert** oder das verletzte **Prinzip** des Agilen Manifests (1 P.),
- eine konkrete **Verbesserung** für dieses Projekt (1 P.).

### A2 Aussagen beurteilen (6 P.)

Richtig oder falsch? Begründen Sie in ein bis zwei Sätzen. (je 2 P.)

1. „Wer agil arbeitet, braucht keine Dokumentation mehr.“
2. „Unser Team arbeitet in Zwei-Wochen-Zyklen, also arbeiten wir inkrementell.“
3. „Änderungswünsche kurz vor dem nächsten Release sind laut Agilem Manifest willkommen.“

---

## Teil B – Funktionale Anforderungen (16 Punkte)

### B1 Begriffe (4 P.)

Ordnen Sie jeweils einen Begriff zu: **Geschäftsprozess**, **Geschäftsanwendungsfall (GAF)**, **Systemanwendungsfall (SAF)**, **Akzeptanzkriterium**. (je 1 P.)

1. „Fahrrad reservieren“: Eine Kundin wählt in der App ein Rad und bestätigt.
2. „Ein Rad mit gemeldetem Defekt kann nicht reserviert werden.“
3. „Fahrrad verleihen“: von der Nachfrage der Kundin über Übergabe und Rückgabe bis zur bezahlten Rechnung.
4. „Rad an der Station übergeben“: Ausweis prüfen, Rad auswählen, Übergabe dokumentieren. Teils mit, teils ohne Software.

### B2 User Stories beurteilen (8 P.)

Beurteilen Sie jede Story in ein bis zwei Sätzen. Verbessern Sie sie, wenn nötig. (je 2 P.)

1. „Als Entwickler möchte ich eine Tabelle `rental` mit Fremdschlüssel auf `customer` anlegen.“
2. „Es soll verhindert werden, dass kein Rad ausgegeben wird, das nicht fahrbereit ist.“
3. „Als Kundin möchte ich freie Räder in meiner Nähe sehen, damit ich nicht umsonst zur Station laufe.“
4. „Als Kunde möchte ich eine schöne und schnelle App.“

### B3 Akzeptanzkriterien und Zuschnitt (4 P.)

a) Formulieren Sie **zwei** prüfbare Akzeptanzkriterien zu Story 3 aus B2. (2 P.)

b) Die Story „Als Verleih möchte ich Ausleihen abrechnen, damit ich mein Geld bekomme“ ist zu groß. Schlagen Sie **zwei** kleinere Stories vor und nennen Sie jeweils, wonach Sie geschnitten haben. (2 P.)

---

## Teil C – Priorisierung (14 Punkte)

### C1 Reihenfolge festlegen (10 P.)

| | User Story | Aufwand |
|---|---|---|
| **A** | Als Kundin möchte ich das Rad per App über das elektronische Schloss öffnen, damit ich kein Personal brauche. *(Das Team hat mit dem Schloss noch nie gearbeitet.)* | 13 SP |
| **B** | Als Kundin möchte ich der Verarbeitung meiner Standortdaten zustimmen, damit die Datenschutzregeln eingehalten werden. | 3 SP |
| **C** | Als Kundin möchte ich ein freies Rad ausleihen, damit ich losfahren kann. | 8 SP |
| **D** | Als Kunde möchte ich mein Profilbild ändern, damit die App persönlicher wirkt. | 3 SP |
| **E** | Als Kunde möchte ich eine Erinnerung vor Ablauf der Leihzeit bekommen, damit ich keine Zusatzkosten habe. | 2 SP |
| **F** | Als Verleih möchte ich eine Statistik über alle Stationen, damit ich Räder besser verteilen kann. | 8 SP |

Legen Sie eine Reihenfolge fest (4 P.) und begründen Sie jede Position mit mindestens einem der Kriterien **Risiko, Kosten, Nutzen, Sachlogik** (6 P.).

### C2 Vorgehen beurteilen (4 P.)

a) Eine Kollegin schlägt vor: „Wir setzen die Stories einfach in der Reihenfolge um, in der die Kundin die App benutzt.“ Beurteilen Sie das. (2 P.)

b) Ein Product Backlog enthält 200 Einträge. Alle sind bis ins Detail beschrieben, seit einem halben Jahr hat sich nichts geändert. Welche **zwei** Eigenschaften von **DEEP** sind verletzt? Begründen Sie. (2 P.)

---

## Teil D – Backend (44 Punkte)

### D1 Schichten und ihre Verbindung (10 P.)

a) In welche Schicht gehört die Aufgabe? (4 × 1 P.)
1. prüfen, ob das JSON eine gültige E-Mail-Adresse enthält, und die Anfrage weiterreichen
2. den Preis einer Ausleihe berechnen
3. alle offenen Ausleihen aus der Datenbank laden
4. den Knopf „Ausleihen“ sperren, solange kein Rad ausgewählt ist

b) Eine Kundin klickt auf „Ausleihen“. Beschreiben Sie den Weg vom Klick bis zur Datenbank. Nennen Sie zu jedem der vier Übergänge, **wie** die Schichten verbunden sind oder **was** übergeben wird. (4 P.)

Vue-Komponente → Controller → Service → Repository → Datenbank

c) `RentalService` verwendet das Interface `RentalRepository`, nicht direkt die Klasse für PostgreSQL. Wie heißt dieses Prinzip, und welchen Vorteil hat es? (2 P.)

### D2 Annotationen (8 P.)

```java
__(1)__
@RequestMapping("/api/bikes")
public class BikeController {
    private final BikeService bikeService;
    public BikeController(BikeService bikeService) { this.bikeService = bikeService; }

    __(2)__                                      // GET /api/bikes?city=Bonn
    public List<BikeResponse> findByCity(__(3)__ String city) {
        return bikeService.findByCity(city);
    }

    __(4)__                                      // POST /api/bikes mit JSON
    public ResponseEntity<BikeResponse> create(__(5)__ __(6)__ BikeRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(bikeService.create(request));
    }
}

public record BikeRequest(@NotBlank String category, @NotBlank String city) {}

__(7)__
public class BikeService { /* … */ }

@Entity
public class Bike {
    __(8)__
    @GeneratedValue
    private Long id;
    // …
}
```

a) Ergänzen Sie die acht Annotationen. (5) löst die Prüfung der Regeln am DTO aus, (6) wandelt das JSON um. (8 × 0,5 P.)

b) Was passiert, wenn die Annotation fehlt? Beantworten Sie das für **(5)**, **(6)**, **(7)** und **(8)**. (4 × 1 P.)

### D3 Objekt- und Klassenbeziehungen (12 P.)

```java
@Entity
public class Customer {
    @Id @GeneratedValue private Long id;
    private String name;

    @OneToMany(mappedBy = "customer", cascade = {CascadeType.PERSIST, CascadeType.REMOVE})
    private List<Rental> rentals = new ArrayList<>();

    @OneToMany
    private List<Voucher> vouchers = new ArrayList<>();

    public void addRental(Rental rental) { rentals.add(rental); }
}

@Entity
public class Rental {
    @Id @GeneratedValue private Long id;
    @ManyToOne private Customer customer;
    @ManyToOne(cascade = CascadeType.ALL) private Bike bike;
}

@Entity
public class Voucher {                 // Gutschein
    @Id @GeneratedValue private Long id;
    @ManyToOne private Customer customer;
}

@Entity
public class EBike extends Bike { private int batteryLevel; }
```

a) Nennen Sie Art und Kardinalität der Beziehungen `Customer`–`Rental`, `Rental`–`Bike` und `Bike`–`EBike`. Welche ist bidirektional? (3 P.)

b) In welcher Tabelle steht der Fremdschlüssel der Beziehung `Customer`–`Rental`? Was bedeutet `mappedBy = "customer"`? (2 P.)

c) Bei `vouchers` fehlt etwas. Was legt JPA deshalb in der Datenbank an, und wie beheben Sie es? (2 P.)

d) `addRental` wird mit einer Ausleihe aufgerufen, deren `customer` noch `null` ist. Danach wird der Kunde gespeichert. Was steht in der Datenbank, und was fehlt in der Methode? (2 P.)

e) Beurteilen Sie `cascade = CascadeType.ALL` am Attribut `bike`. (2 P.)

f) An `Bike` steht keine `@Inheritance`-Angabe. Welche Strategie gilt, und welchen Nachteil hat sie? (1 P.)

### D4 Code-Review (14 P.)

Der Endpunkt soll eine Ausleihe beenden und den Preis speichern.

```java
 1  @RestController
 2  @RequestMapping("/api/rentals")
 3  public class RentalController {
 4      @PersistenceContext
 5      private EntityManager em;
 6
 7      @GetMapping("/close")
 8      public Customer closeRental(@RequestParam Long rentalId, @RequestParam String pin) {
 9          Rental rental = em.find(Rental.class, rentalId);
10          Customer customer = rental.getCustomer();
11          if (!customer.getPin().equals(pin)) {
12              return null;
13          }
14          long hours = Duration.between(rental.getStart(), LocalDateTime.now()).toHours();
15          double price = 0;
16          switch (rental.getBike().getCategory()) {
17              case "CITY":  price = hours * 2.0; break;
18              case "EBIKE": price = hours * 4.5; break;
19          }
20          rental.setPrice(price);
21          return customer;
22      }
23  }
```

a) Nennen Sie **sechs** verschiedene Probleme. Geben Sie jeweils Zeile, Folge und Behebung an. (6 × 1,5 P.)

b) Welche Klasse sollte den Preis berechnen? Begründen Sie mit einem GRASP-Muster. (2 P.)

c) Es sollen laufend neue Fahrradkategorien mit eigenen Tarifen dazukommen. Welches Problem hat der `switch`, und durch welches Muster ersetzen Sie ihn? (2 P.)

d) Verletzt der Ausdruck in Zeile 16 die Regel von Demeter? Begründen Sie. (1 P.)

---

## Teil E – Tests (12 Punkte)

`Customer` hat inzwischen die Methoden `createRental(bike)` (setzt beide Seiten der Beziehung) und `getOpenRentals()` (liefert nur nicht beendete Ausleihen).

### E1 Annotationen und Assertions ergänzen (6 P.)

```java
class CustomerTest {
    private Customer customer;

    __(1)__                                      // vor jedem Test ein neues Objekt
    void setUp() { customer = new Customer("Mia"); }

    __(2)__
    void openRentals_returnsOnlyOpenOnes() {
        Rental open = customer.createRental(new Bike("CITY"));
        Rental closed = customer.createRental(new Bike("CITY"));
        closed.close();

        List<Rental> result = customer.getOpenRentals();

        __(3)__                                  // genau die offene Ausleihe
    }

    @Test
    void noRentals_returnsEmptyList() {
        __(4)__                                  // keine Ausleihen → leere Liste
    }

    @Test
    void closeTwice_throwsException() {
        Rental rental = customer.createRental(new Bike("CITY"));
        rental.close();
        __(5)__                                  // zweites close() wirft IllegalStateException
    }
}
```

Ergänzen Sie (1) bis (5). AssertJ oder JUnit ist egal. ((1), (2), (4) je 1 P., (3), (5) je 1,5 P.)

### E2 Tests beurteilen (6 P.)

```java
class RentalTest {
    static Customer customer = new Customer("Mia");

    @Test void test1() {
        customer.createRental(new Bike("CITY"));
        assertThat(customer.getOpenRentals().size() == 1);
    }
    @Test void test2() {
        System.out.println(customer.getOpenRentals());
    }
    @Test void test3() {
        customer.createRental(new Bike("CITY"));
        assertThat(customer.getOpenRentals()).hasSize(2);
    }
}
```

a) Nennen Sie **vier** Schwächen dieser Testklasse. (4 P.)

b) Ein Kollege sagt: „Alle drei Tests sind grün, also filtert `getOpenRentals()` richtig.“ Beurteilen Sie die Aussage. (2 P.)

---

## Teil F – Frontend (16 Punkte)

### F1 Vue-Komponente beurteilen (10 P.)

Das Backend erwartet `POST /api/login` mit diesem DTO und antwortet mit `{"name": "Mia"}` oder dem Status 401:

```java
public record LoginRequest(@NotBlank @Email String email, @NotBlank String pin) {}
```

```vue
 1  <script setup>
 2  import { ref } from 'vue'
 3  const email = ref('')
 4  const pin = ref('')
 5  let message = ''
 6
 7  async function login() {
 8    const response = fetch('/api/login?pin=' + pin.value, {
 9      method: 'POST',
10      headers: { 'Content-Type': 'application/json' },
11      body: JSON.stringify({ mail: email.value })
12    })
13    const user = await response.json()
14    message = 'Hallo ' + user.name
15  }
16  </script>
17
18  <template>
19    <form @submit.prevent="login">
20      <input v-model="email" type="email" />
21      <input v-model="pin" type="text" />
22      <button>Login</button>
23    </form>
24    <p>{{ message }}</p>
25  </template>
```

Nennen Sie **fünf** Fehler oder Schwächen. Geben Sie jeweils Zeile, Folge und Behebung an. (5 × 2 P.)

### F2 Verständnisfragen (6 P.)

a) Das Frontend läuft auf `http://localhost:5173`, das Backend auf `http://localhost:8080`. Mit curl funktioniert der Login, im Browser nicht. Erklären Sie die Ursache und nennen Sie **zwei** Lösungen. (3 P.)

b) „Die E-Mail wird schon im Frontend mit vee-validate geprüft, im Backend können wir uns das sparen.“ Beurteilen Sie die Aussage und erklären Sie, wozu beide Prüfungen dienen. (3 P.)

---

# Anhang: Zusatzaufgaben (ohne Punkte)

**Z1 – `toString()` in SemA.** `Application.toString()` gibt die Liste `applicationItems` aus, `ApplicationItem.toString()` gibt `application` aus. Was passiert bei einer Bewerbung mit einer Position, und wie behebt man es?

**Z2 – Papierkorb-Symbol.** Eine Position wird mit `applicationItems.remove(item)` aus der Liste entfernt. Die Beziehung hat `cascade = {PERSIST, REMOVE}`. Nach dem Speichern ist die Position noch in der Datenbank. Warum, und welche Einstellung fehlt?

**Z3 – Muster erkennen.** Strategie oder Zustand?
1. Der Kunde wählt beim Bezahlen zwischen PayPal, Kreditkarte und Rechnung.
2. Eine Ausleihe reagiert auf `extend()` verschieden, je nachdem ob sie reserviert, aktiv oder beendet ist. Der Wechsel geschieht von selbst.

**Z4 – JPQL lesen.** Was liefert die Abfrage, und was bedeutet `:city`?
`SELECT b FROM Bike b WHERE b.station.city = :city`

**Z5 – Passwörter.** Ein Setter hasht das Passwort und prüft danach mit `@Size(min = 8)` die Länge. Beim Login vergleicht die Abfrage `u.password = :password` mit der Eingabe. Finden Sie beide Fehler.

**Z6 – Vererbung oder Attribut?** Ein Kollege modelliert `StandardCustomer` und `PremiumCustomer` als Unterklassen von `Customer`. Kunden können jederzeit zu Premium wechseln. Beurteilen Sie das.

**Z7 – Manifest anwenden.** Ein Team liefert jede Woche eine neue Version. Der Auftraggeber schaut sie sich nie an und verweist auf den Vertrag. Welche Werte und Prinzipien sind erfüllt, welche verletzt?
