# Zusammenfassung Software Engineering

**Modul:** Software Engineering (Prof. Dr. Johannes Mauer)
**Grundlage:** Foliensatz `00_FolienSoftwareEngineering` (nach Rau/Schuster 2021 *Agile objektorientierte Software-Entwicklung* und Brandt-Pook/Kollmeier 2020), die Handouts im Ordner und die [Code-Beispiele](../Code-Beispiele/) aus dem Projekt SemA (Auslandssemester). „F. 230“ heißt Folie 230.
**Prüfung:** Klausur 120 Minuten, 120 Punkte.

> **Schwerpunkt:** Das Dokument ist auf die Themen zugeschnitten, die für die Klausur als relevant gelten: Agiles Manifest, funktionale Anforderungen, Priorisierung, Backend, Frontend. Es ist eine **Einschätzung, keine offizielle Themenliste**. Der übrige Stoff steht verkürzt in [Teil D](#teil-d-restlicher-stoff-in-kurzform).
>
> **Art der Aufgaben:** eher **kein Code schreiben**, sondern Code **beurteilen**, Fehler finden, höchstens eine Annotation oder Assertion ergänzen. Zum Üben: [`Probeklausur_SE.md`](Probeklausur_SE.md) mit [Musterlösung](Probeklausur_SE_Loesung.md).
>
> *(ergänzt)* = steht nicht auf den Folien. **Folienfehler** sind gekennzeichnet. Das beschriebene Verhalten der Code-Beispiele wurde mit Spring Boot 3.5 und Vue 3.5 ausprobiert.

---

## Klausur-Fahrplan

| Thema | Abschnitt | Was du können musst |
|---|---|---|
| **Agiles Manifest** | [1](#1-agiles-manifest) | Fallstudie lesen, Probleme mit **Fachbegriff** und verletztem Wert/Prinzip benennen, Verbesserung vorschlagen |
| **Funktionale Anforderungen** | [2](#2-funktionale-anforderungen) | Geschäftsprozess → GAF → SAF, Stories beurteilen, verbessern, schneiden |
| **Priorisierung** | [3](#3-user-stories-priorisieren) | Reihenfolge mit Risiko, Kosten, Nutzen, Sachlogik begründen |
| **Schichtenmodell** | [4](#4-schichtenmodell-und-architektur) | Aufgabe jeder Schicht, **Verbindung zwischen den Schichten**, Verstöße erkennen |
| **Annotationen** | [5](#5-annotationen) | Bedeutung, passende ergänzen, was passiert **ohne** sie |
| **Objekt- und Klassenbeziehungen** | [6](#6-objekt--und-klassenbeziehungen) | Code ↔ UML ↔ Tabellen, `mappedBy`, `cascade`, `orphanRemoval`, Vererbung |
| **Entwurf beurteilen** | [7](#7-verantwortung-im-code-grasp-und-demeter) | Kohäsion, Kopplung, Experte, Regel von Demeter |
| **Tests** | [8](#8-tests-und-assertions) | Given–When–Then, passende Assertion, Schwächen eines Tests |
| **Code-Review** | [9](#9-code-beurteilen-beispiele-aus-sema) | kommentierte Beispiele aus SemA |
| **Frontend** | [10](#10-frontend-mit-vuejs), [11](#11-login-und-sicherheit) | Vue-Code lesen, Weg eines Requests, Validierung, CORS, Login |

**Antwortmuster für Code-Fragen:** *Stelle → Problem (Fachbegriff) → Folge → Behebung.*
Beispiel: „Zeile 27, Passwort als `@RequestParam` → Zugangsdaten stehen in der URL → landen in Browser-Verlauf und Server-Logs → `@PostMapping` mit `@RequestBody`-DTO.“

---

# Teil A: Agil und Anforderungen

## 1. Agiles Manifest

### 1.1 Die 4 Werte

Das Linke ist **wichtiger als** das Rechte. Es sind Prioritäten, keine Verbote.

| | Wert | Verletzt, wenn … |
|---|---|---|
| **W1** | **Individuen und Interaktionen** mehr als Prozesse und Werkzeuge | Absprachen nur über Tickets und Formulare laufen |
| **W2** | **Funktionierende Software** mehr als umfassende Dokumentation | monatelang nur Dokumente entstehen |
| **W3** | **Zusammenarbeit mit dem Kunden** mehr als Vertragsverhandlung | der Kunde nur am Anfang und bei der Abnahme gefragt wird |
| **W4** | **Reagieren auf Veränderung** mehr als das Befolgen eines Plans | Änderungen mit „steht nicht im Plan“ abgelehnt werden |

> **Agil heißt diszipliniert, nicht regellos.** Prozesse, Doku, Verträge und Pläne bleiben nötig, nur nicht als Selbstzweck. Anmerkung der Folie zu W2: Doku ist auch wichtig, um Software zu verstehen (F. 40).

### 1.2 Die 12 Prinzipien

| | Prinzip | Typischer Verstoß | Passender Termin / Begriff |
|---|---|---|---|
| P1 | **frühe, kontinuierliche Auslieferung** wertvoller Software | erste Version nach Jahren | **Continuous Delivery**, Inkrement |
| P2 | **Änderungen willkommen**, auch spät | Änderungsstopp | Refinement, Planning, Review |
| P3 | **häufig liefern** (Wochen bis Monate) | ein großer Release am Ende | Sprint/Iteration, Continuous Delivery |
| P4 | Fachleute und Entwickler **täglich** zusammen | Fachbereich nicht erreichbar | Daily, Product Owner |
| P5 | **motivierte Individuen**, Vertrauen | Mikromanagement | Selbstorganisation |
| P6 | **persönliches Gespräch** | Abstimmung nur per Dokument | Daily |
| P7 | **funktionierende Software** misst den Fortschritt | „80 % des Konzepts fertig“ | Sprint Review, DoD |
| P8 | **nachhaltiges Tempo** | Dauer-Überstunden | realistische Velocity |
| P9 | **technische Exzellenz**, gutes Design | „aufräumen können wir später“ | Refactoring, TDD |
| P10 | **Einfachheit**, Unnötiges weglassen | Funktionen auf Vorrat | Backlog priorisieren |
| P11 | beste Entwürfe aus **selbstorganisierten Teams** | Architektur wird vorgesetzt | Architekturverantwortlicher **im** Team |
| P12 | regelmäßig **reflektieren und anpassen** | gleiche Fehler immer wieder | **Retrospektive** |

### 1.3 Fachbegriffe für Fallstudien

| Im Text steht sinngemäß … | Fachbegriff | Gegenmittel |
|---|---|---|
| Alles wird vorab vollständig spezifiziert | planungszentriertes, **sequenzielles Vorgehen** (Wasserfall); *Big Design Up Front (ergänzt)* | iterativ-inkrementell, Details **just in time** |
| Detaillierte Anforderungen, die später niemand braucht | **Verschwendung (waste)** (F. 37) | nur für den nächsten Schritt entscheiden |
| Jahrelang „Labor“, Test erst im Pilotbetrieb | **zu spätes Feedback** | Inkremente, Sprint Review |
| Getestet wird nur, wenn alles klappt | **Happy Path** (F. 7) | Sonderfälle testen, TDD |
| „Fertig, muss nur noch testen“ | fehlende **Definition of Done** | DoD mit grünen Tests |
| Jede Änderung kostet Antrag und Aufpreis | **Change Request** | Backlog neu priorisieren |
| Ständig kommt etwas hinzu, nichts fällt weg | *Scope Creep (ergänzt)* | priorisieren, Umfang tauschen |
| Saubere Architektur wird aufgeschoben | **technische Schulden** *(ergänzt)*, „Housekeeping wegpriorisiert“ (F. 6) | Refactoring einplanen |
| Alle Funktionen auf einmal an einem Tag | **Big Bang** | Step-by-Step, häufige Releases |
| Zyklen ja, aber nie etwas Nutzbares | **iterativ, aber nicht inkrementell** | auslieferbares Inkrement je Iteration |

**Iterativ** = in Zyklen verbessern. **Inkrementell** = jeder Schritt liefert ein nutzbares Teilprodukt. Scrum macht beides.

### 1.4 Übungsfälle

Erst selbst lösen: *Problem, Fachbegriff, Wert/Prinzip, Verbesserung.* *(eigene Fälle)*

1. **Behörden-App.** Zwei Jahre lang entsteht ein Lastenheft. Der erste Praxistest zeigt, dass die Abläufe sich inzwischen geändert haben.
2. **Shop-Relaunch.** Das Team liefert alle zwei Wochen eine Demo. Der Auftraggeber kommt nie, „weil ja alles im Vertrag steht“.
3. **Startup.** Neue Funktionen gehen täglich live. Automatische Tests gibt es nicht, jede dritte Änderung macht etwas anderes kaputt, das Team arbeitet jedes Wochenende.

<details><summary><b>Lösungen</b></summary>

1. Sequenzielles Vorgehen mit zu spätem Feedback. Verletzt **W2, W4, P1, P3, P7**. Besser: Kernfunktion nach wenigen Wochen als Inkrement ausliefern, Anforderungen laufend anpassen.
2. Rhythmus stimmt (P3), aber es fehlt die Zusammenarbeit: **W3, P4**. Der Vertrag ersetzt das Feedback nicht. Besser: Product Owner beim Auftraggeber benennen, Review als Pflichttermin, agiler Festpreis statt starrem Werk.
3. P1 und P3 sind erfüllt. Verletzt sind **P9** (keine Tests, technische Schulden) und **P8** (kein nachhaltiges Tempo). Fachbegriffe: fehlende **Regressionstests**, fehlende DoD. Besser: TDD, Tests in der Pipeline, Retrospektive (P12).

</details>

**Aussage zum Beurteilen:** „Laut Agilem Manifest braucht man keine Dokumentation und keinen Vertrag mehr.“ → **Falsch**, siehe 1.1. Beispiel: Auch ein agiles Projekt hat einen Release-Plan und einen agilen Festpreisvertrag.

---

## 2. Funktionale Anforderungen

### 2.1 Vom Geschäftsprozess zum Use Case

| Begriff | Bedeutung | Beispiel SemA |
|---|---|---|
| **Geschäftsprozess** | sachliche und zeitliche Abfolge von GAF, durch ein Ereignis ausgelöst, endet mit messbarem Ergebnis. Darstellung: Aktivitätsdiagramm | Auslandssemester abwickeln |
| **GAF** (Geschäftsanwendungsfall) | Aktivitätsfolge mit verwertbarem **Teilergebnis**. **Brücke zwischen Betriebsablauf und Software**: Was ist formalisierbar, also programmierbar? | Für Auslandssemester bewerben |
| **SAF** (Systemanwendungsfall = Use Case) | gewünschtes Systemverhalten aus Sicht eines **Akteurs**, Name „**Substantiv + Verb**“, messbarer Nutzen, basiert auf einer Aktion des Aktivitätsdiagramms | Bewerbungsposition anlegen |

### 2.2 User Story

- **Schablone:** „**Als** <Rolle> **möchte ich** <Funktion>, **um/damit** <Nutzen>.“
- Die Story ist ein **Platzhalter für Gespräche**, klein, in einer Iteration umsetzbar. Der **Use Case** ist umfangreicher und zeigt den Zusammenhang. Nachteil der Story: Der betriebliche Zusammenhang kann verloren gehen (F. 86).
- **Akzeptanzkriterien** sind aus Anwendersicht prüfbar, verfeinern die Story und **bestimmen die Tests** (F. 91). Beispiel: „Ein Auftrag ohne Ziel kann nicht gespeichert werden.“
- **Abgrenzung:** Akzeptanzkriterien gelten für **eine** Story, die **Definition of Done** für **alle**.

### 2.3 Stories beurteilen

**Checkliste:** Echte Anwenderrolle? Fachliche Funktion statt Technik? Nutzen genannt? Klein genug? Prüfbar? Eindeutig formuliert, Begriffe aus dem Glossar?

| Story | Urteil | Besser |
|---|---|---|
| „Als Entwickler möchte ich eine Tabelle `transport` in MySQL anlegen.“ | Lösung statt Anforderung, keine Anwenderrolle, kein Nutzen | fachlich formulieren; die Tabelle ist eine Teilaufgabe. Echte Technik → begründete **Technical Story** |
| „Es soll vermieden werden, dass keine Abrechnung erstellt wird, die nicht vom Drittsystem verarbeitet werden kann.“ (F. 90) | drei Verneinungen, sagt das **Gegenteil** des Gemeinten | „Man kann nur Abrechnungen erstellen, die das Drittsystem verarbeiten kann.“ |
| „Als Nutzer kann ich ‚OK‘ drücken, um den Dialog zu schließen.“ (F. 92) | Bedienelement statt Ziel *(eigene Bewertung)* | gehört in den Dialogentwurf |
| „Als Mitarbeiter möchte ich Arbeitszeit und Pausen erfassen, damit ich sie nachweisen kann.“ (F. 92, gekürzt) | gut: Rolle, Funktion, Nutzen *(eigene Bewertung)* | bei Bedarf in Kommt-Zeit, Geht-Zeit, Pause schneiden |

### 2.4 Große Stories schneiden

1. **Qualitätseigenschaften:** Wird alles sofort gebraucht? Erst manuelle Anerkennung, später automatische Prüfung.
2. **Geschäftsregeln/Zustände:** eine Story je Zustand, z. B. Notenumrechnung **je Land**.
3. **Was reicht?** Einfachste Lösung zuerst: Browser-Druck → PDF → beliebiger Export.

### 2.5 System-Operation: Brücke zum Test

Eine **System-Operation** wird mit **Vor- und Nachbedingungen** beschrieben. Nachbedingungen sagen deklarativ, was danach gilt: Objekte erzeugt/gelöscht, Attribute geändert, Beziehungen auf-/abgebaut. **Sie definieren, was der Unit-Test prüft** (F. 169).

| `anlegenLearningAgreement` (F. 170) | |
|---|---|
| Vorbedingung | Für den Studenten gibt es eine freigegebene Bewerbungsposition. |
| Nachbedingungen | Neues Learning-Agreement mit aktuellem Datum angelegt · mit dem Studenten verbunden · mit der Bewerbungsposition verbunden |

**Glossar:** legt Begriff, Bedeutung und **englischen Namen** fest. Der englische Name wird zum Klassennamen (`Application`, `HostUniversity`). Schlimmster Fall: ein Begriff mit zwei Bedeutungen. Im SemA-Code gibt es das Umgekehrte: „admitted“ und „approved“ meinen dasselbe (F. 227).

---

## 3. User Stories priorisieren

| Kriterium | Frage | Beispiel |
|---|---|---|
| **Risiko** („schlechter, teurer, später“) | technisch, organisatorisch, prozessorientiert: Was kann das Projekt kippen? | unerprobte Schnittstelle |
| **Kosten** | Wie viel Aufwand? | Story Points × Teamkosten |
| **Nutzen** | Spart Geld, bringt Umsatz, macht schneller oder zufriedener? | weniger Rückfragen |
| **Sachlogik** | Was setzt was voraus? | Login vor Bewerbung |

**Sachlogik allein reicht nicht:** Die Prozessreihenfolge entspricht nicht unbedingt dem Nutzen, dem Risiko oder einer schnellen Nutzenrealisierung (F. 150).

**Leitlinien (F. 151):** wirkt direkt auf Anwender · **rechtlich zwingend** · „Wo drückt der Schuh?“ · noch keine digitale Lösung · dauert heute am längsten · überlastete Bereiche.

**Übliche Reihenfolge:** 1. rechtliche Pflicht und technische Basis, **hohe Risiken früh** (technischer Durchstich) → 2. Kernnutzen → 3. viel Nutzen für wenig Aufwand → 4. „nice to have“.

**Beispiel Terminbuchung für Arztpraxen:**

| Platz | Story | Begründung |
|---|---|---|
| 1 | Einwilligung nach DSGVO | rechtlich zwingend, sonst keine Verarbeitung von Gesundheitsdaten |
| 2 | Anbindung an die Praxissoftware | hohes technisches Risiko. Scheitert sie, ändert sich das ganze Projekt |
| 3 | Patient bucht freien Termin | Kernnutzen, braucht 2 (Sachlogik) |
| 4 | Erinnerungs-SMS | viel Nutzen, wenig Kosten |
| 5 | Dark Mode | entbehrlich |

**Bewertet wird die Begründung, nicht die exakte Reihenfolge.** Nenne pro Story mindestens ein Kriterium beim Namen.

**DEEP**, ein guter Backlog ist: **D**etailed appropriately (oben fein, unten grob) · **E**mergent (verändert sich) · **E**stimated (geschätzt) · **P**rioritized (Wertvollstes oben).

---

# Teil B: Backend

## 4. Schichtenmodell und Architektur

### 4.1 Die Schichten

| Schicht | Aufgabe | Gehört **nicht** hinein | Im Code |
|---|---|---|---|
| **Präsentation – Frontend** | Anzeige, Eingabe, Reaktion auf Ereignisse | Geschäftsregeln als einzige Prüfung | Vue-Komponente |
| **Präsentation – Backend** | HTTP annehmen, validieren, delegieren, antworten | Fachlogik, Datenbankzugriff | `@RestController`, DTO |
| **Anwendungsschicht** | Ablauf und Transaktion koordinieren, fachlich „dünn“; oft in die Fachkonzeptschicht integriert | eigene Fachlogik | `@Service`, `@Transactional` |
| **Fachkonzeptschicht (Domäne)** | **Kern**: Fachklassen mit ihrer Logik | HTTP, SQL | `@Entity`, `@Service` |
| **Datenhaltung – Backend** | Objekte speichern und laden | Geschäftsregeln | `@Repository` |
| **Datenhaltung – Datenbank** | Tabellen | | z. B. PostgreSQL |

**Warum Schichten? (F. 113)** Späte Änderungen bleiben **lokal**, Teile sind **austauschbar**, Subsysteme lassen sich **getrennt entwickeln**. Prinzipien: lose Kopplung, Veränderliches von Unveränderlichem trennen, auf Schnittstellen programmieren.

**Technischer Durchstich (vertical prototype):** minimaler Schnitt durch **alle** Schichten, z. B. Button → Endpunkt → eine Tabelle. Zeigt früh, ob alles zusammenspielt, und baut technisches Risiko ab.

### 4.2 Verbindung zwischen den Schichten

| Von → nach | Mechanismus | Was wandert | Woran im Code erkennbar |
|---|---|---|---|
| Nutzer → Vue | Ereignis, Datenbindung | Eingaben | `@click`, `v-model` |
| Vue → Controller | **HTTP** | **JSON** | `fetch('/api/login')` passt zu `@PostMapping("/login")` unter `/api` |
| Controller → Service | Methodenaufruf, Objekt per **Dependency Injection** | **DTO** oder einzelne Werte | Konstruktorparameter |
| Service → Repository | Aufruf eines **Interface** per DI | **Entity** | `extends JpaRepository<User, String>` |
| Repository → Datenbank | **ORM** (JPA/Hibernate) erzeugt SQL | Tabellenzeilen | `@Entity`, `@Id` |

```mermaid
sequenceDiagram
    participant V as Vue-Komponente
    participant C as AuthController
    participant S as AuthService
    participant R as UserRepository
    participant D as Datenbank
    V->>C: POST /api/login (JSON)
    Note over C: JSON → DTO, @Valid
    C->>S: login(request)
    S->>R: findById(email)
    R->>D: SELECT …
    D-->>R: Zeile
    R-->>S: User (Entity)
    Note over S: Passwort prüfen, Entity → DTO
    S-->>C: LoginResponse
    C-->>V: 200 + JSON oder 401
```

Derselbe Ablauf als Code. So sieht eine **saubere** Verbindung aus:

```java
public record LoginRequest(@NotBlank @Email String email,
                           @NotBlank @Size(min = 8) String password) {}
public record LoginResponse(String email, String lastName) {}     // kein Passwort

@RestController
@RequestMapping("/api")
public class AuthController {
    private final AuthService authService;
    public AuthController(AuthService authService) { this.authService = authService; }  // DI

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest request) {
        return authService.login(request)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.status(HttpStatus.UNAUTHORIZED).build());
    }
}

@Service
public class AuthService {
    private final UserRepository users;
    private final PasswordEncoder encoder;
    public AuthService(UserRepository users, PasswordEncoder encoder) {
        this.users = users;
        this.encoder = encoder;
    }

    public Optional<LoginResponse> login(LoginRequest request) {
        return users.findById(request.email())
            .filter(user -> encoder.matches(request.password(), user.getPassword()))
            .map(user -> new LoginResponse(user.getUserId(), user.getLastName()));
    }
}

public interface UserRepository extends JpaRepository<User, String> {}
```

- **DTO statt Entity nach außen:** Die Entity enthält Interna (Passwort) und Rückverweise. Das DTO legt genau fest, was übertragen wird.
- **Dependency Injection:** Der **Spring-Container** erzeugt die Beans (meist Singletons) und setzt sie ein. Niemand schreibt `new AuthService(...)`. Das hält die Kopplung lose und macht Tests mit Ersatzobjekten möglich.
- **Konstruktor- statt Feld-Injektion** *(ergänzt)*: Abhängigkeiten sind sichtbar, Felder können `final` sein, Tests brauchen kein Spring.

### 4.3 Abhängigkeiten umkehren

- **Problem:** Normalerweise folgt die Code-Abhängigkeit dem Kontrollfluss. `StudentService` ruft `MySqlStudentDao` auf und hängt damit an MySQL.
- **Lösung (F. 124):** Ein **Interface** dazwischen. `StudentService → «interface» StudentRepository ← JpaStudentRepository`. Der Aufruf läuft weiter zur Datenhaltung, die **Abhängigkeit zeigt aber dagegen**.
- **Folge:** Datenhaltung austauschbar (Plugin-Architektur), getrennt entwickelbar, im Test durch Mock oder In-Memory-Variante ersetzbar. Name: **Dependency Inversion**. DI ist die Technik, die zur Laufzeit die Implementierung einsetzt.

### 4.4 Verstöße gegen das Schichtenmodell erkennen

| Im Code | Problem | Behebung |
|---|---|---|
| `EntityManager` oder Repository direkt im Controller | Anwendungs-/Fachschicht übersprungen, hohe Kopplung | Service dazwischen |
| `for`/`if` mit Fachregeln im Controller | Fachlogik in der Präsentation, nicht wiederverwendbar | in die Fachklasse (Experte) |
| Controller gibt eine `@Entity` zurück | Interna gelangen nach außen, Endlosschleife bei Rückverweisen | Response-DTO |
| `@Entity` kennt `HttpServletRequest` oder `ResponseEntity` | Domäne hängt an der Präsentation | HTTP bleibt im Controller |
| `new AuthService(...)` im Controller | DI umgangen, nicht austauschbar | Konstruktor-Injektion |

---

## 5. Annotationen

**Grundidee:** Eine Annotation ist ein Java-Sprachmittel (Java SE). Ihre **Bedeutung** bekommt sie erst vom Framework, das sie liest.

### 5.1 Spring: Web und Beans

| Annotation | Bedeutung | Ohne sie |
|---|---|---|
| `@SpringBootApplication` | Start der Anwendung = `@SpringBootConfiguration` + `@EnableAutoConfiguration` + `@ComponentScan` | keine Autokonfiguration, keine Suche nach Beans |
| `@RestController` | nimmt HTTP an, Rückgabewert wird zum Antwort-Body (JSON) | nur `@Controller`: Ein `String` gilt als Name einer Seite → **404** |
| `@GetMapping` / `@PostMapping` | verbindet URL und HTTP-Methode mit der Java-Methode | Endpunkt existiert nicht. Falsche HTTP-Methode → **405** |
| `@RequestParam` | Wert aus der URL (`?city=Oslo`) | bei einfachen Typen nimmt Spring das auch ohne an *(ergänzt)* |
| `@RequestBody` | JSON-Body → Java-Objekt | Felder des DTO bleiben **`null`** |
| `@Valid` | löst die Prüfung der DTO-Regeln aus | `@Email`, `@Size` stehen nur da, **falsche Daten kommen durch** |
| `@NotBlank`, `@Email`, `@Size` | Regeln der Bean Validation am DTO | keine Regel. Verstoß mit `@Valid` → **400** |
| `@Service`, `@Repository`, `@Component` | Klasse wird Bean im Spring-Container | Anwendung **startet nicht**: „required a bean of type … that could not be found“ |
| `@Bean` | Fabrikmethode liefert eine Bean, z. B. den `PasswordEncoder` | wie oben |
| `@Autowired` / `@Inject` | Abhängigkeit einsetzen. Bei genau **einem** Konstruktor nicht nötig *(ergänzt)* | Feld bleibt `null` |
| `@Transactional` | Methode läuft in einer Transaktion | `em.persist` → `TransactionRequiredException` |

**Herkunft:** `@Override` = Java SE · `@Entity`, `@Inject` = Jakarta EE (Standard) · `@Autowired`, `@Service`, `@RestController` = Spring Framework · `@SpringBootApplication` = Spring Boot.

### 5.2 JPA

| Annotation | Bedeutung | Ohne sie |
|---|---|---|
| `@Entity` | Klasse wird auf eine Tabelle abgebildet, braucht **parameterlosen Konstruktor** | Verweist eine Entity darauf, startet die Anwendung nicht. Fehlt nur der Konstruktor: Speichern geht, **Laden scheitert** |
| `@Id` | Primärschlüssel | Anwendung startet nicht |
| `@GeneratedValue` | Schlüssel wird erzeugt (**Surrogatschlüssel**) | Schlüssel selbst setzen, z. B. `UUID.randomUUID()` |
| `@ManyToOne`, `@OneToMany`, `@OneToOne`, `@ManyToMany` | Beziehung mit Kardinalität | JPA erkennt keine Beziehung, also auch kein passender Fremdschlüssel |
| `@Column(unique = true)`, `@Table(name = …)` | abweichende Abbildung | **Configuration by Exception:** Name wie in Java |
| `@NamedQuery` | benannte JPQL-Abfrage über der passenden Klasse | |
| `@PersistenceContext` | setzt den `EntityManager` ein | `em` ist `null` |
| `@Inheritance` | Strategie für Vererbung | Standard `SINGLE_TABLE` |

**JPQL** fragt **Klassen und Attribute** ab, nicht Tabellen: `SELECT s FROM Student s WHERE s.userId = :userid`. `:userid` ist ein **benannter Parameter**, der erst bei der Ausführung gesetzt wird. Das schützt vor SQL-Injection *(ergänzt)*.

### 5.3 JUnit

| Annotation | Bedeutung |
|---|---|
| `@Test` | Testmethode. Ohne sie wird die Methode **nicht ausgeführt**, der Lauf bleibt trotzdem grün |
| `@BeforeEach` / `@AfterEach` | vor/nach **jedem** Test: frische Testdaten, aufräumen |
| `@BeforeAll` / `@AfterAll` | einmal pro Klasse (`static`) |
| `@SpringBootTest`, `@DataJpaTest` *(ergänzt)* | Integrationstest mit Spring bzw. nur mit JPA |
| `@Transactional`, `@Rollback` im Test | Änderungen nach dem Test zurückrollen |

---

## 6. Objekt- und Klassenbeziehungen

### 6.1 Überblick am SemA-Code

```mermaid
classDiagram
    User <|-- Student : Vererbung
    Student "1" -- "*" Application : stellt
    Application "1" *-- "*" ApplicationItem : Komposition
    ApplicationItem "*" --> "1" HostUniversity
    ApplicationItem "1" -- "0..1" LearningAgreement
    HostUniversity "*" --> "1" Country
```

| Beziehung | UML | Java | Datenbank |
|---|---|---|---|
| **Assoziation** („kennt“) | Linie/Pfeil | Attribut: `private HostUniversity hostUniversity;` | Fremdschlüssel |
| **Aggregation** („hat“) | leere Raute | Attribut/Liste, Teil lebt unabhängig weiter | Fremdschlüssel |
| **Komposition** („besteht aus“) | gefüllte Raute | Liste, das Ganze **erzeugt** die Teile (`createApplicationItem`) | Fremdschlüssel + `cascade`, `orphanRemoval` |
| **Vererbung** („ist ein“) | leere Pfeilspitze | `Student extends User` | Strategie, siehe 6.5 |
| **Implementierung** | gestrichelt, leere Spitze | `implements` | – |

Eine Klasse kann in einer Beziehung „one“ und in der anderen „many“ sein. `Application` ist „many“ gegenüber `Student` und „one“ gegenüber `ApplicationItem`.

### 6.2 `mappedBy`: Wer verwaltet den Fremdschlüssel?

```java
// Student                                         // Application
@OneToMany(mappedBy = "student", cascade = ALL)    @ManyToOne
private List<Application> applications;            private Student student;   // ← Fremdschlüssel hier
```

- Der Fremdschlüssel steht immer auf der **„many“-Seite** (Owning Side), hier in der Tabelle `Application`. In der Tabelle `Student` ist **nichts** von den Bewerbungen zu sehen (F. 262).
- `mappedBy = "student"` heißt: „Diese Beziehung ist schon beim Attribut **`student`** abgebildet.“ Der Wert ist der **Attributname**, nicht der Klassenname.
- **Fehlt `mappedBy`**, sieht JPA zwei getrennte Beziehungen und legt eine **zusätzliche Verknüpfungstabelle** an. So ist es bei `learningAgreements` in `Student`: Es entsteht `STUDENT_LEARNING_AGREEMENTS`.
- **Beide Seiten setzen:** Nur `list.add(kind)` reicht nicht. Wird `kind.parent` nicht gesetzt, steht im Fremdschlüssel **`null`**. `createApplicationItem(...)` macht es richtig, es übergibt `this` und ergänzt die Liste.

### 6.3 `cascade` und `orphanRemoval`

- `cascade = PERSIST`: Speichern des Parents speichert die Kinder mit. Ohne Kaskade auf neue Objekte zu verweisen führt zu `TransientObjectException`.
- `cascade = ALL` nur bei Teilen, die wirklich zum Ganzen gehören. Bei `@ManyToOne` wäre es gefährlich: Eine gelöschte Bewerbungsposition würde die Partnerhochschule mitlöschen.

| | `CascadeType.REMOVE` | `orphanRemoval = true` |
|---|---|---|
| Leitfrage | Was passiert mit den Kindern, wenn ich den **Parent lösche**? | Darf ein Kind **ohne diesen Parent** existieren? |
| Parent gelöscht | Kinder gelöscht | Kinder gelöscht |
| Kind aus der Liste entfernt | Kind **bleibt**, Fremdschlüssel unverändert | Kind **gelöscht** |
| Entspricht | – | **Komposition** |

`orphanRemoval` gibt es nur bei `@OneToOne` und `@OneToMany`. Bei `@ManyToMany` hat ein Kind mehrere Eltern, „verwaist“ ist dort nicht definiert.

### 6.4 Laden, Zustände, Transaktion

- **Lazy Loading:** Listen werden erst beim Zugriff geladen. Zugriff nach Ende der Transaktion → `LazyInitializationException`. Gegenteil: `FetchType.EAGER`.
- **Zustände einer Entity:** **transient** (neu, unbekannt) → `persist` → **managed** (Änderungen landen beim Commit in der DB) → **detached** (Kontext geschlossen, mit `merge` zurück) · **removed** (zum Löschen vorgemerkt).
- **Transaktion (ACID):** alles oder nichts · Regeln bleiben erfüllt · parallele Transaktionen stören sich nicht · nach dem Commit dauerhaft.
- **Schlüsselwahl:** Fachliche Schlüssel können sich ändern (Birma → Myanmar), deshalb Surrogatschlüssel. `posNumber` ist nur **innerhalb** einer Bewerbung eindeutig, also kein Primärschlüssel.

### 6.5 Klassenbeziehungen: Vererbung in der Datenbank

| Strategie | Tabellen | Vorteil | Nachteil |
|---|---|---|---|
| `SINGLE_TABLE` (Standard) | **eine** für alle, Spalte `dtype` nennt die Klasse | keine Joins | viele leere Spalten, Namenskonflikte |
| `JOINED` | je Klasse eine, verbunden über den Schlüssel | keine leeren Spalten *(ergänzt)* | Joins nötig *(ergänzt)* |
| `TABLE_PER_CLASS` | je konkrete Klasse eine vollständige | einfache Abfrage einer Klasse *(ergänzt)* | Abfragen über die Oberklasse teuer *(ergänzt)* |
| `@MappedSuperclass` | Oberklasse hat **keine** eigene Tabelle | gemeinsame Felder ohne Aufwand *(ergänzt)* | keine Abfrage über die Oberklasse *(ergänzt)* |

**Code-Frage aus F. 264:** Warum ist `@GeneratedValue` an `studentID` fragwürdig, wenn `User` die Strategie `JOINED` nutzt? → Der Primärschlüssel ist die von `User` geerbte `userId`. `studentID` ist nur ein fachliches Attribut, `@GeneratedValue` gehört aber zu Primärschlüsseln.

**Vererbung oder Attribut?** Ein `Mitarbeiter`, der befördert wird, müsste bei Unterklassen gelöscht und neu erzeugt werden. Besser hat er ein Attribut vom Typ `MitarbeiterKategorie` (Zustandsmuster, F. 189–191).

### 6.6 „Zwei Wahrheiten“

Im Klassenmodell ist `LearningAgreement` direkt mit `Student` **und** über `ApplicationItem → Application → Student` verbunden. Zwei Wege zur selben Information können sich widersprechen. Folie 263 empfiehlt: **eine Verbindung kappen.**

---

## 7. Verantwortung im Code: GRASP und Demeter

**Ziel: hohe Kohäsion** (eine Klasse, eine zusammengehörige Aufgabe) **und lose Kopplung** (Klassen hängen wenig voneinander ab).

| Muster | Frage | Beispiel |
|---|---|---|
| **Experte** | Wer hat die Informationen? | `Application` filtert ihre eigenen Positionen |
| **Erzeuger** | Wer erzeugt das Objekt? | `Application.createApplicationItem(...)`, weil sie die Positionen enthält |
| **Controller** | Wer nimmt die System-Operation entgegen? | `LearningAgreementController`: nimmt an, delegiert |
| **Polymorphismus** | Verhalten je Kategorie verschieden? | Interface `MitarbeiterKategorie` statt `switch` |

**Regel von Demeter:** „Reden Sie nicht mit Fremden.“ Nur mit sich selbst, den eigenen Attributen und den Methodenargumenten sprechen. Warnzeichen: lange Punktketten wie `outputHandler.getCurrentDestination().getFile().getSize()` (F. 235).

**Vorher/nachher (F. 233–235):**

```java
// Vorher: Controller greift durch Student und Application hindurch
for (Application a : student.getApplications())
    for (ApplicationItem i : a.getApplicationItems())
        if (i.isAdmitted()) result.add(i);

// Nachher: jeder Experte erledigt seinen Teil
return student.getApprovedApplicationItems();   // Controller → Student → Application
```

**Muster im Code erkennen:**

| Im Code | Muster |
|---|---|
| Interface mit mehreren Implementierungen, **der Client wählt** | **Strategie** (Versandkosten, Zahlungsart) |
| Objekt wechselt sein Verhalten **von selbst** beim Zustandsübergang | **Zustand** (Warenkorb leer → aktiv → bezahlt) |
| `abstract`-Klasse mit festem Ablauf, Unterklassen füllen einen Schritt | **Schablonenmethode** |
| Klasse enthält eine Liste ihres eigenen Obertyps | **Kompositum** (Speisekarte) |
| privater Konstruktor, `getInstance()` | **Singleton** |
| Methode liefert je nach Eingabe verschiedene Implementierungen | **Fabrik** |

---

## 8. Tests und Assertions

### 8.1 Aufbau und TDD

- **Given** (Setup, Vorbedingungen) → **When** (Methode aufrufen) → **Then** (Nachbedingungen mit `assert…` prüfen).
- **TDD:** **Rot** (Test scheitert, Funktion fehlt) → **Grün** (nur so viel Code wie nötig) → **Refactoring** (Verhalten bleibt). Das erste Scheitern beweist, dass der Test wirklich etwas prüft.
- **Unit-Test:** eine Klasse, ohne Spring und Datenbank, schnell. **Integrationstest:** Zusammenspiel, z. B. mit Datenbank. **Regressionstest:** Funktioniert nach einer Änderung noch alles?
- **Unabhängigkeit:** Die Reihenfolge ist nicht garantiert. JUnit erzeugt je Test ein neues Objekt der Testklasse, gemeinsame Daten kommen in `@BeforeEach`.
- **Produktive Tests (F. 247):** zurückrollen · In-Memory-Datenbank · Ursprungszustand herstellen · **jede `@Test`-Methode hat eine Assertion**.

### 8.2 Welche Assertion passt?

| Nachbedingung | AssertJ (im SemA-Projekt) | JUnit |
|---|---|---|
| genau diese Elemente in dieser Reihenfolge | `assertThat(list).containsExactly(a, b)` | `assertEquals(List.of(a, b), list)` |
| Liste ist leer | `assertThat(list).isEmpty()` | `assertTrue(list.isEmpty())` |
| Anzahl | `assertThat(list).hasSize(2)` | `assertEquals(2, list.size())` |
| Element fehlt | `assertThat(list).doesNotContain(b)` | `assertFalse(list.contains(b))` |
| Wert | `assertThat(x).isEqualTo(5)` | `assertEquals(5, x)`, **erwartet zuerst** |
| Bedingung | `assertThat(item.isAdmitted()).isTrue()` | `assertTrue(item.isAdmitted())` |
| Ausnahme | `assertThatThrownBy(() -> …).isInstanceOf(X.class)` | `assertThrows(X.class, () -> …)` |

Die **stärkste passende** Assertion wählen: `hasSize(1)` merkt nicht, wenn die **falsche** Position zurückkommt, `containsExactly(item)` schon.

### 8.3 Einen Test beurteilen

> „Ob ein Test grün durchläuft, ist eine Frage. Ob er etwas Bedeutsames testet, eine andere.“ (F. 247)

| Schwäche | Folge |
|---|---|
| keine Assertion, nur `System.out.println` | immer grün |
| `assertThat(list.isEmpty());` ohne `.isTrue()` | prüft **nichts**, immer grün |
| nur der Happy Path | Fehler in Sonderfällen bleiben unentdeckt |
| kein **Gegenbeispiel** in den Testdaten | eine fehlende Filterung fällt nicht auf (siehe 9.2) |
| Tests bauen aufeinander auf | je nach Reihenfolge rot oder grün |
| Test schreibt in die Datenbank ohne Rollback | zweiter Lauf: Schlüsselverletzung (F. 259) |

**Sonderfälle für `getApprovedApplicationItems`:** keine Bewerbung · keine Position freigegeben · eine von mehreren · mehrere Bewerbungen.

---

## 9. Code beurteilen: Beispiele aus SemA

**Checkliste:** Richtige Schicht? · Richtige Klasse (Experte)? · Annotationen vollständig? · Beide Seiten der Beziehung gesetzt? · `null` und leere Liste? · Mehrere Elemente? · Sicherheit? · Name und Rückgabetyp passend? · Doppelter Code?

### 9.1 Erste Version des Controllers (F. 230)

```java
public List<ApplicationItem> getApprovedApplicationItems(Student student) {
    List<ApplicationItem> approvedApplicationItems = new ArrayList<>();
    for (ApplicationItem applicationItem :
            student.getApplications().get(0).getApplicationItems()) {
        if (applicationItem.isAdmitted()) {
            approvedApplicationItems.add(applicationItem);
        }
    }
    return approvedApplicationItems;
}
```

| Stelle | Problem | Folge |
|---|---|---|
| `.get(0)` | geht von genau einer Bewerbung aus | ohne Bewerbung `IndexOutOfBoundsException`, ab der zweiten fehlen Positionen |
| `student.getApplications()…getApplicationItems()` | verletzt die **Regel von Demeter** | hohe Kopplung |
| Filter im Controller | **Fachlogik in der falschen Klasse**, Experte ist `Application` | nicht wiederverwendbar |

**Gut daran:** Für TDD ist es richtig, zuerst nur so viel zu schreiben, dass der Test grün wird. Danach folgt das Refactoring.

### 9.2 `LearningAgreementControllerTest`

Der Test legt **eine** Position an, gibt sie frei und erwartet genau diese. **Schwäche:** Auch eine Methode, die **ohne Filter alle** Positionen liefert, besteht ihn. **Behebung:** zweite, nicht freigegebene Position anlegen. `containsExactly(item)` bleibt gleich.

**Gut daran:** sprechender Name, klare Gliederung, läuft ohne Spring und Datenbank, starke Assertion.

### 9.3 `toString()` in `Application` und `ApplicationItem`

`Application.toString()` gibt die Liste der Positionen aus, `ApplicationItem.toString()` die Bewerbung. Bei bidirektionaler Beziehung entsteht eine **Endlosrekursion** → `StackOverflowError`, sobald eine Position existiert. Tückisch: Schlägt eine Assertion fehl, ruft AssertJ `toString()` für die Meldung auf, und man sieht nur den `StackOverflowError`.
**Behebung:** auf einer Seite die Gegenseite weglassen, höchstens die ID ausgeben. `Application.info()` macht es so. Dasselbe passiert beim Umwandeln der Entity in JSON → DTO verwenden.

### 9.4 Weitere Stellen

| Stelle | Beobachtung |
|---|---|
| `Student.learningAgreements` | `@OneToMany` ohne `mappedBy` → Verknüpfungstabelle; ohne `cascade` |
| `Application.applicationItems` | `PERSIST` und `REMOVE`, aber kein `orphanRemoval`: Aus der Liste entfernte Positionen bleiben in der DB |
| `getApprovedApplicationItemsInitial()` gibt `null` zurück | Aufrufer stürzen mit `NullPointerException` ab. Leere Liste zurückgeben |
| Rückgabetyp `ArrayList` statt `List` | nicht „auf Schnittstellen programmiert“ |
| `getApproved…` und `getNotApproved…` in `Student` | fast gleicher Code. `Application` löst das besser mit einer privaten Methode |
| `setApplicationItems(list)` | überschreibt die Liste von außen, umgeht `createApplicationItem`, die Gegenseite kann fehlen |
| `setId(Long)` wirft `UnsupportedOperationException` | generierter Rest-Code neben `setId(int)`, löschen |
| `@Column(unique = true) int studentID` | `int` ist ohne Angabe `0`, zwei solche Studenten verletzen `unique`. Bei `Integer` wären mehrere `null` erlaubt |
| `ApplicationItem` ohne `equals` | Vergleich nur über Objektidentität. Dieselbe Zeile zweimal geladen kann als verschieden gelten |

### 9.5 `LoginController` (F. 269, Randnotiz „Datensicherheit?“)

```java
@RestController
public class LoginController {
    @PersistenceContext
    private EntityManager em;

    @GetMapping("/api/loadUser")
    public User loadUser(@RequestParam String userId, @RequestParam String password) {
        try {
            TypedQuery<User> query = em.createNamedQuery("User.loginUser", User.class);
            query.setParameter("userId", userId);
            query.setParameter("password", password);
            return query.getSingleResult();
        } catch (NoResultException e) {
            logger.warn("No user found for userId: " + userId + " with the given password.");
            return null;
        } catch (Exception e) {
            logger.error(e.getMessage());
            return null;
        }
    }
}
```

| Problem | Folge | Behebung |
|---|---|---|
| Passwort per `@GetMapping`/`@RequestParam` | steht in URL, Verlauf, Logs | `@PostMapping` + `@RequestBody`-DTO, HTTPS |
| gibt die Entity `User` zurück | **Passwort steht in der JSON-Antwort** | Response-DTO |
| Abfrage vergleicht `u.password = :password` | Klartext in der DB, oder der Vergleich mit dem Hash scheitert immer | Nutzer per ID laden, `encoder.matches(...)` |
| `return null` | falscher Login liefert **200 OK** mit leerem Body | `ResponseEntity` mit **401** |
| `EntityManager` im Controller | Schichten übersprungen | Service und Repository |
| `catch (Exception e)` | technische Fehler sehen aus wie ein falscher Login | gezielt fangen, sonst 500 |
| keine Validierung | leere und falsche Eingaben erreichen die DB | `@Valid` am DTO |

**Gut daran:** benannte Parameter statt zusammengesetzter Abfrage, das Passwort wird nicht geloggt, `EntityManager` wird injiziert.

---

# Teil C: Frontend

## 10. Frontend mit vue.js

### 10.1 Einordnung

- Vue läuft **im Browser** (clientseitig), wird separat entwickelt und gestartet (`npm run dev`, Port 5173). Das Backend läuft auf Port 8080.
- Das FE liefert: Dialoge, **Aktionsmethoden** (Click-Handler), **Attributbindung**, Konvertierung (über HTTP kommt Text oder JSON, das FE wandelt z. B. Credit Points in eine Zahl), Validierung, einheitliche Vorlagen (F. 273).

### 10.2 Eine Komponente lesen

```vue
<script setup>
import { ref } from 'vue'

const email = ref('')                 // reaktiv: Änderung aktualisiert die Anzeige
const password = ref('')
const userName = ref('')
const error = ref('')

async function login() {
  error.value = ''
  const response = await fetch('/api/login', {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify({ email: email.value, password: password.value })
  })
  if (!response.ok) {                 // 400, 401 …
    error.value = 'Login fehlgeschlagen'
    return
  }
  const user = await response.json()
  userName.value = user.lastName
}
</script>

<template>
  <form @submit.prevent="login">
    <input v-model="email" type="email" required />
    <input v-model="password" type="password" minlength="8" required />
    <button>Login</button>
  </form>
  <p v-if="userName">Hallo {{ userName }}</p>
  <p v-if="error">{{ error }}</p>
</template>
```

| Element | Bedeutung |
|---|---|
| `ref('')` | reaktive Variable. Im Skript mit **`.value`**, im Template **ohne** |
| `v-model` | bindet Eingabefeld und Variable **in beide Richtungen** |
| `{{ … }}` | Ausgabe im Template |
| `@click`, `@submit.prevent` | Ereignis → Methode. `.prevent` verhindert das Neuladen der Seite |
| `:disabled="…"` | bindet ein Attribut an einen Ausdruck |
| `v-if`, `v-for` | bedingt anzeigen, Liste ausgeben |
| `async` / `await` | auf die Antwort warten, ohne die Oberfläche zu blockieren |

### 10.3 Typische Fehler im Frontend-Code

| Fehler | Was passiert |
|---|---|
| `await` vor `fetch` fehlt | `response` ist ein Promise, `response.json` ist keine Funktion |
| `let x = ''` statt `ref('')` | Wert ändert sich, **Anzeige nicht** |
| `.value` vergessen | statt des Textes wird das Ref-Objekt verarbeitet |
| `Content-Type` fehlt | Backend antwortet **415** |
| `JSON.stringify` fehlt | kein gültiges JSON → **400** |
| JSON-Schlüssel ≠ DTO-Attribut (`mail` statt `email`) | Feld ist im Backend `null`, mit `@Valid` → **400** |
| `response.ok` nicht geprüft | `fetch` wirft bei 401 oder 500 **keinen** Fehler, die Seite zeigt „Hallo undefined“ |
| Passwort in der URL | landet in Verlauf und Logs |
| nur im FE validiert | mit curl oder Bruno umgehbar |

### 10.4 Weg eines Requests

1. Klick löst `login()` aus.
2. `fetch` schickt POST mit JSON.
3. Spring wählt anhand von URL und Methode den Endpunkt, wandelt JSON in das DTO, `@Valid` prüft.
4. Service und Repository arbeiten, die Datenbank antwortet.
5. DTO → JSON, Statuscode.
6. Vue setzt `ref`-Werte, die Anzeige aktualisiert sich.

| Status | Bedeutung | Typische Ursache |
|---|---|---|
| 200 | OK | |
| 400 | Anfrage ungültig | Validierung verletzt, kaputtes JSON |
| 401 | nicht angemeldet | falsches Passwort |
| 404 | nicht gefunden | URL falsch, `@Controller` statt `@RestController` |
| 405 | Methode nicht erlaubt | GET auf einen `@PostMapping` |
| 415 | Medientyp nicht unterstützt | `Content-Type` fehlt |
| 500 | Serverfehler | Ausnahme im Backend |

**Fehler suchen (F. 271, 279–282):** Schritt für Schritt durch die Kette. Browser-Devtools → Netzwerk (Was wurde gesendet? Welcher Status?) → Breakpoints im FE → Endpunkt ohne FE testen (curl, Bruno, HTTP Client) → Datenbestand prüfen.

### 10.5 Validierung auf beiden Seiten

| | Frontend (z. B. `vee-validate`) | Backend (`@Valid`, Bean Validation) |
|---|---|---|
| Zweck | schnelle Rückmeldung, bessere **UX** | **Sicherheit** und Datenqualität |
| Umgehbar? | ja | nein |

Die clientseitige Prüfung **ergänzt**, sie **ersetzt** nicht (F. 280). Der Service darf sich darauf verlassen, dass einfache Strukturprüfungen schon am DTO passiert sind (F. 277).

### 10.6 MVC

- **Model** verwaltet die Daten · **View** stellt dar · **Controller** steuert Eingaben und Änderungen. Ziel: **Separation of Concerns**, Darstellung austauschbar, getrennt testbar.
- Oft mit **Beobachter**: Modell ändert sich → View wird benachrichtigt. Vues Reaktivität folgt derselben Idee *(ergänzt)*.
- **Passive View:** Die View kennt das Modell nicht, nur der Controller aktualisiert sie. Einfacher zu testen.
- **Nachteile:** mehr Aufwand, mehrere Views müssen konsistent bleiben.
- **Spring** nutzt einen **Front Controller**: Er nimmt alle Requests an und leitet sie an die zuständige Methode weiter.

---

## 11. Login und Sicherheit

**Passwörter speichern (F. 285–286):**
- **Fehler bei Rau/Schuster:** Konstruktor und ein Setter hashen, aber die Abfrage vergleicht mit dem **Originalpasswort**. Die Längenprüfung sitzt auf dem **Hash** und ist damit immer erfüllt.
- **Richtig:** Länge am DTO prüfen, an einer Stelle hashen, beim Login `matches(eingabe, hash)`.
- **BCrypt statt SHA-256 ohne Salt:** zufälliger **Salt** → gleiche Passwörter, verschiedene Hashes. **Cost-Faktor** 10 = 2¹⁰ Runden, absichtlich langsam. Version, Cost und Salt stehen im String `$2a$10$…`, deshalb keine eigene Salt-Spalte.

**CORS und CSRF:**
- **Origin** = Schema + Host + **Port**. `localhost:5173` und `localhost:8080` sind verschieden. Der Browser blockiert den Zugriff: „blocked by CORS policy“. curl betrifft das nicht.
- **Lösung:** **Vite-Proxy** (nur Entwicklung, der Browser sieht eine Origin) oder **CORS-Konfiguration im Backend** für genau die FE-Origin, nicht `*`.
- **CSRF** ist ein **Angriff**: Eine fremde Seite löst mit dem Cookie des angemeldeten Nutzers einen Request aus. Schutz: CSRF-Token, `SameSite`. **CORS schützt nicht vor CSRF.**

**Session-Cookie oder JWT?** Session: Zustand beim Server, Abmelden wirkt sofort, passt zu **einem** Backend. JWT: signiert (nicht verschlüsselt), zustandslos, gut für mehrere Dienste, schwer zu sperren. Für SemA: Session-Cookie mit `HttpOnly`, `Secure`, `SameSite` *(eigene Begründung)*.

---

# Teil D: Restlicher Stoff in Kurzform

Nicht im Schwerpunkt, zur Sicherheit das Wichtigste. Die ausführliche Fassung steht in der Git-Historie dieser Datei.

| Thema | Kern |
|---|---|
| **Software Engineering** | Prinzipien, Methoden und Werkzeuge für arbeitsteilige, ingenieurmäßige Herstellung von Software (NATO 1968) |
| **Zielkategorien** | Geschäftsprozess · Entwicklungsprozess · Produktqualität. Nominal = ja/nein, kardinal = messbar |
| **Wasserfall** | Phasen nacheinander, Mängel spät entdeckt, Änderungen teuer |
| **V-Modell XT** | Standard bei öffentlichen Auftraggebern, Tailoring, Entwurf ↔ Teststufe |
| **Spiralmodell** | risikogetrieben, Prototypen, in Reinform zu komplex |
| **Scrum** | Säulen Transparenz, Inspektion, Adaption. **PO** (Backlog, Kunde), **Scrum Master** (räumt Hindernisse weg), Team |
| **DAD** | Vorbereitung → Entwicklung → Einführung; Vorbereitung endet mit dem Release-Plan |
| **Verträge** | **Werkvertrag** §§ 631 ff. BGB, Risiko beim Auftragnehmer · **Time & Material** §§ 611 ff. BGB, Risiko beim Auftraggeber · **agiler Festpreis**, Risiko geteilt, Checkpoint-Phase. **Folienfehler:** „HGB § 631“ gibt es nicht |
| **Schätzen** | Story Points relativ, Planning Poker, Velocity = Ø erledigte SP je Iteration. 150 SP bei Velocity 20 → 8 Iterationen |
| **Burndown** | erledigt = Rest am Anfang + neu − Rest am Ende |
| **Nicht-funktionale Anforderungen** | Qualität (ISO 25010), Mensch-System-Interaktion, Technik, Recht. Messbar formulieren: „95 % der Aufträge in unter 2 s“ |
| **MedLogX** | Benutzbarkeit und Verfügbarkeit gut; Performance bei Last, alte Geräte und Sicherheit der Übertragung schlecht |
| **Plattformen** | **Java SE** Basis · **Jakarta EE** Spezifikationen, Application Server · **Spring Boot** Framework, eingebetteter Server. Keine Gegensätze: `@Entity` funktioniert in beiden |
| **Deployment** | Big Bang (riskant) vs. Step-by-Step; vorläufige Abnahme → Produktivbetrieb → Schlussabnahme; **CI** baut und testet, **Continuous Deployment** spielt zusätzlich ein; „Train the Trainer“ |
| **Verteilungsdiagramm** | Artefakte auf Knoten, verbunden über Protokolle (HTTPS, JDBC) |

---

# Anhang

## 12. Glossar

| Begriff | Bedeutung |
|---|---|
| **Akzeptanzkriterium / DoD** | „erfüllt“ für eine Story / „fertig“ für alle |
| **Bean** | vom Spring-Container verwaltetes Objekt, meist Singleton |
| **Configuration by Exception** | nur Abweichungen vom Standard konfigurieren |
| **Dependency Injection** | Abhängigkeiten werden von außen eingesetzt |
| **Dependency Inversion** | Abhängigkeit zeigt über ein Interface gegen den Kontrollfluss |
| **DTO** | Objekt nur für die Datenübertragung |
| **GAF / SAF** | Geschäfts- / Systemanwendungsfall |
| **Happy Path** | Ablauf, bei dem alles klappt |
| **Inkrement** | nutzbares, auslieferbares Teilprodukt |
| **JPA / ORM** | Java-Standard für objektrelationale Abbildung, umgesetzt z. B. von Hibernate |
| **JPQL** | Abfragesprache auf Klassen statt Tabellen |
| **Kohäsion / Kopplung** | Zusammenhalt in einer Klasse / Abhängigkeit zwischen Klassen |
| **Lazy Loading** | Daten erst beim Zugriff laden |
| **Owning Side** | Seite einer Beziehung, die den Fremdschlüssel verwaltet |
| **POJO** | einfache Java-Klasse ohne Framework-Zwang |
| **Refactoring** | Struktur verbessern, Verhalten bleibt |
| **Regressionstest** | prüft, ob Bestehendes nach einer Änderung noch funktioniert |
| **Surrogatschlüssel** | künstlicher Schlüssel ohne fachliche Bedeutung |
| **Technischer Durchstich** | minimaler Schnitt durch alle Schichten |

## 13. Kontrollfragen zum Selbsttest

*(Abschnitt in Klammern)*

**Agil und Anforderungen**
1. Welche Werte verletzt ein Projekt, das zwei Jahre nur Konzepte schreibt? (1.1, 1.3)
2. Nenne zu P3, P8, P9 und P12 je einen Verstoß und das Gegenmittel. (1.2)
3. Was ist der Unterschied zwischen iterativ und inkrementell? (1.3)
4. Ordne ein: Geschäftsprozess, GAF, SAF an SemA. (2.1)
5. Was ist an „Als Entwickler möchte ich eine Tabelle anlegen“ falsch? (2.3)
6. Zerlege „Leistungsnachweise anerkennen“ nach drei Gesichtspunkten. (2.4)
7. Warum reicht Sachlogik für die Priorisierung nicht? (3)

**Backend**
8. Was wandert zwischen Vue, Controller, Service, Repository und Datenbank? (4.2)
9. Warum gibt ein Controller keine Entity zurück? (4.2, 4.4)
10. Wie kehrt ein Interface die Abhängigkeit um? (4.3)
11. Was passiert ohne `@Service`, `@RequestBody`, `@Valid`, `@Id`? (5)
12. In welcher Tabelle steht der Fremdschlüssel von `Student`–`Application`? (6.2)
13. Was passiert ohne `mappedBy`? (6.2)
14. Papierkorb-Symbol gedrückt, Datensatz noch da: Warum, und was hilft? (6.3)
15. Vergleiche `SINGLE_TABLE` und `JOINED`. (6.5)
16. Woran erkennst du einen Verstoß gegen Demeter? (7)
17. Woran unterscheidest du Zustand und Strategie im Code? (7)

**Tests und Review**
18. Welche Assertion passt zu „genau diese Position“ und zu „leere Liste“? (8.2)
19. Warum prüft `assertThat(list.isEmpty());` nichts? (8.3)
20. Warum bleibt der SemA-Test auch ohne Filter grün? (9.2)
21. Warum führt `toString()` in `Application` zum Absturz? (9.3)
22. Nenne fünf Probleme des `LoginController`. (9.5)

**Frontend**
23. Wozu `ref`, `.value`, `v-model`, `@submit.prevent`? (10.2)
24. Warum zeigt die Seite bei falschem Passwort „Hallo undefined“? (10.3)
25. Was bedeuten 400, 401, 405 und 415? (10.4)
26. Warum validiert man auf beiden Seiten? (10.5)
27. Warum funktioniert der Aufruf mit curl, im Browser aber nicht? (11)
28. Welche zwei Fehler hat die Passwort-Logik von Rau/Schuster? (11)

---

*Zum Üben: [Probeklausur](Probeklausur_SE.md) · [Musterlösung](Probeklausur_SE_Loesung.md)*
