# Zusammenfassung IT-Sicherheit

**Modul:** IT-Sicherheit (Stephan Krämer: Security-Präsentationen inkl. Recht; Karnas: Teil 1, Kryptografie, PKI, Post-Quanten; Jonathan Hanschmann: Pentesting)
**Grundlage:** Folien `00_RHK_IT-Sicherheit_Teil_1`, `01_Security_Präsentationen` (Kapitel 1–6), `02_Breaking_Bad_RSA_ECC_AES`, `04_IT_Sicherheit_Kryptografie_mit_Uebung_und_Musterloesung`, `07_Vorlesung_MAC_und_HMAC` (IPsec-Teil), `08_Pentesting`, `10_Kapitel_8_Post_Quanten_Algorithmen` sowie die offizielle [Klausurvorbereitung v02](IT-Sicherheit_Klausurvorbereitung_v02.pdf) der drei Dozenten.
**Prüfung (Stand: Klausurvorbereitung v02 und Antworten der Dozenten auf Rückfragen aus dem Kurs):** Gefragt ist **Verständnis**: Begriffe in eigenen Worten erklären, Zusammenhänge erkennen, auf Beispiele anwenden. **Sicher rechnen können musst du den euklidischen Algorithmus** (ggT mit vollständigem Rechenweg). Daneben **können kleinere Rechenaufgaben** kommen, die sich an behandelten Beispielen orientieren ([8.5](#85-kleine-rechenaufgaben-nach-vorlesungsbeispielen)). Paragraphennummern muss man **nicht** auswendig können, wohl aber **Inhalt und Bedeutung** der Regelungen. Zu Post-Quanten-Algorithmen gibt es laut Folie keine Rechenaufgaben.

> **So nutzt du dieses Dokument:** Es ist auf die **offizielle Themenliste gekürzt**. Der [Klausur-Fahrplan](#0-klausur-fahrplan) ordnet jedes Thema einem Abschnitt zu. Die Nummern 15, 16 und 19 fehlen, weil dieser Stoff gestrichen ist. Zum Üben: [`Probeklausur_Security.md`](Probeklausur_Security.md) mit [Musterlösung](Probeklausur_Security_Loesung.md) und die [IPsec-Übungen](Uebungen_IPsec.md).
>
> Inhalte, die nicht auf den Folien stehen, sind mit *(ergänzt)* bzw. *(Allgemeinwissen)* markiert. Viele Krämer-Folien bestehen nur aus Überschrift und Bild. Dort ist der Inhalt aus den Bildfolien bzw. aus Allgemeinwissen rekonstruiert. **Folienfehler** sind ausdrücklich gekennzeichnet.

**Gewichtung in der Probeklausur (eigene Annahme, keine Vorgabe der Dozenten):** Grundlagen/Organisation/Standards 28 · Angriffe/Social Engineering 20 · Recht 16 · Kryptografie inkl. Euklid, IPsec und Post-Quanten 33 · Pentesting 23 Punkte.

---

## Inhalt

- 0 · [Klausur-Fahrplan](#0-klausur-fahrplan)

**Teil A: Grundlagen**

- 1 · [Roter Faden und Schutzziele](#1-roter-faden-und-schutzziele)
- 2 · [Angriffsvektoren](#2-angriffsvektoren)
- 3 · [Risiko: Begriffe und Behandlung](#3-risiko-begriffe-und-behandlung)
- 4 · [Die vier Sicherheitsstrategien](#4-die-vier-sicherheitsstrategien)
- 5 · [Stand der Technik, Organisation, Standards](#5-stand-der-technik-organisation-standards)
- 6 · [Angreifer und Tätertypen](#6-angreifer-und-tätertypen)

**Teil B: Kryptografie**

- 7 · [Begriffe, Klassiker, Steganografie](#7-begriffe-klassiker-steganografie)
- 8 · [Mathematische Grundlagen: Restklassen, Körper, Euklid](#8-mathematische-grundlagen-restklassen-körper-euklid)
- 9 · [Symmetrisch: AES, Betriebsmodi, OTP](#9-symmetrisch-aes-betriebsmodi-otp)
- 10 · [Asymmetrisch: RSA, Diffie-Hellman, ElGamal, ECC](#10-asymmetrisch-rsa-diffie-hellman-elgamal-ecc)
- 11 · [Hybride Verschlüsselung](#11-hybride-verschlüsselung)
- 12 · [Hash, MAC und Signatur](#12-hash-mac-und-signatur)
- 13 · [IPsec](#13-ipsec)
- 14 · [PKI und Zertifikate](#14-pki-und-zertifikate)
- 16a · [Post-Quanten-Kryptografie](#16a-post-quanten-kryptografie-kapitel-8)

**Teil C: Angriffe und Pentest**

- 17 · [Angriffsarten im Überblick](#17-angriffsarten-im-überblick)
- 18 · [Pentesting](#18-pentesting)

**Teil D: Recht und Compliance**

- 20 · [Strafrecht: §§ 202a–202d, 303a–303c StGB](#20-strafrecht--202a202d-303a303c-stgb)
- 21 · [Informationelle Selbstbestimmung und DSGVO](#21-informationelle-selbstbestimmung-und-dsgvo)
- 22 · [IT-Sicherheitsgesetz und KRITIS](#22-it-sicherheitsgesetz-und-kritis)
- 23 · [Sorgfaltspflichten und Haftung (AktG, GmbHG, Arbeitnehmer)](#23-sorgfaltspflichten-und-haftung-aktg-gmbhg-arbeitnehmer)
- 24 · [DORA und weitere Regelwerke](#24-dora-und-weitere-regelwerke)
- 25 · [Paragraphen-Spickzettel](#25-paragraphen-spickzettel)

**Anhang**

- 26 · [Glossar](#26-glossar)
- 27 · [Kontrollfragen zum Selbsttest](#27-kontrollfragen-zum-selbsttest)

---

## 0. Klausur-Fahrplan

Grundlage ist die [offizielle Themenliste](IT-Sicherheit_Klausurvorbereitung_v02.pdf). Sie ist laut Dozenten eine Orientierung, **keine Zusage**, was drankommt.

**Was die Dozenten auf Rückfragen klargestellt haben (sinngemäß):**

| Thema | Was verlangt ist | Was nicht verlangt ist |
|---|---|---|
| **DoS-Varianten, Mobile Code, ATT&CK, Klartextpasswort im Speicher** | Bedrohung, Angriffsprinzip, typische Schutzmaßnahmen einordnen | Detailwissen zu Werkzeugen, alten Implementierungen oder technischen Einzelheiten, die nicht in den Unterlagen stehen |
| **Post-Quanten** | warum Quantencomputer Public-Key-Verfahren gefährden, Ziel der neuen Verfahren, Funktion von ML-KEM und ML-DSA, Herausforderungen der Migration | Herleitungen, interne Rechenschritte |
| **IPsec** | kommt im Januar dran und kann geprüft werden: Zweck, Schutzziele, Betriebsarten, grobe Einordnung der Protokolle, evtl. Berechnungen | – |
| **Euklid** | sicher selbst rechnen | – |
| **Andere Rechnungen** | „einfache Dinge“ rechnen können; eine genaue Liste gibt es ausdrücklich nicht | – |
| **Angriffsbeispiele** (Mobile Code, Stuxnet und andere) | verstehen, wo Lücken entstehen und warum ([2.1](#21-historische-angriffe-als-beispiele-krämer-folien-952)) | jede einzelne Lücke kennen |
| **AES und andere Kryptoverfahren** | mathematische Grundlagen verstehen, ihre Funktion und das Schutzziel erklären, behandelte vereinfachte Beispiele nachrechnen | vollständige Verschlüsselung von Hand, Rechnungen, die nie behandelt wurden |

Nicht jeder Begriff der Liste stand so auf einer gezeigten Folie. Zusätzliche Folien in den Unterlagen dienen der Vertiefung.

> **Noch nicht endgültig:** Vor der letzten Vorlesung im Januar legen sich die Dozenten nicht fest, dass nichts mehr dazukommt. Sicher angekündigt ist **IPsec bzw. VPN**. Dazu fehlen noch die Folien, Abschnitt [13](#13-ipsec) ist deshalb vorläufig. Eventuell gehen sie auch die noch nicht live gezeigten Folien durch, z. B. Mobile Code. Die liegen schon vor und sind hier eingearbeitet ([17](#17-angriffsarten-im-überblick)). Die Klarstellungen sollen voraussichtlich in der ersten Januarwoche in ILIAS stehen.

| Offizieller Block | Wo hier | Was du können musst |
|---|---|---|
| **Grundlagen, Strategien, Schutzziele** (Kap. 1–3) | [1](#1-roter-faden-und-schutzziele), [2](#2-angriffsvektoren), [4](#4-die-vier-sicherheitsstrategien) | Schutzziele definieren und in einem Fall priorisieren, vier Strategien mit Beispielen, Design for Resilience, Routine, Denken wie ein Angreifer |
| **Organisation** | [5.2](#52-it-sicherheitsorganisation-krämer) | Neugründung / KMU / Unternehmen unterscheiden, ITRC, CISO-Rolle, RACI lesen |
| **Verantwortung, Haftung, Strafrecht** | [20](#20-strafrecht--202a202d-303a303c-stgb), [23](#23-sorgfaltspflichten-und-haftung-aktg-gmbhg-arbeitnehmer) | wer haftet wofür, Delegation, Strafbarkeit durch Unterlassen |
| **Standards** | [5.3](#53-standards-und-zertifizierungen-überblick), [24](#24-dora-und-weitere-regelwerke) | Zweck und Unterschied der Standards, DORA-Audit-Schwerpunkte |
| **Datenschutz, Incident Management, sichere Entwicklung** | [5.4–5.7](#54-datenschutz-und-informationssicherheit) | Abgrenzung am Logfile-Beispiel, 5 Phasen, SSDLC, Validierung vs. Bereinigung |
| **Schwachstellen und Angriffe** | [6](#6-angreifer-und-tätertypen), [17](#17-angriffsarten-im-überblick) | Angreifermodell, DoS-Techniken mit Gegenmaßnahmen, Malware-Typen, Mobile Code, Buffer Overflow, ATT&CK, CVSS |
| **Social Engineering** (Kap. 4) | [17.3](#173-täuschung-und-informationssuche) | Kategorien, Eigenschaften guter Social Engineers, Gegenmaßnahmen |
| **Recht** (Kap. 5) | [20](#20-strafrecht--202a202d-303a303c-stgb)–[22](#22-it-sicherheitsgesetz-und-kritis) | Fälle dem Inhalt der Norm zuordnen, DSGVO-Pflichten und Fristen |
| **Kryptografie** (Kap. 6–7) | [7](#7-begriffe-klassiker-steganografie), [9](#9-symmetrisch-aes-betriebsmodi-otp), [10](#10-asymmetrisch-rsa-diffie-hellman-elgamal-ecc), [12](#12-hash-mac-und-signatur), [14](#14-pki-und-zertifikate) | Klassiker (Polybios anwenden), AES-Schritte erklären, RSA/DH/ElGamal/ECC in eigenen Worten, Betriebsmodi, Signatur |
| **Euklid** ← **sicher können** | [8.3](#83-euklidischer-algorithmus) | ggT mit vollständigem Rechenweg |
| **Kleine Rechenaufgaben** (möglich) | [8.5](#85-kleine-rechenaufgaben-nach-vorlesungsbeispielen) | behandelte Beispiele mit kleinen Zahlen nachrechnen |
| **IPsec** (Vorlesung im Januar) | [13](#13-ipsec) | Zweck, Schutzziele, AH/ESP, Transport-/Tunnelmodus, SA und IKEv2; [Übungen](Uebungen_IPsec.md) |
| **Post-Quanten** (Kap. 8) | [16a](#16a-post-quanten-kryptografie-kapitel-8) | ML-KEM, ML-DSA, Shor/Grover, Migration, **ohne Rechnen** |
| **Pentesting** | [18](#18-pentesting) | Phasen, Zweck der Werkzeuge, Schwachstelle → Folge → Schutz |

**Antwortmuster für Verständnisfragen:** *Was ist es? → Wie funktioniert es (Ablauf)? → Welches Schutzziel betrifft es? → Beispiel → Gegenmaßnahme oder Grenze.*

---

# Teil A: Grundlagen

## 1. Roter Faden und Schutzziele

### 1.1 Der rote Faden der Vorlesung (Karnas, Teil 1)

**Angriff → Risiko → Strategie → Mechanismus → Schutzziel**

- Ein **Angriff** nutzt einen Angriffsvektor.
- Daraus ergibt sich ein **Risiko** (Wahrscheinlichkeit × Schaden).
- Man wählt eine **Strategie** (vermeiden, entgegenwirken, erkennen, reagieren).
- Die Strategie wird durch einen **Mechanismus** umgesetzt (z. B. Verschlüsselung, MFA, SIEM).
- Der Mechanismus schützt ein **Schutzziel** (Vertraulichkeit, Integrität, Verfügbarkeit …).

Lernziel laut Folie: Schutzziele auf konkrete Systeme anwenden und einfache Threat-Modeling-Überlegungen anstellen.

### 1.2 Schutzziele

| Schutzziel | Bedeutung | Typischer Mechanismus |
|---|---|---|
| **Vertraulichkeit** (Confidentiality) | Nur Berechtigte können Informationen lesen. | Verschlüsselung, Zugriffskontrolle |
| **Integrität** (Integrity) | Daten werden nicht unbemerkt verändert, sind korrekt und vollständig. | Hash, MAC, Signatur |
| **Verfügbarkeit** (Availability) | Systeme und Daten stehen bereit, wenn sie gebraucht werden. | Redundanz, Backup, Anti-DDoS |
| **Authentizität** | Echtheit bzw. Herkunft ist nachweisbar. | Zertifikat, MAC, Signatur |
| **Verbindlichkeit / Nichtabstreitbarkeit** | Eine Handlung kann nicht abgestritten werden. | digitale Signatur, Zeitstempel |
| **Zurechenbarkeit** | Handlungen lassen sich einer Person zuordnen. | Protokollierung, persönliche Konten |
| **Anonymität / Pseudonymität** | Die Identität bleibt verborgen bzw. ist nur über eine Zuordnungsregel erkennbar. | Pseudonymisierung |

- **CIA-Triade:** die drei klassischen Schutzziele. Die anderen heißen **erweiterte** Schutzziele (Krämer, „Erw. Schutzziele“).
- **Wichtig:** Ein MAC liefert Integrität und Authentizität, aber **keine Nichtabstreitbarkeit**, weil beide Seiten den Schlüssel haben. Nur eine Signatur (privater Schlüssel) liefert Verbindlichkeit.

**Erweiterte Schutzziele laut Folie (Krämer 112/113):** Vertraulichkeit, Integrität, Verfügbarkeit, dazu **Authentifizierung** (Identität verlässlich feststellen), **Autorisierung** (Was darf das Subjekt?), **Verbindlichkeit** (Handlungen nachweisbar), **Auditierbarkeit** (nachvollziehbar durch Logs), **Privatheit** (Datenschutz im Sinne der DSGVO).

**Welches Ziel zählt zuerst? Das hängt vom System ab (Folien „Kenne die Bedrohungen“):**

| System | Vorrang | Begründung |
|---|---|---|
| Katastrophenwarnung | **Verfügbarkeit**, dann Integrität und Authentizität | Warnungen müssen immer rausgehen; gefälschte Warnungen zerstören das Vertrauen |
| Smart Grid | **Verfügbarkeit**, dann Integrität/Authentizität, zunehmend Privatheit | cyber-physisches System; Verbrauchsdaten verraten Verhalten |
| Onlinebanking | **Authentizität**, dann Vertraulichkeit, Autorisierung, Verbindlichkeit | Angreifer fälschen Seiten und Transaktionen (Phishing) |

**Threat Modeling in vier Schritten:** Schutzgut identifizieren → Annahmen dazu festhalten (wo, wofür eingesetzt) → Bedrohungen identifizieren → Handlungsempfehlungen ableiten. Danach Risikobewertung und Erfolgskontrolle.

**Sieben IT-Sicherheitsbedürfnisse (Folie 58):** Vertraulichkeit (nur Berechtigte lesen) · Integrität (unverändert, original) · **Authentifikation** (Wer greift zu?) · **Authentizität** (Sind Information und Identität echt?) · Verbindlichkeit (Prozesse und Aktionen sind verbindlich) · Verfügbarkeit · **Anonymisierung/Pseudonymisierung** (Person nicht oder nicht unmittelbar identifizierbar).

**Beispiel Vertraulichkeit von E-Mails (Folie 301):** Eine Mail läuft von Alice über ihren Mailserver durchs Internet zu Bobs Mailserver. Mitlesen können unterwegs z. B. neugierige Administratoren oder staatliche Stellen. TLS schützt nur die **Strecke zwischen** den Servern, auf den Servern liegt die Mail offen. Erst **Ende-zu-Ende-Verschlüsselung** (S/MIME, PGP) schützt durchgehend, Absender, Empfänger und Betreff bleiben aber meist sichtbar *(ergänzt)*.

**Authentisierung, Authentifizierung, Autorisierung:** Der *Nutzer* authentisiert sich (legt einen Nachweis vor), das *System* authentifiziert ihn (prüft den Nachweis) und autorisiert ihn dann (räumt Rechte ein). Faktoren: **Wissen** (Passwort), **Besitz** (Smartcard), **Sein** (Fingerabdruck), dazu unterstützend Standort, Zeit, Gerät. MFA kombiniert verschiedene Klassen; **adaptive** Authentifizierung wählt die Stärke nach Risiko.

**Zero Trust statt Perimeter:** Keiner Entität wird vertraut, auch nicht im eigenen Netz. Jede Kommunikation wird geprüft und authentifiziert. Perimeter-Sicherheit versagt, sobald ein Angreifer drinnen ist.

### 1.3 Security vs. Safety

| | Security | Safety |
|---|---|---|
| Schutzrichtung | System vor der Umwelt | Umwelt vor dem System |
| Ursache | absichtliche Angriffe | Fehlfunktionen, Unfälle |
| Beispiel | Hacker manipuliert Steuerung | Ventil versagt, Kessel explodiert |

In Industrieanlagen (OT) hängen beide zusammen: Ein Cyberangriff kann ein Safety-Problem auslösen (z. B. Stuxnet: Schadsoftware zerstört Zentrifugen).

### 1.4 Grundprinzipien sicherer Systeme *(Krämer-Folien „Grundprinzipien“, Inhalt teilweise ergänzt)*

- **Minimalprinzip / Least Privilege:** nur die Rechte und Dienste, die wirklich nötig sind.
- **Need to know:** Zugriff nur auf die Informationen, die für die Aufgabe nötig sind.
- **Defense in Depth:** mehrere unabhängige Schutzschichten („Schutzkette“). Fällt eine aus, greift die nächste.
- **Security by Design / by Default:** Sicherheit von Anfang an eingeplant und standardmäßig aktiviert.
- **Keine Sicherheit durch Verschleierung** (Kerckhoffs-Prinzip): Die Sicherheit darf nur vom geheimen Schlüssel abhängen, nicht von der Geheimhaltung des Verfahrens.
- **Vier-Augen-Prinzip, Funktionstrennung** (Separation of Duties).
- **Fail-safe defaults:** Im Zweifel verweigern (Whitelist statt Blacklist).
- **Design for Resilience (Folien 136–138):** Absolute Sicherheit gibt es nicht, deshalb **„Assume Breach“**: Der erfolgreiche Angriff ist eingeplant, Dienste sollen trotz Störung funktionieren. Vier Prinzipien: **Fail-Safe-Modus** (Rückfall in sicheren Zustand), **Wiederherstellbarkeit** (Recovery ist oft wertvoller als Prävention), **Redundanz und Verteilung** (kein Single Point of Failure), **Angriffsüberlebensfähigkeit** (Daten bleiben sicher, auch wenn Teilsysteme kompromittiert sind).

**Acht IT-Sicherheitsmechanismen laut Folien 88–107**

| Mechanismus | Kernidee in einem Satz |
|---|---|
| **Verschlüsselung** | Unbefugte können Daten nicht rekonstruieren; **Kryptoagilität** heißt, das Verfahren ohne großen Umbau tauschen zu können |
| **Authentifikation** | Echtheit der Identität prüfen, Stand der Technik ist MFA |
| **Firewall** | kontrolliert den Übergang zwischen Netzen mit unterschiedlichem Schutzbedarf, verkleinert die Angriffsfläche |
| **Zero Trust** | keiner Entität vertrauen, jede Kommunikation prüfen |
| **Blockchain** (Vertrauensdienst) | Nachweise ohne zentrale Instanz überprüfbar machen |
| **Trusted Computing** | kleiner, vertrauenswürdiger Sicherheitskern plus Hardware-Sicherheitsmodul prüft die **Integrität** des Systems |
| **Anti-Malware** | signaturbasiert erkennt Bekanntes, anomaliebasiert auch Neues; bei gezielten Angriffen laut Folie nur etwa 27 % Erkennung |
| **Frühwarn- und Lagebildsystem** | viele Sensoren zeigen laufend den Sicherheitszustand und warnen früh |

### 1.5 Haltung: Routine, Verantwortung, Angreiferdenken *(Folien 139–142)*

- **Sicherheit ist aktiv und proaktiv**, nicht nur Abwehr.
- **Routine hat zwei Seiten.** Negativ: Ein festes Muster ist für Angreifer beobachtbar und planbar. Wer es durchbricht, stört den Angriff schon in der Phase der Informationsbeschaffung. Positiv: Erprobte, als sicher bewertete Abläufe verhindern unnötige Risiken im Alltag.
- **Sicherheit in Verantwortung:** Sicherheitsfachleute bewerten, entwerfen, leiten und kontrollieren. Das System funktioniert aber nur, wenn **alle** Personen einbezogen sind.
- **Denken wie ein Angreifer:** Man sammelt Informationen über die eigene Infrastruktur so, wie ein Angreifer es täte. So sieht man, wo Schwachstellen liegen und was leicht zu erkunden ist. Das Vorgehen soll zur wahrscheinlichen Bedrohung passen (externer Angreifer oder Innentäter).

### 1.6 Chancen und Risiken der Digitalisierung

- **Chancen:** effizientere Prozesse, neue Geschäftsmodelle, Vernetzung, bessere Entscheidungen auf Datenbasis *(Beispiele ergänzt)*.
- **Risiken:** Die IT-Sicherheitsrisiken **steigen mit dem Grad der Digitalisierung**, weil Abhängigkeit, Angriffsfläche und Wert der Daten wachsen.
- **Folgerung der Folien:** Ohne IT-Sicherheit keine nachhaltige Digitalisierung. „Vermeiden“ senkt das Schadenspotenzial, hat aber Grenzen, weil die digitalen Aktivitäten ja gewollt sind. Den Rest müssen Entgegenwirken, Erkennen und Reagieren abdecken.

---

## 2. Angriffsvektoren

**Angriffsvektor:** der Weg bzw. die Methode, über die ein Angreifer in ein System gelangt (Cloudflare-Definition, Pentest-Folie).

| Nr. | Vektor | Ablauf | Gegenmaßnahmen |
|---|---|---|---|
| 1 | **Drive-by-Download** | Besuch einer manipulierten Website reicht. Ein Exploit-Kit nutzt Lücken in Browser bzw. Plugins und lädt Malware ohne Zutun nach. | Patchen, Script-Blocker, Sandboxing, Web-Filter |
| 2 | **E-Mail-Anhang** | Präparierte Office-Datei (Makro), PDF oder Archiv; der Nutzer öffnet sie. | Makros sperren, Sandbox, Awareness, Anti-Malware |
| 3 | **Mehrstufiger Angriff / APT** | Initialzugang → **Persistenz** → **Lateral Movement** → **Privilege Escalation** → Zielaktion (Datenabfluss, Sabotage, Erpressung) | Segmentierung, EDR, SIEM, MFA, Monitoring |
| 4 | **Man-in-the-Middle (MITM)** | Der Angreifer sitzt zwischen den Kommunikationspartnern (z. B. gefälschtes WLAN, ARP-Spoofing) und liest bzw. verändert Daten. | TLS mit Zertifikatsprüfung, VPN, HSTS |
| 5 | **Supply Chain** | Ein Hersteller bzw. sein Update-Server wird kompromittiert. Signierte, vertrauenswürdige Updates verteilen die Malware (z. B. SolarWinds). Vertrauen wird zum Angriffspfad. | SBOM, gestaffelte Updates in Testumgebung, Segmentierung, Lieferantenbewertung |
| 6 | **DDoS** | Viele Systeme (Botnetz) überlasten das Ziel. **Verfügbarkeit sinkt, wenn Last > Kapazität.** | Scrubbing/Anti-DDoS-Dienst, Rate Limiting, CDN |
| 7 | **BEC / High-Level-Phishing** | Business E-Mail Compromise: gefälschter CEO („CEO-Fraud“), geänderte Lieferanten-IBAN. Oft ohne Malware, deshalb spät bemerkt. | Vier-Augen-Prinzip, Rückruf über bekannte Nummer, SPF/DKIM/DMARC |
| 8 | **Homographische Domains** | Ähnlich aussehende Zeichen: 0/O, 1/l/i, kyrillisches „а“; Beispiel der Folie: `internet-sicherhelt.de`. Punycode-Domains. | Browser zeigt Punycode, Passwort-Manager füllt nur auf echter Domain aus, FIDO2 |

**APT-Beispiel der Folie (Steuerberater):** Der Angreifer verschafft sich Zugang, bleibt wochenlang unentdeckt, sammelt Mandantendaten und erpresst dann **100.000 €**. Lehre: Lateral Movement und lange Verweildauer erkennen (Logs, Anomalien).

**Phishing allgemein** *(Krämer)*: Massen-Mails mit gefälschtem Absender, Link auf nachgebaute Login-Seite. Prüfen: **Mail-Header** (Received-Kette, Return-Path, SPF/DKIM-Ergebnis), Link-Ziel, Absenderdomain.

### 2.1 Historische Angriffe als Beispiele *(Krämer, Folien 9–52)*

> Steht nicht als eigener Punkt auf der Themenliste. Die Dozenten nennen solche Fälle aber als Beispiele dafür, **wo Lücken entstehen**. Merke dir Einfallstor und Lehre, keine Uhrzeiten oder CVE-Nummern.

| Fall | Einfallstor | Wirkung | Lehre |
|---|---|---|---|
| **Internet-Wurm** (Morris, 1988) | bekannter `sendmail`-Fehler, **Buffer Overflow** in `finger`, erratene Passwörter, Vertrauensbeziehungen zwischen Rechnern (`.rhosts`) | rund 6000 Rechner (10 % des Internets) überlastet; keine Daten zerstört | bekannte Fehler beheben, starke Passwörter, geringste Rechte, Logging; Gründung des **CERT** |
| **Slammer** (2003) | **Buffer Overflow** im Microsoft SQL Server über **ein einziges UDP-Paket** | rund 90 % der anfälligen Rechner in 10 Minuten; Geldautomaten und Stromsteuerung gestört. Keine eigentliche Schadfunktion, die Last reichte | patchen, Port sperren, unnötige Dienste abschalten; mitgelieferte Software kennen (viele wussten nicht, dass ein SQL Server lief) |
| **Stuxnet** (2010) | **USB-Sticks**, mehrere **Zero-Day-Lücken**, Treiber mit gültiger Signatur, fest eingebautes Datenbank-Passwort in Siemens WinCC | manipulierte die Drehzahl von Zentrifugen und versteckte das vor der Anlage (Rootkit) | auch Netze ohne Internet sind angreifbar; Standardpasswörter und Signaturen nicht blind vertrauen; **Security-Vorfall wird Safety-Problem** (1.3) |
| **Snowden-Enthüllungen** (2013) | Geheimdienste greifen Daten bei Anbietern (PRISM) und an Glasfasern (Tempora) ab; Snowden selbst war **Innentäter** mit Administratorrechten | massenhafte Überwachung, Auswertung mit XKeyscore | verschlüsseln, auch auf der Leitung; Administratorrechte begrenzen |
| **Dual_EC_DRBG** | Zufallszahlengenerator im NIST-Standard mit **Hintertür** der NSA | Schlüssel werden vorhersagbar | Kryptografie ist nur so gut wie ihre **Zufallszahlen**; NIST zog die Empfehlung 2014 zurück |

**Roter Faden:** Es sind immer wieder dieselben Ursachen: nicht eingespielte Patches, fehlende Längenprüfung, schwache oder feste Passwörter, zu viele Rechte und zu viel Vertrauen. Mobile Code (17.4) ist ein weiteres Beispiel dafür.

---

## 3. Risiko: Begriffe und Behandlung

### 3.1 Begriffskette

**Bedrohung → Ereignis → Vorfall → Schaden**

| Begriff | Bedeutung |
|---|---|
| **Bedrohung** | mögliche Ursache eines unerwünschten Ereignisses (z. B. Ransomware-Gruppe) |
| **Schwachstelle** | Lücke, über die eine Bedrohung wirksam wird (z. B. ungepatchter Server) |
| **Ereignis** | beobachtbare Zustandsänderung, nicht zwingend schädlich |
| **Vorfall** | sicherheitsrelevantes Ereignis, bei dem ein Schutzziel verletzt oder konkret gefährdet ist |
| **Schaden** | tatsächlicher Nachteil (finanziell, Reputation, Personen) |
| **Risiko** | bewertete Möglichkeit, dass aus einer Bedrohung ein Schaden entsteht. Es ist **noch nicht** der Schaden. |

### 3.2 Risikobehandlung und Risikoappetit

| Option | Bedeutung | Beispiel |
|---|---|---|
| **Vermeiden** | Aktivität bzw. Risikoquelle beseitigen | Dienst abschalten |
| **Vermindern** | Wahrscheinlichkeit und/oder Schaden senken | MFA, Backup |
| **Übertragen / Teilen** | Risiko vertraglich weitergeben | Cyberversicherung, Outsourcing-Vertrag |
| **Akzeptieren** | Restrisiko bewusst tragen und dokumentieren | geringes Risiko, Maßnahme zu teuer |

- **Risikoappetit:** Wie viel Risiko eine Organisation bereit ist zu tragen. **Das Management entscheidet**, nicht die IT.
- Die **Risikokurve** (Schaden über der Zeit) wird durch Maßnahmen abgeflacht. Beispiel Arztpraxis: Eine Offline-Notfallliste flacht die Schadenskurve ab, weil die Verfügbarkeit teilweise erhalten bleibt. Eine neue Funktion ohne Schutzkonzept kann das Risiko erhöhen. Ein Frühwarnsystem hilft beim Erkennen. Merksatz: **Digitalisierung erhöht nicht automatisch die Sicherheit; Sicherheit muss mitwachsen.**

---

## 4. Die vier Sicherheitsstrategien

| Strategie | Zeitpunkt | Wirkung |
|---|---|---|
| **Vermeiden** | vor dem Angriff | Angriffsfläche verkleinern, Risiko gar nicht erst entstehen lassen |
| **Entgegenwirken** | vor/während | Angriff unwirksam machen |
| **Erkennen** | während/nach | Angriff bemerken |
| **Reagieren** | nach | Schaden begrenzen, wiederherstellen |

Vermeiden und Entgegenwirken **reduzieren das Risiko**. Erkennen und Reagieren machen das **Restrisiko beherrschbar**.

### 4.1 Vermeiden (5 Ansätze laut Folie)

1. **Datensparsamkeit:** Was nicht gespeichert wird, kann nicht abfließen. Beispiel Prüfungsamt: Statt kompletter Notenlisten mit Matrikelnummern reicht eine aggregierte Statistik. Temporäre Exporte löschen. Merke: Datensparsamkeit reduziert nicht nur Datenschutzrisiken, sondern auch technische Angriffsfläche.
2. **Nur sichere Technologien einsetzen:** keine Produkte mit bekannten Schwachstellen. Voraussetzung: Schwachstellen werden beobachtet. Ablauf: **Inventar → Schwachstelleninfo → Bewertung → Austausch/Update → Kontrolle.** Eine Zwei-Hersteller-Strategie hilft, wenn ein Produkt vorübergehend unsicher ist. Beispiel CMS-Plugin: Auch ein Server mit nur öffentlichen Inhalten kann als **Sprungbrett** dienen.
3. **Fokussierung auf besonders schützenswerte Werte („Kronjuwelen“):** Nur ein kleiner Teil ist kritisch (geistiges Eigentum, Kalkulation, Kundendaten, kritische Prozesse). Pyramide: alle Systeme → geschäftskritische Systeme → Kronjuwelen. Hochschul-Beispiel: Prüfungsverwaltung, Identitätsmanagement, oft Lernplattform.
4. **Reduzierung von IT-Möglichkeiten (Hardening):** nicht benötigte Software entfernen, Funktionen deaktivieren, Kommunikationswege über Router/Firewall reduzieren. Merke: Was nicht vorhanden, aktiv oder erreichbar ist, kann schwerer angegriffen werden.
5. **Sicherheitsbewusste Mitarbeitende (Awareness):** Wissen + Haltung + Handlung = Sicherheitsbewusstsein. Awareness **ersetzt keine** technischen Maßnahmen.

### 4.2 Entgegenwirken

Verschlüsselung, digitale Signatur, **MFA**, **HSM** (Hardware Security Module) für Schlüssel, Anti-Malware, Zugriffskontrolle, Anti-DDoS, sichere Konfiguration, Firewall/WAF, EDR mit Blockierfunktion.

### 4.3 Erkennen

- **Frühwarnsysteme** und Threat Intelligence.
- **Signaturbasierte** Erkennung (bekannte Muster, schnell, aber blind für Neues) vs. **anomaliebasierte** Erkennung (Abweichung vom Normalverhalten, findet Neues, aber mehr Fehlalarme).
- **SIEM** (Security Information and Event Management): sammelt und korreliert Logs zentral, alarmiert.
- Logs gehören **außerhalb** des überwachten Geräts, sonst löscht der Angreifer sie mit.

### 4.4 Reagieren

- **Automatische Reaktion** nur für **begrenzte und reversible** Maßnahmen (z. B. Konto sperren, Prozess isolieren). Folgenschwere Schritte entscheidet ein Mensch.
- Klare **Befugnisse und Kommunikationswege** (wer darf das Netz trennen?).
- **Forensik:** Beweise sichern, bevor bereinigt wird.
- **Notfallplanung als Zyklus:** **Planen → Üben → Messen → Verbessern.** Ein ungeübter Plan funktioniert im Ernstfall nicht.
- Dokumentieren: Uhrzeiten, Maßnahmen, beteiligte Personen, Hashwerte.

---

## 5. Stand der Technik, Organisation, Standards

### 5.1 Drei Reifegrade der Technik

| Stufe | Bedeutung |
|---|---|
| **Allgemein anerkannte Regeln der Technik** | in der Praxis breit bewährt, niedriger Innovationsgrad. Basis. |
| **Stand der Technik** | am Markt verfügbare Bestleistung, angemessen für die aktuelle Bedrohungslage. **Zielniveau**, gefordert von IT-SiG/BSIG und **Art. 32 DSGVO**. |
| **Stand der Wissenschaft und Forschung** | technisch möglich, sehr innovativ, oft noch nicht marktreif. |

Merkhilfe: Regeln der Technik < **Stand der Technik** < Stand der Wissenschaft. Der Stand der Technik ändert sich laufend (z. B. ist RSA-1024 heute nicht mehr Stand der Technik). Die TeleTrusT-Handreichung „Stand der Technik“ konkretisiert ihn *(ergänzt)*.

### 5.2 IT-Sicherheitsorganisation (Krämer)

Sicherheit, Datenschutz und Compliance sind **keine rein technischen Probleme**, sondern Top-down-Themen: Es geht um Ruf, Kundenvertrauen und Fortbestand.

**Beteiligte:** **Unternehmensführung** (Strategie, Ziele, Budget; Executive Sponsor) · **CISO** (eine Person, verantwortlich und rechenschaftspflichtig für das Programm) · **ITRC** (Information Technology Risk Council) · **Leiter der Funktionsbereiche** · **Sicherheitsbeauftragte/„Security Champions“** in jeder Abteilung (keine Vollzeitkräfte, aber geschulte Ansprechpartner).

| | **Neugründung** | **KMU** | **Unternehmen** |
|---|---|---|---|
| Größe (Folie) | bis 250 Mitarbeitende | 250–2500 | über 2500 |
| Profil | Cloud-Stack, flache Struktur, kaum Prozesse | Mischung aus modern und Altsystemen | viele Bereiche, viele etablierte Prozesse |
| Problem | wenig Ressourcen, Kunden verlangen aber Nachweise | Sicherheit kann nicht mehr ad hoc laufen, größere Angriffsfläche, mittleres Management muss mitziehen | Veränderung langsam, viele Interessengruppen |
| Schlüssel zum Erfolg | **geteilte Verantwortung, ITRC von Anfang an**, Sicherheit in Kultur und Cloud-Technik einbauen; meist kein CISO | **formelle Sicherheitsorganisation**: CISO und Team, Budget, Schulungen, KPIs für den Vorstand | erfahrene Führungskraft, formalisierte Struktur, ggf. eigene Sicherheitsorganisation je Geschäftsbereich |

**ITRC:** funktionsübergreifender Ausschuss, laut Folie das **wichtigste Element** der Organisationsstruktur, unabhängig von der Unternehmensgröße. Er schafft das Gleichgewicht zwischen Führung und Freiheit der Fachbereiche.
- *Mitglieder:* Geschäftsführung (oft CFO), CISO (häufig Vorsitz), IT, Recht, Personal, Produktentwicklung, weitere nach Bedarf.
- *Steuerung:* Richtlinien ratifizieren, Ausnahmen genehmigen, Einhaltung sicherstellen.
- *Risikobewertung:* jährlich bewerten, **Risikoregister** führen, Behandlungspläne genehmigen.
- *Berichterstattung* an Geschäftsleitung und Vorstand.

**Dringende Herausforderungen priorisieren (Folienbeispiel):** 1. Kunden fragen nach SOC 2/ISO 27001 (Compliance) · 2. Aufsichtsrat will Sicherheitsorganisation (Governance) · 3. neue Anwendung sammelt Personaldaten (Anwendungssicherheit) · 4. steigende Kosten (Governance) · 5. allgemeine Risikominderung (Governance).

**CISO-Rolle, drei Aufgabenfelder:** (1) **Schützen, Abschirmen, Verteidigen, Verhindern** · (2) **Überwachen und Erkennen**, Vorfälle schnell melden · (3) **Management, Governance, Compliance, Schulung, Risikomanagement**. Unterstützt durch Programmmanagement, Security Operations Center, Notfall-/Vorfallmanagement sowie Sicherheitstechnik.

**CISO-RACI-Diagramm (Folie 168):**

| Bereich | **R**esponsible (führt aus) | **A**ccountable (trägt die Verantwortung) | **C**onsulted (wird gefragt) | **I**nformed (wird informiert) |
|---|---|---|---|---|
| Governance | CISO | ITRC | CIO/CTO | Aufsichtsrat/Unternehmensführung |
| Compliance | CISO | ITRC | CIO/CTO | Aufsichtsrat/Unternehmensführung |
| Netzwerksicherheit | Netzwerkadministrator | CIO | CISO | ITRC |
| Anwendungssicherheit | Softwareentwickler | CIO | CISO | ITRC |
| Informationstechnologie | IT-Analyst | CIO | CISO | ITRC |

**So liest man es:** Bei Governance und Compliance handelt der CISO selbst. Bei operativer Technik **berät** er nur; dort trägt der CIO die Verantwortung. „Accountable“ ist je Zeile genau eine Stelle.

### 5.3 Standards und Zertifizierungen (Überblick)

| Standard | Zweck und Zielgruppe | Merkmal, das ihn unterscheidet |
|---|---|---|
| **ISO/IEC 27001** | ISMS einrichten, betreiben, verbessern | international, **zertifizierbar**, „Quasistandard“ |
| **ISO 31000** | allgemeines Risikomanagement | **nicht zertifizierbar**; kein direkter Sicherheitsbezug, liefert ISO 27001 aber die Risikoorientierung |
| **BSI IT-Grundschutz** | ISMS mit konkreten **Bausteinen** (Kompendium) | sehr konkret; Basis-, Standardanforderungen, erhöhter Schutzbedarf |
| **BSI C5** | Sicherheit von **Cloud-Anbietern** | 114 Anforderungen in 17 Bereichen (Folie, Fassung 2020), baut auf ISO 27001 und Grundschutz auf; Testat |
| **ISAE 3402** | Prüfung der internen Kontrollen eines **Dienstleisters** (Outsourcing) | kein Managementsystem. **Typ 1:** Kontrollziele und Umsetzung. **Typ 2:** zusätzlich **Wirksamkeit** |
| **CISIS12** | ISMS in 12 Schritten für kleine Unternehmen und **Kommunen** | niedrigschwellig, klare Arbeitspakete, späterer Umstieg auf ISO 27001 möglich |
| **TISAX** | Zulieferer der **Automobilindustrie** (VDA) | Ergebnisse werden über eine Plattform **ausgetauscht**, das spart Mehrfachprüfungen; Schwerpunkte Informationssicherheit, Datenschutz, **Prototypenschutz** |
| **PCI DSS** | alle, die **Kreditkartendaten** verarbeiten | 12 Anforderungen; Prüfung durch QSA (extern), ISA (intern) oder SAQ (Selbstauskunft) |
| **DORA** | Finanzsektor und kritische IKT-Dienstleister | **Gesetz, keine Best Practice** (Abschnitt 24) |
| **DSGVO, Art. 42** | Datenschutz-Zertifikat für Verarbeitungsvorgänge | Nachweis durch akkreditierte Stellen |

**Einordnung (Folienbild):** Achsen *technisch ↔ prozessual* und *produkt- ↔ systembezogen*. ISO 27001, ISO 31000 und ISAE 3402 sind prozessual und systembezogen; Common Criteria (ISO 15408) und Technische Richtlinien des BSI sind technisch und produktbezogen.

**Synergien zwischen Standards:** Die Anforderungen überschneiden sich. Statt pro Standard eigene Richtlinien zu schreiben, baut man **ein übergreifendes Framework**: ISO 27001 als Basisset, jede Richtlinie bekommt ein Attribut mit ihrer **Anforderungsquelle**, weitere Standards werden ergänzt und abgeglichen. Kreislauf: *Sicherheitsvorgabe (Soll) → Guideline → Umsetzung (Ist) → Abweichung = Risiko → behandeln oder akzeptieren → Vorgabe anpassen.* Nutzen: weniger Doppelarbeit, einheitliche Regeln, einfachere Audits.

**Kompetenznachweise nach ISO 27001 (Kap. 7.2):** Nötige Kompetenz bestimmen → durch Ausbildung, Schulung oder Erfahrung sicherstellen → bei Lücken handeln und **Wirksamkeit bewerten** → Nachweise aufbewahren. Nachweise: Berufserfahrung, Referenzprojekte, Fortbildungen, Selbststudium, Personenzertifikate.

**Personenzertifikate:** **CISSP** ((ISC)², 8 Themengebiete, meist 5 Jahre Berufserfahrung, „Goldstandard“, US-geprägt) · **CCSP** (Cloud) · **TISP** (TeleTrusT, europäisch, DSGVO/BSI) · **CRISC** (ISACA, IT-Risiko).

### 5.4 Datenschutz und Informationssicherheit

| | **Informationssicherheit** | **IT-Sicherheit** | **Datenschutz** |
|---|---|---|---|
| Schützt | alle schützenswerten Informationen, auch Papier und Gespräche | IT-Systeme und Netze (Teil der Informationssicherheit) | **personenbezogene Daten**, also die Rechte der Betroffenen |
| Perspektive | Risiko für das **Unternehmen** | Technik | Risiko für die **betroffene Person** |

**Folienbeispiel Webserver-Logfile:** Enthält IP-Adresse, Browser, besuchte Seiten. Für die Informationssicherheit ist der Wert gering, der Schutzbedarf also niedrig. Für den Datenschutz ist er hoch, weil Rückschlüsse auf Interessen und Verhalten möglich sind. Die Daten müssen gelöscht werden, sobald sie nicht mehr gebraucht werden.

Verantwortlich ist die **Unternehmensleitung**. Der **Datenschutzbeauftragte** ist unabhängig, berät und kontrolliert, haftet aber nicht für Verstöße des Unternehmens. **Vertraulichkeit** wird gestuft geschützt: **Zutritt** (Raum) → **Zugang** (System) → **Zugriff** (Daten).

**Risikomanagement, vier Kernschritte:** identifizieren → bewerten (Wahrscheinlichkeit, Schadenshöhe) → Maßnahmen planen und umsetzen → überwachen und berichten.

**Entwicklungsprozess:** Fehler werden je Phase rund zehnmal teurer („Rule of Ten“). Deshalb Datenschutz und Sicherheit **früh** einbinden: Beratung bei Idee und Analyse → Checkpunkt „Anforderungen definiert?“ → Begleitung in Entwicklung und Test → Freigabe vor dem Launch → regelmäßige Prüfung im Betrieb.

### 5.5 Incident Management

**Erkennung → Analyse → Abwehr → Behebung → Abschluss**

| Phase | Inhalt |
|---|---|
| Erkennung | möglicher Vorfall wird erkannt oder gemeldet |
| Analyse | nach Dringlichkeit und Schwere priorisieren; **Sind personenbezogene Daten betroffen?** |
| Abwehr | Schaden begrenzen, Maßnahmen zur Behebung finden |
| Behebung | Systeme und Daten wiederherstellen, testen |
| Abschluss | dokumentieren, Lessons Learned, anpassen |

**Datenschutz-Zweig parallel ab der Analyse:** Betroffene ermitteln → Risiko bewerten → *kein Risiko:* nur dokumentieren · *Risiko:* **Meldung an die Aufsicht, höchstens 72 Stunden** · *hohes Risiko:* zusätzlich **Betroffene informieren**.

### 5.6 ISMS und Sicherheitskultur

- **ISMS** (Grundlage ISO/IEC 27001): Vorgaben, Richtlinien, Prozesse in **einem Managementsystem**, gesteuert durch den CISO. Ziel ist ein **wirtschaftlich angemessenes** Niveau, nicht maximale Sicherheit. Risiken für Assets werden identifiziert, bewertet, kontrolliert und das System laufend verbessert (PDCA). Nutzen: gemeinsame Grundregeln, weniger Einzelfalldiskussion.
- **Sechs Dimensionen der Sicherheitskultur:** **Haltungen** (Einstellung) · **Verhaltensweisen** (tatsächliches Tun) · **Kognition** (Wissen) · **Kommunikation** (Austausch, Vorfälle melden) · **Einhaltung** (Richtlinien befolgen) · **Normen** (gelebte, informelle Regeln).

### 5.7 Entwicklung sicherer Software (SSDLC)

1. **Security by Design/Default:** Sicherheit ab der Architektur, kleine Angriffsfläche.
2. **Sichere Lieferkette:** Drittkomponenten prüfen, **SBOM** (Software Bill of Materials), vertrauenswürdige Paketquellen, Signaturen.
3. **Entwicklung und Test:** SAST/DAST, Fuzzing, Pentests, Code-Reviews.
4. **Gehärtete Pipeline:** Zugriffskontrolle, Secrets-Management, signierte und reproduzierbare Builds.
5. **Monitoring und Incident Response.**
6. **Organisation:** Schulung, Threat Modeling, Standards (ISO/IEC 27034, NIST SSDF, BSI C5).

**Secure-Coding-Regeln:** Input validieren · Compiler-Warnungen beachten · Keep it simple · Default deny · geringste Rechte · ausgehende Daten bereinigen · Verteidigung in der Tiefe · Qualitätssicherung · eigener Secure-Coding-Standard.

> **Input Validation vs. Sanitization (steht zweimal auf der Themenliste):** **Validierung** passiert am **Eingang** und ist eine Ja/Nein-Entscheidung (passt Länge, Typ, Format?). **Bereinigung** passiert am **Ausgang**, bevor Daten an ein anderes System gehen (Datenbank, Shell, Browser), weil man erst dort weiß, welche Zeichen gefährlich sind. Bereinigen schon in der Eingangsprüfung gilt laut Folie als nicht sinnvoll. Gegen SQL-Injection bleibt der eigentliche Schutz das Prepared Statement.

**Beispiel „Klartextpasswort im Prozessspeicher“ (Folie 297):** Mehrere VPN-Clients und Passwortmanager ließen Passwörter auch **nach dem Abmelden** im Klartext im Arbeitsspeicher stehen. Wer den Prozessspeicher auslesen kann (Malware mit passenden Rechten, Speicherabbild), bekommt sie, obwohl sie auf Platte und im Netz verschlüsselt sind. Lehre: Geheimnisse nur kurz im RAM halten und danach überschreiben, Rechte begrenzen, Speicherabbilder schützen, MFA als zweite Schicht. Betroffen ist die **Vertraulichkeit**.

---

## 6. Angreifer und Tätertypen

**Notation:** **Alice** beginnt ein Protokoll, **Bob** antwortet, **Trent** ist der vertrauenswürdige Dritte, **Eve** hört passiv ab, **Mallory** greift aktiv ein.

**Ein Angreifermodell beschreibt (Folie 326):**
- **Position:** Innentäter, Besucher, extern über das Internet
- **Fähigkeiten:** Wissen und Geld, vom experimentierenden Schüler bis zum Geheimdienst
- **Motivation:** Spieltrieb, Geltung, Geld, Fanatismus
- **Art des Angriffs:** passives Abhören oder aktiver Eingriff

Ohne Angreifermodell lässt sich nicht sagen, ob eine Maßnahme ausreicht: Ein Türschloss hilft gegen Besucher, nicht gegen den Innentäter mit Schlüssel.

**Tätertypisierung (Folie 327):** **Zutrittsberechtigte** (eigene Mitarbeitende: Anwender, IT; fremde: Reinigung, Hersteller) und **Zutrittsunberechtigte** (Freaks, Hacker, Cracker), dazu als offene Frage die „staatlich Legitimierten“. Pointe: Viele Täter haben bereits legitimen Zutritt, Perimeterschutz allein genügt also nicht.

**Zusammenhänge (Folie 328):** Angriffe **nutzen** Verwundbarkeiten **aus**, diese **bedrohen** Assets, Angriffe **erhöhen** Risiken. Risiken werden **für** Assets analysiert, fließen in **Richtlinien** ein und **priorisieren** Mechanismen. Mechanismen **setzen** Richtlinien technisch **um**, verhindern, erkennen oder beantworten Angriffe und **erzeugen** Sicherheitsereignisse.

**Einordnung von Maßnahmen:** *Prävention / Detektion / Reaktion* × *technisch / organisatorisch*. Beispiele: Firewall (technisch, präventiv), Schulung (organisatorisch, präventiv), IDS (technisch, detektierend), Regelung zur Logfile-Auswertung (organisatorisch, detektierend), Incident-Response-Prozess (organisatorisch, reagierend). Ein Virenscanner deckt mehrere Kategorien ab.

---

# Teil B: Kryptografie

## 7. Begriffe, Klassiker, Steganografie

### 7.1 Begriffe

| Begriff | Bedeutung |
|---|---|
| **Kryptografie** | Wissenschaft vom Verschlüsseln (Geheimhalten) und Absichern von Informationen |
| **Kryptoanalyse** | Brechen von Verfahren; Kryptologie = beides zusammen |
| **Klartext / Chiffrat** | M (Message) bzw. C (Ciphertext) |
| **Symmetrisch** | ein gemeinsamer geheimer Schlüssel für Ver- und Entschlüsselung (AES). Schnell, aber Schlüsselverteilung ist das Problem: n Teilnehmer brauchen n(n−1)/2 Schlüssel *(ergänzt)*. |
| **Asymmetrisch** | Schlüsselpaar: öffentlich (verschlüsseln, Signatur prüfen), privat (entschlüsseln, signieren). Langsam, löst die Schlüsselverteilung. |
| **Hybrid** | asymmetrisch nur für den Schlüssel, symmetrisch für die Daten (TLS, S/MIME, PGP) |
| **Kerckhoffs-Prinzip** | Die Sicherheit darf nur vom Schlüssel abhängen, das Verfahren ist öffentlich. |

### 7.2 Klassische Verfahren (Krämer, Kapitel 6)

| Verfahren | Prinzip | Schwäche |
|---|---|---|
| **Skytale** (Sparta) | Transposition: Band um einen Stab gewickelt, längs beschrieben | Stabdurchmesser durchprobieren |
| **Cäsar** | Substitution: jeder Buchstabe um k Stellen verschoben (Cäsar: k = 3) | nur 25 Schlüssel, Häufigkeitsanalyse |
| **Polybios-Quadrat** | 5×5-Tafel, jeder Buchstabe wird zu einem Koordinatenpaar | monoalphabetisch, Häufigkeitsanalyse |
| **Richelieu-Schablone** | Lochschablone über einem harmlosen Text; nur die Buchstaben unter den Löchern zählen | eher Steganografie; Schablone verrät alles |

Allen klassischen monoalphabetischen Verfahren ist gemein: Die **Buchstabenhäufigkeit** bleibt erhalten (im Deutschen ist „E“ am häufigsten) *(Allgemeinwissen)*.

**Polybios anwenden (Folienübung):**

| | 1 | 2 | 3 | 4 | 5 |
|---|---|---|---|---|---|
| **1** | A | B | C | D | E |
| **2** | F | G | H | I/J | K |
| **3** | L | M | N | O | P |
| **4** | Q | R | S | T | U |
| **5** | V | W | X | Y | Z |

Erst Zeile, dann Spalte. VORLESUNG → **51 34 42 31 15 43 45 33 22**. Rückwärts: 43 24 13 23 15 42 23 15 24 44 → **SICHERHEIT**. (I und J teilen sich ein Feld, der Kontext entscheidet.)

> **Vorsicht bei der Folie zu Cäsar:** Der „Schlüsselraum ca. 2⁸⁸“ gehört zur *allgemeinen* monoalphabetischen Substitution (26! Alphabete). Die Cäsar-Verschiebung selbst hat nur 25 sinnvolle Schlüssel. Trotz 2⁸⁸ Schlüsseln ist auch die allgemeine Substitution unsicher, weil die Häufigkeitsanalyse greift.

### 7.3 Steganografie

- **LSB-Verfahren (Folie 550):** Man nimmt ein Trägerbild (**Cover**), sucht redundante Bits (niederwertigste Bits der Farbwerte) und schreibt die Nachricht hinein. Die Änderung ist mit bloßem Auge nicht sichtbar. Größere Nachrichten oder verlustbehaftetes Komprimieren machen das Verfahren auffällig bzw. zerstören die Botschaft *(ergänzt)*.
- **Steganografie** verbirgt die **Existenz** einer Nachricht (z. B. in Bilddateien), Kryptografie verbirgt nur den **Inhalt**.
- Werkzeuge im Pentest: **steghide** (`steghide embed -cf bild.jpg -ef geheim.txt`) versteckt Daten in Bild- oder Audiodateien. **stegseek** knackt die Passphrase per Wörterliste (`stegseek bild.jpg rh-wordlist.txt`).

---

## 8. Mathematische Grundlagen: Restklassen, Körper, Euklid

### 8.1 Restklassenring und Körper

- **Restklassenring ℤ/nℤ:** Zahlen 0 … n−1, Rechnen modulo n. Addition und Multiplikation funktionieren immer.
- **Körper:** zusätzlich hat jedes Element ≠ 0 ein **multiplikatives Inverses** (man kann „teilen“).
- **ℤ/nℤ ist genau dann ein Körper, wenn n prim ist.**
- **Galois-Körper GF(q):** endlicher Körper; existiert genau für **q = pᵐ** (p prim). GF(p) = Rechnen modulo p; GF(2ᵐ) = Polynome mit Koeffizienten 0/1, modulo eines **irreduziblen Polynoms**.
- In GF(2ᵐ) ist **Addition = Subtraktion = XOR** (1 + 1 = 0).

### 8.2 Rechnen in GF(2³) mit f(x) = x³ + x + 1 (Übung 1)

Wegen f(x) = 0 gilt **x³ ≡ x + 1**.

Gegeben a = x² + 1 (101₂), b = x + 1 (011₂):
- **a + b** = (x² + 1) + (x + 1) = **x² + x** (110₂). Das ist XOR: 101 ⊕ 011 = 110.
- **a · b** = (x² + 1)(x + 1) = x³ + x² + x + 1 ≡ (x + 1) + x² + x + 1 = **x²** (100₂).

### 8.3 Euklidischer Algorithmus

> ⭐ **Diesen Algorithmus musst du sicher und selbstständig rechnen können**, mit vollständigem Rechenweg. Andere Rechnungen sind nur als kleine Aufgaben nach behandelten Beispielen möglich, siehe [8.5](#85-kleine-rechenaufgaben-nach-vorlesungsbeispielen).

**Rezept:** (1) Größere Zahl durch kleinere teilen: a = q · b + r. (2) Alten Divisor durch den Rest teilen. (3) Wiederholen bis Rest 0. (4) Der **letzte Rest ungleich 0** ist der ggT. (5) Antwortsatz schreiben; bei ggT = 1 „teilerfremd“ dazuschreiben.

**Warum es funktioniert:** Jeder gemeinsame Teiler von a und b teilt auch r = a − q · b. Also gilt ggT(a, b) = ggT(b, r), und die Zahlen werden immer kleiner.

**Musterbeispiel ggT(1071, 462):**
```
1071 = 2 · 462 + 147
 462 = 3 · 147 +  21
 147 = 7 ·  21 +   0      → ggT(1071, 462) = 21
```

**Zum Üben** (Ergebnisse verdeckt lösen): ggT(84, 36) = 12 · ggT(270, 192) = 6 · ggT(414, 662) = 2 · ggT(1989, 867) = 51 · ggT(35, 64) = 1 (teilerfremd). Ist die erste Zahl kleiner, vertauscht der erste Schritt sie von selbst (414 = 0 · 662 + 414).

**Wozu in der IT-Sicherheit?** RSA braucht ggT(e, φ(n)) = 1, sonst gibt es keinen privaten Schlüssel.

**Zwei weitere Beispiele:**

| Aufgabe | Rechnung | Ergebnis |
|---|---|---|
| ggT(21, 15) | 21 = 1·15 + 6; 15 = 2·6 + 3; 6 = 2·3 + 0 | **3** |
| ggT(252, 198) | 252 = 1·198 + 54; 198 = 3·54 + 36; 54 = 1·36 + 18; 36 = 2·18 + 0 | **18**, nicht teilerfremd |

### 8.4 Eulersche Phi-Funktion

- **φ(n)** = Anzahl der Zahlen 1 … n, die zu n teilerfremd (also modulo n invertierbar) sind.
- Für Primzahl p: φ(p) = p − 1. Für **n = p·q** (p ≠ q prim): **φ(n) = (p − 1)(q − 1)**.
- Beispiele: φ(15) = 2 · 4 = 8; φ(35) = 4 · 6 = 24 (Übung 3).

### 8.5 Kleine Rechenaufgaben nach Vorlesungsbeispielen

> **Einordnung:** Den Euklid (8.3) musst du sicher können. Daneben **können** kleinere Aufgaben kommen, die sich an den behandelten Beispielen orientieren. Ganze Verschlüsselungsabläufe von Hand stehen nicht im Vordergrund. Die Dozenten erwarten, dass man **einfache Dinge** rechnen kann, und geben bewusst keine Liste heraus. Die Beispiele hier sind deshalb eine **eigene Auswahl** aus den Vorlesungsübungen. Erst verstehen, was der Schritt bewirkt, dann einmal nachrechnen.

**a) Erweiterter Euklid: Inverses finden (Übung 4).** Gesucht: 7⁻¹ mod 40.
```
40 = 5 · 7 + 5        rückwärts: 1 = 5 − 2 · 2
 7 = 1 · 5 + 2                     = 5 − 2 · (7 − 5)      = 3 · 5 − 2 · 7
 5 = 2 · 2 + 1                     = 3 · (40 − 5 · 7) − 2 · 7 = 3 · 40 − 17 · 7
```
Also 7⁻¹ ≡ −17 ≡ **23** (mod 40). Probe: 7 · 23 = 161 ≡ 1. **Wozu?** So entsteht bei RSA der private Exponent d. „Teilen“ heißt modular: mit dem Inversen malnehmen, z. B. 11 ÷ 5 ≡ 11 · 7 = 77 ≡ 9 (mod 17), weil 5⁻¹ = 7.

**b) Potenzieren mit kleinen Zahlen.** Schrittweise quadrieren und sofort reduzieren: 9⁷ mod 55: 9² = 81 ≡ 26; 9⁴ ≡ 26² = 676 ≡ 16; 9⁷ = 9⁴ · 9² · 9 ≡ 16 · 26 · 9 = 3744 ≡ **4**.

**c) Mini-RSA.**

| | Folie | Übung 5 |
|---|---|---|
| p, q | 3, 11 | 5, 11 |
| n = p·q | 33 | 55 |
| φ(n) = (p−1)(q−1) | 20 | 40 |
| e, d | 3, 7 (3·7 = 21 ≡ 1) | 7, 23 (7·23 = 161 ≡ 1) |
| Verschlüsseln | 4³ = 64 ≡ **31** | 9⁷ ≡ **4** |
| Entschlüsseln | 31⁷ ≡ **4** | 4²³ ≡ **9** |

**d) Diffie-Hellman.** p = 23, g = 5, geheim a = 6 und b = 15: A = 5⁶ ≡ **8**, B = 5¹⁵ ≡ **19**. Alice: 19⁶ ≡ **2**, Bob: 8¹⁵ ≡ **2**. Beide haben K = 2.

**e) ElGamal (Übung 6).** p = 23, g = 5, b = 4, m = 6, k = 3: B = 5⁴ ≡ 4; c₁ = 5³ ≡ **10**; s = 4³ ≡ 18; c₂ = 6 · 18 = 108 ≡ **16**. Zurück: s = 10⁴ ≡ 18; s⁻¹ = 9 (18 · 9 = 162 ≡ 1); m = 16 · 9 = 144 ≡ **6**.

**f) Galois-Feld und AES.**
- *Inverses in GF(2³)* mit f(x) = x³ + x + 1: Polynomdivision ergibt x³ + x + 1 = (x + 1)(x² + x) + 1, also (x + 1)⁻¹ = **x² + x**. Ebenso (x² + 1)⁻¹ = **x**.
- *AddRoundKey:* 0x04 ⊕ 0xA0 = **0xA4**; nochmal ⊕ 0xA0 ergibt wieder 0x04. Deshalb ist der Schritt umkehrbar.
- *ShiftRows:* Zeile 1 mit 01 05 09 0D wird zu **05 09 0D 01**.
- *MixColumns, erstes Byte* der Spalte D4 BF 5D 30: 02·D4 ⊕ 03·BF ⊕ 5D ⊕ 30 = B3 ⊕ DA ⊕ 5D ⊕ 30 = **04**. Mal 02 heißt: um ein Bit nach links schieben und bei Überlauf mit 0x11B XOR-verknüpfen. Mal 03 heißt: mal 02, dann XOR mit dem Byte selbst.

**g) Elliptische Kurve (Übungen 7 und 8).** y² = x³ + 2x + 2 über GF(17), G = (5, 1).
- *Punkt prüfen:* x = 5: 125 + 10 + 2 = 137 ≡ 1, also y = 1 oder y = 16. (5,1) und (5,16) liegen auf der Kurve.
- *Verdoppeln:* λ = (3·5² + 2) · (2·1)⁻¹ = 77 · 9 ≡ 13; x₃ = 13² − 10 = 159 ≡ 6; y₃ = 13 · (5 − 6) − 1 = −14 ≡ 3. **2G = (6, 3).**
- *EC-ElGamal mit Vielfachen:* 19G = O. Bob d = 7, Nachricht M = 4G, Einmalwert k = 3: C₁ = 3G, C₂ = 4G + 3·7G = 25G = **6G**. Zurück: C₂ − 7·C₁ = 25G − 21G = **4G**. Man rechnet hier nur mit den Faktoren vor G.

---

## 9. Symmetrisch: AES, Betriebsmodi, OTP

### 9.1 AES (Advanced Encryption Standard, Rijndael)

- **Blockgröße 128 Bit**, Schlüssel **128/192/256 Bit** (10/12/14 Runden *(ergänzt)*).
- Rechnet im Körper **GF(2⁸)** mit dem irreduziblen Polynom **m(x) = x⁸ + x⁴ + x³ + x + 1 (0x11B)**. Ein Byte = ein Polynom vom Grad ≤ 7.
- Zustand: 4×4-Byte-Matrix (State).

| Rundenschritt | Was passiert | Zweck |
|---|---|---|
| **SubBytes** | Jedes Byte → multiplikatives Inverses in GF(2⁸), dann affine Abbildung mit Konstante **0x63**. Beispiel: **0x53 → Inverses 0xCA → 0xED** | Nichtlinearität (Konfusion) |
| **ShiftRows** | Zeile 0/1/2/3 wird um **0/1/2/3 Byte nach links** rotiert | Diffusion über Spalten |
| **MixColumns** | Jede Spalte wird mit der Matrix (02 03 01 01, zyklisch) in GF(2⁸) multipliziert. Beispiel: **D4 BF 5D 30 → 04 66 81 E5** | Diffusion innerhalb der Spalte |
| **AddRoundKey** | XOR mit dem Rundenschlüssel | Schlüsseleinfluss |

**Rechnen in GF(2⁸):** 0x57 ⊕ 0x83 = **0xD4** (Addition = XOR). 0x57 · 0x83 = **0xC1** (Polynommultiplikation, dann Reduktion modulo 0x11B).

**AES in eigenen Worten (ohne Rechnung):** Der Block liegt als 4×4-Bytetafel vor. Jede Runde *ersetzt* jedes Byte über eine Tabelle, *verschiebt* die Zeilen, *mischt* die Spalten und *verknüpft* alles per XOR mit einem Rundenschlüssel. Ersetzen verwischt den Zusammenhang zum Schlüssel (Konfusion), Verschieben und Mischen verteilen jede Änderung über den ganzen Block (Diffusion). In der letzten Runde entfällt MixColumns. **Galois-Felder** braucht man, damit das Rechnen mit Bytes immer wieder ein Byte ergibt und umkehrbar bleibt.

**Wozu dient welcher Schritt?** AES schützt die **Vertraulichkeit**. Ohne SubBytes wäre alles linear und mit Gleichungen lösbar. Ohne ShiftRows und MixColumns bliebe jede Änderung auf wenige Bytes begrenzt. Ohne AddRoundKey hinge das Ergebnis gar nicht vom Schlüssel ab, jeder könnte es zurückrechnen. Integrität liefert AES allein nicht, dafür braucht es z. B. GCM (9.3).

### 9.2 Stromchiffren vs. Blockchiffren

- **Blockchiffre:** verschlüsselt feste Blöcke (AES: 16 Byte). Für längere Daten braucht man einen **Betriebsmodus**.
- **Stromchiffre:** erzeugt einen Schlüsselstrom und XOR-t ihn mit dem Klartext (z. B. ChaCha20; früher RC4). Gleicher Schlüsselstrom darf **nie** wiederverwendet werden (siehe OTP).

### 9.3 Betriebsmodi *(Krämer-Folien nennen die Modi; Erklärung ergänzt)*

| Modus | Funktionsweise | Eigenschaften |
|---|---|---|
| **ECB** (Electronic Code Book) | jeder Block einzeln mit demselben Schlüssel | gleiche Klartextblöcke → gleiche Chiffratblöcke; Muster bleiben sichtbar („ECB-Pinguin“). **Nicht verwenden.** |
| **CBC** (Cipher Block Chaining) | Klartextblock vor dem Verschlüsseln mit dem vorigen Chiffratblock XOR-verknüpft; Start mit zufälligem **IV** | Muster verschwinden; sequenziell; Padding nötig |
| **CFB** (Cipher Feedback) | vorheriger Chiffratblock wird verschlüsselt und mit dem Klartext XOR-verknüpft | macht aus der Blockchiffre eine (selbstsynchronisierende) Stromchiffre |
| **OFB** (Output Feedback) | Verschlüsselungsausgabe wird immer wieder verschlüsselt → Schlüsselstrom | Stromchiffre, Schlüsselstrom unabhängig vom Klartext |
| **GCM** (Galois/Counter Mode, *Zusatz*) | verschlüsselt mit einem Zählerstrom und erzeugt zugleich ein Prüf-Tag | **AEAD**: Vertraulichkeit + Integrität; Standard in TLS 1.3; Nonce muss eindeutig sein |

**AEAD** = Authenticated Encryption with Associated Data: verschlüsselt und schützt zugleich die Integrität, auch von unverschlüsselten Zusatzdaten (z. B. Header).

### 9.4 One-Time-Pad (OTP)

- **C = M ⊕ K**, **M = C ⊕ K**. Schlüssel: echt zufällig, so lang wie die Nachricht, **nur einmal** verwendet.
- Dann ist das OTP **informationstheoretisch (perfekt) sicher** (Shannon).
- **Schlüsselwiederverwendung:** C₁ ⊕ C₂ = (M₁ ⊕ K) ⊕ (M₂ ⊕ K) = **M₁ ⊕ M₂**. Der Schlüssel fällt heraus; mit einem bekannten Klartext ist der andere sofort lesbar.
- Problem in der Praxis: Schlüsselverteilung (genauso viel Schlüssel wie Daten).

---

## 10. Asymmetrisch: RSA, Diffie-Hellman, ElGamal, ECC

### 10.1 RSA

**Schlüsselerzeugung in vier Schritten:**
1. Zwei große Primzahlen p, q wählen; **n = p · q**.
2. **φ(n) = (p − 1)(q − 1)**.
3. e wählen mit **1 < e < φ(n)** und **ggT(e, φ(n)) = 1**.
4. **d = e⁻¹ mod φ(n)**, also e · d ≡ 1 (mod φ(n)).

- Öffentlich: (e, n). Privat: d (und p, q).
- **Verschlüsseln:** c = mᵉ mod n. **Entschlüsseln:** m = cᵈ mod n.
- **Signieren:** s = H(m)ᵈ mod n; **prüfen:** H(m) =? sᵉ mod n (in der Praxis mit **PSS**-Padding).
- **Sicherheit:** Multiplizieren ist leicht, **Faktorisieren** großer n ist schwer. Ohne p, q kein φ(n), also kein d.

**Warum Lehrbuch-RSA unsicher ist:**
- winziger Modulus, sofort faktorisierbar (real: **≥ 3072 Bit** für 128 Bit Sicherheit; 2048 Bit ≈ 112 Bit).
- **deterministisch** ohne Padding: Gleicher Klartext → gleiches Chiffrat, Klartexte lassen sich durch Probieren raten.
- **malleabel:** c · 2ᵉ entschlüsselt zu 2m. Deshalb **OAEP** (Verschlüsselung) und **PSS** (Signatur).
- **Shors Algorithmus** auf einem Quantencomputer würde RSA (und ECC) brechen → Post-Quanten-Verfahren (z. B. ML-KEM, ML-DSA).

### 10.2 Diffie-Hellman (Schlüsselaustausch)

- Öffentlich: Primzahl p, Generator g.
- Alice wählt geheim a, sendet **A = gᵃ mod p**. Bob wählt geheim b, sendet **B = gᵇ mod p**.
- Gemeinsamer Schlüssel: **K = Bᵃ mod p = Aᵇ mod p = gᵃᵇ mod p**.
- Sicherheit: **diskreter Logarithmus** (aus A und g lässt sich a nicht effizient berechnen).

**Problem: nacktes DH ist anfällig für MITM.** Mallory tauscht mit beiden Seiten eigene Werte aus und hat zwei Schlüssel. **Schutz:** Authentisierung der öffentlichen Werte durch **Zertifikat und Signatur** (z. B. TLS, IKEv2), einen **Pre-Shared Key** oder einen **über einen zweiten Kanal geprüften Fingerabdruck**.

### 10.3 ElGamal

- Bob: privat b, öffentlich B = gᵇ mod p.
- Alice verschlüsselt m mit Einmalwert k: **c₁ = gᵏ mod p**, **s = Bᵏ mod p**, **c₂ = m · s mod p**.
- Bob: s = c₁ᵇ mod p, **m = c₂ · s⁻¹ mod p**.

**In Worten:** Diffie-Hellman als Verschlüsselung. Mit dem gemeinsamen Geheimnis s wird die Nachricht „maskiert“, Bob rechnet die Maske wieder heraus. Der Einmalwert k darf nie wiederverwendet werden. Das Chiffrat ist doppelt so lang wie der Klartext.

### 10.4 Elliptische Kurven (ECC)

- Kurve **E: y² = x³ + ax + b** mit 4a³ + 27b² ≠ 0 (keine Singularität). Spiegelsymmetrisch zur x-Achse: zu P = (x, y) gehört −P = (x, −y).
- Für Kryptografie über **GF(p)**: endlich viele Punkte plus ein **Punkt im Unendlichen O** (neutrales Element).
- Punkte lassen sich **addieren** (Gerade durch zwei Punkte, dritten Schnittpunkt spiegeln). Mehrfaches Addieren desselben Punkts G ergibt d · G.
- **Sicherheit:** Aus Q = d · G lässt sich d nicht effizient berechnen (**ECDLP**, diskreter Logarithmus auf Kurven).

**ECDH:** Alice a, Bob b; tauschen aG und bG; gemeinsamer Punkt **abG** → durch eine **KDF** (z. B. HKDF) zum AES-Schlüssel → **AES-GCM**.

**ECC-Vorteil:** viel kürzere Schlüssel bei gleicher Sicherheit (ECC mit 256 Bit ≈ RSA mit 3072 Bit), schnellere private Operationen. **Grenze:** ECC ist kein Verfahren zur Datenverschlüsselung, sondern für Schlüsselvereinbarung (ECDH) und Signatur (ECDSA, EdDSA). Wie RSA durch Shor bedroht.

---

## 11. Hybride Verschlüsselung

**Problem:** Asymmetrische Verfahren sind für große Datenmengen viel zu langsam und machen das Chiffrat größer. Symmetrische Verfahren sind schnell, brauchen aber einen gemeinsamen Schlüssel.

**Lösung: hybrid.**
- Ein zufälliger 256-Bit-Schlüssel verschlüsselt die Daten mit **AES-256-GCM** (schnell, Chiffrat kaum größer, Integrität per Tag).
- Nur dieser Schlüssel wird asymmetrisch geschützt:
  - **Variante A (RSA):** RSA-OAEP „verpackt“ (wrapt) den 32-Byte-Schlüssel mit dem öffentlichen Schlüssel des Empfängers.
  - **Variante B (ECC):** ECDH (ephemerer Schlüssel) + **HKDF** leitet den AES-Schlüssel ab.

---

## 12. Hash, MAC und Signatur

### 12.1 Hashfunktionen

- Bilden Daten beliebiger Länge auf einen Wert fester Länge ab (SHA-256: 32 Byte). Gleiche Eingabe → gleicher Hash.
- Anforderungen: **Einwegfunktion** (Urbild nicht berechenbar), **schwache Kollisionsresistenz** (zu gegebenem x kein x' mit gleichem Hash), **starke Kollisionsresistenz** (überhaupt kein Paar finden) *(Begriffe ergänzt)*.
- MD5 und SHA-1 gelten als gebrochen (Kollisionen); SHA-256/SHA-3 sind Stand der Technik *(Allgemeinwissen)*.

### 12.2 Hash vs. MAC vs. Signatur (Pizza-Bestellung)

| Verfahren | Wer erzeugt den Wert? | Was braucht die Prüfung? | Schutz |
|---|---|---|---|
| **Hash** (SHA-256) | jede Person mit der Nachricht | einen vertrauenswürdigen Referenzhash | nur Integrität gegen Zufall; ein Angreifer berechnet den Hash einfach neu |
| **MAC** | wer den geheimen Schlüssel kennt | denselben geheimen Schlüssel | Integrität + Authentizität (Ursprung bei einem Schlüsselinhaber), **keine** Nichtabstreitbarkeit |
| **Digitale Signatur** | wer den privaten Schlüssel hat | den authentischen öffentlichen Schlüssel | Integrität + Authentizität + **Nichtabstreitbarkeit** |

**MAC:** T = MAC(K, M). Die Bestell-App und der Lieferdienst teilen K. Der Empfänger rechnet den Tag nach und vergleicht. Die Bestellung bleibt lesbar (MAC verschlüsselt nicht). Hinweis: „MAC-Adresse“ (Media Access Control) ist etwas anderes.

**Anforderungen an eine elektronische Signatur (Folien 661–662), verglichen mit der Unterschrift**

| Funktion | Bedeutung | Wodurch elektronisch erfüllt? |
|---|---|---|
| **Perpetuierung** | dauerhaft, fälschungssicher | solange der private Schlüssel geheim bleibt |
| **Echtheit** | Unterschrift ist authentisch | Schlüsselpaar ist zweifelsfrei einer Identität zugeordnet (**Zertifikat der CA**) |
| **Nicht wiederverwendbar** | gilt nur für dieses Dokument | Signatur hängt über den **Hash** vom Inhalt ab |
| **Abschluss** | Dokument danach nicht unbemerkt änderbar | jede Änderung ergibt einen anderen Hash |
| **Beweis** | nicht zu leugnen | jeder kann mit dem **öffentlichen** Schlüssel prüfen |

**Ablauf:** Dokument hashen → Hash mit dem **privaten** Schlüssel signieren → Empfänger hasht selbst und prüft mit dem **öffentlichen** Schlüssel. Man signiert den Hash, weil er kurz ist. Eine Signatur macht den Inhalt **nicht vertraulich**.

---

## 13. IPsec

> **Vorläufig:** Die IPsec- und VPN-Vorlesung kommt erst im **Januar**, die Folien fehlen noch. Angekündigter Schwerpunkt: Zweck, Schutzziele, Betriebsarten, grobe Einordnung der Protokolle, eventuell Berechnungen.
>
> **Was schon auf Folien steht** ([MAC/HMAC](../07_Vorlesung_MAC_und_HMAC_RHK_Praxis_IPsec.pdf), Folien 17–20): Aufbau von AH und ESP, Lage des ICV, Transport- und Tunnelmodus, SPI, SA, Replay-Fenster, IKEv2 als Aushandlung. Alles andere in diesem Abschnitt ist *(ergänzt)*: Alltagsbild, IKEv2-Ablauf, VPN-Arten, Rechenrezept.
>
> **Üben:** [`Uebungen_IPsec.md`](Uebungen_IPsec.md), 12 Aufgaben mit Lösungen.

### 13.1 Zweck und Schutzziele

**Das Problem:** Ein normales IP-Paket ist wie eine **Postkarte**. Jeder auf dem Weg kann sie lesen, ändern, eine falsche Absenderadresse draufschreiben oder eine Kopie später noch einmal einwerfen.

**Die Lösung:** IPsec schützt **jedes einzelne IP-Paket**. Das passiert auf der Netzwerkschicht, also unterhalb der Anwendungen. Browser, Mail und Datenbank müssen davon nichts wissen.

**Unser Beispiel für den ganzen Abschnitt:** Eine Firma hat Büros in Köln und Berlin. Anna in Köln (10.1.0.5) ruft eine Datei vom Server in Berlin (10.2.0.9) ab. Dazwischen liegt das Internet. An jedem Standort steht ein **Gateway**, also ein Router, der IPsec spricht.

| Was könnte ein Angreifer tun? | Schutzziel | Womit wehrt IPsec das ab? |
|---|---|---|
| mitlesen | **Vertraulichkeit** | Verschlüsselung (nur mit ESP) |
| Inhalt ändern | **Integrität** | Prüfwert **ICV** am Paket |
| sich als Köln ausgeben | **Authentizität** | nur wer den geheimen Schlüssel hat, kann einen passenden ICV berechnen |
| ein altes Paket nochmal schicken | **Schutz vor Wiederholung** (Replay) | fortlaufende **Sequenznummer** |

**Was IPsec nicht kann:** Es verhindert keinen DoS-Angriff und schützt kein Gerät, auf dem schon Malware läuft. Es liefert auch keine Verbindlichkeit, weil beide Seiten denselben Schlüssel haben (wie beim MAC, siehe [12.2](#122-hash-vs-mac-vs-signatur-pizza-bestellung)).

### 13.2 Die Bausteine

IPsec ist kein einzelnes Protokoll, sondern ein Baukasten. Es gibt drei Fragen, und jeder Baustein beantwortet eine davon.

**Frage 1: Wie wird das Paket geschützt? Mit AH oder ESP.**

- **AH** (Authentication Header): ein **Siegel auf einer Postkarte**. Man merkt jede Änderung, lesen kann es trotzdem jeder.
- **ESP** (Encapsulating Security Payload): ein **versiegelter, blickdichter Umschlag**. Niemand kann mitlesen, und Änderungen fallen auf.

| | AH | ESP |
|---|---|---|
| Verschlüsselt? | **nein** | **ja** |
| Integrität und Authentizität? | ja | ja |
| Äußerer IP-Header geschützt? | ja (Felder, die sich unterwegs ändern dürfen, zählen als 0, z. B. TTL) | **nein** |
| Wo steht der ICV? | im AH-Header | ganz am Ende |
| Klappt mit NAT? | nein, NAT ändert die Adresse und das Siegel passt nicht mehr | ja, meist in UDP verpackt |
| Einsatz | selten | **der Normalfall** |

**Frage 2: Was haben die beiden Seiten vereinbart? Das steht in der SA.**

- **SA** (Security Association): die **Abmachung** zwischen zwei Seiten. Darin stehen Verfahren, Schlüssel, Lebensdauer und Zähler. Eine SA gilt **nur für eine Richtung**. Für Köln ↔ Berlin braucht man also **zwei**.
- **SPI** (Security Parameters Index): die **Aktennummer** der SA. Sie steht lesbar in jedem Paket. Ein Gateway hat viele Abmachungen und findet über den SPI die richtige.

**Frage 3: Woher kommt die Abmachung? Von IKEv2.**

- **IKEv2** (Internet Key Exchange): die **Verhandlung vorab**. Hier einigen sich beide auf Verfahren, erzeugen Schlüssel und weisen sich gegenseitig aus. IKEv2 transportiert selbst keine Nutzdaten.

> **Merksatz:** IKEv2 verhandelt, die SA hält das Ergebnis fest, der SPI verweist darauf, ESP schützt die Pakete.

### 13.3 Transport- und Tunnelmodus

Die Frage ist: **Wie viel vom Paket kommt in den Umschlag?**

- **Transportmodus:** nur der **Inhalt**. Die alte Adresse bleibt außen stehen.
- **Tunnelmodus:** das **ganze Paket samt Adresse**. Außen kommt eine neue Adresse drauf. Bild: Der fertige Brief wird in einen zweiten Umschlag gesteckt.

So sieht Annas Paket aus (ESP, `[ ]` = verschlüsselt):

```
Ohne IPsec:
  10.1.0.5 → 10.2.0.9 | TCP + Daten

Transportmodus:
  10.1.0.5 → 10.2.0.9 | ESP-Header | [ TCP + Daten | ESP-Trailer ] | ICV

Tunnelmodus:
  GW Köln → GW Berlin | ESP-Header | [ 10.1.0.5 → 10.2.0.9 | TCP + Daten | ESP-Trailer ] | ICV
```

| | Transportmodus | Tunnelmodus |
|---|---|---|
| Wer spricht IPsec? | meist die beiden Rechner selbst | meist die beiden **Gateways** |
| Was sieht ein Mitleser? | wer mit wem spricht | nur, dass Köln und Berlin Daten austauschen |
| Zusätzliche Bytes | weniger | mehr (neuer IP-Header) |
| Typisch für | Rechner zu Rechner | **VPN zwischen Standorten** |

**Warum im Beispiel der Tunnelmodus?** Die Adressen 10.x.x.x sind privat und im Internet nicht erreichbar. Das Paket braucht außen die öffentlichen Adressen der Gateways. Außerdem müssen Annas PC und der Server gar nichts von IPsec wissen.

**Nicht verwechseln:** AH/ESP und Transport/Tunnel sind **zwei getrennte Entscheidungen**. AH oder ESP legt fest, **welcher Schutz**. Der Modus legt fest, **wie viel vom Paket** geschützt wird. Alle vier Kombinationen sind möglich.

### 13.4 Ablauf Schritt für Schritt

```mermaid
sequenceDiagram
    participant K as Gateway Köln
    participant B as Gateway Berlin
    Note over K,B: Phase 1: IKEv2 verhandelt
    K->>B: Vorschlag für Verfahren, öffentlicher DH-Wert, Zufallszahl
    B->>K: Auswahl, öffentlicher DH-Wert, Zufallszahl
    Note over K,B: Beide berechnen dasselbe Geheimnis, ab hier verschlüsselt
    K->>B: Ich bin Köln (Zertifikat oder Pre-Shared Key)
    B->>K: Ich bin Berlin (Zertifikat oder Pre-Shared Key)
    Note over K,B: Zwei SAs stehen, eine je Richtung
    Note over K,B: Phase 2: Daten laufen über ESP
    K->>B: ESP-Paket, SPI, Nr. 1
    K->>B: ESP-Paket, SPI, Nr. 2
```

**Warum muss man sich ausweisen?** Diffie-Hellman allein schützt nicht vor einem Man-in-the-Middle ([10.2](#102-diffie-hellman-schlüsselaustausch)). Erst Zertifikat oder Pre-Shared Key beweisen, wer am anderen Ende sitzt.

**Sender (Gateway Köln), für jedes Paket:**
1. Paket mit Padding auffüllen und **verschlüsseln**.
2. ESP-Header mit **SPI** und **Sequenznummer** davorsetzen.
3. **HMAC** über alles ab dem SPI berechnen und als **ICV** anhängen.
4. Neuen IP-Header davor und abschicken.

**Empfänger (Gateway Berlin):**
1. Über den **SPI** die SA finden, also Schlüssel und Verfahren.
2. **Sequenznummer** prüfen: schon gesehen oder zu alt? Dann verwerfen.
3. **ICV** nachrechnen. Passt er nicht? Dann verwerfen.
4. Erst jetzt **entschlüsseln** und das innere Paket an den Server weitergeben.

**Warum erst verschlüsseln, dann HMAC?** So erkennt der Empfänger gefälschte Pakete, **bevor** er sie entschlüsselt. Das heißt **Encrypt-then-MAC**. Bei **AES-GCM** erledigt ein Verfahren beides, dann gibt es keinen eigenen HMAC.

### 13.5 Rechnen mit ESP

Rechnen lässt sich vor allem die **Paketgröße**. Man addiert einfach die Teile:

```
| neuer IP | SPI | Seq.-Nr. | IV | [ Nutzdaten | Padding | Pad Len | Next Hdr ] | ICV |
|    20    |  4  |    4     | 16 |    n      |    p    |    1    |    1      | 16  |
           └──────────────── HMAC-Eingabe ─────────────────────────────────┘
```

*Angenommen sind IPv4 (20 B), AES-CBC mit Blöcken und IV von je 16 B und HMAC-SHA-256-128. Der HMAC liefert 32 B, übertragen werden nur die ersten **16 B** (Folie).*

**Rezept**
1. **n bestimmen.** Tunnel: das ganze Paket. Transport: das Paket **ohne** seinen IP-Header (−20).
2. **Padding:** n + p + 2 muss ein Vielfaches von 16 sein. Die 2 sind Pad Length und Next Header.
3. **HMAC-Eingabe:** 4 + 4 + 16 + (n + p + 2).
4. **Gesamt:** 20 + HMAC-Eingabe + 16.

**Beispiel: ein Paket mit 100 Byte**

| Schritt | Tunnel | Transport |
|---|---|---|
| n | 100 | 100 − 20 = 80 |
| nächstes Vielfaches von 16 ab n + 2 | 102 → **112** | 82 → **96** |
| Padding p | 112 − 102 = **10** | 96 − 82 = **14** |
| HMAC-Eingabe | 24 + 112 = **136** | 24 + 96 = **120** |
| Gesamt | 20 + 136 + 16 = **172** | 20 + 120 + 16 = **156** |

**Replay-Fenster:** Pakete können sich unterwegs überholen, deshalb erlaubt der Empfänger etwas Unordnung. Bei Fenstergröße **W** und höchster gesehener Nummer **H** gilt:

| Nummer | Entscheidung |
|---|---|
| größer als H | annehmen, wenn der ICV stimmt; das Fenster rückt weiter |
| von H − W + 1 bis H | annehmen, wenn noch nicht gesehen und der ICV stimmt |
| kleiner | zu alt, verwerfen |

Beispiel: W = 64, H = 100. Das Fenster reicht von **37 bis 100**.

### 13.6 IPsec und VPN

**VPN** (Virtual Private Network) ist der **Zweck**: ein privates Netz über eine fremde Leitung. **IPsec** ist **eine Technik** dafür. Andere sind TLS-basierte VPNs (z. B. OpenVPN) und WireGuard.

| VPN-Art | Wer ist verbunden? | Beispiel |
|---|---|---|
| **Site-to-Site** | zwei Netze über Gateways | Büro Köln ↔ Büro Berlin |
| **Remote Access** (End-to-Site) | ein Gerät mit einem Netz | Laptop im Homeoffice ↔ Firma |
| **Host-to-Host** (End-to-End) | zwei einzelne Rechner | Server ↔ Backup-Server |

| | IPsec | TLS |
|---|---|---|
| Schicht | Netzwerkschicht | über TCP, unter der Anwendung |
| Schützt | den gesamten IP-Verkehr zwischen zwei Punkten | eine einzelne Verbindung, z. B. Browser ↔ Webserver |
| Anwendung muss mitmachen? | nein | ja |

**Grenze beim Standort-VPN:** Geschützt ist nur die Strecke **zwischen den Gateways**. Innerhalb der Büros laufen die Pakete wieder ungeschützt. Und ein VPN macht nicht anonym: Der VPN-Betreiber sieht den Verkehr nach dem Entschlüsseln.

### 13.7 Typische Verwechslungen

| Falsch | Richtig |
|---|---|
| „AH verschlüsselt.“ | AH schützt nur Integrität und Authentizität. |
| „ESP verschlüsselt nur.“ | ESP kann auch Integrität und Authentizität schützen, der ICV gehört dazu. |
| „Tunnelmodus heißt verschlüsselt.“ | Der Modus sagt nur, wie viel eingepackt wird. Tunnel mit AH ist lesbar. |
| „Eine SA reicht für eine Verbindung.“ | Eine SA gilt für eine Richtung, man braucht zwei. |
| „Der SPI ist geheim.“ | Er steht lesbar im Paket und ist nur eine Nummer. Geheim ist der Schlüssel. |
| „IKEv2 verschlüsselt die Daten.“ | IKEv2 handelt Schlüssel aus, die Daten schützt ESP. |
| „VPN und IPsec sind dasselbe.“ | VPN ist der Zweck, IPsec eine mögliche Technik. |

---

## 14. PKI und Zertifikate

### 14.1 Trust-Center (PKI = Public Key Infrastructure)

| Rolle | Aufgabe |
|---|---|
| **Registration Authority (RA)** | prüft Identität, Antrag oder Domainkontrolle |
| **Certification Authority (CA)** | signiert und stellt Zertifikate aus |
| **Statusdienste** | veröffentlichen Sperrinformationen (**CRL** = Sperrliste, **OCSP** = Online-Statusabfrage) |
| **Geschützter Betrieb** | schützt die CA-Schlüssel (HSM), dokumentiert Verfahren, Audit-Trails, Richtlinien |

**Ausstellung eines Zertifikats in vier Schritten:**
1. **Schlüsselpaar beim Antragsteller.** Der private Schlüssel bleibt geschützt; der öffentliche kommt in den **CSR** (Certificate Signing Request).
2. **Prüfung des Antrags** durch die RA (Identität bzw. Domainkontrolle).
3. **Signatur durch die CA** mit ihrem privaten CA-Schlüssel: Sie bestätigt die geprüfte Bindung zwischen Identität und Schlüssel.
4. **Bereitstellung und Lebenszyklus:** installieren, rechtzeitig erneuern, bei Bedarf sperren.

### 14.2 Vertrauenskette

| Ebene | Wer bestätigt den Schlüssel? | Vertrauensbasis |
|---|---|---|
| **Root-CA** | explizit vertrauter **Trust Anchor** im Browser bzw. System | Aufnahme in den Vertrauensspeicher (Root Store) |
| **Intermediate-/Issuing-CA** | Signatur der Root-CA | öffentlicher Root-Schlüssel prüft die Signatur |
| **Serverzertifikat (Leaf)** | Signatur der Intermediate-CA | öffentlicher Intermediate-Schlüssel prüft die Signatur |

**Eine Selbstsignatur allein macht eine Root-CA nicht vertrauenswürdig.** Vertrauen entsteht erst durch die bewusste Aufnahme in den Root Store.

**Warum eine Issuing-CA?** Die Root-CA bleibt offline und geschützt. Wird die Issuing-CA kompromittiert, kann die Root-CA sie sperren und ersetzen, ohne dass alle Clients einen neuen Vertrauensanker brauchen.

### 14.3 Zertifikatsprüfung im Browser (4 Schritte)

1. **Name und Kette:** Die Domain passt zum **SAN** (Subject Alternative Name). Die Signaturen führen zu einem akzeptierten Trust Anchor.
2. **Zeit und Verwendungszweck:** Gültigkeitszeitraum, Algorithmen, **Key Usage** und CA-Regeln (Basic Constraints) passen.
3. **Status nach Policy:** Sperrinformationen über **CRL oder OCSP** berücksichtigen.
4. **Besitz des privaten Schlüssels:** Der Server weist ihn im **TLS-Handshake** kryptografisch nach.

Das Schloss-Symbol fasst diese Prüfungen zusammen. Es ist **keine Garantie** für die Seriosität der Seiteninhalte.

**Angriff über eine fremde Root-CA:** Mallory ersetzt das Serverzertifikat. Der Browser akzeptiert es nur, wenn er einer von Mallory kontrollierten CA vertraut, z. B. nach **Manipulation des Root Stores**. Genau so arbeiten TLS-Inspection-Proxys in Firmen (eigene Root-CA auf allen Clients verteilt).

**Welche Schlüssel stehen im Serverzertifikat?** Nur der **öffentliche** Serverschlüssel und die CA-Signatur. Ephemere DH-Schlüssel und Sitzungsschlüssel sind davon getrennt (Forward Secrecy).

### 14.4 Was steht in einem Zertifikat (X.509)?

**Inhaber** (Subject, Domainnamen im SAN) · **öffentlicher Schlüssel** · **Aussteller** (Issuer) · **Gültigkeitszeitraum** · erlaubte **Verwendung** (Key Usage) · Verweis auf **Sperrinformationen** · **Signatur der CA** über alle diese Daten. Der private Schlüssel steht **nie** im Zertifikat.

---

## 16a. Post-Quanten-Kryptografie (Kapitel 8)

*(Karnas, [Folien Kapitel 8](../10_Kapitel_8_Post_Quanten_Algorithmen.pdf). Laut Folie **keine Rechenaufgaben** in der Klausur.)*

### 16a.1 Warum überhaupt?

- **Post-Quanten-Algorithmen (PQA)** laufen auf **heutigen, klassischen Computern**, sollen aber Angriffen klassischer **und** künftiger Quantencomputer standhalten. Man braucht für sie keinen Quantencomputer.
- **Shor-Algorithmus:** löst Faktorisierung und diskreten Logarithmus effizient → bricht **RSA, Diffie-Hellman, ElGamal, ECC**.
- **Grover-Algorithmus:** beschleunigt die Schlüsselsuche nur quadratisch → symmetrische Verfahren und Hashes bleiben mit größeren Längen brauchbar (AES-256 behält etwa 128 Bit Sicherheit *(ergänzt)*).
- **„Harvest now, decrypt later“:** Angreifer speichern heute verschlüsselte Daten und entschlüsseln sie später. Deshalb eilt der **Schlüsselaustausch** bei Daten mit langer Schutzdauer. Signaturen sind davon anders betroffen: Eine Fälschung nützt erst ab dem Tag, an dem der Quantencomputer existiert; kritisch sind dort langlebige Signaturen wie Firmware-Schlüssel.

### 16a.2 Die zwei Standards (NIST, August 2024)

| | **ML-KEM** (FIPS 203, früher Kyber) | **ML-DSA** (FIPS 204, früher Dilithium) |
|---|---|---|
| Zweck | **gemeinsamen Schlüssel** herstellen | **digital signieren** |
| Ersetzt | RSA-/ECDH-Schlüsselaustausch | RSA-/ECDSA-Signaturen |
| Schutzziel | Vertraulichkeit | Integrität, Authentizität, Verbindlichkeit |
| Wer nutzt welchen Schlüssel? | Bob kapselt mit Alices **öffentlichem**, Alice entkapselt mit ihrem **privaten** Schlüssel | signiert wird mit dem **privaten**, geprüft mit dem **öffentlichen** Schlüssel |
| Beispiel | TLS-Verbindung | Software-Update |

### 16a.3 Das harte Problem: Learning with Errors (LWE)

- **Ohne Fehler leicht:** Ein lineares Gleichungssystem A · s = b (mod q) löst man mit dem Gauß-Verfahren.
- **Mit kleinen Fehlern schwer:** A · s **+ e** = b (mod q). Der kleine Fehler e schaukelt sich beim Eliminieren auf; s ist praktisch nicht mehr zu finden. Öffentlich sind (A, b), geheim sind s und e.
- LWE stammt von Regev (2005). ML-KEM und ML-DSA nutzen die strukturierte Variante **Module-LWE** mit kleineren Schlüsseln.
- **Alltagsbild:** Viele Zeugen nennen eine Rechnung, jeder verrechnet sich ein wenig. Wer das Geheimnis kennt, erkennt den kleinen Fehler und rundet ihn weg. Wer es nicht kennt, sieht nur Rauschen.

### 16a.4 Ablauf ML-KEM in eigenen Worten

1. **Schlüsselerzeugung (Alice):** öffentlicher Kapselungsschlüssel *ek*, geheimer Entkapselungsschlüssel *dk*. *ek* geht an Bob.
2. **Kapselung (Bob):** Bob wählt zufällig *m*, leitet daraus per Hash den gemeinsamen Schlüssel **K** ab und verpackt *m* mit *ek* zum Chiffrat **c**. Nur **c** wird gesendet.
3. **Entkapselung (Alice):** Alice gewinnt mit *dk* durch **Runden** *m′* zurück (die kleinen Fehler verschwinden) und leitet K′ = K ab.
4. **Kontrolle:** Alice kapselt *m′* erneut und vergleicht mit *c*. Passt es nicht, liefert das Verfahren einen **Ersatzschlüssel** statt einer Fehlermeldung. Ein Angreifer lernt so nichts aus manipulierten Chiffraten.

**Merke:** Der Schlüssel **K wird nie übertragen**. Danach verschlüsselt AES die Daten (**hybrides Prinzip** wie bei RSA). ML-KEM allein **authentisiert niemanden**; gegen einen Man-in-the-Middle braucht man zusätzlich Signaturen und Zertifikate.

### 16a.5 Quantencomputer: Stand und Einordnung

- **Physische Qubits** sind fehleranfällig. Durch **Fehlerkorrektur** bilden viele physische ein stabiles **logisches Qubit**. Für Shor zählt die Zahl der **logischen** Qubits (und wie viele Operationen fehlerfrei gelingen), nicht die beworbene physische Zahl.
- Herstellerziele auf der Folie: IonQ 2027 rund 10 000 physische / 800 logische, IBM Starling 2029 rund 10 000 / 200, IonQ 2029 rund 200 000 / 8 000. Das sind **Ankündigungen**; ein Datum für den Bruch von RSA lässt sich daraus nicht ableiten.
- Expertenumfrage (26 Befragte): **28–49 %** Wahrscheinlichkeit, dass RSA-2048 bis 2035 innerhalb von 24 Stunden gebrochen werden kann.

### 16a.6 Migration

| Termin (EU-Fahrplan laut Folie) | Ziel |
|---|---|
| Ende 2026 | Zuständigkeiten, **Krypto-Inventar**, Umstellung beginnen |
| Ende 2030 | Systeme mit **hohem** Risiko umgestellt, sichere Updates |
| Ende 2035 | mittleres Risiko fertig, geringes so weit wie möglich |

**Vorgehen:** Inventar (wo steckt RSA/ECC?) → nach Schutzdauer und Risiko priorisieren → **hybrid** umstellen (klassisch + PQ, damit eine Schwäche allein nicht reicht *(ergänzt)*) → **Krypto-Agilität**: Verfahren austauschbar halten.

**Herausforderungen bei Migration und Einsatz**
- **Überblick fehlt:** Viele Organisationen wissen nicht, wo überall Kryptografie steckt (Zertifikate, VPN, Firmware, Archive).
- **Größere Schlüssel und Signaturen** *(ergänzt)*: Ein ML-KEM-768-Schlüssel hat 1184 Byte, bei X25519 sind es 32. Eine ML-DSA-65-Signatur hat 3309 Byte, bei ECDSA P-256 sind es 64. Das belastet Protokolle, Chipkarten und kleine Geräte.
- **Alte und langlebige Geräte** *(ergänzt)*: Ohne sicheren Update-Weg lassen sie sich nicht umstellen.
- **Zusammenspiel** *(ergänzt)*: Beide Seiten müssen das neue Verfahren können, deshalb gibt es eine Übergangszeit mit Hybridbetrieb.
- **Junge Verfahren** *(ergänzt)*: Weniger Praxiserfahrung, Fehler in der Umsetzung und Seitenkanäle bleiben möglich.
- **Zeitdruck ohne festes Datum:** Wann RSA fällt, ist offen, mitgeschnitten wird schon heute.

**Beispiel Bitcoin:** Ist der öffentliche Schlüssel bekannt, könnte ein Quantencomputer Signaturen fälschen und fremde Guthaben ausgeben. Die Umstellung ist schwierig, weil ein dezentrales Netz sich einigen muss (Entwurf BIP 361; Soft Fork oder Hard Fork).

---

# Teil C: Angriffe und Pentest

## 17. Angriffsarten im Überblick

*(Krämer, Kapitel 3 und 4. Die Folien zeigen meist nur Titel und Bilder; die Erklärungen sind Standardwissen und hier ergänzt.)*

### 17.1 Denial of Service

| Angriff | Prinzip | Schutz |
|---|---|---|
| **DoS** | ein Angreifer überlastet einen Dienst bzw. bringt ihn zum Absturz | Patchen, Rate Limiting |
| **DDoS** | viele verteilte Systeme (Botnetz) greifen gleichzeitig an | Scrubbing-Dienst/CDN, Upstream-Filter |
| **SMURF** | ICMP-Echo-Requests an eine **Broadcast-Adresse** mit gefälschter Absender-IP = Opfer; alle Hosts antworten dem Opfer (Verstärkung) | Directed Broadcasts am Router verbieten |
| **DNS Amplification** | kleine DNS-Anfragen mit gefälschter Absender-IP = Opfer an **offene Resolver**; große Antworten gehen ans Opfer, Faktor bis ≈ 50–100× | offene Resolver schließen, Response Rate Limiting, **BCP 38** (Ingress-Filter gegen Spoofing bei den Providern) |
| **SYN Flooding** | viele TCP-SYN ohne abschließendes ACK → halboffene Verbindungen füllen die Warteschlange des Servers | **SYN-Cookies**, Timeouts, Firewall/Proxy |
| **LOIC** (Low Orbit Ion Cannon) | Werkzeug für freiwillige „Mitmach-DDoS“; sendet ohne Verschleierung → Teilnehmer leicht identifizierbar (IP-Adresse) | wie bei DDoS: Filterregeln nach Merkmalen der Anfragen, Rate Limiting, Provider einbinden |

**DDoS-Erpressung (Folien 386–387):** Drohmail mit Bitcoin-Forderung, oft ein kurzer Test-Angriff als Beweis, dann mehrere Wellen (Beispiele Fidor Bank und sipgate 2014). **Richtig reagieren:** nicht zahlen (Zahlung garantiert nichts und zieht weitere Forderungen an), Anzeige erstatten, Provider bzw. Scrubbing-Dienst einbinden, nach Merkmalen der Bot-Anfragen filtern, transparent kommunizieren, Beweise sichern.

**Strafrecht:** DDoS = Computersabotage nach **§ 303b Abs. 1 Nr. 2** (Daten in Nachteilszufügungsabsicht übermitteln), siehe Abschnitt 20.

### 17.2 Malware

| Typ | Merkmal |
|---|---|
| **Virus** | hängt sich an ein Wirtsprogramm/Dokument, verbreitet sich bei dessen Ausführung |
| **Wurm** | verbreitet sich **selbstständig** über Netzwerklücken (Morris, Slammer) |
| **Trojaner** | tarnt sich als nützliches Programm, enthält versteckte Schadfunktion |
| **Staatstrojaner** | Überwachungssoftware der Behörden (Quellen-TKÜ, Online-Durchsuchung); Zielkonflikt: Staat hält Lücken offen |
| **Ransomware** | verschlüsselt Daten und erpresst Lösegeld (Folienbeispiel **GoldenEye/Petya**: verschlüsselt MBR bzw. MFT); heute meist **Double Extortion** (vorher Daten stehlen) *(ergänzt)* |
| **Wiper** | zerstört Daten unwiederbringlich, ohne Lösegeldabsicht |
| **Backdoor** | versteckter Zugang unter Umgehung der Authentisierung |
| **Rootkit** | versteckt sich und andere Malware tief im System (Kernel, Bootloader) |

**Schutzmaßnahmen gegen Schadsoftware:** Updates zeitnah einspielen, Virenscanner/EDR, geringste Rechte, Makros sperren, Netz segmentieren, Awareness, **offline gehaltene und getestete Backups** (entscheidend gegen Ransomware) *(teils ergänzt)*.

**Folienbeispiel GoldenEye:** Bewerbungsmail an die **Personalabteilung**, korrekte Anrede, fehlerfreies Deutsch, harmloses PDF plus **Excel-Datei mit Schadcode**. Lehre: Gute Rechtschreibung ist kein Echtheitsmerkmal; Angreifer wählen eine Rolle, die Anhänge öffnen **muss**.

**DoS-Schutz laut Folie 385:** Pauschaler Schutz ist praktisch fast unmöglich. Gegen Lücken helfen Updates und Konfiguration, gegen reine Überlast Filterregeln, Aussperren **schon beim Uplink**, Zusammenarbeit mit Providern und zeitweises Overprovisioning. Dazu Anomalieerkennung und Warnungen (CERT) verfolgen.

### 17.3 Täuschung und Informationssuche

- **Google Dorks:** gezielte Suchoperatoren (`intitle:`, `filetype:`, `site:`, `inurl:`) finden offene Webcams, Dokumente, Konfigurationen. Passive Reconnaissance.
- **Hoax:** Falschwarnung bzw. Kettenbrief; Schaden durch Verunsicherung und Fehlhandlungen.
- **Spam:** unerwünschte Massenmail; Träger für Phishing und Malware.
- **Phishing:** gefälschte Mails/Seiten zum Abgreifen von Zugangsdaten; Spear-Phishing = gezielt. Prüfung über den **Mail-Header** (Received-Kette, Return-Path, SPF/DKIM/DMARC-Ergebnis).
- **Social Engineering (Kapitel 4):** Manipulation von Menschen, um an Informationen oder Zugang zu kommen. Angegriffen wird der Mensch, nicht die Technik.

| Einteilung (Folie 497) | Beispiele |
|---|---|
| **Passiv** (keine Interaktion) | Gespräche belauschen, **Shoulder Surfing**, **Dumpster Diving**, **Baiting** (präparierter USB-Stick) |
| **Aktiv** | **Pretexting** (Vorwand, z. B. „IT-Abteilung“), **Phishing**, Internet-Bekanntschaft |
| **Human-based** | ohne technische Hilfsmittel |
| **Computer-based** | mit technischen Hilfsmitteln |
| **Reverse Social Engineering** | das Opfer wendet sich **von selbst** an den Angreifer |

Weitere Formen: **Tailgating** (hinter Berechtigten durch die Tür), **Quid pro quo** (Gegenleistung), **Badge Surveillance**, **Diversion Theft**. **Phishing-Varianten:** Clone Phishing (Kopie einer echten Mail), Spear Phishing (personalisiert), **Whaling** (Führungskräfte), **CEO Fraud** (Überweisung), **Vishing** (Telefon), **Evil Twin** (falscher WLAN-Hotspot).

**Eigenschaften guter Social Engineers:** kommunizieren gut und unauffällig, beherrschen den Fachjargon, wirken vertrauenswürdig oder als Autorität; sind **geduldige Schauspieler**; sind sich „nicht zu gut“ (Müll durchsuchen, als Reinigungskraft auftreten).

**Gegenmaßnahmen:** *technisch:* Aktenvernichter, Sichtschutzfolie, Vereinzelungsanlage, USB-Ports sperren. *Organisatorisch:* Schulungen mit Übungen, klare Anweisungen (z. B. Auskünfte am Telefon, Rückruf), **Meldepflicht ohne Schuldzuweisung**. Awareness ist eine Daueraufgabe mit Erfolgskontrolle und kostet Budget, verhindert aber Schaden.

- **Physical Attack:** Angriff über physischen Zugang oder physikalische Effekte des Geräts, z. B. Zutritt zum Serverraum, manipulierte Hardware, Auslesen von Datenträgern, **Seitenkanäle** (Laufzeit, Stromverbrauch, Temperatur, Taktfrequenz). Die Folie verlinkt ein Paper zu einem solchen Hardware-Seitenkanal; Details sind hier *(ergänzt)*. Schutz: Zutrittskontrolle, Festplattenverschlüsselung, Secure Boot, Manipulationsschutz.

### 17.4 Mobile Code

Code, der aus dem Netz geladen und **beim Client ausgeführt** wird. **Grundproblem:** Fremder Code läuft auf dem eigenen Rechner. Entscheidend ist, wie stark er eingesperrt ist.

| Technik | Problem | Angriff | Schutz |
|---|---|---|---|
| **ActiveX** | läuft mit den Rechten des Benutzers, keine Sandbox; nur eine Signatur zeigt die Herkunft | Benutzer klickt „Zulassen“, der Code darf alles, was der Benutzer darf | nicht mehr einsetzen, blockieren |
| **JavaScript** | läuft in der Browser-Sandbox, darf aber alles auf der jeweiligen Seite | **XSS:** eingeschleustes Skript liest Sitzungsdaten oder ändert die Seite | Ausgaben bereinigen, Content Security Policy, Browser aktuell halten |
| **Adobe Flash** | Browser-Plugin mit vielen Speicherfehlern, 2020 eingestellt | präparierte Datei nutzt eine Lücke, **Drive-by-Download** | deinstallieren |
| **HTML5** | ersetzt Plugins, bringt aber mächtige Schnittstellen (Kamera, Standort, lokaler Speicher) | Fingerprinting über Canvas, Daten im lokalen Speicher per XSS auslesen | Berechtigungen einzeln erlauben, nichts Geheimes lokal speichern |

**Allgemein:** Sandbox, geringste Rechte, Updates, unnötige Plugins entfernen, nur vertrauenswürdige Quellen.

### 17.5 Systemnahe Angriffe

| Angriff | Prinzip | Schutz |
|---|---|---|
| **Buffer Overflow** | Eingabe länger als der Puffer überschreibt Nachbarspeicher, z. B. die **Rücksprungadresse** auf dem Stack | Längenprüfung, sichere Funktionen, Stack Canaries, **ASLR**, **DEP/NX** |
| **PassCrack** | Passwort-Hashes per Wörterbuch/Brute Force knacken | Salt + langsames Hashverfahren, lange Passwörter, MFA |
| **SQL Injection** | Eingabe verändert die Struktur einer SQL-Abfrage | Prepared Statements |
| **Sniffer** | Mitschneiden des Netzverkehrs; Klartextprotokolle (FTP, Telnet, HTTP) verraten Passwörter | Verschlüsselung (TLS, SSH), Switch, Port Security |
| **Portscan** | offene Ports und Dienste ermitteln | Firewall, nur nötige Dienste, IDS |

**C-Code: Wo ist das Problem?** C prüft Feldgrenzen nicht. `strcpy(puffer, eingabe)` kopiert, bis ein Nullbyte kommt, egal wie groß der Puffer ist. Liegt dahinter die Rücksprungadresse, springt das Programm nach dem Funktionsende dorthin, wo der Angreifer will. Besser: `snprintf` mit Längenangabe, Eingabelänge prüfen, speichersichere Sprachen.

**MITRE ATT&CK Enterprise:** öffentlich gepflegte **Wissensmatrix** realer Angriffe. Spalten = **Taktiken** (das *Warum*: Initial Access, Execution, Persistence, Privilege Escalation, Credential Access, Lateral Movement, Exfiltration, Impact …), Zellen = **Techniken** (das *Wie*, z. B. Phishing). Nutzen: gemeinsame Sprache, Lücken in der Erkennung finden, Red-Team-Übungen planen. Unterschied zu CVSS: ATT&CK beschreibt **Verhalten von Angreifern**, CVSS bewertet **eine Schwachstelle**.

**Proaktiver Portscan (Folien 454–455):** Man scannt das **eigene** Netz regelmäßig, von **innen und außen**, legt Ergebnisse in einer Datenbank ab und meldet **Änderungen** (Delta). So fallen neue offene Ports auf, bevor ein Angreifer sie findet. Der Blick von außen zeigt, was die Firewall wirklich durchlässt.

### 17.6 CVSS (Common Vulnerability Scoring System)

- **Base-Score** = technische Schwere, unabhängig von Zeit und Umgebung. Metriken: Attack Vector (Network/Adjacent/Local/Physical), Attack Complexity, Privileges Required, User Interaction, Scope, Auswirkung auf C/I/A.
- **Drei Gruppen (Folie 469):** **Base** (unveränderlich), **Temporal** (zeitabhängig, z. B. Exploit verfügbar), **Environmental** (eigene Umgebung). Hauptziel ist die **Priorisierung**.
- **Skala:** None 0,0 · Low 0,1–3,9 · Medium 4,0–6,9 · High 7,0–8,9 · **Critical 9,0–10,0**.
- **Grenze:** kennt die eigene Umgebung nicht (Erreichbarkeit, Kritikalität) und nicht, ob ein Exploit öffentlich/aktiv ausgenutzt wird (Temporal/Threat-Metriken, CISA-KEV, EPSS). Priorisieren nach Risiko im eigenen Kontext.

---

## 18. Pentesting

### 18.1 Definition und Rahmen

> **Pentest (Folie):** Beauftragte Expert*innen decken in einem **festgelegten Testgegenstand** innerhalb eines **festgelegten Zeitfensters** Schwachstellen und Sicherheitsdefizite auf, um Sicherheitsrisiken proaktiv zu identifizieren, zu bewerten und anschließend beheben zu können.

Umfeld: Jobs (Zertifikate **OSCP** von OffSec, **PNPT** von TCM Security), **Bug Bounty** (HackerOne), **Selling Exploits**.

> **Bug Bounty vs. Exploit-Verkauf:** Beim Bug Bounty geht der Fund an den **Hersteller**, der die Lücke schließt und eine Prämie zahlt. Exploit-Händler (Folienbeispiel Zerodium) zahlen für unbekannte Lücken oft deutlich mehr, geben sie aber an Kunden wie Behörden weiter. Die Lücke bleibt dann für alle offen. Das ist der ethische Konflikt *(Bewertung ergänzt)*.

**Vor dem Pentest:**
1. **Auftrag:** Leistungen, Vergütung, Gewährleistung. **Wichtig: Haftungsbegrenzung bei Ausfällen.**
2. **Letter of Authorization:** **wichtigstes Dokument.** Ohne Zustimmung des Berechtigten kann der Pentest unter **§§ 202a ff. und 303b StGB** fallen.
3. **Scope und Rules of Engagement:** welche Systeme unter welchen Voraussetzungen angegriffen werden dürfen (Zeitfenster, Tabus wie DoS oder Social Engineering, Notfallkontakte).

**Phasen:** Auftrag → **Reconnaissance** → **Scanning & Enumeration** → **Gaining Access** (Foothold) → **Privilege Escalation** / Post-Exploitation / Lateral Movement → **Reporting** mit Empfehlungen.

### 18.2 Reconnaissance

- **Passiv:** öffentliche Quellen, kein Kontakt zum Ziel: soziale Netzwerke, **Google Dorks**, **dnsdumpster** (Subdomains, DNS-Einträge), Reverse Image Search, **EXIF**-Daten, öffentliche Passwortlisten, Geolokalisierung, sehr aufwendig: **Sock Puppets** (Fake-Profile).
- **Aktiv:** direkte Abfrage am Ziel; genauer, aber **erkennbar** und **nur mit Autorisierung**.

### 18.3 Scanning und Enumeration

**Wichtigste und meist zeitaufwendigste Phase. Sie wird nach jedem neuen Zugriff wiederholt.**

| Werkzeug | Zweck | Hinweis |
|---|---|---|
| **nmap** | Network Sweep, Portscan, Dienst-/OS-Erkennung | `-sn` (Host-Sweep), Standard = Top 1000 TCP, `-p-` (alle 65.535), `-sV` (Versionen), `-O` (OS), `-A` (alles) |
| **NSE** (Nmap Scripting Engine) | Skripte in Kategorien (auth, brute, discovery, exploit, safe, **vuln** …) unter `/usr/share/nmap/scripts/` | z. B. SMB-, HTTP-, FTP-Anon-Skripte |
| **Wappalyzer / whatweb** | Webtechnologien erkennen (Server, CMS, Frameworks) | — |
| **dirbuster / ffuf** | Directory Brute Force: versteckte Pfade per Wortliste | Wortlisten unter `/usr/share/wordlists/` |
| **WPScan** | WordPress-Scanner (Plugins, Themes) | — |
| **Burp Suite** | Proxy für Web-Pentests (Anfragen abfangen, ändern, wiederholen) | Community Edition gratis |
| **enum4linux / smbmap** | SMB-Freigaben (Port 445), Null-Login | — |
| **nbtscan** | NetBIOS (Ports 137–139): Rechnernamen, Domäne, Benutzer | — |
| **Nessus** | Schwachstellenscanner („Fire-and-Forget“), Essentials kostenlos | — |
| **BloodHound + SharpHound** | AD-Enumeration als Graph, zeigt Angriffspfade bis zum Domain Admin | — |

**nmap-Portzustände:** open, closed, filtered (Firewall), unfiltered (ACK-Scan), open|filtered (UDP/FIN/NULL/Xmas), closed|filtered (Idle-Scan).

**Wortlisten:** `dirb/big.txt` (Verzeichnisse), **rockyou.txt** (≈ 14 Mio. echte Passwörter aus dem RockYou-Leak 2009).

**Lokale Enumeration nach dem Zugriff:** Linux `whoami; id; sudo -l; cat /etc/passwd; find / -perm -4000` (SUID); Windows `whoami /all; systeminfo; net user /domain`.

### 18.4 Gaining Access: Web-Schwachstellen

| Schwachstelle | Prinzip | Schutz |
|---|---|---|
| **Directory Traversal** | ungeprüfte Pfadangabe liest fremde Dateien (`../../../../etc/passwd`; Windows `win.ini`) | Pfad normalisieren, Allowlist |
| **LFI** (Local File Inclusion) | lokale Datei wird eingebunden und **ausgeführt**; mit Upload → **RCE** | keine Nutzereingabe in include, Allowlist |
| **RFI** (Remote File Inclusion) | Server lädt Code von einer fremden URL (PHP nur mit `allow_url_include`) | Einstellung aus (Standard) |
| **File Upload** | Server-Skript wird hochgeladen und im Web-Root ausgeführt → **Webshell** | Typ serverseitig prüfen, außerhalb des Web-Roots, nicht ausführbar |
| **Command Injection** | Eingabe landet in einem Systembefehl (`…;whoami`) | keine Shell, API mit Argumentliste, Allowlist |
| **XSS** | ungeprüfte Eingabe bringt fremdes JavaScript in die Seite; **stored** trifft jeden Besucher, **reflected** nur den Aufrufenden | Output-Encoding, CSP, HttpOnly-Cookies |
| **SQL Injection** | Eingabe verändert die Query. **Inband** (Fehler sichtbar), **Boolean-** und **Time-based Blind**. `' OR 1=1 -- ` kommentiert die Passwortprüfung aus | **Prepared Statements**; automatisiert per **sqlmap** |
| **Brute Force / Password Spraying** | viele Kombinationen bzw. **ein** Passwort gegen viele Konten (hydra, ffuf) | Sperren, Rate Limiting, **MFA** |
| **IDOR** | Objekt-ID ohne Berechtigungsprüfung (`rechnung?id=123` → 124) | serverseitige Autorisierung bei jedem Zugriff |

**Wie eine Web-Applikation funktioniert:** Browser sendet HTTP-Request → Webserver/Anwendung verarbeitet Parameter → fragt ggf. die Datenbank → Antwort als HTML/JSON → Browser führt JavaScript aus. Jede Stelle, an der Nutzereingaben in eine andere Sprache übergehen (SQL, Shell, Dateipfad, HTML), ist eine mögliche Injection. **Validierung vs. Bereinigung** siehe [5.7](#57-entwicklung-sicherer-software-ssdlc).

**SQL-Injection-Arten in eigenen Worten:** *In-Band:* Das Ergebnis oder die Fehlermeldung erscheint direkt auf der Seite. *Boolean-Based:* Man stellt Ja/Nein-Fragen und beobachtet, ob sich die Seite ändert. *Time-Based:* Es ändert sich nichts Sichtbares, man lässt die Datenbank bei „ja“ einige Sekunden warten und misst die Zeit.

**Brute Force vs. Password Spraying:** *Brute Force:* viele Passwörter gegen **ein** Konto, die Kontosperre greift. *Spraying:* **ein** häufiges Passwort gegen **viele** Konten, pro Konto nur ein Fehlversuch, die Sperre greift nicht. Schutz: MFA, Sperrlisten für schwache Passwörter, Erkennung über Konten hinweg.

### 18.5 Shells und Dateitransfer

- **Bind Shell:** Das Opfer öffnet einen Port, der Angreifer verbindet sich.
- **Reverse Shell:** Das Opfer verbindet sich **ausgehend** zum Listener des Angreifers. Funktioniert öfter, weil Firewalls/NAT eingehend blockieren, ausgehend aber erlauben. Abwehr: **Egress-Filterung**.
- Payloads mit **msfvenom**/Metasploit, Listener mit netcat; für dumme Shells ein **TTY-Upgrade** (`python -c 'import pty; pty.spawn("/bin/bash")'`). Dateitransfer über `python -m http.server` + curl/`Invoke-WebRequest` oder SMB (impacket).

### 18.6 Exploits und Frameworks

- **Public Exploits:** Exploit-DB (`searchsploit`), Packet Storm, GitHub, **Write-ups**.
- **Metasploit:** Module **Exploits**, **Payloads** (Singles / **Stagers** bauen Verbindung auf / **Stages** werden nachgeladen), **Auxiliary**, **Encoders**, **Evasion**, **Post**, **NOPs**. **Meterpreter** = erweiterbarer Post-Exploitation-Payload.
- **LOLBAS** (Living Off The Land): nur **systemeigene Bordmittel** (certutil, PowerShell …) statt lauter Fremdtools → weniger Spuren.

### 18.7 Privilege Escalation

**Ziel:** vom eingeschränkten Dienstkonto (z. B. `www-data`) zu **root** (UID 0) bzw. **SYSTEM**/Administrator. Ausnutzen von Fehlkonfigurationen. Sammlung bekannter Ausbruchswege: **GTFOBins** (Linux).

| Linux | Windows |
|---|---|
| **Capabilities** (`getcap -r /`): zerlegen root-Rechte; `cap_setuid` auf Python = faktisch root | **DLL Hijacking**: DLL-Suchreihenfolge ausnutzen (Anwendungsverzeichnis zuerst, dann System32, …, PATH) |
| **Cron Jobs** (`/etc/cron*`, `crontab -l`): beschreibbares Skript, das als root läuft | **Scheduled Tasks** (`schtasks /query`): wer führt aus, welche Trigger? |
| **Kernel-Exploits** (`uname -r`): „last resort“, kann das System crashen | **Exploits** für installierte Software/fehlende Patches |
| **Password Hunting** (`env`, `.bashrc`, `grep -rniI password`) | **Password Hunting** (`*.kdbx`, `*.txt`, History) |
| **Services** (beschreibbare `.service`-Dateien/ExecStart) | **Service Binary Hijacking** (`icacls`: F/M/RX/R/W) |
| **SUID-Bit** (`find / -perm -4000`): Datei läuft mit den Rechten des Eigentümers | **Unquoted Service Paths**: `C:\Program Files\My App\…` ohne Anführungszeichen → Windows probiert `C:\Program.exe` zuerst |
| sudo (`sudo -l`): erlaubtes vi/less/find → Root-Shell (GTFOBins) | Token Impersonation (`whoami /priv`): SeImpersonate, SeBackup (SAM/ntds.dit sichern), SeDebug, SeRestore, SeTakeOwnership, SeLoadDriver |
| automatisch: **linPEAS**, LinEnum, unix-privesc-check | automatisch: **winPEAS**, PowerUp |

**Fünf Begriffe, die du erklären können musst:**
- **Daemon/Service (Linux):** Hintergrunddienst ohne Benutzerinteraktion, meist beim Start geladen (verwaltet von systemd). Viele laufen mit hohen Rechten. Ist die Unit-Datei oder das Programm hinter `ExecStart` für normale Benutzer beschreibbar, läuft fremder Code mit den Rechten des Dienstes.
- **Windows Task Scheduler:** Gegenstück zu cron. Führt Aufgaben zeit- oder **ereignisgesteuert** aus. Prüffragen: Unter welchem Benutzer läuft die Aufgabe, welche Trigger hat sie, ist das gestartete Programm manipulierbar?
- **Access Token (Windows):** „Ausweis“ eines Prozesses mit Benutzer und Rechten. Windows prüft ihn bei jedem Zugriff, ohne erneut nach dem Passwort zu fragen. Darf ein Dienst Tokens anderer imitieren (*SeImpersonate*), kann ein übernommener Dienst fremde, höhere Rechte annehmen.
- **DLL Hijacking:** Programme laden DLLs nach fester Suchreihenfolge. Liegt eine präparierte DLL an einem früher durchsuchten, beschreibbaren Ort, wird sie mit den Rechten des Programms geladen.
- **SUID vs. Capabilities:** SUID gibt dem Programm **alle** Rechte des Eigentümers. Capabilities geben nur **einzelne** root-Fähigkeiten. Beides ist nur so sicher wie das Programm, das sie bekommt.

**Schutz gegen fast alle Wege:** geringste Rechte, Schreibrechte auf Dienste und Skripte prüfen, patchen, keine Passwörter in Dateien.

### 18.8 Credential Access und Active Directory

**Credential Dumping** = Auslesen gespeicherter Zugangsdaten **nach** Erlangen von root-/Administratorrechten. Es dient dem Weiterkommen im Netz (Lateral Movement), nicht dem ersten Zugriff.

**Wo die Passwörter liegen:**
- Linux: Benutzer in `/etc/passwd` (für alle lesbar), Hashes in `/etc/shadow` (nur root). `$6$` = SHA-512, `$y$` = yescrypt.
- Windows: lokale Konten als **NTLM-Hash** in der **SAM**; angemeldete Sitzungen und Kerberos-Tickets im Speicher des **LSASS**-Prozesses. Auslesen mit **mimikatz** (braucht SYSTEM-Rechte).
- **Hash knacken:** nicht zurückrechenbar; Kandidaten hashen und vergleichen. **hashcat** mit Modus (z. B. NTLM = 1000, AS-REP = 18200), Wortliste (rockyou.txt) und Regeln. Identifizieren mit `hashid`. GPUs beschleunigen enorm. Schutz: Salt + langsames Verfahren (Argon2, bcrypt).

**Hashcat Benchmark** misst, wie viele Kandidaten pro Sekunde die eigene Hardware je Hashverfahren schafft. Schnelle Verfahren wie NTLM erlauben ein Vielfaches der Versuche von bcrypt. Daran sieht man, warum für Passwörter **langsame** Verfahren nötig sind.

**John the Ripper** ist die klassische, meist CPU-basierte Alternative zu hashcat und erkennt viele Hashformate selbst. **Rule-Based Attack:** Regeln wandeln Wörter ab, wie es Menschen tun (`sommer` → `Sommer2026!`). Das trifft echte Passwörter viel schneller als reines Durchprobieren.

**Kerberos in fünf Sätzen:** (1) Der Client beweist dem **KDC** auf dem Domain Controller mit einem verschlüsselten Zeitstempel, dass er das Passwort kennt (**Pre-Authentication**). (2) Er bekommt ein **TGT** (Ticket Granting Ticket), das mit dem Schlüssel des Kontos **krbtgt** geschützt ist. (3) Mit dem TGT fordert er **Service-Tickets** für einzelne Dienste an. (4) Der Dienst prüft das Ticket, das Passwort geht nie durchs Netz. (5) Fehlt die Pre-Authentication → **AS-REP Roasting**; ist der krbtgt-Schlüssel gestohlen → **Golden Ticket**.

**Active Directory:** zentraler Verzeichnisdienst; der **Domain Controller (DC)** verwaltet alle Objekte. Anmeldung per **NTLM** (hash-basiert) oder **Kerberos** (ticket-basiert). Die Datenbank **ntds.dit** auf dem DC enthält die NTLM-Hashes aller Domänenkonten und den Schlüssel des Kontos **krbtgt** — das wertvollste Ziel.

| Angriff | Kern | Gegenmaßnahme |
|---|---|---|
| **Pass-the-Hash (PtH)** | Anmeldung mit dem NTLM-Hash statt Klartext; der Hash ist passwortäquivalent. Braucht SMB (445), ADMIN$, lokale Adminrechte. | NTLM einschränken, **LAPS** (eindeutige lokale Passwörter), Credential Guard, Admin-Tiering |
| **AS-REP Roasting** | Bei einem Konto **ohne Kerberos-Pre-Authentication** liefert das KDC eine mit dem Passwort-Hash verschlüsselte AS-REP, die **offline** geknackt wird (hashcat 18200). | Pre-Auth für alle Konten erzwingen, starke Passwörter |
| **DCSync / ntds.dit-Dump** | mit hohen Rechten alle Domänen-Hashes extrahieren (SeBackupPrivilege + Shadow Copy; `impacket-secretsdump`) | DC schützen (Tier 0), Replikationsrechte einschränken |
| **Golden Ticket** | Mit dem **krbtgt**-Hash fälscht der Angreifer beliebige, lange gültige TGTs → Zugriff auf alles. | **krbtgt-Passwort zweimal zurücksetzen**, Domänenadmins minimieren |

Zugriff per `evil-winrm` (Port 5985), `xfreerdp` (3389), SMB/psexec (445).

---

# Teil D: Recht und Compliance

> **Hinweis zum Stand:** Dieser Teil folgt den Rechtsfolien (Kapitel 5). Gesetze ändern sich laufend. **§ 205 StGB** wurde zuletzt **2026** neu gefasst. **In der Klausur die Folienversion nennen**, eine bekannte Abweichung darf man als Zusatz ergänzen. Maßgeblich ist am Prüfungstag der aktuelle Text auf gesetze-im-internet.de.

## 20. Strafrecht: §§ 202a–202d, 303a–303c StGB

### 20.1 Antrags- vs. Offizialdelikt

- **Antragsdelikt:** Die Tat wird nur auf **Strafantrag** des Verletzten verfolgt (§ 77 StGB).
- **Offizialdelikt:** Die Staatsanwaltschaft verfolgt **von Amts wegen**.
- **Relatives** Antragsdelikt: wird auch ohne Antrag verfolgt, wenn ein **besonderes öffentliches Interesse** besteht.

| Norm | Delikttyp | Antragsgrundlage |
|---|---|---|
| § 202a, § 202b | Antragsdelikt | § 205 StGB |
| § 202c | **Offizialdelikt** (fehlt in § 205) | — |
| § 303a, § 303b Abs. 1–3 | (relatives) Antragsdelikt | § 303c StGB |
| § 303b (besonders schwere Fälle) | von Amts wegen (öffentliches Interesse) | — |

### 20.2 Die Computerdelikte im Einzelnen

| § | Tatbestand | Entscheidendes Merkmal | Strafrahmen (Folie) | Versuch strafbar? |
|---|---|---|---|---|
| **§ 202a** Ausspähen von Daten | sich **unbefugt Zugang** zu besonders gesicherten, nicht für einen bestimmten Daten verschaffen, unter **Überwindung der Zugangssicherung** | schon ein (schwaches) Standardpasswort ist eine Zugangssicherung | bis **3 Jahre** oder Geldstrafe | **nein** |
| **§ 202b** Abfangen von Daten | Daten aus einer **nichtöffentlichen Übermittlung** mit **technischen Mitteln** abfangen (Sniffer) | **keine** Zugangssicherung nötig — das ist der Unterschied zu § 202a | bis 2 Jahre oder Geldstrafe | nein |
| **§ 202c** Vorbereiten (Hacker-Paragraph) | Passwörter/Codes oder **Programme, deren Zweck** eine Tat nach §§ 202a/b ist, herstellen, verschaffen, verkaufen, verbreiten | **Dual-Use-Problem**: siehe unten | bis **1 Jahr** oder Geldstrafe (mit § 149 Abs. 2/3: tätige Reue) | **nein** |
| **§ 202d** Datenhehlerei | rechtswidrig erlangte Daten verschaffen, überlassen, verbreiten | Handel mit erbeuteten Daten | bis 3 Jahre | **nein** |
| **§ 303a** Datenveränderung | Daten löschen, unterdrücken, unbrauchbar machen, verändern | z. B. Ransomware-Verschlüsselung (Daten werden unterdrückt) | bis **2 Jahre** oder Geldstrafe | **ja** (Abs. 2) |
| **§ 303b** Computersabotage | eine Datenverarbeitung von **wesentlicher Bedeutung** erheblich stören | siehe Absätze unten | gestuft | **ja** (Abs. 3) |

**§ 303b im Detail:**
- **Abs. 1:** Störung durch Nr. 1 (Tat nach § 303a), **Nr. 2** (Daten in **Nachteilszufügungsabsicht** eingeben/übermitteln — z. B. DDoS), Nr. 3 (Hardware zerstören/unbrauchbar machen). → bis **3 Jahre**.
- **Abs. 2:** betrifft **fremden Betrieb, Unternehmen oder Behörde** → bis **5 Jahre**.
- **Abs. 4:** **besonders schwerer Fall** → **6 Monate bis 10 Jahre**:
  1. Vermögensverlust großen Ausmaßes,
  2. gewerbsmäßig oder als **Bande**,
  3. Beeinträchtigung der **Versorgung der Bevölkerung** mit lebenswichtigen Gütern/Dienstleistungen oder der Sicherheit der Bundesrepublik.

**§ 202a Datenbegriff (Abs. 2):** nur Daten, die **elektronisch, magnetisch oder sonst nicht unmittelbar wahrnehmbar** gespeichert/übermittelt werden.

### 20.3 Dual-Use und der „Hacker-Paragraph“ § 202c

- § 202c erfasst nur Programme, **deren Zweck** die Begehung einer Straftat ist, und nur mit **Vorbereitungsabsicht**.
- Der **Rechtsausschuss des Bundestags** stellte klar: Der **gutwillige** Umgang von IT-Sicherheitsexperten mit Dual-Use-Tools (nmap, Metasploit …) fällt nicht darunter.
- Das **BVerfG** nahm 2009 Verfassungsbeschwerden gegen § 202c **nicht** an.
- Es bleibt **Rechtsunsicherheit** → **EICAR-Empfehlung: Sorgfalt, Dokumentation, Einwilligung** (Letter of Authorization). Ein beauftragter Pentest ist mit Einwilligung **nicht „unbefugt“**.
- Für die Vorbereitung von §§ 303a/303b gilt § 202c entsprechend (§ 303a Abs. 3, § 303b Abs. 5).

### 20.4 Weitere relevante Normen

- **§ 263a Computerbetrug:** Datenverarbeitungsvorgang mit unlauteren Mitteln beeinflussen, um einen **Vermögensvorteil** zu erlangen, z. B. Phishing zur Bereicherung. Geschützt ist vor allem das **Vermögen**.
- **§ 404 AktG:** Vorstand, Aufsichtsrat, Prüfer usw. offenbaren unbefugt ein **Betriebsgeheimnis**.
- **§ 42 BDSG:** unberechtigte **gewerbsmäßige** Übermittlung nicht allgemein zugänglicher personenbezogener Daten.
- **§§ 23, 4 GeschGehG:** Schutz von **Geschäftsgeheimnissen** (Ausspähen, Offenlegen).
- **Art. 83 DSGVO:** Bußgeld bis **20 Mio. € oder 4 % des weltweiten Jahresumsatzes**. Abs. 2 nennt die Kriterien für die Höhe; **lit. c** fragt, welche Maßnahmen der Verantwortliche ergriffen hat, **um den Schaden der Betroffenen zu mindern**. Gutes Incident Management senkt also das Bußgeld.

### 20.5 Wer ist strafrechtlich verantwortlich? *(Folien 176–183)*

- **Nur natürliche Personen** können sich strafbar machen; ein Unternehmensstrafrecht gibt es in Deutschland nicht. Das **Unternehmen** kann aber eine Geldbuße nach dem Ordnungswidrigkeitengesetz treffen.
- **Geschäftsleitung:** Grundsatz der **Allzuständigkeit und Generalverantwortung**. Aufgaben dürfen verteilt werden, eine **Überwachungspflicht** bleibt immer.
- **Strafbarkeit durch Unterlassen:** Gibt es konkrete Anhaltspunkte für eine Gefahr, kann aus der Überwachungspflicht eine **Garantenstellung** folgen. Wer dann nichts tut, kann sich strafbar machen, z. B. wenn wegen unzureichender IT-Sicherheit Geheimnisse offenbar werden.

---

## 21. Informationelle Selbstbestimmung und DSGVO

### 21.1 Informationelle Selbstbestimmung

- **Recht, selbst über Preisgabe und Verwendung der eigenen personenbezogenen Daten zu bestimmen.**
- Herkunft: **Volkszählungsurteil des BVerfG 1983**, als Ausprägung des allgemeinen Persönlichkeitsrechts aus **Art. 2 Abs. 1 i. V. m. Art. 1 Abs. 1 GG**. Der Begriff geht auf das Gutachten von **Steinmüller/Lutterbeck (1971)** zurück.
- **Kernidee:** Wer nicht weiß, was über ihn erfasst wird, passt aus Vorsicht sein Verhalten an → Einschränkung der Handlungsfreiheit und der Demokratie.
- **Personenbezug:** Rückschluss auf eine Einzelperson möglich (Name, Matrikelnummer, E-Mail, Kontonummer, ggf. IP-Adresse).

### 21.2 DSGVO: Grundsätze und Prinzip

- **Verbot mit Erlaubnisvorbehalt:** Verarbeitung nur mit gesetzlicher Erlaubnis oder **Einwilligung** (informed consent).
- **Art. 5 – Grundsätze:**
  - Rechtmäßigkeit, Treu und Glauben, Transparenz (1a)
  - **Zweckbindung** (1b)
  - **Datenminimierung** (1c)
  - Richtigkeit (1d)
  - **Speicherbegrenzung** (1e)
  - Integrität und Vertraulichkeit/Sicherheit (1f)
  - **Rechenschaftspflicht** (Abs. 2)

### 21.3 DSGVO: Pflichten und Rechte

| Artikel | Inhalt |
|---|---|
| **Art. 25** | **Privacy by Design / by Default**: datenschutzfreundliche Technikgestaltung und Voreinstellungen |
| **Art. 30** | Verzeichnis der Verarbeitungstätigkeiten |
| **Art. 32** | **technische und organisatorische Maßnahmen (TOM)** nach **Stand der Technik**: Pseudonymisierung, Verschlüsselung, C/I/A + Belastbarkeit, rasche Wiederherstellung, regelmäßige Überprüfung |
| **Art. 33** | **Meldung an die Aufsichtsbehörde** binnen **72 Stunden** nach Bekanntwerden einer Verletzung |
| **Art. 34** | **Benachrichtigung der Betroffenen** bei **hohem Risiko**, unverzüglich und in klarer Sprache |
| **Art. 15 i. V. m. Art. 12** | **Auskunftsrecht**: unverzüglich, in jedem Fall innerhalb **eines Monats** |
| **Art. 42** | Datenschutz-Zertifizierung |

**Verstehen statt Artikel lernen (Folien 530–538):**
- **Wie kommen Daten ins Netz?** Durch Betroffene selbst, bewusst (Profile) oder unbewusst (Metadaten, Mail-Archive), durch Freunde, Schule, Vereine, Arbeitgeber.
- **Gefahren:** Verknüpfung verschiedener Quellen, **Profilbildung**, kaum rückholbar, Zweck wird per AGB nachträglich angepasst.
- **Wer hat personenbezogene Daten?** Öffentliche Stellen (Gemeinden, Polizei, Hochschulen) und Unternehmen (Versicherungen, Banken, Schufa, Telekommunikation, Händler, Internetdienste).
- **Wer kontrolliert?** Extern die **Aufsichtsbehörden** der Länder, intern der **Datenschutzbeauftragte**: weisungsfrei, der Leitung direkt unterstellt, beratend, ohne Vetorecht.
- **Inhalt der Meldung an die Aufsicht:** Art der Verletzung, Kontakt des Datenschutzbeauftragten, wahrscheinliche Folgen, ergriffene Maßnahmen.
- **Auskunft umfasst:** ob Daten verarbeitet werden, welche, wofür, an wen sie gehen, wie lange gespeichert wird, Rechte auf Berichtigung, Löschung und Beschwerde.
- **Geltung:** unmittelbar in allen Mitgliedstaaten, auch für Firmen außerhalb der EU, die hier Dienste anbieten.

Weitere Betroffenenrechte: Berichtigung, **Löschung** („Recht auf Vergessenwerden“), Datenübertragbarkeit.

---

## 22. IT-Sicherheitsgesetz und KRITIS

### 22.1 IT-Sicherheitsgesetz (IT-SiG / BSIG)

- **Seit 07/2015**, Bußgelder laut Folie bis **100.000 €** (mit **IT-SiG 2.0 von 2021** deutlich erhöht).
- Wichtige Punkte (laut Folie):
  - Web-Betreiber (z. B. Online-Shops) müssen Kundendaten **nach Stand der Technik** schützen.
  - Provider müssen auf Botnet-Infektionen hinweisen; freiwillige Speicherung von **Verkehrsdaten 3 Tage bis 6 Monate** zur Störungsabwehr.
  - Betreiber **kritischer Infrastrukturen (KRITIS)** (AKW, TK, erweitert auf Banken, Krankenhäuser …) müssen **erhebliche IT-Sicherheitsvorfälle an das BSI melden**.
  - Die Rolle des **BSI** wird gestärkt (Anordnungsbefugnis gegenüber Herstellern, z. B. für Patches).

**ITSiG 2.0 (Mai 2021), wichtigste Neuerungen laut Folien 184–190:**
1. **Mehr Befugnisse für das BSI**, bis zur Untersagung des Einsatzes kritischer Komponenten und zu Mindeststandards für den Bund.
2. **Größerer Kreis:** neuer KRITIS-Sektor **Siedlungsabfallentsorgung** und **Unternehmen im besonderen öffentlichen Interesse** (Rüstung, Unternehmen mit hoher wirtschaftlicher Bedeutung samt wesentlicher Zulieferer, Betriebe mit gefährlichen Stoffen).
3. **Absicherung nach Stand der Technik**, verhältnismäßig zu den Folgen eines Ausfalls. Indizien: Grundschutz-Bausteine oder ISO-Zertifizierung.
4. **KRITIS:** Nachweis **alle zwei Jahre**, erhebliche Störungen **unverzüglich** melden.
5. **Kritische Komponenten** müssen dem BSI angezeigt werden.

> *(ergänzt)* Seit Dezember 2025 setzt das NIS-2-Umsetzungsgesetz die Richtlinie in Deutschland um und hat das BSI-Gesetz neu gefasst. Die Paragraphennummern auf den Folien (§§ 8a, 8b …) gehören zur alten Fassung. Für die Klausur zählt der Inhalt, nicht die Nummer.

---

## 23. Sorgfaltspflichten und Haftung (AktG, GmbHG, Arbeitnehmer)

### 23.1 Organpflichten

- **Allgemeine Sorgfaltspflicht und Risikovorsorge:** **§§ 76, 91 Abs. 2, 93 Abs. 1 AktG**. § 91 Abs. 2 verlangt ein **Überwachungs- bzw. Risikofrüherkennungssystem** für bestandsgefährdende Entwicklungen — dazu zählen unzureichend geschützte IT-Systeme. Für die GmbH gilt der vergleichbare Maßstab aus **§ 43 Abs. 1 GmbHG**.
- Maßnahmen sind zu dokumentieren (Risikohandbuch).

### 23.2 Haftung

- **§ 93 Abs. 2 S. 1 AktG** bzw. **§ 43 Abs. 2 GmbHG:** Organmitglieder haften **gesamtschuldnerisch** für schuldhafte Pflichtverstöße (z. B. fehlender Notfallvorsorgeplan, unzureichende Datensicherung).
- **Beweislastumkehr:** Der Vorstand muss beweisen, dass er **sorgfältig** gehandelt hat (Exkulpation).
  - > **Folienfehler:** Die Folie nennt „§ 93 **Abs. 1** S. 2 AktG“. Die Beweislastregel steht aber in **§ 93 Abs. 2 S. 2 AktG**. **Abs. 1 S. 2** ist die **Business Judgment Rule** (unternehmerische Ermessensentscheidung bei angemessener Information).
- **Neubürger-Urteil** (LG München I, 2013): Ein Vorstand genügt seiner Legalitätspflicht nur mit einer auf Schadensprävention angelegten **Compliance-Organisation**.

### 23.3 Entlastung durch Delegation

- **Delegation** an Ressorts/CIO mit klarer, überschneidungsfreier Aufgabenteilung.
- Dokumentations- und Überwachungspflichten erfüllen (sonst **Organisationsverschulden**).
- Die **Gesamtverantwortung** bleibt; für ressortfremde Mitglieder wird die Handlungspflicht zur **Überwachungspflicht**.

### 23.4 Arbeitnehmerhaftung

- **Innerbetrieblicher Schadensausgleich:**
  - **leichte Fahrlässigkeit:** keine Haftung,
  - mittlere Fahrlässigkeit: Schaden geteilt,
  - grobe Fahrlässigkeit/Vorsatz: weitgehende Haftung.
- Begründung: Das Schadensrisiko gehört zum **Betriebsrisiko**. CIOs und Datenschutzbeauftragte sind meist „normale Arbeitnehmer“.

---

## 24. DORA und weitere Regelwerke

**DORA** (Digital Operational Resilience Act, **EU-Verordnung 2022/2554**):
- **Verordnung** → **unmittelbar geltend** (keine Richtlinie, kein Umsetzungsgesetz nötig), in Kraft seit 2023, verpflichtend **ab Januar 2025**.
- Gilt für den **Finanzsektor** (Banken, Versicherungen, Wertpapierfirmen) und **kritische IKT-Drittdienstleister** (z. B. Cloud).
- Vier Säulen: **IKT-Risikomanagement**, **Meldepflichten**, **Tests der digitalen Resilienz** (z. B. Threat-Led Penetration Testing), **Drittanbieter-Risiken**.
- Die nationale Aufsicht (BaFin) und Sanktionen regelt das **FinmadiG**.
  - > **Hinweis:** DORA ist eine **Verordnung**, nicht wie oft verwechselt eine Richtlinie.

**DORA-Audit: sieben Schwerpunkte mit Prüffrage (Folien 235–239)**

| Schwerpunkt | Was der Auditor wissen will |
|---|---|
| 1. Governance | Sicherheitsleitlinie vom Vorstand verabschiedet? Rollen (CISO, DSB, BCM) klar? |
| 2. Risikomanagement | Risikoanalyse mindestens jährlich, Bezug zu ISO 31000, Risikoakzeptanz durch das Management nachweisbar? |
| 3. Schutzmaßnahmen | Segmentierung, Need-to-know/MFA, Verschlüsselung, SIEM, Pentests; Wirksamkeit geprüft? |
| 4. Vorfallmanagement | Verfahren, 24/7-Meldemöglichkeit, Meldewege (BaFin), Lessons Learned? |
| 5. Resilienz und Kontinuität | Notfallpläne, Übungen, RTO/RPO getestet, Backups nach 3-2-1? |
| 6. Drittanbieter | Sicherheitsklauseln, Überwachung, **Exit-Strategie**? |
| 7. Dokumentation | Policies, Berichte, Änderungen, PDCA nachweisbar? |

**„CL AW/NW/SR“ = Checkliste Anwendungen, Netzwerk, Server (Folien 240–242)**

| Anwendungen | Netzwerk | Server/Systeme |
|---|---|---|
| SSDLC, Pentests, OWASP Top 10 | Segmentierung, Firewall nach Whitelist-Prinzip | Härtung (CIS Benchmarks), nur nötige Dienste |
| Rollenkonzept, Least Privilege | IDS/IPS, DDoS-Schutz | Patches mit Change-Prozess, EDR |
| APIs mit TLS, Authentifizierung, Rate Limiting | VPN mit MFA | Admin- und Nutzerrechte getrennt |
| Protokollierung ins SIEM | Trennung Admin-/User-Netz | Logs zentral und manipulationssicher, Restore getestet |

**Prinzip dahinter:** Ein Audit fragt immer dreierlei: *Gibt es eine Regel? Wird sie umgesetzt? Ist das nachweisbar?*

Weitere Standards siehe Abschnitt 5.3 (ISO 27001, BSI C5, CISIS12, TISAX, PCI-DSS).

---

## 25. Paragraphen-Spickzettel

*Laut Klausurvorbereitung v02 musst du die Nummern **nicht** auswendig lernen. Lies die Tabelle von rechts nach links: Was ist verboten bzw. verlangt, und warum?*

| Norm | Stichwort | Kernaussage |
|---|---|---|
| § 202a StGB | Ausspähen | unbefugter Zugang unter Überwindung der Zugangssicherung; bis 3 J.; Versuch straflos |
| § 202b StGB | Abfangen | nichtöffentliche Übermittlung mit technischen Mitteln; keine Sicherung nötig |
| § 202c StGB | Vorbereiten | Dual-Use-Tools/Passwörter; **Offizialdelikt**; Rechtsausschuss schützt Gutwillige |
| § 202d StGB | Datenhehlerei | Handel mit rechtswidrig erlangten Daten |
| § 205 StGB | Strafantrag | Antragsgrundlage für §§ 202a/b (nicht 202c); 2026 neu gefasst |
| § 263a StGB | Computerbetrug | Datenverarbeitung beeinflussen, um sich einen Vermögensvorteil zu verschaffen (z. B. Phishing) |
| § 404 AktG | Geheimhaltung | Organe und Prüfer offenbaren Betriebsgeheimnisse; auch durch Unterlassen möglich |
| § 42 BDSG | Datenweitergabe | unberechtigt und gewerbsmäßig, nicht allgemein zugängliche Personendaten |
| §§ 23, 4 GeschGehG | Geschäftsgeheimnis | Ausspähen und Offenlegen strafbar |
| Art. 83 DSGVO | Bußgeld | bis 20 Mio. € / 4 %; Abs. 2 lit. c: Schadensminderung zählt bei der Höhe |
| § 303a StGB | Datenveränderung | löschen/unterdrücken/unbrauchbar; bis 2 J.; **Versuch strafbar** |
| § 303b StGB | Computersabotage | Störung wesentlicher DV; Abs. 2 fremder Betrieb (5 J.); Abs. 4 besonders schwer (6 Mon.–10 J.) |
| § 303c StGB | Strafantrag | Antragsgrundlage für §§ 303a/b |
| Art. 2 I i.V.m. 1 I GG | inform. Selbstbestimmung | Volkszählungsurteil 1983 |
| Art. 5 DSGVO | Grundsätze | Zweckbindung, Datenminimierung, Speicherbegrenzung … |
| Art. 25 DSGVO | Privacy by Design/Default | |
| Art. 32 DSGVO | TOM | Stand der Technik |
| Art. 33 DSGVO | Meldung | an Aufsichtsbehörde, **72 h** |
| Art. 34 DSGVO | Benachrichtigung | an Betroffene bei hohem Risiko |
| Art. 15/12 DSGVO | Auskunft | binnen **1 Monat** |
| §§ 76, 91 II, 93 I AktG | Organpflicht | Risikofrüherkennungssystem |
| § 93 II S. 1 AktG | Haftung | gesamtschuldnerisch |
| § 93 **II S. 2** AktG | Beweislastumkehr | (Folie nennt fälschlich Abs. 1 S. 2 = Business Judgment Rule) |
| § 43 GmbHG | GmbH-Geschäftsführer | Sorgfalt (Abs. 1), Haftung (Abs. 2) |
| IT-SiG / BSIG | KRITIS | Meldepflicht ans BSI |
| DORA (VO 2022/2554) | Finanzsektor | Verordnung, ab 2025 |

---

# Anhang

## 26. Glossar

| Begriff | Bedeutung |
|---|---|
| **AEAD** | Authenticated Encryption with Associated Data: Verschlüsselung + Integrität (AES-GCM, ChaCha20-Poly1305) |
| **APT** | Advanced Persistent Threat: zielgerichteter, langfristiger Angriff |
| **ATT&CK** | Wissensmatrix von MITRE: Taktiken und Techniken realer Angreifer |
| **AH / ESP** | IPsec-Protokolle: nur Integrität und Authentizität / zusätzlich Verschlüsselung |
| **BSI** | Bundesamt für Sicherheit in der Informationstechnik |
| **CA / RA** | Certification / Registration Authority im Trust-Center |
| **CRL / OCSP** | Sperrliste / Online-Statusabfrage für Zertifikate |
| **CVSS** | Common Vulnerability Scoring System: Schwere einer Schwachstelle (0–10) |
| **DDoS** | Distributed Denial of Service |
| **DH / ECDH** | Diffie-Hellman / auf elliptischen Kurven: Schlüsselvereinbarung |
| **DORA** | Digital Operational Resilience Act (EU-Verordnung, Finanzsektor) |
| **DSGVO** | Datenschutz-Grundverordnung |
| **EDR** | Endpoint Detection and Response |
| **GF(q)** | Galois-Körper (endlicher Körper) mit q = pᵐ Elementen |
| **HSM** | Hardware Security Module (schützt private Schlüssel) |
| **ICV** | Integrity Check Value: Prüfwert im IPsec-Paket |
| **IDS / SIEM** | Intrusion Detection System / Security Information and Event Management |
| **IKEv2** | Internet Key Exchange: handelt Verfahren und Schlüssel für IPsec aus |
| **ISMS** | Informationssicherheits-Managementsystem (ISO 27001) |
| **ITRC** | Information Technology Risk Council: funktionsübergreifender Sicherheitsausschuss |
| **KDF** | Key Derivation Function (z. B. HKDF, PBKDF2) |
| **KRITIS** | kritische Infrastrukturen |
| **LFI / RFI** | Local / Remote File Inclusion |
| **MAC** | Message Authentication Code (Integrität + Authentizität mit geheimem Schlüssel) |
| **LWE** | Learning with Errors: Gleichungssystem mit kleinen Fehlern, Grundlage von ML-KEM/ML-DSA |
| **MFA** | Multi-Faktor-Authentisierung |
| **MITM** | Man-in-the-Middle |
| **ML-KEM / ML-DSA** | Post-Quanten-Standards: Schlüsselkapselung (FIPS 203) / Signatur (FIPS 204) |
| **NTLM / Kerberos** | Windows-Authentisierung: hash- bzw. ticket-basiert |
| **OAEP / PSS** | sichere Paddings für RSA-Verschlüsselung / -Signatur |
| **OTP** | One-Time-Pad (perfekt sicher bei einmaligem Zufallsschlüssel) |
| **Pentest** | Penetrationstest |
| **PKI** | Public Key Infrastructure |
| **PtH** | Pass-the-Hash |
| **RACI** | Responsible, Accountable, Consulted, Informed |
| **SA / SPI** | IPsec: Abmachung über Verfahren und Schlüssel / Nummer, die zur SA führt |
| **SAN** | Subject Alternative Name (Domainnamen im Zertifikat) |
| **SBOM / SSDLC** | Software-Stückliste / sicherer Entwicklungslebenszyklus |
| **TOM** | technische und organisatorische Maßnahmen (Art. 32 DSGVO) |
| **Wiper** | Malware, die Daten unwiederbringlich zerstört |
| **X.509** | Standard für digitale Zertifikate |

## 27. Kontrollfragen zum Selbsttest

*(Abschnittsverweise in Klammern. [Lösungen](Kontrollfragen_Loesungen.md))*

**Kernfragen**
- A. Bestimme ggT(1071, 462) mit vollständigem Rechenweg. Warum bleibt der ggT beim Ersetzen von (a, b) durch (b, r) gleich? (8.3)
- B. Welches Schutzziel hat bei Katastrophenwarnung, Smart Grid und Onlinebanking Vorrang, und warum? (1.2)
- C. Warum ist Routine zugleich Risiko und Schutz? Was bedeutet „Assume Breach“? (1.4, 1.5)
- D. Wie unterscheiden sich Sicherheitsorganisationen von Neugründung, KMU und Unternehmen? Wozu dient der ITRC? (5.2)
- E. Lies das RACI-Diagramm: Wer ist für Netzwerksicherheit „accountable“, und welche Rolle hat der CISO dort? (5.2)
- F. ISAE 3402 Typ 1 und Typ 2: Was ist der Unterschied? Welcher Standard passt zu Cloud-Anbieter, Kommune, Autozulieferer, Webshop mit Kartenzahlung? (5.3)
- G. Warum hat ein Webserver-Log geringen Schutzbedarf für die Informationssicherheit, aber hohen für den Datenschutz? (5.4)
- H. Nenne die fünf Phasen des Incident Managements und den Datenschutz-Zweig. (5.5)
- I. Grenze Input Validation und Sanitization ab. (5.7)
- J. Was verrät der Fall „Klartextpasswort im Prozessspeicher“ über Data in Use? (5.7)
- K. Nenne passive und aktive Social-Engineering-Formen. Was ist Reverse Social Engineering? (17.3)
- L. Was leistet MITRE ATT&CK, was CVSS nicht leistet? (17.5, 17.6)
- M. Verschlüssele SCHUTZ mit Polybios. (7.2) *Lösung: 43 13 23 45 44 55*
- N. Erkläre ML-KEM und ML-DSA in je drei Sätzen. Warum eilt die Umstellung schon heute? (16a)
- O. Kann ein Vorstandsmitglied strafbar sein, weil es nichts getan hat? (20.5)
- P. Nenne vier DORA-Audit-Schwerpunkte mit je einer Prüffrage. (24)
- Q. Erkläre Kerberos und warum eine fehlende Pre-Authentication gefährlich ist. (18.8)
- R. Welche Schutzziele erreicht IPsec? Worin unterscheiden sich AH und ESP? (13.1, 13.2)
- S. Transport- oder Tunnelmodus: Was wird jeweils geschützt, und was nimmt man für ein Standort-VPN? (13.3)
- T. Erkläre an ActiveX und JavaScript, was das Grundproblem von Mobile Code ist und wie man sich schützt. (17.4)
- U. Nenne drei Herausforderungen bei der Umstellung auf Post-Quanten-Verfahren. (16a.6)
- V. Welcher AES-Schritt sorgt für Konfusion, welche für Diffusion? Was fehlte ohne AddRoundKey? (9.1)
- W. Rechne: Diffie-Hellman mit p = 23, g = 5, a = 6, b = 15. Und: 7⁻¹ mod 40. (8.5)
- X. Erkläre an Stuxnet und Slammer je Einfallstor, Wirkung und Lehre. (2.1)

**Grundlagen**
1. Nenne die drei klassischen und drei erweiterte Schutzziele. Warum liefert ein MAC keine Nichtabstreitbarkeit? (1.2)
2. Unterscheide Security und Safety an einem OT-Beispiel. (1.3)
3. Erkläre den roten Faden Angriff → Risiko → Strategie → Mechanismus → Schutzziel. (1.1)
4. Nenne acht Angriffsvektoren und je eine Gegenmaßnahme. (2)
5. Erkläre die Kette Bedrohung → Ereignis → Vorfall → Schaden. (3.1)
6. Nenne die vier Optionen der Risikobehandlung und die vier Strategien. Wer entscheidet den Risikoappetit? (3.2, 4)
7. Was ist der „Stand der Technik“, und wer fordert ihn? (5.1)

**Kryptografie**
8. Nenne die vier AES-Rundenschritte. Was macht SubBytes mathematisch? (9.1)
9. Vergleiche ECB, CBC, CFB und OFB. Warum ist ECB unsicher? (9.3)
10. Welche Voraussetzungen braucht ein OTP? Was verrät die Wiederverwendung? (9.4)
11. Warum ist Lehrbuch-RSA unsicher? Was leisten OAEP und PSS? (10.1)
12. Erkläre Diffie-Hellman ohne Zahlen. Warum schützt ein längerer Schlüssel nicht vor MITM? (10.2)
13. Warum verschlüsselt man große Daten hybrid statt direkt mit RSA? (11)

**PKI**
14. Nenne die vier Schritte der Zertifikatsausstellung und die vier der Browserprüfung. (14.1, 14.3)
15. Warum ist eine Issuing-CA sinnvoll? Was macht eine Root-CA vertrauenswürdig? (14.2)
16. Was steht in einem Zertifikat, und was nie? (14.4)

**Angriffe und Pentest**
17. Nenne vier DoS-Varianten und je einen Schutz. (17.1)
18. Unterscheide Virus, Wurm, Trojaner, Ransomware und Wiper. (17.2)
19. Erkläre Buffer Overflow und zwei Gegenmaßnahmen. (17.5)
20. Was ist der Base-Score bei CVSS, und was kennt er nicht? (17.6)
21. Welche drei Dokumente braucht ein Pentest vorab? Warum ist der Letter of Authorization das wichtigste? (18.1)
22. Unterscheide passive und aktive Reconnaissance. (18.2)
23. Wie entsteht eine SQL-Injection, und wie behebt man sie richtig? (18.4)
24. Warum klappt eine Reverse Shell öfter als eine Bind Shell? Was ist die Gegenmaßnahme? (18.5)
25. Was ist das SUID-Bit, und wie wird es zur Privilege Escalation genutzt? (18.7)
26. Erkläre AS-REP Roasting und Golden Ticket samt Gegenmaßnahmen. (18.8)

**Recht**
27. Unterscheide Antrags- und Offizialdelikt. Welche Computerdelikte sind welcher Typ? (20.1)
28. Grenze § 202a, § 202b und § 202c voneinander ab. (20.2)
29. Warum ist der gutwillige Umgang mit Dual-Use-Tools nicht nach § 202c strafbar? (20.3)
30. Ordne einen Ransomware-Angriff auf ein Krankenhaus den Paragraphen zu. (20.2, 25)
31. Woher stammt die informationelle Selbstbestimmung, und auf welchen Grundrechten beruht sie? (21.1)
32. Nenne vier Grundsätze aus Art. 5 DSGVO und die Fristen aus Art. 33, 34 und 15. (21.2, 21.3)
33. Welche Pflichten und welche Haftung treffen den Vorstand bei IT-Sicherheit? Wo steht die Beweislastumkehr wirklich? (23)
34. Was ist DORA, und warum ist der Unterschied Verordnung/Richtlinie wichtig? (24)

---

*Viel Erfolg in der Klausur! Zum Üben: [Probeklausur](Probeklausur_Security.md) · [Musterlösung](Probeklausur_Security_Loesung.md).*
