# Lösungen zu den Kontrollfragen

Zu Abschnitt 27 der [Zusammenfassung](Zusammenfassung_Security.md). In Klammern steht der Abschnitt zum Nachlesen.

## Kernfragen

**A. ggT(1071, 462)** (8.3)
```
1071 = 2 · 462 + 147
 462 = 3 · 147 +  21
 147 = 7 ·  21 +   0      → ggT = 21
```
Warum der ggT gleich bleibt: r = a − q·b. Was a und b teilt, teilt also auch r. Umgekehrt teilt alles, was b und r teilt, auch a = q·b + r. Beide Paare haben dieselben gemeinsamen Teiler.

**B. Vorrang der Schutzziele** (1.2)
- Katastrophenwarnung: Verfügbarkeit, Warnungen müssen immer rausgehen. Danach Integrität und Authentizität.
- Smart Grid: Verfügbarkeit, ein Ausfall trifft die Stromversorgung. Danach Integrität, Authentizität, Privatheit.
- Onlinebanking: Authentizität, Angreifer fälschen Seiten und Transaktionen. Danach Vertraulichkeit, Autorisierung, Verbindlichkeit.

**C. Routine und Assume Breach** (1.4, 1.5)
Ein festes Muster kann ein Angreifer beobachten und einplanen (Risiko). Erprobte, sichere Abläufe verhindern Fehler im Alltag (Schutz). „Assume Breach“ heißt: Man plant ein, dass ein Angriff gelingt, und sorgt dafür, dass das System ihn übersteht.

**D. Organisationen und ITRC** (5.2)
- Neugründung (bis 250): wenig Ressourcen, meist kein CISO, Verantwortung geteilt.
- KMU (250–2500): braucht eine formelle Sicherheitsorganisation mit CISO, Budget, Schulungen und Kennzahlen.
- Unternehmen (über 2500): formalisierte Struktur, viele Interessengruppen, ggf. eigene Organisation je Geschäftsbereich.
- ITRC: funktionsübergreifender Ausschuss. Er ratifiziert Richtlinien, genehmigt Ausnahmen, bewertet Risiken und berichtet an die Leitung.

**E. RACI Netzwerksicherheit** (5.2)
Accountable ist der CIO. Der CISO ist nur Consulted, er berät.

**F. ISAE 3402 und Standards** (5.3)
Typ 1 prüft Kontrollziele und deren Umsetzung. Typ 2 prüft zusätzlich die Wirksamkeit.
Cloud-Anbieter → C5 · Kommune → CISIS12 · Autozulieferer → TISAX · Webshop mit Kartenzahlung → PCI DSS.

**G. Webserver-Log** (5.4)
Für das Unternehmen ist der Wert gering. Für die Betroffenen ist der Schutzbedarf hoch, weil IP-Adresse und besuchte Seiten Rückschlüsse auf Interessen und Verhalten erlauben.

**H. Incident Management** (5.5)
Erkennung → Analyse → Abwehr → Behebung → Abschluss. Datenschutz-Zweig ab der Analyse: Betroffene ermitteln und Risiko bewerten. Kein Risiko: dokumentieren. Risiko: Meldung an die Aufsicht binnen 72 Stunden. Hohes Risiko: zusätzlich die Betroffenen informieren.

**I. Validation und Sanitization** (5.7)
Validierung prüft am Eingang: annehmen oder ablehnen. Bereinigung passiert am Ausgang: Daten werden passend für das Zielsystem (Datenbank, Shell, Browser) aufbereitet.

**J. Klartextpasswort im Prozessspeicher** (5.7)
Daten in Benutzung liegen oft unverschlüsselt im RAM, auch wenn sie auf der Platte und im Netz verschlüsselt sind. Geheimnisse nur kurz halten und danach überschreiben.

**K. Social Engineering** (17.3)
Passiv: Belauschen, Shoulder Surfing, Dumpster Diving, Baiting. Aktiv: Pretexting, Phishing, Internet-Bekanntschaft. Reverse Social Engineering: Das Opfer wendet sich von selbst an den Angreifer.

**L. ATT&CK und CVSS** (17.5, 17.6)
ATT&CK beschreibt das Verhalten von Angreifern (Taktiken und Techniken). CVSS bewertet nur die Schwere einer einzelnen Schwachstelle.

**M. SCHUTZ mit Polybios** (7.2)
43 13 23 45 44 55

**N. ML-KEM und ML-DSA** (16a)
- ML-KEM stellt einen gemeinsamen Schlüssel her. Bob kapselt ihn mit Alices öffentlichem Schlüssel, Alice entkapselt mit ihrem privaten. Der Schlüssel selbst wird nie übertragen.
- ML-DSA ist ein Signaturverfahren. Signiert wird mit dem privaten, geprüft mit dem öffentlichen Schlüssel. Es ersetzt RSA- und ECDSA-Signaturen.
- Eile: Angreifer können heute mitschneiden und später mit einem Quantencomputer entschlüsseln.

**O. Strafbar durch Nichtstun?** (20.5)
Ja. Die Geschäftsleitung hat eine Überwachungspflicht. Bei konkreten Anhaltspunkten kann daraus eine Garantenstellung folgen, dann ist Strafbarkeit durch Unterlassen möglich.

**P. Vier DORA-Audit-Schwerpunkte** (24)
- Governance: Hat der Vorstand die Sicherheitsleitlinie verabschiedet?
- Risikomanagement: Gibt es mindestens jährlich eine Risikoanalyse?
- Resilienz: Sind Wiederanlaufzeiten und Backups getestet?
- Drittanbieter: Gibt es eine Exit-Strategie?

**Q. Kerberos** (18.8)
Der Client beweist dem KDC mit einem verschlüsselten Zeitstempel, dass er das Passwort kennt. Er erhält ein TGT und holt damit Tickets für einzelne Dienste. Ohne Pre-Authentication bekommt jeder eine Antwort, die mit dem Passwort-Hash verschlüsselt ist, und kann sie offline knacken (AS-REP Roasting).

**R. IPsec: Schutzziele, AH und ESP** (13.1, 13.2)
Integrität, Authentizität und Schutz vor Wiederholung, mit ESP auch Vertraulichkeit. AH verschlüsselt nicht, schützt aber auch den äußeren IP-Header. ESP verschlüsselt, der äußere IP-Header bleibt ungeschützt.

**S. Transport- und Tunnelmodus** (13.3)
Transport: Der IP-Header bleibt, geschützt wird nur die Nutzlast. Tunnel: Das ganze ursprüngliche Paket steckt in einem neuen. Für ein Standort-VPN nimmt man den Tunnelmodus zwischen den Gateways.

**T. Mobile Code** (17.4)
Fremder Code läuft auf dem eigenen Rechner. ActiveX hat keine Sandbox und darf alles, was der Benutzer darf. JavaScript ist im Browser eingesperrt, kann aber über XSS Sitzungsdaten stehlen. Schutz: Sandbox, geringste Rechte, Updates, Plugins entfernen, Ausgaben bereinigen.

**U. Herausforderungen der Migration** (16a.6)
Zum Beispiel: Es fehlt der Überblick über eingesetzte Kryptografie. Schlüssel und Signaturen sind größer. Alte Geräte lassen sich nicht aktualisieren. Beide Seiten müssen das neue Verfahren unterstützen.

**V. AES-Schritte** (9.1)
Konfusion: SubBytes. Diffusion: ShiftRows und MixColumns. Ohne AddRoundKey hinge das Ergebnis nicht vom Schlüssel ab.

**W. Rechnen** (8.5)
A = 5⁶ ≡ 8, B = 5¹⁵ ≡ 19, K = 19⁶ ≡ 8¹⁵ ≡ 2 (mod 23). 7⁻¹ ≡ 23 (mod 40), weil 7 · 23 = 161 ≡ 1.

**X. Stuxnet und Slammer** (2.1)
- Stuxnet kam über USB-Sticks und Zero-Day-Lücken in die Anlage und veränderte die Drehzahl der Zentrifugen. Lehre: Auch Netze ohne Internet sind angreifbar, und ein Security-Vorfall kann zum Safety-Problem werden.
- Slammer nutzte einen Buffer Overflow im SQL Server über ein einziges UDP-Paket. In 10 Minuten waren rund 90 % der anfälligen Rechner befallen, die Netzlast legte Dienste lahm. Lehre: patchen, Ports sperren, unnötige Dienste abschalten.

## Grundlagen

**1.** Klassisch: Vertraulichkeit, Integrität, Verfügbarkeit. Erweitert z. B. Authentifizierung, Autorisierung, Verbindlichkeit. Beim MAC kennen beide Seiten den Schlüssel, deshalb kann keiner beweisen, wer ihn erzeugt hat. (1.2)

**2.** Security schützt das System vor Angriffen, Safety die Umwelt vor dem System. Beispiel: Ein Hacker manipuliert die Steuerung (Security), dadurch explodiert ein Kessel (Safety). (1.3)

**3.** Ein Angriff erzeugt ein Risiko. Dagegen wählt man eine Strategie, setzt sie mit einem Mechanismus um und schützt damit ein Schutzziel. (1.1)

**4.** (2)

| Vektor | Gegenmaßnahme |
|---|---|
| Drive-by-Download | Patchen |
| E-Mail-Anhang | Makros sperren |
| Mehrstufiger Angriff (APT) | Netz segmentieren |
| Man-in-the-Middle | TLS mit Zertifikatsprüfung |
| Supply Chain | Updates erst in Testumgebung |
| DDoS | Anti-DDoS-Dienst |
| Business E-Mail Compromise | Vier-Augen-Prinzip |
| Homographische Domains | Passwort-Manager, FIDO2 |

**5.** Die Bedrohung ist die mögliche Ursache. Ein Ereignis ist eine beobachtbare Änderung. Ein Vorfall verletzt oder gefährdet ein Schutzziel. Der Schaden ist der tatsächliche Nachteil. (3.1)

**6.** Optionen: vermeiden, vermindern, übertragen, akzeptieren. Strategien: Vermeiden, Entgegenwirken, Erkennen, Reagieren. Den Risikoappetit entscheidet das Management. (3.2, 4)

**7.** Die am Markt verfügbare Bestleistung, angemessen zur Bedrohungslage. Gefordert z. B. von IT-Sicherheitsgesetz/BSIG und Art. 32 DSGVO. (5.1)

## Kryptografie

**8.** SubBytes, ShiftRows, MixColumns, AddRoundKey. SubBytes bildet jedes Byte auf sein Inverses in GF(2⁸) ab, danach folgt eine affine Abbildung. (9.1)

**9.** ECB verschlüsselt jeden Block einzeln. CBC verknüpft den Klartext mit dem vorigen Chiffratblock. CFB verschlüsselt den vorigen Chiffratblock und verknüpft ihn mit dem Klartext. OFB erzeugt den Schlüsselstrom unabhängig vom Text. ECB ist unsicher, weil gleiche Blöcke gleiches Chiffrat ergeben und Muster sichtbar bleiben. (9.3)

**10.** Schlüssel echt zufällig, so lang wie die Nachricht, nur einmal benutzt. Bei Wiederverwendung gilt C₁ ⊕ C₂ = M₁ ⊕ M₂, der Schlüssel fällt heraus. (9.4)

**11.** Lehrbuch-RSA ist deterministisch und veränderbar (malleabel). OAEP macht die Verschlüsselung zufällig und manipulationssicher, PSS sichert die Signatur. (10.1)

**12.** Beide wählen ein Geheimnis, tauschen daraus berechnete öffentliche Werte und kommen auf denselben Schlüssel. Ein längerer Schlüssel hilft nicht gegen MITM, weil die Werte nicht authentisiert sind. Nötig sind Signatur und Zertifikat. (10.2)

**13.** RSA ist viel langsamer und nur für kleine Datenmengen geeignet. Deshalb verschlüsselt AES die Daten und RSA nur den AES-Schlüssel. (11)

## PKI

**14.** Ausstellung: Schlüsselpaar erzeugen und CSR, Prüfung durch die RA, Signatur durch die CA, Bereitstellung. Browserprüfung: Name und Kette, Zeit und Verwendungszweck, Sperrstatus, Besitz des privaten Schlüssels. (14.1, 14.3)

**15.** Die Root-CA bleibt offline. Eine kompromittierte Issuing-CA kann man sperren, ohne den Vertrauensanker zu tauschen. Vertrauenswürdig ist eine Root-CA durch die Aufnahme in den Root Store. (14.2)

**16.** Inhaber, öffentlicher Schlüssel, Aussteller, Gültigkeit, Verwendungszweck, Sperrinformationen, Signatur der CA. Nie der private Schlüssel. (14.4)

## Angriffe und Pentest

**17.** SMURF: Broadcast-Weiterleitung abschalten. DNS Amplification: keine offenen Resolver. SYN Flooding: SYN-Cookies. DDoS: Scrubbing-Dienst oder CDN. (17.1)

**18.** Virus braucht ein Wirtsprogramm. Wurm verbreitet sich selbst. Trojaner tarnt sich als Nützliches. Ransomware verschlüsselt und erpresst. Wiper zerstört. (17.2)

**19.** Eine zu lange Eingabe überschreibt Nachbarspeicher, z. B. die Rücksprungadresse. Gegenmaßnahmen: Längenprüfung, Stack Canaries, ASLR, nicht ausführbarer Stack. (17.5)

**20.** Die technische Schwere unabhängig von Zeit und Umgebung. Er kennt weder die eigene Umgebung noch, ob gerade ein Exploit genutzt wird. (17.6)

**21.** Auftrag, Letter of Authorization, Scope/Rules of Engagement. Ohne die Erlaubnis des Berechtigten kann der Pentest strafbar sein. (18.1)

**22.** Passiv nutzt öffentliche Quellen ohne Kontakt zum Ziel. Aktiv fragt das Ziel direkt ab, ist erkennbar und braucht eine Erlaubnis. (18.2)

**23.** Eine Eingabe wird Teil der Abfrage und verändert sie. Richtig behoben mit Prepared Statements. (18.4)

**24.** Bei der Reverse Shell verbindet sich das Opfer nach außen, das lassen Firewalls meist zu. Gegenmaßnahme: ausgehenden Verkehr filtern (Egress-Filter). (18.5)

**25.** Die Datei läuft mit den Rechten ihres Eigentümers. Gehört sie root und erlaubt eigene Befehle, bekommt der Angreifer root. (18.7)

**26.** AS-REP Roasting: Konto ohne Pre-Authentication, Antwort offline knacken. Gegenmaßnahme: Pre-Authentication erzwingen, starke Passwörter. Golden Ticket: Mit dem krbtgt-Hash beliebige TGTs fälschen. Gegenmaßnahme: krbtgt-Passwort zweimal zurücksetzen, Domänenadmins begrenzen. (18.8)

## Recht

**27.** Antragsdelikt: Verfolgung auf Antrag (§§ 202a, 202b; §§ 303a, 303b Abs. 1–3 auch bei besonderem öffentlichen Interesse). Offizialdelikt: von Amts wegen (§ 202c). (20.1)

**28.** § 202a: Zugang unter Überwindung einer Sicherung. § 202b: Abfangen einer Übermittlung mit technischen Mitteln, keine Sicherung nötig. § 202c: schon die Vorbereitung mit Passwörtern oder Programmen. (20.2)

**29.** Der Zweck des Programms und die Vorbereitung einer Straftat müssen vorliegen. Beides fehlt beim gutwilligen Einsatz durch Sicherheitsfachleute. (20.3)

**30.** § 303a (Daten unterdrückt), § 303b Abs. 1 Nr. 1 und Abs. 2, besonders schwerer Fall nach Abs. 4 (Versorgung der Bevölkerung). Wurde eine Sicherung überwunden, auch § 202a. Nicht auf den Folien: § 253 (Erpressung). (20.2, 25)

**31.** Volkszählungsurteil 1983, Art. 2 Abs. 1 i. V. m. Art. 1 Abs. 1 GG. (21.1)

**32.** Zweckbindung, Datenminimierung, Speicherbegrenzung, Richtigkeit. Art. 33: 72 Stunden. Art. 34: unverzüglich bei hohem Risiko. Art. 15 mit Art. 12: ein Monat. (21.2, 21.3)

**33.** Sorgfaltspflicht und Risikofrüherkennung (§§ 91 Abs. 2, 93 Abs. 1 AktG), gesamtschuldnerische Haftung (§ 93 Abs. 2 AktG). Die Beweislastumkehr steht in § 93 Abs. 2 S. 2 AktG. (23)

**34.** EU-Verordnung zur digitalen Widerstandsfähigkeit im Finanzsektor. Eine Verordnung gilt unmittelbar, eine Richtlinie muss erst in nationales Recht umgesetzt werden. (24)
