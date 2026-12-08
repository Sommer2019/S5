# Musterlösung Probeklausur IT-Sicherheit

Zu [`Probeklausur_Security.md`](Probeklausur_Security.md). Die Stichpunkte sind ein **Erwartungshorizont**: Eigene Formulierungen mit den Kernpunkten bekommen volle Punkte. Bei Rechenaufgaben gibt es Teilpunkte für den richtigen Ansatz, auch bei Folgefehlern. Die Formeln sind in der Klausur gegeben (Formelsammlung). Punkte gibt es deshalb für die Wahl der richtigen Formel, nachvollziehbare Zwischenschritte (vor allem beim Rechnen modulo) und die Interpretation, nicht für das Aufschreiben der Formel. Die Begriffe folgen den Foliensätzen IT-Sicherheit Teil 1, den Security-Präsentationen, Kryptografie (Galois, RSA, ECC), MAC/HMAC, Pentesting und dem CERT-Polska-Bericht. Teil D folgt den Rechtsfolien (Kapitel 5 „Rechtliche Regelungen“, „Sorgfaltspflichten“, „Haftung“, „Was gilt alles so?“).

---

## Teil A – Grundlagen, Risiko, Strategien (24 P.)

### A1 – Schutzziele (6 P.)

**a) (3 P.)**
- **Klassische Schutzziele (je 0,5 P.):**
  - **Vertraulichkeit:** Informationen sind nur Berechtigten zugänglich.
  - **Integrität:** Daten werden nicht unbemerkt verändert, sind also korrekt und vollständig.
  - **Verfügbarkeit:** Systeme und Daten stehen zur Verfügung, wenn sie gebraucht werden.
- **Abgeleitete Schutzziele, zwei davon (je 0,75 P.):**
  - **Authentizität:** Echtheit bzw. Herkunft ist nachweisbar.
  - **Verbindlichkeit (Nichtabstreitbarkeit):** Eine Handlung kann nicht abgestritten werden.
  - **Zurechenbarkeit:** Handlungen lassen sich einer Person zuordnen.
  - Anonymität bzw. Pseudonymität.

**b) (je 0,5 P.)**
1. Integrität, ggf. auch Authentizität
2. Verfügbarkeit
3. Verbindlichkeit (Nichtabstreitbarkeit)
4. Vertraulichkeit

**c) (1 P.)**
- **Security:** Schutz des Systems vor der Umwelt, also vor absichtlichen Angriffen.
- **Safety:** Schutz der Umwelt (Menschen, Anlagen) vor Fehlfunktionen des Systems.
- In Industrieanlagen hängen beide zusammen: Ein Cyberangriff kann zum Safety-Problem werden, z. B. eine Explosion durch manipulierte Steuerung.

### A2 – Risiko (8 P.)

**a) (2 P.)**
- **Bedrohung:** mögliche Ursache eines unerwünschten Ereignisses.
- **Ereignis:** beobachtbare Zustandsänderung, nicht zwingend schädlich.
- **Vorfall:** sicherheitsrelevantes Ereignis, bei dem ein Schutzziel verletzt oder konkret gefährdet ist.
- **Risiko:** bewertete Möglichkeit, dass aus einer Bedrohung ein Schaden entsteht, R = p × S. Das Risiko ist noch nicht der Schaden selbst.
- **Kette:** Bedrohung → Ereignis → Vorfall → Schaden.

**b) (1 P.)**
- SLE = 2.400.000 € × 0,25 = **600.000 €**.
- ALE = 0,1 × 600.000 € = **60.000 € pro Jahr**.

**c) (3 P.)**

| | Maßnahme 1 | Maßnahme 2 |
|---|---|---|
| Neuer ALE | 0,02 × 600.000 € = 12.000 € | SLE = 2.400.000 € × 0,10 = 240.000 €. ALE = 0,1 × 240.000 € = 24.000 € |
| Risikoreduktion | 60.000 € − 12.000 € = **48.000 €/Jahr** | 60.000 € − 24.000 € = **36.000 €/Jahr** |
| Nettoeffekt | 48.000 € − 30.000 € = **+18.000 €/Jahr**, wirtschaftlich plausibel | 36.000 € − 40.000 € = **−4.000 €/Jahr**, rein rechnerisch nicht plausibel |

**d) (2 P.)**
- Maßnahme 1 senkt die **Wahrscheinlichkeit** p. Maßnahme 2 senkt die **Schadenshöhe** S (0,5 P.).
- **Trotzdem umsetzen (0,5 P.):** Ja, vertretbar. Die Risikorechnung ersetzt keine Sicherheitsentscheidung, sie macht Annahmen sichtbar. Bei Versorgern zählen zusätzlich die Sicherheit von Menschen, Versorgungspflicht, Regulierung (KRITIS), Haftung und Reputation. Backups helfen außerdem gegen viele andere Bedrohungen, z. B. Ransomware und Hardwaredefekte. Die Schätzwerte sind unsicher.
- **Vier Optionen (1 P.):**
  - **Vermeiden:** Die Aktivität bzw. die Risikoquelle wird beseitigt.
  - **Vermindern:** Maßnahmen senken p und/oder S.
  - **Übertragen/Teilen:** Versicherung, Vertrag.
  - **Akzeptieren:** Das Restrisiko wird bewusst getragen und dokumentiert.

### A3 – Strategien (4 P.)

**a) (2 P.)** Vermeiden, Entgegenwirken, Erkennen, Reagieren. **Vermeiden und Entgegenwirken** setzen vor dem Angriff an und reduzieren das Risiko. **Erkennen und Reagieren** setzen während oder nach dem Angriff an und machen das Restrisiko beherrschbar.

**b) (2 P., je Zuordnung 0,25 P.)**

| Strategie | Maßnahmen |
|---|---|
| Vermeiden | Datensparsamkeit, Härtung bzw. Minimalprinzip, veralteten Dienst abschalten |
| Entgegenwirken | Web Application Firewall, EDR blockiert Prozess. Gemeint sind Mechanismen, die einen laufenden Angriff unwirksam machen. |
| Erkennen | SIEM-Alarm bei ungewöhnlichem Login |
| Reagieren | forensische Sicherung, Notfallplan |

EDR lässt sich je nach Begründung auch bei „Erkennen“ einordnen.

### A4 – Angriffsvektoren (6 P.)

**a) (je 1 P.)**

| Angriffsvektor | Erklärung | Gegenmaßnahme |
|---|---|---|
| Drive-by-Download | Der Besuch einer manipulierten Website reicht. Ein Exploit-Kit nutzt Lücken in Browser bzw. Plugins und lädt Malware ohne Zutun nach. | Patchen, Script-Blocker bzw. Sandboxing, Web-Filter |
| Supply Chain | Der Angreifer kompromittiert einen Hersteller bzw. seinen Update-Server. Signierte, vertrauenswürdige Updates verteilen die Schadsoftware (z. B. SolarWinds). Vertrauen wird zum Angriffspfad. | SBOM, Updates gestaffelt bzw. in Testumgebung prüfen, Segmentierung, Anomalie-Erkennung, Lieferantenbewertung |
| BEC | Gezielte Täuschung, z. B. ein gefälschter CEO oder eine geänderte Lieferanten-IBAN. Oft ohne Malware, deshalb erst spät bemerkt. | Vier-Augen-Prinzip, Rückruf über bekannte Nummer, DMARC/SPF/DKIM, Awareness |
| Homographische Domains | Ähnlich aussehende Zeichen, z. B. kyrillisches „а“ statt lateinischem „a“, oder Punycode-Domains für Phishing. | Browser zeigt Punycode an, Passwort-Manager (füllt nur auf echter Domain aus), FIDO2 |

**b) (2 P.)**
- **Ablauf:** Der Angreifer schickt kleine DNS-Anfragen (z. B. ANY oder DNSSEC-Records) mit **gefälschter Absenderadresse = Opfer-IP** an offene Resolver. Die großen Antworten gehen an das Opfer.
- **Effizienz:** Der Verstärkungsfaktor liegt bei bis zu etwa 50–100×, und der Angreifer bleibt verborgen (1 P.).
- **Gegenmaßnahmen (1 P.):**
  - Beim Opfer: DDoS-Schutzdienst bzw. Scrubbing beim Provider, Rate Limiting.
  - Nicht beim Opfer: Ingress-Filter gegen IP-Spoofing **bei den Providern der Angreifer** (BCP 38), **offene Resolver schließen** bzw. Response Rate Limiting bei Resolver-Betreibern.

---

## Teil B – Kryptografie (40 P.)

### B1 – Hybrid (8 P.)

**a) (3 P.)**
- RSA-1024: k = 128 Byte. OAEP mit SHA-256: hLen = 32. Nutzdaten = 128 − 2 · 32 − 2 = **62 Byte** pro Block (1 P.).
- Blöcke pro Folge: 2 · 10⁹ / 62 ≈ 32.258.064,5, also **32.258.065 Blöcke** (1 P.).
- Chiffrat: 32.258.065 × 128 Byte ≈ **4,13 GB** pro Folge, also mehr als doppelt so groß. Für die Staffel sind es 225.806.455 Blöcke ≈ 28,9 GB (1 P.).

**b) (3 P.)**
- **Gründe gegen RSA/ECC für die Daten (1 P.):**
  - Asymmetrische Operationen sind um Größenordnungen langsamer. Im Benchmark braucht RSA-1024 rund 1 h 28 min zum Verschlüsseln und fast 18 h zum Entschlüsseln. AES-256-GCM braucht etwa 100 s.
  - Das Datenvolumen wächst stark.
  - ECC ist gar kein Datenverschlüsselungsverfahren, sondern dient zur Schlüsselvereinbarung bzw. Signatur.
- **Hybrid (1 P.):** Ein zufälliger symmetrischer Schlüssel verschlüsselt die Daten mit AES-256-GCM. Das Chiffrat bleibt etwa gleich groß (plus Tags), und die Integrität ist durch AEAD gesichert. Asymmetrisch geschützt wird nur der Schlüssel.
- **Varianten (1 P.):**
  - **A (RSA):** RSA-OAEP verpackt den 32-Byte-AES-Schlüssel mit dem öffentlichen Schlüssel des Empfängers.
  - **B (ECC):** ECDH (z. B. mit ephemerem Schlüssel) plus HKDF leitet den AES-Schlüssel ab.

**c) (2 P.)**
- Man muss **gleiche Sicherheitsstärken** vergleichen. RSA-1024 bietet nur etwa 80 Bit und gilt als nicht mehr ausreichend. P-256 bietet etwa 128 Bit (1 P.).
- Fair wäre der Vergleich **RSA-3072 ↔ ECC P-256**, beide etwa 128 Bit (NIST SP 800-57). Dann bleibt der Vorteil von ECC: kleinere Schlüssel und schnellere private Operationen (1 P.).

### B2 – RSA (8 P.)

**a) (2 P.)**
- n = 3 · 11 = **33**.
- φ(n) = (3 − 1)(11 − 1) = **20**.
- e = 7 ist zulässig: 1 < 7 < 20 und ggT(7, 20) = 1.

**b) (3 P.)**
- Euklid:
  - 20 = 2 · 7 + 6
  - 7 = 1 · 6 + 1
  - 6 = 6 · 1 + 0, also ggT = 1.
- Rückwärts einsetzen: 1 = 7 − 1 · 6 = 7 − (20 − 2 · 7) = **3 · 7 − 1 · 20**.
- Damit ist **d = 3**. Probe: 7 · 3 = 21 ≡ 1 (mod 20).

**c) (2 P.)**
- **Verschlüsseln:** c = 4⁷ mod 33.
  - 4² = 16
  - 4⁴ = 256 ≡ 256 − 231 = 25
  - 4⁷ = 4⁴ · 4² · 4 = 25 · 16 · 4 = 1600 ≡ 1600 − 1584 = **16**
- **Entschlüsseln:** m = 16³ mod 33 = 4096 mod 33 = 4096 − 4092 = **4**. Stimmt.

**d) (1 P., zwei davon)**
- Der Modulus ist winzig und sofort faktorisierbar. Real sind ≥ 3072 Bit nötig.
- Ohne Padding ist das Verfahren deterministisch: Gleicher Klartext ergibt gleiches Chiffrat, man kann Klartexte durch Probieren erraten.
- Lehrbuch-RSA ist malleabel (multiplikative Manipulation), deshalb OAEP bzw. PSS.
- Kleines e mit kleinem m ist unsicher.

### B3 – Diffie-Hellman (7 P.)

**a) (3 P.)**
- A = 5⁴ mod 23 = 625 mod 23 = 625 − 621 = **4**.
- B = 5⁷ mod 23: 5² = 25 ≡ 2, 5⁴ ≡ 4, 5⁷ = 5⁴ · 5² · 5 = 4 · 2 · 5 = 40 ≡ **17**.
- **Alice:** K = Bᵃ = 17⁴ mod 23. 17² = 289 ≡ 289 − 276 = 13. 13² = 169 ≡ 169 − 161 = **8**.
- **Bob:** K = Aᵇ = 4⁷ mod 23. 4² = 16, 4⁴ = 256 ≡ 3, 4⁷ = 3 · 16 · 4 = 192 ≡ 192 − 184 = **8**. Gleich, also **K = 8**.

**b) (1 P.)**
- Öffentlich: p, g, A, B.
- Geheim: a, b und K. Aus K leitet das Protokoll die Sitzungsschlüssel ab.

**c) (3 P.)**
- Das schwächste Glied ist die **fehlende Authentisierung**: Niemand prüft, von wem A und B stammen (1 P.).
- Mallory muss **keinen** diskreten Logarithmus lösen. Als Man-in-the-Middle ersetzt sie A und B durch eigene Anteile. Dann vereinbart sie einen Schlüssel mit Alice und einen mit Bob, entschlüsselt alles und verschlüsselt es neu (1 P.).
- **TLS:** Der Server **signiert** seinen (ephemeren) DH-Anteil mit seinem privaten Schlüssel. Der Client prüft die Signatur mit dem öffentlichen Schlüssel aus dem **Zertifikat**, und dieses über die CA-Kette bis zum Trust Anchor (1 P.).

### B4 – Betriebsmodi und OTP (4 P.)

**a) (1 P.)** ECB verschlüsselt jeden Block unabhängig mit demselben Schlüssel. Gleiche Klartextblöcke ergeben gleiche Chiffratblöcke. Muster bleiben sichtbar (das bekannte „Pinguin“-Bild), Blöcke lassen sich vertauschen oder wiederholen.

**b) (1 P.)**
- CTR macht aus der Blockchiffre eine Stromchiffre: Ein Zähler wird verschlüsselt, das Ergebnis per XOR mit dem Klartext verknüpft. Das ist parallelisierbar.
- **GCM** ergänzt eine **Authentisierung** (GMAC-Tag), es ist also ein AEAD-Verfahren für Vertraulichkeit und Integrität, optional mit zusätzlichen Daten (AAD).
- **Nonce-Regel:** Eine Nonce darf **pro Schlüssel nie wiederverwendet** werden. Sonst wiederholt sich der Schlüsselstrom, und die Authentisierung bricht.

**c) (2 P.)**
- **Voraussetzungen (1 P.):** Das Pad ist zufällig, gleichverteilt und unabhängig, geheim, mindestens so lang wie die Nachricht und wird **nur einmal** verwendet.
- **Wiederverwendung (1 P.):** C₁ ⊕ C₂ = M₁ ⊕ M₂. Der Schlüssel fällt heraus, und mit Sprachstatistik bzw. bekanntem Klartext lassen sich beide Nachrichten rekonstruieren. Das OTP bietet perfekte Vertraulichkeit, aber keine Integrität (Bits sind gezielt kippbar).

### B5 – Hash, MAC, HMAC, IPsec (7 P.)

**a) (3 P.)**

| Verfahren | Wer erzeugt den Wert? | Was braucht die Prüfung? |
|---|---|---|
| SHA-256-Hash | jeder, der die Nachricht hat | einen vertrauenswürdigen Referenzhash. Einen öffentlichen Hash kann jeder für geänderte Daten neu berechnen. |
| MAC | wer den geheimen Schlüssel kennt | denselben geheimen Schlüssel |
| Digitale Signatur | nur der Inhaber des privaten Schlüssels | den authentischen öffentlichen Schlüssel |

**Nichtabstreitbarkeit** liefert nur die Signatur. Beim MAC hätte auch der Prüfer den Tag erzeugen können.

**b) (3 P.)**
- SHA-256 arbeitet blockweise (Merkle-Damgård) und reicht einen Zustand von Block zu Block weiter. Bei SHA-256(K ‖ M) ist der Tag **identisch mit dem Endzustand nach dem letzten Block** (1 P.).
- **Angriff:** Der Angreifer kennt M und den Tag, aber nicht K. Er braucht nur die Länge von K, um das alte Padding zu berechnen. Er setzt die Hashberechnung beim Tag fort und hängt eigene Daten an. Ergebnis: ein gültiger Tag für M ‖ altes Padding ‖ Zusatz, z. B. „Bestellung=42…&menge=100“ (1 P.).
- **HMAC:** Der sichtbare Tag stammt aus dem **äußeren** Hash über (K₀ ⊕ opad) ‖ D. Der innere Zustand D über die Nachricht bleibt intern. Wer beim Tag weiterrechnet, setzt nur den äußeren Hash fort. Für eine längere Nachricht müsste sich zuerst D ändern, und dafür braucht man den Schlüssel (1 P.).

Die HMAC-Formel steht in der Formelsammlung: HMAC_K(M) = H((K₀ ⊕ opad) ‖ H((K₀ ⊕ ipad) ‖ M)). Erwartet wird, dass man an ihr zeigt, warum der Tag aus dem äußeren Hash nicht weitergerechnet werden kann.

**c) (1 P.)**
- **AH:** Der ICV steht **im AH-Header**. Geschützt sind IP-Header (veränderliche Felder wie TTL werden zur Berechnung auf 0 gesetzt), AH-Header und Nutzdaten.
- **ESP:** Der ICV steht **am Ende, hinter dem ESP-Trailer**. Er schützt die Bytes von SPI bis Next Header, nicht den äußeren IP-Header. Bei HMAC-SHA-256-128 werden die ersten 16 Byte verwendet.
- **AH** schützt also den IP-Header mit. Zusatzwissen: NAT ändert die Adressen im Header und macht den AH-ICV ungültig. Deshalb nutzt man in der Praxis ESP, ggf. mit NAT-Traversal über UDP 4500.

### B6 – PKI und Kodierung (6 P.)

**a) (1 P.)** Die Root-CA ist im Root-Store von Betriebssystem bzw. Browser **ausdrücklich als Trust Anchor hinterlegt**, nach Audits und Aufnahmeprogrammen. Ihre Selbstsignatur allein begründet kein Vertrauen, denn eine Selbstsignatur kann jeder erstellen.

**b) (1 P.)** Nur wenn die Kette des gefälschten Zertifikats bei einem Trust Anchor endet, dem der Browser vertraut. Beispiele:
- Mallory hat eine eigene Root-CA in den Root-Store eingeschleust (Malware, Firmen-Proxy).
- Eine vertrauenswürdige CA wurde kompromittiert oder stellt fälschlich ein Zertifikat aus.

Zusätzlich müssen Name (SAN), Gültigkeit und Sperrstatus passen. Sonst scheitert die Prüfung.

**c) (2 P.)**
- `H` `i` `!` = 0x48 0x69 0x21 = 01001000 01101001 00100001.
- 6-Bit-Gruppen: 010010 | 000110 | 100100 | 100001 = 18 | 6 | 36 | 33 → **`SGkh`**. Kein Padding nötig, weil es genau 3 Byte sind (1 P.).
- 100 Byte: 4 × aufrunden(100/3) = 4 × 34 = **136 Zeichen**, also etwa ein Drittel mehr (0,5 P.).
- Base64 ist eine **Kodierung**, keine Verschlüsselung. Es gibt keinen Schlüssel, jeder kann sie umkehren (0,5 P.).

**d) (1 P.)** 200 = 0xC8 = 1100 1000. Das höchste Bit ist 1, und DER-INTEGER sind vorzeichenbehaftet (Zweierkomplement). Ohne Zusatzbyte wäre der Wert negativ. Deshalb wird **0x00 vorangestellt**: **`02 02 00 C8`** (Tag INTEGER, Länge 2, Wert).

**e) (1 P.)**
- **#10:** Certificate Signing Request (CSR). Der öffentliche Schlüssel und der gewünschte Name werden zur Zertifizierung eingereicht, mit dem privaten Schlüssel signiert.
- **#11:** Standard-API zu Kryptotokens bzw. HSM. Der private Schlüssel verlässt das Token nicht.
- **#12:** passwortgeschützter Container für privaten Schlüssel, Zertifikat und Kette, also eine transportierbare digitale Identität (.p12/.pfx).

---

## Teil C – Angriffe und Pentesting (23 P.)

### C1 – Rahmen (3 P.)

**a) (1 P.)**
- **Auftrag:** Leistungen, Vergütung, Gewährleistung, Haftungsbegrenzung bei Ausfällen.
- **Letter of Authorization:** schriftliche Zustimmung des Berechtigten. Das ist das **wichtigste Dokument**, denn ohne Zustimmung kann der Pentest unter §§ 202a ff. und 303b StGB fallen (Details in D1).
- **Scope und Rules of Engagement:** welche Systeme, wann, mit welchen Techniken, was tabu ist (z. B. DoS, Social Engineering), Notfallkontakte.

**b) (2 P.)**
- **Phasen (1 P.):** Vorbereitung bzw. Auftrag → Reconnaissance → Scanning & Enumeration (die zeitaufwendigste Phase, wird nach jedem neuen Zugriff wiederholt) → Gaining Access → Privilege Escalation bzw. Post-Exploitation und laterale Bewegung → Reporting mit Empfehlungen.
- **Passiv vs. aktiv (1 P.):**
  - **Passiv:** nur öffentliche Quellen (OSINT, DNS-Dumpster, soziale Netze, Google Dorks). Ohne Kontakt zum Ziel, nicht erkennbar.
  - **Aktiv:** direkte Abfragen am Ziel (Portscan mit nmap, whatweb). Genauer, aber erkennbar, und es braucht eine Autorisierung.

### C2 – Web-Schwachstellen (9 P.)

**a) (3 P.)**
- **Schwachstelle:** Die POST-Parameter werden ungeprüft per String-Verkettung in die SQL-Abfrage eingesetzt. Sonderzeichen wie `'` und `--` verändern die **Struktur** der Query, Daten werden zu Code (1 P.).
- **Entstehende Query (1 P.):**
  `SELECT * FROM users WHERE user_name='test' OR 1=1 -- ' AND password='…'`
- **Folge (1 P.):** `--` kommentiert die Passwortprüfung aus. `OR 1=1` ist immer wahr, die Abfrage liefert alle Benutzer. Der Login gelingt ohne Passwort, meist als erster Benutzer, oft der Admin. Möglich sind auch Datenabfluss (UNION), Boolean- bzw. Time-based Blind SQLi und Automatisierung per sqlmap.

**b) (2 P.)**
- **Richtige Behebung (1 P.):** **Prepared Statements bzw. parametrisierte Abfragen**, z. B. `mysqli_prepare` mit `bind_param`, PDO oder ORM. Die Daten werden getrennt vom SQL-Code übertragen und nie als SQL interpretiert. Ergänzend: Datenbankkonto nach Least Privilege, keine Fehlermeldungen mit Query-Details ausgeben (Inband-SQLi). Escaping bzw. Blacklists allein genügen nicht.
- **Eine weitere Schwäche (1 P.), z. B.:**
  - Das Passwort wird im **Klartext** gespeichert und verglichen. Richtig wären ein langsamer, gesalzener Hash (Argon2, bcrypt, PBKDF2) und der Vergleich in der Anwendung.
  - Kein Schutz gegen **Brute Force bzw. Password Spraying** (Rate Limit, Sperre, MFA).
  - Fehlende Eingabevalidierung, kein TLS-Hinweis bzw. keine CSRF-Absicherung.

**c) (4 P.)**

| Schwachstelle | Erklärung und Beispiel | Gegenmaßnahme |
|---|---|---|
| **Stored XSS (1,5 P.)** | Eingaben werden gespeichert und ungefiltert an andere Nutzer ausgeliefert, z. B. ein Gästebucheintrag `<script>…</script>`. Der Code läuft im Browser der Opfer, etwa um Sessions zu stehlen oder Aktionen auszuführen. | kontextabhängiges Output-Encoding bzw. Escaping, Content Security Policy, HttpOnly-Cookies, Template-Engines mit Auto-Escaping |
| **IDOR (1,5 P.)** | `rechnung?id=123`: Die Anwendung prüft nicht, ob der angemeldete Nutzer auf Objekt 123 zugreifen darf. Wer die ID auf 124 ändert, sieht fremde Daten. | Autorisierungsprüfung serverseitig bei **jedem** Objektzugriff (Eigentümer bzw. Rolle). Nicht ratbare IDs (UUID) nur ergänzend. |
| **Command Injection (1 P.)** | Eingaben landen in einem Systembefehl, z. B. eine Ping-Funktion mit `8.8.8.8; cat /etc/passwd`. | Keine Shell aufrufen, sondern APIs mit Argumentliste. Allowlist-Validierung, Least Privilege für den Dienst. |

### C3 – Systemnahe Angriffe (7 P.)

**a) (2 P.)**
- **Bind Shell:** Das Opfer öffnet einen lauschenden Port, und der Angreifer verbindet sich dorthin.
- **Reverse Shell:** Das Opfer baut **ausgehend** eine Verbindung zum Listener des Angreifers auf und übergibt die Shell (1 P.).
- Die Reverse Shell klappt öfter, weil Firewalls und NAT eingehende Verbindungen blockieren, ausgehende aber meist erlauben.
- **Verteidigung:** **Egress-Filterung**, d. h. ausgehende Verbindungen nur über Proxy bzw. Allowlist. Dazu Monitoring auf ungewöhnliche ausgehende Verbindungen (1 P.).

**b) (2 P.)**
- Mit gesetztem SUID-Bit läuft eine Datei **mit den Rechten ihres Eigentümers**, nicht mit denen des Aufrufers. Gehört sie root, läuft sie als root (1 P.).
- Programme wie `find` (`-exec`) oder `vim` (`:!sh`) können beliebige Befehle bzw. eine Shell starten. Als SUID-root erhält ein normaler Nutzer so eine Root-Shell (GTFOBins) (1 P.).
- Gegenmaßnahme: SUID-Dateien regelmäßig auditieren (`find / -perm -4000`), unnötige SUID-Bits entfernen.

**c) (1 P.)**
- **Strategien, zwei davon (0,5 P.):**
  - Wörterbuchangriff (z. B. rockyou.txt)
  - Brute Force über alle Kombinationen
  - Regeln bzw. Masken, die Wörter abwandeln (Passwort → P@ssw0rt!)
  - Rainbow Tables bei ungesalzenen Hashes
  - GPUs (hashcat) beschleunigen das um Größenordnungen.
- **Was erschwert, zwei davon (0,5 P.):**
  - **Salt** pro Passwort: keine Rainbow Tables, jeder Hash muss einzeln angegriffen werden.
  - **Langsame bzw. speicherintensive Verfahren** (bcrypt, scrypt, Argon2, PBKDF2 mit vielen Iterationen) statt MD5, SHA-1 oder NTLM.
  - Lange Passwörter bzw. Passphrasen.

**d) (2 P.)**
- Bei NTLM beweist der Client seine Identität per Challenge-Response. Die Antwort wird **mit dem NTLM-Hash** berechnet, nicht mit dem Klartextpasswort. Der Hash ist also passwortäquivalent: Wer ihn hat, kann sich direkt anmelden (1 P.).
- **Voraussetzungen:** SMB (445) erreichbar, Freigabe ADMIN$, lokale Adminrechte des Kontos auf dem Ziel.
- **Gegenmaßnahmen:** NTLM deaktivieren bzw. einschränken, LAPS (eindeutige lokale Admin-Passwörter), Credential Guard, Tiering-Modell für Admins (1 P.).

### C4 – Active Directory (2 P.)

- **AS-REP Roasting (1 P.):**
  - Ist bei einem Konto die **Kerberos-Pre-Authentication deaktiviert**, liefert das KDC auf eine AS-REQ ohne Passwortnachweis eine AS-REP. Ein Teil davon ist mit dem Passwort-Hash des Nutzers verschlüsselt.
  - Der Angreifer knackt ihn **offline** (hashcat-Modus 18200).
  - Gegenmaßnahme: Pre-Auth für alle Konten erzwingen, starke Passwörter, Monitoring.
- **Golden Ticket (1 P.):**
  - Mit dem Hash des **krbtgt-Kontos** (z. B. aus ntds.dit bzw. per DCSync) signiert bzw. verschlüsselt der Angreifer eigene TGTs mit beliebigen Gruppenrechten. Damit hat er Zugriff auf alle Domänenressourcen, lange und unauffällig.
  - Gegenmaßnahme: Domain Controller schützen (Tier 0), Domänenadmins minimieren, **krbtgt-Passwort zweimal zurücksetzen** nach einer Kompromittierung, Erkennung auffälliger Ticket-Lebensdauern.

### C5 – CVSS (2 P.)

**a) (1 P.)**
- Der Base-Score bewertet die **technische Schwere** einer Schwachstelle unabhängig von Zeit und Umgebung.
- **Metriken (0,5 P.):**
  - Attack Vector (Network, Adjacent, Local, Physical)
  - Attack Complexity
  - Privileges Required
  - User Interaction
  - Scope
  - Auswirkungen auf Confidentiality, Integrity, Availability
- **Skala (0,5 P.):** None 0,0 · Low 0,1–3,9 · Medium 4,0–6,9 · High 7,0–8,9 · Critical 9,0–10,0.

**b) (1 P.)** Der Base-Score kennt die eigene Umgebung nicht: ob das System aus dem Internet erreichbar ist, wie kritisch die Daten sind, welche Kompensationen es gibt. Er weiß auch nicht, ob ein Exploit öffentlich ist oder aktiv ausgenutzt wird (Temporal/Threat-Metriken, CISA-KEV, EPSS). Die Priorisierung braucht Risiko = Wahrscheinlichkeit × Auswirkung im eigenen Kontext.

---

## Teil D – Recht und Compliance (18 P.)

> **Hinweis zum Stand:** Der Erwartungshorizont folgt den Folien. Gesetze werden laufend geändert. § 205 StGB wurde z. B. mehrfach neu gefasst, zuletzt 2026. Vor der Klausur lohnt ein Blick in den aktuellen Text auf gesetze-im-internet.de. In der Klausur die Folienversion nennen. Wer eine Abweichung kennt, kann sie als Zusatz ergänzen.

### D1 – Computerstrafrecht (8 P.)

**a) (2 P.)**
- **Antragsdelikt:** Die Tat wird nur auf **Antrag** (Anzeige), i. d. R. des Verletzten, verfolgt (§ 77 StGB). **Offizialdelikt:** Die Staatsanwaltschaft verfolgt die Tat **von Amts wegen** (1 P.).
- **Zuordnung laut Folie (0,5 P.):**
  - Antragsdelikte: §§ 202a, 202b (Antrag nach § 205) sowie §§ 303a, 303b Abs. 1 bis 3 (Antrag nach § 303c).
  - Offizialdelikt: **§ 202c**, weil er in der Aufzählung des § 205 fehlt.
- **Ausnahme (0,5 P.):** Die Strafverfolgungsbehörde hält wegen des **besonderen öffentlichen Interesses** ein Einschreiten von Amts wegen für geboten. Man spricht deshalb von **relativen** Antragsdelikten.

**b) (4 P., je Fall etwa 0,67 P.)**

| Fall | Tatbestand | Entscheidendes Merkmal |
|---|---|---|
| 1. Router-Standardpasswort, NAS gelesen | **§ 202a** Ausspähen von Daten | Die Daten sind nicht für ihn bestimmt und **gegen unberechtigten Zugang besonders gesichert**. Auch ein (schwaches) Standardpasswort ist eine Zugangssicherung. Er verschafft sich **unbefugt Zugang unter Überwindung der Zugangssicherung**. |
| 2. WLAN-Sniffer im Café | **§ 202b** Abfangen von Daten | Daten aus einer **nichtöffentlichen Datenübermittlung** werden **mit technischen Mitteln** abgefangen. Eine Zugangssicherung muss **nicht** überwunden werden, das ist der Unterschied zu § 202a. |
| 3. Phishing-Kit und Passwortlisten verkaufen | **§ 202c** Vorbereiten | Er **verkauft bzw. macht zugänglich**: Passwörter bzw. Sicherungscodes (Abs. 1 Nr. 1) und Computerprogramme, **deren Zweck** die Begehung einer Tat nach §§ 202a/b ist (Nr. 2). Es ist ein Offizialdelikt. Zusatz: Der Handel mit erbeuteten Daten kann auch § 202d (Datenhehlerei) erfüllen. |
| 4. Ransomware im Krankenhaus | **§ 303a** und **§ 303b** Abs. 1 Nr. 1, Abs. 2, **Abs. 4 Nr. 3** | Daten werden durch die Verschlüsselung **unterdrückt bzw. unbrauchbar gemacht** (§ 303a). Dadurch wird eine Datenverarbeitung von wesentlicher Bedeutung **erheblich gestört**. Es ist ein fremder Betrieb (Abs. 2). Ein **besonders schwerer Fall** liegt nahe, weil die Versorgung der Bevölkerung mit **lebenswichtigen Dienstleistungen** beeinträchtigt ist. Zusatz: Erpressung (§ 253) wegen der Lösegeldforderung. |
| 5. DDoS auf Online-Shop | **§ 303b Abs. 1 Nr. 2, Abs. 2** | **Daten werden in der Absicht eingegeben bzw. übermittelt, einem anderen Nachteil zuzufügen** (massenhafte Anfragen). Die Datenverarbeitung ist **erheblich gestört** (zwei Tage), es geht um ein fremdes Unternehmen, also Abs. 2. Ab großem Vermögensverlust oder gewerbs- bzw. bandenmäßigem Handeln wäre es Abs. 4. |
| 6. Admin mit nmap/Metasploit im Auftrag | grundsätzlich **nicht strafbar** | § 202c erfasst nur Programme, **deren Zweck** die Begehung einer Straftat ist, und nur mit Vorbereitungsabsicht. Laut **Rechtsausschuss des Bundestags** fällt der **gutwillige** Umgang von IT-Sicherheitsexperten nicht unter § 202c (Dual-Use-Tools). Das BVerfG hat Verfassungsbeschwerden 2009 nicht angenommen. Es bleibt **Rechtsunsicherheit**, deshalb gilt die **EICAR-Empfehlung: Sorgfalt, Dokumentation, Einwilligung** (Letter of Authorization). Der Pentest selbst ist mit Einwilligung nicht „unbefugt“. |

**c) (2 P.)**

| Norm | Strafrahmen laut Folie | Versuch strafbar? |
|---|---|---|
| § 202a | Freiheitsstrafe bis **3 Jahre** oder Geldstrafe | nein |
| § 303a | bis **2 Jahre** oder Geldstrafe | **ja** (Abs. 2) |
| § 303b Abs. 1 | bis **3 Jahre** oder Geldstrafe | **ja** (Abs. 3) |
| § 303b Abs. 2 (fremder Betrieb, Unternehmen, Behörde) | bis **5 Jahre** oder Geldstrafe | ja |
| § 303b Abs. 4 (besonders schwerer Fall) | **6 Monate bis 10 Jahre** | ja |

Gründe für einen besonders schweren Fall nach Abs. 4:
1. Vermögensverlust großen Ausmaßes
2. gewerbsmäßig oder als Mitglied einer Bande
3. Beeinträchtigung der Versorgung der Bevölkerung mit lebenswichtigen Gütern oder Dienstleistungen bzw. der Sicherheit der Bundesrepublik

Zusatzwissen von den Folien:
- § 202c sieht laut Folie bis 1 Jahr oder Geldstrafe vor, mit Verweis auf § 149 Abs. 2 und 3 (tätige Reue). Das ist die Fassung von 2007.
- Für die Vorbereitung von §§ 303a und 303b gilt § 202c entsprechend (§ 303a Abs. 3, § 303b Abs. 5).
- Der Datenbegriff des § 202a Abs. 2 umfasst nur Daten, die elektronisch, magnetisch oder sonst nicht unmittelbar wahrnehmbar gespeichert oder übermittelt werden.

### D2 – Datenschutz (6 P.)

**a) (2 P.)**
- **Informationelle Selbstbestimmung (1 P.):**
  - Das (implizite) Grundrecht, selbst über Preisgabe und Verwendung der eigenen personenbezogenen Daten zu bestimmen.
  - Es stammt aus dem **Volkszählungsurteil des BVerfG von 1983** und ist eine Ausprägung des allgemeinen Persönlichkeitsrechts (**Art. 2 Abs. 1 i. V. m. Art. 1 Abs. 1 GG**). Der Begriff geht auf das Gutachten von Steinmüller/Lutterbeck (1971) zurück.
  - **Kernidee:** Wer nicht weiß, was über ihn erfasst wird, passt aus Vorsicht sein Verhalten an. Die Handlungsfreiheit wird eingeschränkt.
  - **Personenbezug:** Er liegt vor, wenn auf eine Einzelperson rückgeschlossen werden kann (Name, Matrikelnummer, E-Mail, Kontonummer, ggf. IP-Adresse).
- **Art. 5 DSGVO, vier Grundsätze (1 P.):**
  - Rechtmäßigkeit, Treu und Glauben, Transparenz (1a)
  - Zweckbindung (1b)
  - Datenminimierung (1c)
  - Richtigkeit (1d)
  - Speicherbegrenzung (1e)
  - Integrität und Vertraulichkeit bzw. Sicherheit (1f)
  - Rechenschaftspflicht (Abs. 2)
  - Dazu das Grundprinzip „Verbot mit Erlaubnisvorbehalt“: Die Verarbeitung ist nur mit gesetzlicher Erlaubnis oder Einwilligung (informed consent) zulässig.

**b) (2 P.)**
- **Art. 33 (1 P.):** Meldung an die **Aufsichtsbehörde**, **unverzüglich und möglichst innerhalb von 72 Stunden** nach Bekanntwerden. Inhalte:
  - Art der Verletzung (Kategorien und ungefähre Zahl der Betroffenen und Datensätze)
  - Name und Kontaktdaten des Datenschutzbeauftragten
  - wahrscheinliche Folgen
  - ergriffene bzw. vorgeschlagene Maßnahmen
- **Art. 34 (1 P.):** **Benachrichtigung der betroffenen Personen**, wenn voraussichtlich ein **hohes Risiko** für sie besteht. Sie erfolgt unverzüglich, in klarer und einfacher Sprache, mit den Angaben nach Art. 33 Abs. 3 b bis d. Bei kopierten Kundendaten (Adressen, ggf. Zahlungsdaten, Passwörter) ist das regelmäßig der Fall, z. B. wegen Phishing-Gefahr.

**c) (2 P.)**
- **Art. 32, drei davon (1 P.):** Geeignete technische und organisatorische Maßnahmen unter **Berücksichtigung des Stands der Technik** und einer Risikoabschätzung mit angemessenem Schutzniveau. Dazu gehören:
  - **Pseudonymisierung und Verschlüsselung**
  - Vertraulichkeit, Integrität, Verfügbarkeit und **Belastbarkeit** der Systeme
  - rasche **Wiederherstellung** nach einem Zwischenfall
  - **regelmäßige Überprüfung** der Wirksamkeit der Maßnahmen
- **Art. 25 (0,5 P.):** **Datenschutzfreundliche Voreinstellungen** (Privacy by Default). Standardmäßig werden nur die für den Zweck nötigen Daten verarbeitet. Dazu kommt Datenschutz durch Technikgestaltung (Privacy by Design).
- **Art. 15 i. V. m. Art. 12 (0,5 P.):** Auskunft **unverzüglich, in jedem Fall innerhalb eines Monats**. Inhalt: ob und welche Daten verarbeitet werden, Zweck, Empfänger, Speicherdauer, Rechte auf Berichtigung und Löschung, Beschwerderecht bei der Aufsichtsbehörde.
- Zusatz: Verzeichnis der Verarbeitungstätigkeiten (Art. 30), Datenschutz-Zertifizierung (Art. 42), Recht auf Löschung und Datenübertragbarkeit.

### D3 – IT-Sicherheitsgesetz, Haftung, Regulierung (4 P.)

**a) (1 P.)**
- **Stufen:**
  - **Allgemein anerkannte Regeln der Technik:** in der Praxis breit bewährt, niedriger Innovationsgrad. Das ist die Basis.
  - **Stand der Technik:** am Markt verfügbare Bestleistung, angemessen für die aktuelle Digitalisierung. Das ist das **Zielniveau**, und es wird von **IT-Sicherheitsgesetz und Art. 32 DSGVO** gefordert.
  - **Stand der Wissenschaft und Forschung:** technisch möglich, sehr innovativ, aber oft noch nicht marktreif.
- **Auswirkungen des IT-SiG, zwei davon** (laut Folie seit 07/2015, Bußgelder bis 100.000 €; das IT-SiG 2.0 von 2021 hat sie deutlich erhöht):
  - Webserver-Betreiber wie Online-Shops müssen Kundendaten „nach Stand der Technik“ schützen.
  - Provider müssen auf Botnet-Infektionen hinweisen.
  - Freiwillige Speicherung von Verkehrsdaten zur Störungsabwehr (3 Tage bis 6 Monate).
  - Betreiber **kritischer Infrastrukturen** (AKW-Betreiber, TK-Anbieter, ausgeweitet auf Banken, Krankenhäuser …) müssen **erhebliche IT-Sicherheitsvorfälle an das BSI melden**.
  - Die Rolle des BSI wird gestärkt (mehr Personal, Anordnungsbefugnis gegenüber Herstellern, z. B. für Patches).
  - Karenzzeit 2 Jahre, Evaluation nach 4 Jahren.

**b) (2 P.)**
- **Pflicht (0,5 P.):** Allgemeine Sorgfaltspflicht und Risikovorsorge nach **§§ 76, 91 Abs. 2, 93 Abs. 1 AktG**. § 91 Abs. 2 verlangt ein **Überwachungs- bzw. Risikofrüherkennungssystem** für bestandsgefährdende Entwicklungen, und dazu zählen auch unzureichend geschützte IT-Systeme. Die Maßnahmen sind zu dokumentieren, z. B. in einem Risikohandbuch. Für die GmbH gilt der vergleichbare Maßstab aus § 43 Abs. 1 GmbHG.
- **Haftung (0,5 P.):** **§ 93 Abs. 2 S. 1 AktG** bzw. **§ 43 Abs. 2 GmbHG**. Die Organmitglieder haften **gesamtschuldnerisch** für schuldhafte, schadensbegründende Verstöße gegen das IT-Sicherheitsrecht. Ein fehlender Notfallvorsorgeplan oder eine unzureichende Datensicherung sind genau die Beispiele der Folie. Also: **ja, Haftung wahrscheinlich.**
- **Beweislast (0,5 P.):** **Beweislastumkehr**: Der Vorstand muss beweisen, dass er sorgfältig gehandelt hat (sich exkulpieren). Das wird auch auf die GmbH angewendet.
  - **Achtung, die Folie nennt „§ 93 Abs. 1 S. 2 AktG“.** Im Gesetz steht die Beweislastregel in **§ 93 Abs. 2 S. 2 AktG**. Abs. 1 S. 2 ist die Business Judgment Rule.
  - **Neubürger-Urteil** des LG München I (2013): Ein Vorstand genügt seiner Legalitätspflicht nur mit einer auf Schadensprävention und Risikokontrolle angelegten **Compliance-Organisation**. Das gehört zur Gesamtverantwortung des Vorstands.
- **Entlastung (0,5 P.):**
  - **Delegation** an Ressorts bzw. einen CIO, mit eindeutiger, überschneidungsfreier horizontaler und vertikaler Aufgabenteilung.
  - Gewissenhafte **Dokumentations- und Überwachungspflichten**, um ein Organisationsverschulden zu vermeiden.
  - Die **Gesamtverantwortung** bleibt. Für ressortfremde Vorstandsmitglieder wird die Handlungspflicht zur **Überwachungspflicht**. Wer sie ordnungsgemäß erfüllt, haftet beschränkt.

**c) (1 P.)**
- **DORA (0,5 P.):**
  - EU-Verordnung (EU) 2022/2554, **unmittelbar geltend**, in Kraft seit 2023, verpflichtend ab 2025. Sie ist Pflicht, keine Best Practice.
  - Sie gilt für den **Finanzsektor** (Banken, Versicherungen, Wertpapierfirmen) und **kritische IKT-Drittdienstleister** (z. B. Cloud).
  - Anforderungen:
    - **IKT-Risikomanagement**
    - **Meldepflichten** bei Vorfällen
    - **Tests der digitalen Resilienz** (z. B. Pentests, Szenarien)
    - **Drittanbieter-Risiken** (Cloud, Outsourcing)
  - DORA ist lex specialis zu NIS-2. Das FinmadiG regelt die nationale Aufsicht (BaFin) und die Sanktionen.
- **Arbeitnehmerhaftung (0,5 P.):** Nein. Es gelten die Grundsätze des **innerbetrieblichen Schadensausgleichs**. Bei **leichter Fahrlässigkeit** haftet der Arbeitnehmer in der Regel gar nicht, der Regress entfällt. Bei mittlerer Fahrlässigkeit wird der Schaden geteilt, bei grober Fahrlässigkeit oder Vorsatz haftet er weitgehend. Begründung: Das Schadensrisiko gehört zum Betriebsrisiko des Unternehmens. CIOs und Datenschutzbeauftragte sind meist „normale Arbeitnehmer“.


## Teil E – Fallstudie Energiesektor (15 P.)

### a) Schwachstellen (4 × 1 P., vier aus der Tabelle)

| Schwachstelle | Schutzziel | Gegenmaßnahme |
|---|---|---|
| VPN aus dem Internet ohne MFA | Vertraulichkeit, Integrität (unbefugter Zugang) | MFA (FIDO2/Zertifikat), Zugang nur aus bekannten Netzen, Jump Host |
| Gleiche Zugangsdaten an vielen Standorten | Authentizität, Vertraulichkeit | individuelle Passwörter je Gerät und Standort, Passwort-Tresor, PAM |
| Ungepatchte FortiGates mit RCE-Lücken | Integrität, Verfügbarkeit | Schwachstellen- und Patch-Management nach Stand der Technik, Herstellermeldungen (PSIRT) abonnieren |
| Standard-Zugangsdaten auf RTU, Relais und HMI („Default“, FTP-Konto, lokales Admin-Passwort) | Authentizität, Integrität | Standardkonten deaktivieren bzw. ändern, Inbetriebnahme nach Herstellerempfehlung (Härtungs-Checkliste) |
| Firmware-Signaturprüfung nicht aktiviert | Integrität (Authentizität der Firmware) | Secure Update aktivieren, auf gefixte Version aktualisieren |
| Unnötige Dienste aktiv (FTP, Webinterface, RDP, SMB) | Verfügbarkeit, Integrität | Minimalprinzip bzw. Härtung, Dienste abschalten |
| Flache Admin-Rechte auf der Firewall trotz VLANs | Vertraulichkeit, Integrität | Segmentierung mit getrennter Verwaltung, Admin-Zugang nur out-of-band |
| Keine bzw. späte Erkennung trotz monatelanger Vorzeichen | alle | Monitoring, SIEM, Log-Weiterleitung außerhalb der Geräte |

### b) Strategien (4 P.)

| Strategie | Maßnahmen im Fall |
|---|---|
| **Vermeiden** (0,75 P.) | Unnötige Dienste (FTP, Webinterface aus dem GCP-Netz, RDP) abschalten. VPN nicht öffentlich exponieren. Datensparsamkeit bei Konfigurationsdaten. |
| **Entgegenwirken** (0,75 P.) | MFA, individuelle Passwörter, Patchen, Firmware-Signaturprüfung, Härtung, Segmentierung, EDR mit Blockierfunktion |
| **Erkennen** (0,75 P.) | Zentrales Logging außerhalb der Geräte (die Logs gingen durch den Reset verloren), Alarm bei neuen Firewall-Regeln, Logins mit Standardkonten, SMB-Freigaben, GPO-Änderungen, Scans (am 25.12. sichtbar). IDS für OT-Protokolle. |
| **Reagieren** (0,75 P.) | Notfallplan für den Ersatz von RTUs bzw. Relais (Ersatzgeräte, Firmware-Images), Offline-Backups der Konfigurationen, Incident Response, Meldewege (CERT, Behörden), Forensik |

**Industriebetrieb (1 P.):** Dort hat **Entgegenwirken bzw. Erkennen durch EDR** im letzten Moment den Wiper blockiert. Früher hätte **Erkennen** greifen müssen: Die verdächtigen Aktivitäten waren monatelang sichtbar. Ein SOC bzw. eine Auswertung hätte den Angreifer vor der Sabotage aus dem Netz werfen können.

### c) Firmware-Signatur (3 P.)

- **Hersteller (0,75 P.):** Der Hersteller bildet einen **Hash** über das Firmware-Image und signiert ihn mit seinem **privaten Schlüssel**, z. B. als CMS/PKCS#7-Paket oder per ECDSA.
- **Gerät (1 P.):** Das Gerät hat den **öffentlichen Schlüssel** bzw. das Herstellerzertifikat als **Vertrauensanker** fest gespeichert. Beim Update berechnet es den Hash neu und prüft die Signatur. Die manipulierte Firmware (240 Byte 0xFF am Einsprungpunkt) hätte einen anderen Hash, ohne gültige Signatur. Das Update würde abgelehnt, das Gerät liefe mit der alten Firmware weiter.
- **Bedingung (0,25 P.):** Der private Herstellerschlüssel muss geheim bleiben, z. B. im HSM über PKCS#11. Der Vertrauensanker darf nicht durch den Admin änderbar sein.
- **Grenzen im Fall (1 P.):**
  - Die Funktion war **nicht aktiviert**. Ohne Aktivierung schützt sie nicht, deshalb sollte sie per Default an sein (Security by Default).
  - Eine bekannte **Schwachstelle (CVE)** erlaubte die Umgehung. Erst eine neuere Version behob sie, also ist zusätzlich Patchen nötig.
  - Eine Signatur schützt nur vor fremder Firmware, nicht vor dem Löschen von Dateien oder vor Logins mit Standardpasswort.

### d) Forensik (2 P.)

- **Folgen des Resets (1 P.):**
  - Der Werksreset hat **Konfiguration und Logs vernichtet**. Erstzugang, Zeitlinie und betroffene Konten lassen sich kaum noch rekonstruieren. Der Bericht konnte deshalb keine vollständigen Logs auswerten.
  - Gleichzeitig ist die Anlage schwer wiederherzustellen. Der Reset hat also doppelt destruktiv gewirkt.
  - **Lehre:** Logs und Konfigurations-Backups zentral und unveränderlich außerhalb des Geräts halten, z. B. per Syslog an ein SIEM.
- **Ein forensischer Grundsatz (0,5 P.), z. B.:**
  - **Erst sichern, dann aufräumen:** Beweise vor jeder Bereinigung bzw. Neuinstallation sichern.
  - Flüchtige Daten zuerst (RAM, Netzverbindungen, Prozesse; Order of Volatility).
  - Mit **Abbildern** arbeiten, nicht am Original. Write-Blocker verwenden.
  - **Integrität per Hash** dokumentieren (vor und nach der Sicherung).
  - Lückenlose Dokumentation (Chain of Custody), Vier-Augen-Prinzip.
- **Werkzeug (0,5 P.):**
  - Kommerziell bzw. proprietär: Exterro **FTK Imager**.
  - Open Source: **Guymager** (grafisch) oder **dc3dd** (Kommandozeile), jeweils mit Hashprüfung.
  - Für die Analyse: Autopsy/The Sleuth Kit, für die Endpunkt-Erstbewertung Velociraptor.

### e) Rechtliche Einordnung (2 P.)

- **Straftatbestände (1 P.):**
  - **§ 202a:** Zugang über das VPN mit fremden Zugangsdaten bzw. Standardpasswörtern, also unter Überwindung der Zugangssicherung.
  - **§ 303a:** Löschen von Systemdateien, Einspielen manipulierter Firmware, Werksreset der FortiGates.
  - **§ 303b Abs. 1 Nr. 1 und Nr. 3:** Die RTUs werden durch die Neustartschleife **unbrauchbar gemacht** (Datenverarbeitungsanlage). Dazu kommt **Abs. 2**, weil es um einen fremden Betrieb geht.
  - Zusatz: § 316b StGB (Störung öffentlicher Betriebe) und § 202c für die Vorbereitung.
- **Besonders schwerer Fall, § 303b Abs. 4 (0,5 P.):**
  - **Nr. 3:** Die **Versorgung der Bevölkerung mit lebenswichtigen Gütern bzw. Dienstleistungen** ist beeinträchtigt: Wärme für fast eine halbe Million Kunden, im Winter.
  - Ggf. **Nr. 2:** koordiniertes, arbeitsteiliges Vorgehen einer Gruppe (Bande).
  - Strafrahmen: 6 Monate bis 10 Jahre.
  - Wegen des besonderen öffentlichen Interesses wird ohne Strafantrag ermittelt.
- **Meldepflicht (0,5 P.):**
  - Als Betreiber einer **kritischen Infrastruktur** (Energie) muss das Unternehmen den **erheblichen IT-Sicherheitsvorfall unverzüglich an das BSI melden** (IT-Sicherheitsgesetz/BSIG; nach NIS-2 gestuft: Frühwarnung binnen 24 h, Meldung binnen 72 h, Abschlussbericht nach einem Monat).
  - Sind personenbezogene Kundendaten betroffen, gilt zusätzlich **Art. 33 DSGVO** mit 72 Stunden.
  - Strafanzeige und Beweissicherung, ggf. über die Zentrale Ansprechstelle Cybercrime (ZAC) des LKA.
