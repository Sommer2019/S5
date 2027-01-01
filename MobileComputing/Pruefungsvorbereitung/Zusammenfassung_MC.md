# Zusammenfassung Mobile Computing

**Modul:** Mobile Computing (Prof. Dr. Martin Hüfner: „Apps“ und „MDM“; Stephan Krämer: „Funk“)
**Grundlage:** Folien `01_MobComp_Intro_und_Apps`, `02_MobComp_Funk`, `00_abtasttheorem_script`, `03_MobComp_Funk_Selflearn` (Selbstlernskript LTE/5G/6G, Stand Oktober 2026), `04_MobComp_MDM`, `05_MobComp_Apps_2`, `06_MobComp_Funk_DerRoteFaden`; Übungsblätter A1–A3 mit Musterlösungen (`Uebungen/`) und Funk-Glossar (`Glossar/`).
**Prüfung:** Klausur 120 Minuten, **ein selbst erstelltes Blatt erlaubt**. Es kommen Fragen zur **eigenen App** (App-Präsentation am **18.12.2026**). Für den Funkteil werden die **Formeln gestellt**, man muss sie aber sicher anwenden können.

> **So nutzt du dieses Dokument:** Teil A (Apps) und Teil C (MDM/EMM) sind Verständnis- und Begriffsstoff. Teil B (Funk) erklärt erst die Idee und zeigt dann die Rechenwege, mit Selbstkontrollen zum Aufklappen. Jedes Rechenbeispiel steht mit Ergebnis in Abschnitt 18; **18.1 fasst die Übungen A1–A3 zusammen, 18.2 den „Roten Faden“ (5G-Campusnetz)**. Beide zeigen, wie der Funkteil inzwischen geübt wird: rechnen, entscheiden, überprüfen. Zum Üben: [`Probeklausur_MC.md`](Probeklausur_MC.md) mit [Musterlösung](Probeklausur_MC_Loesung.md). Für das erlaubte Blatt: [`MC_Spickzettel.pdf`](MC_Spickzettel.pdf). Material zur eigenen App: [`MobileGames_Fragen_und_Klausur.md`](MobileGames_Fragen_und_Klausur.md).

**Gewichtung in der Probeklausur:** Apps 62 Punkte · Funk 46 Punkte · MDM/EMM 12 Punkte.

---

## Inhalt

**Teil A: Apps**
1. [Einordnung und Kursaufbau](#1-einordnung-und-kursaufbau)
2. [Mobile Betriebssysteme](#2-mobile-betriebssysteme)
3. [Programmiersprachen und Frameworks](#3-programmiersprachen-und-frameworks)
4. [Anforderungen an mobile Software](#4-anforderungen-an-mobile-software)
5. [App-Typen, Architektur und Datenhaltung](#5-app-typen-architektur-und-datenhaltung)
6. [Authentifikation und Containerlösungen](#6-authentifikation-und-containerlösungen)
7. [Architekturmuster](#7-architekturmuster)
8. [Werkzeuge: Android Studio, ADB, .NET MAUI](#8-werkzeuge-android-studio-adb-net-maui)
9. [Entwickler werden: Stores und Gebühren](#9-entwickler-werden-stores-und-gebühren)
10. [Monetarisierung](#10-monetarisierung)
11. [Weitere Frameworks und die eigene App](#11-weitere-frameworks-und-die-eigene-app)

**Teil B: Funk**
12. [Signale, Abtastung, Antenne](#12-signale-abtastung-antenne)
13. [Funksystem, Pegel und Hochfrequenz](#13-funksystem-pegel-und-hochfrequenz)
14. [Kanal, Linkbudget und Kapazität](#14-kanal-linkbudget-und-kapazität)
15. [Modulation, Empfänger und Fehlerschutz](#15-modulation-empfänger-und-fehlerschutz)
16. [OFDM, OFDMA und MIMO](#16-ofdm-ofdma-und-mimo)
17. [LTE, 5G NR, 5G Core und 6G](#17-lte-5g-nr-5g-core-und-6g)
18. [Alle Rechenbeispiele mit Ergebnis](#18-alle-rechenbeispiele-mit-ergebnis)

**Teil C: MDM und EMM**
19. [Mobile Device Management](#19-mobile-device-management)
20. [Enterprise Mobility Management](#20-enterprise-mobility-management)

**Anhang**
21. [Glossar](#21-glossar)
22. [Kontrollfragen zum Selbsttest](#22-kontrollfragen-zum-selbsttest)

---

# Teil A: Apps

## 1. Einordnung und Kursaufbau

**Mobile Computing** heißt: Rechnen und Kommunizieren auf Geräten, die sich bewegen. Dazu gehören Smartphones und Tablets, aber auch Wearables, Laptops, Autos, Flugzeuge und viele **Embedded Systems**.

> **Embedded System (Folie):** ein System mit Datenverarbeitung, das nicht wegen der Datenverarbeitung gekauft wird, sondern wegen einer anderen Funktion, die die Datenverarbeitung unterstützt. Einsatzzweck und Umgebung müssen deshalb stark berücksichtigt werden.

**Kursaufbau** (Reihenfolge der Vorlesung):

| Abschnitt | Inhalt | Dozent |
|---|---|---|
| 3 Apps Teil 1 | Betriebssysteme, Anforderungen, Muster, Frameworks, Entwickler werden, Monetarisierung | Hüfner |
| 4 Funk | Signale, Mobilfunk Layer 1, Multiplexen und OFDMA, GSM bis 5G, Übungen (Selbstlernskript) | Krämer |
| 5 MDM | Mobile Device Management, Enterprise Mobility Management | Hüfner |
| 6 Apps Teil 2 | weitere Frameworks (AWS Amplify, Unity), Rückblick | Hüfner |

**Eigene App:** Im Teil „Apps“ entwickelt jede Person eine eigene App und stellt sie am 18.12.2026 vor. Laut Folie wird in der Klausur danach gefragt. Die App soll durchdacht sein in Bezug auf **Anforderungen, Architektur, Sicherheit, Design, Benutzerinteraktion und gerätespezifische Funktionen**. Altes aus einem Transferprojekt nur aufzuwärmen, reicht nicht.

---

## 2. Mobile Betriebssysteme

### 2.1 Marktüberblick

| System | Hersteller | Kern | Bemerkung |
|---|---|---|---|
| **Android** | Google (Open Handset Alliance), Open Source (AOSP) | Linux-Kernel | weltweit Marktführer (etwa 70 % *(Allgemeinwissen)*), viele Hersteller, starke Fragmentierung |
| **iOS / iPadOS** | Apple | **Darwin** (XNU-Kernel, wie macOS) | geschlossenes Ökosystem, nur Apple-Geräte, starker Datenschutz-Fokus |
| **HarmonyOS** | Huawei | eigener Kern (frühe Versionen Android-kompatibel) | weltweit **ca. 5 %**, in China **über 24 %**: Huawei hat dort Apple von Platz 2 verdrängt |

Historische Systeme wie Symbian, BlackBerry OS oder Windows Phone spielen keine Rolle mehr. Ein Beispiel aus dieser Zeit ist das **Sony Ericsson K700** (2004, 41 MB interner Speicher). Es wurde mit **Java ME (J2ME)** programmiert; Java ME wird seit Ende 2006 nicht mehr weiterentwickelt.

### 2.2 Android-Architektur (Schichten von unten nach oben)

| Schicht | Inhalt |
|---|---|
| **Linux-Kernel** | Hardwaresteuerung, Treiber, Speicher- und Prozessverwaltung, Energieverwaltung |
| **Bibliotheken** (in C/C++) | z. B. Grafik (OpenGL ES, Skia), SQLite, Media, WebKit, SSL |
| **Android Runtime** | virtuelle Ausführungsumgebung (Dalvik bzw. ART) und Java-Standardbibliothek |
| **Application Framework** (in Java) | Dienste, um Apps zu installieren, zu starten und mit anderen Apps zusammenzuarbeiten (Activity Manager, Package Manager, Content Provider, Notification Manager …) |
| **Apps** | mitgelieferte und selbst erstellte Anwendungen (in Java/Kotlin) |

**Besonderheit von Android-Apps (Kontrollfrage):** Jede App läuft in einem **eigenen Prozess mit eigener VM-Instanz und eigener Linux-Benutzerkennung**. Das ist eine Sandbox: Eine App kann nicht ohne Weiteres auf Daten anderer Apps zugreifen. Rechte werden über **Berechtigungen im Manifest** angefordert. Apps bestehen aus Komponenten (Activities, Services, Broadcast Receiver, Content Provider), die das System einzeln starten kann.

**Dalvik vs. ART:**

| | Dalvik | ART (Android Runtime) |
|---|---|---|
| Zeitraum | Hauptbestandteil bis Android 4.x | Nachfolger, Standard ab Android 5 |
| Code-Format | `.dex`-Bytecode; das SDK-Programm **`dx`** konvertiert Java-`.class`-Dateien in `.dex` | ebenfalls `.dex` |
| Ausführung | Interpreter bzw. JIT zur Laufzeit | **AOT-Kompilierung** (Ahead-of-Time): bei der Installation übersetzt das geräteinterne Werkzeug **`dex2oat`** die App in nativen Code |
| Folge | weniger Speicherbedarf, langsamere Ausführung | schnellerer Start und bessere Leistung, mehr Speicher und längere Installation |

*(Ergänzung, Allgemeinwissen:)* Seit Android 7 kombiniert ART JIT und profilgesteuerte AOT-Kompilierung, um Installationszeit zu sparen.

### 2.3 iOS

- Basis **Darwin** mit XNU-Kernel (wie macOS). Schichten *(Allgemeinwissen)*: Core OS → Core Services → Media → Cocoa Touch (UIKit) bzw. heute SwiftUI.
- Entwicklung nur auf dem Mac mit **Xcode**; Sprachen **Objective-C** und **Swift**.
- Apps laufen ebenfalls in einer Sandbox. Datenschutz ist ein zentrales Verkaufsargument (z. B. App Tracking Transparency, siehe 10.4).
- Verteilung praktisch nur über den App Store, in der EU wegen des **Digital Markets Act** auch über alternative Marktplätze.

---

## 3. Programmiersprachen und Frameworks

| Sprache / Framework | Plattform | Kernaussagen der Folien |
|---|---|---|
| **Java** | Android | „erste Wahl“ laut Folien; aus dem Studium bekannt; dazu Manifest-Dateien (z. B. Berechtigungen); am einfachsten mit Android Studio |
| **Java ME (J2ME)** | alte Feature-Phones | historisch, seit Ende 2006 nicht weiterentwickelt |
| **Kotlin** | Android (auch Kotlin/Native und Kotlin Multiplatform für iOS u. a.) | von JetBrains (die auch die Basis von Android Studio liefern); wird wie Java in Bytecode übersetzt und auf einer JVM ausgeführt; von Google offiziell als Android-Sprache unterstützt; modern und ohne Altlasten; TIOBE-Rang laut Folie 18 |
| **C# / Xamarin → .NET MAUI** | Android, iOS, Windows, macOS | C# ist Java syntaktisch ähnlich; Android-Entwicklung mit Xamarin war „nicht leichter“ als mit Java; Xamarin wurde zu **.NET MAUI** weiterentwickelt (siehe 8.3) |
| **Objective-C** | iOS/macOS | ursprüngliche Hauptsprache; erweitert C um OOP-Konzepte (Nachrichten im Smalltalk-Stil) |
| **Swift** | iOS/macOS | Nachfolger, beeinflusst u. a. von Objective-C und Rust; laut Apple „bis zu 2,6× schneller als Objective-C“; IDE **Xcode** |
| **Kivy** | plattformübergreifend | Framework/Bibliothek mit **Python** |
| **Apache Cordova** (früher PhoneGap) | plattformübergreifend, **hybrid** | App ist eine Webseite (HTML/CSS/JS) mit Zugriff auf Betriebssystemfunktionen über Plugins |
| **Flutter** | plattformübergreifend | von Google, Sprache **Dart**, eigene Rendering-Engine (Skia bzw. Impeller), keine nativen UI-Elemente |
| **React Native** | plattformübergreifend | von Meta, JavaScript/TypeScript, nutzt native UI-Komponenten |
| **Unity** | plattformübergreifend, Spiele und AR | Engine, aus der für viele Plattformen gebaut wird (siehe 11) |

> **Folienfehler:** Auf einer Folie heißt Dart „JavaScript-Dialekt“. Das stimmt nicht: Dart ist eine eigene, statisch typisierte Sprache von Google. Sie lässt sich nach JavaScript übersetzen, ist aber kein Dialekt davon.

**Nachteile plattformübergreifender Frameworks (Kontrollfrage):**
- Neue Betriebssystemfunktionen kommen verzögert an; man ist vom Framework-Anbieter abhängig.
- Für anspruchsvolle Aufgaben (Sensoren, Hintergrunddienste, Bluetooth) braucht man doch **plattformspezifischen Code** (Plugins, Platform Channels). Das führt zu „komplexen Konstruktionen“.
- Look-and-Feel entspricht nicht immer der Plattform; Leistung und App-Größe können schlechter sein.
- Fehlersuche über mehrere Schichten ist schwieriger.

**Fazit der Folien:** Einfache Apps, die im Wesentlichen Daten aus dem Internet anzeigen, lassen sich mit Flutter oder React Native gut umsetzen; die gemeinsame Codebasis spart Entwicklungszeit. Bei anspruchsvollen Funktionen ist nativ im Vorteil.

---

## 4. Anforderungen an mobile Software

### 4.1 Besondere Bedingungen

| Bereich | Bedingung | Konsequenz für die App |
|---|---|---|
| **Anzeige** | kleine Displays, stark unterschiedliche Größen und Seitenverhältnisse | responsives Layout, nicht nur am Desktop-Emulator testen |
| **Eingabe** | Touchscreen statt Maus, kein Hover | ausreichend große Bedienelemente mit Abstand; Zielgruppe beachten |
| **Ressourcen** | relativ geringe Prozessorleistung, wenig Arbeitsspeicher, meist keine dedizierte GPU | sparsame Algorithmen, Arbeit auf den Server verlagern |
| **Energie** | Zwang zum Energiesparen | Hintergrundarbeit minimieren, Sensoren und Funk gezielt nutzen |
| **Lebenszyklus** | Bei Speichermangel beendet das System Apps im Hintergrund; je länger inaktiv, desto wahrscheinlicher. Hintergrund-Apps stellen ressourcenintensive Arbeit ein. | Zustand sichern: immer speichern, wenn die App den Fokus verliert? Bei Inaktivität? In der Cloud? Zustandslos arbeiten? |
| **Telefonfunktion** | Telefonieren muss immer möglich sein | App darf das Gerät nicht blockieren |
| **Robustheit** | Eine Fehlfunktion darf das Gerät nicht lahmlegen | Fehlerbehandlung, Timeouts |
| **Konnektivität** | Funkverbindung schwankt oder fehlt | Offline-Fähigkeit und Synchronisation einplanen |

> **Merksatz der Folien:** Eine mobile Anwendung kann man **weder konzipieren noch entwickeln** wie eine Desktopanwendung.

### 4.2 Besondere Möglichkeiten gegenüber PC-Apps

- **Multi-Touch und Gesten:** Tap, Double Tap, Tap and Hold, Drag, Swipe, Zwei-Finger-Zoom und -Rotate, Pinch, Schieben; Gesichtserkennung, berührungslose Gesten.
- **Sensoren:** Beschleunigung, Lage (Gyroskop), GPS, Kamera, Mikrofon, Näherung, Licht.
- **Erweiterte Betriebssystem-APIs:** Bild-, Barcode- und QR-Code-Erkennung, RFID/NFC, Bluetooth.
- **Augmented Reality (AR):** Die Realität wird um Virtuelles **erweitert**. Anwendungen: Spiele (Pokémon Go), Werbung und animierte Kataloge, Instandhaltung, Remote Support. Ablauf nach Kazanzides et al. (2021): Tracking → Verarbeitung → Visualisierung. Statt Spezialhardware genügt oft ein Smartphone, denn es hat Kamera(s), Lagesensoren, Rechenleistung und Bildschirm.

### 4.3 UI-Design und Mock-ups

- Bedienelemente nicht zu klein und nicht zu dicht; Übersichtlichkeit; Zielgruppe beachten.
- Richtlinien: Apple **Human Interface Guidelines**, Android **Material Design** (developer.android.com/design).
- **Mock-up** (Attrappe): nicht funktionales Modell, das nur die Oberfläche bzw. das „Gefühl“ der Nutzung zeigt. Nützlich im ersten Sprint und zur Vorstellung bei Geschäftsführung, Budgetverantwortlichen oder Produktmanagement. Werkzeuge: Papier, PowerPoint (begrenzt interaktiv), **Figma**.

---

## 5. App-Typen, Architektur und Datenhaltung

### 5.1 Drei App-Typen

| | **Native App** | **Web-App** | **Hybride App** |
|---|---|---|---|
| Entwicklung | mit dem SDK der Plattform (Android SDK, iOS SDK) | läuft im Browser (HTML, CSS, JS) | Web-App in einem nativen Container mit erweiterter Web-API (z. B. Cordova/PhoneGap) |
| Zugriff auf Gerätefunktionen | vollständig, inkl. Keychain und Krypto-Bibliotheken | eingeschränkt | über **Plugins**, die es für jede Zielplattform geben muss |
| Look-and-Feel | wie die anderen Apps der Plattform | Web-typisch | Web-typisch |
| Verteilung | App Store oder MDM | **keine** Verteilung nötig (URL) | wie nativ: App Store oder MDM |
| Portierung | weitgehend Neuentwicklung pro Plattform; hoher Aufwand | ohne Portierung auf allen Plattformen lauffähig | nur die Plugins müssen portiert werden |
| Sicherheit | Systemmechanismen nutzbar | abhängig vom Browser | Verschlüsselung und Schlüsselableitung lassen sich per Plugin nachrüsten |

### 5.2 Client-Server-Architektur

Eine mobile Anwendung besteht meist aus einem **Frontend** auf dem Gerät und einem **Backend** auf einem Unternehmensserver. Die Kommunikation muss gesichert sein:
- **TLS/SSL** mit Server- und gegebenenfalls Client-Zertifikaten, oder
- **VPN**. Das ist vorteilhaft, wenn mehrere Apps mit Unternehmensservern kommunizieren.

Welche Funktionen ins Frontend und welche ins Backend gehören, hängt eng mit der Frage zusammen, **welche Daten auf dem Gerät liegen**. Dazu teilt man die Daten in **Zugangsdaten, temporäre Daten und permanente Daten** ein. Außerdem ist zu unterscheiden, ob sie nur durch das Betriebssystem oder zusätzlich durch die App geschützt werden.

### 5.3 Die drei Datenhaltungs-Szenarien

| Szenario | Was liegt auf dem Gerät? | Varianten | Offline nutzbar? |
|---|---|---|---|
| **1** | höchstens **Zugangsdaten** | (1) gar nichts speichern: bei jeder Nutzung neu anmelden, **höchste Sicherheit**; (2) Zugangsdaten in der App mit starker Kryptografie verschlüsselt: sicher auch bei Geräteverlust, für den Nutzer kein Unterschied zu (1); (3) Zugangsdaten (Client-Zertifikat, Passwort) im **Keychain**: nur durch das Betriebssystem geschützt, mit **TEE** aber eine sinnvolle Alternative zu (2) | nein |
| **2** | Zugangsdaten und **temporäre Daten** (z. B. Dokument zur Bearbeitung, das nach der Sitzung zurück in die Unternehmens-Cloud geht) | (1) temporäre Daten bei Sitzungsende sofort **durch Überschreiben** löschen; (2) verschlüsselt speichern, **Master Key** von der App geschützt (Passwort nötig); (3) verschlüsselt speichern, Schlüssel im Keychain (mit TEE eine Alternative zu (2)) | nein, Serververbindung während der Nutzung nötig |
| **3** | Zugangsdaten, temporäre und **permanente Daten** (z. B. Präsentationen offline ansehen) | (1) in der App verschlüsseln, Authentifikation (Passwort) nötig; (2) Mechanismen des Betriebssystems nutzen: mit TEE verschlüsseln und Schlüssel im Keychain | **ja** |

**TEE (Trusted Execution Environment):** sichere Ausführungsumgebung in zusätzlicher Hardware (z. B. ARM TrustZone, Apple Secure Enclave). Schlüssel verlassen sie nicht.

> **Grundsatz:** Je weniger Daten auf dem mobilen Gerät gespeichert werden, desto sicherer sind die Unternehmensdaten. Daten auf dem Gerät sind im Allgemeinen nur mit **zusätzlichen** Sicherheitsmechanismen sicher, und die erfordern eine zusätzliche Authentifikation.

---

## 6. Authentifikation und Containerlösungen

### 6.1 Starke kryptografische Verfahren

Eine Authentifikation in der App lohnt sich nur, wenn sie **sicherer ist als die Mechanismen des Betriebssystems**. Ohne TEE sollte man folgende Verfahren nutzen:

1. **Master Key:** Ein zufällig erzeugter Schlüssel verschlüsselt die Daten. Er kann nicht erraten werden. Der Master Key wird selbst verschlüsselt in der Sandbox der App gespeichert. Zum Entschlüsseln dient ein Passwort, das der Nutzer eingibt und das **nicht gespeichert** wird.
   - Vorteil: Das Passwort lässt sich ändern, **ohne die Daten neu zu verschlüsseln**.
   - Mehrere alternative Passwörter sind möglich, indem man den Master Key mehrfach unabhängig verschlüsselt.
2. **Key Stretching:** Das Passwort wird durch eine absichtlich aufwendige Berechnung in den Schlüssel umgewandelt, der den Master Key schützt. Das bremst Brute-Force-, Wörterbuch- und Markov-Angriffe.
   - **PBKDF2** (Password-Based Key Derivation Function 2): in der Android Security API und in CommonCrypto (iOS) enthalten.
   - **BCrypt** (Provos und Mazières 1999): nicht in den SDKs, aber frei verfügbar und leicht einzubinden.

### 6.2 Serverseitige Authentifikation

**Problem:** Liegt der (verschlüsselte) Master Key mit den Daten auf dem Gerät, sind **Offline-Angriffe** möglich (Brute Force ohne Sperre).

**Lösung:** Der Master Key liegt auf einem Unternehmensserver und wird bei jeder Anmeldung abgefragt.
- Vorteile: Bei Geräteverlust sperrt das Unternehmen den Zugang zentral. Nach einer festgelegten Zahl von Fehlversuchen wird die Anmeldung dauerhaft verweigert.
- Nachteil: **ohne Internetverbindung kein Zugriff** auf die lokalen Daten.
- Wer das Dateisystem entschlüsselt hat, kommt auch an den Keychain und damit an VPN- und Server-Zugangsdaten. Deshalb ein Passwort verwenden, das **nicht** auf dem Gerät gespeichert ist.
- Gegen Man-in-the-Middle: **Certificate Pinning**, also das Serverzertifikat (oder dessen öffentlichen Schlüssel) in der App hinterlegen und nur diesem vertrauen.

### 6.3 Alternativen zum Passwort

- **Biometrie** (Fingerabdruck, Gesicht): bequem, aber mit **Datenschutzproblemen**, und die Sicherheit ist fragwürdig. Der CCC hat 2008 gezeigt, dass eine Kopie des Fingerabdrucks genügt. Ein MDM kann deshalb erzwingen, dass ein PIN/Passcode statt Biometrie verwendet wird.
- **Zwei-Faktor-Authentifikation (2FA):** Wissen (Passwort, PIN) plus Besitz (Token, Smartcard).
  - **Hard-Token:** spezielle Hardware, die Einmalpasswörter (**OTP**) erzeugt.
  - **Soft-Token:** Smartphone. Das OTP wird entweder serverseitig erzeugt und per SMS, E-Mail oder App übermittelt, oder das Gerät erzeugt es mit demselben Algorithmus wie der Server (z. B. TOTP).
  - Eine Passwortattacke funktioniert nur, wenn der Angreifer auch das OTP kennt. Beispiele für Anbieter: Google, Microsoft, PayPal, Dropbox, Steam, Epic, Banken.

### 6.4 Containerlösungen

Für **Szenario 3** sinnvoll, vor allem wenn mehrere Unternehmens-Apps im Einsatz sind. Alle geschäftlichen Apps laufen in einem **Container**, der die Geschäftsdaten verschlüsselt speichert und Apps außerhalb den Zugriff verwehrt. So werden geschäftliche und private Daten getrennt (Beispiel MobileIron AppConnect).

Zwei Wege, eine App containerfähig zu machen:

| Ansatz | Wie | Wann |
|---|---|---|
| **SDK** | Die App bindet eine Bibliothek des Container-Anbieters ein | bei der Entwicklung |
| **App-Wrapping** | Die fertige App wird nachträglich „eingepackt“ bzw. modifiziert | **nach** der Entwicklung, auch für eingekaufte Apps |

Wie sicher der Container ist, hängt von Verschlüsselung und Authentifikation des Herstellers ab. Am besten erfüllen alternative Mechanismen die Sicherheitsanforderungen, wenn sie die Daten auf dem Gerät verschlüsseln und **der Schlüssel serverseitig** liegt. Entscheidet man sich aus Mobilitätsgründen doch für lokale Authentifikation, braucht man starke Schlüsselableitung oder Mehr-Faktor-Authentifikation.

---

## 7. Architekturmuster

**Entwurfsmuster vs. Architekturmuster:** Ein **Entwurfsmuster** löst ein wiederkehrendes Problem im Kleinen (wenige Klassen, z. B. Observer, Singleton, Factory). Ein **Architekturmuster** legt die Grundstruktur des ganzen Systems fest (z. B. Schichten, Client-Server, MVC, Microservices).

| Muster | Komponenten | Kernidee | Mobile-Beispiel |
|---|---|---|---|
| **MVC** (Model-View-Controller) | **Model:** Daten und Geschäftslogik, Regeln für Datenänderungen. **View:** macht Modelldaten sichtbar. **Controller:** vermittelt, nimmt Eingaben an, ändert das Model, gibt Ergebnisse an die View | Klassiker; trennt Oberfläche und Geschäftslogik | Android: Activities/Fragments sind View (und oft zugleich Controller → „Massive Activity“) |
| **MVP** (Model-View-Presenter) | **Model** wie oben, inkl. Datenbank- und Netzwerkzugriff. **View:** passive Schnittstelle, zeigt Daten und leitet Eingaben weiter. **Presenter:** fragt das Model ab und aktualisiert die View | **Die View hat keinen direkten Zugriff auf das Model** | in Android und iOS verbreitet; Presenter ist ohne UI testbar |
| **MVVM** (Model-View-ViewModel) | Model und View wie bei MVP getrennt, aber durch ein **ViewModel** | Weiterentwicklung: Es gibt Logik auf der Präsentationsebene, die nicht mit der Geschäftslogik vermischt werden soll. View bindet sich per **Data Binding** an das ViewModel | Android Jetpack ViewModel + LiveData/Flow; .NET MAUI mit CommunityToolkit.Mvvm; SwiftUI |
| **Unidirectional Data Flow** | State, Event/Action, UI | Der Zustand wird **nicht direkt** von der UI geändert (das wäre bidirektional), sondern über ein Event mit Listener bzw. eine Action. Der neue Zustand wird dann wieder angezeigt | Jetpack Compose, React, Redux |

**Kombinierbarkeit:** Muster lassen sich kombinieren, etwa eine Microservice-Architektur hinter einem MVC-Model. Viele mobile Apps sind zugleich Client-Server-Systeme. Die Model-View-X-Muster selbst nutzen das **Observer-Muster**.

**Warum Muster für mobile Apps?** Der Lebenszyklus zerstört und erzeugt Views häufig neu (z. B. beim Drehen des Bildschirms). Wenn der Zustand im ViewModel bzw. Model liegt statt in der View, überlebt er das. Außerdem wird Logik ohne Gerät testbar, und die Oberfläche lässt sich austauschen.

---

## 8. Werkzeuge: Android Studio, ADB, .NET MAUI

### 8.1 Android Studio

- Offizielle IDE von Google, basierend auf IntelliJ IDEA (JetBrains). Neues Projekt: Application Name, Company Domain (ergibt den Paketnamen), Project Location, minimales SDK, Vorlage (z. B. Empty Activity).
- **Projektdateien:** `AndroidManifest.xml` (Komponenten, **Berechtigungen**, App-ID), Java/Kotlin-Quellcode (Activities), `res/` mit **XML-Layouts**, Strings und Bildern, Gradle-Build-Skripte.
- **Layout-Editor** (visuell) und **AVD** (Android Virtual Device, Emulator). Im Emulator lassen sich Sensoreingaben vortäuschen: GPS-Position, Akkustatus, Netzqualität, Anrufe und SMS.
- Übungsvorschläge der Vorlesung: Notizzettel-App (anlegen, bearbeiten, löschen, **persistent speichern**), Würfel-App, die auf **Schütteln** reagiert, Schulglocken-App.

### 8.2 ADB (Android Debug Bridge)

Client-Server-Programm mit drei Teilen:

| Teil | Läuft auf | Aufgabe |
|---|---|---|
| **Client** | Entwicklungsrechner | sendet Befehle, z. B. `adb devices`, `adb install app.apk`, `adb logcat`, `adb shell` |
| **Server** | Entwicklungsrechner, Hintergrundprozess, **TCP-Port 5037** | verwaltet die Verbindungen zwischen Clients und Geräten |
| **Daemon (adbd)** | Android-Gerät oder Emulator, Hintergrundprozess | führt die Befehle auf dem Gerät aus |

### 8.3 .NET MAUI

- **Herkunft:** Mono (ab 2004) → Xamarin → **.NET MAUI** (Multi-platform App UI). **MonoGame** ist der Nachfolger des XNA Game Studio für Spiele.
- **Prinzip:** eine C#-Codebasis für Android, iOS, macOS und Windows; Trennung von UI und Logik; die UI wird von der plattformspezifischen Implementierung abstrahiert.
- **Vergleich mit Flutter:** Flutter zeichnet alles selbst mit einer Grafik-Engine (**Skia**, eine Open-Source-2D-Bibliothek, auch in Chrome und Android). MAUI bildet seine Steuerelemente auf **native** Controls ab.
- **UI per XAML:** Visual Studio 2022 hat für MAUI keinen Drag-and-Drop-Editor. Dafür gibt es **Hot Reload** (die laufende App aktualisiert sich bei XAML-Änderungen) und die **XAML-Livevorschau** (Klick auf ein Element springt in den XAML-Code).
- **NuGet-Pakete:** z. B. **CommunityToolkit.Mvvm** (MVVM-Hilfen), CommunityToolkit.Maui mit MediaElement (Audio/Video), FileSaver, DrawingView.
- **ContentPage vs. ContentView:** Eine ContentPage füllt den Bildschirm; eine ContentView ist ein Baustein in einer Page oder einer anderen View.
- **Neue Seite einbinden:** In `AppShell.xaml` einen `ShellContent` mit Title, ContentTemplate und Route anlegen; Navigation im (asynchronen) Event-Handler mit `await Navigation.PushAsync(new MyContentPage());`.
- **Lokalisierung:** Ressourcendateien `AppResources.resx` und pro Sprache `AppResources.de.resx`, `AppResources.it.resx` … mit Key/Value-Paaren. Zugriff im XAML über `{x:Static strings:AppResources.Key}`, dazu den Namespace im Header deklarieren. Standard ist die Systemsprache; manuell umschalten mit `CultureInfo.CurrentUICulture = CultureInfo.CreateSpecificCulture("en-US");`.

---

## 9. Entwickler werden: Stores und Gebühren

| Store | Gebühr (laut Folie) | Bemerkung |
|---|---|---|
| **Apple App Store** | Apple Developer Program **99 USD pro Jahr**; Enterprise Program **299 USD pro Jahr** | Enterprise nur für interne Verteilung im Unternehmen, nicht für den öffentlichen Store |
| **Google Play** | **25 USD einmalig** | |
| Weiterer Store (Zitat auf der Folie, vermutlich Microsoft Store) | Einzelkonto ca. 19 USD, Unternehmenskonto ca. 99 USD, **einmalig** | |

**Als Entwicklerteam bzw. Unternehmen** braucht man bei Apple und Google eine **D-U-N-S-Nummer** (Data Universal Numbering System). Sie identifiziert Unternehmen, Unternehmensbereiche, öffentliche Einrichtungen, Gewerbetreibende und Selbstständige eindeutig.

---

## 10. Monetarisierung

### 10.1 Erlösmodelle

1. **Paid Apps (Premium):** einmalige Zahlung vor dem Download.
2. **Freemium:** kostenloser Download, Erlöse über **In-App-Käufe (IAP)** oder **Abonnements**.
3. **Werbefinanziert (Ad-Supported):** für Nutzer kostenlos, Einnahmen über Werbenetzwerke.

Für **digitale Güter** schreiben Google und Apple ihr eigenes Abrechnungssystem vor (sonst droht der Ausschluss aus dem Store). Für **physische Güter** (z. B. T-Shirts) darf das Store-Billing **nicht** verwendet werden; dafür nutzt man normale Zahlungsdienstleister.

### 10.2 Google Play Billing Library

**Ablauf:**
1. **Query:** Die App fragt verfügbare Produkte beim Google-Play-Server ab.
2. **Launch Flow:** Die App startet den Google-Bezahldialog (`BillingClient.launchBillingFlow`).
3. **Verifikation:** Nach dem Kauf sendet Google ein kryptografisches **Purchase Token**. Es sollte **serverseitig** geprüft werden.
4. **Acknowledge:** Die App muss den Kauf **innerhalb von 3 Tagen** bestätigen (`BillingClient.acknowledgePurchase`). Sonst erstattet Google das Geld automatisch.

**Warum die Rückbuchung? (Kontrollfrage)** Ohne Bestätigung kann Google nicht sicher sein, dass der Nutzer das bezahlte Gut erhalten hat (Absturz, Netzfehler, Betrug). Die automatische Erstattung schützt den Käufer.

**Produkttypen:**

| Typ | Beispiel | Besonderheit |
|---|---|---|
| **Consumables** (Verbrauchsgüter) | Münzen, Leben | müssen im Code mit `consumeAsync` **konsumiert** werden, damit sie erneut kaufbar sind |
| **Non-Consumables** | Werbefreiheit, Premium-Level | einmal kaufen, dauerhaft besitzen |
| **Subscriptions** | monatliches Premium-Abo | wiederkehrende Zahlung |

### 10.3 Apple StoreKit 2 (ab iOS 15)

1. **Products Request:** Produkte asynchron über ihre IDs abfragen (`Product.products(for:)`).
2. **Purchase:** Kauf direkt auf dem Produktobjekt auslösen (`try await product.purchase()`).
3. **Verifikation:** Das Ergebnis kommt als kryptografisch signiertes **JSON Web Signature (JWS)**, verpackt in einem `VerificationResult`.
4. **Transaction Finishing:** Nachdem das Gut bereitgestellt ist, `transaction.finish()` aufrufen.

Typen: **Consumable**, **Non-Consumable** (von StoreKit automatisch wiederherstellbar), **Auto-Renewable Subscription** (Status in Echtzeit über den Stream `Transaction.currentEntitlements`), **Non-Renewing Subscription** (läuft nach Zeitraum X hart ab, selten).

**Warum asynchron? (Kontrollfrage)** Kaufabfragen gehen über das Netz an den Store-Server und warten auf Nutzereingaben (Bezahldialog, Face ID). Synchron würde der UI-Thread blockieren; unter Android droht dann ein „App Not Responding“-Fehler.

### 10.4 Sicherheit und plattformübergreifende Abos

- **Serverseitige Validierung (SSV):** Eine reine Prüfung in der App lässt sich auf gerooteten Geräten mit Speicher-Editoren wie **Lucky Patcher** aushebeln. Deshalb prüft der eigene Server das Token bzw. die JWS beim Store.
- **Plattformübergreifende Abos (Kontrollfrage):** Ein Abo vom iPhone darf auch auf dem Android-Tablet gelten, wenn die App ein **eigenes Benutzerkonto** hat. Der eigene Server speichert die Berechtigung (Entitlement), und das Android-Gerät fragt nach dem Login den Server ab. Dienste wie **RevenueCat** bieten diese Server-Logik und Validierung für iOS und Android fertig an.

### 10.5 Werbung

| Format | Störfaktor | Ertrag (eCPM) | Platzierung |
|---|---|---|---|
| **Banner** | gering, permanent sichtbar | niedrig | oben oder unten am Bildschirmrand |
| **Interstitial** | unterbricht den Fluss (Vollbild) | hoch | nur an natürlichen Pausen (z. B. Levelende) |
| **Rewarded** | hoch, aber der Nutzer entscheidet aktiv | sehr hoch | Belohnung für ein ca. 30 s langes Video |
| **Native** | nahtlos, sieht aus wie App-Inhalt | mittel bis hoch | im Feed |

**eCPM** (effective Cost per Mille): geschätzter Umsatz bzw. Kosten je **1.000 Einblendungen** (Impressions).

### 10.6 Datenschutz und Tracking

- **EU/DSGVO:** Vor dem Auslesen von Werbe-IDs ist eine **Einwilligung** Pflicht. Dafür gibt es **CMP** (Consent Management Platforms), z. B. die Google **User Messaging Platform (UMP)** für Android, iOS, Unity und Flutter.
- **Apple App Tracking Transparency (ATT), seit iOS 14.5:** Jede App muss ausdrücklich fragen (`ATTrackingManager.requestTrackingAuthorization`), bevor sie den **IDFA** (Identifier for Advertisers) lesen darf. Bei Ablehnung (Opt-out weltweit **70–80 %**) liefert der IDFA nur Nullen. Alternative: **SKAdNetwork** misst Conversions datenschutzfreundlich ohne Nutzer-ID.

| | Android | iOS |
|---|---|---|
| Tracking | Werbe-ID, Privacy Sandbox | ATT / IDFA |
| Alternative Stores, Sideloading (.apk) | standardmäßig erlaubt | nur in der EU über den **Digital Markets Act (DMA)** (Alternative App Marketplaces) |

---

## 11. Weitere Frameworks und die eigene App

### 11.1 AWS Amplify und Unity (Apps Teil 2)

- **AWS Mobile SDK** (ca. 2020, unterstützte noch Xamarin) ist veraltet und in **AWS Amplify** aufgegangen. Amplify ist nicht mehr speziell für Mobile, sondern verbindet allgemein Apps mit AWS-Cloud-Ressourcen (Authentifizierung mit Cognito, Daten, Speicher, Funktionen). Aktuell ist **Amplify Gen 2**. Faustregel der Folie: Wer ohnehin etwas mit AWS macht und eine App dazu braucht, nimmt Amplify.
- **Unity** als Engine für Mobile Apps: in einer Engine entwickeln, für viele Plattformen bauen. Unity eignet sich auch für **AR-Apps** (z. B. markerbasiertes AR).

### 11.2 Checkliste für die Fragen zur eigenen App

Die Klausur fragt nach der eigenen App. Zu jedem Punkt sollte man zwei, drei Sätze parat haben:

| Thema | Leitfrage |
|---|---|
| Idee und Zielgruppe | Welches Problem löst die App, für wen? |
| Technologie | nativ, Web oder hybrid? Welches Framework, und warum (siehe 3 und 5.1)? |
| Architektur | Welches Muster (MVC, MVP, MVVM, UDF)? Welche Schichten, welches Backend? |
| Lebenszyklus | Was passiert, wenn die App in den Hintergrund geht oder beendet wird? Wo wird der Zustand gesichert? |
| Datenhaltung | Welches Szenario (1, 2 oder 3)? Wie verschlüsselt? Offline-Fähigkeit? |
| Sicherheit | Authentifizierung, Berechtigungen, Transportverschlüsselung, Certificate Pinning? |
| Gerätefunktionen | Welche Sensoren, Gesten, Schnittstellen (Kamera, GPS, Bluetooth, NFC)? |
| Mobile Herausforderungen | Energie, schwankendes Netz, Bildschirmgrößen, Fragmentierung |
| Build, Test, Verteilung | Store, Gebühren, Signierung, CI/CD, Tests |
| Monetarisierung | Welches Modell wäre passend? Welche Store-Regeln gelten? |
| Unternehmenseinsatz | Wie würde die App per MDM/MAM verteilt und abgesichert? |

Ausgearbeitet für das Projekt „Mobile Games“: [`MobileGames_Ausarbeitung.md`](MobileGames_Ausarbeitung.md) und [`MobileGames_Fragen_und_Klausur.md`](MobileGames_Fragen_und_Klausur.md).

---

# Teil B: Funk

> **So liest du Teil B:** Jeder Abschnitt beginnt mit **Kurz gesagt**, dann kommen Erklärung, Rechenweg und typische Verwechslungen, am Ende eine **Selbstkontrolle** zum Aufklappen. Die Alltagsvergleiche und die Selbstkontrollen sind *(ergänzt)* und stehen nicht auf den Folien.
>
> **Formeln:** Die Formelsammlung wird in der Klausur gestellt (siehe Kopf der [Probeklausur](Probeklausur_MC.md)). Bewertet werden **Ansatz, Einsetzen mit Einheiten und Interpretation**. Das Selbstlernskript verlangt bei jeder Aufgabe: „Begründen Sie Modellwahl, Rechenweg und Gültigkeitsgrenzen.“ Eine gute Antwort nennt deshalb auch, **wofür das Ergebnis nicht gilt**.

**Der ganze Funkteil in einem Bild:** Du schickst ein Foto vom Handy ab. Bis es ankommt, passiert das hier, und jeder Schritt ist ein Abschnitt:

```
Senden:     Foto → Bits (12) → Fehlerschutz und Symbole (15) → Unterträger (16) → Antenne (12)
Luft:       Dämpfung, Rauschen, Echos (14)
Empfangen:  Antenne → alles rückwärts → Kernnetz (17) → Internet
```

Bei fast jeder Aufgabe geht es um eine von vier Fragen:

| Frage | Größe | Abschnitt |
|---|---|---|
| Kommt genug Signal an? | Empfangspegel, SNR, Reserve | 14.1, 14.2 |
| Passen die Daten durch den Kanal? | Bandbreite, Bit pro Symbol, Shannon | 14.3, 15 |
| Was machen Echos und Bewegung? | CP, Unterträgerabstand | 14.4, 16.1, 17.2 |
| Kommen die Daten rechtzeitig an? | Latenzbudget, Kernnetz | 17.2, 17.3 |

## 12. Signale, Abtastung, Antenne

> **Kurz gesagt:** Ein Signal ist eine messbare Veränderung, die Information trägt. Jedes Signal lässt sich aus Sinusschwingungen zusammensetzen. Ein Computer misst es in regelmäßigen Abständen ab, und zwar mehr als doppelt so oft, wie die schnellste Schwingung darin schwingt.

### 12.1 Grundbegriffe

- **Signal:** Veränderung einer messbaren physikalischen Größe, der man eine Information zuordnet. Beispiele: Licht (Morsezeichen), Spannung (Telegrafie), Schall, elektromagnetische Wellen.
- **Kanal:** alles zwischen Sender und Empfänger, egal ob Kupferkabel, Glasfaser oder Luft.
- **Analog:** jeder Zwischenwert ist möglich, wie bei einem Drehregler. **Digital:** nur feste Stufen und feste Zeitpunkte, wie bei einem Stufenschalter.

Eine Sinusschwingung s(t) = A · sin(2πft + φ) hat genau **drei Stellschrauben**:

| Stellschraube | Bedeutung | Vergleich mit einem Ton |
|---|---|---|
| **Amplitude** A | Wie stark ist der Ausschlag? | laut oder leise |
| **Frequenz** f | Wie oft pro Sekunde? Periode T = 1/f | hoch oder tief |
| **Phase** φ | An welcher Stelle beginnt die Schwingung? | startet früher oder später |

**Modulation** heißt: Man verändert eine oder mehrere dieser Stellschrauben im Takt der Daten. **Phasenverschiebung** heißt: Zwei gleiche Schwingungen sind zeitlich gegeneinander versetzt. 360° sind eine volle Periode, bei 180° trifft Berg auf Tal.

### 12.2 Zeit- und Frequenzbereich, Fourier

**Idee:** Ein Akkord klingt wie *ein* Klang, besteht aber aus einzelnen Tönen. Genauso besteht jedes Signal aus einzelnen Sinusschwingungen. Man kann dasselbe Signal deshalb auf zwei Arten zeigen:

| Darstellung | Was sieht man? | Messgerät |
|---|---|---|
| **Zeitbereich** | Amplitude über der Zeit: Wie verläuft das Signal? | Oszilloskop |
| **Frequenzbereich** | Amplitude über der Frequenz: Welche Töne stecken drin? | Spektrumanalysator |

- **Fourier-Reihe:** zerlegt ein periodisches Signal in die Grundfrequenz und ihre Vielfachen (Harmonische). Die **Fourier-Transformation** macht das auch für nichtperiodische Signale. Am Rechner nimmt man die **FFT**.
- **Rechteck annähern:** Man nimmt die Grundschwingung und addiert die **ungeraden** Vielfachen mit kleiner werdender Amplitude: 1, ⅓ (dreifache Frequenz), ⅕ (fünffache) und so weiter. Mit jeder Schwingung werden die Flanken steiler.
- **Warum braucht ein ideales Rechteck unendliche Bandbreite?** Eine senkrechte Flanke ist eine unendlich schnelle Änderung. Dafür braucht man unendlich hohe Frequenzen. Ein echter Kanal schneidet die hohen ab, deshalb kommen abgerundete Flanken an.

### 12.3 Abtasttheorem (Nyquist-Shannon)

**Problem:** Der Computer kann ein Signal nicht ständig messen, sondern nur in Abständen. Wie oft muss er?

> Ein auf die Höchstfrequenz f_max **bandbegrenztes** Signal lässt sich aus seinen Abtastwerten fehlerfrei rekonstruieren, wenn die Abtastfrequenz **f_A > 2 · f_max** ist (im Skript: ω₀ ≥ 2ω_F).

**f_A** ist die Abtastfrequenz: wie oft pro Sekunde gemessen wird. Andere Unterlagen schreiben dafür auch **f_s** (*sampling*).

**Warum das Doppelte?** Von jeder Schwingung muss man mindestens einen Berg und ein Tal erwischen, also zwei Messungen pro Periode.

**Aliasing** entsteht, wenn man zu langsam abtastet. Eine hohe Frequenz sieht dann aus wie eine tiefe. Das kennst du aus Filmen: Ein schnelles Rad scheint sich rückwärts zu drehen, weil die Kamera zu wenige Bilder macht.

- **Beispiel:** Ein Ton mit 5 kHz wird mit 8 kHz abgetastet (nötig wären über 10). Er erscheint bei 8 − 5 = **3 kHz**. *(ergänzt)*
- **Abhilfe:** ein **Anti-Aliasing-Tiefpass vor** dem A/D-Wandler. Danach ist es zu spät: Falsche und echte 3 kHz lassen sich nicht mehr unterscheiden.
- **Audio-CD:** 44,1 kHz Abtastrate für Töne bis ca. 20 kHz.

**Und bei Funksignalen?** Hier zählt die **Bandbreite B**: höchste minus tiefste Frequenz des Signals. Beispiel: Ein Signal von 3490 bis 3510 MHz hat B = 20 MHz. Es wird vor dem Abtasten heruntergemischt (13.3), deshalb zählen nur die 20 MHz und nicht die 3,5 GHz. *(Beispiel ergänzt)*

| Abtastung | Bedingung | bei B = 20 MHz |
|---|---|---|
| **reell** (eine Zahl pro Messung) | f_A > 2 · B | über 40 Mio. Messungen/s |
| **komplex, I/Q** (zwei Zahlen pro Messung, siehe 15.1) | f_A > B | über 20 Mio. Messungen/s |

Bei einem Signal, das bei 0 Hz beginnt (z. B. Ton), ist B = f_max. Dann ist 2 · B dasselbe wie 2 · f_max.

**Datenrate daraus:** Abtastrate · Bit je Abtastwert · Zahl der Kanäle. Mit q Bit kann man 2^q Stufen unterscheiden, z. B. 12 Bit = 4096 Stufen.

### 12.4 Kanaleinflüsse

Auf dem Weg wird das Signal verändert. Vergleich: Du rufst jemandem quer durch eine Bahnhofshalle etwas zu.

| Einfluss | Wirkung | In der Halle |
|---|---|---|
| **Dämpfung** | Amplitude nimmt mit der Entfernung ab | weiter weg = leiser |
| **Tiefpassverhalten** | hohe Frequenzen werden stärker gedämpft, Flanken verschleifen | klingt dumpf |
| **Verzögerung** | Laufzeit | kommt später an |
| **Rauschen** (AWGN) | zufällige Störung auf allen Frequenzen | allgemeines Gemurmel |
| **Interferenz** | andere Sender auf derselben oder einer benachbarten Frequenz | jemand anderes ruft gleichzeitig |
| **Reflexion, Mehrwege** | Signal kommt mehrfach und versetzt an | Echo von den Wänden |

**Nicht verwechseln:** Rauschen ist immer da und hat keinen Absender. Interferenz kommt von einem **anderen Sender**, den man finden und verändern kann. Diese Unterscheidung entscheidet später, welche Maßnahme hilft.

### 12.5 Antenne und Frequenzen

- **Antenne:** wandelt eine Welle auf der Leitung in eine Welle im freien Raum um, und umgekehrt. Die einfachste Form ist der **Dipol**: ein Metallstab, in der Mitte unterbrochen und dort angeschlossen.
- **Wellenlänge** λ = c / f: die Strecke, die die Welle während einer Schwingung zurücklegt.
- **Warum hängt die Größe an der Wellenlänge?** Ein Dipol ist etwa **λ/2** lang. Dann passt genau eine halbe Schwingung darauf, er schwingt in Resonanz und strahlt gut ab. Hohe Frequenz → kurze Welle → kleine Antenne.

| Frequenz | λ | Dipol (λ/2) |
|---|---|---|
| 900 MHz | 33 cm | 16,7 cm |
| 3,5 GHz | 8,6 cm | 4,3 cm |
| 26 GHz | 1,2 cm | 0,6 cm |

- Frequenzbereiche vergibt der Staat (in Deutschland die Bundesnetzagentur). Beispiel aus der Folientabelle: Mobiltelefon 860–960 MHz, typische Leistung 5 W.

### 12.6 Zwei Kontrollfragen der Vorlesung *(Antworten ergänzt)*

**Was sind die Nachteile von AM-Radio?** Bei der Amplitudenmodulation steckt die Information in der Stärke des Signals.
- **Störanfällig:** Rauschen, Gewitter und Motoren verändern genau diese Stärke. Man hört sie direkt mit.
- **Schlechter Wirkungsgrad:** Ein großer Teil der Sendeleistung steckt im Träger, der selbst keine Information enthält.
- **Geringe Klangqualität:** Die Kanäle sind schmal, hohe Töne fehlen. Bei FM steckt die Information in der Frequenz, das ist robuster, braucht aber mehr Bandbreite.

**Wie ist ein Lichtwellenleiter aufgebaut?** Von innen nach außen: **Kern** (Glas, hier läuft das Licht) → **Mantel** (Glas mit kleinerem Brechungsindex) → **Schutzbeschichtung** und Außenhülle. Weil der Mantel einen kleineren Brechungsindex hat, wird flach auftreffendes Licht vollständig zurückgeworfen (**Totalreflexion**) und bleibt im Kern.

<details><summary><b>Selbstkontrolle zu 12</b></summary>

1. *Ein Signal enthält Frequenzen bis 15 kHz. Wie schnell muss man abtasten?* Mit mehr als 30 kHz.
2. *Reicht ein Tiefpass nach dem A/D-Wandler gegen Aliasing?* Nein. Die falsche tiefe Frequenz ist dann schon in den Daten.
3. *Warum sind Antennen für 26 GHz so klein?* λ ist nur 1,2 cm, ein Dipol also etwa 6 mm lang.

</details>

---

## 13. Funksystem, Pegel und Hochfrequenz

> **Kurz gesagt:** Ein Mobilfunknetz ist eine Kette vom Handy bis zum Internet. Leistungen rechnet man in Dezibel, weil aus Malnehmen dann Addieren wird.

### 13.1 Die Kette eines Mobilfunksystems

```
UE ──Funk──► RAN ──Backhaul──► Core ──► Datennetz
Handy        Basisstation      Kernnetz   Internet, Firmennetz
```

- **UE** (User Equipment): das Endgerät. **RAN** (Radio Access Network): das Funknetz. **Transport** (Backhaul): Leitung von der Basisstation weg. **Core:** prüft, wer du bist, und leitet die Daten weiter.
- **Merke:** Nur das erste Stück ist Funk. Ist eine Verbindung langsam, kann die Ursache auch dahinter liegen.
- Das Skript betrachtet fünf Ebenen: Physik/HF, Signal und Modulation, Ressourcen (Zeit, Frequenz, Raum), Protokolle, Ende-zu-Ende-Dienst.

**Transceiver** (Sender und Empfänger in einem Gerät):

```
Senden:    Bits → DAC → Mischer (hoch auf Funkfrequenz) → PA (verstärken) → Antenne
Empfangen: Antenne → LNA (rauscharm verstärken) → Mischer (runter) → ADC → Bits
```

Der **LNA** sitzt ganz vorne, weil das Signal dort am schwächsten ist. Rauschen, das er hinzufügt, wird von allen folgenden Stufen mitverstärkt.

**Generationen:** Jede ändert vor allem, **wie sich die Nutzer den Funkkanal teilen**, nicht nur die Spitzenrate.

| Generation | System | Kernidee | Vergleich: viele Gespräche in einem Gebäude |
|---|---|---|---|
| 2G | **GSM** | Zeit und Frequenz geteilt (TDMA/FDMA), Sprache | jeder bekommt einen Raum und eine Uhrzeit |
| 3G | **UMTS** | breitbandiger Codemultiplex (CDMA) | alle im selben Raum, jedes Paar spricht eine andere Sprache |
| 4G | **LTE** | paketorientiert, **OFDMA** | viele kleine Räume, jede Millisekunde neu verteilt |
| 5G | **NR + 5G Core** | flexible Numerologie, Massive MIMO, servicebasierter Core | Raumgröße und Takt einstellbar |
| 6G | IMT-2030 | in Spezifikation (Release 21) | |

### 13.2 Rechnen mit Dezibel

**Warum überhaupt dB?** Zwischen Sender und Empfänger liegen Faktoren wie 1 : 10 000 000 000. In dB ist das einfach −100. Und statt zu multiplizieren, zählt man zusammen.

| | dB | dBm |
|---|---|---|
| Was ist es? | ein **Verhältnis** („zehnmal so viel“) | eine **echte Leistung**, bezogen auf 1 mW |
| Formel | 10 · log₁₀(P₁/P₂) | 10 · log₁₀(P / 1 mW) |
| Vergleich | „20 % Rabatt“ | „50 Euro“ |

**Zwei Werte genügen fürs Kopfrechnen:** +3 dB ≈ **doppelt**, +10 dB = **zehnfach**. Minus bedeutet geteilt.

- 0 dBm = 1 mW, 30 dBm = 1 W.
- **Beispiel:** 37 dBm = 30 + 10 − 3 → 1 W · 10 : 2 = **5 W**. *(ergänzt)*

**Was darf man rechnen?**

| Rechnung | Ergebnis | Beispiel |
|---|---|---|
| dBm + dB | dBm | 30 dBm + 8 dB Gewinn = 38 dBm |
| dBm − dBm | dB | −75 dBm − (−96 dBm) = 21 dB Abstand |
| **dBm + dBm** | **verboten!** | siehe unten |

**Warum ist dBm + dBm verboten?** Addieren in dB heißt Malnehmen in Watt. Zwei Lampen sind aber zusammen *doppelt* so hell und nicht „Lampe mal Lampe“. Also drei Schritte: **in mW umrechnen → addieren → zurück in dBm.**

- Zwei Störer zu je −90 dBm: 10⁻⁹ + 10⁻⁹ = 2 · 10⁻⁹ mW → **−87 dBm** (+3 dB).
- Drei Störer: 3 · 10⁻⁹ mW → **≈ −85,2 dBm** (+4,77 dB).
- Ist ein Störer 10 dB schwächer als der andere, ändert er fast nichts: nur **+0,4 dB**.

### 13.3 Schwingkreis, Güte, Anpassung, Mischer

**Schwingkreis:** Spule und Kondensator schieben Energie hin und her, wie eine Schaukel. Angestoßen schwingt er mit „seiner“ Frequenz. So filtert ein Radio einen Sender heraus.

- **Resonanzfrequenz** f₀ = 1 / (2π√(LC)). Beispiel L = 2 nH, C = 1 pF → **≈ 3,56 GHz**.
- **Güte** Q = ω₀L / R: Wie wenig Energie geht pro Schwingung verloren? **Bandbreite** Δf = f₀ / Q. Beispiel f₀ = 100 MHz, Q = 50 → **2 MHz**.
- **Einschwingzeit** τ = Q / (π f₀) → **≈ 159 ns** im Beispiel. Nach τ sind noch 36,8 % der Amplitude bzw. 13,5 % der Energie übrig.

| Güte | Filter | Reaktion | Gefahr |
|---|---|---|---|
| hoch | schmal, trennt gut | träge, schwingt lange nach | Symbole verschmieren ineinander (ISI) |
| niedrig | breit | schnell | lässt Nachbarsender durch |

**Zielkonflikt:** Doppelte Güte halbiert die Bandbreite, verdoppelt aber die Einschwingzeit.

**Anpassung:** Trifft eine Welle auf einen anderen Widerstand, wird ein Teil zurückgeworfen, wie Licht an einer Fensterscheibe. Reflexionsfaktor Γ = (Z_L − Z₀) / (Z_L + Z₀). Beispiel 100 Ω an 50 Ω → **Γ = 1/3**, reflektierte Leistung |Γ|² = **11,1 %**. Bei gleichen Widerständen ist Γ = 0, es geht nichts verloren.

**Mischer:** verschiebt ein Signal auf eine andere Frequenz. Er multipliziert es mit einem Lokaloszillator (LO), dabei entstehen **Summe und Differenz**: 3,5 GHz mit LO 3,4 GHz → **100 MHz** (gewünschte Zwischenfrequenz) und **6,9 GHz** (wird weggefiltert). Man macht das, weil sich niedrige Frequenzen leichter filtern und digitalisieren lassen.

Hohe QAM-Ordnungen brauchen **lineare** Verstärker und Filter mit wenig Verzerrung (siehe EVM, 15.3).

<details><summary><b>Selbstkontrolle zu 13</b></summary>

1. *Wie viel Watt sind 33 dBm?* 30 + 3 → 1 W · 2 = 2 W.
2. *Zwei Störer, −80 dBm und −90 dBm. Summe?* Etwa −79,6 dBm: Der schwächere bringt nur 0,4 dB.
3. *Was ist −60 dBm minus −80 dBm?* 20 dB, also ein Verhältnis von 100 und keine Leistung.

</details>

---

## 14. Kanal, Linkbudget und Kapazität

> **Kurz gesagt:** Das Linkbudget ist eine Haushaltsrechnung: Startleistung plus Gewinne minus Verluste ergibt, was ankommt. Ob das reicht, entscheidet der Abstand zu Rauschen und Störern. Dieser Abstand bestimmt auch, wie viele Daten durchpassen.

### 14.1 Freiraumdämpfung

Ein Sender verteilt seine Leistung wie ein aufgeblasener Luftballon auf eine immer größere Fläche. Bei doppelter Entfernung ist die Fläche viermal so groß, es kommt also nur noch ein Viertel an: **−6 dB**.

FSPL [dB] = 20 · log₁₀(d / km) + 20 · log₁₀(f / MHz) + 32,45 (Einheiten beachten: **km** und **MHz**)

- Doppelte Entfernung → +6 dB. Doppelte Frequenz → +6 dB. Zehnfache Entfernung → +20 dB.
- Beispiel d = 1 km: 700 MHz → **89,35 dB**, 3,5 GHz → **103,33 dB**.
- **Folge:** Niedrige Frequenzen reichen weiter (Fläche), bei hohen gibt es mehr Bandbreite (Kapazität).
- **Gilt nur** bei freier Sicht. Wände, Bäume und Menschen kommen als zusätzliche Verluste dazu.

### 14.2 Linkbudget

**In vier Schritten** (die Zahlen sind das Skriptbeispiel):

| Schritt | Formel | Beispiel |
|---|---|---|
| **1. Was kommt an?** | P_RX = P_TX + G_TX + G_RX − L_Pfad − L_sonst | 30 + 8 + 0 − 110 − 3 = **−75 dBm** |
| **2. Wie laut ist das Rauschen?** | N = −174 dBm/Hz + 10 · log₁₀(B / Hz) + NF | −174 + 73 + 5 = **−96 dBm** |
| **3. Wie groß ist der Abstand?** | SNR = P_RX − N | −75 − (−96) = **21 dB** |
| **4. Reicht das?** | Reserve = SNR − SNR_erforderlich | 21 − 10 = **11 dB** |

Gegeben waren: P_TX = 30 dBm, Antennengewinne 8 dBi und 0 dBi, Pfadverlust 110 dB, sonstige Verluste 3 dB, B = 20 MHz, NF = 5 dB, SNR_erf = 10 dB.

**Die Teile der Rauschformel:**
- **−174 dBm/Hz:** Wärmerauschen pro Hertz bei Raumtemperatur. Das gibt es immer.
- **10 · log₁₀(B):** Wer mehr Bandbreite öffnet, lässt mehr Rauschen herein. Wie ein breiteres Fenster zur Straße.
- **NF** (Rauschzahl): Was der Empfänger selbst dazurauscht.

**Wozu Reserve?** Das Ergebnis gilt für ruhige Verhältnisse und ohne Störer. Eine Hand am Handy, ein Lkw oder Fading (14.4) kosten schnell mehrere dB.

**dB in Entfernung umrechnen:** d_neu = d · 10^(ΔdB / 20). Sind 6 dB übrig, geht es doppelt so weit. Fehlen 6 dB, muss man auf die halbe Entfernung heran.

**SINR** (Signal to Interference plus Noise Ratio) = S / (I + N) zählt zusätzlich die Störer. I und N vorher **linear** addieren (13.2).

| Was ist größer? | Man sagt | Was hilft? |
|---|---|---|
| N viel größer als I | **rauschbegrenzt** | mehr Leistung, bessere Antenne, näher heran |
| I viel größer als N | **interferenzbegrenzt** | Störer verringern. Mehr Leistung stört nur die Nachbarn |

Im Mobilfunk begrenzt oft die Interferenz. Auf einer Party bringt es nichts, wenn alle lauter reden.

### 14.3 Shannon-Kapazität

**Frage:** Wie viele Bit pro Sekunde passen höchstens fehlerfrei durch einen Kanal?

C = B · log₂(1 + SNR), SNR **linear** einsetzen: SNR_lin = 10^(SNR_dB / 10)

Vergleich mit einer Straße: **B** ist die Zahl der Spuren, das **SNR** sagt, wie dicht man auf jeder Spur fahren kann. Mehr Spuren bringen direkt mehr, ein besseres SNR wegen des Logarithmus immer weniger.

**Shannon ist eine Obergrenze, kein Bauplan.** Ein echtes Verfahren liegt darunter. Vergleichen muss man mit der **Informationsrate**, also vor der Kanalcodierung.

**Bandbreite verdoppeln bei SNR = 10 dB (linear 10):**

| | Fall A: SNR bleibt gleich | Fall B: Gesamtleistung bleibt gleich |
|---|---|---|
| Was passiert? | Leistung wächst mit | dieselbe Leistung, doppeltes Rauschen |
| SNR neu | 10 | 5 |
| Kapazität | **×2** | 2 · log₂6 / log₂11 = 5,17 / 3,46 ≈ **×1,49 (+49,4 %)** |

Fall B ist wie Butter auf einem doppelt so großen Brot: mehr Fläche, aber dünner bestrichen.

**Uplink-Engpass:** Das Handy hat eine feste Sendeleistung. Verbreitert es von 20 auf 100 MHz, sinkt das SNR um 10 · log₁₀(5) ≈ **7 dB**. Die Gesamtrate kann trotzdem steigen; SNR und Gesamtrate sind verschiedene Größen.

### 14.4 Mehrwegeausbreitung und Mobilität

Das Signal kommt direkt **und** als Echo über Wände und Böden an. Daraus entstehen drei verschiedene Probleme:

**1. Fading: Die Wege löschen sich aus oder verstärken sich.** Trifft Berg auf Berg, wird das Signal stärker. Trifft Berg auf Tal, ist es weg. Bei zwei gleich starken Wegen:

| Umweg | Wirkung | Leistung |
|---|---|---|
| 0 oder λ | Berg auf Berg | ×4 (+6 dB) |
| λ/4 oder ¾ λ | dazwischen | ×2 (+3 dB) |
| λ/2 | Berg auf Tal | 0 |

Bei 3,5 GHz ist λ/2 nur 4,3 cm. Ein kleiner Schritt entscheidet also über Empfang oder Funkloch. **Hilfe:** Reserve, Diversität (mehrere Antennen, Frequenzen, Zeitpunkte) und Codierung.

**2. Delay Spread: Die Echos kommen spät.** Ein spätes Echo fällt in das nächste Symbol. Maß dafür ist die Verzögerungsspreizung, also der Zeitabstand zwischen erstem und letztem Echo. Ein Umweg von 300 m kostet 1 µs.

**3. Doppler: Sender oder Empfänger bewegen sich.** Wie bei der Sirene eines vorbeifahrenden Krankenwagens verschiebt sich die Frequenz: f_D = v/λ · cos θ. Maximal (direkt aufeinander zu) ist f_D = v/c · f. Der Kanal ändert sich dann schnell.

| Problem | Folge | Fachwort | Piloten (bekannte Testsymbole) |
|---|---|---|---|
| großer **Delay Spread** | benachbarte Frequenzen werden verschieden stark gedämpft | **frequenzselektiv**, kleine **Kohärenzbandbreite** (B_c ≈ 1/Delay Spread) | dicht in **Frequenzrichtung** |
| großer **Doppler** | Kanal sieht kurz darauf schon anders aus | kurze **Kohärenzzeit** | dicht in **Zeitrichtung** |

**Eselsbrücke:** Man misst dort oft nach, wo sich der Kanal schnell ändert.

<details><summary><b>Selbstkontrolle zu 14</b></summary>

1. *Es kommen −88 dBm an, das Rauschen liegt bei −100 dBm, nötig sind 15 dB. Reicht es?* Nein. SNR = 12 dB, es fehlen 3 dB.
2. *Auf welche Entfernung müsste man statt 400 m heran?* 400 · 10^(−3/20) ≈ 283 m.
3. *SNR = 20 dB. Was setzt man bei Shannon ein?* 100, nicht 20.
4. *Ein Zug fährt schnell durch flaches Land. Delay Spread oder Doppler?* Doppler. Also Piloten dicht in Zeitrichtung.

</details>

---

## 15. Modulation, Empfänger und Fehlerschutz

> **Kurz gesagt:** Bits werden zu Symbolen verpackt. Viele Bits pro Symbol sind schnell, aber empfindlich. Zusätzliche Prüfbits und Wiederholungen fangen Fehler auf. Die Basisstation stellt das laufend passend zum Empfang ein.

### 15.1 I/Q und QAM

**I und Q:** Amplitude und Phase einer Schwingung lassen sich als Punkt auf einer Karte zeichnen. I ist die waagerechte, Q die senkrechte Koordinate. Man schreibt den Punkt als komplexe Zahl I + jQ. Abstand vom Mittelpunkt = Amplitude, Winkel = Phase.

**QAM** legt auf dieser Karte feste Punkte fest. Jeder Punkt steht für eine Bitfolge, der Sender funkt „Punkt Nr. 6“. Der Empfänger sucht den nächstgelegenen Punkt.

| Verfahren | QPSK | 16-QAM | 64-QAM | 256-QAM | 1024-QAM |
|---|---|---|---|---|---|
| Bit je Symbol = log₂(M) | 2 | 4 | 6 | 8 | 10 |

**Mehr Punkte bedeuten mehr Bit, aber engere Abstände.** Rauschen verschiebt den Punkt dann schneller in das Feld des Nachbarn. Deshalb braucht eine höhere QAM mehr SNR.

Die 16 Punkte mit ihren Bits (erst zwei für I, dann zwei für Q):

```
 Q
+3 │ 0010   0110   1110   1010
+1 │ 0011   0111   1111   1011
−1 │ 0001   0101   1101   1001
−3 │ 0000   0100   1100   1000
   └──────────────────────────── I
      −3     −1     +1     +3
```

- **Gray-Mapping:** Benachbarte Punkte unterscheiden sich in nur **einem** Bit. Landet der Empfänger beim Nachbarn, ist nur ein Bit falsch statt mehrerer. Pro Achse: 00 → −3, 01 → −1, 11 → +1, 10 → +3.
- **Normierung:** Damit alle Verfahren im Mittel gleich viel Energie brauchen, teilt man durch √10 (16-QAM) bzw. √42 (64-QAM).
  - Beispiel **0110** → I = −1 (01), Q = +3 (10) → s = (−1 + 3j)/√10, Phase ≈ **108,4°**, Energie (1 + 9)/10 = 1.
  - **Kleinster Punktabstand:** 16-QAM 2/√10 ≈ **0,632**, 64-QAM 2/√42 ≈ **0,309**, also etwa halb so groß.
- **Code-Rate R:** Anteil echter Daten. Bei R = ¾ sind von vier Bit drei Nutzdaten und eines Fehlerschutz. **Informationsbit pro Symbol = log₂(M) · R.**
- **16-QAM mit R = ¾ und 64-QAM mit R = ½** liefern beide **3 Informationsbit pro Symbol**. Wer gewinnt, entscheiden Fehlerrate und Wiederholungen, nicht die Punktezahl.

### 15.2 Pulsformung und ISI

- **Intersymbolinterferenz (ISI):** Symbole laufen ineinander, wie bei jemandem, der zu schnell in einem halligen Raum spricht.
- **Nyquist-Kriterium für ISI-Freiheit:** Jeder Impuls darf ausschwingen, muss aber genau dann null sein, wenn die anderen Symbole abgelesen werden. *Nicht verwechseln mit dem Abtasttheorem!*
- **Raised-Cosine-Filter** mit Roll-off α: belegte Bandbreite **B = Symbolrate · (1 + α)**.

| α | Bandbreite | Impuls |
|---|---|---|
| klein | spart Bandbreite | klingt lange nach, empfindlich bei Timingfehlern |
| groß | braucht mehr | klingt schnell ab, robust |

**Rechenkette Daten → Bandbreite:** Informationsrate : (log₂M · R) = Symbolrate, dann · (1 + α) = Bandbreite. Ein vollständiges Beispiel steht in 18.1 (A2).

### 15.3 Empfänger

- **EVM** (Error Vector Magnitude): Wie weit liegen die empfangenen Punkte von den idealen entfernt? Ein Maß für alles zusammen: Rauschen, Verzerrung, Phasenrauschen.
- **Matched Filter:** Empfangsfilter in genau der Form des Sendeimpulses, wie eine Schablone. Es holt das größtmögliche SNR zum Ablesezeitpunkt heraus.
- **LLR** (Log-Likelihood Ratio, Soft-Information): Der Empfänger sagt nicht nur „0“, sondern auch, **wie sicher** er ist. Das Vorzeichen ist die Entscheidung, der Betrag die Sicherheit. Der Decoder kann unsichere Bits dann eher korrigieren.
  - ln(P(Bit = 0)/P(Bit = 1)). Bei BPSK in AWGN gilt LLR = 2r/σ². Beispiel LLR = 3 → P(Bit = 0) = 1/(1 + e⁻³) ≈ **95,3 %**.

### 15.4 Fehlerschutz

**So läuft eine Übertragung ab:**

1. Der Sender hängt eine Prüfsumme an (**CRC**) und fügt Redundanz hinzu (**Kanalcodierung**).
2. Der Empfänger korrigiert mit der Redundanz, was er kann.
3. Die CRC zeigt, ob jetzt alles stimmt. Ja → **ACK**. Nein → **NACK**.
4. Bei NACK schickt der Sender noch einmal. Der Empfänger wirft den kaputten ersten Versuch **nicht** weg, sondern kombiniert beide. Das ist **HARQ mit Soft Combining**. Wie bei zwei undeutlichen Fotos desselben Zettels: Zusammen kann man ihn lesen.

| Begriff | Bedeutung |
|---|---|
| **Kanalcodierung** | korrigiert Fehler. LTE: **Turbo-Codes** (Daten). NR: **LDPC** (Daten) und **Polar-Codes** (Steuerkanäle) |
| **CRC** | erkennt Fehler, korrigiert aber nicht |
| **BLER** | Block Error Rate, Anteil fehlerhafter Blöcke (typisches Ziel ca. 10 % bei der ersten Übertragung) |
| **HARQ** (Hybrid ARQ) | Wiederholung plus Soft Combining. **Chase Combining:** dasselbe noch einmal. **Incremental Redundancy:** andere Prüfbits |
| **CQI und AMC** | Das Gerät meldet die Kanalqualität (CQI). Die Basisstation wählt dazu **Modulation und Code-Rate (MCS)** |

**AMC im Alltag:** Bei guter Sicht fährst du schnell (256-QAM, wenig Schutz), bei Nebel langsam (QPSK, viel Schutz).

**Warum 10 % Fehler als Ziel?** Wer nie Fehler macht, sendet zu vorsichtig und verschenkt Rate. Einzelne Wiederholungen sind billiger.

**Wiederholungen und Goodput:** Fehlerwahrscheinlichkeit p = 0,1 pro Versuch, unabhängig → im Mittel **1/(1 − p) ≈ 1,11 Versuche**, Goodput **90 %** der idealen Rate. **Goodput** ist das, was fehlerfrei ankommt.

**AMC-Vergleich** (Lehrmodell): log₂M · R · (1 − BLER)

| | 16-QAM, R = 0,75, BLER 0,10 | 64-QAM, R = 0,5, BLER 0,20 |
|---|---|---|
| effektive Bit je Symbol | 4 · 0,75 · 0,9 = **2,7** | 6 · 0,5 · 0,8 = **2,4** |

Hier gewinnt die **niedrigere** Modulation.

<details><summary><b>Selbstkontrolle zu 15</b></summary>

1. *Wie viele Informationsbit trägt ein 64-QAM-Symbol bei R = ¾?* 6 · 0,75 = 4,5.
2. *1,8 Mbit/s mit 16-QAM, R = ¾, α = 0,2. Welche Bandbreite?* 1,8 : 3 = 0,6 Msym/s, · 1,2 = 720 kHz.
3. *Unterschied zwischen CRC und Kanalcode?* CRC erkennt Fehler, der Kanalcode korrigiert sie.
4. *Was ist an HARQ besser als einfaches Wiederholen?* Auch der fehlerhafte erste Versuch wird mitgenutzt.

</details>

---

## 16. OFDM, OFDMA und MIMO

> **Kurz gesagt:** OFDM schickt Daten nicht schnell hintereinander, sondern langsam nebeneinander auf vielen schmalen Unterträgern. So stören Echos kaum. OFDMA verteilt diese Unterträger an die Nutzer. MIMO nutzt zusätzlich mehrere Antennen.

### 16.1 OFDM (Orthogonal Frequency Division Multiplexing)

**Das Problem:** Bei hoher Datenrate ist ein einzelnes Symbol sehr kurz. Ein Echo, das 2 µs später kommt, überdeckt dann viele folgende Symbole.

**Die Lösung:** Statt eines Sportwagens, der tausendmal fährt, schickt man tausend Lkw gleichzeitig und langsam. Jedes Symbol dauert lange, und 2 µs Echo fallen kaum noch ins Gewicht.

| | ein schneller Träger | OFDM |
|---|---|---|
| Symboldauer | sehr kurz | lang (66,7 µs bei 15 kHz) |
| Echo von 2 µs | trifft viele Symbole | trifft nur den Anfang eines Symbols |
| Kanal | je nach Frequenz stark verschieden | pro Unterträger fast konstant („flach“) |
| Entzerren | aufwendig | eine Division je Unterträger |

**Orthogonalität:** Die Unterträger überlappen sich und stören sich trotzdem nicht, wenn ihr Abstand genau **Δf = 1/T_u** ist (T_u = Nutzsymboldauer). Am Maximum jedes Trägers haben alle anderen eine Nullstelle. Der Empfänger misst also genau dort, wo die anderen gerade schweigen.

**Umsetzung:** Der Sender berechnet die Summe aller Unterträger mit der **IFFT**, der Empfänger zerlegt sie mit der **FFT** wieder. Beispiel: IFFT von [1, 1, −1, −1] (mit Faktor 1/N) = [0, (1+j)/2, 0, (1−j)/2].

**Zyklisches Präfix (CP):** Man kopiert das Ende des Symbols und hängt es vorne an. Das ist ein Puffer für Echos:

```
         ┌────┬──────────────────┬────┐
gesendet │ CP │   Nutzteil       │Ende│      CP = Kopie von „Ende“
         └────┴──────────────────┴────┘
           ▲
           hier läuft das Echo des vorigen Symbols aus. Der Empfänger wirft das CP weg.
```

- **Warum eine Kopie und keine Pause?** Eine Pause würde zwar auch das alte Symbol abklingen lassen. Mit der Kopie sieht der Empfänger aber auch beim verspäteten Echo immer ganze Schwingungen, und die Unterträger bleiben orthogonal.
- **Mathematisch:** Die lineare Faltung mit dem Kanal wird zur **zirkulären**. Pro Unterträger gilt dann einfach **Y = H · X + N**.
- **Entzerren:** **Zero Forcing** teilt durch den Kanal (X̂ = Y/H), verstärkt aber bei kleinem |H| das Rauschen. **MMSE** berücksichtigt das Rauschen.
- **Länge:** mindestens so lang wie das späteste Echo (≥ L_h − 1 Samples), sonst so kurz wie möglich, denn das CP trägt keine neuen Daten.
- **Overhead:** T_Symbol = T_Nutz + T_CP. Beispiel 1024 Nutz- und 72 CP-Samples → **6,57 %** der Gesamtzeit (72/1096) bzw. **7,03 %** bezogen auf die Nutzzeit (72/1024).
- **Zu kurzes CP** (Labor): Echo nach 8 Samples → 9 Taps → CP ≥ 8 Samples nötig. CP = 0 oder 4 reicht nicht (ISI), CP = 16 schon.

**Schwächen von OFDM:**
- Hohe **PAPR** (Spitzen- zu Mittelleistung): Schwingen viele Träger zufällig gleichzeitig nach oben, entsteht eine hohe Spitze. Der Verstärker muss darauf ausgelegt sein.
- Empfindlich gegen **Frequenzversatz (CFO)**: Dann misst der Empfänger knapp neben der Nullstelle der anderen Träger. Es entsteht **ICI**.

**ISI oder ICI?** I**S**I = **S**ymbole stören sich (zeitlich, durch Echos). I**C**I = **C**arrier, also Unterträger stören sich (Frequenzversatz, Doppler). Das CP hilft gegen Echos, nicht gegen Frequenzversatz und Doppler.

### 16.2 OFDMA und Ressourcen

**OFDM** ist das Übertragungsverfahren. **OFDMA** verteilt die Unterträger und Zeitschlitze an **mehrere Nutzer**. Stell dir eine Tabelle vor: Zeilen sind Unterträger, Spalten sind Symbole.

- **Resource Element (RE):** ein Kästchen, also ein Unterträger in einem OFDM-Symbol.
- **Resource Block (RB):** **12 Unterträger** × ein Slot. Kleiner wird nicht verteilt.

**Datenrate durch Zählen:** Kästchen zählen · Bit je Kästchen : Zeit.
- 10 RB × 12 Unterträger × 12 Datensymbole = **1440 RE**. 16-QAM mit R = ¾ → 3 Bit je RE → **4320 Bit pro ms = 4,32 Mbit/s**.
- **Runden:** Ein Paket braucht ganze RB → **aufrunden**. In einen Slot passen nur ganze Pakete → **abrunden**.

**Weitere Begriffe:**
- **Piloten / Referenzsignale:** Symbole, die der Empfänger schon kennt. Aus der Abweichung berechnet er den Kanal. Dichte siehe 14.4.
- **Timing Advance:** Ein weit entferntes Gerät sendet etwas früher, damit alle Uplink-Signale gleichzeitig ankommen.
- **Uplink:** **DFT-s-OFDM** (= SC-FDMA in LTE) senkt die PAPR und schont so den Akku.

**Scheduler:** Er entscheidet, wer welche RB bekommt.

| Strategie | Wer ist dran? | Nachteil |
|---|---|---|
| **Max Rate** | wer gerade den besten Kanal hat | unfair, Nutzer am Zellrand verhungern |
| **Round Robin** | reihum, gleiche Zeit für alle | ignoriert die Kanalqualität |
| **Proportional Fair** | wer es gerade *für seine Verhältnisse* gut hat (aktuelle Rate : bisheriger Durchschnitt) | Kompromiss, Standard in der Praxis |

Beispiel: A erreicht [6, 2], B erreicht [4, 5] Mbit/s auf RB 1 und 2. Größte Summe: RB1 → A, RB2 → B = **11 Mbit/s**. Muss A mindestens 8 Mbit/s bekommen, braucht A beide RB → Summe nur **8 Mbit/s**. Fairness kostet Summenrate.

**Duplex:** Wie trennt man Senden und Empfangen?

| | **FDD** | **TDD** |
|---|---|---|
| Prinzip | zwei Frequenzen, gleichzeitig | eine Frequenz, abwechselnd |
| Vergleich | zweispurige Straße | Engstelle mit Ampel |
| Vorteil | keine Wartezeit | Verhältnis von Up- und Downlink einstellbar, Kanal in beide Richtungen gleich (Reziprozität) |
| Einsatz | viele Bänder unter 3 GHz | 5G um 3,5 GHz, Campusnetze |

### 16.3 MIMO (Multiple Input, Multiple Output)

Mehrere Antennen an Sender und Empfänger kann man **unterschiedlich** nutzen:

| Nutzen | Prinzip | Gewinn | Vergleich |
|---|---|---|---|
| **Diversität** | dieselben Daten über unabhängige Wege | Zuverlässigkeit gegen Fading | denselben Brief zweimal schicken |
| **Beamforming** | Antennenarray (Abstand λ/2) bündelt die Energie in eine Richtung | mehr SNR, weniger Interferenz | Taschenlampe statt Glühbirne |
| **Spatial Multiplexing** | mehrere **Layers** (Datenströme) auf derselben Frequenz | mehr Datenrate | zwei verschiedene Briefe gleichzeitig |
| **MU-MIMO** | mehrere Nutzer gleichzeitig, räumlich getrennt | mehr Nutzer | zwei Taschenlampen in zwei Richtungen |

**Warum bedeuten vier Antennen nicht vier Layers?** Die Ströme lassen sich nur trennen, wenn sie auf **verschiedenen Wegen** ankommen. Bei freier Sicht ohne Echos sehen alle Antennen fast dasselbe. Dann ist der **Rang** 1, trotz hohem Pegel. Ausgerechnet Reflexionen helfen hier. Es gilt: Layers ≤ min(Sende-, Empfangsantennen) und ≤ Rang.

**Mathematik dahinter:**
- Die Kanalmatrix **H** beschreibt, wie jede Sendeantenne bei jeder Empfangsantenne ankommt. Bei zwei Antennen ist das ein Gleichungssystem mit zwei Unbekannten. Lösbar ist es nur, wenn det(H) ≠ 0. Beim Auflösen wird auch das Rauschen verstärkt.
- **SVD** H = U Σ Vᴴ zerlegt den Kanal in unabhängige Teilkanäle (**Eigenmoden**): V präcodiert beim Sender, Uᴴ kombiniert beim Empfänger, die Singulärwerte geben die Stärke der Teilkanäle an.
- **Kapazitätsbeispiel:** Zwei orthogonale Einheitskanäle, Gesamt-SNR 10, gleichmäßig verteilt → 2 · log₂(1 + 5) ≈ **5,17 bit/s/Hz**. Ein Kanal: log₂(11) ≈ **3,46 bit/s/Hz**.
- **Rückmeldung des Geräts (CSI):** **RI** (Wie viele Layers gehen?), **PMI** (Welche Vorcodierung passt?), **CQI** (Wie gut ist der Kanal?).

<details><summary><b>Selbstkontrolle zu 16</b></summary>

1. *Das späteste Echo kommt 20 Samples verzögert. Reicht ein CP von 16?* Nein, es entsteht ISI.
2. *Die Verbindung ist in einem schnellen Zug gestört. Hilft ein längeres CP?* Nein. Doppler verursacht ICI; hier hilft ein größerer Unterträgerabstand.
3. *20 RB, 12 Datensymbole, QPSK mit R = ½, Slot 0,5 ms. Rate?* 20 · 12 · 12 = 2880 RE, · 1 Bit = 2880 Bit je 0,5 ms = 5,76 Mbit/s.
4. *Ein Gerät am Zellrand hat schlechten Empfang. Multiplexing oder Beamforming?* Beamforming, denn es fehlt SNR und nicht an Strömen.

</details>

---

## 17. LTE, 5G NR, 5G Core und 6G

> **Kurz gesagt:** LTE und 5G nutzen beide OFDM. Neu bei 5G sind ein einstellbarer Unterträgerabstand und ein Kernnetz aus einzelnen Softwarediensten, das sich nah an den Nutzer verlegen lässt.

### 17.1 LTE (4G)

**Architektur:** Steuerung und Nutzdaten laufen über verschiedene Knoten.

```
              ┌── MME ── HSS          Steuerung: Wer bist du, wo bist du?
UE ── eNB ────┤
              └── S-GW ── P-GW ── Internet     Nutzdaten
```

| Knoten | Aufgabe |
|---|---|
| **eNB** (eNodeB) | Basisstation |
| **MME** (Mobility Management Entity) | Signalisierung, Mobilität |
| **S-GW** (Serving Gateway) | leitet Nutzdaten weiter |
| **P-GW** (PDN Gateway) | Übergang ins Internet, vergibt die IP-Adresse |
| **HSS** (Home Subscriber Server) | Teilnehmerdaten |

MME, S-GW, P-GW und HSS bilden zusammen das Kernnetz **EPC**.

**Zeit und Frequenz:**
- Rahmen 10 ms → Subrahmen 1 ms → Slot 0,5 ms mit **7 OFDM-Symbolen** (normales CP). Δf = 15 kHz.
- **20 MHz** = **100 RB = 1200 Unterträger**, FFT-Größe 2048, Abtastrate **30,72 MS/s**.
- **Downlink OFDMA, Uplink SC-FDMA**.

**Was passiert beim Einschalten?** Das Gerät sucht den Takt der Zelle (**Synchronisation**) → liest, wie die Zelle eingestellt ist (**MIB/SIB**) → meldet sich (**RACH**) → bekommt eine Funkverbindung (**RRC**) → meldet sich beim Kernnetz an (**NAS**).

**Protokollstapel (Nutzebene)**, von oben nach unten:

| Schicht | Aufgabe |
|---|---|
| **PDCP** | Verschlüsselung, Header-Kompression |
| **RLC** | Segmentierung, ARQ |
| **MAC** | Scheduling, HARQ |
| **PHY** | Funkübertragung |

- **Bearer** mit **QCI** (QoS Class Identifier) legen die Dienstgüte fest.
- **Handover** (Zellwechsel): Messung → Entscheidung → Vorbereitung → Ausführung.
- **Carrier Aggregation:** mehrere Träger, **ein** Scheduler. **Dual Connectivity:** **zwei** Basisstationen.

**Datenrate Schritt für Schritt:** 1200 Unterträger × 14 000 Symbole/s × 6 Bit (64-QAM) × 2 Layers = **201,6 Mbit/s** roh. Mit Code-Rate 0,75 und 80 % Datenressourcen: **120,96 Mbit/s**; mit 1 Layer **60,48 Mbit/s**. Das ist ein Budget, keine gemessene IP-Datenrate.

**Diagnose „volle Balken, trotzdem langsam“:** RSRP (Signalstärke) allein erklärt nichts. Der Reihe nach prüfen:

1. SINR und BLER: Stört jemand?
2. MCS, Layers und RB-Zuweisung: Bekomme ich zu wenig Ressourcen, z. B. weil die Zelle voll ist?
3. RTT und Verlust: Liegt der Engpass hinter dem Funk?

### 17.2 5G NR (New Radio)

**Numerologie:** LTE hat immer 15 kHz Unterträgerabstand. 5G kann ihn verdoppeln, so oft wie nötig: **Δf = 15 kHz · 2^μ**, **Slotdauer = 1 ms / 2^μ**, immer **14 Symbole pro Slot**.

| μ | Δf | Slotdauer | mittleres CP | typisch |
|---|---|---|---|---|
| 0 | 15 kHz | 1 ms | 4,76 µs | FR1, wie LTE |
| 1 | 30 kHz | 0,5 ms | 2,38 µs | FR1, z. B. 3,5 GHz |
| 2 | 60 kHz | 0,25 ms | 1,19 µs | FR1/FR2 |
| 3 | 120 kHz | 0,125 ms | 0,60 µs | FR2 (mmWave) |

**Der Zielkonflikt:** Verdoppelt man Δf, halbieren sich Symbol, Slot und CP.

| Großes Δf ist gut gegen … | Kleines Δf ist gut gegen … |
|---|---|
| Doppler und Phasenrauschen: Die Träger liegen weiter auseinander | lange Echos: Das CP ist länger |

**So wählst du μ:** Der Doppler sagt, wie groß Δf **mindestens** sein muss. Die Echos sagen, wie groß es **höchstens** sein darf. Beispiel in 18.1 (A3).

**Häufiger Irrtum:** Ein größeres Δf macht **nicht schneller**. Die Slots sind halb so lang, dafür passen in dieselbe Bandbreite nur halb so viele RB. Das gleicht sich aus.

**Frequenzen und Bandbreite:**
- **FR1** 410 MHz–7,125 GHz; **FR2-1** 24,25–52,6 GHz; **FR2-2** 52,6–71 GHz.
- 273 RB × 12 × 30 kHz = **98,28 MHz** (passt in einen 100-MHz-Kanal, der Rest ist Schutzabstand).
- **Datenrate:** 273 RB × 12 × 12 Datensymbole pro 0,5 ms × 8 Bit (256-QAM) × 0,75 × 2 Layers × 0,9 → **≈ 849,1 Mbit/s** (vor TBS-Quantisierung und höheren Protokollen).

**Zugang und Kanäle:**

| Begriff | Bedeutung |
|---|---|
| **SSB** (Synchronization Signal Block) | Leuchtfeuer der Zelle: 4 Symbole × 240 Unterträger, nacheinander in alle Richtungen (Beam-Sweeping) |
| **RACH** | Anmeldung in 4 Schritten: Msg1 „Hallo“ (Präambel) → Msg2 Antwort (Random Access Response) → Msg3 Anfrage → Msg4 Konfliktauflösung, falls zwei gleichzeitig gerufen haben |
| **DM-RS, CSI-RS, PT-RS** | Referenzsignale für Demodulation, Kanalmessung und Phasenrauschen (wichtig in FR2) |
| **CORESET → PDCCH → DCI** | Steuerbereich → Steuerkanal → Inhalt: „Deine Daten liegen in diesen RB“ |
| **PDSCH / PUSCH** | Datenkanal im Downlink / Uplink |
| **BWP** (Bandwidth Part) | Das Gerät nutzt nur einen Teil der Bandbreite und spart Energie |

**Latenz:** Man zählt alle Stationen zusammen und verbessert die **größte vermeidbare**.

| Anteil | vorher | Funkzeit halbiert | Transport verkürzt |
|---|---|---|---|
| Funk | 0,5 | **0,25** | 0,5 |
| Scheduling | 2 | 2 | 2 |
| RAN-Verarbeitung | 1,5 | 1,5 | 1,5 |
| Transport | 8 | 8 | **2** |
| Anwendung | 8 | 8 | 8 |
| **Summe** | **20 ms** | **19,75 ms (−1,25 %)** | **14 ms (−30 %)** |

Ein kurzer Slot allein hilft also wenig. Es ist wie bei einer Bahnreise: Den Weg zum Gleis zu halbieren bringt kaum etwas, wenn die Fahrt vier Stunden dauert.

### 17.3 5G Core und Betrieb

**NSA oder SA?**

| | **Non-Standalone (NSA)** | **Standalone (SA)** |
|---|---|---|
| Funk | 5G **plus LTE als Anker** (**EN-DC**, E-UTRA-NR Dual Connectivity) | nur 5G nötig |
| Kernnetz | alter LTE-Core (EPC) | eigener **5G Core (5GC)** |
| Vorteil | schnell eingeführt, mehr Datenrate | Slicing, lokale UPF, volle 5G-Funktionen |

**Servicebasierte Architektur (SBA):** Das Kernnetz besteht aus einzelnen Softwarediensten, die sich über HTTP/REST-Schnittstellen (beschrieben mit OpenAPI) aufrufen, wie Microservices. Steuerung und Nutzdaten sind getrennt (**CUPS**, Control/User Plane Separation).

| Funktion | Aufgabe | Vergleich: Firmengebäude | bei LTE etwa |
|---|---|---|---|
| **AMF** (Access and Mobility Management Function) | Zugang, Registrierung, Mobilität | Empfang | MME |
| **SMF** (Session Management Function) | PDU-Sitzungen verwalten | bucht Räume und Wege | MME, Gateways |
| **UPF** (User Plane Function) | Nutzdaten weiterleiten | die Tür, durch die alles geht | S-GW, P-GW |
| **UDM** / **AUSF** (Unified Data Management / Authentication Server Function) | Teilnehmerdaten, Authentisierung | Personalakte, Ausweiskontrolle | HSS |
| **PCF** (Policy Control Function) | Richtlinien, QoS | Hausordnung | |
| **NRF** (Network Repository Function) | Funktionen finden (Discovery) | Telefonliste | |

**Weg der Daten:** UE → gNB → **UPF** → Datennetz. AMF und SMF sehen keine Nutzdaten.

- **Registrierung ≠ Datenverbindung:** Nach der Registrierung bist du im Gebäude, aber noch in keinem Raum. Erst eine **PDU-Sitzung** gibt Zugang zu einem Datennetz.
- **QoS:** Eine PDU-Sitzung enthält mehrere **QoS-Flows** (Kennung **QFI**, Eigenschaften über **5QI**). So kann ein Videoanruf Vorrang vor einem Download haben. **SDAP** ordnet die QoS-Flows den **DRB** (Data Radio Bearer) zu. Kette: Dienstanforderung → QoS-Flow → DRB → Funkressourcen.
- **Network Slicing:** mehrere logische Netze auf derselben Technik, z. B. Slice A für Maschinen, Slice B für Breitband. **Ein Slice-Name reserviert noch keine Funkkapazität.** Isolation, Zulassung und Überwachung muss man technisch umsetzen. Ein Schild „Busspur“ hilft nur, wenn sich jemand daran hält.
- **Edge Computing / lokale UPF:** Steht die UPF am Standort, müssen die Daten nicht erst zum fernen Rechenzentrum und zurück. Das hilft nur, wenn auch der **Dienst** dort läuft.
- **Sicherheit:** **SUCI** ist die verschlüsselte Form der dauerhaften Teilnehmerkennung (SUPI), damit niemand dich über Funk verfolgen kann. AS-Sicherheit (UE–gNB) und NAS-Sicherheit (UE–AMF) sind getrennt. **Funkverschlüsselung ersetzt keine Ende-zu-Ende-Sicherheit:** Sie endet im Netz, TLS reicht bis zum Server.
- **RAN-Aufteilung:** **CU** (Central Unit, höhere Protokolle) – **DU** (Distributed Unit, zeitkritisches Basisband) – **RU** (Radio Unit, HF an der Antenne). Je nachdem, wo man trennt, braucht die Leitung dazwischen (Fronthaul, Midhaul) mehr oder weniger Datenrate und Tempo. Grundlage von O-RAN.
  - **I/Q-Fronthaul:** 100 MS/s × (16 + 16) bit = 3,2 Gbit/s pro Antenne; × 4 Antennen = **12,8 Gbit/s**, ohne Rahmung und Synchronisation.
- **Diagnosekette:** Signalstärke (RSRP) → Signalqualität (SINR, BLER) → Ressourcenzuweisung (MCS, Layers, RB) → Dienstqualität (RTT, Verlust, Goodput). Jede Hypothese braucht eine passende Messgröße.

### 17.4 Vertiefung und Labor

- **Campusnetz:** 30 Kameras × 8 Mbit/s = 240 Mbit/s, +40 % Reserve = **336 Mbit/s**. Effektiv 2 bit/s/Hz bei 60 % Uplink-Zeit → B ≥ 336 / (2 · 0,6) = **280 MHz**. 100 MHz liefern nur 120 Mbit/s, also **nicht ausreichend**.
- **Zuverlässigkeit durch Duplikation:** zwei unabhängige Wege mit je p = 0,01 → Ausfall p² = **10⁻⁴ (0,01 %)**, Erfolg 99,99 %. Gilt nur bei echter Unabhängigkeit (keine gemeinsame Stromversorgung, keine gleichen Störer, kein gemeinsamer Transportweg).
- **Entwurf einer Funkstrecke:** Bei offenen Anforderungen (Frist, Ausfallrate, Lastfall) **kein eindeutiges Zahlenergebnis behaupten**. Fehlende Angaben benennen, Annahmen offenlegen, Budget aufstellen und einen Lasttest am Versorgungsrand planen.
- **QAM unter AWGN (Labor):** 0 beobachtete Fehler beweisen keine Fehlerfreiheit. Vielleicht hat man nur zu kurz gemessen. Die einseitige 95-%-Obergrenze nach der **Rule of Three** liegt bei ≈ 3/N: Bei 1000 fehlerfreien Bits kann die Fehlerrate noch bis 0,3 % betragen.
- **CFO-Labor:** relativer Versatz ε = Frequenzfehler / Unterträgerabstand. Schon 2–10 % erzeugen ICI und erhöhen die EVM; eine Korrektur mit dem inversen Drehfaktor beseitigt den Fehler.
- **TBS (Transport Block Size):** Man darf nicht beliebig viele Bit senden, sondern nur Größen aus einer Tabelle (TS 38.214). Beispiel: 120 RE, QPSK, R = ½, 1 Layer → N_info = 120 bit → kleiner Zweig (≤ 3824) → Quantisierung n = max(3, ⌊log₂ 120⌋ − 6) = 3 → N'_info = max(24, 8 · ⌊120/8⌋) = 120 → kleinster Tabellenwert ≥ 120 ist **TBS = 120 bit**. Die CRC kommt zusätzlich dazu.

### 17.5 5G-Advanced und 6G

- **Release-Stand (Oktober 2026):** Release 18 begründet **5G-Advanced**, Release 19 setzt es fort, Release 20 verbindet 5G-Advanced mit 6G-Studien, **Release 21** soll die ersten normativen 6G-Spezifikationen liefern. Plan: Functional Freeze **Dezember 2028**, ASN.1/OpenAPI-Freeze **März 2029**. **Plantermine sind keine Zusage für kommerzielle Verfügbarkeit.**
- **5G-Advanced:** MIMO und Mobilität, Energiesparen, **RedCap** (einfachere Geräte, z. B. Sensoren und Wearables), AI/ML-Funktionen, **NTN** (Non-Terrestrial Networks: Satelliten mit langer, variabler Laufzeit und starkem Doppler), Positionierung, Industrie.
- **Energieeffizienz** misst man als **Energie pro erfolgreich übertragenem Nutzbit** (bzw. bit/J), nicht nur als absolute Leistung.
- **IMT-2030 (ITU-R M.2160), sechs Nutzungsszenarien:** Immersive Communication, Hyper Reliable and Low-Latency Communication, Massive Communication, Ubiquitous Connectivity, AI and Communication, **Integrated Sensing and Communication (ISAC)**.
- **ISAC:** Das Funknetz arbeitet nebenbei als Radar. Es wertet Reflexionen aus (Laufzeit τ = 2R/c, Doppler). Entfernungsauflösung ΔR = c / (2B): 100 MHz → **1,5 m**, 1 GHz → **0,15 m**. **Auflösung ≠ Messgenauigkeit:** Auflösung heißt, zwei Objekte noch getrennt zu sehen.
- **Forschungskandidaten:** **Sub-THz** (sehr hohe Frequenzen), **RIS** (Reconfigurable Intelligent Surfaces, steuerbare Reflektoren), **Cell-free MIMO** (viele verteilte Antennen statt fester Zellen), AI/ML im RAN (Kanalvorhersage, Beam-Auswahl; braucht Validierung und Rückfallverfahren). Das sind keine garantierten 6G-Pflichtmerkmale.
- **Behauptung „1 Tbit/s, 0,1 ms und perfekte Abdeckung zugleich“ bewerten:** in Einzelgrößen zerlegen; Bezugsrahmen klären (pro Nutzer oder System, ein Weg oder Rundlauf); Evidenz einordnen (Forschungsziel, Norm, Labor, Produkt); prüfen, ob alles **gleichzeitig** im selben Versuch erreicht wurde; „perfekte Abdeckung“ durch eine messbare Forderung ersetzen.

<details><summary><b>Selbstkontrolle zu 17</b></summary>

1. *Echos bis 3 µs. Welche μ kommen in Frage?* Nur μ = 0 (CP 4,76 µs). Bei μ = 1 sind es nur 2,38 µs.
2. *Welche 5G-Funktion leitet deine Daten ins Internet?* Die UPF, nicht AMF oder SMF.
3. *Das Handy ist registriert, aber keine Seite lädt. Was kann fehlen?* Eine PDU-Sitzung.
4. *Eine Firma bucht einen Slice. Sind ihre 50 Mbit/s damit sicher?* Nein, nur wenn die Funkkapazität wirklich reserviert und überwacht wird.

</details>

---

## 18. Alle Rechenbeispiele mit Ergebnis

| Thema | Gegeben | Ergebnis |
|---|---|---|
| Störer addieren | 2 bzw. 3 × −90 dBm | −87 dBm bzw. −85,2 dBm |
| Resonanz | L = 2 nH, C = 1 pF | f₀ ≈ 3,56 GHz |
| Güte und Bandbreite | f₀ = 100 MHz, Q = 50 | Δf = 2 MHz, τ ≈ 159 ns |
| Fehlanpassung | 100 Ω an 50 Ω | Γ = 1/3, 11,1 % reflektiert |
| Mischer | 3,5 GHz, LO 3,4 GHz | 100 MHz und 6,9 GHz |
| Freiraumdämpfung | 1 km, 700 MHz / 3,5 GHz | 89,35 dB / 103,33 dB |
| Linkbudget | 30 dBm, 8 dBi, 110 dB, 3 dB, 20 MHz, NF 5 dB | P_RX −75 dBm, N −96 dBm, SNR 21 dB, Reserve 11 dB |
| Bandbreite verdoppeln | SNR 10 dB | Fall A ×2, Fall B +49,4 % |
| Uplink 20 → 100 MHz | feste Leistung | SNR −7 dB |
| 16-QAM-Symbol | Bits 0110 | (−1 + 3j)/√10, 108,4°, Energie 1 |
| Punktabstand | 16-/64-QAM normiert | 0,632 / 0,309 |
| Informationsbits | 16-QAM R = ¾ vs. 64-QAM R = ½ | je 3 bit/Symbol |
| LLR | LLR = 3 | P(0) ≈ 95,3 % |
| Wiederholungen | p = 0,1 | 1,11 Versuche, Goodput 90 % |
| AMC | 16-QAM (R 0,75, BLER 0,1) vs. 64-QAM (R 0,5, BLER 0,2) | 2,7 vs. 2,4 bit/Symbol |
| IFFT | [1, 1, −1, −1] | [0, (1+j)/2, 0, (1−j)/2] |
| CP-Overhead | 1024 + 72 Samples | 6,57 % / 7,03 % |
| Ressourcen | 10 RB, 12 Symbole, 16-QAM ¾ | 1440 RE, 4,32 Mbit/s |
| Scheduling | A [6, 2], B [4, 5] | max. 11; mit A ≥ 8 nur 8 |
| MIMO-Kapazität | SNR 10, 2 vs. 1 Kanal | 5,17 vs. 3,46 bit/s/Hz |
| LTE-Rate | 201,6 Mbit/s roh, R 0,75, 80 % | 120,96 Mbit/s (1 Layer 60,48) |
| NR-Bandbreite | 273 RB, 30 kHz | 98,28 MHz |
| NR-Rate | 273 RB, 256-QAM, R 0,75, 2 Layers, 0,9 | ≈ 849,1 Mbit/s |
| I/Q-Fronthaul | 100 MS/s, 2 × 16 bit, 4 Antennen | 12,8 Gbit/s |
| Latenzbudget | 0,5 + 2 + 1,5 + 8 + 8 ms | 20 ms; Transport 2 ms → 14 ms |
| TBS | 120 RE, QPSK, R ½ | 120 bit |
| Campusnetz | 30 × 8 Mbit/s + 40 %, 2 bit/s/Hz, 60 % UL | 280 MHz nötig, 100 MHz reichen nicht |
| Duplikation | 2 × p = 0,01 | 10⁻⁴ |
| Sensing | 100 MHz / 1 GHz | 1,5 m / 0,15 m |

### 18.1 Übungen A1–A3: Rechenwege und Ergebnisse

Die vollständigen Lösungen stehen in `Uebungen/A*-Musterloesung.pdf`. Hier stehen Angaben, Weg, Ergebnis und die Aussage, die man in der Klausur dazuschreiben sollte.

**A1 Funkstrecke: Kommt genug an?**

*Gegeben:* f = 3 GHz, d = 2 km, Sendeleistung 20 dBm, Antennen 8 dBi und 2 dBi, sonstige Verluste 4 dB, Rauschen −90 dBm, 2 Msym/s, R = ¾. Nötiges SNR: QPSK 6 dB, 16-QAM 12 dB, 64-QAM 18 dB, 256-QAM 24 dB.

| Schritt | Rechnung | Ergebnis |
|---|---|---|
| 1. Wellenlänge | λ = c/f = 3 · 10⁸ / 3 · 10⁹ | 0,1 m |
| 2. Dämpfung | **vorgegebenes Referenzmodell**: 80 + 20 · log₁₀(3) + 20 · log₁₀(2) = 80 + 9,54 + 6,02 | 95,56 dB |
| 3. Empfangspegel | 20 + 8 + 2 − 95,56 − 4 | −69,56 dBm |
| 4. SNR | −69,56 − (−90) | 20,44 dB |
| 5. Modulation | 20,44 ≥ 18, aber < 24 | 64-QAM |
| 6. Informationsrate | 2 Msym/s · 6 · ¾ | 9 Mbit/s |
| 7. Maximale Reichweite | 20,44 − 18 = 2,44 dB übrig → 2 km · 10^(2,44/20) | ≈ 2,65 km |
| 8. Zwei Pfade, je −70 dBm (10⁻¹⁰ W), Umweg 5 cm | 5 cm = λ/2 → φ = 180°, cos φ = −1 | **Auslöschung**, 0 W |
| 9. Umweg 7,5 cm | ¾ λ → φ = 270°, cos φ = 0 → 2 · P₁ | 2 · 10⁻¹⁰ W ≈ −67 dBm |

- **Falle:** Das Modell aus A1 liefert andere Werte als die allgemeine Freiraumformel (dort wären es bei 2 km und 3 GHz rund 108 dB). Immer das Modell aus der Aufgabe nehmen.
- **Zwei gleich starke, kohärente Pfade:** P = 2 · P₁ · (1 + cos φ). Gleichphasig entsteht die **vierfache** Leistung (+6 dB), gegenphasig nichts. Bei **unkorrelierten** Signalen (Störer, Rauschen) addieren sich dagegen nur die Leistungen (+3 dB).
- **Aussage:** Wenige Zentimeter Bewegung entscheiden über Empfang oder Funkloch (Fading). Deshalb braucht man Reserve und Diversität.

**A2 Digitalisierung: Passt es in den Kanal?**

*Gegeben:* zwei Messsignale bis je 18 kHz, 4096 Stufen, kleinste Abtastrate, Rahmen +20 %, Code-Rate R = 4/5, 16-QAM, α = 0,25, Kanal 400 kHz, SNR = 7 (linear).

| Schritt | Rechnung | Ergebnis |
|---|---|---|
| 1. Abtastrate | 2 · 18 kHz | 36 kSa/s |
| 2. Bit je Abtastwert | 4096 = 2¹² | 12 bit |
| 3. Bitrate je Signal, beide | 36 k · 12, · 2 | 432 kbit/s, 864 kbit/s |
| 4. mit Rahmen = **Informationsrate** | · 1,2 | 1,0368 Mbit/s |
| 5. mit Kanalcodierung | : 0,8 | 1,296 Mbit/s |
| 6. Shannon-Grenze | 400 kHz · log₂(1 + 7) = 400 kHz · 3 | 1,2 Mbit/s > 1,0368, theoretisch möglich |
| 7. Was schafft das echte Verfahren? | 400 kHz : 1,25 = 320 ksym/s, · 4 · 0,8 | 1,024 Mbit/s < 1,0368 → **passt nicht** |
| 8. Abhilfe 1: mehr Bandbreite | 1,296 M : 4 = 324 ksym/s, · 1,25 | 405 kHz (Shannon dort 1,215 Mbit/s, reicht) |
| 9. Abhilfe 2: weniger Bit | 11 bit (2048 Stufen) → 950,4 kbit/s, codiert 1,188 Mbit/s → 297 ksym/s | 371,25 kHz, passt |

- **Falle:** Shannon vergleicht man mit der **Informationsrate** (Schritt 4), nicht mit der codierten Rate (Schritt 5).
- **Aussage:** Shannon ist eine Obergrenze, kein Bauplan. Dass C reicht, heißt nicht, dass das gewählte Verfahren mit seinem Roll-off und Code reicht.

**A3 LTE und 5G: Numerologie wählen, dann zählen**

*Gegeben:* f = 3 GHz, v = 108 km/h = 30 m/s, größter Umweg 600 m, Doppler höchstens 1 % von Δf, mittleres CP mindestens so lang wie die Laufzeitdifferenz. 9 MHz aktive Bandbreite, 12 Datensymbole je Slot, 16-QAM, R = ¾. Datagramm: 128 + 40 + 8 + 20 = 196 Byte.

| Schritt | Rechnung | Ergebnis |
|---|---|---|
| 1. Laufzeitdifferenz | 600 m : c | 2 µs |
| 2. Doppler | f_D = v/c · f | 300 Hz |
| 3. Δf **mindestens** | 300 Hz : 1 % | 30 kHz → μ ≥ 1 |
| 4. CP lang genug? | 4,76 / 2,38 / 1,19 µs bei μ = 0/1/2, nötig 2 µs | μ ≤ 1 |
| 5. Auswahl | beide Bedingungen | **μ = 1 (30 kHz)**, Slot 0,5 ms |
| 6. Resource Blocks | 9 MHz : (12 · 30 kHz) | 25 RB |
| 7. Bit je RB | 12 · 12 RE · 4 · ¾ | 432 bit |
| 8. RB je Datagramm | 196 · 8 = 1568 bit, : 432 = 3,63 → **aufrunden** | 4 RB |
| 9. Datagramme je Slot | 25 : 4 = 6,25 → **abrunden** | 6, 1 RB bleibt übrig |
| 10. Rate NR und LTE | 25 · 432 : 0,5 ms und 50 · 432 : 1 ms | beide 21,6 Mbit/s |

- **Aussage:** Eine höhere Numerologie macht bei gleicher Bandbreite **nicht schneller**. Sie macht Slots kürzer und hilft gegen Doppler, kostet aber CP-Länge.

### 18.2 Der Rote Faden: Entwurf eines 5G-Campusnetzes

Durchgehendes Beispiel der Folien `06_MobComp_Funk_DerRoteFaden`: Ein Campus versorgt **Kameras** (Uplink-Durchsatz), **mobile Roboter** (Latenz, Zuverlässigkeit) und **Studierende** (Best Effort).

**Sechs Schritte für jeden Fall** (als Antwortgerüst merken):

1. **Anforderung:** Was muss der Dienst leisten? Messbar, mit Lastfall und Quantil.
2. **Hypothese:** Wo könnte der Engpass liegen?
3. **Analyse:** Welche Rechnung oder Messung hilft?
4. **Alternativen:** Welche Maßnahmen gibt es, mit welchem Preis?
5. **Entscheidung:** Welche Maßnahme behebt die dominante Ursache?
6. **Prüfung:** Wie könnte die Entscheidung **widerlegt** werden?

> Die Rechnung unterstützt die Entscheidung, sie ersetzt sie nicht. Zu jeder Antwort gehören Annahmen und Aussagegrenzen.

**Fall 1: Roboter hinter der Hallenwand (SINR)**
- Gemessen: S = −83 dBm, I = −88 dBm, N = −98 dBm, nötig sind 12 dB SINR. RSRP ist noch gut, die BLER steigt.
- I + N linear addieren: ≈ −87,6 dBm. **SINR ≈ 4,6 dB**, es fehlen 7,4 dB. I ist 10 dB stärker als N → **interferenzbegrenzt**.

| Maßnahme | Ergebnis | Bewertung |
|---|---|---|
| Nutzsignal +3 dB | 7,6 dB | reicht nicht, stört andere Zellen zusätzlich |
| Interferenz −10 dB | 12 dB | trifft die Ursache, aber ohne Reserve |
| robustere MCS (5 dB nötig) | 0,4 dB fehlen | Rückfalloption, weniger Rate |
| zusätzliche Hallenzelle | offen | kürzerer Weg, aber neue Interferenz, Handover und Kosten |

- **Entscheidung:** nicht zuerst die Sendeleistung erhöhen, sondern Störer finden sowie Antennen und Zellen prüfen.
- **Prüfung:** Messfahrt mit RSRP, SINR, BLER, MCS, HARQ und Goodput, Störer ein/aus. Widerlegt, wenn das SINR ohne Störer niedrig bleibt.

**Fall 2: 24 Kameras im Uplink (Kapazität)**
- Bedarf: 24 · 6 = 144 Mbit/s, mit 25 % Reserve **180 Mbit/s**. Verfügbar: R = B · η · a_UL = 100 MHz · 2,4 · 0,65 = **156 Mbit/s**. Es fehlen 24 Mbit/s.

| Hebel | nötiger Wert | Preis |
|---|---|---|
| Bandbreite | 115,4 MHz | Spektrum nicht vorhanden |
| Uplink-Anteil (TDD) | 75 % statt 65 % | weniger Downlink, Nachbarzellen beachten |
| Videorate | 5,2 statt 6 Mbit/s | Bildqualität |
| Effizienz | 2,77 statt 2,4 bit/s/Hz | höheres SINR nötig, nicht garantiert |
| lokale Vorverarbeitung | weniger Daten vor dem Funk | Rechenaufwand, Software |
| zweite Zelle | räumliche Wiederverwendung | Kosten, Interferenz, Kapazität verdoppelt sich nicht automatisch |

- **Entscheidung:** erst reversible Maßnahmen (Videorate, TDD-Anteil), dann Infrastruktur.
- **Sensitivität:** Bei η = 2,0 bleiben nur 130 Mbit/s. Die Effizienz ist die kritische Annahme.
- **Prüfung:** Lasttest mit Goodput **je Kamera**, denn die Summe verdeckt benachteiligte Kameras.

**Fall 3: OFDM in der Werkhalle (zyklisches Präfix)**
- CP_min = 14 Samples Echo + 2 Samples Timingreserve = **16 Samples**. T_u = 1/30 kHz = 33,33 µs, T_s = T_u/1024 ≈ 32,6 ns.

| CP | Dauer | Overhead | Urteil |
|---|---|---|---|
| 8 | 0,26 µs | 0,78 % | zu kurz, nur als negativer Kontrollfall nützlich |
| 16 | 0,52 µs | 1,54 % | genügt dem Modell, Baseline |
| 32 | 1,04 µs | 3,03 % | mehr Reserve, doppelter Overhead |

- **Das CP löst nicht:** Rauschen, externe Interferenz, Frequenzoffset, schnelle Kanaländerung, Phasenrauschen.
- **Prüfung:** nur das CP ändern, EVM und BLER mit **unterschiedlichen** aufeinanderfolgenden Blöcken vergleichen.

**Fall 4: Latenz der Robotersteuerung**
- Budget: Scheduling 1,5 + Funk 0,5 + RAN 1 + Transport 6 + Anwendung 7 = **16 ms**, gefordert sind 13 ms.
- Funkzeit halbieren: 15,75 ms → reicht nicht. **Lokale UPF und lokale Anwendung** (Transport 6 → 2 ms): **12 ms**, 1 ms Reserve.
- **Bedingungen:** Die Anwendung steht wirklich lokal, das Routing nutzt den lokalen Pfad, keine neue Warteschlange.
- **Grenzen:** Eine HARQ-Wiederholung (+3 ms) ergibt 15 ms → zugestellt, aber zu spät. Braucht die Anwendung unter Last 10 statt 7 ms, sind es ebenfalls 15 ms.
- **Duplikation** über zwei Wege mit p = 0,02: Ausfall 0,0004, Erfolg 99,96 %, aber **nur bei unabhängigen Wegen**.
- **Anforderung richtig formulieren:** „99,9 % der Steuerpakete kommen bei voller Campuslast innerhalb von 13 ms an.“ Der Mittelwert genügt nicht. Einweg-Latenz braucht eine gemeinsame Zeitbasis; die RTT ist eine andere Größe.

**Messgrößen auseinanderhalten:** RSRP = Signalstärke, SINR = Signalqualität, BLER = Decodiererfolg, Goodput = was bei der Anwendung ankommt.

---

# Teil C: MDM und EMM

## 19. Mobile Device Management

> **Hinweis:** Der Abschnitt 5.1 „Mobile Device Management“ ist in den vorliegenden PDFs nur als Folien ohne Text enthalten. Die mit *(ergänzt)* markierten Punkte stammen aus allgemeinem Fachwissen, nicht von den Folien.

### 19.1 Was ist MDM?

**Mobile Device Management** ist die zentrale Erfassung, Inventarisierung, Konfiguration und Absicherung der mobilen Endgeräte eines Unternehmens. Ursprünglich ging es vor allem um E-Mail, Kontakte und Kalender, um deren verschlüsselte Speicherung und Übertragung und um die Fernlöschung.

**Bausteine** *(ergänzt)*: MDM-Server (Konsole, Richtlinien), Agent bzw. MDM-Profil auf dem Gerät, Anbindung an die Verwaltungsschnittstellen des Betriebssystems (Apple MDM-Protokoll und Automated Device Enrollment, Android Enterprise mit Arbeitsprofil), Verzeichnisdienst (z. B. Entra ID), Berichte und Compliance-Prüfung.

### 19.2 Sicherheitsfunktionen (Configuration Management)

| Funktion | Bedeutung |
|---|---|
| **Zugangssperre** | PIN oder Passwort nach dem Aufwachen aus dem Standby |
| **Datenlöschung** | nach einer festgelegten Zahl erfolgloser Anmeldeversuche |
| **Remote-Wipe** | Fernlöschung nach Verlust oder Diebstahl, **nur bei bestehender Datenverbindung** |
| **Verschlüsselung** | aller (betrieblichen) Dateien im Gerätespeicher und gegebenenfalls auf SD-Karten |
| **VPN** | Zugriff von unterwegs, gegebenenfalls mit Zwei-Faktor-Authentifizierung |
| **Container** | eigener Bereich für betriebliche Daten und Apps |

Nicht jedes Betriebssystem setzt die Vorgaben gleich um. Jedes zusätzlich verwaltete Betriebssystem bedeutet zusätzlichen Aufwand.

> **Prüfungsklassiker SIM-Sperre:** Eine SIM-Sperre unterbricht auch die mobile Datenverbindung. Dann kommt der Löschbefehl nicht mehr an. Deshalb im Incident Management festlegen: **SIM-Sperre erst mindestens 24 Stunden nach dem Remote-Wipe-Befehl beauftragen.**

### 19.3 Strategien für den Geräteeinsatz *(ergänzt)*

| Strategie | Bedeutung | Vorteile | Nachteile |
|---|---|---|---|
| **COBO** (Corporate Owned, Business Only) | Firmengerät, nur dienstlich | maximale Kontrolle, einfacher Datenschutz | zwei Geräte für Mitarbeiter, Kosten |
| **COPE** (Corporate Owned, Personally Enabled) | Firmengerät, private Nutzung erlaubt | Kontrolle bleibt beim Unternehmen, attraktiv für Mitarbeiter | Datenschutz- und Lizenzfragen (siehe 20.2), Trennung nötig |
| **CYOD** (Choose Your Own Device) | Auswahl aus einer Liste von Firmengeräten | begrenzte Vielfalt, Zufriedenheit | Kosten, Pflege der Liste |
| **BYOD** (Bring Your Own Device) | Privatgerät wird dienstlich genutzt | Kosten gespart, vertrautes Gerät | wenig Kontrolle, Vielfalt, Datenschutz, Remote-Wipe privater Daten problematisch → **Container/Arbeitsprofil** und MAM statt voller Geräteverwaltung |

### 19.4 Lebenszyklus Smartphone vs. PC *(ergänzt, Kontrollfrage)*

- Kürzere Nutzungsdauer (2–3 Jahre statt 4–6) und kürzere Update-Unterstützung durch den Hersteller.
- Updates kommen vom Hersteller bzw. Mobilfunkanbieter, nicht aus der eigenen Softwareverteilung.
- Höheres Verlust- und Diebstahlrisiko, häufigerer Austausch.
- Einrichtung **over the air** per Enrollment statt per Image.
- Außerbetriebnahme: Wipe, Abmeldung aus dem MDM, Aktivierungssperre aufheben (iOS).

### 19.5 Eingebaute Sicherheit von iOS und Android *(Kontrollfrage, ergänzt)*

Sandbox pro App, Berechtigungssystem, Geräteverschlüsselung, Secure Boot, Hardware-Schlüsselspeicher (Secure Enclave bzw. TEE/StrongBox), Keychain bzw. Keystore, Code-Signierung, App-Prüfung im Store, Fernortung und -löschung (Find My, Find My Device), Arbeitsprofil (Android Enterprise) bzw. Managed Apps und User Enrollment (iOS).

---

## 20. Enterprise Mobility Management

### 20.1 Von MDM zu EMM

**EMM** dehnt die Geschäftsprozesse über die Räume des Unternehmens hinaus auf Beschäftigte und Geräte unterwegs, zu Hause oder beim Kunden aus. Informationsflüsse und Workflows sollen möglichst unterbrechungsfrei weiterlaufen.

> **EMM = MDM + MAM + MCM.** Der Begriff steht für einen **Paradigmenwechsel**: weg vom Gerät, hin zur **Mobilität der Geschäftsprozesse**.

EMM umfasst:
- die Einbindung und Verwaltung von Notebooks, Smartphones und Tablets unter Berücksichtigung von Funktionalität und Datensicherheit,
- die Geschäftsprozesse und die dafür nötigen Apps,
- im weiteren Sinne auch die **WLAN-Infrastruktur** im Gebäude und ausreichende **Mobilfunk-Datenkontingente**. Zu kleine Kontingente stören die Prozesse durch Drosselung, verursachen Mehrkosten und erhöhen das Risiko, weil Mitarbeiter auf unsichere Zugänge (offene WLANs) ausweichen.

| Baustein | Schwerpunkt | Inhalte |
|---|---|---|
| **MDM** | Gerät und Konfiguration | Inventar, Richtlinien, Sperre, Wipe, Verschlüsselung |
| **MAM** (Mobile Application Management) | **Apps** | Eigenentwicklung; zentraler Einkauf und Lizenzierung fremder Apps; zentrale Verteilung und Verwaltung; Mindestsicherheitsniveau. Schutz auf **Applikationsebene**. Interessant: Unterstützung für **HTML5-/Web-Apps** |
| **MCM** (Mobile Content Management) | **Inhalte** | gezielte Bereitstellung vertraulicher Dokumente (Folien, Tabellen, PDFs), papierloses Büro unterwegs, Schutz über verschlüsselte Container. Ohne MCM nutzen Mitarbeiter private Sync- und Cloud-Dienste (Schatten-IT) |

Bei MCM zählt nicht nur, welche Dateiformate unterstützt werden, sondern auch die Darstellung auf kleinen, unterschiedlichen Bildschirmen und die eingeschränkten Bearbeitungsfunktionen.

**Markt:** Kaum ein MDM-Produkt deckt MAM und MCM nicht ab. Die Lücke zwischen MDM und EMM schließt sich also von der MDM-Seite: MDM-Lösungen sind heute meist zugleich EMM-Lösungen (der nächste Begriff ist **UEM**, Unified Endpoint Management, inklusive PCs *(ergänzt)*).

### 20.2 Probleme bei privater Nutzung betrieblicher Geräte

1. **Lizenzverstöße:** Betrieblich gekaufte Software wird privat genutzt, obwohl die Lizenz das nicht erlaubt. Oder privat (kostenlos) lizenzierte Apps werden auf kommerziellen Geräten installiert.
2. **Gefährdung durch private Internetnutzung:** mehr Kontakt zu Viren, Würmern und Trojanern.
3. **Private Apps aus unsicheren Quellen** ohne Integritätsprüfung.
4. **Kein betriebliches Patchmanagement** für private Apps: Sicherheitslücken bleiben offen.
5. **Datenschutzprobleme**, wenn private Nutzung nicht ausdrücklich verboten ist: E-Mail-Archivierung, Überwachung von Systemaktivitäten und Netzwerkverkehr, Komplettlöschung nach Malware-Befall.

### 20.3 Technische Umsetzung

| Variante | Prinzip | Bewertung |
|---|---|---|
| **Containerlösung** | verschlüsselter Bereich für Firmen-Apps und -Daten | gute Trennung privat/dienstlich, BYOD-tauglich |
| **MDM-App** | zusätzliche Verwaltungs-App auf dem Gerät | einfach, aber begrenzte Rechte |
| **Betriebssystemschnittstellen** | native MDM-APIs (Apple MDM, Android Enterprise) | tiefste Kontrolle, je OS unterschiedlich |
| **VPN** | gesicherter Tunnel ins Firmennetz | schützt die Übertragung, nicht die Daten auf dem Gerät |
| **Nur Website** | Web-Anwendung, keine Daten auf dem Gerät | einfach, Szenario 1, eingeschränkter Funktionsumfang |
| **Virtueller Desktop** (VDI) | ganzer Desktop läuft im Rechenzentrum | Daten bleiben zentral; braucht stabile Verbindung, auf kleinen Displays unhandlich |
| **Session Virtualization** | einzelne Anwendung wird gestreamt | wie VDI, aber schlanker |

**Produktbeispiel:** **Microsoft Intune** (Teil von Microsoft Endpoint Manager bzw. Intune-Suite): MDM und MAM, Compliance-Richtlinien, App-Schutzrichtlinien ohne Geräteregistrierung (passend für BYOD), Anbindung an Entra ID und Conditional Access.

---

# Anhang

## 21. Glossar

| Begriff | Erklärung |
|---|---|
| **5QI / QFI** | 5G-QoS-Kennzahl bzw. Kennung eines QoS-Flows |
| **ADB** | Android Debug Bridge: Client, Server (Port 5037), Daemon |
| **AMC** | Adaptive Modulation and Coding: MCS passend zur Kanalqualität |
| **AMF / SMF / UPF** | 5G-Core-Funktionen für Zugang und Mobilität, Sitzungen und Nutzdaten |
| **ART / Dalvik** | Android-Laufzeitumgebungen; ART mit AOT-Kompilierung über `dex2oat` |
| **ATT / IDFA** | App Tracking Transparency (iOS 14.5) / Werbe-ID von Apple |
| **AVD** | Android Virtual Device, Emulator |
| **BLER** | Block Error Rate |
| **BWP** | Bandwidth Part, Teilbandbreite in NR |
| **BYOD / CYOD / COPE / COBO** | Strategien für Gerätebesitz und -nutzung |
| **CMP / UMP** | Consent Management Platform / Googles User Messaging Platform |
| **Certificate Pinning** | Die App vertraut nur einem hinterlegten Serverzertifikat |
| **CP** | Cyclic Prefix, Schutzintervall bei OFDM |
| **CQI / RI / PMI** | Kanalqualität, Rang und Vorcodierungsmatrix als Rückmeldung des UE |
| **CU / DU / RU** | Central, Distributed, Radio Unit: Aufteilung der Basisstation |
| **dBm** | Leistungspegel bezogen auf 1 mW |
| **DMA** | Digital Markets Act der EU (u. a. alternative App-Marktplätze) |
| **D-U-N-S** | Unternehmenskennnummer, nötig für Entwicklerkonten von Firmen |
| **eCPM** | Werbeertrag pro 1.000 Einblendungen |
| **EMM** | Enterprise Mobility Management = MDM + MAM + MCM |
| **eNB / gNB** | Basisstation in LTE / 5G NR |
| **EVM** | Error Vector Magnitude, Maß für Modulationsqualität |
| **FDD / TDD** | Frequenz- bzw. Zeitduplex |
| **FR1 / FR2** | NR-Frequenzbereiche unter 7,125 GHz / Millimeterwellen |
| **HARQ** | Hybrid ARQ: Wiederholung mit Soft Combining |
| **Hybride App** | Web-App im nativen Container mit Plugin-Zugriff auf das Gerät |
| **ICI** | Inter-Carrier Interference, z. B. durch Frequenzversatz |
| **IMT-2030** | ITU-Rahmen für 6G |
| **ISAC** | Integrated Sensing and Communication |
| **ISI** | Intersymbolinterferenz |
| **Key Stretching** | aufwendige Schlüsselableitung aus dem Passwort (PBKDF2, BCrypt) |
| **LLR** | Log-Likelihood Ratio, Soft-Information über ein Bit |
| **MAM / MCM** | Mobile Application / Content Management |
| **Master Key** | zufälliger Datenschlüssel, der seinerseits mit einem passwortabgeleiteten Schlüssel geschützt wird |
| **MAUI** | .NET Multi-platform App UI, Nachfolger von Xamarin |
| **MDM** | Mobile Device Management |
| **MIMO** | mehrere Sende- und Empfangsantennen |
| **MVC / MVP / MVVM** | Architekturmuster mit Controller, Presenter bzw. ViewModel |
| **NSA / SA** | 5G Non-Standalone (mit LTE-Anker) / Standalone (mit 5GC) |
| **NTN** | Non-Terrestrial Network (Satelliten) |
| **OFDM / OFDMA** | Mehrträgerverfahren / Vielfachzugriff darauf |
| **OTP** | One-Time Password |
| **PAPR** | Peak-to-Average Power Ratio |
| **PDU-Sitzung** | Datenverbindung des UE zu einem Datennetz in 5G |
| **QAM** | Quadraturamplitudenmodulation |
| **RB / RE** | Resource Block (12 Unterträger) / Resource Element |
| **RedCap** | NR-Geräte mit reduzierten Fähigkeiten |
| **RSRP** | Reference Signal Received Power, Signalstärke |
| **SBA** | Service-Based Architecture des 5G Core |
| **SINR / SNR** | Signal zu Interferenz plus Rauschen / Signal zu Rauschen |
| **SKAdNetwork** | Apples datenschutzfreundliche Attribution von Werbung |
| **Slicing** | logische Netze auf gemeinsamer Infrastruktur |
| **SSB** | Synchronisationsblock in NR |
| **SSV** | serverseitige Validierung von Käufen |
| **StoreKit 2** | Apples Kauf-Framework (ab iOS 15) |
| **SUCI** | verschleierte 5G-Teilnehmerkennung |
| **TBS** | Transport Block Size |
| **TEE** | Trusted Execution Environment, sichere Hardware-Umgebung |
| **UDF** | Unidirectional Data Flow |
| **UE** | User Equipment, Endgerät |

---

## 22. Kontrollfragen zum Selbsttest

**Apps**
1. Welche Programmiersprachen eignen sich für welches Betriebssystem? (3)
2. Welche Nachteile haben plattformübergreifende Frameworks? (3)
3. Was ist die Besonderheit von Apps unter Android? Erkläre Dalvik und ART. (2.2)
4. Welche besonderen Anforderungen stellen mobile Geräte an Software? (4.1)
5. Welche besonderen Möglichkeiten bieten sie gegenüber PC-Apps? (4.2)
6. Erkläre native, Web- und hybride Apps mit Vor- und Nachteilen. (5.1)
7. Beschreibe die drei Datenhaltungs-Szenarien. Welches ist am sichersten, welches offline nutzbar? (5.3)
8. Wie funktionieren Master Key und Key Stretching? Warum kann man das Passwort ohne Neuverschlüsselung ändern? (6.1)
9. Welche Vor- und Nachteile hat die serverseitige Authentifikation? Wozu dient Certificate Pinning? (6.2)
10. Warum erhöht ein Fingerabdruck nicht automatisch die Sicherheit? Wie funktioniert 2FA? (6.3)
11. Was ist eine Containerlösung? Unterscheide SDK und App-Wrapping. (6.4)
12. Erkläre MVC, MVP und MVVM. Was ist Unidirectional Data Flow? (7)
13. Aus welchen Teilen besteht ADB, und was macht jeder Teil? (8.2)
14. Wie legt man in .NET MAUI eine neue Seite an und navigiert dorthin? Wie funktioniert die Lokalisierung? (8.3)
15. Was kostet die Veröffentlichung bei Apple und Google? Was ist eine D-U-N-S-Nummer? (9)
16. Warum bucht Google das Geld zurück, wenn ein Kauf nicht bestätigt wird? (10.2)
17. Darf man für physische T-Shirts die Google Play Billing Library nutzen? (10.1)
18. Wie erfährt das Android-Tablet von einem auf dem iPhone abgeschlossenen Abo? (10.4)
19. Warum erfolgen Kaufabfragen asynchron? (10.3)
20. Was ist ATT, und welche Folgen hat ein Opt-out? (10.6)

**Funk**
21. Wie kann ein Rechtecksignal angenähert werden? Was zeigen Zeit- und Frequenzbereich? Was ist eine Phasenverschiebung? (12.1, 12.2)
22. Was besagt das Abtasttheorem, und was ist Aliasing? (12.3)
23. Was ist eine Antenne? Wie lang ist ein λ/2-Dipol bei 3,5 GHz? Welche Nachteile hat AM-Radio, und wie ist ein Lichtwellenleiter aufgebaut? (12.5, 12.6)
24. Warum darf man dBm-Werte nicht addieren? Rechne zwei Störer zu −90 dBm zusammen. (13.2)
25. Welcher Zielkonflikt besteht zwischen Güte, Bandbreite und Einschwingzeit? (13.3)
26. Stelle ein Linkbudget auf und berechne SNR und Reserve. (14.2)
27. Warum bringt doppelte Bandbreite bei gleicher Leistung nicht die doppelte Kapazität? (14.3)
28. Welcher Kanal braucht dichtere Piloten in Frequenz-, welcher in Zeitrichtung? (14.4, 16.2)
29. Was bringt Gray-Mapping? Warum ist 64-QAM nicht automatisch besser als 16-QAM? (15.1, 15.4)
30. Wie funktioniert HARQ, und was ist Soft Combining? (15.4)
31. Warum sind OFDM-Unterträger orthogonal? Wozu dient das zyklische Präfix? (16.1)
32. Vergleiche Max-Rate-, Round-Robin- und Proportional-Fair-Scheduling. (16.2)
33. Welche drei Nutzen hat MIMO? Warum bedeuten vier Antennen nicht vier Layers? (16.3)
34. Nenne die Knoten des LTE-EPC und des 5G Core mit ihren Aufgaben. (17.1, 17.3)
35. Erkläre die NR-Numerologie. Wie lang ist ein Slot bei 30 kHz? (17.2)
36. Warum senkt ein kürzerer Slot die Ende-zu-Ende-Latenz oft kaum? (17.2)
37. Was ist Network Slicing, und was leistet es nicht automatisch? (17.3)
38. Was ist der Unterschied zwischen NSA und SA? (17.3)
39. Welche Nutzungsszenarien nennt IMT-2030? Was ist ISAC? (17.5)

**Funk: Übungen und Roter Faden** (neu)

- Zwei gleich starke Pfade treffen ein: Wann kommt nichts an, wann +6 dB? Warum gilt bei zwei Störern nur +3 dB? (18.1)
- Mit welcher Datenrate vergleicht man die Shannon-Kapazität, und warum genügt der Vergleich nicht? (18.1)
- Welche zwei Bedingungen grenzen die Numerologie nach unten und nach oben ein? (18.1)
- Warum rundet man benötigte Resource Blocks auf, Pakete pro Slot aber ab? (18.1)
- Nenne die sechs Schritte des Entwurfs. Was bedeutet „Widerlegungskriterium“? (18.2)
- RSRP gut, BLER hoch: Welche Ursachen kommen in Frage, und warum hilft mehr Sendeleistung oft nicht? (18.2)
- Welche vier Größen kann man ändern, wenn die Uplink-Kapazität nicht reicht? (18.2)
- Warum ist „mit lokaler UPF ist die Latenz sicher eingehalten“ zu stark formuliert? (18.2)

**MDM und EMM**
40. Was ist der Unterschied zwischen MDM und EMM? (19.1, 20.1)
41. Welche Sicherheitsfunktionen bietet ein MDM? Warum sperrt man die SIM erst nach 24 Stunden? (19.2)
42. Welche Strategien zur Zulassung mobiler Geräte gibt es, mit welchen Vor- und Nachteilen? (19.3)
43. Wie unterscheidet sich der Lebenszyklus eines Smartphones von dem eines PCs? (19.4)
44. Welche Probleme entstehen bei privater Nutzung betrieblicher Geräte? (20.2)
45. Welche Möglichkeiten zur technischen Umsetzung von MDM/EMM gibt es? (20.3)
