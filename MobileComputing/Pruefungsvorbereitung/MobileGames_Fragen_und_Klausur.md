# Mobile Games – Fragen, Klausurvorbereitung, Spickzettel

Begleitdatei zu [`MobileGames_Ausarbeitung.md`](MobileGames_Ausarbeitung.md),
[`MobileGames_Handout.md`](MobileGames_Handout.md) und
`MobileGames_Praesentation.pptx`. Alles bezieht sich auf die eigene App „Mobile Games“.

Inhalt:
1. [Die 10 wahrscheinlichsten Fragen nach dem Vortrag](#1-die-10-wahrscheinlichsten-fragen-nach-dem-vortrag)
2. [Musterlösung zur Beispielaufgabe „Wie würden Sie … umsetzen?“](#2-musterlösung-zur-beispielaufgabe-wie-würden-sie--umsetzen)
3. [Kontrollfragen der Vorlesung mit App-Bezug](#3-kontrollfragen-der-vorlesung-mit-app-bezug)
4. [Prüfungsthemen, die die App nicht abdeckt, und wie man sie einordnet](#4-prüfungsthemen-die-die-app-nicht-abdeckt-und-wie-man-sie-einordnet)
5. [Spickzettel (eine Seite)](#5-spickzettel-eine-seite)

---

## 1 Die 10 wahrscheinlichsten Fragen nach dem Vortrag

**1. Warum Flutter und nicht zweimal nativ oder React Native?**
Eine Codebasis für Android, iOS, Web, Windows, macOS und Linux; bei 27 Spielen wäre nativ doppelte
Arbeit. Flutter zeichnet mit eigener Engine, Spielbretter sehen überall gleich aus. Release-Builds
sind AOT-kompiliert, es gibt keine JavaScript-Brücke wie bei React Native. Preis: nativer Code für
Widgets, Gamepad und zweites Display (Platform Channels) und eine größere App.

**2. Es sind doch Spiele. Warum keine Spiel-Engine wie Unity?**
Unity lohnt sich bei 3D und Physik. Mobile Games besteht zu großen Teilen aus normalen
App-Bildschirmen: Freundesliste, Chat, Einstellungen, Widgets. Das ist in einem UI-Framework
einfacher. Für 2D-Bretter reichen `CustomPainter` und `Ticker`; die App bleibt kleiner und der
Web-Build einfacher.

**3. Wie funktioniert Multiplayer ohne Server, und was passiert, wenn keine Direktverbindung
zustande kommt?**
Die Geräte finden sich über öffentliche Nostr-Relays (Publish-Subscribe über WebSocket). Über die
Relays laufen Einladung und WebRTC-Signaling (SDP, ICE), verschlüsselt nach NIP-44. STUN liefert
die öffentliche Adresse, dann spielen die Geräte per WebRTC DataChannel direkt. Ohne TURN-Server
scheitert das bei strengem NAT; dann laufen die Züge verschlüsselt über die Relays weiter.
Sequenznummern halten die Reihenfolge beim Wechsel. Die App zeigt „P2P“ oder „Relay“ an.

**4. Was sehen die Betreiber der Relays, und ist das DSGVO-konform?**
Inhalte nicht: Nachrichten, Einladungen und Züge sind Ende-zu-Ende verschlüsselt und signiert.
Sichtbar sind Metadaten: welcher Public Key mit welchem, wann, und die IP-Adresse. Der Public Key
ist ein Pseudonym, also personenbezogen. Die App minimiert Daten (keine E-Mail, kein Tracking) und
legt die Metadaten in der Datenschutzerklärung offen. „Konto löschen“ leert das Gerät und die
eigenen Einträge auf den Relays; erzwingen lässt sich das Löschen auf fremden Relays nicht.

**5. Wo liegt die Identität, und was passiert bei Handyverlust oder Neuinstallation?**
Die Identität ist ein secp256k1-Schlüsselpaar in SharedPreferences, auf iOS zusätzlich in der
Keychain (übersteht Neuinstallation). Auf Android wird der Schlüssel aus der ANDROID_ID abgeleitet,
damit er nach Neuinstallation wieder gleich ist. Freunde und Name sichert die App verschlüsselt auf
den Relays; ein Geräteumzug geht per QR-Code. Schwachstelle: Schlüssel im Klartext und auf Android
nur 64 Bit Entropie. Fix: Android Keystore und ein zufälliger Schlüssel mit sicherem Export.

**6. Welches Architekturmuster nutzt die App?**
MVC im Flutter-Sinn: Modell = Spiellogik in reinem Dart (`*_logic.dart`), View = `build()`,
Controller = die `State`-Klasse. App-weite Zustände sind `ChangeNotifier` (Observer), der
Datenfluss ist unidirektional. Das kommt MVVM nahe; echte ViewModels pro Screen gibt es nicht. Das
würde ich als Nächstes ändern, damit Präsentationslogik ohne Widget testbar wird.

**7. Was passiert, wenn mitten in der Partie ein Anruf kommt oder das System die App beendet?**
Bei `onHide` speichert jedes lokale Spiel seinen Stand (Mixin `SavedGameState`); `initState` lädt
ihn beim nächsten Start. Das überlebt Prozess-Tod und Wegwischen, anders als `savedInstanceState`.
Online-Partien werden nicht gespeichert: Der Gegner sieht nach 90 s ohne Ping „Gegner hat das Spiel
verlassen“. Bei `onResume` verbindet die App die Relays neu, weil iOS Sockets im Hintergrund kappt.

**8. Wie kommen Einladungen an, wenn die App zu ist, ohne Push-Server?**
Android: ein Foreground Service (Typ `remoteMessaging`) hält den Prozess und die Relay-Verbindung am
Leben; sichtbar als kleine Benachrichtigung, abschaltbar. Die Play-Store-Variante enthält ihn
nicht, weil Google das für Spiele nicht erlaubt. iOS und Web: kein Hintergrunddienst. Chat
(kind 4) liegt auf den Relays und kommt beim nächsten Öffnen an; Einladungen sind ephemere Events
und erreichen nur verbundene Geräte. Ausblick: UnifiedPush.

**9. Wie verhindern Sie Cheating in der Bestenliste?**
Ohne Server lässt sich das nicht beweisen, nur erschweren. Einträge sind signiert, Werte haben
Plausibilitätsgrenzen. Für „proven“-Einträge ist die Partie nachspielbar: Der Zufall kommt aus
einem Seed (`SeededRandom`), jeder kann die Züge nachrechnen. Ehrlich: Wer die App manipuliert, kann
plausible Werte einreichen.

**10. Würde Ihr Sicherheitsbeauftragter die App auf Firmenhandys erlauben?**
Mit Auflagen. Für die App spricht: kein Server mit Datenbank, keine Passwörter, Ende-zu-Ende-
Verschlüsselung, Berechtigungen erst bei Bedarf. Dagegen: Schlüssel im Klartext, Metadaten bei
fremden Relays, Verteilung als APK. Maßnahmen: Verteilung über Managed Google Play, Arbeitsprofil
(eigene ANDROID_ID = getrenntes Konto), eigenes Relay im Unternehmen statt öffentlicher, Keystore
nachrüsten, Managed App Configuration für Richtlinien. Bei UDP-Sperre läuft alles über Port 443.

### Weitere kurze Nachfragen

| Frage | Antwort in einem Satz |
|---|---|
| Wie testen Sie Netzcode ohne Netz? | `NostrClient` und `P2pTransport` sind Interfaces; Tests nutzen einen In-Memory-Bus (`test/fake_nostr.dart`). |
| Warum kein SQLite oder Room? | Keine relationalen Daten, keine Abfragen über viele Datensätze; Key-Value mit JSON genügt. |
| Warum kein Certificate Pinning? | Die Vertraulichkeit hängt an NIP-44, nicht an TLS; Pinning bräche bei jedem Zertifikatswechsel fremder Relays. |
| Gibt es 2FA oder Biometrie? | Nein. Der private Schlüssel ist ein Besitzfaktor; Biometrie wäre sinnvoll, um ihn im Keystore freizugeben. |
| Warum Android ab 10 (`minSdk 29`)? | Deckt fast alle aktiven Geräte ab und erspart Sonderfälle bei Berechtigungen und Hintergrunddiensten. |
| Warum keine Monetarisierung? | Hobbyprojekt; sichere Kaufprüfung braucht einen Server, Werbung bräuchte CMP und ATT. Siehe Ausarbeitung, Abschnitt 11. |
| Warum kein Backend-as-a-Service wie Firebase oder AWS Amplify? | Anbieterkonto, Kosten ab einer gewissen Nutzung und Datenverarbeitung in fremder Cloud; das wollte ich vermeiden. |
| Warum keine AR? | Kein Spiel braucht sie; ARCore/ARKit hätten Kamera-Dauerzugriff und Gerätelisten bedeutet. |
| Warum Kotlin für den nativen Teil? | Standard für neue Android-Projekte und Default im Flutter-Template; kompakter als Java. |
| Wie lange hat das gedauert? | [ergänzen: eigene Angabe] |

---

## 2 Musterlösung zur Beispielaufgabe „Wie würden Sie … umsetzen?“

Die Beispielaufgabe (Vorlesungsfolie 538) auf Mobile Games angewendet. In der Klausur sind 120
Minuten Zeit; die Antworten unten sind so lang, wie sie handschriftlich sinnvoll sind.

### Aufgabe 1: Präsentation vor den Stakeholdern

**Stakeholder:** Spieler (Freundeskreis, Familie), der Kurs bzw. Prof. Hüfner als Auftraggeber,
Sicherheits- und Datenschutzbeauftragte, die App-Stores (Google, Apple) mit ihren Richtlinien, die
Betreiber der öffentlichen Nostr-Relays und STUN-Server, ich als Entwickler und Betreiber.

**Was macht die App?** Mobile Games ist eine Sammlung von 27 Spielen, von Schach und Schiffe
versenken über Kniffel bis Billard. Man spielt allein, zu mehreren an einem Gerät oder online mit
Freunden, auf Android, iOS, im Browser und am PC.

**Welches Problem löst sie?** Wer mit verstreut wohnenden Freunden spielen will, muss bei üblichen
Apps ein Konto anlegen, sieht Werbung und gibt Nutzungsdaten preis. Ein eigener Server würde Kosten,
Betrieb und DSGVO-Pflichten bedeuten. Mobile Games braucht weder Konto noch eigenen Server.

**Was macht sie einfacher?** Freund hinzufügen per QR-Code, Einladung mit einem Tipp, dieselbe App
auf jedem Gerät, Spielstände bleiben auch nach dem Schließen erhalten, Einzelspiele gehen offline.

**Wie unterhält sie?** Turniermodus mit Punktetabelle, Bestenliste, Chat, Zuschauen bei Freunden,
Bewegungssteuerung (Labyrinth kippen, Würfel schütteln, Darts werfen), Homescreen-Widget zum
Würfeln.

**Je Stakeholder die passende Botschaft:**

| Stakeholder | Botschaft |
|---|---|
| Spieler | kein Konto, sofort spielen, jedes Gerät |
| Auftraggeber / Kurs | eine Codebasis, saubere Schichten, 351 Tests, CI für alle Plattformen |
| Sicherheit / Datenschutz | kein Server, Ende-zu-Ende-Verschlüsselung, Datenminimierung, Schwachstellen offen benannt |
| App-Stores | eigene Play-Variante ohne Dauer-Dienst, Berechtigungen begründet |
| Relay-Betreiber | ephemere Events, Flood-Schutz, seltene Pings über Relays |

### Aufgabe 2: Präsentation vor dem Entwicklungsteam

**a) Grundlegende Architektur**

Skizze (in der Klausur zeichnen):

```
┌──────────────── Gerät (Flutter, Dart) ────────────────┐
│ UI (Screens)                                          │
│ Spiele: Logik (reines Dart) + Screen (Widget)         │
│ Core-Services (Singleton, ChangeNotifier)             │      ┌─────────────────────┐
│ Netz/Krypto: RelayPool · Messenger · GameSession  ────┼─wss─▶│ 5 Nostr-Relays      │◀──▶ Mitspieler
│ Speicher: SharedPreferences, iOS Keychain             │      └─────────────────────┘
│ Nativ (Platform Channels): Kotlin, Swift              │──── WebRTC DataChannel (DTLS) ──▶ Mitspieler
└───────────────────────────────────────────────────────┘      STUN: öffentliche Adresse
```

- Vier Schichten: UI, Spiele, Core-Services, Netz und Krypto.
- Muster: MVC im Flutter-Sinn (Modell ohne Flutter-Import), Observer über `ChangeNotifier`,
  unidirektionaler Datenfluss, Singleton `Services.I`, Strategy für Transport und Relays.
- Netz: kein Client-Server, sondern Publish-Subscribe über Relays plus Peer-to-Peer; ab drei
  Spielern Sterntopologie mit dem Host in der Mitte.
- Daten: lokal (Key-Value), Backup verschlüsselt auf den Relays.

**b) Warum so und nicht anders**

| Entscheidung | Begründung | Verworfen, weil |
|---|---|---|
| Flutter | eine Codebasis, sieben Plattformen, eigene Grafik-Engine, AOT | nativ: doppelte Arbeit; React Native: JS-Brücke, kein Linux; MAUI: kein Web; PWA: keine Widgets, kein Hintergrund |
| kein eigener Server | keine Kosten, kein Betrieb, keine zentrale Datenbank | Firebase/Amplify: Anbieterkonto, Kosten, fremde Cloud |
| Nostr-Relays | offenes Protokoll, viele unabhängige Betreiber, Signaturen eingebaut | eigener WebSocket-Server: wieder ein Server |
| WebRTC P2P | geringe Latenz, Relays werden geschont | nur Relays: langsamer, mehr Last für fremde Betreiber |
| kein TURN | Betrieb und Traffic kosten Geld | Fallback über Relays reicht für rundenbasierte Spiele |
| SharedPreferences | einfache Key-Value-Daten | SQLite: keine relationalen Daten |
| Logik ohne Flutter | schnell und ohne Gerät testbar | Logik im Widget: nur mit Widget-Tests prüfbar |

**c) Sicherheit, wenn der Sicherheitsbeauftragter grummelt**

Den Einwand ernst nehmen und strukturiert antworten: Was wird geschützt, gegen wen, mit welchem
Restrisiko, und was ändern wir.

1. *Schutzobjekte:* Identität (privater Schlüssel), Chat-Inhalte, Freundesliste, Metadaten.
2. *Was das „neumodische Zeug“ besser macht als ein klassischer Server:* keine zentrale Datenbank,
   die man hacken oder leaken kann; keine Passwörter; Inhalte Ende-zu-Ende verschlüsselt (NIP-44:
   ECDH, HKDF, ChaCha20, HMAC-SHA256) und jedes Event signiert (Schnorr, BIP-340); die Relays
   gelten als nicht vertrauenswürdig und müssen es auch nicht sein.
3. *Was schlechter ist:* Metadaten bei fremden Relay-Betreibern, IP-Adresse für den Gegner bei P2P,
   Löschen auf fremden Relays nicht erzwingbar, Sperrliste der Admins wirkt nur in der App,
   Bestenliste nicht fälschungssicher.
4. *Ehrliche Schwachstellen:* Schlüssel im Klartext in SharedPreferences; auf Android aus der
   ANDROID_ID abgeleitet (64 Bit); Auto Backup nicht ausgeschlossen.
5. *Maßnahmenplan:* Android Keystore bzw. `flutter_secure_storage`; zufälliger Schlüssel mit Export
   über Key Stretching (PBKDF2/Argon2); Backup-Regeln; im Unternehmen ein eigenes Relay, damit
   Metadaten intern bleiben; Verteilung über Managed Google Play; Arbeitsprofil; Managed App
   Configuration, um Online-Funktionen abzuschalten.
6. *Berechtigungen:* nur Kamera, Standort und Benachrichtigungen zur Laufzeit, jeweils erst bei
   Bedarf; kein Mikrofon-Zugriff, obwohl iOS den Eintrag für WebRTC verlangt.

**d) Schriftliche Diskussion mit dem Team**

Asynchron und nachvollziehbar, zum Beispiel als Architecture Decision Record (ADR) in einem Pull
Request:

```
ADR-007: Serverloser Multiplayer über Nostr-Relays und WebRTC
Status:      vorgeschlagen
Kontext:     Online-Spiele ohne Konto, ohne Betriebskosten, auf allen Plattformen.
Entscheidung: Signaling und Fallback über öffentliche Nostr-Relays (NIP-44),
             Spielzüge per WebRTC DataChannel, kein TURN.
Alternativen: eigener Server (Kosten, Betrieb, DSGVO); Firebase (Anbieterbindung);
             nur Relays (Latenz, Last).
Konsequenzen: + kein Backend, E2E, offline-fähige Einzelspiele
             − Metadaten bei Dritten, kein Push auf iOS, Cheating nicht beweisbar
Offene Punkte: Schlüssel in den Keystore? eigenes Relay für Firmenkunden?
```

Die Diskussion selbst: Jede Person kommentiert mit Pro, Contra und Risiko; offene Punkte bekommen
eine verantwortliche Person und ein Datum; die Entscheidung wird im ADR festgehalten und ist später
nachlesbar. Mögliche Streitpunkte im Team: Lohnt sich ein TURN-Server? Brauchen wir ViewModels?
Soll der Play-Build ganz ohne Hintergrunddienst auskommen?

### Aufgabe 3: Sprache und Plattform

- **Sprache:** Dart mit Flutter für die gesamte App; Kotlin für Android-Spezifika (Gamepad-Achsen,
  ANDROID_ID, zweites Display, Widgets), Swift für die iOS-Widgets (WidgetKit).
- **Plattformen:** Android ab 10 und iOS ab 15 als Hauptziele, dazu Web (sofort ausprobierbar,
  ohne Installation), Windows, macOS und Linux.
- **Begründung:** eine Codebasis; AOT-Maschinencode; eigene Grafik für Spielbretter; gute
  Bibliotheken für WebRTC und secp256k1; Hot Reload beim Entwickeln.
- **Einordnung (nativ / Web / hybrid):** plattformübergreifend, nativ kompiliert; kein Hybrid im
  Cordova-Sinn. Web-Build als echte Web-App/PWA.

### Aufgabe 4: Plattformspezifika ausnutzen und berücksichtigen

**Ausnutzen**

| Plattform-Eigenschaft | Nutzung in Mobile Games |
|---|---|
| Bewegungssensoren | Labyrinth kippen, Würfel schütteln, Darts werfen |
| Kamera | Freundescode als QR scannen |
| GPS | eigener Ort in „Wo bin ich?“ |
| Homescreen-Widgets | Würfel und Spieleabend (Kotlin, WidgetKit) |
| Gamepad, zweites Display | Handhelds wie AYN Thor (Platform Channels, zweite Flutter-Engine) |
| Benachrichtigungen, Foreground Service | Einladungen und Chat im Hintergrund (Android) |
| Keychain | Identität übersteht Neuinstallation (iOS) |
| Vibration | Haptik, z. B. beim Darts und im Easter Egg |

**Berücksichtigen**

| Einschränkung | Umgang |
|---|---|
| OS beendet Apps im Hintergrund | Spielstand bei `onHide` speichern, beim Start laden |
| iOS kappt Sockets im Hintergrund | Heartbeat, Reconnect bei `onResume` |
| Play-Richtlinie: kein Dauer-Dienst für Spiele | eigene Play-Variante ohne Foreground Service |
| Runtime-Berechtigungen | erst bei Bedarf fragen, Fallback bei Ablehnung |
| Displaygrößen, Rotation, Edge-to-Edge | `GameLayout`, `CompactTheme`, `SystemBarInsets`, `configChanges` |
| Akku | Sensoren nur im offenen Spiel, seltene Relay-Pings |
| Netz: NAT, Funklöcher | 5 Relays parallel, Fallback P2P → Relay |
| Fragmentierung | `minSdk 29`, iOS 15, Sonderweg für Xiaomi-Launcher |
| Signierung und Verteilung | Keystore aus CI-Secrets; iOS ohne Developer-Account nur Sideloading |

---

## 3 Kontrollfragen der Vorlesung mit App-Bezug

### Mobile Betriebssysteme

| Kontrollfrage | Kurzantwort | Bezug zu Mobile Games |
|---|---|---|
| Welche Programmiersprachen für welches Betriebssystem? | Android: Kotlin, Java (C/C++ per NDK). iOS: Swift, Objective-C. Plattformübergreifend: Dart (Flutter), JavaScript/TypeScript (React Native), C# (.NET MAUI), Kotlin Multiplatform. | Dart für alles, Kotlin und Swift für die nativen Lücken. |
| Nachteile plattformübergreifender Frameworks? | Neue OS-Funktionen kommen verzögert, Plattform-APIs nicht vollständig, größere Apps, kein natives Look-and-Feel, Abhängigkeit vom Framework. | Gamepad-Achsen, zweites Display und Widgets brauchten nativen Code; App durch die Engine größer. |
| Besonderheit von Apps unter Android? | Jede App läuft in eigenem Prozess unter eigener Linux-User-ID (Sandbox) auf der ART; besteht aus Komponenten (Activity, Service, Broadcast Receiver, Content Provider), deklariert im Manifest; das System steuert den Lebenszyklus und darf Prozesse beenden. | `MainActivity` (singleTop), Foreground Service, Widget-Receiver, Berechtigungen im Manifest, Speichern bei `onHide`. |

### Anforderungen an mobile Software

| Kontrollfrage | Kurzantwort | Bezug zu Mobile Games |
|---|---|---|
| Welche Anforderungen ergeben sich? | Kleine, sehr verschiedene Displays; Touch, Multitouch, Gesten; Sensoren; das OS entfernt Hintergrund-Apps bei Speichermangel; geringe Rechenleistung und RAM; Energiesparen; Telefonieren muss immer möglich sein. | Responsives `GameLayout`, Gesten und Sensoren mit Fallback, Speichern bei `onHide`, Sensoren nur im Spiel, AOT, `Ticker`. |
| Welche Datenhaltungsmöglichkeiten, Vor- und Nachteile, Gegenmaßnahmen? | Szenario 1: höchstens Zugangsdaten auf dem Gerät (sicher, aber nur online). Szenario 2: zusätzlich temporäre Daten (Cache, teils offline). Szenario 3: auch permanente Daten (voll offline, aber Verlust- und Diebstahlrisiko). Gegenmaßnahmen: Verschlüsselung mit Master Key, Key Stretching, serverseitige Schlüssel, Container. | Szenario 3, nur durch die OS-Sandbox geschützt; Profil-Backup verschlüsselt; Schlüssel im Klartext als bekannte Schwachstelle. |
| Welche Möglichkeiten zur Authentifizierung? | Passwort/Passcode (lokal mit Key Stretching: PBKDF2, BCrypt), serverseitige Authentifikation, Biometrie (bequem, aber nicht zwingend sicherer), Zwei-Faktor (Wissen + Besitz, z. B. OTP), Zertifikat bzw. Schlüssel, Certificate Pinning gegen Man-in-the-Middle. | Kein Login; Identität = Schlüsselpaar (Besitzfaktor); jedes Event signiert. Kein Pinning, weil der Inhalt E2E-verschlüsselt ist. |
| Welche Kategorien von Apps gibt es? | Native Apps, Web-Apps (auch PWA), hybride Apps (Web-Inhalt in nativer Hülle); dazu plattformübergreifend nativ kompiliert. | Flutter: plattformübergreifend, nativ kompiliert; Web-Build als PWA; Street View per WebView als kleiner hybrider Anteil. |

### Muster

| Kontrollfrage | Kurzantwort | Bezug zu Mobile Games |
|---|---|---|
| Welche Architekturmuster eignen sich für mobile Apps, und warum? | Muster, die UI und Logik trennen: Logik wird testbar, die UI austauschbar, und Zustand überlebt Lebenszyklus-Ereignisse besser. MVC, MVP, MVVM, unidirektionaler Datenfluss; kombinierbar mit Observer, Singleton, Repository. | MVC im Flutter-Sinn, Observer, Singleton, Strategy, Mixins; 351 Tests dank Logik ohne Flutter. |
| Erläutern Sie MVC, MVP, MVVM. | MVC: Controller nimmt Eingaben an, ändert das Modell, die View zeigt es. MVP: Presenter vermittelt über ein View-Interface, View passiv, gut testbar. MVVM: ViewModel stellt beobachtbaren Zustand bereit, die View bindet sich daran (Data Binding), ViewModel kennt die View nicht. | Heute MVC/Observer; nächster Schritt: ViewModels als `ChangeNotifier` je Screen. |

### Entwickler werden (Monetarisierung)

| Kontrollfrage | Kurzantwort |
|---|---|
| Warum bucht Google zurück, wenn nicht per `acknowledge` bestätigt wird? | Schutz der Kunden: Wird der Kauf nicht binnen 3 Tagen bestätigt, gilt die Ware als nicht geliefert (z. B. App-Fehler), und Google erstattet. |
| Physische T-Shirts: Play Billing nutzen? | Nein. Play Billing gilt für digitale Güter; physische Waren laufen über eigene Zahlungsanbieter. |
| Abo auf dem iPhone, Nutzung auf dem Android-Tablet? | Ja, wenn der Anbieter das erlaubt. Dazu braucht es ein eigenes Konto- und Berechtigungssystem (Server oder z. B. RevenueCat), das den Kauf speichert; das Android-Gerät fragt es beim Login ab. |
| Warum sind Kaufabfragen asynchron? | Sie brauchen Netz und Nutzer-Interaktion (Bezahldialog, Bestätigung, Biometrie) und dürfen die UI nicht blockieren. |

App-Bezug: Mobile Games hat bewusst keine Käufe (Ausarbeitung, Abschnitt 11).

### MDM und EMM

| Kontrollfrage | Kurzantwort | Bezug zu Mobile Games |
|---|---|---|
| Unterschied MDM und EMM? | MDM verwaltet Geräte: Inventar, Konfiguration, Sperrcode, Verschlüsselung, Remote Wipe. EMM erweitert das auf Apps (MAM), Inhalte (MCM) und die Einbindung in Geschäftsprozesse. | Die App betrifft vor allem MAM (Verteilung, Konfiguration). |
| Technische Umsetzung? | Herstellerschnittstellen (Android Enterprise, Apple MDM-Protokoll), Agent oder Profil auf dem Gerät, Container per SDK oder App-Wrapping. | Ohne Container-SDK nur per Wrapping; Managed Google Play für die Verteilung. |
| Bestandteile? | Verwaltungsserver bzw. Konsole, Richtlinien, Agent/Profil auf dem Gerät, App-Katalog (MAM), Inhaltsverteilung (MCM), Berichte. | Managed App Configuration wäre die Schnittstelle für Richtlinien (nicht umgesetzt). |
| Lebenszyklus Smartphone vs. PC? | Kürzer, häufiger Wechsel; Aktivierung oft per Zero-Touch bzw. automatischer Registrierung; Verlust und Diebstahl häufiger, deshalb Remote Wipe; Updates kommen vom Hersteller. | Konto-Umzug per QR beim Gerätewechsel; Remote Wipe löscht das Konto. |
| Sicherheitslösungen von iOS und Android? | Sandbox, signierte Apps, Berechtigungssystem, Dateiverschlüsselung, Keychain bzw. Keystore, sicherer Start, Arbeitsprofil (Android) bzw. verwaltete Apps (iOS). | Sandbox und Berechtigungen genutzt; Keystore ist der Fix für den Klartext-Schlüssel. |
| Strategien für mobile Geräte in Firmen? | Rein dienstlich (COBO), dienstlich mit privater Nutzung (COPE), Auswahl aus einer Liste (CYOD), eigenes Gerät (BYOD). Mehr Kontrolle und Sicherheit gegen mehr Komfort und weniger Kosten; BYOD bringt Datenschutz- und Lizenzfragen. | Im Arbeitsprofil (BYOD/COPE) sind privates und dienstliches Konto automatisch getrennt. |

---

## 4 Prüfungsthemen, die die App nicht abdeckt, und wie man sie einordnet

| Thema | Status in Mobile Games | So platzierst du es |
|---|---|---|
| Monetarisierung (Billing, StoreKit, Werbung) | bewusst nicht umgesetzt | Backup-Folie B4: „Warum nicht“ und „Wie es ginge“, Kontrollfragen oben |
| Klassisches Client-Server-Backend | ersetzt durch Relays und P2P | als bewusste Alternative auf Folie 5/6 und in Frage 3 |
| SQLite / Room | nicht nötig | Folie 8: Key-Value reicht; nennen, wann eine Datenbank sinnvoll wäre |
| Login, 2FA, Biometrie | kein Login, Schlüsselpaar als Besitzfaktor | Frage „2FA“; Biometrie zur Freigabe des Keystore-Schlüssels als Ausblick |
| Certificate Pinning | bewusst nicht | Folie 10 (Notizen): Vertraulichkeit über NIP-44 |
| State Restoration API | nicht genutzt | Folie 7: eigene Persistenz, weil sie auch Wegwischen überlebt |
| Striktes MVVM | nur angenähert | Folie 6 und 13: ehrlich einordnen, ViewModels als nächster Schritt |
| AR | nicht umgesetzt | Kurzantwort oben; Unity AR aus der Vorlesung als Beispiel nennen |
| Store-Konten | Play Console registriert, kein Apple Developer Program | Backup-Folie B4 (Store-Konten), Folie 12 |
| AVD, ADB, ART | nur indirekt | ART: AOT-Code als `libapp.so`; AVD: virtuelle Sensoren und Touch-Fallback; ADB: `scrcpy` für die Demo |
| Teil „Funk“ | indirekt | Carrier-Grade NAT im Mobilfunk erklärt, warum P2P oft scheitert (Folie 11) |
| MDM / EMM | App nicht MDM-integriert | Backup-Folie B5 und Frage 10 |

---

## 5 Spickzettel (eine Seite)

> Das druckfertige Blatt für die Klausur ist [`MC_Spickzettel.pdf`](MC_Spickzettel.pdf). Es behandelt
> nur die eigene App und führt die Stichpunkte unten weiter aus.

**App:** Mobile Games · 27 Spiele · Flutter/Dart · Android 10+, iOS 15+, Web, Windows, macOS,
Linux · 42 400 Zeilen Dart · 351 Tests / 79 Dateien · nativ: 4 Kotlin-Dateien (551 Zeilen) + Swift
WidgetKit · Build 158 · kein eigener Server.

**Warum Flutter:** 1 Codebasis, 7 Plattformen · eigene Render-Engine · AOT (`libapp.so`), JIT nur
im Debug · Preis: Platform Channels (`mobilegames/device`, `mobilegames/gamepad`), größere App.
Verworfen: nativ ×2, React Native, MAUI, KMP, PWA, Unity, Firebase/Amplify.

**Architektur:** UI → Spiele (Logik reines Dart + Screen) → Core-Services (`Services.I`,
`ChangeNotifier`) → Netz/Krypto · MVC (Model `*_logic.dart`, View `build()`, Controller `State`) ·
Observer · UDF · Singleton · Strategy (`NostrClient`, `P2pTransport`) · Mixin `SavedGameState`.

**Netz:** 5 Relays (`wss`) · Publish-Subscribe · Event-Kinds ephemer: 25910 Spielersuche, 25911
Direktnachricht (Einladung, Signaling, Züge), 25912 Präsenz, 25913 Verbindungstest, 4 Chat, 30078 NIP-78 (Bestenliste, Backup, Freundescodes) ·
WebRTC DataChannel (DTLS) · STUN Google/Cloudflare · kein TURN → Relay-Fallback · Hello 2 s,
Ping 10 s, Timeout 90 s · > 64 KB über Relays in 24 000-Byte-Stücken · Sequenznummern · ab 3
Spielern Stern.

**Krypto:** NIP-44 v2: ECDH secp256k1 → HKDF-Extract (Salt `nip44-v2`) → HKDF-Expand (32-Byte-Nonce,
76 Byte) → ChaCha20 + HMAC-SHA256, Padding, MAC in konstanter Zeit · Schnorr BIP-340 auf jedes
Event.

**Lebenszyklus:** resumed → inactive → hidden → paused → detached · `onHide` speichern (21 Spiele) ·
`onResume` Relays neu verbinden (iOS kappt Sockets) · Heartbeat 30 s · `configChanges` gegen
Neustart bei Rotation · Foreground Service `remoteMessaging` (nicht im Play-Build) ·
State Restoration nicht genutzt (überlebt kein Wegwischen).

**Daten:** SharedPreferences (JSON) · iOS Keychain `first_unlock` · Backup NIP-44 auf Relays ·
Szenario 3 · kein SQLite.

**Sensoren:** Beschleunigung (Labyrinth, ~50 Hz) · Schütteln: 3 × > 12 m/s² in 700 ms, 1,2 s Pause
· Gyroskop (Darts) · Kamera (QR) · GPS (nur auf Tap) · Gamepad · 2. Display · Fallback Touch.

**Berechtigungen:** Runtime: Standort, Kamera, `POST_NOTIFICATIONS` (13+) · install-time: Internet,
Netzstatus, WLAN, Vibration, Wake Lock, Foreground Service · iOS: Kamera, Standort, Lokales Netz,
Mikrofon (nur für WebRTC gefordert).

**Schwachstellen → Fix:** Schlüssel Klartext → Keystore · Android `SHA-256(ANDROID_ID)` = 64 Bit →
Zufallsschlüssel + Export mit PBKDF2/Argon2 · `allowBackup` → Backup-Regeln · Löschen auf Relays nicht erzwingbar →
Einträge leeren · Metadaten → offengelegt, eigenes Relay · kein Pinning (bewusst, E2E).

**MDM:** Arbeitsprofil = eigene ANDROID_ID = eigenes Konto · Managed Google Play · UDP gesperrt →
Relay über 443 · Remote Wipe löscht Konto · Managed App Config fehlt.

**Mobile-Herausforderungen:** Akku · Konnektivität (CGNAT im Mobilfunk) · Displays (560 dp und
> 1,3 × Höhe → Seitenleiste, Edge-to-Edge ab Android 15) · Fragmentierung (`minSdk 29`) ·
Performance (`Ticker` in 11 Spielen, 19 `CustomPainter`).

**Build:** GitHub Actions · Gate: `flutter analyze` + 351 Tests · APK, AAB → Play Internal Testing
· IPA unsigniert → AltStore · Windows, macOS (Homebrew), Linux (.deb) · Web → GitHub Pages · Play
Console 25 $ einmalig, Apple 99 €/Jahr (fehlt).

**Billing (Vorlesung):** acknowledge binnen 3 Tagen, sonst Erstattung · physische Güter nicht über
Play Billing · plattformübergreifendes Abo nur mit eigenem Konto-System · Kauf asynchron (Netz,
Nutzer-Dialog).
