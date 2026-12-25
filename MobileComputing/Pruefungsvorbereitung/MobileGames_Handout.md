## Steckbrief

| | |
|---|---|
| Plattformen | Android 10+ (`minSdk 29`), iOS 15+, Web/PWA, Windows, macOS, Linux |
| Technik | Flutter/Dart (AOT); nativ: Kotlin (551 Zeilen), Swift (WidgetKit) |
| Umfang | 27 Spiele · 42 400 Zeilen Dart · 355 Tests |
| Netz | 5 öffentliche Nostr-Relays (`wss`) + WebRTC P2P, **kein eigener Server** |
| Sicherheit | jedes Event signiert (Schnorr, BIP-340), Ende-zu-Ende nach NIP-44 |
| Daten | SharedPreferences (JSON), iOS Keychain, Backup verschlüsselt auf den Relays |

## Problem und Idee

- Spielen mit Freunden, die verstreut wohnen, ohne dass sich jeder registrieren muss.
- Übliche Spiele-Apps: Konto, Werbung, Tracking. Eigener Server: Kosten, Betrieb, DSGVO-Pflichten.
- **Idee:** eine App für alle Geräte, ohne Konto und ohne eigenen Server.
- **Stakeholder:** Spieler · Sicherheit und Datenschutz · App-Stores · Relay-Betreiber · Entwickler.

## Funktionsumfang

- 27 Spiele online, an einem Gerät oder gegen den Computer: Schach, Schiffe versenken, Kniffel,
  Ludo, Billard, Darts, Geo-Spiele, Solitär, Sudoku, Kugellabyrinth …
- Freunde per QR-Code, Chat, Turniere, Bestenliste, Zuschauen; Homescreen-Widgets; Gamepad und
  zweites Display.
- **Bewusst weggelassen, weil ein eigener Server nötig wäre:** Push über FCM/APNs (jemand muss die
  Nachricht absenden), TURN (ist selbst ein Server), Login mit E-Mail und Passwort (zentrale
  Kontenliste).
- **Aus anderen Gründen weggelassen:** Werbung und Tracking (ginge per SDK ohne eigenen Server, kostet
  aber Datenschutz), In-App-Käufe (wickelt der Store ab; nur die sichere Kaufprüfung braucht einen
  Server).

## Technologie: warum Flutter

| | **Flutter** | Nativ ×2 | React Native | MAUI | PWA |
|---|---|---|---|---|---|
| Codebasen | **1** | 2 | 1 | 1 | 1 |
| Eigene Spielgrafik | ja | ja | teils | teils | teils |
| Web und Linux | ja | nein | teils | nein | ja |
| Widgets, Hintergrund | teils | ja | teils | teils | nein |
| Ausführung | AOT | nativ | JS-Engine | .NET | Browser |

- **Warum:** eine Codebasis für sieben Plattformen, eigene Render-Engine für Spielbretter,
  AOT-Maschinencode statt JavaScript-Brücke.
- **Preis:** nativer Code für Widgets, Gamepad und zweites Display über Platform Channels; größere App.
- **App-Typ:** plattformübergreifend und nativ kompiliert, kein Hybrid: Nur Street View läuft in einer
  WebView. Der Web-Build ist eine PWA.
- **Unterschiede je Plattform:** Widgets gibt es nur auf Android und iOS, einen Dauerdienst im
  Hintergrund nur auf Android.

## Architektur: vier Schichten, kein Backend

```mermaid
flowchart TB
  subgraph App["Flutter-App · eine Dart-Codebasis"]
    UI["UI · Screens"] --> G["Spiele · Logik in reinem Dart"]
    G --> S["Core-Services · Services.I"]
    S --> N["Netz + Krypto · NIP-44"]
    S --> D[("Prefs · Keychain")]
  end
  N <-->|"Signaling, Chat, Fallback"| R["5 Nostr-Relays"]
  N <-->|"WebRTC DataChannel"| P["Mitspieler"]
  R <--> P
```

- **Muster:** MVC im Flutter-Sinn (Model `*_logic.dart`, View `build()`, Controller `State`) ·
  Observer (`ChangeNotifier`) · unidirektionaler Datenfluss · Singleton `Services.I` · Strategy
  (`NostrClient`, `P2pTransport`; in Tests Fakes).
- **Warum kein MVVM?** Ein ViewModel lohnt sich, wenn viel Logik zwischen Regeln und Anzeige liegt.
  Hier stecken die Regeln schon testbar in `*_logic.dart`, und geteilter Zustand (Konto, Chat) liegt
  in Services, die die UI beobachtet. Im `State` bleibt meist nur Auswahl und Animation. Ein ViewModel
  je Spiel wäre dort eine Klasse, die nur weiterreicht. **Preis:** Große Screens wie Darts mischen
  Ablauf und Anzeige und sind nur über Widget-Tests prüfbar.
- **Grafik:** `CustomPainter` statt Unity. Die Bretter sind 2D, der Rest sind Listen, Chat und
  Einstellungen; eine 3D-Engine würde die App nur vergrößern.
- **Verbindungen im Spiel:** Zu zweit sind die Geräte direkt verbunden. Bei 3–4 Spielern verbindet
  sich jeder nur mit dem **Host** (wer den Raum öffnet). Er leitet jeden Zug an die anderen weiter.
  Vorteil: 3 statt 6 Verbindungen bei 4 Spielern und eine Reihenfolge für alle. Nachteil: Geht der
  Host, endet das Spiel.

## Beispiel: ein Zug in „Vier in einer Reihe“

```dart
void _tap(int col) {                       // Controller
  if (!_myTurn || !game.canDrop(col)) return;
  setState(() => game.drop(col));          // Model, View
  widget.setup.send({'t': 'drop', 'col': col});  // Netz
}
```

Beim Gegner kommt dieselbe Nachricht an und ruft ebenfalls `game.drop(col)` auf. Übertragen wird nur der
Zug, nie das ganze Brett.

## Verbindungsaufbau

```mermaid
flowchart TB
  E["Einladung + hello alle 2 s<br/>über die Relays"] --> SIG["STUN: öffentliche Adresse<br/>SDP + ICE über die Relays"]
  SIG --> Q{"NAT lässt<br/>direkt zu?"}
  Q -->|ja| P2P["WebRTC DataChannel<br/>DTLS · Anzeige P2P"]
  Q -->|"nein, kein TURN"| REL["Züge NIP-44 über Relays<br/>Anzeige Relay"]
```

- Ping alle 10 s, nach 90 s Stille gilt der Gegner als weg · Sequenznummern halten die Reihenfolge
  über beide Wege · Nachrichten über 64 KB immer über die Relays.
- Im Mobilfunk sitzen Geräte hinter Carrier-Grade NAT; dort ist der Relay-Fallback der Normalfall.

## Hardware und Sensoren

Beschleunigung (Labyrinth kippen; Würfel schütteln = 3 Ausschläge über 12 m/s² in 700 ms) ·
Gyroskop (Darts) · Kamera (QR-Code) · GPS (nur auf Tap) · Gamepad und zweites Display (Kotlin) ·
Vibration · ohne Sensor, etwa im Emulator: Touch als Fallback.

<!-- pagebreak -->

## App-Lebenszyklus

`resumed → inactive → hidden → paused → detached`

- **`onHide`:** 21 Spiele speichern ihren Stand (Mixin `SavedGameState`), `initState` lädt ihn
  wieder. Das überlebt Prozess-Tod und Wegwischen; State Restoration täte das nicht.
- **`onResume`:** Relays neu verbinden, weil iOS Sockets im Hintergrund kappt; Heartbeat alle 30 s.
- **Rotation** per `configChanges` ohne Neustart · Android-Hintergrund: Foreground Service (nicht im
  Play-Build).

## Datenhaltung

| Daten | Wo | Schutz |
|---|---|---|
| Privater Schlüssel | Prefs, iOS Keychain | Sandbox, **Klartext** |
| Name, Freunde | Prefs + Backup auf den Relays | NIP-44 |
| Spielstände, Einstellungen | Prefs | Sandbox |
| Chat | lokal + Relays | Ende-zu-Ende |

- **Einordnung nach Vorlesung:** Szenario 1 = nur Zugangsdaten auf dem Gerät, 2 = dazu temporäre
  Daten, **3 = dazu permanente Daten**. Die App ist Szenario 3, damit Einzelspiele offline gehen.
- **Folge:** Bei Szenario 3 sollen die Daten verschlüsselt liegen. Auf Android schützt bisher nur die
  App-Sandbox, der Schlüssel liegt im Klartext.
- **Kein SQLite:** Es gibt keine relationalen Daten.

## Konto löschen

„Konto & Freunde → Konto löschen“, mit Rückfrage (Art. 17 DSGVO):

1. **Relays:** App sucht alle eigenen Einträge, überschreibt Freundescode, Bestwerte und Backup leer
   und schickt signierte Löschaufträge (NIP-09, NIP-62), auch für Chats.
2. **Kontrolle:** Sie fragt erneut ab und zeigt, wie viele Einträge noch lesbar sind.
3. **Gerät:** Schlüssel, Freunde, Chats und Spielstände weg; Neustart mit neuem Zufallsschlüssel.

**Grenze:** Fremde Relays lassen sich nicht zwingen, Kopien bei Freunden bleiben. Nach einer
Neuinstallation leitet Android wieder den alten Schlüssel ab, das Konto ist dann leer.

## Berechtigungen und Sicherheit

| Stärke | Schwachstelle → Fix |
|---|---|
| Ende-zu-Ende: NIP-44 (ChaCha20 + HMAC-SHA256) | Schlüssel im Klartext → Android Keystore |
| Jedes Event signiert (Schnorr) | Android: SHA-256(ANDROID_ID), nur 64 Bit → Zufallsschlüssel + Export mit PBKDF2 |
| Kein Login, kein Tracking | `allowBackup` (Default) → Backup-Regeln |
| Kamera, Standort, Benachrichtigungen erst bei Bedarf | Löschen auf Relays nicht erzwingbar → Einträge vorher leeren |
| Kein Pinning nötig, der Inhalt ist E2E | Metadaten (wer, wann, IP) sichtbar → offengelegt, eigenes Relay |

## Verschlüsselung und faire Bestwerte

- **Identität:** Ein Schlüsselpaar (secp256k1) ersetzt das Passwort. Der öffentliche Schlüssel ist die
  Spieler-ID, der Freundescode ein kurzer Hash davon.
- **Nachricht (NIP-44):** ECDH ergibt ein gemeinsames Geheimnis → HKDF leitet die Schlüssel ab →
  ChaCha20 verschlüsselt → HMAC erkennt Änderungen. Das Relay sieht nur, wer wann mit wem schreibt.
- **Bestenliste ohne Server:** Bei Spielen wie Snake, Solitär und Sudoku kommt der Zufall aus einem
  Seed. Jede App spielt die Züge nach und prüft den Wert. Das erschwert Schummeln, verhindert es aber
  nicht.
- **Spam:** höchstens 5 Nachrichten in 10 s, Blockieren, signierte Sperrliste der Admins.

## Einsatz auf Firmenhandys (MDM)

- **Arbeitsprofil:** eigene ANDROID_ID, also automatisch getrenntes Konto.
- **Verteilung:** Managed Google Play statt APK.
- **Firewall:** Ist UDP gesperrt, läuft das Spiel über die Relays auf Port 443.
- **Fernlöschen** entfernt auch das Konto, vorher per QR-Code umziehen.
- **Es fehlt:** Managed App Configuration, um Online-Funktionen per Richtlinie abzuschalten.

## Mobile-spezifische Herausforderungen

| Problem | Lösung in der App |
|---|---|
| Akku | Sensoren nur im offenen Spiel, seltene Relay-Pings |
| Netz schwankt | 5 Relays gleichzeitig, Reconnect, Wechsel P2P → Relay |
| Displays | Seitenleiste im Querformat, Edge-to-Edge ab Android 15 |
| Alte Geräte | ab Android 10 und iOS 15, Touch statt Sensor |
| Flüssige Grafik | AOT, `Ticker` im Displaytakt, `CustomPainter` |

## Build, Test, Deployment

GitHub Actions mit `flutter analyze` und 355 Tests als Gate → APK und AAB (Play Internal Testing),
IPA unsigniert (AltStore), Windows, macOS (Homebrew), Linux (.deb), Web (GitHub Pages). Netztests
laufen ohne Netz, weil Fake-Relays die echten ersetzen.

## Lessons Learned und Ausblick

- **Gut:** eine Codebasis; Spiellogik und Netz ohne Gerät testbar.
- **Schwierig:**
  - *iOS-Hintergrund:* iOS hält die App kurz nach dem Verlassen an und kappt die Sockets ohne Meldung.
    Einladungen kommen erst beim nächsten Öffnen an; echter Push bräuchte APNs und einen Server.
  - *Play-Richtlinien:* Der Foreground Service, der die Verbindung offen hält, ist für Spiele nicht
    zulässig. Deshalb gibt es einen zweiten Build ohne ihn, mit derselben Lücke wie auf iOS.
  - *NAT ohne TURN:* Strenge NATs vergeben je Ziel einen anderen Port. Die per STUN ermittelte Adresse
    passt dann nicht, und die Züge laufen langsamer über die Relays.
- **Nächstes Mal anders, und warum:**
  - *Zufallsschlüssel, geschützt durch den Android Keystore:* Die Ableitung aus der ANDROID_ID rettet
    das Konto über eine Neuinstallation, ist aber berechenbar, sobald jemand die ID kennt.
  - *ViewModels für große Screens* (Darts, Billard): Ablauf ohne Oberfläche testbar.
  - *Integrationstests auf echten Geräten:* Fakes zeigen weder gekappte Sockets noch NAT oder
    Berechtigungsdialoge. Genau dort lagen die Probleme.
- **Ausblick:** UnifiedPush, optionaler TURN-Server, Release im Play Store und App Store.
