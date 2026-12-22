# Funk-Selbstlernkurs

Ein deutschsprachiger Selbstlernkurs zur Funktechnik, vom Signalmodell bis 5G und 6G, in 13 Kapiteln (KP01–KP13). Das Leitmotiv
ist ein Campusnetz mit Robotern und Kameras. Zu jedem Abschnitt gibt es Notizen, einen Sprechtext und ein interaktives Widget im
Browser.

Alles sind statische Dateien. Es gibt nichts zu installieren und keinen Server: **`index.html` im Browser öffnen** (Doppelklick
genügt).

## Inhalt

| Ordner / Datei | Was drin ist |
|---|---|
| `index.html` | Startseite des Kurses mit allen Kapiteln (erzeugt) |
| `KPxx_<Thema>/` | ein Kapitel |
| `KPxx_<Thema>/Ay_<Abschnitt>/` | ein Abschnitt: `*_Notizen.md`, `*_Sprechtext.txt` und die Widgets des Abschnitts (responsiv, hell/dunkel, fachlich geprüft, je eine eigenständige Datei) |
| `KPxx_<Thema>/index.html`, `_Lesen/` | Kapitelseite und Leseseiten zu Notizen und Sprechtexten (erzeugt) |
| `KPxx_<Thema>/KPxx_Zusammenfassung.md`, `…_Quiz_Notizen.md`, Bilder | Kapitelzusammenfassung, Quiz, Landkarte |
| `Widgets.html` | Übersicht aller 73 Widgets nach Kapiteln, zum Teilen; Quelle für Titel und Kurztexte der Widgets in den erzeugten Seiten |
| `FunkKapitel/` | die Kapitel als PDF |
| `Campusnetz_Entwurf/` | Entwurf des Campusnetzes mit Annahmen, Rechenweg und Präsentation |
| `_Werkzeug/` | Skripte zum Bauen und Prüfen der Seiten und Widgets, siehe unten |
| [`TODO.md`](TODO.md) | offene Punkte |

„Erzeugt“ heißt: Diese Seiten baut `_Werkzeug/build.js` aus dem Material. Nicht von Hand ändern, sondern neu bauen.

Audiodateien (`*.mp3`) sind nicht im Repository (`.gitignore`), und die Seiten verweisen nicht darauf.

Stand 2026-11-29: Alle Kapitel sind fachlich, sprachlich und in der Bedienung durchgesehen (voller Review). Alle Widgets sind
ab 320 px ohne Seitwärts-Scrollen nutzbar, Regler und Auswahlfelder haben zugängliche Namen, Umschaltknöpfe `aria-pressed`,
und was man in einer Zeichnung anklicken oder ziehen kann, geht auch über Regler, Knöpfe oder Auswahlfelder. Was jedes Widget
garantiert, steht in [`CONTRIBUTING.md`](CONTRIBUTING.md); offene Punkte in [`TODO.md`](TODO.md).

## Werkzeug

Voraussetzung: Node.js 22.12 oder neuer und ein installiertes Chrome, Chromium oder Edge. Die Skripte finden den Browser an den
üblichen Orten unter Windows, macOS und Linux. Sonst die Umgebungsvariable `CHROME_PATH` auf die Programmdatei setzen.

```sh
cd _Werkzeug
npm ci               # einmal: installiert puppeteer-core nach package-lock.json (kein Browser-Download)
npm run build        # Startseite, Kapitelseiten und Leseseiten neu bauen
npm test             # alle Prüfungen (dauert einige Minuten)
```

Einzeln:

| Befehl | Prüft |
|---|---|
| `npm run check` | Start-, Kapitel- und Leseseiten, Widget-Übersicht und Campusnetz-Rechenweg: Überbreite, Konsolenfehler, Links, Bilder, kein Audio, hell/dunkel, Zurück-Knöpfe |
| `npm run audit [-- Datei.html …]` | Widgets: Regler, Knöpfe und Auswahl durchspielen, 1280/390/320 px, hell/dunkel. Gut ist `Name \| OK` |
| `npm run toggle [-- Datei.html …]` | Widgets: Umschalten hell ↔ dunkel ohne Neuladen. Gut ist `col 0/…` in beiden Richtungen |
| `npm run scroll [-- Datei.html …]` | Widgets: Keine Zeichnung scrollt bei 390/320 px seitwärts in sich. Gut ist „nichts scrollt“ |

Ohne Dateiangabe prüfen `audit`, `toggle` und `scroll` alle Widgets in den Abschnittsordnern. Bildschirmfotos landen im Temp-Ordner des Systems.
Weiteres Skript: `patch_back.js` (Zurück-Knopf zur Widget-Übersicht in die Widgets einbauen; für ein neues Widget ein bestehendes
kopieren). Details in [`_Werkzeug/README.md`](_Werkzeug/README.md).

## Mitarbeiten

Ablauf, Regeln und der Standard der Widgets: [`CONTRIBUTING.md`](CONTRIBUTING.md).
