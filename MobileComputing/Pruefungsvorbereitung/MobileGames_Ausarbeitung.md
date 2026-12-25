# Mobile Games – Ausarbeitung zur App-Präsentation

**27 Spiele, null Server.** Eine Flutter-App für Android, iOS, Web und Desktop mit serverlosem
Multiplayer über Nostr-Relays und WebRTC.

Modul Mobile Computing, Teil „Apps“ (Prof. Dr. Martin Hüfner), RH Köln · Vortrag am 18.12.2026
Referent: Robin Wagner · Web-App: <https://sommer2019.github.io/MobileGames/> ·
Code: <https://github.com/Sommer2019/MobileGames>

> Ausführliche Fassung zum Lernen und für Nachfragen. Das Handout für die Zuhörer ist die Doppelseite
> [`MobileGames_Handout.md`](MobileGames_Handout.md) bzw. `MobileGames_Handout.pdf`.
> Alle Zahlen, Dateinamen und Code-Stellen stammen aus dem Repository (Stand `main`, Build 158).
> Die Folien dazu: `MobileGames_Praesentation.pptx` (Sprechtext in den Notizen).
> Fragen und Klausurvorbereitung: [`MobileGames_Fragen_und_Klausur.md`](MobileGames_Fragen_und_Klausur.md).

---

## Steckbrief

| | |
|---|---|
| Plattformen | Android 10+ (`minSdk 29`), iOS/iPadOS 15+ (Widgets ab 17), Web/PWA, Windows, macOS 12+, Linux |
| Sprache, Framework | Dart mit Flutter (CI: Flutter 3.47.6); nativ: Kotlin (4 Dateien, 551 Zeilen), Swift (WidgetKit) |
| Umfang | 27 Spiele, ca. 42 400 Zeilen Dart in `lib/`, 351 Tests in 79 Testdateien |
| Netz | 5 öffentliche Nostr-Relays (`wss://`), WebRTC DataChannel, öffentliche STUN-Server, **kein eigener Server** |
| Krypto | Schnorr-Signaturen (BIP-340), Ende-zu-Ende nach NIP-44 v2 (ECDH secp256k1, HKDF, ChaCha20, HMAC-SHA256) |
| Speicherung | SharedPreferences (Key-Value, JSON), iOS Keychain für den Schlüssel, verschlüsseltes Profil-Backup auf den Relays |
| Hardware | Beschleunigungssensor, Gyroskop, Kamera (QR), GPS, Gamepad, zweites Display, Vibration, Audio |
| Wichtige Pakete | `flutter_webrtc`, `web_socket_channel`, `bip340`, `pointycastle`, `sensors_plus`, `mobile_scanner`, `geolocator`, `flutter_foreground_task`, `flutter_local_notifications`, `home_widget`, `flutter_secure_storage` |
| Build und Verteilung | GitHub Actions; APK, AAB (Play Internal Testing), unsignierte IPA, Windows, macOS (Homebrew), Linux (.deb), Web (GitHub Pages) |

---

## 1 Problem und Motivation

- Spieleabend mit Freunden, die verstreut wohnen, ohne dass sich jeder erst registrieren muss.
- Übliche Spiele-Apps verlangen ein Konto, zeigen Werbung und schicken Nutzungsdaten an
  Analysedienste.
- Ein eigener Server bedeutet laufende Kosten, Betrieb, Absicherung und DSGVO-Pflichten für die
  gespeicherten Daten.
- **Ziel:** eine App für alle Geräte, ohne Konto und ohne eigenen Server.

| Stakeholder | Interesse |
|---|---|
| Spieler (Freundeskreis, Familie) | sofort spielen, kein Konto, jedes Gerät |
| Prof. Hüfner / Kurs (Auftraggeber, Bewertung) | saubere Architektur, mobile Konzepte |
| Sicherheits- und Datenschutzbeauftragte | keine Datenlecks, DSGVO-konform |
| App-Stores (Google, Apple) | Richtlinien: Hintergrunddienste, Signierung, Review |
| Betreiber der Nostr-Relays und STUN-Server | faire Nutzung, kein Spam |
| Ich als Entwickler | keine Betriebskosten, wartbar, testbar |

**Was die App einfacher macht:** kein Konto, Freund hinzufügen per Code oder QR in Sekunden,
dieselbe App auf Handy, Tablet, PC und im Browser.
**Wie sie unterhält:** 27 Spiele von Schach bis Billard, Turniermodus mit Punktetabelle,
Bestenliste, Zuschauen bei Freunden, Bewegungssteuerung.

---

## 2 Funktionsumfang

- **27 Spiele** (`lib/games/registry.dart`), online, zu mehreren an einem Gerät oder gegen den
  Computer.
  - *Mehrspieler:* Schach, Dame, Mühle, Schiffe versenken, Vier in einer Reihe, Würfelkönig
    (Kniffel), Käsekästchen, Ludo, Domino, Sternhalma, Bingo, Letzte Karte, Stichprophet,
    Stapelfix, Schocken, Geobingo, Wo bin ich?, Länderquiz, Darts, Billard.
  - *Einzelspieler:* Kugellabyrinth, Pfeile, Würfelbecher, Snake, Solitär, Sudoku, Mahjong.
- Freundesliste mit Online-Status, Chat, Turniere, Bestenliste, Zuschauen.
- Homescreen-Widgets: „Würfel“ und „Spieleabend“ (Android: `AppWidgetProvider` in Kotlin; iOS:
  WidgetKit in Swift, Datenaustausch über eine App Group).
- Controller und Dual-Screen-Handhelds (AYN Thor): zweite Flutter-Engine auf dem zweiten Display
  über die Android-`Presentation`-API.

**Bewusst weggelassen**

| Funktion | Warum nicht |
|---|---|
| Login mit E-Mail oder Telefonnummer | ein Schlüsselpaar reicht als Identität, keine Stammdaten |
| Werbung und Tracking | kein Consent-Banner (CMP), kein ATT-Dialog, keine Datenweitergabe |
| In-App-Käufe | sichere Kaufprüfung braucht einen Server (Server-Side Verification) |
| Push über FCM/APNs | braucht einen Server mit Schlüssel; stattdessen Foreground Service (Android) |
| TURN-Server | kostet Traffic und Betrieb; stattdessen verschlüsselter Fallback über die Relays |
| Sprachchat | Mikrofon-Berechtigung und Bandbreite; Text-Chat genügt |

---

## 3 Technologie-Entscheidung: Flutter

| Kriterium | **Flutter** ✔ | Nativ (Kotlin + Swift) | React Native | .NET MAUI | KMP + Compose MP | PWA |
|---|---|---|---|---|---|---|
| Codebasen | **1** | 2 | 1 | 1 | 1 (Logik), UI weitgehend | 1 |
| Eigene Spielgrafik (Canvas) | **✔ eigene Engine** | ✔ | ◐ Zusatz-Libs | ◐ | ✔ | ◐ |
| Web und Linux | **✔** | ✖ | ◐ Web teilweise, Linux ✖ | ✖ | ◐ Desktop ✔, Web Beta | ✔ |
| Widgets, Hintergrund, 2. Display | **◐ per Platform Channel** | ✔ | ◐ native Module | ◐ | ◐ (Android ✔) | ✖ |
| WebRTC und secp256k1 verfügbar | **✔** | ✔ | ✔ | ◐ | ◐ | ✔ |
| Ausführung | **AOT → Maschinencode** | nativ | JS-Engine (Hermes) | .NET (AOT/JIT) | nativ | Browser |

**Warum Flutter**
- Eine Codebasis für sieben Plattformen; bei 27 Spielen wäre zweimal nativ doppelte Arbeit.
- Eigene Render-Engine (Impeller/Skia): Spielbretter, Karten und Billard sehen überall
  pixelgleich aus. 19 `CustomPainter` zeichnen die Spielfelder.
- Release-Builds sind AOT-kompiliert (`libapp.so` mit ARM-Maschinencode), keine JavaScript-Brücke.
  Debug läuft per JIT mit Hot Reload, Web wird zu JavaScript bzw. WebAssembly kompiliert.

**Verworfene Alternativen**
- *Zweimal nativ:* doppelter Aufwand, kein Web und kein Linux aus derselben Codebasis.
- *React Native:* JS-Engine, Spielgrafik nur mit Zusatzbibliotheken, kein Linux.
- *.NET MAUI:* weder Web noch Linux.
- *Kotlin Multiplatform:* Logik teilbar, Compose für Web noch Beta, iOS-UI weniger ausgereift.
- *Reine PWA:* keine Homescreen-Widgets, kein Hintergrunddienst, kein zweites Display. Die
  Web-App gibt es trotzdem, als zusätzliches Build-Ziel.
- *Unity:* Spiel-Engine, stark bei 3D und Physik. Die App besteht aber zu großen Teilen aus
  klassischen Bildschirmen (Listen, Chat, Freunde, Einstellungen, Widgets), die in Unity mühsam
  sind; die App würde größer, der Web-Export (WebGL) schwerer. Für 2D-Bretter reichen
  `CustomPainter` und `Ticker`, deshalb auch keine Flutter-Spiel-Engine wie Flame.
- *Backend-as-a-Service (Firebase, AWS Amplify):* weniger Eigenbau, aber Konto beim Anbieter,
  Kosten ab einer gewissen Nutzung, Datenverarbeitung in fremder Cloud.

**Der Preis:** Für Widgets, Gamepad-Sticks und das zweite Display braucht es trotzdem nativen Code,
angebunden über Platform Channels:
`MethodChannel('mobilegames/device')` (ANDROID_ID, natürliche Ausrichtung),
`EventChannel('mobilegames/gamepad')` (Analog-Sticks, die Flutter ignoriert; `MainActivity` fängt
sie in `dispatchGenericMotionEvent` ab) und ein Companion-Channel für den zweiten Bildschirm.
Außerdem ist die App durch die mitgelieferte Engine größer.

**Einordnung nach Vorlesung (nativ / Web / hybrid):** Flutter ist plattformübergreifend und
nativ kompiliert, also kein Hybrid im Cordova-Sinn (keine WebView als UI). Einen kleinen hybriden
Anteil gibt es: Die Geo-Spiele binden Street View über eine WebView ein (`webview_flutter`).

---

## 4 Architektur: vier Schichten, kein Backend

```mermaid
flowchart TB
  subgraph Geraet["Gerät: Flutter-App, eine Dart-Codebasis"]
    UI["UI-Schicht · lib/ui<br/>Screens als StatefulWidget"]
    Games["Spiele · lib/games<br/>Logik: reines Dart · Screen: Widget"]
    Core["Core-Services · Singleton Services.I<br/>Account · Chat · Matchmaker · Leaderboard<br/>SavedGames · Notifications · BackgroundService"]
    Net["Netz und Krypto · lib/core/net, lib/core/nostr<br/>RelayPool · Messenger NIP-44 · GameSession · WebRtcTransport"]
    Store[("SharedPreferences<br/>iOS Keychain")]
    Native["Native Schicht über Platform Channels<br/>Kotlin: ANDROID_ID, Gamepad, 2. Display, Widgets<br/>Swift: WidgetKit"]
  end
  Relays[["5 öffentliche Nostr-Relays · wss"]]
  STUN[["STUN · Google, Cloudflare"]]
  Peer["Gerät des Mitspielers"]

  UI --> Games
  UI --> Core
  Games --> Core
  Core --> Net
  Core --> Store
  UI -.-> Native
  Net <-->|"Signaling, Chat, Fallback · E2E-verschlüsselt"| Relays
  Net -.->|"NAT-Traversal"| STUN
  Net <-->|"WebRTC DataChannel · DTLS"| Peer
  Relays <--> Peer
```

### Muster

| Muster | Umsetzung im Code |
|---|---|
| **MVC im Flutter-Sinn** | *Model* = `*_logic.dart` (z. B. `ConnectFourGame`, kein Flutter-Import). *View* = `build()`. *Controller* = die `State`-Klasse: nimmt Taps an, ruft das Modell, schickt den Zug an die Session. |
| **Observer** | App-weite Zustände als `ChangeNotifier` / `ValueNotifier` (9 bzw. 13 Stellen), beobachtet mit `ListenableBuilder`. |
| **Unidirektionaler Datenfluss** | Tap → Modell ändern → `setState` → `build()` zeigt den neuen Zustand. |
| **Singleton** | `Services.I` bündelt Konto, Chat, Matchmaker, Bestenliste, Benachrichtigungen. |
| **Strategy / Dependency Injection** | `NostrClient` und `P2pTransport` sind Interfaces; in Tests ersetzt ein In-Memory-Bus (`test/fake_nostr.dart`) die Relays. |
| **Mixin** | `SavedGameState` gibt 21 Spielen Speichern und Fortsetzen. |

**Ehrliche Einordnung:** Das kommt MVVM nahe, ein eigenes ViewModel pro Screen gibt es aber nicht.
Präsentationslogik steckt im `State` (302× `setState`). Bewusst kein BLoC oder Riverpod: weniger
Abhängigkeiten.

### Datenfluss am Beispiel „Vier in einer Reihe“

```mermaid
flowchart LR
  Tap["Tap auf Spalte"] --> Ctrl["State-Klasse<br/>(Controller)"]
  Ctrl -->|"setState(() => game.drop(col))"| Model["ConnectFourGame<br/>(Modell, reines Dart)"]
  Model --> Build["build()<br/>(View)"]
  Ctrl -->|"setup.send({'t': 'drop', 'col': col})"| Session["GameSession"]
  Session -->|"P2P oder Relay"| Gegner["Gerät des Gegners"]
  Gegner -->|"Zug des Gegners"| Session
  Session -->|"messages-Stream"| Ctrl
```

### Netz: Publish-Subscribe plus Peer-to-Peer

Statt Client-Server mit Unternehmensbackend nutzt die App **Publish-Subscribe** über öffentliche
Nostr-Relays und **Peer-to-Peer** über WebRTC. Ab drei Spielern bildet der Raum einen **Stern**:
Der Host hält zu jedem Gast eine eigene Verbindung und legt die Reihenfolge der Züge für alle fest
(`room.dart`).

```mermaid
sequenceDiagram
  participant A as Gerät A (Host)
  participant R as Nostr-Relays (5×, wss)
  participant B as Gerät B (Gast)
  A->>R: Einladung (ephemer, NIP-44, signiert)
  R->>B: zustellen, Relay speichert nicht
  B->>R: Annahme
  R->>A: Annahme
  A->>R: hello, alle 2 s bis Antwort
  B->>R: hello
  Note over A,B: beide fragen STUN (Google, Cloudflare) nach ihrer öffentlichen Adresse
  A->>R: SDP-Offer + ICE-Kandidaten
  R->>B: weiterleiten
  B->>R: SDP-Answer + ICE-Kandidaten
  R->>A: weiterleiten
  alt NAT erlaubt Direktverbindung
    A-->>B: WebRTC DataChannel (DTLS) · Anzeige „P2P“
  else strenges NAT, kein TURN-Server
    A->>R: Züge NIP-44-verschlüsselt · Anzeige „Relay“
    R->>B: weiterleiten
  end
```

Details aus `lib/core/net/game_session.dart`:
- *Hello* alle 2 s, bis die Gegenseite antwortet; erst dann startet WebRTC, damit keine
  Signaling-Nachricht verloren geht.
- *Ping* alle 10 s; nach 90 s ohne Lebenszeichen gilt der Gegner als weg. Über die Relays wird
  seltener gepingt, um die öffentlichen Relays zu schonen.
- *Reihenfolge:* Sequenznummern halten die Reihenfolge, auch beim Wechsel zwischen P2P und Relay.
- *Große Nachrichten* über 64 KB (z. B. die ganze Partie für einen neuen Zuschauer) gehen immer
  über die Relays, dort in Stücke zu 24 000 Byte geteilt.
- *Nostr-Event-Arten:* ephemere Events, die Relays nicht speichern: 25910 Spielersuche, 25911
  Direktnachricht (Einladung, Signaling, Züge), 25912 Präsenz, 25913 Verbindungstest; Chat als kind 4 (NIP-44-verschlüsselt, gespeichert für Offline-Zustellung); Bestenliste,
  Profil-Backup und Freundescodes als ersetzbares Event (kind 30078, NIP-78).

---

## 5 App-Lebenszyklus

```mermaid
stateDiagram-v2
  direction TB
  [*] --> resumed: Start, main lädt Prefs
  resumed --> inactive: Anruf, App-Switcher
  inactive --> resumed: onResume, Relays neu verbinden
  inactive --> hidden: onHide, Spielstand speichern
  hidden --> paused: Android onStop, iOS Hintergrund
  paused --> hidden
  hidden --> inactive: onShow
  paused --> detached
  detached --> [*]
  note right of paused
    Hier darf das OS den Prozess beenden.
    Kaltstart: initState liest save.* aus den Prefs
  end note
```

```dart
// lib/core/saved_games.dart (gekürzt)
mixin SavedGameState<T extends StatefulWidget> on State<T> {
  @override
  void initState() {
    super.initState();
    _lifecycle = AppLifecycleListener(onHide: persistGame); // App verlässt den Vordergrund
    final data = SavedGames.read(key);                       // synchron, Prefs schon in main() geladen
    if (data != null) restoreGame(data);                     // → „Spielstand fortgesetzt“
  }
  @override
  void dispose() { persistGame(); _lifecycle?.dispose(); super.dispose(); }
}
```

- **Zustände in Flutter:** `resumed`, `inactive`, `hidden`, `paused`, `detached`. Android:
  `onPause()` → inactive, `onStop()` → hidden → paused. iOS: `willResignActive` → inactive,
  `didEnterBackground` → hidden → paused.
- **Speichern bei `onHide`:** 21 Spiele schreiben ihren Stand nach SharedPreferences, sobald die App
  unsichtbar wird. Das überlebt Prozess-Tod, Wegwischen und Geräteneustart.
- **Eigene Persistenz statt State Restoration:** `savedInstanceState` bzw. Flutters
  `RestorationMixin` stellen nur nach einem vom **System** beendeten Prozess wieder her, nicht nach
  Wegwischen durch den Nutzer. Für Spiele ist „Fortsetzen“ gewollt, deshalb eigene Persistenz.
- **Online-Partien** werden nicht gespeichert. Stirbt der Prozess, meldet der Gegner nach 90 s
  „Gegner hat das Spiel verlassen“.
- **Netz beim Zurückkehren** (`main.dart`): `onResume` baut die Relay-Verbindungen neu auf
  (erzwungen auf iOS, im Web und nach mehr als 1 min), danach meldet `presence.announce()` den
  Online-Status. Grund: iOS kappt Sockets im Hintergrund ohne Fehlermeldung. Ein Heartbeat alle
  30 s findet tote Verbindungen.
- **Pausieren:** Snake pausiert bei `onHide`, Sudoku stoppt die Uhr über
  `WidgetsBindingObserver.didChangeAppLifecycleState`.
- **Rotation:** Die Activity wird nicht neu erzeugt (`configChanges` im Manifest), Flutter zeichnet
  nur das Layout neu. `GameLayout` schaltet ab 560 dp Breite **und** Breite > 1,3 × Höhe auf eine
  Seitenleiste um.
- **Nativer Lebenszyklus:** `MainActivity.onStart/onStop/onDestroy` starten und stoppen den
  zweiten Bildschirm. `launchMode="singleTop"` verhindert doppelte Activities beim Öffnen über
  Widget-Links.
- **Hintergrund auf Android:** Ein Foreground Service (Typ `remoteMessaging`) hält die Verbindung
  für Einladungen offen und ist abschaltbar. Die Play-Store-Variante enthält ihn nicht (siehe 8).

---

## 6 Datenhaltung

| Daten | Wo | Schutz |
|---|---|---|
| Privater Schlüssel (Identität) | SharedPreferences; iOS zusätzlich Keychain | App-Sandbox; Keychain `first_unlock` |
| Name, Freundesliste | SharedPreferences + Backup auf den Relays (NIP-78) | Backup NIP-44-verschlüsselt |
| Spielstände (`save.*`), Einstellungen | SharedPreferences | App-Sandbox, **Klartext** |
| Chatverlauf | lokal + auf den Relays (für Offline-Zustellung) | NIP-44 Ende-zu-Ende |
| Bestwerte | lokal + öffentlich auf den Relays | signiert, nicht geheim |
| Widget-Daten | App Group (iOS) / Prefs (Android) | Sandbox |

- **Key-Value statt Datenbank:** keine relationalen Daten, keine großen Mengen, keine Abfragen über
  viele Datensätze. SQLite oder Room lohnten sich erst bei durchsuchbarem Chatverlauf oder
  Statistiken über Tausende Partien.
- **Offline:** alle Einzelspiele und das Spielen an einem Gerät funktionieren ohne Netz.
- **Einordnung nach Vorlesung:** **Szenario 3** (Zugangs-, temporäre und permanente Daten auf dem
  Gerät). Geschützt wird nur durch das Betriebssystem (Sandbox, Geräteverschlüsselung), nicht durch
  eine eigene Verschlüsselung mit Passcode und Key Stretching.
- **Umkehrung des Grundsatzes** „je weniger Daten auf dem Gerät, desto sicherer“: Ohne Server ist
  das Gerät die Quelle der Wahrheit. Deshalb gibt es das verschlüsselte Profil-Backup
  (`profile_backup.dart`) und den Konto-Umzug per QR-Code (`account_transfer.dart`).
- **Wiederherstellung nach Neuinstallation:** iOS über die Keychain; Android leitet den Schlüssel aus
  der ANDROID_ID ab (Schwachstelle, siehe 8).

---

## 7 Hardware, Sensoren, Schnittstellen

| Hardware / Schnittstelle | Library | Einsatz | Fallback |
|---|---|---|---|
| Beschleunigung (mit Schwerkraft) | `sensors_plus` | Kugellabyrinth, mit Kalibrierung | Touch / Stick |
| Lineare Beschleunigung | `sensors_plus` | Schütteln zum Würfeln, Ludo | Würfeln-Knopf |
| Gyroskop + Beschleunigung | `sensors_plus` | Darts-Wurf aus der Hand | Wischgeste |
| Kamera | `mobile_scanner` | Freundes-QR-Code | Code eintippen |
| GPS | `geolocator` | eigener Ort für „Wo bin ich?“, nur auf Tap | Ort auf Karte wählen |
| Gamepad-Sticks | eigener `EventChannel` (Kotlin) | Steuerung auf Handhelds | Touch |
| Zweites Display | `Presentation` + zweite Flutter-Engine | AYN Thor: Block, Hand, Karte unten | ein Bildschirm |
| Netzwerk | `web_socket_channel`, `flutter_webrtc` | Relays, P2P | Relay-Pfad |
| Vibration, Audio | `vibration`, `audioplayers` | Haptik, Soundeffekte | stumm |

```dart
// lib/core/shake.dart – Schütteln = 3 Ausschläge über 12 m/s² innerhalb von 700 ms
bool add(double x, double y, double z, DateTime time) {
  if (sqrt(x * x + y * y + z * z) < threshold) return false;   // threshold = 12
  ...
  if (_peaks.length >= minPeaks) { _lastShake = time; return true; } // danach 1,2 s Pause
}
```

- **Abtastrate:** `SensorInterval.gameInterval` (ca. 20 ms, also rund 50 Werte pro Sekunde).
  Sensoren laufen nur, solange der Screen offen ist (`dispose` → `cancel()`), das spart Akku.
- **Achsen:** Auf Handhelds mit natürlicher Querausrichtung folgen die Sensorachsen dem Querformat;
  `naturalLandscape()` fragt das nativ ab.
- **Web/iOS Safari:** Bewegungssensoren brauchen eine Erlaubnis, die nur nach einer Nutzergeste
  gefragt werden darf. Ein globaler `Listener(onPointerUp: requestMotionPermission)` erledigt das.
- **Emulator:** Der AVD hat virtuelle Sensoren in den „Extended Controls“. Fehlt ein Sensor, greift
  der Touch-Fallback.
- **Kein Bluetooth, kein NFC:** Lokal spielt man „Pass & Play“ an einem Gerät, online über das
  Internet.

---

## 8 Berechtigungen und Sicherheit

### Berechtigungen

| Berechtigung | Art | Wofür |
|---|---|---|
| `INTERNET`, `ACCESS_NETWORK_STATE`, `CHANGE_NETWORK_STATE`, `ACCESS_WIFI_STATE` | install-time | Relays (WebSocket), WebRTC |
| `VIBRATE` | install-time | Haptik |
| `ACCESS_FINE_LOCATION` / `ACCESS_COARSE_LOCATION` | Runtime | „Wo bin ich?“: eigener Ort, nur auf Tap |
| `CAMERA` (per Manifest-Merge aus `mobile_scanner`) | Runtime | Freundes-QR-Code scannen |
| `POST_NOTIFICATIONS` | Runtime (Android 13+) | Einladungen, Chat im Hintergrund |
| `FOREGROUND_SERVICE`, `FOREGROUND_SERVICE_REMOTE_MESSAGING`, `WAKE_LOCK` | install-time | Erreichbarkeit (nicht im Play-Build) |
| `REQUEST_IGNORE_BATTERY_OPTIMIZATIONS` | Spezial-Dialog | Verbindung im Standby (nicht im Play-Build) |
| iOS: Kamera, Standort (When In Use), Lokales Netz, Mikrofon* | Usage Description | *Mikrofon: von der WebRTC-Bibliothek gefordert, ungenutzt; ohne Eintrag lehnt Apple den Build ab |

- Runtime-Berechtigungen fragt die App erst im Moment des Bedarfs.
- `uses-feature accelerometer required="false"`: Die App ist auch ohne Sensor installierbar.
- **Play-Store-Variante:** Google erlaubt einem Spiel keinen dauerhaften Foreground Service. Das
  Source-Set `src/play/AndroidManifest.xml` entfernt per `tools:node="remove"` den Dienst und drei
  Berechtigungen; dazu kommt `--dart-define=PLAY_STORE=true`.

### Bedrohungen und Maßnahmen

| Bedrohung | Maßnahme | Restrisiko |
|---|---|---|
| Relay liest mit | NIP-44: ECDH (secp256k1) → HKDF → ChaCha20 + HMAC-SHA256, Padding | Metadaten (wer mit wem, wann, IP) sichtbar |
| Gefälschte Nachrichten | jedes Event Schnorr-signiert (BIP-340), MAC-Prüfung in konstanter Zeit | – |
| Spam / Flooding | FloodGuard (5 Nachrichten / 10 s), Blockieren, Melden, Zuschauen nur für Freunde | öffentliche Bestenliste |
| Cheating in der Bestenliste | Plausibilitätsgrenzen; „proven“: nachspielbare Partie mit deterministischem Zufall | ohne Server nicht beweisbar |
| Zugriff auf das Gerät | App-Sandbox, Gerätesperre | **Schlüssel im Klartext**, auf Android aus ANDROID_ID abgeleitet |
| Gegner sieht die IP (P2P) | in der Datenschutzerklärung offengelegt, Relay-Pfad möglich | IP-Adresse |

### NIP-44 in vier Schritten

1. **ECDH** auf secp256k1: mein privater + dein öffentlicher Schlüssel → gemeinsames Geheimnis.
2. **HKDF-Extract** mit Salt `nip44-v2` → Conversation Key.
3. **HKDF-Expand** mit 32 Byte Zufalls-Nonce → 76 Byte Schlüsselmaterial.
4. **ChaCha20** (Schlüssel 32, Nonce 12) verschlüsselt, **HMAC-SHA256** (Schlüssel 32) schützt.
   Padding verbirgt die Nachrichtenlänge; der MAC wird zuerst und in konstanter Zeit geprüft.

### Schwachstellen und Fix

| Schwachstelle | Fix |
|---|---|
| Privater Schlüssel im Klartext in `FlutterSharedPreferences.xml` | `flutter_secure_storage` auch auf Android (Android Keystore, AES-GCM) |
| Android: `key = SHA-256("mobilegames-account-v1:" + ANDROID_ID)`, also nur 64 Bit Entropie; wer die ID kennt (Root), kennt den Schlüssel | Zufallsschlüssel, gesichert über Block Store API oder passwortgeschützten Export mit Key Stretching (PBKDF2/Argon2) |
| `allowBackup` nicht gesetzt (Default `true`): Schlüssel landet im Android Auto Backup | `dataExtractionRules` bzw. Backup-Regeln setzen |
| Löschen auf fremden Relays nicht erzwingbar | „Konto löschen“ leert die eigenen Einträge und schickt signierte Löschaufträge (NIP-09, NIP-62) |
| Metadaten für Relays sichtbar | offengelegt; im Firmenumfeld eigenes Relay betreiben |

**Bewusst kein Certificate Pinning:** Die Vertraulichkeit hängt an NIP-44, nicht an TLS. Die Relays
gelten per Design als nicht vertrauenswürdig. TLS (`wss://`) schützt nur Metadaten gegen Mithörer
im Netz. Pinning bräche bei jedem Zertifikatswechsel eines fremden Relays.

**DSGVO:** Der Public Key ist ein Pseudonym und damit personenbezogen. Datenminimierung: keine
E-Mail, keine Telefonnummer, kein Tracking. Die Datenschutzerklärung (`docs/datenschutz.html`) wird
mit der Web-App veröffentlicht.

### Die App unter MDM

| MDM-/EMM-Aspekt | Verhalten von Mobile Games | Verbesserung |
|---|---|---|
| Arbeitsprofil (Android Enterprise) | eigener Nutzer = eigene ANDROID_ID = getrenntes Konto | passt bereits |
| App-Verteilung (MAM) | APK aus GitHub bei gesperrten Quellen unmöglich, IPA unsigniert | Managed Google Play, Apple Business Manager |
| Firewall / Proxy | UDP (WebRTC) oft blockiert → Relay über `wss://` Port 443 | Relay-Liste konfigurierbar machen |
| Remote Wipe | löscht die Sandbox und damit das Konto | Konto-Umzug vorher per QR |
| Geräteverschlüsselung, Sperrcode | mildert den Klartext-Schlüssel „at rest“ | trotzdem Android Keystore |
| Managed App Configuration | nicht umgesetzt | z. B. Online-Funktionen per Richtlinie aus |

Vorlesung: MDM verwaltet Gerät und Konfiguration; EMM = MDM + MAM (Apps) + MCM (Inhalte). Mobile
Games betrifft vor allem MAM. In eine Containerlösung käme die App nur per App-Wrapping, da sie kein
Container-SDK einbindet.

---

## 9 Mobile-spezifische Herausforderungen

| Herausforderung | Umsetzung im Code |
|---|---|
| Akku | Sensor-Streams nur bei offenem Screen; Relay-Pings seltener als P2P-Pings; Foreground Service abschaltbar |
| Schwankende Konnektivität | 5 Relays parallel (`relay_pool.dart`), Heartbeat 30 s, Reconnect bei Resume, Fallback P2P → Relay |
| Displaygrößen | `GameLayout` (Seitenleiste im Querformat), `CompactTheme` unter 520 dp Höhe, `SystemBarInsets` für Edge-to-Edge ab Android 15, zweiter Bildschirm |
| OS-Fragmentierung | `minSdk 29`, iOS 15 (Widgets ab 17), Core Library Desugaring, Xiaomi-Launcher brauchen exportierte Widget-Receiver |
| Performance | AOT-Maschinencode, `Ticker` (synchron zum Bildschirm-Refresh) statt `Timer` in 11 Spielen, 19 `CustomPainter` |

**Bezug zum Teil „Funk“:** Im Mobilfunk sitzen Geräte meist hinter **Carrier-Grade NAT**, oft
symmetrisch. Ohne TURN-Server scheitert P2P dann; der Relay-Fallback ist auf Mobilfunk der
Normalfall, nicht die Ausnahme.

---

## 10 Build, Test, Deployment

```mermaid
flowchart LR
  P["git push"] --> T["Job test<br/>flutter analyze<br/>flutter test, 351 Tests"]
  T --> AND["Android<br/>APK + AAB"]
  T --> IOS["iOS / iPadOS<br/>IPA ohne Signatur"]
  T --> DESK["Windows · macOS · Linux"]
  T --> WEB["Web-App / PWA"]
  AND --> PLAY["Google Play<br/>Internal Testing"]
  AND --> REL["GitHub Release<br/>Build N"]
  IOS --> REL
  DESK --> REL
  WEB --> PAGES["GitHub Pages"]
  REL --> BREW["Homebrew Cask"]
```

- **Qualitäts-Gate:** Jeder Push durchläuft `flutter analyze` und 351 Unit- und Widget-Tests; nur
  wenn beides grün ist, entstehen die Builds.
- **Tests:** 79 Testdateien: Spielregeln, Krypto (NIP-44), Matchmaking, Netzwerk mit Fake-Relays,
  Widgets. Die Netztests laufen ohne Netz, weil `NostrClient` ein Interface ist. Keine
  Integrationstests auf echten Geräten.
- **Build-System:** Flutter-Tool → Gradle (Kotlin DSL, Java 17, Core Library Desugaring) bzw. Xcode.
  Versionsnummer = `github.run_number`. Flutter-Version im CI fest auf 3.47.6.
- **Signierung:** `ANDROID_KEYSTORE_BASE64` aus den Repository-Secrets wird zu `key.properties`.
  Ohne Secret signiert das CI mit einem Debug-Key, der bei jedem Lauf neu entsteht; Updates über
  die alte Version scheitern dann.
- **Stores:** Die App-ID `de.sommer.mobilegames` ist in der Play Console registriert (einmalig
  25 $); die CI lädt das AAB ins Internal Testing. Für den App Store fehlt das Apple Developer
  Program (99 €/Jahr), deshalb Sideloading per AltStore (7 Tage gültig).
- **Weitere Kanäle:** Windows-Installer (unsigniert → SmartScreen-Warnung), `.dmg` und
  Homebrew-Cask, `.deb`, Web-App auf GitHub Pages inklusive Datenschutzerklärung.

---

## 11 Monetarisierung: bewusst nicht

| Warum nicht | Wie es ginge |
|---|---|
| Freies Hobby- und Studienprojekt, keine Kosten zu decken | Freemium: Basis frei, „Supporter“ als Non-Consumable |
| Sichere Kaufprüfung braucht einen Server (Server-Side Verification) | Android: Play Billing, `acknowledgePurchase` binnen 3 Tagen |
| Werbung hieße Consent-Banner (CMP) und ATT-Dialog | iOS: StoreKit 2, signierte Transaktion (JWS) prüfen, `transaction.finish()` |
| Clientseitige Freischaltung ist auf gerooteten Geräten manipulierbar | Ohne eigenes Backend: RevenueCat prüft plattformübergreifend |

---

## 12 Lessons Learned und Ausblick

| Gut | Schwierig | Nächstes Mal |
|---|---|---|
| Eine Codebasis für alle Plattformen | iOS kappt Sockets im Hintergrund | Schlüssel von Anfang an im Keystore |
| Fakes machen Netzcode ohne Netz testbar | Play verbietet Dauer-Dienste für Spiele | ViewModels statt Logik im Widget-State |
| Spiellogik ohne Flutter: schnell getestet | NAT ohne TURN, Web-Bitshifts, Linux-Audio | Integrationstests auf echten Geräten |
| CI baut alle Plattformen bei jedem Push | Sensoren streuen je Gerät: Kalibrierung nötig | Konto-Löschung von Anfang an mitdenken |

**Konkrete Stolpersteine:** Im Browser ist `1 << 32` gleich `0` (JavaScript rechnet Bitoperationen
mit 32 Bit), deshalb Arithmetik statt Bitshifts in `proof.dart`. Unter Linux bricht die native
WebRTC-Bibliothek ohne PulseAudio ab, `webRtcUsable()` prüft das vorher. Ab Android 15
(Edge-to-Edge) lag die Navigationsleiste über der App.

**Ausblick:** UnifiedPush statt Dauer-Dienst, optionaler TURN-Server, offizieller Release im Play
Store und App Store.

---

## Anhang A: Glossar

| Begriff | Bedeutung |
|---|---|
| Nostr | offenes Protokoll: signierte JSON-Events, verteilt über beliebige Relays |
| Relay | WebSocket-Server, der Events annimmt und an Abonnenten verteilt (Publish-Subscribe) |
| NIP | Nostr Implementation Possibility, eine Spezifikation (NIP-01 Grundprotokoll, NIP-44 Verschlüsselung, NIP-78 App-Daten) |
| Ephemeres Event | Event, das Relays nur weiterleiten und nicht speichern |
| STUN | Dienst, der einem Gerät seine öffentliche IP und seinen Port nennt |
| TURN | Relay-Server für WebRTC, wenn keine Direktverbindung möglich ist (hier nicht genutzt) |
| ICE, SDP | Verfahren zum Finden eines Verbindungswegs; Beschreibung der Verbindung (Offer/Answer) |
| DTLS | TLS über UDP; verschlüsselt den WebRTC DataChannel |
| ECDH, HKDF | Schlüsselaustausch über elliptische Kurven; Ableitung von Schlüsseln aus einem Geheimnis |
| BIP-340 | Schnorr-Signaturen auf secp256k1 |
| AOT / JIT | Kompilierung vor der Ausführung (Release) / zur Laufzeit (Debug, Hot Reload) |
| Platform Channel | Brücke zwischen Dart und nativem Code (Kotlin, Swift) |
| Foreground Service | Android-Dienst mit dauerhafter Benachrichtigung, den das System nicht einfach beendet |

---

## Anhang B: Für den Vortrag

### Zeitplan (10:00 min)

| # | Folie | Dauer | Ende bei |
|---|---|---|---|
| 1 | Titel | 0:15 | 0:15 |
| 2 | Problem & Motivation | 0:45 | 1:00 |
| 3 | Live-Demo | 1:45 | 2:45 |
| 4 | Funktionsumfang | 0:40 | 3:25 |
| 5 | Technologie-Entscheidung | 1:00 | 4:25 |
| 6 | Architektur | 1:00 | 5:25 |
| 7 | App-Lebenszyklus | 0:45 | 6:10 |
| 8 | Datenhaltung | 0:40 | 6:50 |
| 9 | Hardware, Sensoren, Schnittstellen | 0:40 | 7:30 |
| 10 | Berechtigungen & Sicherheit | 0:55 | 8:25 |
| 11 | Mobile-spezifische Herausforderungen | 0:30 | 8:55 |
| 12 | Build, Test, Deployment | 0:30 | 9:25 |
| 13 | Lessons Learned & Ausblick | 0:25 | 9:50 |
| 14 | Fragen | 0:10 | 10:00 |
| B1–B5 | Backup: Verbindungsaufbau, NIP-44, Berechtigungen, Monetarisierung, MDM | nur bei Nachfrage | |

**Kontrollpunkte:** Bei 2:45 muss die Demo vorbei sein, bei 6:10 der Lebenszyklus. Liegst du
hinten, kürze die Folien 11 und 12 auf je einen Satz. Der Sprechtext in den Folien-Notizen ist für
etwa 130 Wörter pro Minute geschrieben.

### Live-Demo: Vorbereitung

1. **Gerät A** (Android) per USB anschließen und mit `scrcpy --stay-awake` auf den Beamer
   spiegeln. Akku über 50 %, „Nicht stören“ an, Helligkeit hoch.
2. **Gerät B:** zweites Handy oder die Web-App auf dem Laptop. A und B sind vorher befreundet.
3. **Netz:** besser der eigene Hotspot als das Hochschul-WLAN (Client Isolation, UDP-Sperren).
   Zeigt das Symbol „Relay“ statt „P2P“, ist das kein Fehler: Dann sieht man live den
   verschlüsselten Fallback.
4. **Backup-Video** vorher aufnehmen: `scrcpy --record demo.mp4`, dieselben vier Schritte.
5. **Abbruchregel:** Kommt die Einladung nach 10 Sekunden nicht an, sofort zum Video. Nie live
   debuggen.

### Live-Demo: Ablauf

| Zeit | Aktion auf Gerät A | Kernsatz |
|---|---|---|
| 0:00–0:20 | Startseite → „Konto & Freunde“: grüner Punkt bei B, eigener QR-Code | Freund hinzufügen = QR scannen, kein Login |
| 0:20–0:55 | Vier in einer Reihe → Freund einladen → auf B annehmen → 2 Züge | Einladung über Relays, Züge direkt per P2P |
| 0:55–1:20 | Kugellabyrinth öffnen, Handy kippen | Beschleunigungssensor, 50 Werte pro Sekunde |
| 1:20–1:45 | Solitär: 2 Züge → Home → aus „Zuletzt verwendet“ wegwischen → neu starten → Solitär | Prozess beendet, Spielstand trotzdem da |

**Fallback:** „Die Verbindung hier im Raum spielt nicht mit, ich zeige euch dieselben Schritte als
Aufnahme.“ Hängt nur die Einladung, Schritt 2 überspringen; Schritt 3 und 4 laufen offline.
