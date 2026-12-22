### Abschnitt 1 – Folien 251–254: NSA und SA

*Hinweis: Die Fragen hat Niklas nicht selbst beantwortet. Alle Antworten sind Musterlösungen von Claude.*

**Begriffe**
- **Kernnetz:** der Teil hinter den Funkzellen. Er übernimmt Anmeldung, Sitzungen und die Weiterleitung ins Datennetz. Für LTE ist das der EPC (MME, S-GW, P-GW), für 5G der 5GC (u. a. AMF, SMF, UPF).
- **Anker:** die Zelle, über die die Steuerung läuft (Anmeldung, Mobilität, Zellwechsel). Fällt der Anker aus, ist die Verbindung weg.
- **NSA / EN-DC:** NR-Funk zusätzlich zu LTE. LTE ist Anker (Master), dahinter steht der EPC. Die Nutzdaten können über NR laufen.
- **SA:** NR allein, dahinter steht der 5G-Kern (Steuerung über AMF, Nutzdaten über UPF).
- **DC (Dual Connectivity):** **zwei Funkknoten** bedienen ein Gerät, es gibt **ein** Kernnetz. Bei CA (KP9) ist es ein Knoten mit einem Scheduler.

---

**F1 (Quiz): Das Display zeigt „5G“. Welche Aussage ist richtig?**
→ ✅ Das Symbol verrät nicht, ob dahinter der EPC oder der 5G-Kern steht.
- ❌ „am 5G-Kern angemeldet“: Auch bei NSA steht 5G im Display, die Anmeldung läuft dort aber über LTE zur MME.
- ❌ „Anmeldung über die AMF“: Das gilt nur bei SA.
- ❌ „Slicing automatisch verfügbar“: Slicing ist eine Funktion des 5G-Kerns, gibt es also nur bei SA.

**F2 (Quiz): Steuerweg bei NSA nach EN-DC?**
→ ✅ LTE-Zelle → MME im LTE-Kern.
- ❌ NR-Zelle → AMF: Das ist SA.
- ❌ NR-Zelle → MME, LTE nur Reserve: Es ist umgekehrt, LTE ist der Master/Anker.
- ❌ direkt zur UPF: Die UPF leitet Nutzdaten weiter und ist keine Steuerfunktion.

**F3 (Quiz): „Funkgeneration und Kernnetz sind getrennte Achsen“ heißt …**
→ ✅ Funk (LTE/NR) und Kern (EPC/5GC) lassen sich unterschiedlich kombinieren. NSA = NR-Funk + LTE-Anker + EPC.
- ❌ „DC = zwei Kernnetze“: DC heißt zwei Funkknoten und ein Kern.
- ❌ „NR ohne Kernnetz“: Jeder Zugang braucht einen Kern.
- ❌ „5G-Kern braucht immer LTE-Anker“: Bei SA gibt es gar keinen LTE-Anker.

**F4 (Anwenden): Umstieg im Campusnetz**
Gegeben: heute NSA (EN-DC). Wunsch 1: eigener QoS-Flow mit 5QI und eigener Slice für die Robotersteuerung. Wunsch 2: Die Roboter sollen weiterlaufen, wenn die LTE-Zelle abgeschaltet ist. Annahme: Die NR-Abdeckung reicht überall, alle Roboter unterstützen NR.

- **Modellwahl:** zwei Betriebsarten. NSA/EN-DC = LTE-Anker + EPC. SA = NR + 5GC. Die gewünschten Funktionen hängen am **Kern**, nicht am Funk.
- **a) Betriebsart: SA**
  - Wunsch 1: QoS-Flows mit 5QI und Network Slicing sind Funktionen des 5G-Kerns. Im EPC gibt es nur EPS-Bearer mit QCI (KP9). Deshalb braucht man den 5GC, also SA.
  - Wunsch 2: Bei NSA läuft die Steuerung über die LTE-Zelle (Anker). Ist sie aus, kann der NR-Zweig nicht allein weiter, und die Verbindung bricht ab. Bei SA ist LTE gar nicht beteiligt, die Wartung der LTE-Zelle stört also nicht.
- **b) Kosten / was neu muss:**
  - Einen 5G-Kern aufbauen und betreiben, mindestens AMF, SMF und UPF, dazu Teilnehmerdaten und Authentisierung (→ A2). Der EPC reicht nicht.
  - Die Roboter müssen SA unterstützen (Gerätefähigkeit, Konfiguration, SIM/Profil).
  - Die NR-Abdeckung muss **allein** tragen, weil LTE nicht mehr als Rückfallebene für die Steuerung da ist. Abdeckung und Kapazität neu prüfen.
  - Gewinn: 5G-Kernfunktionen (QoS-Flows, Slicing) und keine Abhängigkeit mehr von der LTE-Zelle.
- **c) Prüfung, ob ein Roboter SA nutzt** (die Messung muss die beiden Fälle unterscheiden):
  - Im Kernnetz nachsehen: Ist der Roboter bei der **AMF** (5GC) registriert oder bei der **MME** (EPC)?
  - Gerätediagnose bzw. Zellinfo: Ist **nur eine NR-Zelle** aktiv, oder gibt es zusätzlich eine LTE-Zelle als Master (EN-DC)?
  - Praxistest: LTE-Zelle abschalten. Bleibt der Roboter verbunden, ist es SA.
- **Gültigkeitsgrenze:** Betrachtet ist nur der Lehrfall EN-DC. Die Norm kennt weitere NSA-Kombinationen, die hier nicht behandelt sind. Außerdem sagt die Betriebsart nichts über die Latenz: Liegt die Anwendung weit weg, antwortet auch ein SA-Netz langsam (→ A5).

---

**Begriffskarte (Kurzform)**
- **NSA (EN-DC)** – wann: „Welcher Kern / Anker steht hinter 5G?“ – NR + LTE-Anker + EPC, Steuerung über LTE → MME, Dienstgüte über EPS-Bearer/QCI – Falle: „5G“-Symbol = 5G-Kern; „NR wird bei NSA nicht genutzt“.
- **SA** – NR + 5GC, Steuerung über NR → AMF, Nutzdaten → UPF, QoS-Flows/5QI und Slicing – Falle: SA mit „schneller“ gleichsetzen (die Latenz hängt am ganzen Weg).
- **DC vs. CA** – DC: zwei Funkknoten, zwei Scheduler, ein Kern. CA: ein Knoten, ein Scheduler, mehrere Träger.
- **Erkennen** – am Anmeldeort (MME oder AMF) und an der aktiven Zelle (LTE-Master ja/nein), nicht am Display.
