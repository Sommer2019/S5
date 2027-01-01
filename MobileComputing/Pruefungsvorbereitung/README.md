# Prüfungsvorbereitung Mobile Computing

Material für die **Klausur** (120 min, ein Blatt erlaubt) und zur App-Präsentation „Mobile Games“
(Termin 18.12.2026, Teil „Apps“, Prof. Dr. Martin Hüfner). Grundlage ist eine Analyse des Repos
[`Sommer2019/MobileGames`](https://github.com/Sommer2019/MobileGames), Stand `main`, Build 158.

| Datei | Inhalt | Wofür |
|---|---|---|
| [`MobileGames_Praesentation.pptx`](MobileGames_Praesentation.pptx) | 14 Folien + 5 Backup-Folien (B1–B5), 16:9 | Vortrag. Sprechtext, Zeit und „Bei Nachfrage“-Fakten stehen in den **Notizen** jeder Folie (Referentenansicht). |
| [`MobileGames_Handout.md`](MobileGames_Handout.md) | Handout als Doppelseite: Steckbrief, alle Themen kurz, 2 Mermaid-Diagramme | für die Zuhörer; GitHub rendert die Diagramme direkt |
| [`MobileGames_Handout.pdf`](MobileGames_Handout.pdf) | dasselbe Handout als PDF: ein A4-Blatt, beidseitig, zweispaltig | zum Ausdrucken und Verteilen |
| [`MobileGames_Ausarbeitung.md`](MobileGames_Ausarbeitung.md) | ausführliche Fassung: alle Themen mit Tabellen, 5 Mermaid-Diagramme, Glossar, Zeitplan, Demo-Regieplan | zum Lernen und für Nachfragen |
| [`MobileGames_Fragen_und_Klausur.md`](MobileGames_Fragen_und_Klausur.md) | 10 wahrscheinliche Fragen mit Antworten, Musterlösung zur Beispielaufgabe (Folie 538), Kontrollfragen der Vorlesung mit App-Bezug, fehlende Themen, Spickzettel | Fragerunde und Klausur. Abschnitt 5 ist die ausführliche App-Vorlage; das fertige Blatt ist `MC_Spickzettel.pdf`. |

## Für die Klausur (Reihenfolge zum Lernen)

| Datei | Inhalt |
|---|---|
| [`Zusammenfassung_MC.md`](Zusammenfassung_MC.md) | kompletter Stoff: Apps, Funk, MDM/EMM. Teil B (Funk) mit Alltagserklärungen und Selbstkontrollen. Abschnitt 18.1 (Übungen A1–A3) und 18.2 („Roter Faden“, 5G-Campusnetz) |
| [`Probeklausur_MC.md`](Probeklausur_MC.md) · [Lösung](Probeklausur_MC_Loesung.md) | 120 Punkte; der Funkteil ist wie A1–A3 und der Rote Faden aufgebaut. Zusatzaufgaben im Anhang |
| [`MC_Spickzettel.pdf`](MC_Spickzettel.pdf) ([HTML-Quelle](MC_Spickzettel.html)) | **das erlaubte Blatt**: A4, beidseitig, nur zur eigenen App „Mobile Games“. Funk, MDM und Apps-Theorie stehen in der Zusammenfassung |

> Vor dem Drucken klären, ob ein **gedrucktes** Blatt erlaubt ist oder nur ein handgeschriebenes.
> Die Folien sagen nur „ein Blatt“. Drucken: A4, beidseitig, 100 % (nicht „an Seite anpassen“).

## Aufbau des Vortrags (10 Minuten)

1 Titel · 2 Problem & Motivation · 3 Live-Demo · 4 Funktionsumfang · 5 Technologie-Entscheidung ·
6 Architektur · 7 App-Lebenszyklus · 8 Datenhaltung · 9 Hardware, Sensoren, Schnittstellen ·
10 Berechtigungen & Sicherheit · 11 Mobile-spezifische Herausforderungen · 12 Build, Test,
Deployment · 13 Lessons Learned & Ausblick · 14 Fragen.
Backup: B1 Verbindungsaufbau · B2 NIP-44 · B3 Berechtigungen · B4 Monetarisierung und Store-Konten ·
B5 MDM.

Minutengenauer Zeitplan und Demo-Ablauf: Ausarbeitung, Anhang B.

## Checkliste Vortrag (Termin 18.12.2026)

Für die Klausur bleibt davon vor allem eines wichtig: die **Rückfragen aus der Fragerunde** notieren
und die Antworten in `MobileGames_Fragen_und_Klausur.md` ergänzen.

- [ ] **Redezeit prüfen:** Es war keine angegeben, alles ist auf **10 Minuten** ausgelegt. Bei
      anderer Zeit: Demo (Folie 3) und Folie 5/6 skalieren, Folien 11 und 12 zuerst kürzen.
- [ ] **Screenshots auf Folie 3 einfügen:** vier Platzhalter (Konto & Freunde mit grünem Punkt und
      QR-Code · Vier in einer Reihe mit „P2P“ · Kugellabyrinth · Solitär mit „Spielstand
      fortgesetzt“). Die Web-App war beim Erstellen nicht erreichbar, daher keine echten Bilder.
- [ ] **Backup-Video aufnehmen:** `scrcpy --record demo.mp4`, dieselben vier Schritte.
- [ ] **Eigene Erfahrungen ergänzen:** Folie 13 (Notizen, Punkt `[ergänzen]`) und die Frage
      „Wie lange hat das gedauert?“ in der Fragen-Datei.
- [ ] **Play-Store-Stand prüfen:** Laut `android/app/build.gradle.kts` ist die App-ID in der Play
      Console registriert. Ob der CI-Upload ins Internal Testing läuft, hängt an den Secrets
      `ANDROID_KEYSTORE_BASE64` und `PLAY_SERVICE_ACCOUNT_JSON`; bei Nachfrage den echten Stand
      nennen.
- [ ] **Generalprobe** mit Stoppuhr: Kontrollpunkte 2:45 (Demo vorbei) und 6:10 (Lebenszyklus vorbei).

## Hinweise

- Die Zahlen (27 Spiele, 351 Tests, 79 Testdateien, ca. 42 400 Zeilen Dart, 551 Zeilen Kotlin,
  Build 158) stammen aus dem Code zum Zeitpunkt der Analyse. Kommt vor dem Vortrag ein neuer Build,
  Folie 12 anpassen.
- Schwachstellen (Schlüssel im Klartext, ANDROID_ID-Ableitung, `allowBackup`, Löschen auf Relays nicht erzwingbar)
  sind bewusst offen benannt. In der Fragerunde wirkt das besser als Verschweigen, und die Fixes
  stehen jeweils daneben.
- Das PDF wird aus `MobileGames_Handout.md` erzeugt. Nach Änderungen am Markdown (z. B. Name
  eintragen) muss es neu erzeugt werden; sonst den Namen direkt im ausgedruckten Blatt ergänzen.
