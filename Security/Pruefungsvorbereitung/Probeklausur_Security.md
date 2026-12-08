# Probeklausur IT-Sicherheit

**Modul:** IT-Sicherheit (Krämer, Karnas, Hanschmann)
**Bearbeitungszeit:** 120 Minuten
**Punkte:** 120 (Faustregel: 1 Punkt ≈ 1 Minute)
**Hilfsmittel:** nicht programmierbarer Taschenrechner. Gesetzestexte sind **nicht** zugelassen.
**Hinweise:** Stichpunkte genügen, wenn sie vollständig und begründet sind. Bei Rechenaufgaben müssen alle Zwischenschritte (modulo!) erkennbar sein. Alle benötigten Formeln stehen in der Formelsammlung unten. Die Musterlösung steht in [`Probeklausur_Security_Loesung.md`](Probeklausur_Security_Loesung.md).

| Teil | Thema | Punkte |
|---|---|---|
| A | Grundlagen, Risiko, Strategien, Angriffsvektoren | 24 |
| B | Kryptografie, MAC/HMAC, PKI | 40 |
| C | Angriffe und Pentesting | 23 |
| D | Recht und Compliance (StGB, DSGVO, IT-SiG, Haftung, DORA) | 18 |
| E | Fallstudie Energiesektor (CERT Polska) | 15 |
| | **Summe** | **120** |

**Formelsammlung (wird in der Klausur gestellt)**

Die Formeln muss man nicht auswendig können, aber sicher anwenden. Bewertet werden Rechenweg, Zwischenschritte und Interpretation.

| Thema | Formel |
|---|---|
| Einzelschaden | SLE = Anlagenwert × Schadensfaktor |
| Jahresverlust | ALE = Eintrittshäufigkeit pro Jahr × SLE |
| Wirtschaftlichkeit einer Maßnahme | Risikoreduktion = ALE_vorher − ALE_nachher; Nettoeffekt = Risikoreduktion − Kosten der Maßnahme pro Jahr |
| RSA-Schlüssel | n = p · q; φ(n) = (p − 1)(q − 1); 1 < e < φ(n) mit ggT(e, φ(n)) = 1; d = e⁻¹ mod φ(n), d. h. e · d ≡ 1 (mod φ(n)) |
| RSA ver- und entschlüsseln | c = mᵉ mod n; m = cᵈ mod n |
| Erweiterter euklidischer Algorithmus | ggT(a, b) = s · a + t · b (Bézout); aus s · e + t · φ(n) = 1 folgt d ≡ s (mod φ(n)) |
| RSA-OAEP | Nutzdaten je Block: k − 2 · hLen − 2 Byte (k = Modulus in Byte, hLen = Hashlänge in Byte); Chiffrat je Block: k Byte |
| Anzahl Blöcke | ⌈Datenmenge / Nutzdaten je Block⌉ |
| Diffie-Hellman | A = gᵃ mod p; B = gᵇ mod p; K = Bᵃ mod p = Aᵇ mod p |
| HMAC | HMAC_K(M) = H((K₀ ⊕ opad) ‖ H((K₀ ⊕ ipad) ‖ M)); K₀ = Schlüssel, auf die Blocklänge B des Hash aufgefüllt (SHA-256: B = 64 Byte); ipad = 0x36, opad = 0x5C, jeweils B-mal wiederholt |
| Base64 | je 3 Byte (24 Bit) → 4 Zeichen à 6 Bit; Länge mit Padding = 4 · ⌈n / 3⌉ Zeichen; Auffüllen mit `=` |
| ASN.1/DER | TLV-Kodierung (Tag, Länge, Wert); Tag INTEGER = 0x02 |

**Hilfswerte**

| Größe | Wert |
|---|---|
| ASCII | `H` = 0x48, `i` = 0x69, `!` = 0x21 |
| Base64-Alphabet | A–Z = 0–25, a–z = 26–51, 0–9 = 52–61, `+` = 62, `/` = 63 |
| Dezimale Einheiten | 1 GB = 10⁹ Byte |

---

## Teil A – Grundlagen, Risiko, Strategien (24 Punkte)

### Aufgabe A1 – Schutzziele (6 Punkte)

a) Nennen und definieren Sie die drei klassischen Schutzziele der Informationssicherheit sowie zwei abgeleitete Schutzziele. *(3 P.)*

b) Ordnen Sie jedem Vorfall das hauptsächlich verletzte Schutzziel zu. *(2 P.)*
1. Ein Angreifer ändert in einer Überweisung die IBAN.
2. Ein DDoS-Angriff legt den Online-Shop lahm.
3. Ein Mitarbeiter bestreitet, eine signierte Bestellung abgeschickt zu haben.
4. Ein Laptop mit unverschlüsselten Patientendaten wird gestohlen.

c) Grenzen Sie Security und Safety voneinander ab. *(1 P.)*

### Aufgabe A2 – Risiko berechnen (8 Punkte)

Ein Stadtwerk betreibt eine Steuerungsanlage mit einem Wiederbeschaffungswert von 2.400.000 €. Ein erfolgreicher Cyberangriff beschädigt erfahrungsgemäß 25 % der Anlage. Die Eintrittshäufigkeit wird auf 0,1 pro Jahr geschätzt.

a) Definieren Sie die Begriffe Bedrohung, Ereignis, Vorfall und Risiko und bringen Sie sie in eine Wirkungskette. *(2 P.)*

b) Berechnen Sie den Einzelschaden (SLE) und den erwarteten Jahresverlust (ALE). *(1 P.)*

c) Maßnahme 1 (MFA und Härtung des Fernzugangs) senkt die Eintrittshäufigkeit auf 0,02 pro Jahr und kostet 30.000 € pro Jahr. Maßnahme 2 (Offline-Backups und geübter Wiederanlaufplan) senkt den Schadensfaktor auf 10 % und kostet 40.000 € pro Jahr. Berechnen Sie für jede Maßnahme einzeln die Risikoreduktion und den rechnerischen Nettoeffekt. *(3 P.)*

d) Welche Maßnahme senkt die Wahrscheinlichkeit, welche die Schadenshöhe? Würden Sie Maßnahme 2 trotz des Ergebnisses umsetzen? Nennen Sie die vier Grundoptionen der Risikobehandlung. *(2 P.)*

### Aufgabe A3 – Sicherheitsstrategien (4 Punkte)

a) Nennen Sie die vier Strategien aus der Vorlesung. Welche reduzieren das Risiko, welche machen das Restrisiko beherrschbar? *(2 P.)*

b) Ordnen Sie zu: Datensparsamkeit, Härtung eines Servers (Minimalprinzip), Web Application Firewall, SIEM-Alarm bei ungewöhnlichem Login, forensische Sicherung, Notfallplan, Abschalten eines veralteten Internetdienstes, EDR blockiert verdächtigen Prozess. *(2 P.)*

### Aufgabe A4 – Angriffsvektoren (6 Punkte)

a) Erklären Sie kurz: Drive-by-Download, Supply-Chain-Angriff über Software-Updates, Business E-Mail Compromise (BEC) und homographische Domains. Nennen Sie je eine Gegenmaßnahme. *(4 P.)*

b) Erklären Sie die DNS Amplification. Warum ist sie für den Angreifer so „effizient“? Nennen Sie zwei Gegenmaßnahmen, darunter eine, die nicht das Opfer selbst umsetzen kann. *(2 P.)*

---

## Teil B – Kryptografie (40 Punkte)

### Aufgabe B1 – Symmetrisch, asymmetrisch, hybrid (8 Punkte)

Eine Serienstaffel mit 7 Folgen à 2 GB soll verschlüsselt verteilt werden.

a) Wie viele Byte Klartext passen in einen RSA-1024-Block mit OAEP und SHA-256? Wie viele RSA-Blöcke braucht eine Folge, und wie groß wird das Chiffrat einer Folge? *(3 P.)*

b) Warum verschlüsselt man die Staffel trotzdem nicht mit RSA oder ECC? Beschreiben Sie, wie hybride Verschlüsselung das Problem löst. Gehen Sie auf eine RSA-Variante und eine ECC-Variante ein. *(3 P.)*

c) Ein Kommilitone sagt: „ECC P-256 ist viel besser als RSA-1024, die Schlüssel sind kürzer und trotzdem sicherer.“ Was ist an diesem Vergleich methodisch falsch? Welche RSA-Schlüssellänge entspricht etwa P-256? *(2 P.)*

### Aufgabe B2 – RSA von Hand (8 Punkte)

Gegeben: p = 3, q = 11, e = 7, Nachricht m = 4.

a) Berechnen Sie n und φ(n) und prüfen Sie, ob e zulässig ist. *(2 P.)*

b) Bestimmen Sie d mit dem erweiterten euklidischen Algorithmus. Zeigen Sie die Bézout-Darstellung. *(3 P.)*

c) Verschlüsseln Sie m und entschlüsseln Sie das Ergebnis zur Probe. *(2 P.)*

d) Nennen Sie zwei Gründe, warum dieses „Lehrbuch-RSA“ in der Praxis unsicher wäre. *(1 P.)*

### Aufgabe B3 – Diffie-Hellman (7 Punkte)

a) Alice und Bob vereinbaren p = 23 und g = 5. Alice wählt a = 4, Bob wählt b = 7. Berechnen Sie A, B und den gemeinsamen Schlüssel K von beiden Seiten. *(3 P.)*

b) Welche Werte sind öffentlich, welche geheim? *(1 P.)*

c) Was ist bei nicht authentisiertem Diffie-Hellman das schwächste Glied? Muss Mallory dafür den diskreten Logarithmus lösen? Wie verhindert TLS diesen Angriff? *(3 P.)*

### Aufgabe B4 – Betriebsmodi und One-Time-Pad (4 Punkte)

a) Warum ist der ECB-Modus für Bilder oder strukturierte Daten ungeeignet? *(1 P.)*

b) Was leistet GCM zusätzlich zu CTR? Welche Regel gilt für die Nonce? *(1 P.)*

c) Welche Voraussetzungen muss ein One-Time-Pad erfüllen? Was verrät die Wiederverwendung des Pads einem Angreifer? *(2 P.)*

### Aufgabe B5 – Hash, MAC, HMAC und IPsec (7 Punkte)

a) Vergleichen Sie SHA-256-Hash, MAC und digitale Signatur: Wer kann den Wert erzeugen, und was braucht man zur Prüfung? Welche Verfahren liefern Nichtabstreitbarkeit? *(3 P.)*

b) Ein Entwickler sichert Bestellungen mit Tag = SHA-256(K ‖ M). Erklären Sie den Length-Extension-Angriff. Warum ist HMAC dagegen geschützt? *(3 P.)*

c) Wo steht der HMAC-Tag (ICV) bei IPsec AH und bei ESP? Welches der beiden Protokolle schützt zusätzlich den IP-Header? *(1 P.)*

### Aufgabe B6 – PKI, Zertifikate, Kodierung (6 Punkte)

a) Warum vertraut ein Browser einer Root-CA? Genügt ihre Selbstsignatur? *(1 P.)*

b) Mallory ersetzt das Serverzertifikat einer Bank durch ein eigenes. Unter welcher Voraussetzung akzeptiert der Browser es trotzdem? *(1 P.)*

c) Kodieren Sie die drei ASCII-Zeichen `Hi!` in Base64 und zeigen Sie die 6-Bit-Gruppen. Wie viele Base64-Zeichen entstehen aus 100 Byte Binärdaten (mit Padding)? Ist Base64 ein Vertraulichkeitsschutz? *(2 P.)*

d) Wie wird der ASN.1-INTEGER 200 in DER kodiert? Begründen Sie das zusätzliche Byte. *(1 P.)*

e) Wofür stehen PKCS #10, #11 und #12? *(1 P.)*

---

## Teil C – Angriffe und Pentesting (23 Punkte)

### Aufgabe C1 – Rahmen eines Pentests (3 Punkte)

a) Welche drei Dinge müssen vor einem Pentest geregelt sein? Welches Dokument ist das wichtigste? *(1 P.)*

b) Nennen Sie die Phasen eines Pentests in der richtigen Reihenfolge. Was unterscheidet passive von aktiver Reconnaissance? *(2 P.)*

### Aufgabe C2 – Web-Schwachstellen (9 Punkte)

Gegeben ist folgender Login-Code:

```php
$uname  = $_POST['uname'];
$passwd = $_POST['password'];
$sql = "SELECT * FROM users WHERE user_name='$uname' AND password='$passwd'";
$result = mysqli_query($con, $sql);
```

a) Erklären Sie die Schwachstelle. Was passiert bei der Eingabe `test' OR 1=1 -- ` als Benutzername? Schreiben Sie die entstehende Query auf. *(3 P.)*

b) Wie behebt man die Lücke richtig? Nennen Sie außerdem eine weitere Schwäche des Codes, die nichts mit SQL-Injection zu tun hat. *(2 P.)*

c) Erklären Sie Stored XSS, IDOR und Command Injection mit je einem Beispiel und einer Gegenmaßnahme. *(4 P.)*

### Aufgabe C3 – Systemnahe Angriffe (7 Punkte)

a) Was unterscheidet Bind Shell und Reverse Shell? Warum funktioniert die Reverse Shell häufiger, und welche Verteidigung setzt genau dort an? *(2 P.)*

b) Was bewirkt das SUID-Bit? Warum ist ein SUID-Root-Binary wie `find` oder `vim` ein Privilege-Escalation-Risiko? *(2 P.)*

c) Ein Angreifer hat eine Datei mit Passwort-Hashes erbeutet. Nennen Sie zwei Strategien zum Knacken und zwei Eigenschaften des Hash-Verfahrens, die das Cracking erschweren. *(1 P.)*

d) Was ist Pass-the-Hash? Warum muss der Angreifer den NTLM-Hash dafür nicht knacken? *(2 P.)*

### Aufgabe C4 – Active Directory (2 Punkte)

Erklären Sie AS-REP Roasting und Golden Ticket. Nennen Sie für beide eine Gegenmaßnahme.

### Aufgabe C5 – Schwachstellenbewertung (2 Punkte)

a) Was beschreibt der CVSS-Base-Score? Nennen Sie vier Metriken und die Schweregrade der Skala von 0 bis 10. *(1 P.)*

b) Warum reicht der Base-Score allein nicht, um die Patch-Reihenfolge in einem Unternehmen festzulegen? *(1 P.)*

---

## Teil D – Recht und Compliance (18 Punkte)

### Aufgabe D1 – Computerstrafrecht (8 Punkte)

a) Was unterscheidet ein Antragsdelikt von einem Offizialdelikt? Ordnen Sie §§ 202a, 202b, 202c, 303a und 303b StGB zu, so wie es die Vorlesung tut. Welche Ausnahme lässt die Strafverfolgung auch ohne Antrag zu? *(2 P.)*

b) Prüfen Sie für jeden Fall, welcher Straftatbestand des StGB in Betracht kommt. Begründen Sie kurz mit dem entscheidenden Tatbestandsmerkmal. *(4 P.)*
1. Ein Student errät das Standardpasswort des Routers seines Nachbarn, meldet sich an und liest die Kontaktliste auf dem angeschlossenen NAS.
2. Eine Person zeichnet in einem Café mit einem WLAN-Sniffer den unverschlüsselten Datenverkehr anderer Gäste auf.
3. Ein Forenbetreiber verkauft ein fertiges Phishing-Kit samt erbeuteter Passwortlisten.
4. Ransomware verschlüsselt die Patientendaten eines Krankenhauses, der Notaufnahmebetrieb muss eingestellt werden.
5. Ein Angreifer legt mit einem DDoS-Angriff den Online-Shop eines Mittelständlers für zwei Tage lahm.
6. Eine Administratorin lädt nmap und Metasploit herunter, um im Auftrag ihres Arbeitgebers einen Pentest durchzuführen.

c) Nennen Sie die Strafrahmen von § 202a, § 303a und § 303b Abs. 1, 2 und 4 StGB. Bei welchen dieser Delikte ist der Versuch strafbar? *(2 P.)*

### Aufgabe D2 – Datenschutz (6 Punkte)

a) Was ist das Recht auf informationelle Selbstbestimmung, und woher stammt es? Nennen Sie vier Grundsätze der Verarbeitung nach Art. 5 DSGVO. *(2 P.)*

b) Ein Online-Händler stellt fest, dass Unbekannte die Kundendatenbank kopiert haben. Welche Melde- und Benachrichtigungspflichten hat er nach der DSGVO? Nennen Sie Empfänger, Frist und vier Inhalte der Meldung. *(2 P.)*

c) Was verlangt Art. 32 DSGVO (Sicherheit der Verarbeitung)? Nennen Sie drei konkrete Anforderungen. Was bedeutet Art. 25 (Privacy by Default), und wie schnell muss eine Auskunft nach Art. 15 erteilt werden? *(2 P.)*

### Aufgabe D3 – IT-Sicherheitsgesetz, Haftung und Regulierung (4 Punkte)

a) Erklären Sie die Abstufung „allgemein anerkannte Regeln der Technik“, „Stand der Technik“ und „Stand der Wissenschaft und Forschung“. Welches Niveau verlangen IT-Sicherheitsgesetz und DSGVO? Nennen Sie zwei Auswirkungen des IT-Sicherheitsgesetzes. *(1 P.)*

b) Bei einer Aktiengesellschaft fällt nach einem Ransomware-Angriff wochenlang die Produktion aus. Es gab keinen Notfallplan und keine funktionierende Datensicherung. Haftet der Vorstand? Nennen Sie die Rechtsgrundlagen, die Beweislastregel und das richtungsweisende Urteil. Wie kann sich ein Vorstand entlasten? *(2 P.)*

c) Für wen gilt DORA, und welche vier Anforderungsbereiche stellt die Verordnung? Haftet ein Administrator als Arbeitnehmer unbegrenzt, wenn er leicht fahrlässig einen Fehler macht? *(1 P.)*

---

## Teil E – Fallstudie Energiesektor (15 Punkte)

Lesen Sie die Zusammenfassung. Sie basiert auf dem CERT-Polska-Bericht über die Angriffe vom 29. Dezember 2025.

> Am 29. Dezember 2025 griff ein Akteur gleichzeitig mehr als 30 Wind- und Solarparks, ein Heizkraftwerk für fast eine halbe Million Kunden und einen Industriebetrieb in Polen an. Alle Angriffe waren rein destruktiv.
>
> **Netzanschlusspunkt der Parks:** Jede Anlage hatte eine FortiGate als VPN-Konzentrator und Firewall. Das VPN-Interface war aus dem Internet erreichbar und erlaubte Logins **ohne Multi-Faktor-Authentifizierung**. Einige Geräte waren über längere Zeit für Remote-Code-Execution-Lücken verwundbar. In der Branche ist es üblich, **dieselben Konten und Passwörter an mehreren Standorten** zu verwenden. Die Netze waren zwar in VLANs getrennt, der Angreifer hatte auf der FortiGate aber Administratorrechte.
>
> **Fernwirktechnik (RTU):** Die RTUs liefen mit **Standard-Zugangsdaten** (Konto „Default“) und hatten ein Webinterface. Darüber spielte der Angreifer manipulierte Firmware ein. 240 Byte 0xFF am Einsprungpunkt lösten eine Neustartschleife aus. Eine Signaturprüfung der Firmware („Secure Update“) war verfügbar, aber **auf keinem Gerät aktiviert**. Zudem existierte eine Schwachstelle, mit der sie sich umgehen ließ.
>
> **Schutzrelais:** FTP war ab Werk aktiv. Mit einem eingebauten Konto mit Standardpasswort löschte der Angreifer Systemdateien. Bei Installation nach Herstellerempfehlung wäre das Konto deaktiviert gewesen.
>
> **HMI-Rechner (Windows 10):** Lokales Admin-Konto mit bei der Inbetriebnahme gesetztem Standardpasswort. Der Angreifer meldete sich per RDP an. Mit PowerShell aktivierte er administrative Freigaben und legte eine Firewall-Regel namens „Microsoft Update“ für TCP 445 (SMB) an.
>
> **Industriebetrieb:** Hier waren Spuren schon Monate vorher sichtbar. Der Wiper wurde per Gruppenrichtlinie (GPO) verteilt, aber die EDR-Lösung erkannte und blockierte ihn.
>
> Am Tag des Angriffs setzte der Angreifer alle FortiGates auf Werkseinstellungen zurück.

a) Identifizieren Sie vier Schwachstellen und ordnen Sie jeweils das betroffene Schutzziel und eine Gegenmaßnahme zu. *(4 P.)*

b) Ordnen Sie Ihre Maßnahmen den vier Sicherheitsstrategien zu. Welche Strategie hat im Industriebetrieb den Schaden verhindert, und was hätte dort früher greifen müssen? *(4 P.)*

c) Erklären Sie, wie eine aktivierte Firmware-Signaturprüfung den RTU-Angriff verhindert hätte. Gehen Sie auf Hash, privaten und öffentlichen Schlüssel und den Vertrauensanker ein. Warum hätte sie in diesem Fall trotzdem nicht sicher geschützt? *(3 P.)*

d) Was bedeutet das Zurücksetzen der FortiGates auf Werkseinstellungen für die Forensik? Nennen Sie einen Grundsatz der forensischen Sicherung und ein Werkzeug für Datenträgerabbilder aus dem „Cyberkoffer“-Handout. *(2 P.)*

e) Angenommen, ein deutsches Heizkraftwerk wäre genauso angegriffen worden. Welche Straftatbestände des StGB erfüllt der Täter, und warum liegt ein besonders schwerer Fall nahe? Welche Meldepflicht hätte der Betreiber als kritische Infrastruktur? *(2 P.)*
