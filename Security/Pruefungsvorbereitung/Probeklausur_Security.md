# Probeklausur IT-Sicherheit

**Modul:** IT-Sicherheit (Karnas, Hüfner, Krämer)
**Bearbeitungszeit:** 120 Minuten
**Punkte:** 120 (Faustregel: 1 Punkt ≈ 1 Minute)
**Hilfsmittel:** keine *(Annahme; bitte die Ansage der Dozenten beachten)*

**Hinweise:** Ausgerichtet an der offiziellen [Klausurvorbereitung v02](IT-Sicherheit_Klausurvorbereitung_v02.pdf): erklären **in eigenen Worten**, Zusammenhänge, Anwendung auf Beispiele. Sicher rechnen können musst du den euklidischen Algorithmus (D1). Nach Auskunft der Dozenten sind daneben kleine Rechenaufgaben nach Vorlesungsbeispielen möglich (D3c, D4b). IPsec (D6) wird erst im Januar behandelt, die Aufgabe ist deshalb vorläufig. Paragraphennummern werden nicht verlangt, der Inhalt der Regelung schon. Aufbau und Punkte sind eine eigene Annahme, keine Vorgabe der Dozenten. Lösung: [`Probeklausur_Security_Loesung.md`](Probeklausur_Security_Loesung.md).

| Teil | Thema | Offizieller Block | Punkte |
|---|---|---|---|
| A | Grundlagen, Organisation, Standards | Kapitel 1–3 | 28 |
| B | Schwachstellen, Angriffe, Social Engineering | Kapitel 3–4 | 20 |
| C | Recht, Haftung, Datenschutz | Kapitel 2 und 5 | 16 |
| D | Kryptografie, Post-Quanten, IPsec | Kapitel 6–8, IPsec | 33 |
| E | Pentesting | Pentesting | 23 |
| | **Summe** | | **120** |

---

## Teil A – Grundlagen, Organisation, Standards (28 Punkte)

**Szenario für A1–A3:** Die *MediTerm GmbH* (400 Mitarbeitende) betreibt eine Online-Terminplattform für Arztpraxen. Sie nutzt Cloud-Dienste, dazu einen alten Server für die Abrechnung. Einen CISO gibt es nicht, „die IT macht das nebenbei“.

### Aufgabe A1 – Schutzziele und Strategien (9 Punkte)

a) Nenne die drei klassischen Schutzziele und gib für jedes ein Beispiel **aus dem Szenario**, wie es verletzt werden könnte. (3 P.)

b) Bei einem Katastrophenwarnsystem und beim Onlinebanking stehen verschiedene Schutzziele an erster Stelle. Nenne jeweils das wichtigste und begründe. (2 P.)

c) Nenne die vier IT-Sicherheitsstrategien und je eine passende Maßnahme für MediTerm. (4 P.)

### Aufgabe A2 – Organisation (8 Punkte)

a) MediTerm fällt in die Kategorie „kleine und mittlere Unternehmen“. Warum reicht „die IT macht das nebenbei“ nicht mehr, und was braucht das Unternehmen stattdessen? Nenne drei Punkte. (3 P.)

b) Was ist das Information Technology Risk Council (ITRC)? Nenne zwei Aufgaben und zwei typische Mitglieder. (3 P.)

c) In einem RACI-Diagramm steht für Netzwerksicherheit: R = Netzwerkadministrator, A = CIO, C = CISO, I = ITRC. Erkläre in eigenen Worten, was der CISO hier tut und was nicht. (2 P.)

### Aufgabe A3 – Resilienz und Angreiferdenken (4 Punkte)

a) Erkläre „Design for Resilience“ und nenne zwei seiner Prinzipien. (2 P.)

b) „Routine hat zwei Seiten.“ Erkläre beide an je einem Beispiel. (2 P.)

### Aufgabe A4 – Standards und sichere Entwicklung (7 Punkte)

a) Ordne den passenden Standard zu und begründe in einem Halbsatz: (1) Cloud-Anbieter will Kunden seine Sicherheit nachweisen, (2) kleine Kommune sucht einen niedrigschwelligen ISMS-Einstieg, (3) Zulieferer der Automobilindustrie, (4) Webshop verarbeitet Kreditkartendaten. (4 P.)

b) Was unterscheidet einen ISAE-3402-Bericht vom Typ 1 von einem vom Typ 2? (1 P.)

c) Grenze **Input Validation** und **Input Sanitization** voneinander ab. (2 P.)

---

## Teil B – Schwachstellen, Angriffe, Social Engineering (20 Punkte)

### Aufgabe B1 – Denial of Service (6 Punkte)

a) Erkläre den Ablauf eines **DNS-Amplification-Angriffs** in eigenen Worten. Gehe auf die gefälschte Absenderadresse und die Verstärkung ein. (2 P.)

b) Wie funktioniert **SYN Flooding**, und wie kann man sich schützen? (2 P.)

c) Ein Unternehmen erhält eine Mail: „Zahlen Sie 5 Bitcoin, sonst legen wir Ihre Seite lahm.“ Nenne zwei sinnvolle Schritte und begründe, warum Zahlen keine gute Lösung ist. (2 P.)

### Aufgabe B2 – Malware und Codefehler (7 Punkte)

a) Grenze **Virus**, **Wurm** und **Trojanisches Pferd** voneinander ab. (3 P.)

b) Ein C-Programm enthält diese Zeilen. Erkläre das Problem, eine mögliche Folge und eine Verbesserung. (3 P.)

```c
char name[16];
strcpy(name, eingabe);
```

c) Worin unterscheiden sich **MITRE ATT&CK** und **CVSS**? (1 P.)

### Aufgabe B3 – Social Engineering (7 Punkte)

*Eine Person mit Leiter und Werkzeugkoffer sagt am Empfang, sie müsse „dringend den Drucker im Serverraum prüfen“. Eine Mitarbeiterin hält ihr die Tür auf. Später fehlt nichts, aber an einem Rechner steckt ein unbekannter USB-Stick.*

a) Nenne und erkläre zwei Social-Engineering-Techniken aus dem Fall. (2 P.)

b) Was ist der Unterschied zwischen passiven und aktiven Social-Engineering-Angriffen? Gib je ein Beispiel. (2 P.)

c) Nenne je eine technische und eine organisatorische Gegenmaßnahme, und erkläre, warum eine einmalige Schulung nicht genügt. (3 P.)

---

## Teil C – Recht, Haftung, Datenschutz (16 Punkte)

### Aufgabe C1 – Strafbar oder nicht? (6 Punkte)

Beschreibe jeweils, **welches Verhalten** die Rechtsordnung hier unter Strafe stellt bzw. warum es erlaubt ist. Paragraphennummern sind nicht nötig. (je 2 P.)

1. Ein Student errät das Passwort eines fremden E-Mail-Kontos und liest die Nachrichten.
2. Eine Administratorin lädt ein Passwort-Knackprogramm herunter und testet damit im Auftrag ihres Arbeitgebers die eigenen Konten.
3. Ein entlassener Mitarbeiter löscht aus Rache Kundendaten auf dem Firmenserver.

### Aufgabe C2 – Haftung (4 Punkte)

Die Geschäftsführung einer GmbH überträgt die gesamte IT-Sicherheit auf den IT-Leiter. Mehrere Warnungen vor fehlenden Backups bleiben bei ihr liegen, dann verschlüsselt Ransomware alle Daten.

a) Ist die Geschäftsführung durch die Übertragung aus der Verantwortung? Begründe. (2 P.)

b) Kann sich das *Unternehmen selbst* strafbar machen? Welche Folge ist trotzdem möglich? (2 P.)

### Aufgabe C3 – Datenschutzvorfall (6 Punkte)

Bei einem Angriff wurden Namen und Diagnosen von 3 000 Patienten kopiert.

a) Nenne die fünf Phasen des Incident-Management-Prozesses in der richtigen Reihenfolge. (2 P.)

b) Wen muss das Unternehmen informieren, bis wann, und warum in diesem Fall auch die Betroffenen? (3 P.)

c) Warum lohnt es sich auch finanziell, den Schaden der Betroffenen schnell zu mindern? (1 P.)

---

## Teil D – Kryptografie, Post-Quanten, IPsec (33 Punkte)

### Aufgabe D1 – Euklidischer Algorithmus (6 Punkte)

a) Bestimme **ggT(1386, 1050)** mit dem euklidischen Algorithmus. Gib den vollständigen Rechenweg an. (3 P.)

b) Prüfe mit dem euklidischen Algorithmus, ob **391 und 299** teilerfremd sind. (2 P.)

c) Warum muss bei RSA ggT(e, φ(n)) = 1 gelten? Antworte in einem Satz. (1 P.)

### Aufgabe D2 – Klassische Verfahren (4 Punkte)

a) Verschlüssele **ANGRIFF** mit dem Polybios-Quadrat (5×5, I und J in einem Feld, erst Zeile, dann Spalte). (2 P.)

b) Worin unterscheiden sich Steganografie und Kryptografie? Nenne ein Beispiel für Steganografie. (2 P.)

### Aufgabe D3 – AES und Betriebsmodi (6 Punkte)

a) Nenne die vier Schritte einer AES-Runde und erkläre, welche Eigenschaft jeder beiträgt. (3 P.)

b) Ein Bild wird mit AES im ECB-Modus verschlüsselt, das Motiv bleibt erkennbar. Erkläre warum, und wie CBC das verhindert. (2 P.)

c) Berechne für AddRoundKey 0x57 ⊕ 0x83. Warum lässt sich dieser Schritt leicht umkehren? (1 P.)

### Aufgabe D4 – Asymmetrische Verfahren (7 Punkte)

a) Erkläre den Diffie-Hellman-Schlüsselaustausch **ohne Zahlen**. Was ist öffentlich, was geheim, und was kommt heraus? (2 P.)

b) Rechne ein kleines Beispiel: p = 23, g = 5, Alice wählt a = 4, Bob wählt b = 3. Bestimme A, B und den gemeinsamen Schlüssel K. (2 P.)

c) Warum schützt Diffie-Hellman allein nicht vor einem Man-in-the-Middle, und was hilft? (1 P.)

d) Alice will ein Dokument elektronisch signieren. Beschreibe Erzeugung und Prüfung der Signatur, inklusive der verwendeten Schlüssel und der Rolle des Hashs. (2 P.)

### Aufgabe D5 – Post-Quanten-Algorithmen (6 Punkte)

a) Welche heutigen Verfahren bedroht der Shor-Algorithmus, und warum ist AES weniger betroffen? (2 P.)

b) Welche Aufgabe erfüllt **ML-KEM**, welche **ML-DSA**? Nenne je ein Einsatzbeispiel. (2 P.)

c) „Es gibt noch keinen brauchbaren Quantencomputer, also können wir warten.“ Widerlege die Aussage und nenne eine Herausforderung bei der Umstellung. (2 P.)

### Aufgabe D6 – IPsec (4 Punkte, vorläufig)

MediTerm verbindet zwei Standorte über das Internet mit einem IPsec-VPN.

a) Unterscheide **AH** und **ESP** nach ihren Schutzzielen. Was braucht MediTerm, und warum? (2 P.)

b) Unterscheide **Transport-** und **Tunnelmodus** und wähle den passenden für die Standortverbindung. (2 P.)

---

## Teil E – Pentesting (23 Punkte)

**Szenario:** Du testest im Auftrag der *MediTerm GmbH* deren Webportal und das interne Windows-Netz.

### Aufgabe E1 – Rahmen und Informationsbeschaffung (6 Punkte)

a) Welche zwei Dokumente bzw. Regelungen brauchst du **vor** dem ersten Scan, und was steht jeweils darin? (2 P.)

b) Unterscheide passive und aktive Reconnaissance und ordne zu: Google Dorks, Nmap-Portscan, DNSDumpster, Directory Brute Force. (4 P.)

### Aufgabe E2 – Zugriff über das Webportal (8 Punkte)

a) Die Anmeldung setzt Benutzereingaben direkt in eine SQL-Abfrage ein. Erkläre die Schwachstelle und die wirksamste Gegenmaßnahme. (2 P.)

b) Unterscheide In-Band, Boolean-Based und Time-Based SQL Injection danach, **woran der Angreifer das Ergebnis erkennt**. (3 P.)

c) Ein Patient ruft `/rechnung?id=1001` auf, ändert die Zahl auf 1002 und sieht eine fremde Rechnung. Wie heißt die Schwachstelle, und was fehlt im Programm? (1 P.)

d) Warum kommt ein Angreifer mit einer Reverse Shell oft eher zum Ziel als mit einer Bind Shell? (2 P.)

### Aufgabe E3 – Rechteausweitung und Identitäten (9 Punkte)

a) Auf einem Linux-Server führt cron jede Minute als root ein Skript aus, das jeder Benutzer ändern darf. Erkläre die Gefahr und die Behebung. (2 P.)

b) Was ist Credential Dumping, und welche zwei Speicherorte sind unter Windows lohnend? (2 P.)

c) Erkläre **Pass the Hash**. Warum hilft ein sehr langes Passwort hier nicht? (2 P.)

d) Beschreibe in eigenen Worten, wie ein Benutzer mit **Kerberos** Zugriff auf einen Dateiserver bekommt. Verwende die Begriffe *Pre-Authentication*, *TGT* und *Service-Ticket*. (3 P.)
