# Musterlösung Probeklausur IT-Sicherheit

Zu [`Probeklausur_Security.md`](Probeklausur_Security.md). Die Stichpunkte sind ein **Erwartungshorizont**: Eigene Formulierungen mit denselben Kernpunkten zählen voll. Die Verweise führen in die [Zusammenfassung](Zusammenfassung_Security.md).

---

## Teil A – Grundlagen, Organisation, Standards (28 P.)

### A1 – Schutzziele und Strategien (9 P.)

**a) (je 1 P.)**
- **Vertraulichkeit:** nur Berechtigte lesen Informationen. Beispiel: Fremde sehen, welcher Patient bei welchem Facharzt einen Termin hat.
- **Integrität:** Daten werden nicht unbemerkt verändert. Beispiel: Termine oder Abrechnungen werden manipuliert.
- **Verfügbarkeit:** Berechtigte können den Dienst störungsfrei nutzen. Beispiel: Ein DDoS-Angriff legt die Plattform lahm.

**b) (je 1 P.)**
- **Katastrophenwarnung: Verfügbarkeit.** Warnungen müssen jederzeit ausgegeben werden können. Danach folgen Integrität und Authentizität.
- **Onlinebanking: Authentizität.** Kunde und Bank müssen sicher sein, mit dem echten Gegenüber zu sprechen, sonst greift Phishing. (Integrität der Überweisung mit guter Begründung ist ebenfalls vertretbar.)

**c) (je 1 P.: Strategie und Maßnahme)**
1. **Vermeiden:** Diagnosen gar nicht erst speichern, den alten Abrechnungsserver vom Internet trennen.
2. **Entgegenwirken:** Verschlüsselung, MFA, Patches, Firewall.
3. **Erkennen:** zentrales Logging/SIEM, Anomalieerkennung.
4. **Reagieren:** Incident-Response-Plan, getestete Backups.

→ Abschnitte 1.2 und 4

### A2 – Organisation (8 P.)

**a) (je 1 P., drei Punkte)**
- **Warum nicht mehr nebenbei:** Mit 400 Personen und gemischter alter und neuer Technik ist die Angriffsfläche groß; niemand ist klar rechenschaftspflichtig.
- **Gebraucht werden** z. B. ein **CISO** mit Team, ein eigenes **Budget**, formelle Richtlinien und Schulungen, **Kennzahlen für die Führung**, Sicherheitsbeauftragte in den Abteilungen, ein ITRC.

**b) (1 P. Definition, 1 P. Aufgaben, 1 P. Mitglieder)**
- Funktionsübergreifender Ausschuss, der die Sicherheitsstrategie steuert und zwischen Führung und Fachbereichen ausgleicht.
- Aufgaben: Richtlinien genehmigen, Ausnahmen entscheiden, Risiken jährlich bewerten, Risikoregister führen, an die Geschäftsleitung berichten.
- Mitglieder: Geschäftsführung (oft CFO), CISO, IT, Recht, Personal, Produktentwicklung.

**c)** Der CISO wird **vorab gefragt und berät** fachlich (Consulted) (1 P.). Er führt die Arbeit nicht selbst aus (macht der Administrator) und trägt nicht die Gesamtverantwortung für das Ergebnis (hat der CIO) (1 P.).

→ Abschnitt 5.2

### A3 – Resilienz und Angreiferdenken (4 P.)

**a)** Man geht davon aus, dass ein Angriff gelingt („Assume Breach“), und baut Systeme so, dass wesentliche Dienste trotzdem weiterlaufen oder schnell zurückkommen (1 P.). Prinzipien, zwei davon (1 P.): Fail-Safe-Modus, Wiederherstellbarkeit, Redundanz und Verteilung, Angriffsüberlebensfähigkeit.

**b) (je 1 P.)**
- **Negativ:** Vorhersehbare Muster helfen dem Angreifer beim Planen, z. B. ist der Serverraum jeden Tag zur selben Zeit offen.
- **Positiv:** Eingeübte sichere Abläufe verhindern Fehler, z. B. Bildschirm beim Verlassen immer sperren, Rückruf bei ungewöhnlichen Zahlungsaufträgen.

→ Abschnitte 1.4 und 1.5

### A4 – Standards und sichere Entwicklung (7 P.)

**a) (je 1 P.)**
1. **BSI C5:** Kriterienkatalog speziell für Cloud-Dienste. (ISO 27001 mit Begründung: 0,5 P.)
2. **CISIS12:** ISMS in zwölf klaren Schritten, für kleine Organisationen und Kommunen gedacht.
3. **TISAX:** Prüf- und Austauschverfahren der Automobilbranche, inklusive Prototypenschutz.
4. **PCI DSS:** verpflichtend für alle, die Kreditkartendaten verarbeiten.

**b)** Typ 1 prüft, ob Kontrollen definiert und umgesetzt sind. **Typ 2 prüft zusätzlich, ob sie wirksam waren** (Stichproben über einen Zeitraum).

**c) (je 1 P.)**
- **Validation:** am **Eingang**, Ja/Nein-Entscheidung, ob die Eingabe den Regeln entspricht (Länge, Typ, Format).
- **Sanitization:** Daten werden **verändert bzw. bereinigt**, laut Vorlesung am **Ausgang**, bevor sie an ein Zielsystem gehen, weil erst dort feststeht, welche Zeichen gefährlich sind (z. B. HTML-Zeichen vor der Ausgabe im Browser).

→ Abschnitte 5.3 und 5.7

---

## Teil B – Schwachstellen, Angriffe, Social Engineering (20 P.)

### B1 – Denial of Service (6 P.)

**a) (2 P.: gefälschter Absender 1, Verstärkung 1)**
- Der Angreifer sendet viele kleine DNS-Anfragen an offene Resolver.
- Als Absender trägt er die **IP-Adresse des Opfers** ein (Spoofing). Die Antworten gehen deshalb ans Opfer.
- Die Antworten sind viel größer als die Anfragen (**Verstärkung**). Mit wenig eigener Bandbreite wird die Leitung des Opfers überlastet.

**b) (2 P.: Angriff 1, Schutz 1)**
- Der Angreifer beginnt viele TCP-Verbindungen mit SYN, schickt das letzte ACK aber nie.
- Der Server merkt sich jede halboffene Verbindung. Die Warteschlange läuft voll, echte Nutzer kommen nicht mehr durch.
- **Schutz**, z. B. **SYN-Cookies:** Der Server speichert zunächst nichts, sondern kodiert die Angaben in seiner Sequenznummer. Speicher belegt er erst, wenn ein gültiges ACK zurückkommt. Auch richtig: kürzere Timeouts, vorgeschaltete Firewall.

**c)** Schritte (1 P.): Provider bzw. DDoS-Schutzdienst einschalten, Anzeige erstatten, Beweise sichern, Notfallplan aktivieren. Nicht zahlen (1 P.): Es gibt keine Garantie, dass der Angriff ausbleibt, und wer zahlt, wird als lohnendes Ziel erneut erpresst.

→ Abschnitt 17.1

### B2 – Malware und Codefehler (7 P.)

**a) (je 1 P.)**
- **Virus:** braucht ein Wirtsprogramm oder Dokument und wird mit diesem ausgeführt.
- **Wurm:** verbreitet sich selbstständig über das Netz, meist über Lücken.
- **Trojaner:** gibt sich als nützliches Programm aus und enthält eine versteckte Schadfunktion.

**b) (je 1 P.)**
- **Problem:** `strcpy` prüft die Länge nicht. Ab 16 Zeichen (15 Zeichen plus Nullbyte passen) wird über den Puffer hinaus geschrieben: **Buffer Overflow**.
- **Folge:** Absturz, oder die Rücksprungadresse wird überschrieben und Code des Angreifers ausgeführt.
- **Verbesserung:** Länge prüfen und begrenzen, z. B. `snprintf(name, sizeof name, "%s", eingabe)`. Ergänzend ASLR, DEP, Stack Canaries.

**c)** ATT&CK beschreibt, **wie Angreifer vorgehen** (Taktiken und Techniken). CVSS bewertet die **Schwere einer einzelnen Schwachstelle** mit einem Wert von 0 bis 10.

→ Abschnitte 17.2, 17.5, 17.6

### B3 – Social Engineering (7 P.)

**a) (je 1 P., zwei genügen)**
- **Pretexting:** glaubwürdiger Vorwand („Drucker prüfen“), unterstützt durch Verkleidung und Zeitdruck.
- **Tailgating:** Eine Berechtigte hält die Tür auf, die Person gelangt ohne eigene Berechtigung hinein.
- **Baiting / Physical Attack:** präparierter USB-Stick am Rechner.

**b) (je 1 P.)**
- **Passiv:** ohne direkte Interaktion mit dem Opfer, z. B. Shoulder Surfing, Belauschen, Dumpster Diving.
- **Aktiv:** Der Angreifer spricht oder schreibt das Opfer an, z. B. Pretexting, Phishing.

**c) (je 1 P.)**
- *Technisch:* Vereinzelungsanlage, USB-Ports sperren, Zutrittskontrolle zum Serverraum.
- *Organisatorisch:* Besucher anmelden und begleiten, Rückfrage beim Auftraggeber, Meldeweg ohne Schuldzuweisung.
- *Einmalige Schulung reicht nicht:* Wissen verblasst, neue Mitarbeitende und neue Maschen kommen hinzu. Awareness braucht Wiederholung und Erfolgskontrolle.

→ Abschnitt 17.3

---

## Teil C – Recht, Haftung, Datenschutz (16 P.)

### C1 – Strafbar oder nicht? (je 2 P.)

1. **Strafbar: Ausspähen von Daten.** Der Student verschafft sich unbefugt Zugang zu Daten, die nicht für ihn bestimmt und **durch ein Passwort besonders gesichert** sind, und überwindet diese Sicherung. *(§ 202a StGB)*
2. **Erlaubt.** Strafbar wäre das Beschaffen solcher Programme zur **Vorbereitung einer Straftat**. Das Werkzeug ist „Dual Use“: Hier gibt es einen Auftrag, eigene Konten und einen Verteidigungszweck. Den Auftrag sollte man schriftlich dokumentieren. *(§ 202c StGB)*
3. **Strafbar: Datenveränderung.** Fremde Daten werden rechtswidrig gelöscht. Trifft es eine für den Betrieb wesentliche Datenverarbeitung und stört sie erheblich, kommt **Computersabotage** hinzu. *(§§ 303a, 303b StGB)*

Die Nummern in Klammern werden nicht verlangt.

### C2 – Haftung (4 P.)

**a)** Nein (1 P.). Aufgaben dürfen übertragen werden, es bleibt aber eine **Überwachungspflicht**; die Gesamtverantwortung liegt bei der Leitung. Sie hat hier konkrete Warnungen ignoriert, also ihre Sorgfaltspflicht verletzt und haftet gegenüber der Gesellschaft für den Schaden (1 P.).

**b)** Nein, strafbar machen können sich in Deutschland **nur natürliche Personen** (1 P.). Gegen das Unternehmen ist aber eine **Geldbuße** möglich (Ordnungswidrigkeitenrecht, DSGVO) (1 P.).

→ Abschnitte 20.5 und 23

### C3 – Datenschutzvorfall (6 P.)

**a)** **Erkennung → Analyse → Abwehr → Behebung → Abschluss** (mit Lessons Learned). (2 P.; bei einem Fehler 1 P.)

**b) (je 1 P.)**
- Die **Datenschutz-Aufsichtsbehörde**, unverzüglich und möglichst **innerhalb von 72 Stunden** nach Bekanntwerden.
- Die **betroffenen Patienten**, unverzüglich und in verständlicher Sprache.
- Begründung: Gesundheitsdaten sind besonders sensibel, es besteht ein **hohes Risiko** (Bloßstellung, Erpressung, Diskriminierung).

**c)** Bei der Höhe des Bußgelds zählt, welche Maßnahmen der Verantwortliche zur Minderung des Schadens getroffen hat. Außerdem sinken Folgeschäden und Schadensersatz.

→ Abschnitte 5.5 und 21.3

---

## Teil D – Kryptografie, Post-Quanten, IPsec (33 P.)

### D1 – Euklidischer Algorithmus (6 P.)

**a) (3 P.: Ansatz 1, Schritte 1, Ergebnis 1)**
```
1386 = 1 · 1050 + 336
1050 = 3 ·  336 +  42
 336 = 8 ·   42 +   0
```
Der letzte Rest ungleich 0 ist 42. **ggT(1386, 1050) = 42.**
Probe: 1386 = 42 · 33, 1050 = 42 · 25, und 33 und 25 haben keinen gemeinsamen Teiler.

**b)**
```
391 = 1 · 299 + 92
299 = 3 ·  92 + 23
 92 = 4 ·  23 +  0
```
ggT(391, 299) = **23**, die Zahlen sind also **nicht teilerfremd** (391 = 17 · 23, 299 = 13 · 23).

**c)** Nur dann hat e ein multiplikatives Inverses d modulo φ(n); ohne d gibt es keinen privaten Schlüssel.

### D2 – Klassische Verfahren (4 P.)

**a)** A = 11, N = 33, G = 22, R = 42, I = 24, F = 21, F = 21 → **11 33 22 42 24 21 21** (je Fehler −0,5 P.)

**b)** Kryptografie verbirgt den **Inhalt**, dass kommuniziert wird, ist sichtbar. Steganografie verbirgt die **Existenz** der Nachricht (1 P.). Beispiel: Nachricht in den niederwertigsten Bits der Farbwerte eines Bildes (1 P.).

### D3 – AES und Betriebsmodi (6 P.)

**a) (3 P.: Schritte genannt 1, Konfusion/Diffusion 1, Schlüsseleinfluss 1)**
- **SubBytes:** ersetzt jedes Byte über eine feste Tabelle (S-Box). Bringt **Konfusion**, der Zusammenhang ist nicht mehr linear.
- **ShiftRows:** verschiebt die Zeilen der 4×4-Tafel um 0, 1, 2 und 3 Stellen nach links. Bringt **Diffusion** über die Spalten.
- **MixColumns:** mischt jede Spalte im Galois-Feld, jedes Ausgabebyte hängt von allen vier Bytes ab. Bringt **Diffusion** in der Spalte.
- **AddRoundKey:** XOR mit dem Rundenschlüssel. Nur hier wirkt der **Schlüssel**.

**b)** ECB verschlüsselt jeden Block unabhängig, **gleiche Klartextblöcke ergeben gleiche Chiffratblöcke**. Flächen gleicher Farbe bleiben als Muster sichtbar (1 P.). CBC verknüpft jeden Klartextblock vorher per XOR mit dem **vorigen Chiffratblock** (beim ersten mit einem zufälligen IV), gleiche Blöcke sehen dann verschieden aus (1 P.).

**c)** 0101 0111 ⊕ 1000 0011 = 1101 0100 = **0xD4** (0,5 P.). Nochmaliges XOR mit demselben Schlüssel hebt sich auf: 0xD4 ⊕ 0x83 = 0x57 (0,5 P.).

→ Abschnitte 8.5, 9.1, 9.3

### D4 – Asymmetrische Verfahren (7 P.)

**a) (2 P.: öffentlich/geheim 1, gemeinsamer Schlüssel 1)**
- Öffentlich sind zwei gemeinsame Zahlen (Primzahl und Basis). Alice und Bob wählen je eine **geheime** Zahl.
- Beide berechnen daraus einen öffentlichen Wert und tauschen ihn offen aus. Zurückrechnen auf die geheime Zahl ist praktisch unmöglich (**diskreter Logarithmus**).
- Jede Seite verknüpft den fremden öffentlichen Wert mit dem eigenen Geheimnis. Beide erhalten **denselben Schlüssel**, ohne ihn zu übertragen.

**b) (2 P.: A und B 1, K 1)**
- A = 5⁴ mod 23 = 625 mod 23 = **4**
- B = 5³ mod 23 = 125 mod 23 = **10**
- Alice: K = 10⁴ mod 23: 10² = 100 ≡ 8, 8² = 64 ≡ **18**
- Bob: K = 4³ = 64 ≡ **18**. Beide Werte stimmen überein.

**c)** Die Werte sind **nicht authentisiert**. Mallory kann sich dazwischensetzen und mit beiden Seiten je einen eigenen Schlüssel vereinbaren (0,5 P.). Es hilft, die öffentlichen Werte zu **signieren** und den Signaturschlüssel per **Zertifikat** zu prüfen (0,5 P.).

**d)** *Erzeugen:* Alice hasht das Dokument und signiert den Hash mit ihrem **privaten** Schlüssel (1 P.). *Prüfen:* Bob hasht das Dokument selbst und prüft die Signatur mit Alices **öffentlichem** Schlüssel. Passt es, sind Inhalt unverändert und Herkunft belegt (1 P.).

### D5 – Post-Quanten-Algorithmen (6 P.)

**a)** Shor bedroht **RSA, Diffie-Hellman, ElGamal und ECC**, weil er Faktorisierung und diskreten Logarithmus effizient löst (1 P.). AES beruht nicht auf diesen Problemen. Grover beschleunigt dort nur die Schlüsselsuche; längere Schlüssel (AES-256) gleichen das aus (1 P.).

**b) (je 1 P.)**
- **ML-KEM** stellt einen **gemeinsamen geheimen Schlüssel** her, z. B. für eine TLS-Verbindung. Danach verschlüsselt AES.
- **ML-DSA** erzeugt **digitale Signaturen**, z. B. für ein Software-Update.

**c) (je 1 P.)**
- **Widerlegung:** „Harvest now, decrypt later“, Daten werden heute mitgeschnitten und später entschlüsselt. Patientendaten müssen Jahrzehnte geheim bleiben. Außerdem dauert die Umstellung Jahre, und der Zeitpunkt des Durchbruchs ist unbekannt.
- **Herausforderung**, z. B.: Es fehlt ein Überblick, wo Kryptografie steckt; Schlüssel und Signaturen sind größer; alte Geräte lassen sich nicht aktualisieren; beide Seiten müssen das neue Verfahren können.

→ Abschnitt 16a

### D6 – IPsec (4 P., vorläufig)

**a)** **AH** liefert Integrität und Authentizität, der Inhalt bleibt lesbar. **ESP** verschlüsselt zusätzlich, liefert also auch Vertraulichkeit (1 P.). MediTerm braucht **ESP**, weil Patientendaten über das Internet laufen (1 P.).

**b)** Im **Transportmodus** bleibt der ursprüngliche IP-Header außen, geschützt wird nur die Nutzlast. Im **Tunnelmodus** steckt das ganze ursprüngliche Paket in einem neuen (1 P.). Für zwei Standorte passt der **Tunnelmodus** zwischen den Gateways: Die Rechner brauchen keine eigene Einrichtung, und interne Adressen bleiben verborgen (1 P.).

→ Abschnitt 13. Nach der IPsec-Vorlesung im Januar abgleichen.

---

## Teil E – Pentesting (23 P.)

### E1 – Rahmen und Informationsbeschaffung (6 P.)

**a) (je 1 P., zwei genügen)**
- **Letter of Authorization:** schriftliche Erlaubnis des Berechtigten. Ohne sie wäre der Test strafbar.
- **Scope und Rules of Engagement:** welche Systeme, welcher Zeitraum, was ist tabu (z. B. DoS), wer ist im Notfall erreichbar.
- Auch richtig: **Auftrag** mit Leistung, Vergütung und Haftungsbegrenzung.

**b)** Passiv: öffentliche Quellen, kein Kontakt zum Ziel, praktisch nicht bemerkbar (1 P.). Aktiv: direkte Anfragen an das Ziel, genauer, aber erkennbar und nur mit Erlaubnis (1 P.). Zuordnung (je 0,5 P.): Google Dorks **passiv**, DNSDumpster **passiv**, Nmap **aktiv**, Directory Brute Force **aktiv**.

### E2 – Zugriff über das Webportal (8 P.)

**a)** **SQL Injection:** Die Eingabe wird als Teil des Befehls gelesen und verändert dessen Logik, z. B. wird die Passwortprüfung umgangen (1 P.). Wirksamste Maßnahme: **Prepared Statements**, die Befehl und Daten trennen (1 P.). Validierung und geringe Datenbankrechte sind Ergänzungen.

**b) (je 1 P.)**
- **In-Band:** Ergebnis oder Fehlermeldung steht direkt in der Antwort.
- **Boolean-Based:** Die Seite verhält sich bei wahren und falschen Bedingungen unterschiedlich.
- **Time-Based:** Nur die **Antwortzeit** verrät das Ergebnis, weil die Datenbank bei „wahr“ absichtlich wartet.

**c)** **IDOR** (Insecure Direct Object Reference). Es fehlt die **Berechtigungsprüfung auf dem Server** für das angeforderte Objekt.

**d)** Bei der Bind Shell öffnet das Opfer einen Port, eingehende Verbindungen blockieren Firewall und NAT meist (1 P.). Bei der Reverse Shell baut das Opfer die Verbindung **ausgehend** auf, das ist oft erlaubt (1 P.). Abwehr: ausgehenden Verkehr filtern.

### E3 – Rechteausweitung und Identitäten (9 P.)

**a)** Jeder Benutzer kann eigenen Code in das Skript schreiben, der spätestens nach einer Minute **mit root-Rechten** läuft (1 P.). Behebung: Schreibrecht nur für root, Aufgabe möglichst unter einem Konto mit geringen Rechten ausführen (1 P.).

**b)** Auslesen gespeicherter Zugangsdaten, nachdem man hohe Rechte erlangt hat (1 P.). Unter Windows: **SAM** (lokale Konten) und Speicher des **LSASS**-Prozesses (aktive Sitzungen); auf dem Domain Controller auch ntds.dit (1 P.).

**c)** NTLM weist die Kenntnis des **Hashs** nach, nicht des Passworts. Wer den Hash gestohlen hat, meldet sich direkt damit an (1 P.). Es wird nichts geknackt, deshalb ist die Passwortlänge egal. Es helfen NTLM einschränken, eindeutige lokale Admin-Passwörter (LAPS), Credential Guard (1 P.).

**d) (je 1 P.)**
- **Pre-Authentication:** Der Benutzer beweist dem Domain Controller mit einem verschlüsselten Zeitstempel, dass er sein Passwort kennt, ohne es zu senden.
- **TGT:** Er erhält ein Ticket Granting Ticket als Nachweis der Anmeldung.
- **Service-Ticket:** Damit fordert er ein Ticket für den Dateiserver an und legt es dort vor. Der Server prüft es und gewährt Zugriff nach den Rechten des Benutzers.

→ Abschnitte 18.1 bis 18.8

---

## Selbsteinschätzung

| Bereich mit unter 60 % | Als Nächstes |
|---|---|
| A | Zusammenfassung 1.2–1.5, 4, 5 |
| B | 17, dazu die Folien zu DoS und Social Engineering |
| C | 20–23, jeden Fall in eigenen Worten nacherzählen |
| D | 8.3 täglich mit zwei neuen Zahlenpaaren, dazu die kleinen Beispiele aus 8.5, dann 9, 10, 12.2, 13, 16a |
| E | 18, zu jedem Werkzeug „Wozu?“ in einem Satz beantworten |
