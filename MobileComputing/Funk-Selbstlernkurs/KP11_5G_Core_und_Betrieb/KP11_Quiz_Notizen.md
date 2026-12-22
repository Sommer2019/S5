# KP11 – Abschlussquiz: Fragen mit allen Antworten

**1. Campusnetz als NSA (EN-DC), die LTE-Zelle wird zur Wartung abgeschaltet. Was passiert mit einem verbundenen Roboter?**
- a) Nichts, die Daten liefen ohnehin über NR. (Die Steuerung und der Anker liefen über LTE, daran hängt alles.)
- b) ✅ Er verliert die Verbindung, weil Steuerung und Anker über LTE liefen.
- c) Er wechselt ohne Unterbrechung zur AMF im 5G-Kern. (Bei EN-DC gibt es keinen 5G-Kern.)
- d) Nur seine Datenrate halbiert sich. (Ohne Anker kann auch der NR-Zweig nicht weiter.)

**2. Der Roboter ist registriert, aber der Ping zum Server kommt nicht durch. Welche Funktion richtet den Datenweg ein und steuert die UPF?**
- a) AMF (zuständig für Zugang und Mobilität, nicht für Sitzungen)
- b) ✅ SMF
- c) NRF (Verzeichnis der Netzfunktionen)
- d) AUSF (Authentisierung)

**3. Die SMF fällt aus. R7 hat eine aktive Sitzung, R8 wird gerade eingeschaltet. Was gilt?**
- a) R7 stoppt, R8 kommt nicht ins Netz. (Laufende Daten brauchen die SMF nicht.)
- b) ✅ R7 läuft weiter. R8 ist registriert, bekommt aber keine Daten.
- c) R7 läuft weiter, R8 kommt gar nicht ins Netz. (Die Registrierung braucht nur AMF, AUSF und UDM.)
- d) Beide laufen normal, weil die SBA die SMF ersetzt. (Die SBA ist eine Architektur, keine Ersatzfunktion.)

**4. AS-Sicherheit ist aktiv, die Anwendung nutzt kein TLS. Wo ist das Kamerabild ungeschützt?**
- a) Nirgends, AS schützt bis zum Server. (AS endet an der gNB.)
- b) Nur auf der Funkstrecke. (Genau die schützt AS.)
- c) ✅ Zwischen gNB und Server (Transport, Kern, Datennetz).
- d) Nirgends, weil NAS die Nutzdaten schützt. (NAS schützt nur die Steuernachrichten.)

**5. QoS-Flow mit 5QI 82 für die Steuerung, aber auf demselben DRB wie das Video, und der Scheduler bedient der Reihe nach. Was bringt das bei hoher Last?**
- a) Volle Wirkung, der 5QI garantiert 10 ms. (Der 5QI verweist nur auf Eigenschaften und garantiert nichts.)
- b) ✅ Kaum etwas. Die Kennung wirkt erst, wenn Zuordnung und Scheduler sie umsetzen.
- c) Automatisch ein eigener Slice. (Ein Slice entsteht nicht durch einen 5QI.)
- d) Der QFI überholt alle Videopakete. (Der QFI ist nur ein Name.)

**6. Die Steuerung braucht 3 % der Zelle, reserviert sind fest 30 %. Was ist der Preis?**
- a) Keiner, die Reserve wird automatisch weiterverteilt. (Feste Reservierung bleibt reserviert.)
- b) ✅ Etwa 27 % bleiben leer und fehlen Video und Updates.
- c) Die Steuerung wird langsamer. (Unsinn, zu viel Platz verlangsamt nicht.)
- d) Die Steuerung braucht einen eigenen Kern. (Reservierung hat mit dem Kern nichts zu tun.)

**7. f_s = 122,88 MS/s, je 16 bit für I und Q, 2 Ströme, unkomprimiert. Wie groß ist die Sample-Nutzlast?**
- a) ≈ 3,93 Gbit/s (N = 2 vergessen)
- b) ✅ ≈ 7,86 Gbit/s (122,88·10⁶ · 32 bit · 2)
- c) ≈ 15,7 Gbit/s (I/Q doppelt gezählt)
- d) ≈ 7,86 Mbit/s (Mega statt Giga)

**8. Nachts sinkt der Verkehr auf ein Zehntel. Welche Verbindung trägt dann etwa ein Zehntel der Bitrate?**
- a) Fronthaul mit Rohsamples (läuft im festen Takt weiter)
- b) ✅ Midhaul und Backhaul (Pakete)
- c) Alle gleichermaßen (Der Fronthaul hängt nicht von der Last ab.)
- d) Keine (Pakete folgen der Last.)

**9. Funk 1 + Scheduling 2 + RAN 1 + Transport 10 + Anwendung 6 ms. Edge senkt den Transport auf 2 ms. Wie groß ist der relative Gewinn?**
- a) ✅ 40 % (ΔT = 8 ms, 8/20)
- b) ≈ 67 % (auf die neue Zeit 12 ms bezogen)
- c) 80 % (nur die Senkung des Transportanteils, 8/10)
- d) 8 % (ms mit % verwechselt)

**10. RSRP, SINR, BLER und Zuweisung sind gut, der Ping auch, nur die Antwortzeit der Bildauswertung ist hoch. Welche Hypothese passt?**
- a) Schlechte Funkversorgung (Dann wären RSRP, SINR und BLER schlecht.)
- b) Überlastete Zelle (Dann wäre die Zuweisung schlecht.)
- c) Transportstau (Dann wäre auch der Ping schlecht.)
- d) ✅ Anwendung bzw. Server überlastet
