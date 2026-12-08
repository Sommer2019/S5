# Musterlösung Probeklausur Virtualisierung und Cloud Computing

Zu [`Probeklausur_Cloud.md`](Probeklausur_Cloud.md).

- Die Stichpunkte sind ein **Erwartungshorizont**. Eigene Formulierungen mit den Kernpunkten bekommen volle Punkte.
- Grundlage sind die Foliensätze `01_Virt_Cloud_gesamt`, `02_Cloud_bis0812_gesamt` und `03_Cloud-Computing-Gesamt`, inklusive der Kontrollfragen und Quiz-Lösungen auf den Folien.
- Für Teil F dient das [Weinkeller-Konzept](Weinkeller_AWS_Cloud-Native_Konzept.md) als Beispiel.
- Angaben, die über die Folien hinausgehen (Paragraphen, Daten), sind als **Zusatzwissen** markiert.
- **[veränderlich]** markiert Werte, die sich bei Anbietern oder im Recht ändern können.

---

## Teil A – Virtualisierung (22 P.)

### A1 – Hypervisor (7 P.)

**a) (2 P.)**
- **Was er ist:** Der Hypervisor (auch Virtual Machine Monitor, VMM) ist die Funktion in der Virtualisierungsschicht, die den VMs die echten Ressourcen zur Verfügung stellt und sie verwaltet.
- **Wie er arbeitet:**
  - In der von-Neumann-Architektur hat alles eine Speicheradresse. Der Hypervisor bildet echte Hardware-Adressen auf **virtuelle Adressen** ab („mappen“) und stellt sie den Gast-Betriebssystemen bereit.
  - So entstehen virtuelle CPUs, virtueller Arbeitsspeicher, virtuelle Festplatten und virtuelle Netzwerkadapter. Einer virtuellen Festplatte ist z. B. das darunterliegende RAID egal.
- **Aufgaben:**
  - Ressourcen zuteilen, auch mit Over-Commitment.
  - VMs voneinander und vom Host **isolieren**.
  - Privilegierte Zugriffe der Gäste **abfangen** und weiterleiten.
  - VMs erzeugen, starten, stoppen und migrieren.

**b) (3 P.)**

| | Typ 1 („Bare Metal“) | Typ 2 („hosted“) |
|---|---|---|
| Läuft auf | direkt auf der Hardware. Die Schicht ist im Grunde selbst ein Betriebssystem. | einem normalen Betriebssystem, als Anwendung |
| Einsatz | Rechenzentrum, Server | lokale PCs, Entwicklung, Test |
| Beispiele | VMware vSphere ESXi, Hyper-V Server, Xen, KVM | VMware Workstation, VirtualBox, Parallels Desktop, bhyve, Hyper-V unter Windows 10/11 |
| Overhead | gering | höher: Systemaufrufe laufen zusätzlich durch den Kernel des Host-Betriebssystems |

- **KVM (1 P.):**
  - KVM ist ein Modul des Linux-Kernels. Es verwendet **QEMU** zur Hardware-Virtualisierung und kann als Erweiterung von QEMU gelten.
  - **Argument Typ 1:** Der Linux-Kernel selbst wird zum Hypervisor, und QEMU gilt als integraler Teil von KVM.
  - **Argument Typ 2:** Es läuft ein vollwertiges Allzweck-Betriebssystem (Linux), und QEMU läuft als Prozess darauf.
  - Die Folien sagen dazu: Es ist nicht klar definiert. Nutanix AHV basiert auf KVM.
- **Zusatz (nicht verlangt):**
  - **Hyper-V** isoliert Gäste in Partitionen. Eine Elternpartition mit Windows Server erzeugt und verwaltet Kindpartitionen.
  - **Xen** nutzt Domänen: Die privilegierte `dom0` verwaltet die unprivilegierten `domU`.
  - Die Folie nennt Amazon EC2 als Xen-Nutzer. Das gilt historisch. Heute nutzt AWS das Nitro-System mit einem KVM-basierten Hypervisor.

**c) (2 P.)**
- **Vorteile im RZ, drei davon (1,5 P.):**
  - Die Hardware muss nicht mehr zur Anwendung passen. Man kauft die preis-/leistungseffektivsten Maschinen.
  - Ersatz und Wartung der Hardware werden einfacher.
  - **Bessere Auslastung durch Ressourcen-Pools.** Lastspitzen werden aus dem Pool bedient, Käufe lassen sich verzögern.
  - Automatisierte Verwaltung: VMs werden nach Bedarf erzeugt und konfiguriert.
  - **Weniger Energie und Platz** durch Konsolidierung.
  - **Notfallplanung bzw. Hochverfügbarkeit:** VMs lassen sich zwischen Pools verschieben, Live-Migration macht Hardware-Wartungsfenster überflüssig, SLAs sind leichter einzuhalten.
  - Isolation macht Mandantenfähigkeit und Self-Service über ein Rollenkonzept möglich.
- **Nachteile (0,5 P.):**
  - Die Abstraktionsschicht verbraucht selbst Ressourcen. Heute ist das gering.
  - Es gibt zunächst **mehr Systeme** zu betreiben: VMs plus physische Infrastruktur. Management-Werkzeuge gleichen das aus.
  - Auch akzeptiert: Fällt ein Host aus, sind viele VMs betroffen, wenn kein HA eingerichtet ist.

### A2 – Over-Commitment (5 P.)

**a) (2 P.)**
- **CPU:**
  - vCPUs = 10 · 4 + 6 · 8 = 40 + 48 = **88**
  - 88 / 32 = **2,75 : 1**
- **RAM:**
  - VM-RAM = 10 · 32 + 6 · 64 = 320 + 384 = **704 GB**
  - 704 / 512 = **1,375 : 1**, also 137,5 %

**b) (1 P.)**
- **Warum:** Man nimmt an, dass nicht alle VMs ihre Ressourcen gleichzeitig ausreizen. Das bringt bessere Auslastung, Konsolidierung und weniger Kosten.
- **Bei Übertreibung:** Es wird langsam.
  - **Prozesse müssen auf CPU-Zeit warten.**
  - **Arbeitsspeicher wird auf den Datenträger ausgelagert (Paging)**, was massive Leistungseinbrüche bringt.
  - RAM-Over-Commitment ist meist kritischer als CPU-Over-Commitment.

**c) (2 P.)**
- **Rechnung:** Nach dem Ausfall laufen 2 · 704 GB = 1 408 GB VM-RAM auf 512 GB. Das ergibt **2,75 : 1**. Das liegt weit über 1,5 : 1, also **nicht akzeptabel**: starkes Paging, die VMs wären praktisch unbenutzbar (1 P.).
- **Abhilfen, zwei davon (1 P.):**
  - **Reservekapazität bzw. HA-Admissions-Control (N+1).** Im 2-Host-Cluster darf jeder Host nur so belegt sein, dass der andere alles tragen kann: höchstens 512 GB · 1,5 = 768 GB VM-RAM insgesamt, also ca. 384 GB je Host.
  - Einen dritten Host ergänzen.
  - **Neustart-Prioritäten:** Nur kritische VMs werden neu gestartet.
  - VMs richtig dimensionieren (Right-Sizing).
  - Speicher-Reservierungen und -Limits setzen.

### A3 – Paravirtualisierung (3 P.)

- **Problem (1 P.):**
  - Systemaufrufe aus dem User Space des Gastes laufen in dessen Kernel Space. Der „denkt“, er spricht mit der Hardware, aber der Hypervisor fängt die Anfrage ab.
  - Bei Typ 2 geht sie zusätzlich durch den Kernel des Host-Betriebssystems.
  - Das ist **ineffizient**.
- **Funktion (1 P.):**
  - Der paravirtualisierte Hypervisor bietet dem Gast **spezielle Zugriffspunkte bzw. API-Aufrufe** (Hypercalls), die Systemaufrufe direkt an die Hardware leiten.
  - Dafür muss der Gast **wissen, dass er virtualisiert ist**: angepasstes Betriebssystem bzw. angepasste Treiber, z. B. virtio.
  - Die völlige Kapselung wird dabei etwas aufgehoben.
- **Vorteil (0,5 P.):** **Effizienzsteigerung**, vor allem bei I/O.
- **Nachteil (0,5 P.):**
  - Der Gast muss angepasst sein bzw. passende Treiber haben.
  - Nicht jeder Hypervisor und nicht jedes Betriebssystem unterstützt das.
  - Die Isolation wird geringer.
  - Laut Folie müssen Gast und Gastgeber „wichtig genug“ sein, damit sich der Aufwand lohnt.

### A4 – VMs im Netzwerk (3 P., je 0,75 P.)

1. **Internal:** Kommunikation nur zwischen den VMs des Virtual Hosts.
2. **NAT:** Die Adresse der VM wird auf die des Hosts übersetzt. Die VM kommt ins Netz, ist aber als Teil des Hosts maskiert und nicht als eigener Teilnehmer ansprechbar.
3. **Bridged:** Die VM ist ein eigener Netzwerkteilnehmer mit eigener IP. Erinnerung: Ein Switch ist eine Multiport-Bridge.
4. **Host-Only:** Die VM kommuniziert nur mit dem Host und ggf. anderen VMs.

### A5 – Konsolidierung und Speicher (4 P.)

**a) (2 P.)**
- **„Zu Fuß“:**
  1. Das Altsystem sichern (Backup).
  2. Das gleiche Betriebssystem in der neuen VM aufsetzen.
  3. Die Anwendungen installieren.
  4. Daten aus dem Backup importieren.
- **Vorteil von „zu Fuß“:** Alter Ballast wird nicht mitgeschleppt, vor allem keine speziellen Hardware-Treiber.
- **Automatisiert:** Mit einem **P2V-Konverter** (Physical to Virtual):
  - **VMware vCenter Converter**
  - **Azure Site Recovery**: macht physische Server zu Azure-VMs und repliziert VMs zwischen Regionen
  - Microsoft Virtual Machine Converter ist abgekündigt.
- **Bezug zur Cloud:** Liegt der Server einmal als VM vor, ist der Weg in die Cloud trivial: Die VM wird hochgeladen. Für große Datenmengen gibt es Offline-Transfer, z. B. AWS Snowball beim Ukraine-Beispiel.

**b) (1 P.)**
- **Thin Provisioning:** Die virtuelle Platte belegt nur den tatsächlich geschriebenen Platz und wächst bei Bedarf. Das spart Platz und erlaubt Over-Commitment des Datastores.
- **Thick Provisioning:** Die volle Größe wird sofort reserviert (lazy oder eager zeroed). Die Leistung ist planbar, es gibt kein Überbuchungsrisiko.
- **Risiko Thin:** Wächst die Summe der Platten über die physische Kapazität, **läuft der Datastore voll**. Dann bleiben alle VMs darauf stehen oder pausieren. Das erfordert Monitoring.

**c) (1 P.)** **Ein Snapshot ist kein Backup.**
- Er hält den Zustand zu einem Zeitpunkt fest, meist als Delta-Datei, und eignet sich zum **schnellen Zurückrollen**, z. B. vor Updates.
- Er hängt aber von der Basisplatte auf **demselben Storage** ab. Fällt der Storage aus oder wird er verschlüsselt (Ransomware), ist beides weg.
- Lange gehaltene Snapshots wachsen und verschlechtern die Leistung.
- Ein Backup gehört auf ein getrenntes Medium bzw. an einen anderen Ort (3-2-1-Regel), und der Restore muss getestet werden.

---

## Teil B – Container, Docker, Kubernetes (18 P.)

### B1 – Container vs. VM (4 P.)

**a) (2 P.)**
- **Definition:** Ein Container ist eine Kapselung bzw. Sandbox, die **auf einem Betriebssystem läuft und dessen Dienste (Kernel) nutzt**. Technisch ist er ein normaler Linux-Prozess mit eigenen Namespaces und einer eigenen cgroup.
- **Isolation:** viel geringer als bei einer VM. Es gibt keinen eigenen Kernel, alle Container teilen den Host-Kernel. Die Rechte müssen deshalb eingeschränkt werden.
- **Ressourcen:** Es gibt kein eigenes Gast-Betriebssystem. Das bedeutet keine Lizenzkosten und keine Administration je Instanz (Updates, Backups) und keine ungenutzten Betriebssystemteile. Container starten in Sekunden und sind „superschnelle, leichtgewichtige VMs“.
- **Betriebssystem:** Container sind betriebssystemabhängig. Eine VM bringt ein beliebiges Gast-Betriebssystem mit.

**b) (1 P.)** **(ii) ist korrekt.**
- Container nutzen den Kernel des Hosts: Linux-Container brauchen einen Linux-Kernel, Windows-Container einen Windows-Kernel.
- Unter Windows laufen Linux-Container nur über WSL 2 bzw. eine Linux-VM (Docker Desktop). Dort laufen sie dann faktisch auf Linux.

**c) (1 P.)** **(ii) ist richtig.**
- Container werden je nach Last beliebig gestartet, beendet und ersetzt. Ein Zustand im Container geht dabei verloren. Stateless ist also einfach, stateful ist schwierig, weil es persistente Volumes braucht.
- (i) ist falsch, zustandslos heißt nicht weniger wichtig.
- (iii) ist falsch: Kubernetes unterstützt Zustand z. B. über StatefulSets und Persistent Volumes.
- **Zusatz:** Bibliotheken im Container müssen in **jedem** Container bzw. Image aktualisiert werden (Image neu bauen). Direkt im Betriebssystem wäre das Patchen einfacher.

### B2 – Namespaces und cgroups (6 P.)

**a) (2 P.)**
- **Flags:**
  - `--user`: neuer **User-Namespace** mit eigenen UIDs und GIDs.
  - `--map-root-user`: Die eigene UID wird auf **root (0) im Namespace** abgebildet.
  - `--pid`: neuer **PID-Namespace**.
  - `--fork`: `unshare` startet `bash` als Kindprozess. Nur so wird `bash` der erste Prozess im neuen PID-Namespace.
  - `--mount-proc`: Ein neues `/proc` wird in einem eigenen Mount-Namespace eingehängt, damit `ps` den neuen Namespace zeigt.
- **Ergebnis:**
  - `ps` zeigt nur `bash` mit **PID 1** und `ps` selbst. Der init-Prozess des Hosts ist nicht sichtbar.
  - Der Nutzer hat root-Rechte **nur im Namespace**, nicht auf dem Host. Er kann z. B. keine root-eigenen Host-Dateien ändern.
  - Von außen hat `bash` eine normale PID im Eltern-Namespace.

**b) (2 P.)**
- **Mechanismus:** **cgroups** (Control Groups) begrenzen den Ressourcenverbrauch von Prozessgruppen: CPU, RAM, Prozessanzahl, I/O.
- **CPU:** Prozess A kommt in eine cgroup mit CPU-Quota 50 %, in cgroup v2 z. B. `cpu.max = "50000 100000"`. `top` bzw. `htop` zeigt dann ca. 50 %.
- **Speicher:** Prozess B kommt in eine cgroup mit `memory.max = 100M`. Erreicht er die Grenze, schlagen Allokationen fehl bzw. der **OOM-Killer beendet den Prozess**. Der Host und andere cgroups bleiben unberührt.

**c) (1 P.)**
- **Namespaces** regeln, **was ein Prozess sieht**: Isolation von PIDs, Netz, Mounts, Benutzern, IPC und Hostname (UTS).
- **cgroups** regeln, **wie viel er verbrauchen darf**.
- Erst beides zusammen ergibt einen abgeschlossenen, fair begrenzten Container. Ohne cgroups könnte ein isolierter Container den Host trotzdem auslasten. Ohne Namespaces sähe ein begrenzter Prozess alles.

**d) (1 P.)**
- **Warum:** Container teilen den Kernel. Ein Container darf nicht auf alle Daten des Hosts oder anderer Container zugreifen. Container sollen nur über wohldefinierte Schnittstellen kommunizieren. Root im Container darf nicht root auf dem Host sein, sonst droht ein Container-Ausbruch.
- **Worauf achten:**
  - User-Namespaces bzw. rootless Container
  - Capabilities reduzieren, seccomp, AppArmor bzw. SELinux
  - kein `--privileged`, kein gemounteter `docker.sock`
  - Dateisystem read-only
  - Ressourcenlimits über cgroups

### B3 – Docker (5 P.)

**a) (1,5 P.)**
- `docker container run`: Container aus einem Image erzeugen und starten. Fehlt das Image lokal, wird es aus der Registry geladen.
- `-d`: im Hintergrund, von der Konsole getrennt (detached).
- `--name web`: frei gewählter Name für spätere Befehle. Alternativ geht die lange Container-ID.
- `-p 8000:8080`: **Port-Mapping**. Alles, was auf Port 8000 des Docker-Hosts ankommt, geht an Port 8080 im Container, auf dem die App lauscht.
- `profhuef/gsd:ctr2023`: Docker-Hub-ID / Repository : Tag des Images.

**b) (1 P.)**
- **Lebenszyklus:**
  - `create`/`run` → **running**
  - `stop` → **exited**, sichtbar mit `docker container ls -a`
  - `start` bzw. `restart` → wieder running
  - optional `pause`/`unpause`
  - `rm` → **gelöscht**
- **Nach `rm`:** `docker container start web` liefert eine **Fehlermeldung**, der Container existiert nicht mehr. Das Image bleibt erhalten, ein neuer Container braucht `run`.

**c) (1,5 P.)**
- **Was `up --detach` anlegt (deklarativ, „gewünschter Zustand“):**
  - das Netzwerk `counter-net`
  - das Volume `counter-vol`
  - **Service `web-fe`:** Image aus dem `Dockerfile` im aktuellen Verzeichnis bauen, `python app.py` starten, Container-Port 8080 auf Host-Port 5001 mappen, mit `counter-net` verbinden, `counter-vol` nach `/app` mounten
  - **Service `redis`:** Image `redis:alpine`, im selben Netz
  - Die Services finden sich über den Service-Namen (DNS: `redis`).
  - Alles läuft im Hintergrund. Das ist eine Multi-Container- bzw. Microservice-App.
- **`down --volumes`:** Container und Netzwerke werden gestoppt und gelöscht, **zusätzlich auch die benannten Volumes**. Persistente Daten sind dann weg. In Produktion löscht man Volumes mit wichtigen Daten normalerweise nicht.
- **Detail:** Der Zähler liegt hier in Redis **ohne** Volume und ist schon nach `down` verloren.

**d) (1 P.)**
- **Registry:** Zentrale Ablage zum Teilen bzw. Verteilen von Images (`push`/`pull`), damit Entwicklung, Test und Produktion dasselbe Image nutzen. Beispiele: Docker Hub, Amazon ECR, Azure ACR, Google Artifact Registry, Red Hat Quay, private Registry on-prem.
- **OCI** (Open Container Initiative): Standards für Image Spec, Runtime Spec und Distribution Spec. Damit sind Images und Registries herstellerübergreifend kompatibel.

### B4 – Kubernetes (3 P.)

**a) (0,5 P.)** **D.** Komplexe Anwendungen in großer Skalierung lassen sich von Hand kaum verwalten.

**b) (1,5 P.)**
- **Docker:** Werkzeug bzw. Engine, um Images zu bauen und Container auf **einem Host** auszuführen. Dazu gehören Docker Hub, Compose und Swarm.
- **Docker Compose:** deklarative Definition einer **Multi-Container-App auf einem Host**: Services, Netze, Volumes in einer YAML-Datei. Kein Cluster, kein Self-Healing über Knoten hinweg.
- **Kubernetes:** **container-zentrierte Orchestrierung über einen Cluster vieler Knoten.**
  - Scheduling, Self-Healing, Skalierung, Rolling Updates, Service Discovery, Load Balancing
  - deklarativer Soll-Zustand, den Controller laufend herstellen
  - Laut Folie: „Einfachheit von PaaS mit der Flexibilität von IaaS“, portabel zwischen Anbietern
  - Es führt OCI- bzw. Docker-Images aus, mit containerd oder CRI-O als Runtime.
- **Verhältnis:** Kubernetes ersetzt nicht Docker als Build-Werkzeug, sondern die Rolle von Compose bzw. Swarm auf Cluster-Ebene.

**c) (1 P.)**
- Ein HA-Cluster braucht eine **Mehrheit (Quorum)**, um entscheidungsfähig zu bleiben. Im einfachsten Fall gibt es drei Knoten mit einem Anführer.
- Quorum = ⌊n/2⌋ + 1:
  - **3 Knoten:** Quorum 2, verkraften **1** Ausfall
  - **4 Knoten:** Quorum 3, verkraften **1** Ausfall
  - **5 Knoten:** Quorum 3, verkraften **2** Ausfälle
- Ein gerader Knoten bringt keine zusätzliche Ausfalltoleranz. Bei einer Netztrennung 2:2 hätte keine Seite eine Mehrheit (Split Brain).

---

## Teil C – Cloud-Grundlagen und Architektur (24 P.)

### C1 – Definitionen (6 P.)

**a) (2,5 P., je 0,5 P.)**

| NIST-Eigenschaft | Bedeutung | Beispiel |
|---|---|---|
| **On-Demand Self-Service** | Ressourcen jederzeit ohne menschliche Interaktion mit dem Anbieter beziehen | VM per Konsole oder API in Minuten |
| **Broad Network Access** | Zugriff über das Netz mit Standardmechanismen, von verschiedenen Endgeräten | Web-App per HTTPS vom Smartphone und Laptop |
| **Resource Pooling** | Ressourcen werden gebündelt und mehreren Mandanten dynamisch zugewiesen. Der Kunde kennt den physischen Ort nicht, wählt aber z. B. die Region. | geteilte Hosts, Lambda-MicroVMs |
| **Rapid Elasticity** | schnell, oft automatisch hoch- und herunterskalieren, scheinbar unbegrenzt | Auto Scaling bei Lastspitzen |
| **Measured Service** | Nutzung wird gemessen, überwacht, transparent abgerechnet (Pay-per-Use) | Abrechnung pro Sekunde, Request oder GB |

**b) (2,5 P., je 0,4 P., On/Off 0,5 P.)**
- **Public Cloud:** Dienste über das Internet für einen breiten Markt, typisch im Pay-per-Use-Modell.
- **Private Cloud:** ausschließlich für **eine** Organisation bereitgestellt. Hosting und Management intern oder durch Dritte.
- **Hybrid Cloud:** Kombination eigener Ressourcen (On-Prem bzw. Private) und externer Provider. Make und Buy werden je Use Case kombiniert.
- **Multi-Cloud:** parallele Nutzung von Diensten bzw. Plattformen **mehrerer Anbieter**.
- **Community Cloud:** von mehreren Institutionen mit ähnlichen Interessen und regulatorischen Anforderungen geteilt. Eine von ihnen oder ein Dritter betreibt sie.
- **On- vs. Off-Premises:** Ortsangabe der Leistungserbringung, eigenes vs. externes Rechenzentrum. Das ist **unabhängig vom Servicemodell**: Auch eine Private Cloud kann off-prem laufen.

**c) (1 P.)** **Nein.**
- Eine Private Cloud **kann** im eigenen RZ laufen, muss aber nicht. Sie kann auch gehostet oder off-prem sein.
- Entscheidend sind die **NIST-Eigenschaften**: Self-Service, Elastizität, Pooling, Messung bzw. Abrechnung, Netzzugriff.
- Ein RZ mit VMs, in dem man per Ticket wochenlang auf eine VM wartet, ist virtualisiert, aber keine Cloud. Virtualisierung ist nur der erste Schritt.

### C2 – Einordnung und Servicemodelle (6 P.)

**a) (3 P.)**

| W | Frage | Begriffe |
|---|---|---|
| **WAS** | Welcher Dienst wird eingekauft? (Servicemodell) | SaaS, IaaS, FaaS (dazu PaaS, CaaS …) |
| **WO** | Woher kommt der Service? (Bereitstellungsmodell bzw. Ort) | Distributed Cloud, Community Cloud, Off-Premises (dazu Public, Private, Hybrid, Multi-Cloud, On-Premises) |
| **WER** | Wer ist beteiligt? (Cloud-Aktoren-Modell) | Cloud Broker (vermittelt, kombiniert, verhandelt), Cloud Auditor (unabhängige Bewertung, z. B. Sicherheit), Cloud Consumer (nutzt), dazu Cloud Provider (stellt bereit) |

- Bewertet werden die Zuordnung (2 P.) und die Distributed Cloud (1 P.).
- **Zusatz:** NIST kennt zusätzlich den Cloud Carrier, also den Netzbetreiber.
- **Distributed Cloud** („Local Cloud as a Service“): Cloud-Dienste werden physisch an **beliebige Standorte verteilt**, aber **zentral vom Provider verwaltet und orchestriert**. Jeder Standort hat eigene Compute-, Storage- und Netzressourcen.
  - **Ziele:** geringe Latenz (Edge), Datensouveränität (Verarbeitung vor Ort), Resilienz durch Dezentralität, Einhaltung lokaler Regulierung.
  - **Beispiele:** AWS Outposts, Azure Arc bzw. Azure Stack/Local, IBM Cloud Satellite, Google Distributed Cloud, Oracle Distributed Cloud.

**b) (2 P.)**
- **EKS als PaaS (0,75 P.):** Nicht uneingeschränkt.
  - AWS verwaltet nur die **Kubernetes-Control-Plane**.
  - Worker-Nodes (EC2: Betriebssystem, Patches, Skalierung), Netzwerk und alle Workloads bzw. Manifeste verantwortet der Kunde, außer mit Fargate.
  - Es liegt also zwischen IaaS und PaaS, treffender ist **CaaS** (Container as a Service).
- **Lambda, Fargate, Elastic Beanstalk (0,75 P.):**
  - **Lambda:** FaaS, ereignisgesteuerte Funktionen, Scale-to-Zero, Abrechnung pro Aufruf bzw. ms, max. 15 min Laufzeit.
  - **Fargate:** serverlose Compute-Engine für Container (ECS/EKS). Keine Server-Verwaltung, Abrechnung pro vCPU bzw. GB und Laufzeit des Tasks. Tasks laufen aber dauerhaft, kein request-getriebenes Scale-to-Zero.
  - **Elastic Beanstalk ist nicht serverlos:** Es ist ein PaaS, das **EC2-Instanzen**, Auto Scaling und Load Balancer für den Kunden anlegt und verwaltet. Die Instanzen laufen und kosten dauerhaft und sind für den Kunden sichtbar.
- **„Serverless“ irreführend (0,5 P.):** Natürlich gibt es Server. Sie werden nur vom Provider betrieben und abstrahiert. Gemeint ist: keine Server-Verwaltung, automatische Skalierung bis null, Pay-per-Use.

**c) (1 P.)**
- **Kein Vorteil:** die **einfachere Integration mit On-Prem-Anwendungen**. Sie ist eher eine Hauptschwierigkeit:
  - Die Anwendung liegt außerhalb des eigenen Netzes, man ist auf die APIs und Konnektoren des Anbieters beschränkt.
  - Dazu kommen Netzanbindung, Identity Federation bzw. SSO, Datensynchronisation und Latenz.
- **Geschäftsmodell:** Ja, drastisch. „Aus einem Softwareverkäufer wird ein Betreiber eines Dienstes.“
  - Erlös: einmalige Lizenz plus Wartung wird zu wiederkehrendem Abo (Subscription).
  - Kostenstruktur: Infrastruktur und 24/7-Betrieb, SLA, Security, Mandantenfähigkeit.
  - Organisation: DevOps, Continuous Delivery.
  - Kundenbeziehung: laufend, Kündigungsrisiko (Churn).

### C3 – Cloud-native (6 P.)

**a) (1,5 P.)** Nach Kratzke ist eine Cloud-native Anwendung:
- ein **verteiltes, beobachtbares, elastisches**, auf **horizontale Skalierbarkeit** optimiertes **Service-of-Services-System**
- das seinen **Zustand in möglichst wenigen zustandsbehafteten Komponenten isoliert**
- nach **Cloud-fokussierten Designmustern** entworfen
- auf **elastischen Self-Service-Plattformen** betrieben

**b) (2 P., je 0,5 P.)**
1. **Falsch.** Microservices können Cloud-Native unterstützen, machen eine Anwendung aber nicht automatisch cloud-native. Ohne Automatisierung, Elastizität und Observability entsteht ein „verteilter Monolith“.
2. **Falsch.** Cloud-native geht auch mit FaaS bzw. Serverless oder PaaS, Kubernetes ist eine Option.
3. **Richtig.** Faktor III „Config“: Konfiguration ist getrennt vom Code, z. B. in Umgebungsvariablen, sensible Werte über Secret-Mechanismen. Ziel der 12 Faktoren: portabel, automatisierbar, für dynamische Cloud-Umgebungen geeignet.
4. **Falsch.**
   - **Cloud-enabled:** Verlagerung bzw. Integration bestehender Workloads mit wenigen Änderungen (Lift & Shift).
   - **Cloud-native:** umfasst Architektur, Betriebsmodell und Entwicklungsprinzipien für hohe Änderungsfähigkeit und Automatisierung.

**c) (1 P.)**

| | Pets (klassischer Betrieb) | Cattle (cloud-natives Denken) |
|---|---|---|
| Identität | individuell benannt (`db-server-prod-01`), von Hand gepflegt | austauschbar, identisch aus Vorlagen erzeugt (Instanz-ID statt Name) |
| Ausfall | **aufwendige Reparatur**, oft nachts | **Instanz löschen, neue automatisch starten** („ich gehe nicht zum Tierarzt“) |
| Konfiguration | historisch gewachsen, kaum dokumentiert | **Konfiguration ist Code**, reproduzierbar per Knopfdruck |
| Skalierung | größere Maschine kaufen (vertikal) | mehr Instanzen starten (horizontal, Autoscaling) |

**d) (1,5 P.)**
- **Scale-up (vertikal):** einem Knoten Ressourcen hinzufügen (CPU, RAM). Das hat physische Grenzen und bringt oft einen Neustart.
- **Scale-out (horizontal):** Knoten bzw. Instanzen hinzufügen. Das braucht zustandslose Instanzen und einen Load Balancer.
- **Elastizität:** **automatische, dynamische** Anpassung an die aktuelle Last, hoch **und** runter.
- **Skalierbarkeit:** eher die **geplante**, ggf. von Admins durchgeführte Anpassung der Leistung bzw. die Fähigkeit dazu.

### C4 – Cloud Placement (6 P.)

**Leitfragen (1 P.), laut Folie für alle Workloads:**
1. **Compliance und Datenschutz:** Wo dürfen die Daten liegen, wer darf zugreifen?
2. **Kosten:** Capex vs. Opex, Nutzungsmuster konstant oder volatil?
3. **Skalierungsbedarf:** Wie stark schwankt die Last?
4. **Kontrolle vs. Aufwand:** Wie viel Betriebsverantwortung will bzw. kann man tragen?
5. **Kritikalität und Verfügbarkeit:** Welche Ausfallzeiten sind akzeptabel?

**Zuordnung (5 P., je 1 P.), andere gut begründete Lösungen sind ebenfalls richtig:**

| Workload | Empfehlung | Begründung |
|---|---|---|
| 1. Kundenportal | **Public Cloud**, EU-Region, Multi-AZ, CDN, Autoscaling | stark schwankende Last bei Unwettern, Elastizität und Pay-per-Use. Das Frontend hält möglichst wenige sensible Daten, die liegen im Backend (Workload 2). |
| 2. Gesundheitsdaten | **Private bzw. souveräne Cloud** (europäischer Anbieter oder Sovereign Controls mit KYOK/HYOK), ggf. **hybrid** mit dem Portal | besondere Kategorien nach Art. 9 DSGVO, hoher Schutzbedarf, Zugriff fremder Rechtsordnungen ausschließen (CLOUD Act), Nachweise (C5) |
| 3. KI-Experimentierplattform | **Public Cloud** (GPU on demand, Managed ML) | volatile, experimentelle Last, keine Investition in GPUs (Opex). Nur anonymisierte oder synthetische Daten, Budgets gegen Kostenexplosion, Lock-in beachten. |
| 4. Legacy-ERP | **On-Prem bzw. Private Cloud**, ggf. **hybrid** angebunden | Lizenz an Hardware gebunden, monolithisch, kein Elastizitätsbedarf, hohe Kritikalität. Ein Rehost auf VMs ist nur möglich, wenn die Lizenz es erlaubt. Langfristig modernisieren. |
| 5. Backup und Archiv | **Public Object Storage** mit Archiv-Klasse in EU-Region, oder zweiter, souveräner Standort | günstig pro GB, hohe Haltbarkeit, **Object Lock (WORM)** gegen Ransomware, Verschlüsselung mit eigenen Schlüsseln. Über 10 Jahre Abrufkosten (Egress) und Formatlebensdauer bedenken, 3-2-1-Regel. |

---

## Teil D – Infrastruktur, Netzwerk, Sicherheit, Betrieb (32 P.)

### D1 – Verfügbarkeit, HA und DR (8 P.)

**a) (1,5 P.)**
- **HA** hält den Dienst beim **Ausfall einzelner Komponenten** verfügbar: Redundanz, automatisches Failover, z. B. Multi-AZ.
- **DR** stellt den Betrieb **nach schwerwiegenden Ereignissen** innerhalb definierter Ziele wieder her: Regionsausfall, Ransomware, Datenkorruption.
- HA schützt nicht vor logischen Fehlern: Eine Löschung wird mitrepliziert.
- **RTO** (Recovery Time Objective): maximal tolerierbare **Zeit bis zur Wiederherstellung** eines Dienstes.
- **RPO** (Recovery Point Objective): maximal tolerierbarer **Datenverlust**, ausgedrückt als Zeitraum zwischen letztem wiederherstellbarem Datenstand und Ausfall.

**b) (1,5 P.)**
- **RPO:** Der letzte Stand ist von 02:00 Uhr. Verlust = 14:30 − 02:00 = **12,5 h > 1 h**, also **verletzt**.
- **RTO:** 3 h Restore plus Erkennung und Entscheidung ergibt ca. 3–3,5 h ≤ 4 h. Das ist **knapp erfüllt**, wenn der Ausfall schnell erkannt wird.
- **Verbesserung, eine davon:**
  - kontinuierliches Backup bzw. **Point-in-Time-Recovery** (Transaktionslogs alle ≤ 15 min sichern)
  - **Replikation** auf eine Standby-Datenbank (Multi-AZ synchron, Cross-Region asynchron)
  - Restore regelmäßig üben

**c) (3 P.)**
- **Mit zwei Servern (1,5 P.):**
  - App-Ebene (parallel): 1 − (1 − 0,995)² = 1 − 0,000025 = **0,999975**
  - Gesamt (seriell): 0,9999 · 0,999975 · 0,9995 ≈ **0,99938 ≈ 99,94 %**
  - Ausfallzeit: (1 − 0,999375) · 8 760 h ≈ **5,5 h pro Jahr**
- **Mit einem Server (1 P.):**
  - 0,9999 · 0,995 · 0,9995 ≈ **0,99440 ≈ 99,44 %**
  - Ausfallzeit: ≈ **49 h pro Jahr**
- **Bewertung (0,5 P.):**
  - Die Redundanz der schwächsten Komponente bringt fast eine Größenordnung. Jetzt begrenzen LB und Datenbank die Verfügbarkeit.
  - Bei serieller Schaltung multiplizieren sich die Verfügbarkeiten. Die Kette ist immer schlechter als ihr schwächstes Glied.

**d) (1 P.)**
- **Zero-Footprint-DR:** In der Sekundärregion wird bis zum Schadensfall **keine oder kaum aktive Infrastruktur** betrieben. Die Wiederherstellung läuft über **Backups, Infrastructure as Code und automatisierte Bereitstellung**.
  - Passt für **nicht kritische Workloads** mit akzeptabler Ausfallzeit und starkem Kostenfokus.
- **Standby:** Wichtige Komponenten der Wiederherstellungsumgebung sind **vorab bereitgestellt**, die meisten bleiben offline oder minimal konfiguriert.
  - Das senkt das RTO erheblich. Passt für halbkritische Workloads, die einige Stunden Ausfall tolerieren.

**e) (1 P.)**
- **Canary:** Zunächst wird nur ein **kleiner Teil des Verkehrs** auf die neue Version geleitet. Bei guten Metriken wird schrittweise erhöht.
- **Blue/Green:** Zwei **vollständige Umgebungen**. Der Verkehr wird komplett umgeschaltet, das ermöglicht einen **schnellen Rollback** durch Zurückschalten.

### D2 – Cloud Networking (8 P.)

**a) (1 P.)**
- Die VPC `/16` umfasst 2¹⁶ = **65 536** Adressen.
- Ein `/24` hat 256 Adressen, davon sind bei AWS **251 nutzbar**. AWS reserviert **5**: Netzadresse, `.1` VPC-Router, `.2` DNS, `.3` Reserve, `.255` Broadcast.
- **Zusatz:** Die Größe eines CIDR-Blocks liegt zwischen `/16` und `/28`. Der Adressbereich ist nach dem Anlegen nicht mehr änderbar. Subnetz-Blöcke dürfen sich nicht überschneiden, sonst ist das Routing nicht eindeutig.

**b) (2 P.)**

| Route Table | Ziel | Target |
|---|---|---|
| public (public-a, public-b) | 10.0.0.0/16 | local |
| | 0.0.0.0/0 | igw-… |
| private-a | 10.0.0.0/16 | local |
| | 0.0.0.0/0 | nat-a (NAT Gateway in public-a) |
| private-b | 10.0.0.0/16 | local |
| | 0.0.0.0/0 | nat-b (NAT Gateway in public-b) |

- Ein NAT Gateway pro AZ vermeidet eine AZ-übergreifende Abhängigkeit. Ein einzelnes NAT GW ist günstiger, aber ein Single Point of Failure.
- **`0.0.0.0/0 → igw`:** Standardroute. Aller Verkehr, für den es keine spezifischere Route gibt (Longest Prefix Match), geht über das **Internet Gateway** ins Internet. Zusammen mit öffentlichen IPs macht das ein Subnetz „public“.

**c) (1,5 P.)** Die Aussage ist **falsch**.
- Instanzen im Private Subnet erreichen über ein **NAT Gateway** **ausgehend** das Internet, z. B. für Updates und externe APIs, sind aber **nicht von außen erreichbar**.
- Das NAT GW übersetzt die privaten IPs in seine eigene öffentliche IP (Elastic IP).
- Das NAT Gateway liegt im **Public Subnet**, weil es selbst eine Route zum Internet Gateway braucht.

**d) (1 P.)**
- **Typ:** **Application Load Balancer**, OSI-**Schicht 7**: HTTP/HTTPS, host- und pfadbasiertes Routing, Web- und Container-Anwendungen.
- **Zwei AZs:** Der ALB selbst besteht aus Knoten in jeder aktivierten AZ. AWS verlangt Subnetze in **mindestens zwei AZs**, damit der **Load Balancer selbst** hochverfügbar ist, auch wenn die Backends nur in einer AZ stehen.

**e) (1,5 P.)**
- **Lösung:** **Site-to-Site VPN**, eine verschlüsselte IPsec-Verbindung über das Internet. Auf AWS-Seite ein Virtual Private Gateway (oder Transit Gateway), auf Firmenseite ein Customer Gateway. Alternative ohne Internet: Direct Connect.
- **Route:** `192.168.10.0/24 → vgw-…`, statisch oder per Route Propagation.
- **Überlappung bei `10.0.0.0/16`:** Das Routing wäre **nicht eindeutig**. Die `local`-Route der VPC gewinnt, Pakete ins Firmennetz verließen die VPC nie. Deshalb Adressbereiche vorab überschneidungsfrei planen. Notlösung: NAT zwischen den Netzen.

**f) (1 P.)**
- **Vollständiges Mesh:** n(n − 1)/2 = 12 · 11 / 2 = **66 Peerings**, plus VPN-Anbindungen je VPC. VPC-Peering ist nicht transitiv.
- **Transit Gateway:** vermeidet komplexe Punkt-zu-Punkt-Verbindungen. Jede VPC und das VPN hängen genau **einmal** am TGW (13 Attachments), geroutet wird zentral über TGW-Route-Tables.
- **Modell:** **Hub-and-Spoke**. Das TGW ist der Hub, die VPCs sind die Spokes.

### D3 – Shared Responsibility und IAM (8 P.)

**a) (1 P.)**
- Die Grenze hängt vom **Servicemodell** ab.
- Je höher das Abstraktionsniveau (IaaS → PaaS → SaaS), desto mehr verantwortet der Provider. Beim Kunden bleibt weniger Spielraum, aber auch weniger Konfigurationspflicht.
- Selbst innerhalb eines Modells unterscheidet sich die Grenze je Dienst.
- **Merksatz:** Der Provider ist für die Sicherheit **„of the cloud“** zuständig, der Kunde für die Sicherheit **„in the cloud“**.

**b) (2,5 P., je 0,5 P.)**
- (a) **Kunde:** IaaS, das Gast-Betriebssystem liegt in seiner Hoheit.
- (b) **Provider:** Bei PaaS bzw. Managed DB übernimmt der Provider Betriebssystem, DB-Patches, Firewall-Grundkonfiguration und Notfallwiederherstellung. Das Wartungsfenster wählt der Kunde.
- (c) **Kunde:** Zugriffskontrolle ist in **allen** Servicemodellen Kundenaufgabe.
- (d) **Provider:** Security „of the cloud“, physische Sicherheit.
- (e) **Kunde:** Die Datenverantwortung bleibt **immer** beim Kunden, auch bei SaaS.

**c) (1 P.)**
- Identitäts- und Rechteverwaltung inkl. **MFA** und Federation.
- **Datenklassifizierung und Datenverantwortung.**
- Konfiguration der Mandanteneinstellungen: Sharing, externe Gäste, Aufbewahrungsfristen.
- Auswahl und Prüfung des Anbieters: Compliance, Auftragsverarbeitung.
- Nutzerverhalten und Schulung.

**d) (1 P.)**
1. **Wer** greift zu? (Principal bzw. Identität)
2. Auf **welche Ressource**?
3. **Welche Aktion** soll ausgeführt werden?
4. **Unter welchen Bedingungen** bzw. auf welchem Weg? (Conditions: Quell-IP, MFA-Status, Verschlüsselungsanforderung …)

**e) (1 P.)**
- **Authentifizierung** klärt die **Identität**: „Wer bist du?“, z. B. Benutzername, Passwort, MFA-Code.
- **Autorisierung** klärt danach die **Befugnis**: Darf diese Identität diese Aktion auf dieser Ressource ausführen?
- Eine erfolgreiche Anmeldung sagt nichts über Rechte. Ein Benutzer **ohne angehängte Policy** ist angemeldet, kann aber nichts tun. Bei AWS gilt implizit Deny.

**f) (1,5 P.)**
- **Benutzer vs. Rolle (0,75 P.):**
  - Ein **IAM-Benutzer** ist eine dauerhafte Identität mit **langlebigen Credentials** (Passwort, Access Keys), meist einer Person zugeordnet.
  - Eine **IAM-Rolle** hat **keine dauerhaften Credentials**. Ein berechtigter Principal (Mensch, Dienst, föderierte Identität) **übernimmt sie temporär**. Die Credentials sind kurzlebig und werden automatisch erneuert. Das ist besser für Dienste wie Lambda oder EC2.
- **Federation vs. SSO (0,75 P.):**
  - **Identity Federation** ist eine **Vertrauensbeziehung** zwischen Identity Provider (IdP) und Service Provider (SP). Identitäten werden zentral beim IdP verwaltet. Die Anwendung hält keine Passwörter und bekommt nach der Anmeldung ein vertrauenswürdiges Token (SAML, OIDC). Federation verbindet Sicherheitsdomänen, auch über Organisations- und Cloud-Grenzen.
  - **SSO** ist die **Nutzersicht**: einmal anmelden, viele Anwendungen nutzen.
  - Federation ist die technische Grundlage, SSO das resultierende Nutzungserlebnis.

### D4 – Verschlüsselung und Schlüsselverwaltung (5 P.)

**a) (2 P.)**

| Zustand | Situation | Schutz |
|---|---|---|
| **Data at Rest** | auf persistentem Speicher (DB, Object Storage, Volume) | Verschlüsselung der gespeicherten Daten mit Provider-Schlüsseln oder eigenen Schlüsseln über ein KMS |
| **Data in Transit** | unterwegs zwischen Nutzer, Anwendung und Diensten | **TLS**, ggf. VPN bzw. private Verbindungen, Zertifikate |
| **Data in Use** | in CPU bzw. RAM verarbeitet, liegt dort typischerweise **unverschlüsselt** | **Confidential Computing**: hardwarebasierte Trusted Execution Environments, Memory Encryption |

**Bedrohung für Data in Use:** Zugriff auf den unverschlüsselten Arbeitsspeicher durch Personen mit privilegiertem Plattformzugriff, z. B. **Memory Dumps durch Cloud-Admins** oder einen **kompromittierten Hypervisor**. Das gilt auch bei verschlüsseltem Storage und TLS.

**b) (1 P.)** Die Aussage nennt weder den **Zustand** noch das **Schlüsselmanagement**. Offen bleibt:
- Ist nur at Rest geschützt, auch in Transit, auch in Use?
- **Wer besitzt und kontrolliert die Schlüssel?**
- Wer kann eine Entschlüsselung anfordern, und wird das protokolliert?

Verschlüsselung ohne kontrollierten Schlüsselzugriff verlagert das Problem nur von den Daten auf den Schlüssel.

**c) (2 P.)**
- **BYOK** (Bring your own Key): „Der Schlüssel gehört mir, aber ich gebe ihn dem Cloud-KMS zur Nutzung.“
- **KYOK** (Keep your own Key): „Der Schlüssel gehört mir, und der Cloud-Provider **kann technisch nicht** darauf zugreifen.“ Beispiel: dediziertes HSM unter Kundenkontrolle.
- **HYOK** (Hold your own Key): „Der Schlüssel bleibt **vollständig außerhalb** der Cloud.“ Beispiel: externes KMS.
- **Operationale vs. technische Sicherheit:**
  - **BYOK = operationale Sicherheit:** Cloud-Admins **werden nicht** auf die Schlüssel zugreifen. Das wird zugesichert und protokolliert, ist aber technisch möglich.
  - **KYOK = technische Sicherheit:** Cloud-Admins **können nicht** zugreifen.
- **HSM:** gehärtete, **manipulationsgeschützte Hardware**, die Schlüssel erzeugt, speichert und Krypto-Operationen darin ausführt.
  - Privates Schlüsselmaterial **verlässt das Modul nie im Klartext**.
  - Manipulationsversuche werden erkannt und führen zur Löschung.
  - Zertifiziert nach **FIPS 140-2/140-3**. Diese Zertifizierung wird in regulierten Bereichen als Nachweis verlangt.

### D5 – Infrastructure as Code und GitOps (3 P.)

**a) (1,5 P.)**
- **Deklarativ:** Man beschreibt den **gewünschten Zielzustand** („was“). Das Werkzeug ermittelt die nötigen Schritte. Beispiele: Terraform, CloudFormation/SAM, Kubernetes-Manifeste.
- **Imperativ:** Man beschreibt die **Befehlsfolge** („wie“). Beispiele: Skripte mit CLI-Aufrufen.
- **Terraform-Kernkonzepte:**
  - **Provider:** Plugin, das die API eines Anbieters spricht.
  - **Resource:** konkrete Komponente, z. B. `aws_s3_bucket`.
  - **State:** Terraforms „Gedächtnis“, Abgleich zwischen Code und realer Infrastruktur.
  - **Variables & Outputs:** Parametrisierung und Rückgabewerte.

**b) (0,5 P.)**
- **Idempotenz:** Mehrfaches Anwenden führt zum selben Zustand.
- Das zweite `apply` mit unverändertem Code meldet „No changes“. Es wird nichts erzeugt oder geändert, weil Soll und Ist laut State und Abgleich übereinstimmen.

**c) (1 P.)**
- **GitOps:** **Git ist die einzige Quelle der Wahrheit** für Infrastruktur und Code.
  - Änderungen laufen **nur über Pull Requests**: `terraform plan` als Kommentar im PR, `apply` nach Merge per Pipeline.
  - Alternativ stellt ein GitOps-Operator (z. B. Argo CD, OpenShift GitOps) den Zustand laufend her.
- **Drift:** Eine manuelle Konsolenänderung führt dazu, dass die reale Infrastruktur vom Code abweicht.
  - Der nächste `plan` zeigt die Abweichung und würde sie zurücksetzen.
  - Ein Operator korrigiert sie ggf. automatisch.

---

## Teil E – Compliance und digitale Souveränität (14 P.)

> **Hinweis:** Die Folien nennen Regelwerke meist nur mit Namen. Die Artikel- und Paragraphenangaben unten sind **Zusatzwissen**, das Punkte sichert, wenn der Prüfer nachfragt. Recht ändert sich. Vor der Klausur kurz gegen die aktuellen Fassungen prüfen (eur-lex.europa.eu, gesetze-im-internet.de).

### E1 – Begriffe und Regelwerke (5 P.)

**a) (2 P.)**

| | Cloud Compliance | Digitale Souveränität |
|---|---|---|
| Leitfrage | „**Erfüllen wir die Regeln**, die für uns gelten?“ bzw. „Darf ich diese Cloud für meinen Workload verwenden?“ | „**Wer hat faktisch Zugriff und Kontrolle – auch im Krisenfall?**“ bzw. „Wie abhängig sind wir?“ |
| Fokus bzw. Ziel | Regeln und Nachweise, Ziel: Konformität | Kontrolle und Handlungsfähigkeit, Ziel: strategische Wahlmöglichkeiten |
| Nachweis | **Zertifikate, Audits, Verträge** (ISO 27001, SOC 2, C5, AVV), meist anbieterunabhängig belegbar | **Architektur- und Anbieterentscheidungen**. Umfasst Daten-, operative und technologische Dimension, betrifft extraterritoriales Recht. |

**Merksatz:** „Compliance zeigt, dass man die Spielregeln einhält. Souveränität fragt, wer die Spielregeln (und den Stecker) in der Hand hat.“ Souveränität ist nicht vollständige Unabhängigkeit, sondern Kontrolle, Wahlmöglichkeiten und Handlungsfähigkeit.

**b) (3 P., je ca. 0,4 P.)**

| Regelwerk | Art | Inhalt |
|---|---|---|
| **DSGVO** | **EU-Verordnung** (VO (EU) 2016/679), gilt unmittelbar | Schutz personenbezogener Daten, gilt anbieterunabhängig, auch für Nicht-EU-Anbieter mit EU-Bezug (Art. 3) |
| **BSI C5** | **Kriterienkatalog** (Cloud Computing Compliance Criteria Catalogue), Prüfung durch Wirtschaftsprüfer als **Testat** Typ 1 (Angemessenheit zum Stichtag) oder Typ 2 (Wirksamkeit über einen Zeitraum) | deutscher Katalog für Cloud-Sicherheit, vor allem im öffentlichen Sektor. Verlangt auch Transparenz über Standort und Gerichtsbarkeit. |
| **ISO/IEC 27001** | internationale **Norm**, **Zertifizierung** | Informationssicherheits-Managementsystem (ISMS). Cloud-Ergänzungen: ISO 27017 (Cloud-Sicherheit), 27018 (personenbezogene Daten in der Public Cloud) |
| **SOC 2** | **US-Prüfstandard** (AICPA), Report Type I/II | Sicherheit, Verfügbarkeit, Verarbeitungsintegrität, Vertraulichkeit, Datenschutz (Trust Services Criteria) |
| **NIS2** | **EU-Richtlinie** (RL (EU) 2022/2555), muss national umgesetzt werden (in DE: NIS2-Umsetzungsgesetz bzw. neues BSIG) | Cybersicherheit wesentlicher und wichtiger Einrichtungen, u. a. Gesundheit, digitale Infrastruktur, Cloud-Anbieter. Risikomanagement inkl. Lieferkette (Art. 21), Meldepflichten 24 h / 72 h / 1 Monat (Art. 23) |
| **DORA** | **EU-Verordnung** (VO (EU) 2022/2554), gilt seit 17.01.2025 | digitale operationale Resilienz im **Finanzsektor**: IKT-Risikomanagement, Vorfallmeldung, Resilienztests, **IKT-Drittparteienrisiko** inkl. Cloud-Verträgen (Art. 28–30), Aufsicht über kritische IKT-Dienstleister |
| **EU AI Act** | **EU-Verordnung** (VO (EU) 2024/1689) | risikobasierte Regulierung von KI-Systemen (verboten, hohes Risiko, Transparenzpflichten …) |

**Folienfehler:** Die Folie nennt „NIS2 / DORA“ gemeinsam „EU-Richtlinien“. **DORA ist eine Verordnung**, nur NIS2 ist eine Richtlinie. Für eine gesetzliche Krankenkasse ist DORA nicht einschlägig, weil sie kein Finanzunternehmen im Sinne von Art. 2 DORA ist. Für den Versicherer aus C4 dagegen schon.

### E2 – Rechtliche Bewertung (7 P.)

**c) (4 P.)** Die Aussage ist **falsch bzw. irreführend**.

- **Datenstandort ≠ Rechtsstandort (0,5 P.):** Dass die Daten in Frankfurt liegen, ist nur **Data Residency**. Entscheidend ist, welcher Rechtsordnung der Anbieter bzw. sein Mutterkonzern unterliegt.
- **US CLOUD Act (1 P.):**
  - Der *Clarifying Lawful Overseas Use of Data Act* von 2018 verpflichtet US-Anbieter, auf Anordnung von US-Behörden Daten herauszugeben, die in ihrem Besitz, Gewahrsam oder unter ihrer Kontrolle sind. Das gilt **unabhängig vom Speicherort weltweit**, also auch in Frankfurt.
  - Zusatzwissen: Die Norm ist 18 U.S.C. § 2713.
  - Laut Folie geht es um **gezielte Herausgabe**, keine Massenüberwachung.
- **FISA Section 702 (0,5 P.):**
  - Erlaubt US-Geheimdiensten die Überwachung von **Nicht-US-Personen** außerhalb der USA. Dabei können US-Kommunikationsdienstleister zur Mitwirkung verpflichtet werden, ohne dass die Betroffenen davon erfahren.
  - Die Vorschrift ist befristet und wurde mehrfach verlängert. **[veränderlich]**
- **Konflikt mit der DSGVO (0,5 P.):**
  - Die DSGVO erlaubt Übermittlungen in Drittländer nur unter strengen Voraussetzungen (**Art. 44 ff.**).
  - Nach **Art. 48 DSGVO** dürfen Anordnungen von Behörden eines Drittlands nur auf Grundlage einer internationalen Übereinkunft anerkannt werden, z. B. eines **Rechtshilfeabkommens**.
  - Ein direkter Behördenzugriff ohne Rechtshilfe widerspricht dem Schutzniveau. Der Anbieter steckt in einem Rechtskonflikt.
  - **Vertragliche Zusagen lösen diesen Konflikt nicht auf.** Er bleibt ein struktureller Souveränitätsfaktor (Quiz-Lösung C).
- **Schrems II (0,75 P.):**
  - Urteil des EuGH vom 16.07.2020, Rs. C-311/18.
  - Es erklärte den **EU-US Privacy Shield für ungültig**, weil US-Überwachungsgesetze (u. a. FISA 702) unverhältnismäßig sind und Betroffene keinen wirksamen Rechtsbehelf haben.
  - **Standardvertragsklauseln** bleiben gültig. Der Datenexporteur muss aber im Einzelfall prüfen (Transfer Impact Assessment) und ggf. **zusätzliche Maßnahmen** ergreifen, z. B. Verschlüsselung mit Schlüsseln unter EU-Kontrolle.
- **Data Privacy Framework (0,75 P.):**
  - Angemessenheitsbeschluss der EU-Kommission vom 10.07.2023 nach **Art. 45 DSGVO**.
  - Er erlaubt Übermittlungen an **zertifizierte** US-Unternehmen, gestützt auf die US-Executive-Order 14086 und den Data Protection Review Court.
  - Er **beseitigt den CLOUD-Act-Konflikt aber nicht vollständig** (Quiz: D ist falsch). Er ist politisch und juristisch umstritten.
  - **Zusatzwissen:** Das EuG hat die Klage gegen das DPF am 03.09.2025 abgewiesen (Rs. T-553/23, Latombe). Das Rechtsmittel beim EuGH ist anhängig (Rs. C-703/25 P). Ein „Schrems III“ ist also weiter möglich. **[veränderlich]**
- **Weitere Punkte:**
  - „DSGVO-konform“ und ISO 27001 sagen **nichts** über Zugriffe fremder Rechtsordnungen. ISO 27001 zertifiziert ein ISMS.
  - „Um den Rest kümmern wir uns“ widerspricht dem **Shared-Responsibility-Modell**. Die Krankenkasse bleibt **Verantwortliche** (Art. 4 Nr. 7, Art. 5 Abs. 2 Rechenschaftspflicht, Art. 24 DSGVO).
  - Gesundheitsdaten sind besondere Kategorien nach **Art. 9 DSGVO**. Eine **Datenschutz-Folgenabschätzung** (Art. 35 Abs. 3 lit. b) ist praktisch Pflicht.
- **Abmilderung:**
  - **KYOK, HYOK bzw. clientseitige Verschlüsselung**: Der Provider kann nur Chiffretext herausgeben.
  - EU-Betrieb und EU-Support.
  - souveräne Cloud oder europäischer Anbieter.

**d) (3 P.)**
- **Verträge bzw. Rechtsgrundlagen (1 P.):**
  - **Auftragsverarbeitungsvertrag (AVV) nach Art. 28 DSGVO.** Er regelt u. a. Weisungsgebundenheit, Vertraulichkeit, TOMs, **Unterauftragsverarbeiter nur mit Genehmigung** (Abs. 2 und 4), Unterstützung bei Betroffenenrechten, Löschung bzw. Rückgabe sowie Nachweis- und Auditrechte (Abs. 3).
  - Bei möglichen Drittlandzugriffen, z. B. US-Support: **Art. 44 ff.** über DPF-Zertifizierung (Art. 45) oder **Standardvertragsklauseln** (Art. 46 Abs. 2 lit. c) plus Transfer Impact Assessment.
  - Außerdem: **TOMs nach Art. 32**, **DSFA nach Art. 35**, Eintrag im **Verzeichnis der Verarbeitungstätigkeiten (Art. 30)**.
  - **Zusatzwissen Sozialrecht [vor der Klausur prüfen]:** Als Sozialleistungsträger muss die Krankenkasse für Sozialdaten zusätzlich **§ 80 SGB X** (Auftragsverarbeitung von Sozialdaten) beachten. Seit dem Digital-Gesetz 2024 regelt **§ 393 SGB V** den Cloud-Einsatz im Gesundheitswesen:
    - Verarbeitung nur im Inland, in der EU bzw. im EWR, in der Schweiz oder in Staaten mit Angemessenheitsbeschluss
    - ein aktuelles **C5-Testat** des Anbieters: bis 30.06.2025 genügte Typ 1, seit 01.07.2025 grundsätzlich Typ 2 (§ 393 Abs. 3 Nr. 2 i. V. m. Abs. 4 SGB V). Gleichwertige Nachweise regelt die C5-Gleichwertigkeitsverordnung von 2025.
    - Umsetzung der Kundenkriterien, die im Prüfbericht des Testats stehen
    - § 393 SGB V wurde 2025/2026 erneut geändert. Den Wortlaut vor der Klausur auf gesetze-im-internet.de prüfen.
- **Warum Zertifikate nicht reichen (0,5 P.):**
  - Sie decken nur den Provider-Teil ab („Security **of** the cloud“).
  - **Die letztendliche regulatorische Verantwortung liegt beim Kunden.** Er muss die korrekte, konforme **Nutzung** nachweisen.
  - Folienbeispiel Patientendaten in AWS: „Reicht das? → Nein!“
- **Selbst nachweisen, fünf davon (1,5 P.):**
  - richtige **Region** gewählt
  - richtige **Datenklassifizierung**
  - korrekte **IAM-Konfiguration**, **MFA**, **Least Privilege**
  - **Verschlüsselung** inkl. Schlüsselhoheit
  - **Backup**
  - **Aufbewahrung und Löschung**
  - **Incident Management** (Meldung binnen 72 h nach Art. 33 DSGVO, ggf. NIS2-Fristen)
  - korrekte Anwendungskonfiguration
  - dokumentierte Prozesse
  - regelmäßige Kontrollen
  - Prüfung der Unterauftragsverarbeiter
  - Instrumente laut Folie: Schutzbedarfsfeststellung, Compliance-Matrix, Shared-Responsibility-Matrix, automatisierte Compliance-Prüfungen, SIEM bzw. Reports

### E3 – Souveräne Cloud (2 P.)

**e) (2 P.)**
- **Data Residency vs. Data Boundary (0,75 P.):**
  - **Data Residency:** **Wo liegen** die Daten? Beispiel: S3-Bucket in Frankfurt.
  - **Data Boundary:** In welchem geografischen bzw. regulatorischen Bereich **dürfen** Daten **verarbeitet** und bestimmte Cloud-Operationen durchgeführt werden? Das umfasst auch Metadaten, Logs, Telemetrie, Identitätsdaten, Control-Plane-Daten und Backups. Es ist damit **stärker** als der reine Speicherort.
  - Merksatz: **Datenresidenz ≠ Datensouveränität.**
- **Empfehlung (0,75 P.):**
  - Mindestens **Stufe 2–3** der vier Stufen:
    1. EU-Region, nur Residenz
    2. Sovereign Controls
    3. Sovereign bzw. Dedicated Cloud
    4. Private bzw. air-gapped Cloud
  - Alternativ ein **europäischer Anbieter**, z. B. STACKIT, IONOS, OVHcloud oder T-Systems, mit C5-Typ-2-Testat.
  - Schlüssel per **KYOK oder HYOK** (externes KMS bzw. HSM unter Kontrolle der Krankenkasse) statt nur BYOK.
  - Dazu EU-Administratoren und protokollierte Admin-Zugriffe mit Kundenfreigabe.
- **AWS European Sovereign Cloud (0,5 P.):**
  - **Nein**, keine europäische Cloud im Sinne eines europäischen Anbieters. AWS bleibt ein US-Hyperscaler.
  - Aber: physisch und logisch getrennte Partition („shared nothing“) und eigene Rechtsperson nach deutschem Recht.
  - Eigene IAM-, Billing-, DNS- und Zertifizierungsstelle, EU-basierter Betrieb, gleiche APIs.
  - Laut Folien seit 15.01.2026 verfügbar, erste Region in Brandenburg. Zum Start ca. 90 Dienste und zwei AZs, ca. 15 % Aufpreis. **[veränderlich]**
  - **Anbieterherkunft und Souveränitätsgrad sind unterschiedliche Dimensionen.**

---

## Teil F – Eigene Cloud-Native-App (10 P.)

Bewertet wird die **Begründung an der eigenen App**. Die Musterlösung nutzt den Weinkeller, siehe [Konzept](Weinkeller_AWS_Cloud-Native_Konzept.md), Abschnitte 2–3, 6, 13 und 15. Andere Apps mit gleichwertiger Begründung erhalten volle Punkte.

**a) (3 P.)**
- **Datenfluss:**
  1. Android-App: Login über **Cognito** (OIDC mit PKCE), danach **JWT**.
  2. **API Gateway HTTP API**: JWT-Prüfung, Throttling, TLS.
  3. **Lambda-Funktionen** je Fachbereich: `lookup`, `wines`, `reports`, `media`.
  4. **DynamoDB**: eine Tabelle, Single-Table-Design, On-Demand.
- **Weitere Komponenten:**
  - **Fotos:** Die App lädt per **Presigned POST** direkt nach **S3**. Ein S3-Event löst die Lambda `label-ocr` aus, die **Textract** aufruft. Fehler landen in einer **SQS**-DLQ.
  - **Betrieb:** CloudWatch und X-Ray, Alarme per SNS.
  - **IaC und CI/CD:** IaC mit **SAM**, CI/CD mit **GitHub Actions**.
- **Servicemodelle:**
  - Lambda = **FaaS**, eine Form von PaaS.
  - API Gateway, DynamoDB, S3, Cognito, Textract, SQS = **PaaS bzw. BaaS** (Managed Services).
  - GitHub Actions und Open Food Facts = **SaaS**.
  - **Kein IaaS**, also keine EC2 und keine VPC. Bereitstellungsmodell: **Public Cloud**.

**b) (2 P., je 1 P.)**, z. B.:
- **III Config:**
  - `TABLE_NAME`, `MEDIA_BUCKET` usw. sind Umgebungsvariablen aus SAM-Parametern.
  - Geheimnisse liegen im SSM Parameter Store.
  - Die App bekommt API-URL und Cognito-IDs je Stage aus den Stack-Outputs. Derselbe Code läuft in dev und prod.
- **VI Processes:** Lambda ist zustandslos, der Zustand liegt in DynamoDB und S3.
- **XI Logs:** JSON nach stdout, weitergeleitet an CloudWatch Logs.
- **V Build, Release, Run:** `sam build` → Change Set → Alias `live`.

**c) (2 P.)**
- **Wo der Zustand liegt:**
  - fachlicher Zustand in **DynamoDB**: Weine, Buchungen, Cache, Upload-Status
  - Fotos in **S3**
  - Benutzer in **Cognito**
- **Warum zustandslos:**
  - Jede Anfrage bringt alles mit: JWT, IDs, Body.
  - Lambda kann Ausführungsumgebungen **jederzeit beenden** (Disposability). Im Speicher stehen nur Caches wie SDK-Clients oder Circuit-Breaker-Zähler, deren Verlust nur die Performance betrifft.
  - Schreibvorgänge sind **idempotent und atomar**: Idempotency-Key, Conditional Writes, eine `TransactWriteItems` je Vorgang.
- **Skalierung:**
  - Lambda startet **pro gleichzeitigem Request eine Umgebung** (horizontal) und skaliert bis auf **null**.
  - DynamoDB On-Demand und API Gateway skalieren automatisch.
  - Grenzen: Concurrency-Quota und Throttling. **[veränderlich]**

**d) (3 P.)**
- **Lock-in (1 P.):** DynamoDB (Single-Table-Design), Cognito, API Gateway, Lambda-Handler, SAM bzw. CloudFormation, Textract.
- **Aufwand (1 P.):**
  - Die **Geschäftslogik** ist portabel: reine Python-Module ohne boto3, getrennte Adapter nach dem Muster Ports & Adapters. Sie läuft z. B. unverändert in FastAPI im Container.
  - Die Handler sind dünn.
  - **Aufwendig** ist das Datenmodell: Das Single-Table-Design müsste für PostgreSQL neu entworfen werden. Dazu kommt der Neubau der IaC, z. B. Terraform mit anderem Provider.
  - Laut Konzept ist allein das Exportskript nach CSV bzw. SQL in ca. einem Tag machbar. **[Annahme]** Neuentwurf von Datenmodell und IaC kommt dazu.
- **Maßnahmen, zwei davon (1 P.):**
  - Hexagonale Architektur bzw. Adapter.
  - **Standard-OIDC**: Die App kennt nur Issuer und Client-ID, ersetzbar durch Keycloak.
  - **OpenAPI**-Spezifikation.
  - **CSV- bzw. JSON-Export** der Daten.
  - S3-kompatible API, ersetzbar durch MinIO.
  - Dokumentierte **Exit-Strategie**.
- **Bewertung:** Lock-in ist hier ein **bewusster Tausch** gegen Betriebsfreiheit und Kosten ≈ 0. „Souveränität ist auch eine Architekturentscheidung.“
