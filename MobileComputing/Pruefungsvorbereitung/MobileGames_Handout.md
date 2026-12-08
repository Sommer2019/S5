# Mobile Games – 27 Spiele, null Server

**Handout zur App-Präsentation** · Mobile Computing, Teil „Apps“ (Prof. Dr. Martin Hüfner) · RH Köln ·
18.12.2026 · Robin Wagner\
Ausprobieren: <https://sommer2019.github.io/MobileGames/> · Code: <https://github.com/Sommer2019/MobileGames>

## Steckbrief

| | |
|---|---|
| Plattformen | Android 10+ (`minSdk 29`), iOS 15+, Web/PWA, Windows, macOS, Linux |
| Technik | Flutter/Dart (AOT); nativ: Kotlin (551 Zeilen), Swift (WidgetKit) |
| Umfang | 27 Spiele · 42 400 Zeilen Dart · 351 Tests · Build 158 |
| Netz | 5 öffentliche Nostr-Relays (`wss`) + WebRTC P2P, **kein eigener Server** |
| Sicherheit | jedes Event signiert (Schnorr, BIP-340), Ende-zu-Ende nach NIP-44 |
| Daten | SharedPreferences (JSON), iOS Keychain, Backup verschlüsselt auf den Relays |

## Problem und Idee

- Spielen mit Freunden, die verstreut wohnen, ohne dass sich jeder registrieren muss.
- Übliche Spiele-Apps: Konto, Werbung, Tracking. Eigener Server: Kosten, Betrieb, DSGVO-Pflichten.
- **Idee:** eine App für alle Geräte, ohne Konto und ohne eigenen Server.
- **Stakeholder:** Spieler · Kurs als Auftraggeber · Sicherheit und Datenschutz · App-Stores ·
  Relay-Betreiber · Entwickler.

## Funktionsumfang

- 27 Spiele online, an einem Gerät oder gegen den Computer: Schach, Schiffe versenken, Kniffel,
  Ludo, Billard, Darts, Geo-Spiele, Solitär, Sudoku, Kugellabyrinth …
- Freunde per QR-Code, Chat, Turniere, Bestenliste, Zuschauen; Homescreen-Widgets; Gamepad und
  zweites Display (AYN Thor).
- **Bewusst weggelassen:** Login, Werbung und Tracking, In-App-Käufe, Push über FCM/APNs,
  TURN-Server. Jede dieser Funktionen bräuchte einen Server.

## Technologie: warum Flutter

| | **Flutter** | Nativ ×2 | React Native | MAUI | PWA |
|---|---|---|---|---|---|
| Codebasen | **1** | 2 | 1 | 1 | 1 |
| Eigene Spielgrafik | ✔ | ✔ | ◐ | ◐ | ◐ |
| Web und Linux | ✔ | ✖ | ◐ | ✖ | ✔ |
| Widgets, Hintergrund | ◐ | ✔ | ◐ | ◐ | ✖ |
| Ausführung | AOT | nativ | JS-Engine | .NET | Browser |

- **Warum:** eine Codebasis für sieben Plattformen, eigene Render-Engine für Spielbretter,
  AOT-Maschinencode statt JavaScript-Brücke.
- **Preis:** nativer Code für Widgets, Gamepad und zweites Display über Platform Channels; größere App.
- **Auch verworfen:** Unity (die App besteht vor allem aus Listen, Chat und Einstellungen) und
  Firebase/Amplify (Anbieterkonto, fremde Cloud).

## Architektur: vier Schichten, kein Backend

```mermaid
flowchart TB
  subgraph App["Flutter-App · eine Dart-Codebasis"]
    UI["UI · Screens"] --> G["Spiele · Logik in reinem Dart"]
    G --> S["Core-Services · Services.I"]
    S --> N["Netz + Krypto · NIP-44"]
    S --> D[("Prefs · Keychain")]
  end
  N <-->|"Signaling, Chat, Fallback"| R[["5 Nostr-Relays"]]
  N <-->|"WebRTC DataChannel"| P["Mitspieler"]
  R <--> P
```

- **Muster:** MVC im Flutter-Sinn (Model `*_logic.dart`, View `build()`, Controller `State`) ·
  Observer (`ChangeNotifier`) · unidirektionaler Datenfluss · Singleton `Services.I` · Strategy
  (`NostrClient`, `P2pTransport`; in Tests Fakes).
- **Netz:** Publish-Subscribe über Relays plus Peer-to-Peer; ab drei Spielern ein Stern um den Host.

<!-- pagebreak -->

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

Vorlesung: **Szenario 3**, geschützt nur durch das Betriebssystem. Kein SQLite, weil es keine
relationalen Daten gibt.

## Hardware und Sensoren

Beschleunigung (Labyrinth kippen; Würfel schütteln = 3 Ausschläge über 12 m/s² in 700 ms) ·
Gyroskop (Darts) · Kamera (QR-Code) · GPS (nur auf Tap) · Gamepad und zweites Display (Kotlin) ·
Vibration · ohne Sensor, etwa im Emulator: Touch als Fallback.

## Berechtigungen und Sicherheit

| Stärke | Schwachstelle → Fix |
|---|---|
| Ende-zu-Ende: NIP-44 (ChaCha20 + HMAC-SHA256) | Schlüssel im Klartext → Android Keystore |
| Jedes Event signiert (Schnorr) | Android: SHA-256(ANDROID_ID), nur 64 Bit → Zufallsschlüssel + Export mit PBKDF2 |
| Kein Login, kein Tracking | `allowBackup` (Default) → Backup-Regeln |
| Kamera, Standort, Benachrichtigungen erst bei Bedarf | keine Konto-Löschung → Art. 17 DSGVO |
| Kein Pinning nötig, der Inhalt ist E2E | Metadaten (wer, wann, IP) sichtbar → offengelegt, eigenes Relay |

**MDM:** Arbeitsprofil = eigene ANDROID_ID = eigenes Konto · Managed Google Play statt APK · UDP
gesperrt → Relay über Port 443 · Remote Wipe löscht das Konto · Managed App Configuration fehlt.

## Mobile-spezifische Herausforderungen

Akku (Sensoren nur im Spiel, seltene Relay-Pings) · Konnektivität (5 Relays, Reconnect, Fallback) ·
Displays (Seitenleiste im Querformat, Edge-to-Edge ab Android 15) · Fragmentierung (`minSdk 29`,
iOS 15) · Performance (AOT, `Ticker`, `CustomPainter`).

## Build, Test, Deployment

GitHub Actions mit `flutter analyze` und 351 Tests als Gate → APK und AAB (Play Internal Testing),
IPA unsigniert (AltStore), Windows, macOS (Homebrew), Linux (.deb), Web (GitHub Pages). Netztests
laufen ohne Netz, weil Fake-Relays die echten ersetzen.

## Lessons Learned und Ausblick

- **Gut:** eine Codebasis; Spiellogik und Netz ohne Gerät testbar.
- **Schwierig:** iOS-Hintergrund, Play-Richtlinien, NAT ohne TURN.
- **Nächstes Mal:** Schlüssel im Keystore, ViewModels, Integrationstests auf echten Geräten.
- **Ausblick:** UnifiedPush, optionaler TURN-Server, Release im Play Store und App Store.
