# KP01 – Quiz: System und Signalmodell

**1.** Im Campusnetz senden gerade viele Kameras gleichzeitig Video über dieselbe Antenne. Ein Roboter hat an seinem Standort ein sehr starkes Funksignal, reagiert aber trotzdem zu spät. Was ist die wahrscheinlichste Erklärung?
- a) ✅ Die Kameras belegen die Funkressourcen, sein Paket wartet auf einen Slot
- b) Sein Signal ist eigentlich zu schwach *(widerspricht der Aufgabe)*
- c) Die Wellenlänge ist für Roboter zu kurz *(die Wellenlänge hängt von der Frequenz ab, nicht vom Gerät)*
- d) Ein starkes Signal führt automatisch zu höherer Latenz *(kein solcher Zusammenhang)*

*Signalstärke ≠ zugeteilte Ressourcen (Ebene RAN-Protokolle).*

**2.** Aus welchen zwei Hauptteilen besteht ein vollständiges 5G-System?
- a) ✅ NR (Funkschnittstelle) und 5G Core (Kernnetz)
- b) LTE und NR *(das ist Non-Standalone, eine Übergangslösung)*
- c) NR und IMT-2030 *(IMT-2030 ist der Rahmen für 6G)*
- d) UE und RAN *(Endgerät und Funkzugang, ohne Kernnetz)*

**3.** Warum sitzt der LNA direkt hinter der Empfangsantenne?
- a) ✅ Das Rauschen des ersten Verstärkers lässt sich später nicht mehr entfernen
- b) Er muss das Signal möglichst laut abstrahlen *(Aufgabe des PA beim Senden)*
- c) Er wandelt das Signal in Zahlen um *(Aufgabe des ADC)*
- d) Er schiebt das Signal auf die Trägerfrequenz *(Aufgabe des Mischers)*

**4.** Wie groß ist die Wellenlänge bei 3,5 GHz ungefähr?
- a) ✅ ≈ 8,6 cm *(λ = 3·10⁸ / (3,5·10⁹))*
- b) ≈ 86 cm *(um Faktor 10 verrechnet)*
- c) ≈ 0,86 cm *(um Faktor 10 verrechnet)*
- d) ≈ 1,1 cm *(Wert für 28 GHz)*

**5.** Wie viel Leistung sind 23 dBm ungefähr?
- a) ✅ ≈ 200 mW *(20 dBm = 100 mW, +3 dB ≈ ×2)*
- b) 23 mW *(dBm-Wert direkt als mW gelesen)*
- c) ≈ 2000 mW *(das wären 33 dBm)*
- d) ≈ 100 mW *(das sind 20 dBm)*

**6.** Zwei unkorrelierte Störer kommen mit je −80 dBm an. Gesamtleistung?
- a) ✅ ≈ −77 dBm *(in mW addieren → ×2 → +3 dB)*
- b) −160 dBm *(verbotene direkte dBm-Addition)*
- c) ≈ −74 dBm *(kohärent gleichphasiger Fall, +6 dB)*
- d) −80 dBm *(der zweite Störer würde ignoriert)*

**7.** Zwei gleich starke Signale sind kohärent und genau gleichphasig. Um wie viel steigt die Leistung gegenüber einem Signal?
- a) ✅ +6 dB *(Amplitude 2a → Leistung 4a² → ×4)*
- b) +3 dB *(gilt nur für unkorrelierte Quellen)*
- c) 0 dB *(es kommt ein zweites Signal dazu)*
- d) +2 dB *(keine sinnvolle Herleitung)*

**8.** Ein reelles Signal enthält Frequenzen bis 25 MHz. Welche Abtastrate ist mindestens nötig?
- a) ✅ mehr als 50 Mio. Samples/s *(f_s > 2B)*
- b) genau 25 Mio. Samples/s *(nur 1 × B → Aliasing)*
- c) mehr als 12,5 Mio. Samples/s *(B halbiert statt verdoppelt)*
- d) Abtastrate egal, solange genug Bits *(Bits = Genauigkeit, nicht Messhäufigkeit)*

**9.** Welche SQNR liefert ein idealer 14-Bit-ADC bei voll ausgesteuertem Sinus?
- a) ✅ ≈ 86 dB *(6,02 · 14 + 1,76)*
- b) ≈ 86 dBm *(falsche Einheit: SQNR ist ein Verhältnis)*
- c) ≈ 14 dB *(Bits direkt als dB gelesen)*
- d) ≈ 1,76 dB *(nur die Konstante, ohne Bit-Anteil)*

**10.** Eine Kamera kommt mit −30 dBm an, ein Roboter gleichzeitig mit −90 dBm. Der Empfänger hat einen 8-Bit-ADC. Was ist das Hauptproblem?
- a) ✅ Der Dynamikbereich (≈ 50 dB) reicht nicht für 60 dB Abstand, der Roboter geht im Rauschen unter
- b) Die Kamera ist zu leise *(sie ist das stärkste Signal)*
- c) Die Pegel müssen zu −120 dBm addiert werden *(dBm nie direkt addieren)*
- d) Die Wellenlänge des Roboters ist zu lang *(hat mit dem Pegelabstand nichts zu tun)*

*Zu 10: dBm − dBm = dB → 60 dB. Abhilfe: mehr Bits, Leistungsregelung (Kamera sendet leiser), Filter.*
