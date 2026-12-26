# Musterlösung zur Probeklausur Software Engineering

Gehört zu [`Probeklausur_SE.md`](Probeklausur_SE.md). Zum Nachlesen: [`Zusammenfassung_SE.md`](Zusammenfassung_SE.md) (Abschnitte in Klammern).

> Bei offenen Aufgaben zählt die **Begründung**. Andere Antworten sind richtig, wenn sie Fachbegriff, Folge und Behebung nennen. Das Verhalten des Codes in D2 bis F1 wurde mit Spring Boot 3.5 und Vue 3.5 ausprobiert.

---

## Teil A – Agiles Manifest (18 P.)

### A1 Fallstudie (12 P.) → (1)

Vier der folgenden Probleme, je 3 P.:

| Textstelle | Fachbegriff (1) | Wert / Prinzip (1) | Verbesserung (1) |
|---|---|---|---|
| 14 Monate Lastenheft | planungszentriertes, **sequenzielles Vorgehen**; viele Details sind vermutlich **Verschwendung** | W2, P1, P3 | mit „Rad ausleihen“ an einer Station starten, Details erst kurz vor der Umsetzung klären |
| „90 % fertig“, nichts läuft | Fortschritt an Dokumenten gemessen, kein **Inkrement**, keine **Definition of Done** | P7 (W2) | Fortschritt an lauffähigen, abgenommenen Stories messen |
| Stationen sehen die Software erst bei der Abnahme | **zu spätes Feedback** | W3, P4 | Personal der Stationen zum **Sprint Review** einladen, Product Owner benennen |
| Fragen nur per Formular | Prozess ersetzt Kommunikation, lange **Wartezeit** | W1, P6 (P4) | direkte Ansprechperson, kurze tägliche Abstimmung |
| E-Bikes abgelehnt | starrer Plan, **Change Request** | W4, P2 | Story ins Backlog, neu priorisieren, Umfang tauschen |
| Test erst am Ende | späte Fehlerentdeckung | P9 (P7) | automatisierte Tests in jeder Iteration, TDD |
| nur „ausleihen und zurückgeben“ | **Happy Path** | P9 | Sonderfälle testen: Rad defekt, Zahlung scheitert, zu spät zurück |
| Wochenendarbeit | kein **nachhaltiges Tempo** | P8 | Umfang an die Velocity anpassen |
| Retrospektive gestrichen | keine **Inspektion und Adaption** | P12 | Retrospektive als festen Termin beibehalten |

> **Typischer Punktverlust:** nur „schlechte Kommunikation“ schreiben. Es fehlt dann der Fachbegriff und der Bezug zum Manifest.

### A2 Aussagen (6 P.) → (1.1, 1.3)

1. **Falsch.** Funktionierende Software ist *wichtiger als* umfassende Dokumentation, Dokumentation bleibt aber nötig, z. B. um Software zu verstehen und zu warten.
2. **Falsch bzw. nicht zwingend.** Zyklen allein sind **iterativ**. Inkrementell ist es erst, wenn jeder Zyklus ein **nutzbares Teilprodukt** liefert.
3. **Richtig.** P2: Änderungen sind auch spät willkommen. Sie werden aber neu **priorisiert** und verdrängen anderes, sie kommen nicht einfach obendrauf.

---

## Teil B – Funktionale Anforderungen (16 P.)

### B1 Begriffe (4 P.) → (2.1, 2.2)

1. **SAF**: Verhalten des Systems aus Sicht der Akteurin.
2. **Akzeptanzkriterium**: prüfbar, verfeinert eine Story.
3. **Geschäftsprozess**: durch ein Ereignis ausgelöst, endet mit messbarem Ergebnis.
4. **GAF**: Aktivitätsfolge mit Teilergebnis, teils mit und teils ohne Software.

### B2 User Stories (8 P.) → (2.3)

1. **Ungeeignet:** technische Lösung, keine Anwenderrolle, kein fachlicher Nutzen. Besser: „Als Kundin möchte ich meine Ausleihen sehen, damit ich meine Kosten kenne.“ Die Tabelle ist eine Teilaufgabe.
2. **Ungeeignet:** drei Verneinungen, sagt wörtlich das Gegenteil des Gemeinten. Besser: „Als Station möchte ich nur fahrbereite Räder ausgeben können, damit niemand verunglückt.“
3. **Gut:** Rolle, Funktion und Nutzen, klein genug. „In der Nähe“ wird über Akzeptanzkriterien präzisiert.
4. **Ungeeignet:** nicht prüfbar, kein Nutzen, vermischt Wünsche an Gestaltung und Performance. Das sind **nicht-funktionale** Anforderungen und brauchen Messwerte: „Die Suche antwortet in 95 % der Fälle in unter 2 Sekunden.“

### B3 (4 P.) → (2.2, 2.4)

a) Zwei prüfbare Kriterien, je 1 P., z. B.:
- Es werden nur Räder angezeigt, die weder ausgeliehen noch als defekt gemeldet sind.
- Die Liste ist nach Entfernung sortiert, das nächste Rad steht oben.
- Gibt es kein freies Rad im Umkreis von 2 km, erscheint ein Hinweis.

b) Zwei Stories mit Schnittkriterium, je 1 P., z. B.:
- „Preis einer beendeten Ausleihe anzeigen“, bezahlt wird vorerst an der Station → **Was reicht zunächst?**
- „Normale Räder nach Stunden abrechnen“, E-Bike-Tarif später → **Geschäftsregeln**
- „Rechnung manuell freigeben“, automatischer Einzug später → **Qualitätseigenschaft** (Automatisierung)

---

## Teil C – Priorisierung (14 P.)

### C1 Reihenfolge (10 P.) → (3)

| Platz | Story | Begründung |
|---|---|---|
| 1 | **B** Zustimmung | **rechtlich zwingend**, geringe Kosten; ohne Zustimmung dürfen Standortdaten nicht genutzt werden |
| 2 | **A** Schloss | **höchstes technisches Risiko**. Früh mit einem **Durchstich** prüfen, denn ein Scheitern stellt das ganze Konzept infrage |
| 3 | **C** Rad ausleihen | **Kernnutzen**, setzt in der App-Variante das Schloss voraus (**Sachlogik**) |
| 4 | **E** Erinnerung | **viel Nutzen, geringe Kosten**, setzt Ausleihen voraus (Sachlogik) |
| 5 | **F** Statistik | Nutzen erst, wenn viele Ausleihen vorliegen (Sachlogik), hohe Kosten |
| 6 | **D** Profilbild | kaum Nutzen, „nice to have“ |

**Bewertung:** Reihenfolge 4 P. (B und A früh, C vor E und F, D hinten: je 1 P.), Begründungen 6 × 1 P. **C vor A** ist auch richtig, wenn die Begründung passt, z. B. Ausgabe zunächst durch das Personal.

### C2 (4 P.) → (3)

a) Das ist Priorisierung **nur nach Sachlogik** (1 P.). Die Reihenfolge der Nutzung sagt nichts über Risiko und Nutzen: Das riskante Schloss käme womöglich zu spät, Unwichtiges wie das Profil zu früh (1 P.).

b) **D**etailed appropriately: Nur die oberen Einträge sollen fein beschrieben sein, der Rest ist Verschwendung (1 P.). **E**mergent: Das Backlog soll sich durch Feedback verändern (1 P.).

---

## Teil D – Backend (44 P.)

### D1 Schichten (10 P.) → (4)

a) 1. Präsentation, Backend-Teil (Controller mit DTO) · 2. Fachkonzeptschicht · 3. Datenhaltung (Repository) · 4. Präsentation, Frontend-Teil

b) Je Übergang 1 P.:
1. Vue → Controller: **HTTP-Request** (POST) mit **JSON**. Spring findet die Methode über URL und `@PostMapping` und wandelt das JSON in ein **DTO**.
2. Controller → Service: Methodenaufruf mit DTO. Der Service wird per **Dependency Injection** eingesetzt.
3. Service → Repository: Aufruf über ein **Interface**, übergeben wird eine **Entity**.
4. Repository → Datenbank: **JPA/Hibernate** (ORM) erzeugt SQL, aus Objekten werden Zeilen.

c) **Dependency Inversion** (1 P.): Die Fachschicht hängt nicht an der Datenbanktechnik. PostgreSQL ist austauschbar, im Test genügt ein Ersatzobjekt (1 P.).

### D2 Annotationen (8 P.) → (5)

a) (1) `@RestController` · (2) `@GetMapping` · (3) `@RequestParam` · (4) `@PostMapping` · (5) `@Valid` · (6) `@RequestBody` · (7) `@Service` · (8) `@Id`

b)
- **(5) fehlt:** Die Regeln am DTO werden nicht geprüft, leere Kategorien kommen durch. Mit `@Valid` antwortet Spring mit **400**.
- **(6) fehlt:** Das JSON wird nicht gelesen, die Felder von `request` sind `null`. Zusammen mit `@Valid` schlägt dann jede Anfrage mit 400 fehl.
- **(7) fehlt:** Spring legt keine Bean an, `BikeController` bekommt seinen Service nicht. Die Anwendung **startet nicht**.
- **(8) fehlt:** Eine Entity ohne Primärschlüssel ist ungültig, die Anwendung **startet nicht**.

### D3 Beziehungen (12 P.) → (6)

a) Je 1 P.:
- `Customer`–`Rental`: Assoziation **1 : n**, **bidirektional**. Wegen der Kaskade auch als Komposition vertretbar.
- `Rental`–`Bike`: Assoziation **n : 1**, unidirektional, nur `Rental` kennt das Rad.
- `Bike`–`EBike`: **Vererbung**, ein E-Bike „ist ein“ Rad.

b) In der Tabelle **`Rental`**, der „many“-Seite (1 P.). `mappedBy` sagt: Die Beziehung ist schon beim **Attribut `customer`** in `Rental` abgebildet, dort wird der Fremdschlüssel verwaltet (1 P.).

c) Ohne `mappedBy` entsteht eine **zusätzliche Verknüpfungstabelle** (`customer_vouchers`), obwohl `Voucher` schon einen Fremdschlüssel hat (1 P.). Behebung: `@OneToMany(mappedBy = "customer")` (1 P.).

d) Die Ausleihe wird wegen `PERSIST` gespeichert, ihr Fremdschlüssel ist aber **`null`** (1 P.). Es fehlt die Gegenseite: `rental.setCustomer(this)`, besser eine Methode `createRental(bike)` nach dem **Erzeuger-Muster** (1 P.).

e) **Falsch** (1 P.): Wird eine Ausleihe gelöscht, löscht JPA auch das **Fahrrad**. Hat das Rad weitere Ausleihen, scheitert das Löschen am Fremdschlüssel. Kaskaden gehören nur an Teile, die zum Ganzen gehören. Hier ersatzlos streichen (1 P.).

f) `SINGLE_TABLE`: Bei normalen Rädern bleibt `batteryLevel` leer (1 P.).

### D4 Code-Review (14 P.) → (4.4, 7, 9.5)

a) Sechs der folgenden Probleme, je 1,5 P. (Stelle, Folge, Behebung je 0,5):

| Zeile | Problem und Folge | Behebung |
|---|---|---|
| 5, 9 | `EntityManager` im Controller: Fachschicht **übersprungen**, hohe Kopplung | `RentalService` und `RentalRepository` |
| 7 | **GET** ändert Daten. GET soll nur lesen, ein neu geladener Link löst die Aktion erneut aus | `@PostMapping` |
| 8 | PIN als `@RequestParam` steht in URL, Verlauf und **Logs** | `@RequestBody`-DTO, HTTPS |
| 8, 21 | gibt die **Entity** zurück: Die **PIN** steht in der Antwort, der Rückverweis `Customer` ↔ `Rental` führt beim JSON zur Endlosschleife | Response-DTO |
| 9–10 | Ausleihe nicht gefunden → `rental` ist `null` → `NullPointerException`, Status **500** | prüfen, 404 zurückgeben |
| 11 | PIN im **Klartext** gespeichert | Hash mit BCrypt, `matches(...)` |
| 12 | `null` ergibt **200 OK** mit leerem Body | 401 oder 403 mit `ResponseEntity` |
| 14–19 | **Fachlogik im Controller**, nicht wiederverwendbar, schwer testbar | siehe b) |
| 14 | `toHours()` rundet ab: 59 Minuten sind **kostenlos** | mit dem Fachbereich klären, z. B. angefangene Stunde zählt |
| 16–19 | unbekannte Kategorie → Preis bleibt **0**, ohne Fehlermeldung | `default` mit Ausnahme oder siehe c) |
| 20 | **`@Transactional` fehlt**: Der Preis wird **nicht gespeichert** | `@Transactional` an der Service-Methode |
| 20 | Ausleihe wird **nicht beendet**, `close()` fehlt | `rental.close()` aufrufen |
| 15 | `double` für Geld → Rundungsfehler | `BigDecimal` |

b) **`Rental`** (1 P.). **Experte:** Sie kennt Startzeit und Rad, also alle nötigen Informationen. Ergebnis: hohe Kohäsion, und die Regel ist ohne HTTP und Datenbank testbar (1 P.).

c) Jede neue Kategorie erzwingt eine Änderung am `switch`, ein vergessener Fall fällt nicht auf (1 P.). Ersatz: **Strategie** bzw. **Polymorphismus**, also ein Interface wie `Tariff` mit einer Klasse je Tarif (1 P.).

d) **Ja:** Der Controller greift durch `rental` hindurch auf das fremde Objekt `Bike` zu. Liegt die Berechnung in `Rental`, spricht jede Klasse nur mit ihren direkten Nachbarn (1 P.).

---

## Teil E – Tests (12 P.)

### E1 Ergänzen (6 P.) → (5.3, 8.2)

| | Lösung (AssertJ) | JUnit |
|---|---|---|
| (1) | `@BeforeEach` | |
| (2) | `@Test` | |
| (3) | `assertThat(result).containsExactly(open);` | `assertEquals(List.of(open), result);` |
| (4) | `assertThat(customer.getOpenRentals()).isEmpty();` | `assertTrue(customer.getOpenRentals().isEmpty());` |
| (5) | `assertThatThrownBy(() -> rental.close()).isInstanceOf(IllegalStateException.class);` | `assertThrows(IllegalStateException.class, () -> rental.close());` |

Bei (3) gibt `hasSize(1)` nur 1 P.: Es merkt nicht, wenn die **falsche** Ausleihe zurückkommt.

### E2 Beurteilen (6 P.) → (8.3)

a) Vier der folgenden Punkte, je 1 P.:
- **`test1`:** `assertThat(… == 1)` ohne `.isTrue()` prüft nichts und ist immer grün.
- **`test2`:** keine Assertion, nur eine Ausgabe.
- **`static customer`:** Die Tests teilen sich ein Objekt und sind **nicht unabhängig**. `test3` erwartet 2 und schlägt fehl, wenn er allein oder vor `test1` läuft.
- **Namen** sagen nichts über das erwartete Verhalten.
- **Kein Gegenbeispiel:** Es gibt keine beendete Ausleihe.
- **Sonderfall** „keine Ausleihe“ fehlt.

b) **Falsch** (1 P.). Es gibt nur offene Ausleihen. Eine Methode ohne Filter, die einfach alle liefert, wäre genauso grün. Nötig ist mindestens eine beendete Ausleihe wie in E1 (1 P.).

---

## Teil F – Frontend (16 P.)

### F1 Vue-Komponente (10 P.) → (10.3)

Fünf der folgenden Fehler, je 2 P.:

| Zeile | Fehler | Folge | Behebung |
|---|---|---|---|
| 5, 14 | `message` ist nicht reaktiv | Text ändert sich, die **Anzeige nicht** | `const message = ref('')`, dann `message.value = …` |
| 8 | `await` vor `fetch` fehlt | `response` ist ein Promise: „response.json is not a function“ | `await fetch(...)` |
| 8 | PIN in der URL | steht in Server-Logs. Außerdem erwartet das DTO sie im Body → **400** | `pin: pin.value` in den Body |
| 11 | Schlüssel `mail` statt `email` | `email` ist im DTO `null` → **400** | `{ email: email.value, … }` |
| 13 | `response.ok` nicht geprüft | `fetch` wirft bei 401 keinen Fehler, der Nutzer bekommt keine verständliche Meldung | `if (!response.ok) { … return }` |
| 21 | `type="text"` für die PIN | PIN ist auf dem Bildschirm lesbar | `type="password"` |

**Richtig ist:** `method: 'POST'`, `Content-Type`, `JSON.stringify`, `v-model` und `@submit.prevent`.

### F2 (6 P.) → (10.5, 11)

a) Anderer Port heißt andere **Origin**. Der **Browser** blockiert Anfragen an eine fremde Origin ohne Erlaubnis des Servers (**CORS**), curl kennt diese Regel nicht (1 P.). Lösungen, je 1 P.: **Vite-Proxy** für `/api` in der Entwicklung · **CORS-Konfiguration im Backend** für genau `http://localhost:5173`.

b) **Falsch** (1 P.). Frontend-Prüfung: schnelle Rückmeldung, bessere **UX** (1 P.). Backend-Prüfung (`@Valid`): **Sicherheit** und Datenqualität, denn das Frontend lässt sich mit curl oder Bruno umgehen (1 P.).

---

# Lösungen zu den Zusatzaufgaben

**Z1** Beide Methoden rufen sich gegenseitig auf: **Endlosrekursion**, `StackOverflowError`. Auf einer Seite die Gegenseite weglassen oder nur die ID ausgeben, so wie `Application.info()`. → (9.3)

**Z2** `REMOVE` wirkt nur, wenn der **Parent** gelöscht wird. Es fehlt **`orphanRemoval = true`**, das löscht Kinder ohne Parent. → (6.3)

**Z3** 1. **Strategie**, der Kunde wählt. 2. **Zustand**, der Wechsel geschieht intern. → (7.9)

**Z4** Eine Liste von `Bike`-**Objekten** an Stationen in der übergebenen Stadt. JPQL nutzt Klassen und Attribute. `:city` ist ein **benannter Parameter**, der bei der Ausführung gesetzt wird. → (5.2)

**Z5** 1. Die Länge wird am **Hash** geprüft, der ist immer lang genug. Die Regel gehört ans DTO. 2. Klartext wird mit dem Hash verglichen, der Login schlägt **immer** fehl. Richtig: Nutzer laden, `encoder.matches(eingabe, hash)`. → (11)

**Z6** **Ungünstig:** Ein Objekt kann seine Klasse nicht wechseln, der Kunde müsste gelöscht und neu angelegt werden. Besser ein Attribut wie `CustomerCategory` (Zustandsmuster). → (6.5)

**Z7** **Erfüllt:** P1 und P3 (häufige Auslieferung), W2. **Verletzt:** W3 (Vertrag statt Zusammenarbeit) und P4. Ohne Feedback bringt der schnelle Rhythmus wenig. → (1.4)
