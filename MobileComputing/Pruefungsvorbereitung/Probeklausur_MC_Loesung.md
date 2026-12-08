# Musterlösung Probeklausur Mobile Computing

Zu [`Probeklausur_MC.md`](Probeklausur_MC.md). Die Stichpunkte sind ein **Erwartungshorizont**: Eigene Formulierungen mit den Kernpunkten bekommen volle Punkte. Bei Rechenaufgaben gibt es Teilpunkte für den richtigen Ansatz, auch wenn das Endergebnis durch einen Folgefehler falsch ist. Die Formeln sind in der Klausur gegeben (Formelsammlung). Punkte gibt es deshalb nicht für die Formel selbst, sondern für die Wahl der richtigen Formel, korrektes Einsetzen mit Einheiten und die Interpretation des Ergebnisses. Die Begriffe folgen den Folien von Hüfner & Krämer und dem Selbstlernteil Funk. Zu A6 steht ein ausführliches Beispiel für die App „Mobile Games“ in [`MobileGames_Fragen_und_Klausur.md`](MobileGames_Fragen_und_Klausur.md), Abschnitt 2.

---

## Teil A – Apps (62 P.)

### A1 – Mobile Betriebssysteme (10 P.)

**a) Sprachen (3 P.)**
- **Android:** Kotlin (bevorzugt), Java. C/C++ per NDK für performancekritische Teile (1 P.).
- **iOS:** Swift, Objective-C (1 P.).
- **Plattformübergreifend, zwei davon (1 P.):**

| Framework | Sprache |
|---|---|
| Flutter | Dart |
| React Native | JavaScript/TypeScript |
| .NET MAUI (früher Xamarin) | C# |
| Kotlin Multiplatform | Kotlin |
| Unity (v. a. Spiele, AR) | C# |

**b) Nachteile, drei davon (je 1 P.)**
- Neue Betriebssystemfunktionen sind erst verzögert nutzbar, nämlich wenn das Framework sie unterstützt.
- Nicht alle Plattform-APIs sind abgedeckt, man braucht nativen Code über Plugins oder Platform Channels.
- Größere App-Pakete, weil Engine bzw. Laufzeitumgebung mitgeliefert werden.
- Kein natives Look-and-Feel, oder der Aufwand dafür steigt.
- Abhängigkeit vom Framework-Anbieter und seinem Lebenszyklus.
- Debugging über mehrere Schichten ist schwieriger, Performance teils schlechter (Bridge, Interpreter).

**c) Besonderheiten Android (4 P.)**
- **Sandbox (1 P.):** Jede App läuft in einem eigenen Prozess unter einer eigenen Linux-User-ID mit eigenem Datenverzeichnis. Zugriff auf fremde Daten oder Hardware nur über Berechtigungen.
- **Laufzeit (0,5 P.):** Apps laufen auf der Android Runtime (ART). Bytecode (DEX) wird vorab bzw. profilgesteuert in Maschinencode übersetzt.
- **Komponenten (1,5 P.):** Activity (ein Bildschirm mit UI), Service (Hintergrundarbeit ohne UI), Broadcast Receiver (reagiert auf Systemereignisse), Content Provider (stellt Daten anderen Apps bereit). Alle werden im Manifest deklariert und über Intents verbunden.
- **Lebenszyklus (1 P.):** Das Betriebssystem steuert ihn (`onCreate`, `onStart`, `onResume`, `onPause`, `onStop`, `onDestroy`). Bei Speichermangel darf es Prozesse im Hintergrund beenden. Die App muss ihren Zustand deshalb rechtzeitig sichern.

### A2 – App-Kategorien (8 P.)

**a) Vergleich (5 P.: 1 P. für die Kategorien, 4 P. für die Tabelle)**

| Kriterium | Native App | Web-App / PWA | Hybride App | Plattformübergreifend, nativ kompiliert |
|---|---|---|---|---|
| Hardwarezugriff | vollständig | eingeschränkt, nur über Browser-APIs | über Plugins der nativen Hülle | weitgehend, über Plugins |
| Performance | am besten | abhängig vom Browser | WebView, eher schwächer | nahe an nativ |
| Verteilung | App Store / Play Store | URL, keine Store-Prüfung. Eine PWA lässt sich auf dem Homescreen installieren. | Store | Store |
| Offline | ja | PWA ja (Service Worker, Cache), klassische Web-App nein | ja, Inhalte gebündelt | ja |
| Aufwand | eine Codebasis je Plattform | eine Codebasis | eine Codebasis plus Hülle | eine Codebasis |

**b) Museum (3 P.)**
- **Empfehlung (1 P.):** Progressive Web App.
- **Begründung (1 P.):**
  - Start per QR-Code ohne Installation und ohne Store.
  - Der Service Worker cacht Inhalte (Texte, Bilder, Audio) beim Eingang, solange Netz da ist. Im Untergeschoss läuft der Guide offline weiter.
  - Eine Codebasis für alle Besuchergeräte.
- **Einschränkung, eine davon (1 P.):**
  - Eingeschränkter Hardwarezugriff, z. B. Bluetooth-Beacons zur Raumortung unter iOS.
  - Der Speicherplatz für den Cache ist begrenzt und kann vom Browser geräumt werden.
  - Eine PWA ist unter iOS teils eingeschränkt, etwa bei Push oder Hintergrundausführung.
  - Der erste Download ist groß.

### A3 – Techniker-App (12 P.)

**a) Anforderungen und Konsequenzen (5 × 1 P.)**

| Allgemeine Anforderung | Konsequenz für die Techniker-App |
|---|---|
| Wechselnde oder fehlende Netzverbindung | Offline-First: Aufträge vorab laden, Änderungen lokal puffern und später synchronisieren. Konflikte lösen. |
| Kleine, sehr unterschiedliche Displays | Responsives Layout, große Touch-Ziele (Handschuhe, schmutzige Hände), Unterschriftenfeld im Querformat. |
| Begrenzte Energie | Sync gebündelt statt dauernd, Kamera und GPS nur bei Bedarf, Fotos komprimieren. |
| Begrenzter Speicher bzw. RAM, das OS beendet Hintergrund-Apps | Zustand (halb ausgefülltes Protokoll) laufend sichern. |
| Unterbrechungen, z. B. Anrufe (Telefonie hat Vorrang) | Formular übersteht Unterbrechungen, nichts geht verloren. |
| Sensoren und Hardware | Kamera für Typenschild, ggf. Texterkennung. Unterschrift per Touch. |
| Sicherheit bei Verlust oder Diebstahl | Kundendaten verschlüsselt, Remote-Wipe über MDM. |

**b) Datenhaltung (4 P.)**
- **Szenarien (2 P.):**
  - **Szenario 1:** höchstens Zugangsdaten auf dem Gerät. Sicher, weil bei Verlust kaum Daten betroffen sind, aber nur online nutzbar.
  - **Szenario 2:** zusätzlich temporäre Daten (Cache). Teilweise offline nutzbar, mittleres Risiko.
  - **Szenario 3:** auch permanente Daten auf dem Gerät. Voll offline nutzbar, aber höchstes Verlust- und Diebstahlrisiko und Synchronisationsaufwand.
- **Wahl (1 P.):** Szenario 3, eingeschränkt auf die Aufträge der nächsten Tage. Ohne lokale Daten ist im Keller kein Arbeiten möglich. Alternativ Szenario 2 mit gezielt vorgeladenem Cache, wenn gut begründet.
- **Gegenmaßnahmen, zwei davon (1 P.):**
  - Lokale Datenbank verschlüsseln. Der Master-Key liegt im Keystore bzw. in der Keychain, abgeleitet per Key Stretching (PBKDF2/bcrypt).
  - Datenminimierung: nur nötige Felder, ältere Aufträge automatisch löschen.
  - Serverseitig verwalteter Schlüssel mit Ablaufzeit.
  - Container-Lösung bzw. MDM mit Remote-Wipe.

**c) Authentifizierung (3 P.)**
- **Erstanmeldung online** gegen den Server (Benutzername und Passwort oder Firmen-SSO per OAuth 2.0/OIDC), mit **Zwei-Faktor** (Wissen + Besitz, z. B. OTP-App oder das registrierte Gerät) (1 P.).
- Der Server stellt ein Token mit begrenzter Laufzeit aus. Es liegt im Keystore bzw. in der Keychain (0,5 P.).
- **Offline-Entsperren** per lokalem PIN oder Biometrie. Damit wird der im Keystore geschützte Schlüssel freigegeben. Biometrie ist bequem, aber nicht automatisch sicherer, deshalb gibt es eine PIN als Rückfall (1 P.).
- Optional Certificate Pinning gegen Man-in-the-Middle bei der Synchronisation (0,5 P.).
- Auch richtig: Amplify bzw. Cognito als fertiger Baustein für Login, MFA und Token-Verwaltung (Apps Teil 2).

### A4 – Architekturmuster (10 P.)

**a) MVC, MVP, MVVM (je 2 P.)**

| | MVC | MVP | MVVM |
|---|---|---|---|
| Rollen | Model (Daten, Logik), View (Darstellung), Controller (Eingaben) | Model, passive View, Presenter | Model, View, ViewModel |
| Wer kennt wen? | Controller kennt Model und View. View beobachtet oft das Model. | Presenter kennt die View nur über ein Interface. View kennt den Presenter. | View kennt das ViewModel. Das ViewModel kennt die View nicht. |
| Wer aktualisiert die View? | Controller bzw. Model per Observer | Presenter ruft Methoden des View-Interfaces auf | View bindet sich an beobachtbaren Zustand des ViewModels (Data Binding) |
| Testbarkeit | mittel. Auf Mobile verschmelzen View und Controller oft (Massive View Controller) | gut. Die View lässt sich im Test durch ein Mock-Interface ersetzen | gut. Das ViewModel ist ohne UI testbar |

**b) Warum Trennung (2 P.)**
- **Lebenszyklus:** Das OS zerstört und erzeugt Views neu, z. B. bei Rotation oder wenn ein Prozess beendet wurde. Zustand im ViewModel bzw. Presenter überlebt das, Zustand in der View nicht.
- **Vielfalt:** Viele Displaygrößen und mehrere Plattformen. Die Logik bleibt gleich, die View wird ausgetauscht oder angepasst.
- **Testbarkeit** ohne Gerät bzw. Emulator.

**c) Beispiele, zwei davon (2 P.)**
- **Android:** Jetpack `ViewModel` mit `StateFlow`/`LiveData`, die UI in Compose beobachtet den Zustand.
- **iOS:** SwiftUI mit `ObservableObject` bzw. `@Observable` und `@Published`.
- **Flutter:** `ChangeNotifier`, Provider/Riverpod oder BLoC.
- **.NET MAUI:** XAML-Binding an ViewModel mit `INotifyPropertyChanged`.

### A5 – Monetarisierung (10 P.)

**a) (2 P.)** Kundenschutz: Wird ein Kauf nicht innerhalb von **3 Tagen** bestätigt, geht Google davon aus, dass die Ware nicht geliefert wurde, etwa wegen eines App-Fehlers oder Absturzes. Der Kauf wird automatisch erstattet und widerrufen. Die App muss deshalb erst liefern und dann bestätigen.

**b) (2 P.)** Sie darf nicht. Play Billing ist nur für **digitale** Güter und Dienste vorgesehen, die in der App genutzt werden. Physische Waren laufen über eigene Zahlungsanbieter (z. B. Kreditkarte, PayPal, Google Pay).

**c) (3 P.)**
- Grundsätzlich ja, wenn der Anbieter es erlaubt. Apple und Google wissen nichts voneinander (1 P.).
- Nötig ist ein **eigenes Konto- und Berechtigungssystem**. Der Server prüft die Kaufquittung serverseitig und speichert „Konto X hat Abo Premium bis Datum Y“ (1 P.).
- Das Android-Gerät meldet sich mit demselben Konto an und fragt die Berechtigung beim Server ab. Statt eines eigenen Servers geht auch ein Dienst wie RevenueCat. Verlängerungen und Kündigungen kommen per Server-Benachrichtigung der Stores (1 P.).

**d) (3 P.)**
- Kaufabfragen brauchen Netz und oft Nutzerinteraktion (Bezahldialog, Bestätigung, Biometrie). Ein synchroner Aufruf würde die UI blockieren und zu ANR bzw. Einfrieren führen (1 P.).
- Käufe können auch **außerhalb der App** abschließen oder verzögert sein: ausstehende Zahlungen (Pending Purchases, z. B. Barzahlung), Familienfreigabe, Kauf auf einem anderen Gerät, Absturz vor der Bestätigung (1 P.).
- Daraus folgt: Die App muss beim **Start und beim Zurückkehren in den Vordergrund** offene Käufe abfragen (`queryPurchasesAsync`), noch nicht gelieferte Käufe liefern und bestätigen. Sie muss außerdem auf Updates per Listener reagieren (1 P.).

### A6 – Transfer eigene App (12 P.)

Bewertet werden Konsistenz, Fachbegriffe und Ehrlichkeit, nicht die gewählte App. Beispiel „Mobile Games“ (Flutter, 27 Spiele, Multiplayer ohne eigenen Server):

**a) Stakeholder (3 P.)** Nutzen in Alltagssprache, keine Technik:
- 27 Spiele in einer App, kostenlos und ohne Werbung.
- Online gegen Freunde spielen, ohne Konto und Anmeldung.
- Läuft auf Android, iOS, im Browser und auf dem Desktop.
- Datensparsam: kein eigener Server, der Daten sammelt.
- Alleinstellung: Multiplayer ohne Login, Ende-zu-Ende-verschlüsselt.

**b) Architektur (4 P.)**
- **Schichten:** UI-Widgets → Spiel-Logik (reines Dart, ohne Flutter testbar) → Dienste (Netzwerk, Persistenz) (1 P.).
- **Datenfluss:** Eingabe → Logik ändert Zustand → Observer benachrichtigt UI (1 P.).
- **Datenhaltung:** Key-Value lokal (Szenario 3). **Kommunikation:** Relays bzw. P2P statt eigenem Backend (1 P.).
- **Muster ehrlich eingeordnet (1 P.):** „MVC im Flutter-Sinn mit Observer, kein striktes MVVM. Nächster Schritt wäre ein ViewModel als `ChangeNotifier` je Screen.“

**c) Sprache und Plattform (3 P.)**
- **Begründung:** eine Codebasis für sechs Plattformen, nativ kompiliert (AOT), Hot Reload, eigene Rendering-Engine mit gleichem Aussehen überall (1 P.).
- **Echter Nachteil (1 P.):** z. B. fehlender Zugriff auf Gamepad-Achsen, zweites Display oder Widgets.
- **Lösung (1 P.):** z. B. nativer Code in Kotlin/Swift über Platform Channels.

**d) Plattformspezifika, zwei davon (2 P.)**
- Spielstand beim Wechsel in den Hintergrund speichern (`onPause`/`onHide`), weil das OS den Prozess beenden darf.
- Laufzeitberechtigungen für Sensoren, Kamera oder Benachrichtigungen mit Fallback bei Ablehnung.
- Hintergrundausführung: Foreground Service unter Android, unter iOS stark begrenzt.
- `singleTop`-Activity für Deep Links.
- Safe Areas bzw. Notch unter iOS.

---

## Teil B – Funk (46 P.)

### B1 – Signale (8 P.)

**a) Antenne (2 P.)**
- Eine Antenne wandelt leitungsgebundene elektrische Schwingungen in elektromagnetische Wellen im freien Raum um (Senden) und umgekehrt (Empfangen). Sie ist der Übergang zwischen Leitung und Funkkanal (1 P.).
- Effizient abstrahlen kann sie, wenn ihre Abmessung in der Größenordnung der Wellenlänge liegt, z. B. λ/2-Dipol oder λ/4-Monopol. Aus λ = c/f folgt: Höhere Frequenz bedeutet kleinere Antenne. Bei 3,5 GHz ist λ ≈ 8,6 cm, deshalb passen dort mehrere Antennen bzw. MIMO-Arrays ins Gerät (1 P.).

**b) Rechteck (3 P.)**
- **Fourier (1 P.):** Ein periodisches Signal lässt sich als Summe von Sinusschwingungen darstellen. Beim Rechteck sind das Grundschwingung plus **ungerade Oberschwingungen** (3f, 5f, 7f …), deren Amplituden mit 1/n abnehmen. Je mehr Oberschwingungen, desto steiler die Flanken.
- **Frequenzbereich (1 P.):** Er zeigt, welche Frequenzen mit welcher Amplitude (und Phase) im Signal enthalten sind. Im Zeitbereich sieht man dagegen den Verlauf über der Zeit.
- **Unendliche Bandbreite (1 P.):** Eine ideal senkrechte Flanke braucht unendlich viele Oberschwingungen. Jeder reale Kanal ist bandbegrenzt, deshalb werden Flanken verschliffen. Folge: Die Bandbreite begrenzt die Symbolrate.

**c) Abtasttheorem (3 P.)**
- **Aussage (1 P.):** Die Formel f_A > 2 · f_max steht in der Formelsammlung. Erwartet wird die Erklärung: Ein auf die Höchstfrequenz f_max (bzw. Bandbreite B) begrenztes Signal lässt sich aus seinen Abtastwerten fehlerfrei rekonstruieren, wenn man mehr als doppelt so schnell abtastet, wie die höchste enthaltene Frequenz schwingt (Nyquist/Shannon). Pro Periode der schnellsten Schwingung braucht man also mehr als zwei Abtastwerte.
- **Verletzung (1 P.):** **Aliasing**. Höhere Frequenzen erscheinen als falsche, niedrigere Frequenzen, z. B. Moiré-Muster oder rückwärts drehende Räder im Film. Das lässt sich nachträglich nicht korrigieren, deshalb filtert man vor dem Abtasten mit einem Tiefpass (Anti-Aliasing-Filter).
- **Audio (1 P.):** f_A > 2 · 20 kHz = 40 kHz. In der Praxis werden 44,1 kHz (CD) oder 48 kHz verwendet, mit Reserve für den nicht idealen Filter.

### B2 – Modulation und QAM (8 P.)

**a) (3 P.)**
- Modulierbar sind **Amplitude, Frequenz und Phase** des Trägers (AM/FM/PM, digital ASK/FSK/PSK). QAM kombiniert Amplitude und Phase (1 P.).
- **Nachteile AM, zwei davon (2 P.):**
  - Rauschen und Störungen wirken direkt auf die Amplitude, also auf die Information.
  - Schlechte Leistungseffizienz, weil viel Leistung im Träger steckt.
  - Braucht lineare Verstärker.
  - Doppelte Bandbreite durch zwei Seitenbänder.
  - Pegelschwankungen durch Fading verfälschen das Signal.

**b) (5 P.)**
- **16-QAM:** log₂ 16 = 4 codierte Bit/Symbol, × ¾ = **3 Informationsbit/Symbol** (1,5 P.).
- **64-QAM:** log₂ 64 = 6 codierte Bit/Symbol, × ½ = **3 Informationsbit/Symbol** (1,5 P.).
- **Ergebnis (1 P.):** Nominell gleich, es gibt keinen eindeutigen Gewinner. 64-QAM hat einen viel kleineren Punktabstand (normiert etwa 0,31 statt 0,63) und braucht ein höheres SNR. Dafür hat sie mehr Redundanz (r = ½) zur Fehlerkorrektur.
- **Fehlende Angaben (1 P.):** Kanalqualität bzw. SNR, Fehlerkurven (BLER über SNR) beider MCS, Wiederholungsaufwand (HARQ) und damit der Goodput, Ressourcenaufwand, Dienstanforderungen (Latenz).

### B3 – Pegel und Linkbudget (14 P.)

**a) (2 P.)**
- −90 dBm entspricht 10⁻¹² W. Zwei unkorrelierte Leistungen addieren sich linear: 2 · 10⁻¹² W (1 P.).
- 10 · log₁₀(2 · 10⁻¹² W / 1 mW) = −90 dBm + 10 · log₁₀ 2 = **−87 dBm**. Doppelte Leistung entspricht +3 dB, nicht −180 dBm (1 P.).

**b) (4 P.)**
- **700 MHz:** 20 · log₁₀ 1 + 20 · log₁₀ 700 + 32,45 = 0 + 20 · (2 + 0,845) + 32,45 = 56,90 + 32,45 ≈ **89,35 dB** (1 P.).
- **3,5 GHz = 3500 MHz:** 20 · log₁₀ 3500 = 20 · (3 + log₁₀ 7 − log₁₀ 2) = 20 · 3,544 = 70,88. Plus 32,45 ≈ **103,33 dB** (1 P.).
- **Differenz:** 20 · log₁₀(3500/700) = 20 · log₁₀ 5 ≈ **14 dB** (1 P.).
- **Reichweite (1 P.):** Die FSPL wächst mit 20 · log₁₀ d. 14 dB mehr Dämpfung bei gleichem Budget heißt: Die Distanz muss um den Faktor 10^(14/20) ≈ **5** kleiner werden. Die Fläche einer Zelle sinkt damit etwa um Faktor 25. Darum nutzt man niedrige Bänder für die Fläche und 3,5 GHz für Kapazität bzw. Hotspots, mit MIMO-Gewinn als Ausgleich.

**c) (5 P.)**
- **Empfangspegel (1 P.):** 30 dBm + 8 dBi + 0 dBi − 110 dB − 3 dB = **−75 dBm**.
- **Rauschleistung (2 P.):**
  - −174 dBm/Hz + 10 · log₁₀(20 · 10⁶ Hz) = −174 + 73 = −101 dBm.
  - Plus Rauschzahl 5 dB = **−96 dBm**.
- **SNR (1 P.):** −75 − (−96) = **21 dB**.
- **Reserve (1 P.):** 21 dB − 10 dB = **11 dB Link Margin**. Bewertung: Die Verbindung funktioniert mit Reserve für Fading, Abschattung und Gebäudedämpfung. Alternativ ließe sich ein höheres MCS (z. B. 64-QAM) nutzen.

**d) (3 P.)**
- SNR 10 dB entspricht linear 10. C₀ = B · log₂ 11 = 3,459 · B.
- **Fall 1 (1 P.):** C₁ = 2B · log₂ 11. Faktor **2** (+100 %).
- **Fall 2 (1 P.):** Die Rauschleistung verdoppelt sich mit der Bandbreite, das SNR halbiert sich auf 5. C₂ = 2B · log₂ 6 = 5,170 · B. Faktor 5,170 / 3,459 ≈ **1,49** (+49,4 %).
- **Erklärung (1 P.):** Im Fall 2 verteilt sich dieselbe Leistung auf doppelt so viel Spektrum, pro Hertz steht weniger Signalqualität zur Verfügung. Die Randbedingung entscheidet, welches Modell gilt.

### B4 – OFDM und OFDMA (8 P.)

**a) (2 P.)**
- Bei Mehrwegeausbreitung kommen Echos verzögert an. Ein schneller Einzelträger hat sehr kurze Symbole. Ein Echo überlappt dann mehrere Folgesymbole (Intersymbolinterferenz), und man bräuchte einen aufwendigen Entzerrer.
- Bei N langsamen Unterträgern ist jedes Teilsymbol N-mal länger. Dieselbe Echolaufzeit ist relativ zur Symboldauer klein. Jeder schmale Unterträger erfährt einen nahezu flachen Kanal und lässt sich mit einer einfachen Multiplikation entzerren (FFT-basiert).

**b) (2 P.)**
- **Bildung:** Der Sender kopiert das **Ende** des OFDM-Nutzblocks und setzt es **vor** den Block. Der Empfänger verwirft das CP vor der FFT (1 P.).
- **Zweck (1 P.):**
  - Schutzintervall gegen Echos des vorherigen Symbols. Das CP muss mindestens so lang sein wie die Kanalimpulsantwort.
  - Die lineare Faltung mit dem Kanal wirkt dadurch wie eine zyklische. Die Unterträger bleiben orthogonal (keine Inter-Carrier-Interference), die Entzerrung bleibt einfach.
  - Kosten: Overhead, denn das CP trägt keine neue Information.

**c) (2 P.)**
- Anteil an der gesamten Symbolzeit: 72 / (1024 + 72) = 72 / 1096 ≈ **6,57 %**. Der Nutzanteil ist 93,43 % (1 P.).
- Bezogen auf die Nutzzeit: 72 / 1024 ≈ **7,03 %**. Beide Werte beschreiben dasselbe CP mit verschiedenen Nennern (1 P.).

**d) (2 P.)**
- **Resource Element:** ein Unterträger in einem OFDM-Symbol, die kleinste Ressource.
- **Resource Block:** 12 Unterträger in LTE und NR. Die zeitliche Ausdehnung wird separat festgelegt, in LTE z. B. ein Slot mit 7 Symbolen bei normalem CP (1 P.).
- **OFDM** ist das Übertragungsverfahren für einen Nutzer. **OFDMA** ist Vielfachzugriff: Der Scheduler in der Basisstation teilt Resource Blocks in Zeit und Frequenz verschiedenen Nutzern zu, je nach Kanalqualität und Bedarf (1 P.).

### B5 – LTE und 5G (8 P.)

**a) Numerologie (3 P.)**
NR nutzt ein skalierbares OFDM-Raster. Jede Stufe μ verdoppelt den Unterträgerabstand Δf = 15 kHz · 2^μ. Symbol- und Slotdauer halbieren sich dadurch. Ein Slot hat bei normalem CP 14 Symbole, ein Subframe (1 ms) enthält 2^μ Slots. Kleine μ eignen sich für große Zellen und niedrige Frequenzen mit langem CP. Große μ eignen sich für niedrige Latenz und hohe Frequenzen (mmWave), weil sie robuster gegen Phasenrauschen und Doppler sind (1 P.).

| μ | Δf | Slotdauer |
|---|---|---|
| 0 | 15 kHz | 1 ms |
| 1 | 30 kHz | 0,5 ms |
| 2 | 60 kHz | 0,25 ms |
| 3 | 120 kHz | 0,125 ms |

(2 P. für die Tabelle)

**b) NSA vs. SA (2 P.)**
- **NSA (Non-Standalone, EN-DC):** NR wird als zusätzlicher Funkzugang genutzt. LTE bleibt Anker für die Steuerung (Master), Kernnetz ist das LTE-EPC. Das ermöglicht schnelle Einführung und höhere Datenraten, aber keine neuen Kernnetzfunktionen wie Slicing.
- **SA (Standalone):** NR mit eigenem **5G Core** (SBA mit AMF, SMF, UPF). Erst damit gibt es volle 5G-Funktionen: Network Slicing, niedrige Latenz, flexible Platzierung der UPF bzw. Edge.

**c) Campusnetz (3 P.)**
- **Slicing (1 P.):** Ein Slice ist ein logisches Ende-zu-Ende-Netz mit eigenen Eigenschaften auf gemeinsamer Infrastruktur.
  - Slice A „FTS-Steuerung“: URLLC-artig, niedrige Latenz, hohe Zuverlässigkeit, Priorität.
  - Slice B „Tablets“: eMBB, hohe Datenrate, Best Effort.
- **Lokale UPF / Edge (1 P.):** Die UPF steht auf dem Werksgelände. Nutzdaten gehen vom gNB direkt zum lokalen Steuerungsserver statt über ein entferntes Kernnetz. Das bringt kurze Wege, geringe Latenz, und die Daten bleiben im Werk (Datenschutz, Ausfallsicherheit).
- **Grenze (1 P.):** Ein Slice-Name allein reserviert noch keine Funkkapazität. Die Eigenschaften müssen durch Scheduling, Ressourcenzuteilung und Kernnetzkonfiguration tatsächlich umgesetzt werden. Physik (Abschattung, Interferenz) bleibt bestehen.

---

## Teil C – MDM und EMM (12 P.)

### C1 – Begriffe und Umsetzung (6 P.)

**a) (3 P.)**
- **MDM (1 P.):** gerätezentriert. Inventarisierung, zentrale Konfiguration und Sicherheitsvorgaben für Smartphones und Tablets: Zugangssperre (PIN), Datenlöschung nach Fehlversuchen, Remote-Wipe, Verschlüsselung, VPN. Ursprünglich vor allem für Mail, Kontakte und Kalender.
- **EMM (1 P.):** Paradigmenwechsel von „Gerät“ zu „Mobilität von Geschäftsprozessen“. EMM erweitert MDM um MAM und MCM. Im weiteren Sinne gehören WLAN-Infrastruktur und Datenkontingente dazu.
- **MAM und MCM (1 P.):**
  - **MAM:** Apps entwickeln bzw. beziehen, lizenzieren, zentral verteilen, verwalten und absichern. Der Schutz liegt auf Applikationsebene.
  - **MCM:** gezielte, geschützte Bereitstellung von Unternehmensinhalten (Dokumente, Präsentationen), z. B. in einem verschlüsselten Container. Das verhindert, dass Mitarbeiter auf private Sync- und Cloud-Dienste ausweichen.

Heute sind die meisten MDM-Produkte zugleich EMM-Produkte.

**b) Vier davon (2 P.)**
- Containerlösung
- zusätzliche MDM-App bzw. Agent
- Betriebssystemschnittstellen (Android Enterprise, Apple MDM-Protokoll)
- VPN-Verbindungen
- Nutzung nur einer Website
- virtueller Desktop
- virtuelle Anwendung bzw. App-Streaming (Session Virtualization)

**c) Zwei davon (1 P.)**
- Kürzerer Lebenszyklus, häufigerer Austausch.
- Aktivierung per Zero-Touch bzw. automatischer Registrierung statt Image-Installation.
- Updates kommen vom Hersteller bzw. Provider, nicht von der eigenen IT. Der Update-Support endet oft früh.
- Verlust und Diebstahl sind viel häufiger, deshalb Remote-Wipe.
- Ständig außerhalb des Firmennetzes.

### C2 – Pflegedienst (6 P.)

**a) Strategien (4 P.: 2 P. für die vier Strategien, 2 P. für Empfehlung und Begründung)**

| Strategie | Vorteil | Nachteil |
|---|---|---|
| **COBO** – Corporate Owned, Business Only | maximale Kontrolle und Sicherheit, klare Rechtslage | Mitarbeiter tragen zwei Geräte, Kosten für die Firma |
| **COPE** – Corporate Owned, Personally Enabled | Firma kontrolliert das Gerät, private Nutzung erhöht die Akzeptanz | Datenschutz bei privaten Daten, Lizenzfragen, höheres Risiko durch private Apps |
| **CYOD** – Choose Your Own Device | weniger Gerätevielfalt als BYOD, Mitarbeiter wählen aus einer Liste | Kosten bleiben bei der Firma, Liste muss gepflegt werden |
| **BYOD** – Bring Your Own Device | keine Gerätekosten, hohe Akzeptanz | geringe Kontrolle, Gerätevielfalt, Datenschutzkonflikte (kein Komplett-Wipe privater Geräte), Patchstand unklar, Lizenzprobleme |

- **Empfehlung:** **COBO** oder **COPE mit Arbeitsprofil**.
- **Begründung:**
  - Gesundheitsdaten sind besonders schützenswert (Art. 9 DSGVO).
  - Die Firma muss Verschlüsselung, Patchstand, App-Auswahl und Remote-Wipe durchsetzen können. Das geht nur auf firmeneigenen Geräten zuverlässig.
  - BYOD ist hier wegen Datenschutz und fehlender Kontrolle ungeeignet.
  - Wird COPE gewählt, trennt das Arbeitsprofil bzw. die verwalteten Apps dienstliche und private Daten.

**b) (2 P.)**
- **Reihenfolge (1 P.):** **Zuerst Remote-Wipe** auslösen, die **SIM-Sperre erst später**, in der Regel frühestens 24 Stunden danach. Die Sperre kappt auch die mobile Datenverbindung, über die der Wipe-Befehl das Gerät erreichen muss. Der Vorgang gehört ins Incident Management, ebenso die Meldung an den Datenschutzbeauftragten, da Gesundheitsdaten betroffen sein können.
- **Schutz ohne Wipe (1 P.):**
  - Zugangssperre per PIN bzw. Biometrie.
  - Datenlöschung nach einer festgelegten Zahl von Fehlversuchen.
  - Vollständige Dateiverschlüsselung mit hardwaregestütztem Schlüssel (Secure Enclave bzw. TEE, Keystore/Keychain).
  - Sandbox, Secure Boot, Aktivierungssperre bzw. Factory Reset Protection.
