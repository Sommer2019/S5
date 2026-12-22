### Abschnitt 2 – Folien 255–259 + 265: Funktionen des 5G Core, SBA, Registrierung, Sicherheit

**Begriffe**
- **AMF:** Zugang und Mobilität. Sie ist der Ansprechpartner des Geräts für Anmeldung und Zellwechsel (übernimmt die Rolle der MME aus KP9).
- **SMF:** richtet PDU-Sitzungen ein, ändert sie und baut sie ab. Sie steuert die UPF.
- **UPF:** leitet die Nutzdaten zwischen Funkzugang und Datennetz weiter. Sie ist die einzige Funktion in diesem Bild, durch die Nutzdaten fließen.
- **UDM:** verwaltet die Teilnehmerdaten und entschlüsselt die SUCI. **AUSF:** unterstützt die Authentisierung.
- **PCF:** liefert Richtlinien, z. B. für die Dienstgüte. **NRF:** Verzeichnis, über das sich die Netzfunktionen gegenseitig finden.
- **SBA:** Die Kontrollfunktionen bieten standardisierte Dienste an und nutzen sie gegenseitig (Entdeckung, Autorisierung, gesicherte Schnittstellen). Die Nutzdaten laufen **nicht** über die SBA.
- **PDU-Sitzung:** stellt den Datenzugang zu einem Datennetz bereit. **Registriert ≠ Datenverbindung.**
- **SUCI:** verdeckte Teilnehmerkennung, damit auf dem Funk niemand die dauerhafte Identität mitlesen kann.
- **Schutzabschnitte:** AS = Funkstrecke (Roboter ↔ gNB), NAS = Steuernachrichten (Roboter ↔ AMF), TLS = Anwendung ↔ Server. Die Schlüssel werden getrennt abgeleitet, damit die Sicherheitsbereiche getrennt bleiben. **Funkverschlüsselung ersetzt keine Ende-zu-Ende-Sicherheit.**
- **Ablauf:** Registrierung anfordern (mit SUCI) → Authentisierung (AMF → AUSF → UDM) → Registrierung abschließen (AMF meldet sich beim UDM) → PDU-Sitzung (AMF → NRF → SMF → PCF → UPF) → Nutzdaten (gNB → UPF → Datennetz).

---

**F1 (Quiz): Ein Roboter ist registriert, aber er kann keine Daten senden. Was fehlt?**
→ ✅ eine PDU-Sitzung (die SMF richtet den Weg in der UPF ein).
- ❌ Authentisierung und ❌ SUCI: Beide gehören zur Registrierung und sind schon erledigt.
- ❌ NRF-Eintrag: In der NRF melden sich Netzfunktionen an, keine Geräte.

**F2 (Quiz): Was beschreibt die SBA?**
→ ✅ Kontrollfunktionen bieten standardisierte Dienste an und nutzen sie. Die NRF hilft beim Finden.
- ❌ „Kamerabild über den Bus“: Die Nutzdaten nehmen einen eigenen Weg über gNB und UPF.
- ❌ Funk-Protokollstapel: Das hat mit der SBA nichts zu tun.
- ❌ „Ersatz für die UPF“: Die SBA ersetzt keine Funktion.

**F3 (Quiz): AS-Sicherheit ist aktiv. Ist das Kamerabild von der gNB bis zum Server geschützt?**
→ ✅ Nein. AS endet an der gNB. Den Schutz von Ende zu Ende muss die Anwendung liefern, z. B. mit TLS.
- ❌ „NAS schützt Nutzdaten“: NAS schützt nur die Steuernachrichten.
- ❌ „mit SUCI“: Die SUCI verdeckt nur die Kennung und verschlüsselt keine Nutzdaten.

**F4 (Anwenden): Ausfall-Tabelle**
Gegeben: R7 ist registriert, hat eine aktive Sitzung und sendet sein Kamerabild. R8 wird gerade eingeschaltet. Es fällt immer genau eine Funktion aus, R7 bleibt in seiner Zelle.

✏️ *Ergänzt (fehlte): Modellwahl: Ich teile die Funktionen in Kontrollfunktionen und Nutzdatenweg ein. Laufende Daten brauchen nur gNB → UPF → Datennetz. Neue Geräte brauchen dagegen die Kontrollfunktionen für Registrierung und PDU-Sitzung.*

| Ausfall | Kamerabild von R7 | R8 | Begründung |
|---|---|---|---|
| AUSF (Beispiel) | läuft weiter | gar nicht registriert | keine Authentisierung |
| AMF | läuft weiter | gar nicht registriert | Es gibt keine Stelle, die Zugang und Mobilität steuert. Jede Anmeldung kommt bei der AMF an. |
| SMF | läuft weiter | registriert, aber ohne Daten ✏️ *Korrektur: Statt nur „nein“: Die Registrierung klappt, weil AMF, AUSF und UDM laufen. Nur die PDU-Sitzung scheitert.* | Es können keine neuen PDU-Sitzungen aufgebaut werden, also gibt es keinen Datenweg über die UPF. |
| UPF | stoppt sofort | registriert, aber ohne Daten ✏️ *Korrektur: Dieser Eintrag fehlte. Die Anmeldung braucht keine UPF. Die SMF kann aber keinen Weg einrichten, also gibt es keine PDU-Sitzung.* | Der Nutzdatenweg fehlt. |
| UDM | läuft weiter | gar nicht registriert | Es fehlen Teilnehmerdaten und Prüfdaten, und die SUCI kann nicht entschlüsselt werden. ✏️ *Präzisiert: R7 läuft weiter, weil die AMF sein Profil schon hat. Erst neue Abfragen scheitern.* |

**b) Bringt / kostet**
- Bringt: Steuerung und Nutzdaten lassen sich getrennt skalieren. ➕ Eine UPF kann nah an der Halle stehen, während die Steuerung zentral bleibt (→ A5). ➕ Ein Ausfall in der Steuerung stoppt die laufenden Daten nicht.
- Kostet: mehr Kommunikation zwischen den Funktionen. ➕ Außerdem müssen mehr Funktionen betrieben werden.

**c) Gültigkeitsgrenze**
Will R7 die Zelle wechseln, klappt das bei einem AMF-Ausfall nicht, denn dafür wird die AMF gebraucht. ➕ Allgemein gilt „laufende Daten fließen weiter“ nur, solange R7 nichts Neues braucht: keinen Zellwechsel, keine neue oder geänderte Sitzung, keine neue Anmeldung. ➕ Außerdem ist das Bild ein vereinfachter Ausschnitt. Reale Netze haben Zeitgeber und meist doppelt vorhandene Funktionen.

---

**Begriffskarte (Kurzform)**
- **Wer macht was:** AMF Zugang/Mobilität · SMF Sitzungen · UPF Nutzdaten · UDM/AUSF Teilnehmerdaten/Prüfung · PCF Richtlinien · NRF Verzeichnis.
- **Ausfallregel:** Fällt eine Kontrollfunktion aus, laufen bestehende Daten weiter, aber Neues geht nicht. Fällt die UPF aus, stoppen die Daten, die Registrierung bleibt bestehen.
- **Registrierung vs. PDU-Sitzung:** Erreichbarkeit (Ausweis) vs. Datenzugang (Schlüssel). Falle: beides gleichsetzen.
- **Sicherheit:** AS endet an der gNB, NAS an der AMF, Ende zu Ende schützt nur die Anwendung (TLS). Falle: Funkverschlüsselung = Ende-zu-Ende-Schutz.
- **SBA:** gilt nur für die Kontrollfunktionen. Falle: Nutzdaten über den Dienste-Bus.
