# Übungen zu IPsec und VPN

Zu [Abschnitt 13 der Zusammenfassung](Zusammenfassung_Security.md#13-ipsec). Erst selbst lösen, dann die Lösung aufklappen.

> Alle Aufgaben sind **selbst ausgedacht**, die Vorlesung dazu kommt erst im Januar. Schwerpunkt sind die angekündigten Themen: Zweck, Schutzziele, Betriebsarten und Protokolle. Rechnen ist nur Zugabe.

| Stufe | Aufgaben | Worum geht es? |
|---|---|---|
| Verstehen | 1–5 | Begriffe und Schutzziele |
| Anwenden | 6–9 | Fälle entscheiden, Fehler finden |
| Rechnen | 10–12 | Paketgröße, Replay-Fenster, Schlüsselaustausch |

---

## Stufe 1: Verstehen

### Aufgabe 1 – Begriffe zuordnen

Ordne zu: **IKEv2, SA, SPI, ESP, AH, ICV, Sequenznummer**

a) Prüfwert, an dem man Änderungen erkennt\
b) handelt Verfahren und Schlüssel aus\
c) verschlüsselt die Nutzdaten\
d) Nummer, über die der Empfänger die Abmachung findet\
e) Abmachung über Verfahren und Schlüssel für eine Richtung\
f) schützt vor Änderungen, der Inhalt bleibt aber lesbar\
g) verhindert, dass ein altes Paket noch einmal akzeptiert wird

<details><summary>Lösung</summary>

a) ICV · b) IKEv2 · c) ESP · d) SPI · e) SA · f) AH · g) Sequenznummer

</details>

### Aufgabe 2 – Angriff und Schutz

Welches Schutzziel ist betroffen, und womit reagiert IPsec (ESP)?

a) Jemand im Café-WLAN schneidet Pakete mit.\
b) Jemand ändert in einem Paket den Betrag einer Überweisung.\
c) Jemand zeichnet das Paket „Tor öffnen“ auf und sendet es nachts noch einmal.\
d) Jemand flutet das Gateway mit Millionen Paketen.

<details><summary>Lösung</summary>

a) **Vertraulichkeit.** ESP verschlüsselt, der Mitleser sieht nur Chiffrat.\
b) **Integrität.** Der ICV passt nicht mehr, das Paket wird verworfen.\
c) **Schutz vor Wiederholung (Replay).** Die Sequenznummer wurde schon gesehen, das Paket wird verworfen. Der ICV allein hilft nicht, denn er ist bei der Kopie gültig.\
d) **Verfügbarkeit.** Davor schützt IPsec **nicht**. Es braucht Filter, Rate Limiting oder einen DDoS-Dienst.

</details>

### Aufgabe 3 – AH oder ESP?

a) Erkläre den Unterschied mit einem Alltagsbild.\
b) Warum benutzt man in der Praxis fast immer ESP?\
c) Warum scheitert AH, wenn unterwegs NAT die Absenderadresse ändert?

<details><summary>Lösung</summary>

a) AH ist ein Siegel auf einer Postkarte: Man sieht Änderungen, kann aber mitlesen. ESP ist ein versiegelter, blickdichter Umschlag.\
b) ESP bietet Vertraulichkeit **und** Integrität mit Authentizität. Außerdem kommt es mit NAT zurecht.\
c) AH bezieht die IP-Adressen in den ICV ein. Ändert NAT die Adresse, stimmt der nachgerechnete Wert nicht mehr, und der Empfänger verwirft das Paket.

</details>

### Aufgabe 4 – Reihenfolge

Bringe die Schritte in die richtige Reihenfolge.

**Empfänger:** entschlüsseln · SA über den SPI finden · ICV prüfen · Sequenznummer prüfen

Warum wird erst am Ende entschlüsselt?

<details><summary>Lösung</summary>

SA über den SPI finden → Sequenznummer prüfen → ICV prüfen → entschlüsseln.

Gefälschte Pakete fliegen so raus, bevor sie Rechenzeit kosten oder manipulierte Daten verarbeitet werden. Das geht, weil der Sender zuerst verschlüsselt und dann den HMAC berechnet hat (Encrypt-then-MAC).

</details>

### Aufgabe 5 – Wozu IKEv2?

a) Warum trägt man die Schlüssel nicht einfach von Hand ein?\
b) IKEv2 nutzt Diffie-Hellman. Warum braucht es zusätzlich Zertifikate oder einen Pre-Shared Key?

<details><summary>Lösung</summary>

a) Bei vielen Verbindungen ist das unübersichtlich und fehleranfällig. Schlüssel würden kaum gewechselt, und ein gestohlener Schlüssel wäre lange nutzbar. IKEv2 erzeugt frische Schlüssel und erneuert sie automatisch.\
b) Diffie-Hellman beweist nicht, **wer** am anderen Ende sitzt. Ein Man-in-the-Middle könnte mit beiden Seiten je einen Schlüssel vereinbaren. Zertifikat oder Pre-Shared Key weisen die Gegenstelle nach.

</details>

---

## Stufe 2: Anwenden

### Aufgabe 6 – Der passende Modus

Wähle Transport- oder Tunnelmodus und begründe kurz.

a) Eine Kanzlei verbindet ihre Büros in Bonn und Hamburg über das Internet.\
b) Zwei Server im selben Rechenzentrum sollen direkt miteinander geschützt sprechen.\
c) Eine Mitarbeiterin wählt sich aus dem Homeoffice ins Firmennetz ein.\
d) Ein Mitleser soll nicht erkennen, welche internen Rechner miteinander sprechen.

<details><summary>Lösung</summary>

a) **Tunnel.** Die Gateways packen die Pakete mit den privaten Adressen komplett ein. Die Rechner in den Büros brauchen keine Einrichtung.\
b) **Transport.** Beide sind selbst Endpunkte und direkt erreichbar, der zusätzliche IP-Header ist unnötig.\
c) **Tunnel.** Der Laptop spricht mit dem Gateway, das eigentliche Ziel liegt dahinter im Firmennetz.\
d) **Tunnel mit ESP.** Nur dann stecken die inneren Adressen verschlüsselt im Paket.

</details>

### Aufgabe 7 – Was sieht der Mitleser?

Anna (10.1.0.5) in Köln ruft Daten vom Server (10.2.0.9) in Berlin ab. Die Gateways nutzen **ESP im Tunnelmodus**. Kreuze an, was jemand sieht, der im Internet mitliest:

a) die Adressen der beiden Gateways\
b) die Adresse 10.1.0.5\
c) den SPI\
d) die Sequenznummer\
e) den TCP-Port der Verbindung\
f) die ungefähre Größe und den Zeitpunkt der Pakete

Was ändert sich beim **Transportmodus**?

<details><summary>Lösung</summary>

Sichtbar: **a, c, d, f**. Verschlüsselt: **b, e**.

SPI und Sequenznummer müssen lesbar sein, sonst könnte der Empfänger die SA nicht finden. Sie sind aber durch den ICV gegen Änderung geschützt.

Im Transportmodus bleibt der ursprüngliche IP-Header außen. Dann sieht man auch, **welche Rechner** miteinander sprechen. Der TCP-Port bleibt verschlüsselt.

</details>

### Aufgabe 8 – Wird die Änderung bemerkt?

Jemand ändert unterwegs ein Feld. Merkt es der Empfänger am ICV? Fülle aus.

| Änderung | AH | ESP (Tunnel) |
|---|---|---|
| ein Bit in den Nutzdaten | ? | ? |
| TTL im äußeren IP-Header sinkt um 1 | ? | ? |
| Absenderadresse im äußeren IP-Header | ? | ? |
| Sequenznummer | ? | ? |

<details><summary>Lösung</summary>

| Änderung | AH | ESP (Tunnel) |
|---|---|---|
| ein Bit in den Nutzdaten | ja | ja |
| TTL sinkt um 1 | nein, und das ist gewollt | nein |
| Absenderadresse außen | **ja** | **nein** |
| Sequenznummer | ja | ja |

Jeder Router senkt die TTL. Deshalb setzt AH sie für die Berechnung auf 0. ESP bezieht den äußeren IP-Header gar nicht ein, sein Schutz beginnt beim SPI. Die **inneren** Adressen sind bei ESP im Tunnelmodus aber geschützt.

</details>

### Aufgabe 9 – Finde die Fehler

In diesem Text stecken **fünf** Fehler:

> „Unsere Filialen sind per IPsec verbunden. Wir nutzen AH, damit niemand mitlesen kann. Im Transportmodus wird das ganze Paket samt Adresse neu verpackt. Für Hin- und Rückweg genügt eine gemeinsame SA. Der SPI muss geheim bleiben, weil er der Schlüssel ist. Dank IPsec sind die Daten auch innerhalb der Filiale bis zum Arbeitsplatz verschlüsselt.“

<details><summary>Lösung</summary>

1. **AH verschlüsselt nicht.** Gegen Mitlesen braucht man ESP.
2. Das ganze Paket wird im **Tunnelmodus** neu verpackt, nicht im Transportmodus.
3. Eine SA gilt für **eine Richtung**, nötig sind zwei.
4. Der **SPI ist nicht geheim** und kein Schlüssel, sondern nur eine Nummer, die auf die SA verweist.
5. Beim VPN zwischen Gateways endet der Schutz **am Gateway**. In der Filiale laufen die Daten ohne IPsec weiter.

</details>

---

## Stufe 3: Rechnen

Annahmen wie in [13.5](Zusammenfassung_Security.md#135-rechnen-mit-esp): IPv4-Header 20 B, SPI und Sequenznummer je 4 B, AES-CBC mit 16-B-Blöcken und 16 B IV, Pad Length und Next Header je 1 B, ICV 16 B.

### Aufgabe 10 – Paketgröße

Ein IP-Paket ist **500 Byte** groß (davon 20 B IP-Header).

a) Berechne im **Tunnelmodus** Padding, HMAC-Eingabe und Gesamtgröße.\
b) Dasselbe im **Transportmodus**.\
c) Rechne a) mit einem kleinen Paket von **60 Byte**. Vergleiche den Zuwachs in Prozent.\
d) Über die Leitung passen höchstens **1500 Byte** je Paket. Wie groß darf das innere Paket im Tunnelmodus sein, damit es nicht zerlegt werden muss?

<details><summary>Lösung</summary>

**a) Tunnel**, n = 500:
- 500 + 2 = 502 → nächstes Vielfaches von 16 ist 512 (32 · 16) → **Padding 10 B**
- HMAC-Eingabe: 4 + 4 + 16 + 512 = **536 B**
- Gesamt: 20 + 536 + 16 = **572 B**

**b) Transport**, n = 500 − 20 = 480:
- 480 + 2 = 482 → 496 (31 · 16) → **Padding 14 B**
- HMAC-Eingabe: 24 + 496 = **520 B**
- Gesamt: 20 + 520 + 16 = **556 B**

**c)** n = 60: 62 → 64 → Padding 2 B. HMAC-Eingabe 24 + 64 = 88 B. Gesamt 20 + 88 + 16 = **124 B**.
Zuwachs: 60 → 124 sind 64 B, also rund **107 %**. Bei 500 → 572 sind es 72 B, also rund **14 %**. Kleine Pakete (z. B. Telefonie) trifft der Aufwand am stärksten.

**d)** Fest sind 20 + 8 + 16 + 16 = 60 B. Für den verschlüsselten Teil bleiben 1500 − 60 = 1440 B, das ist genau 90 · 16. Davon gehen 2 B für Pad Length und Next Header ab: höchstens **1438 B**.

</details>

### Aufgabe 11 – Replay-Fenster

Fenstergröße **32**, höchste gesehene Sequenznummer **200**. Bisher kamen alle Nummern an, nur **185** und **190** fehlen noch.

a) Welchen Bereich umfasst das Fenster?\
b) Es treffen nacheinander ein: **190, 168, 195, 203, 171, 190**. Alle ICVs sind gültig. Was passiert jeweils?\
c) Warum verwirft man nicht einfach alles, was nicht genau die nächste Nummer hat?

<details><summary>Lösung</summary>

**a)** 200 − 32 + 1 = **169 bis 200**.

**b)**

| Nummer | Entscheidung | Grund |
|---|---|---|
| 190 | annehmen | im Fenster, noch nicht gesehen |
| 168 | verwerfen | zu alt, vor dem Fenster |
| 195 | verwerfen | schon gesehen |
| 203 | annehmen | neu, das Fenster rückt auf **172 bis 203** |
| 171 | verwerfen | jetzt zu alt (und ohnehin schon gesehen) |
| 190 | verwerfen | wurde gerade eben angenommen, also Wiederholung |

**c)** Pakete nehmen im Internet verschiedene Wege und überholen sich. Echte, nur verspätete Pakete gingen sonst verloren.

</details>

### Aufgabe 12 – Schlüssel aushandeln und SAs zählen

a) Zwei Gateways vereinbaren per Diffie-Hellman einen Schlüssel: p = 23, g = 5. Köln wählt a = 7, Berlin wählt b = 9. Berechne A, B und K von beiden Seiten.\
b) Eine Firma hat **5 Standorte**. Jeder soll mit jedem direkt verbunden sein. Wie viele Verbindungen und wie viele ESP-SAs sind das mindestens?\
c) Wie viele sind es, wenn alle nur mit der Zentrale verbunden sind? Nenne einen Nachteil.

<details><summary>Lösung</summary>

**a)** Quadrieren und reduzieren: 5² = 25 ≡ 2, 5⁴ ≡ 4, 5⁸ ≡ 16.
- A = 5⁷ = 5⁴ · 5² · 5 ≡ 4 · 2 · 5 = 40 ≡ **17**
- B = 5⁹ = 5⁸ · 5 ≡ 16 · 5 = 80 ≡ **11**
- Köln: K = 11⁷. 11² = 121 ≡ 6, 11⁴ ≡ 36 ≡ 13, also 11⁷ ≡ 13 · 6 · 11 = 858 ≡ **7**
- Berlin: K = 17⁹. 17² = 289 ≡ 13, 17⁴ ≡ 169 ≡ 8, 17⁸ ≡ 64 ≡ 18, also 17⁹ ≡ 18 · 17 = 306 ≡ **7**

Beide erhalten K = 7. In echt sind die Zahlen riesig, und aus K werden erst die eigentlichen Schlüssel abgeleitet.

**b)** 5 · 4 / 2 = **10 Verbindungen**, je Richtung eine SA: **20 SAs**.

**c)** 4 Verbindungen, **8 SAs**. Nachteil: Fällt die Zentrale aus, sind alle Standorte getrennt. Außerdem läuft jeder Verkehr zwischen zwei Filialen über die Zentrale.

</details>

---

## Kannst du das ohne Nachsehen?

- [ ] IPsec in drei Sätzen erklären, mit einem Alltagsbild
- [ ] die vier Schutzziele nennen und sagen, womit sie erreicht werden
- [ ] AH und ESP unterscheiden
- [ ] beide Modi aufzeichnen und für einen Fall den richtigen wählen
- [ ] erklären, wie IKEv2, SA, SPI und ESP zusammenspielen
- [ ] sagen, was ein VPN **nicht** schützt
