# Zusammenfassung Virtualisierung und Cloud Computing

**Modul:** Virtualisierung und Cloud Computing (Prof. Dr. Hüffmeyer, RH Köln)
**Grundlage:** Foliensätze `01_Virt_Cloud_gesamt`, `02_Cloud_bis0812_gesamt`, `06_Cloud-Computing-Gesamt-mit-Lösungen`, `04_Cloud_1012`, `05_Cloud_1712_Compliance_Souveraenitaet` sowie das Fallbeispiel Weinkeller-AWS-Konzept.
**Prüfung:** Klausur 120 Minuten, ein Blatt als Hilfsmittel. Aufbau siehe [Klausur und roter Faden](#0-klausur-und-roter-faden).

> **So nutzt du dieses Dokument:** Teil A/B ist Technikwissen (Virtualisierung, Container, Kubernetes), Teil C das Cloud-Begriffsgerüst (NIST, Service-/Bereitstellungsmodelle, Cloud-native), Teil D der Betrieb (HA/DR, Netzwerk, IAM, Krypto, IaC), Teil E Recht und Souveränität, Teil F ein durchgerechnetes Cloud-native-Beispiel. Zum Üben: [`Probeklausur_Cloud.md`](Probeklausur_Cloud.md) mit [Musterlösung](Probeklausur_Cloud_Loesung.md) und [`Probeklausur_Cloud_2.md`](Probeklausur_Cloud_2.md) mit [Musterlösung](Probeklausur_Cloud_2_Loesung.md).
>
> Angaben, die über die Folien hinausgehen (Paragraphen, Daten, Preise), sind als *(Zusatzwissen)* markiert. **[veränderlich]** steht an Werten, die sich bei Anbietern oder im Recht ändern. **Folienfehler** sind ausdrücklich gekennzeichnet.

**Gewichtung laut Vorlesung (17.12.):** Kurzfragen ca. 23 % · Virtualisierung ca. 27 % · Cloud-Architektur der **eigenen Anwendung** ca. 50 %.

---

## Inhalt

0. [Klausur und roter Faden](#0-klausur-und-roter-faden)

**Teil A: Virtualisierung**
1. [Virtualisierung und Hypervisor](#1-virtualisierung-und-hypervisor)
2. [Over-Commitment und Ressourcen](#2-over-commitment-und-ressourcen)
3. [Paravirtualisierung](#3-paravirtualisierung)
4. [VMs im Netzwerk](#4-vms-im-netzwerk)
5. [Konsolidierung, Storage und Snapshots](#5-konsolidierung-storage-und-snapshots)

**Teil B: Container und Orchestrierung**
6. [Container vs. VM](#6-container-vs-vm)
7. [Namespaces und cgroups](#7-namespaces-und-cgroups)
8. [Docker](#8-docker)
9. [Kubernetes](#9-kubernetes)

**Teil C: Cloud-Grundlagen und Architektur**
10. [NIST-Definition](#10-nist-definition)
11. [Bereitstellungsmodelle](#11-bereitstellungsmodelle)
12. [WAS/WO/WER und Servicemodelle](#12-waswower-und-servicemodelle)
13. [Cloud-native und die 12 Faktoren](#13-cloud-native-und-die-12-faktoren)
14. [Pets vs. Cattle, Skalierung und Elastizität](#14-pets-vs-cattle-skalierung-und-elastizität)
15. [Cloud Placement](#15-cloud-placement)

**Teil D: Infrastruktur, Netzwerk, Sicherheit, Betrieb**
16. [Verfügbarkeit, HA und DR](#16-verfügbarkeit-ha-und-dr)
17. [Cloud Networking](#17-cloud-networking)
17a. [Speicher und Datenbanken](#17a-speicher-und-datenbanken)
17b. [Kommunikationsmuster](#17b-kommunikationsmuster)
18. [Shared Responsibility und IAM](#18-shared-responsibility-und-iam)
18a. [Pentests in der Cloud](#18a-pentests-in-der-cloud)
19. [Verschlüsselung und Schlüsselverwaltung](#19-verschlüsselung-und-schlüsselverwaltung)
20. [Infrastructure as Code und GitOps](#20-infrastructure-as-code-und-gitops)
20a. [DevOps und Betrieb](#20a-devops-und-betrieb)

**Teil E: Compliance und digitale Souveränität**
21. [Compliance vs. Souveränität, Regelwerke](#21-compliance-vs-souveränität-regelwerke)
22. [Extraterritoriales Recht](#22-extraterritoriales-recht)
23. [Souveräne Cloud und Verträge](#23-souveräne-cloud-und-verträge)

**Teil F: Cloud-native in der Praxis**
24. [Fallbeispiel Weinkeller](#24-fallbeispiel-weinkeller)
24a. [Fallstudie Medizintechnik](#24a-fallstudie-medizintechnik)

**Anhang**
25. [Formeln und Merkwerte](#25-formeln-und-merkwerte)
26. [Glossar](#26-glossar)
27. [Kontrollfragen zum Selbsttest](#27-kontrollfragen-zum-selbsttest)

---

## 0. Klausur und roter Faden

| Aufgabe | Anteil | Was erwartet wird |
|---|---|---|
| **1 Kurzfragen** | ca. 23 % | je 1–2 Punkte, unabhängig voneinander, Cloud **und** Virtualisierung: kurz, präzise, **mit Begründung** |
| **2 Virtualisierung** | ca. 27 % | Teile A und B dieses Dokuments |
| **3 Cloud-Architektur** | ca. 50 % | die **eigene Anwendung** (Projekt oder AWS-Café-Lab) beschreiben und begründen |

**Spielregeln:** immer begründen · Skizzen sind ausdrücklich erwünscht · gefragt ist die **Herleitung**, nicht das Auswendiglernen von Diensten · nicht Umgesetztes darf fiktiv sein, muss aber als **Annahme** gekennzeichnet werden.

**Aufgabe 3, Gewicht der Teile (Reihenfolge der Folie, Balkenlänge):** Architektur und Cloud-native Microservices (am meisten) · Ziele und Anforderungen · Kommunikation, Deployment, Betrieb · Sicherheit und Datenschutz · Weiterentwicklung.

**Der rote Faden in sieben Schritten** (Fallstudie der Vorlesung: „Genau so gehen Sie in der Klausur für Ihre eigene Anwendung vor.“)

1. **Szenario verstehen:** Nutzer, Geschäftsziel, Rahmenbedingungen.
2. **Anforderungen ordnen:** funktional, nicht-funktional, daraus benötigte Fähigkeiten (*Capabilities*).
3. **Qualitätsziele messbar machen:** „95 % der Anfragen unter 500 ms“, „RTO 4 h, RPO 5 min“ statt „schnell und sicher“.
4. **Prinzipien und Patterns ableiten:** *Ziel → Prinzip → Pattern*. Patterns begründen, nicht sammeln.
5. **Grobe Architektur** von außen nach innen: Edge → Eingang → Compute → Daten → Betrieb.
6. **Resilienz:** HA über mehrere AZs, DR über eine zweite Region.
7. **Entscheidungen begründen:** „X statt Y, weil Anforderung Z“, dazu ein Nachteil.

**Beispielkette:** *Mittagsspitze ohne Eingriff* → Elastizität → horizontale, zustandslose Skalierung → erst jetzt der Dienst (Lambda oder Container mit Autoscaling).

---

# Teil A: Virtualisierung

## 1. Virtualisierung und Hypervisor

**Idee:** In der von-Neumann-Architektur hat alles eine Speicheradresse. Der **Hypervisor** (Virtual Machine Monitor, VMM) bildet echte Hardware-Adressen auf **virtuelle Adressen** ab („mappen“) und stellt sie den Gast-Betriebssystemen bereit. So entstehen virtuelle CPUs, virtueller RAM, virtuelle Festplatten und virtuelle Netzwerkadapter — einer virtuellen Platte ist z. B. das darunterliegende RAID egal.

**Aufgaben des Hypervisors:** Ressourcen zuteilen (auch mit Over-Commitment) · VMs voneinander und vom Host **isolieren** · privilegierte Gastzugriffe **abfangen** und weiterleiten · VMs erzeugen, starten, stoppen, migrieren.

### 1.1 Typ 1 vs. Typ 2

| | **Typ 1 („Bare Metal“)** | **Typ 2 („hosted“)** |
|---|---|---|
| Läuft auf | direkt auf der Hardware (die Schicht ist faktisch selbst ein Betriebssystem) | einem normalen Betriebssystem, als Anwendung |
| Einsatz | Rechenzentrum, Server | lokale PCs, Entwicklung, Test |
| Beispiele | VMware ESXi, Hyper-V Server, Xen, KVM | VMware Workstation, VirtualBox, Parallels, Hyper-V unter Windows 10/11 |
| Overhead | gering | höher: Aufrufe laufen zusätzlich durch den Host-Kernel |

- **KVM** ist ein **Linux-Kernel-Modul**, nutzt **QEMU** zur Hardware-Virtualisierung. Die Einordnung Typ 1/2 ist laut Folie **nicht klar definiert**: Typ 1, weil der Kernel selbst zum Hypervisor wird; Typ 2, weil ein vollwertiges Linux darunter läuft. Nutanix AHV basiert auf KVM.
- **Isolationskonzepte** *(Zusatzwissen)*: Hyper-V → Eltern-/Kindpartitionen; Xen → privilegierte `dom0` verwaltet unprivilegierte `domU`. AWS EC2 nutzte historisch Xen, heute das **Nitro-System** (KVM-basiert).

### 1.2 Vor- und Nachteile im Rechenzentrum

**Vorteile:** Hardware muss nicht zur Anwendung passen (preis-/leistungseffektiv kaufen) · einfacher Ersatz/Wartung · **bessere Auslastung durch Ressourcen-Pools** · automatisierte Verwaltung · **weniger Energie/Platz** durch Konsolidierung · **Hochverfügbarkeit** (Live-Migration macht Wartungsfenster überflüssig) · Mandantenfähigkeit und Self-Service über Rollen.

**Nachteile:** die Abstraktionsschicht kostet selbst Ressourcen (heute gering) · zunächst **mehr Systeme** zu betreiben (VMs + physische Infrastruktur) · ohne HA sind bei einem Hostausfall viele VMs betroffen.

---

## 2. Over-Commitment und Ressourcen

**Over-Commitment** heißt: mehr virtuelle Ressourcen zusagen, als physisch da sind, in der Annahme, dass nicht alle VMs gleichzeitig alles ausreizen. Nutzen: bessere Auslastung, Konsolidierung, weniger Kosten.

**Rechenschema (aus der Probeklausur):**
- **vCPU-Ratio** = Σ vCPU der VMs / physische Kerne. Beispiel: (10·4 + 6·8) / 32 = 88/32 = **2,75 : 1**.
- **RAM-Ratio** = Σ VM-RAM / physischer RAM. Beispiel: (10·32 + 6·64) / 512 = 704/512 = **1,375 : 1** (137,5 %).
- Faustregel: Ratios bis ca. **1,5 : 1** beim RAM gelten als unkritisch.

**Bei Übertreibung wird es langsam:** Prozesse warten auf CPU-Zeit; **RAM wird auf Platte ausgelagert (Paging)** → massive Einbrüche. **RAM-Over-Commitment ist meist kritischer als CPU.**

**HA-Reserve (N+1):** In einem 2-Host-Cluster muss jeder Host den anderen mittragen können. Fällt ein Host aus und 2·704 GB laufen auf 512 GB → 2,75 : 1 → unbenutzbar. Abhilfe: **HA-Admission-Control** (je Host ≤ 512·1,5/2 ≈ 384 GB), dritter Host, **Neustart-Prioritäten**, Right-Sizing, Reservierungen/Limits.

---

## 3. Paravirtualisierung

- **Problem:** Systemaufrufe aus dem Gast laufen in dessen Kernel, der „denkt“, er spreche mit Hardware. Der Hypervisor fängt sie ab (bei Typ 2 zusätzlich durch den Host-Kernel). Das ist **ineffizient**.
- **Funktion:** Der paravirtualisierte Hypervisor bietet dem Gast **Hypercalls** (spezielle API-Aufrufe), die direkt an die Hardware leiten. Dafür muss der Gast **wissen, dass er virtualisiert ist** → angepasstes OS/Treiber, z. B. **virtio**.
- **Vorteil:** Effizienzsteigerung, vor allem bei **I/O**.
- **Nachteil:** Gast muss angepasst sein; nicht jeder Hypervisor/jedes OS unterstützt es; **Isolation sinkt** (die vollständige Kapselung wird teilweise aufgehoben).

---

## 4. VMs im Netzwerk

| Modus | Bedeutung |
|---|---|
| **Internal** | Kommunikation nur zwischen den VMs desselben Virtual Hosts |
| **NAT** | VM-Adresse wird auf die Host-Adresse übersetzt; VM kommt ins Netz, ist aber als Teil des Hosts maskiert und **nicht von außen ansprechbar** |
| **Bridged** | VM ist eigener Netzteilnehmer mit eigener IP (ein Switch ist eine Multiport-Bridge) |
| **Host-Only** | VM spricht nur mit dem Host (und ggf. anderen VMs) |

---

## 5. Konsolidierung, Storage und Snapshots

**Migration physisch → virtuell:**
- **„Zu Fuß“:** Altsystem sichern → gleiches OS in der VM aufsetzen → Anwendungen installieren → Daten aus dem Backup importieren. **Vorteil:** kein alter Ballast, keine speziellen Hardware-Treiber.
- **Automatisiert (P2V):** z. B. **VMware vCenter Converter**, **Azure Site Recovery** (Microsoft Virtual Machine Converter ist abgekündigt).
- **Bezug zur Cloud:** Liegt der Server als VM vor, ist der Weg in die Cloud trivial (hochladen). Für große Datenmengen: Offline-Transfer, z. B. **AWS Snowball**.

**Thin vs. Thick Provisioning:**
- **Thin:** virtuelle Platte belegt nur den geschriebenen Platz, wächst bei Bedarf → spart Platz, erlaubt Over-Commitment des Datastores. **Risiko:** Wächst die Summe über die physische Kapazität, **läuft der Datastore voll** → alle VMs stehen/pausieren (Monitoring nötig).
- **Thick:** volle Größe sofort reserviert (lazy/eager zeroed) → planbare Leistung, kein Überbuchungsrisiko.

**Ein Snapshot ist kein Backup.** Er hält einen Zeitpunkt fest (meist Delta-Datei) und eignet sich zum **schnellen Zurückrollen** (z. B. vor Updates), hängt aber von der Basisplatte auf **demselben Storage** ab. Fällt der Storage aus oder verschlüsselt Ransomware ihn, ist beides weg. Lange Snapshots wachsen und bremsen. Ein Backup gehört auf ein **getrenntes Medium/Ort** (**3-2-1-Regel**: 3 Kopien, 2 Medien, 1 extern), der Restore muss getestet werden.

---

# Teil B: Container und Orchestrierung

## 6. Container vs. VM

- **Container** = Kapselung/Sandbox, die **auf einem OS läuft und dessen Kernel nutzt**. Technisch: ein Linux-Prozess mit eigenen **Namespaces** und eigener **cgroup**.
- **Isolation:** viel geringer als bei einer VM — **kein eigener Kernel**, alle Container teilen den Host-Kernel → Rechte müssen eingeschränkt werden.
- **Ressourcen:** kein Gast-OS → keine Lizenzkosten, keine OS-Administration je Instanz, keine ungenutzten OS-Teile; Start in **Sekunden** („superschnelle, leichtgewichtige VMs“).
- **OS-Abhängigkeit:** Container sind betriebssystemabhängig — Linux-Container brauchen einen Linux-Kernel, Windows-Container einen Windows-Kernel. Unter Windows laufen Linux-Container nur über **WSL 2** / eine Linux-VM (Docker Desktop).
- **Zustand:** Container werden je nach Last gestartet, beendet, ersetzt → Zustand im Container geht verloren. **Stateless ist einfach, stateful braucht persistente Volumes** (K8s: StatefulSets, Persistent Volumes). Bibliotheken müssen in **jedem** Image neu gepatcht werden (Image neu bauen).

---

## 7. Namespaces und cgroups

**Merksatz:** **Namespaces** regeln, **was ein Prozess sieht** (Isolation), **cgroups** regeln, **wie viel er verbrauchen darf** (Begrenzung). Erst beides zusammen ergibt einen abgeschlossenen, fair begrenzten Container.

**Namespace-Arten:** PID, Netz, Mount, User, IPC, UTS (Hostname).

**Beispiel `unshare`:**
- `--user` neuer User-Namespace · `--map-root-user` eigene UID → root (0) **im Namespace** · `--pid` neuer PID-Namespace · `--fork` startet `bash` als Kind (wird PID 1) · `--mount-proc` eigenes `/proc`.
- Ergebnis: `ps` zeigt nur `bash` (**PID 1**) und `ps`; root-Rechte gelten **nur im Namespace**, nicht auf dem Host.

**cgroups** (Control Groups) begrenzen CPU, RAM, Prozessanzahl, I/O:
- **CPU** (cgroup v2): `cpu.max = "50000 100000"` → ca. 50 %.
- **Speicher:** `memory.max = 100M` → bei Überschreitung schlagen Allokationen fehl bzw. der **OOM-Killer** beendet den Prozess; Host und andere cgroups bleiben unberührt.

**Container-Sicherheit** (weil der Kernel geteilt wird): User-Namespaces/**rootless** · Capabilities reduzieren, **seccomp**, AppArmor/SELinux · **kein `--privileged`**, kein gemounteter `docker.sock` · Dateisystem read-only · Ressourcenlimits via cgroups.

---

## 8. Docker

### 8.1 `docker container run`
Beispiel `docker container run -d --name web -p 8000:8080 profhuef/gsd:ctr2023`:
- `run`: Container aus Image erzeugen und starten (fehlt das Image, wird es aus der Registry geladen).
- `-d` detached (Hintergrund) · `--name web` frei gewählter Name · `-p 8000:8080` **Port-Mapping** Host 8000 → Container 8080 · `repo:tag` = Docker-Hub-ID : Tag.

### 8.2 Lebenszyklus
`create`/`run` → **running** → `stop` → **exited** (`ls -a` zeigt es) → `start`/`restart` → running → optional `pause`/`unpause` → `rm` → **gelöscht**. Nach `rm` liefert `start web` einen **Fehler** (Container existiert nicht mehr); das Image bleibt, ein neuer Container braucht `run`.

### 8.3 Docker Compose
`compose up --detach` legt deklarativ den **Soll-Zustand** an: Netzwerke, Volumes, Services (Image bauen/ziehen, Ports mappen, Volumes mounten). Services finden sich per **DNS über den Service-Namen**. `down --volumes` stoppt/löscht Container, Netze **und benannte Volumes** → persistente Daten weg (in Produktion Vorsicht).

### 8.4 Registry und OCI
- **Registry:** zentrale Ablage zum Teilen von Images (`push`/`pull`), damit Dev/Test/Prod dasselbe Image nutzen. Beispiele: Docker Hub, Amazon ECR, Azure ACR, Google Artifact Registry, Quay.
- **OCI** (Open Container Initiative): Standards für **Image-, Runtime- und Distribution-Spec** → herstellerübergreifende Kompatibilität.

---

## 9. Kubernetes

**Warum:** Komplexe Anwendungen in großer Skalierung lassen sich von Hand kaum verwalten.

| | **Docker** | **Docker Compose** | **Kubernetes** |
|---|---|---|---|
| Umfang | Images bauen, Container auf **einem Host** | Multi-Container-App auf **einem Host** (YAML) | **Orchestrierung über einen Cluster** vieler Knoten |
| Leistung | — | kein Self-Healing über Knoten | Scheduling, **Self-Healing**, Skalierung, Rolling Updates, Service Discovery, Load Balancing |

- Kubernetes arbeitet **deklarativ** (Soll-Zustand, den Controller laufend herstellen), führt OCI-/Docker-Images aus (Runtime **containerd**/CRI-O) und ist portabel zwischen Anbietern („Einfachheit von PaaS mit Flexibilität von IaaS“). Es ersetzt **nicht** Docker als Build-Werkzeug, sondern Compose/Swarm auf Cluster-Ebene.

**Quorum (HA der Control Plane):** Ein Cluster braucht eine **Mehrheit**, um entscheidungsfähig zu bleiben. **Quorum = ⌊n/2⌋ + 1.**

| Knoten | Quorum | verträgt Ausfälle |
|---|---|---|
| 3 | 2 | 1 |
| 4 | 3 | 1 |
| 5 | 3 | 2 |

Ein gerader Knoten bringt keine zusätzliche Toleranz; bei einer 2:2-Trennung hätte keine Seite Mehrheit (**Split Brain**). Deshalb **ungerade** Knotenzahl.

---

# Teil C: Cloud-Grundlagen und Architektur

## 10. NIST-Definition

Fünf **wesentliche Eigenschaften** — alle fünf müssen vorliegen, sonst ist es nur Virtualisierung:

| Eigenschaft | Bedeutung | Beispiel |
|---|---|---|
| **On-Demand Self-Service** | Ressourcen jederzeit **ohne menschliche Interaktion** mit dem Anbieter beziehen | VM per Konsole/API in Minuten |
| **Broad Network Access** | Zugriff übers Netz mit Standardmechanismen, von verschiedenen Geräten | Web-App per HTTPS |
| **Resource Pooling** | gebündelte Ressourcen, mehreren Mandanten dynamisch zugewiesen; Kunde kennt den physischen Ort nicht, wählt aber die Region | geteilte Hosts |
| **Rapid Elasticity** | schnell, oft automatisch hoch-/runterskalieren, scheinbar unbegrenzt | Auto Scaling |
| **Measured Service** | Nutzung messen, überwachen, transparent abrechnen (**Pay-per-Use**) | Abrechnung pro Sekunde/Request/GB |

**Kernaussage:** Ein RZ mit VMs, in dem man per Ticket wochenlang auf eine VM wartet, ist virtualisiert, **aber keine Cloud**. Virtualisierung ist nur der erste Schritt.

---

## 11. Bereitstellungsmodelle

| Modell | Bedeutung |
|---|---|
| **Public Cloud** | Dienste übers Internet für einen breiten Markt, typisch Pay-per-Use |
| **Private Cloud** | ausschließlich für **eine** Organisation (intern oder durch Dritte gehostet) |
| **Hybrid Cloud** | Kombination eigener (On-Prem/Private) und externer Ressourcen; Make und Buy je Use Case |
| **Multi-Cloud** | parallele Nutzung **mehrerer Anbieter** |
| **Community Cloud** | von mehreren Institutionen mit ähnlichen Interessen/Regulierung geteilt |

**On- vs. Off-Premises** = Ort der Leistungserbringung (eigenes vs. externes RZ), **unabhängig vom Servicemodell**: Auch eine Private Cloud kann off-prem laufen. Eine Private Cloud muss **nicht** im eigenen RZ liegen — entscheidend sind die **NIST-Eigenschaften**.

---

## 12. WAS/WO/WER und Servicemodelle

| W | Frage | Begriffe |
|---|---|---|
| **WAS** | welcher Dienst? (Servicemodell) | SaaS, PaaS, IaaS, FaaS, CaaS |
| **WO** | woher/wo? (Bereitstellung/Ort) | Public, Private, Hybrid, Multi, Community, Distributed, On-/Off-Prem |
| **WER** | wer ist beteiligt? (Aktoren) | Cloud Provider, Consumer, **Broker** (vermittelt/kombiniert), **Auditor** (unabhängige Bewertung), Carrier (Netz, *Zusatzwissen*) |

### 12.1 Servicemodelle (Verantwortungs-Stufen)
**On-Prem → IaaS → CaaS → PaaS → FaaS → SaaS**: je höher, desto mehr verantwortet der Provider.
- **IaaS:** VMs, Storage, Netz (Kunde patcht Gast-OS).
- **PaaS:** Plattform/Laufzeit (z. B. Managed DB, Elastic Beanstalk).
- **CaaS:** Container as a Service (z. B. EKS — AWS verwaltet nur die **Control Plane**, Worker-Nodes/Workloads bleiben beim Kunden, außer mit Fargate).
- **FaaS/Serverless:** ereignisgesteuerte Funktionen.
- **SaaS:** fertige Anwendung.

### 12.2 „Serverless“ (AWS-Beispiele)
| Dienst | Typ | Kennzeichen |
|---|---|---|
| **Lambda** | FaaS | ereignisgesteuert, **Scale-to-Zero**, Abrechnung pro Aufruf/ms, max. 15 min |
| **Fargate** | serverlose Container-Engine (ECS/EKS) | keine Serververwaltung, Abrechnung pro vCPU/GB und Zeit. Kein automatisches, anfragegesteuertes Scale-to-Zero wie bei Lambda; man kann die Anzahl der Tasks aber selbst auf 0 setzen |
| **Elastic Beanstalk** | **PaaS, nicht serverlos** | legt EC2, Auto Scaling, LB an und verwaltet sie; Instanzen laufen und kosten dauerhaft |

**Welche Laufzeit wähle ich?** *Lambda* für kurze, ereignisgesteuerte Aufgaben mit schwankender Last · *Fargate* für Container ohne Serververwaltung und Laufzeiten über 15 Minuten · *Beanstalk* für eine klassische Web-App mit wenig Aufwand · *EC2* für Spezialanforderungen (GPU, Kernel, dauerhaft hohe Last).

**ECS oder EKS:** ECS ist einfacher und AWS-spezifisch, die Steuerungsebene kostet nichts extra. EKS ist Standard-Kubernetes, portabler, aber aufwendiger, die Control Plane kostet laut Folie rund 73 $/Monat **[veränderlich]**.

**„Serverless“ ist irreführend:** Es gibt Server, sie werden nur vom Provider betrieben und abstrahiert. Gemeint sind: keine Serververwaltung, automatische Skalierung bis null, Pay-per-Use.

### 12.3 SaaS als Geschäftsmodell
„Aus einem Softwareverkäufer wird ein Betreiber eines Dienstes“: einmalige Lizenz + Wartung → wiederkehrendes **Abo**; Kostenstruktur mit 24/7-Betrieb, SLA, Mandantenfähigkeit; Organisation DevOps/Continuous Delivery; Kundenbeziehung laufend (**Churn**-Risiko). **Kein** Vorteil: die „einfachere Integration mit On-Prem“ — die ist eher eine Hauptschwierigkeit (APIs/Konnektoren, SSO/Federation, Datensynchronisation, Latenz).

---

## 13. Cloud-native und die 12 Faktoren

**Definition nach Kratzke:** ein **verteiltes, beobachtbares, elastisches**, auf **horizontale Skalierbarkeit** optimiertes **Service-of-Services-System**, das seinen **Zustand in möglichst wenigen zustandsbehafteten Komponenten isoliert**, nach **Cloud-fokussierten Designmustern** entworfen, auf **elastischen Self-Service-Plattformen** betrieben.

**Abgrenzungen:**
- **Cloud-enabled** = bestehende Workloads mit wenig Änderung verlagern (**Lift & Shift**).
- **Cloud-native** = Architektur + Betriebsmodell + Entwicklungsprinzipien für Änderungsfähigkeit und Automatisierung.
- Microservices allein machen **nicht** cloud-native (sonst „verteilter Monolith“); Kubernetes ist **eine Option**, nicht Pflicht (geht auch mit FaaS/PaaS).

**12-Faktor-App (wichtige Faktoren):**
- **III Config:** Konfiguration getrennt vom Code (Umgebungsvariablen, Secrets separat) → portabel zwischen Stages.
- **VI Processes:** zustandslos, Zustand in Backing Services.
- **XI Logs:** als Event-Stream nach stdout.
- **V Build, Release, Run:** strikt getrennt (**Build once, deploy many**).
- Ziel insgesamt: portabel, automatisierbar, für dynamische Cloud-Umgebungen.

---

## 14. Pets vs. Cattle, Skalierung und Elastizität

| | **Pets** (klassisch) | **Cattle** (cloud-native) |
|---|---|---|
| Identität | individuell benannt, von Hand gepflegt | austauschbar, aus Vorlagen erzeugt |
| Ausfall | aufwendige Reparatur | **löschen, neue automatisch starten** |
| Konfiguration | historisch gewachsen | **Konfiguration ist Code**, reproduzierbar |
| Skalierung | größere Maschine (vertikal) | mehr Instanzen (horizontal, Autoscaling) |

- **Scale-up (vertikal):** einem Knoten CPU/RAM hinzufügen → physische Grenzen, oft Neustart.
- **Scale-out (horizontal):** Knoten/Instanzen hinzufügen → braucht zustandslose Instanzen + Load Balancer.
- **Elastizität** = **automatische, dynamische** Anpassung an die Last (hoch **und** runter).
- **Skalierbarkeit** = eher die **geplante** Anpassung bzw. die Fähigkeit dazu.

---

## 15. Cloud Placement

**Leitfragen für jeden Workload:** Compliance/Datenschutz (wo dürfen Daten liegen?) · Kosten (Capex vs. Opex, konstant/volatil?) · Skalierungsbedarf · Kontrolle vs. Aufwand · Kritikalität/Verfügbarkeit.

| Workload | Empfehlung | Begründung |
|---|---|---|
| Kundenportal (Lastspitzen) | **Public**, EU-Region, Multi-AZ, CDN, Autoscaling | Elastizität, Pay-per-Use; sensible Daten im Backend |
| Gesundheitsdaten | **Private/souverän** (EU-Anbieter oder Sovereign Controls, KYOK/HYOK), ggf. hybrid | Art. 9 DSGVO, CLOUD-Act-Zugriff ausschließen, C5 |
| KI-Experimente | **Public** (GPU on demand, Managed ML) | volatile Last, keine GPU-Investition; nur anonyme Daten, Budgets, Lock-in beachten |
| Legacy-ERP | **On-Prem/Private**, ggf. hybrid | Lizenz an Hardware, monolithisch, keine Elastizität, hohe Kritikalität |
| Backup/Archiv | **Public Object Storage** (Archiv-Klasse), EU | günstig/GB, **Object Lock (WORM)** gegen Ransomware, eigene Schlüssel; Egress/Formatlebensdauer, 3-2-1 |

---

# Teil D: Infrastruktur, Netzwerk, Sicherheit, Betrieb

## 16. Verfügbarkeit, HA und DR

- **HA** hält den Dienst beim **Ausfall einzelner Komponenten** verfügbar (Redundanz, automatisches Failover, Multi-AZ). HA schützt **nicht** vor logischen Fehlern — eine Löschung wird mitrepliziert.
- **DR** stellt den Betrieb **nach schweren Ereignissen** wieder her (Regionsausfall, Ransomware, Datenkorruption).
- **RTO** (Recovery Time Objective): max. tolerierbare **Zeit bis zur Wiederherstellung**.
- **RPO** (Recovery Point Objective): max. tolerierbarer **Datenverlust** (Zeitraum zwischen letztem sicheren Stand und Ausfall).

**RTO/RPO-Beispiel:** Letztes Backup 02:00, Ausfall 14:30, Restore 3 h. → **RPO** = 12,5 h (>1 h → verletzt); **RTO** ≈ 3–3,5 h (≤4 h → knapp erfüllt). Abhilfe RPO: **Point-in-Time-Recovery** (Logs ≤15 min), Replikation (Multi-AZ synchron, Cross-Region asynchron), Restore üben.

### 16.1 Verfügbarkeitsrechnung
- **Seriell** (Kette): Verfügbarkeiten **multiplizieren** → die Kette ist immer schlechter als ihr schwächstes Glied.
- **Parallel/redundant:** A = 1 − (1 − a)ⁿ.
- **Ausfallzeit/Jahr** = (1 − A) · 8760 h.

Beispiel: App 0,995 redundant → 1 − (1−0,995)² = 0,999975; gesamt 0,9999 · 0,999975 · 0,9995 ≈ **99,94 %** (≈ 5,5 h/Jahr). Ein Server ohne Redundanz: ≈ 99,44 % (≈ 49 h/Jahr). → Redundanz der schwächsten Komponente bringt fast eine Größenordnung.

### 16.2 DR-Strategien und Deployments
| DR-Strategie *(Einteilung nach AWS)* | Was läuft in der zweiten Region? | RTO/RPO | Kosten |
|---|---|---|---|
| **Backup & Restore** | nichts, nur Backups | Stunden | gering |
| **Pilot Light** | nur der Datenkern, repliziert | Zehn Minuten bis Stunden | niedrig |
| **Warm Standby** | alles, in kleiner Ausführung | Minuten | mittel |
| **Active-Active** | alles, unter Last | nahe null | hoch |

**Auswahl:** RPO 5 min schließt reines Backup & Restore aus. RTO nahe null würde Active-Active verlangen; ist das zu teuer, ist Warm Standby der begründete Kompromiss (so auch die Fallstudie der Vorlesung).

- **Zero-Footprint-DR:** in der Sekundärregion **keine aktive Infrastruktur**; Wiederherstellung über **Backups + IaC**. Für unkritische Workloads mit Kostenfokus.
- **Standby:** wichtige Komponenten vorab bereitgestellt (meist offline) → deutlich kleineres RTO, für halbkritische Workloads.
- **Canary:** zunächst nur ein **kleiner Teil des Verkehrs** auf die neue Version, dann schrittweise mehr.
- **Blue/Green:** zwei **vollständige Umgebungen**, kompletter Umschalt → **schneller Rollback**.

---

## 17. Cloud Networking

- **VPC** `/16` = 2¹⁶ = **65 536** Adressen. Ein `/24` = 256 Adressen, davon bei AWS **251 nutzbar** (AWS reserviert 5: Netzadresse, `.1` Router, `.2` DNS, `.3` Reserve, `.255` Broadcast). CIDR-Block zwischen `/16` und `/28`, nach dem Anlegen nicht änderbar; Subnetze dürfen sich nicht überschneiden.
- **Public Subnet:** Route `0.0.0.0/0 → Internet Gateway (igw)` + öffentliche IPs. Aller Verkehr ohne spezifischere Route geht über das IGW (**Longest Prefix Match**).
- **Private Subnet:** erreicht übers **NAT Gateway** **ausgehend** das Internet (Updates, APIs), ist aber **nicht von außen erreichbar**. Das NAT GW liegt **im Public Subnet** (braucht selbst eine Route zum IGW); ein NAT GW pro AZ vermeidet AZ-übergreifende Abhängigkeit.
- **Load Balancer:** **ALB** = OSI-**Schicht 7** (HTTP/HTTPS, host-/pfadbasiert); AWS verlangt Subnetze in **mindestens zwei AZs**, damit der LB selbst hochverfügbar ist.
- **Site-to-Site VPN:** verschlüsselte **IPsec**-Verbindung übers Internet (AWS: Virtual Private Gateway, Firma: Customer Gateway); ohne Internet: **Direct Connect**. **Überlappende CIDR** (beide 10.0.0.0/16) → Routing nicht eindeutig, die VPC-`local`-Route gewinnt → vorab überschneidungsfrei planen.
- **Transit Gateway (Hub-and-Spoke):** Vollvermaschung kostet n(n−1)/2 Peerings (12 VPCs = 66, nicht transitiv). Mit TGW hängt jede VPC/VPN **einmal** am Hub → zentrale Route-Tables.

---

## 17a. Speicher und Datenbanken

| Speicher | Zugriff | Einsatz |
|---|---|---|
| **Block** (EBS) | wie eine Festplatte an einer VM | Betriebssystem, Datenbank |
| **File** (EFS) | gemeinsames Dateisystem | mehrere Server, gleiche Dateien |
| **Object** (S3) | per HTTP-API, Objekt + Metadaten | Bilder, Backups, statische Website |

**S3:** Haltbarkeit 11×9, regional über mehrere AZs, standardmäßig **privat**. *Versionierung* schützt vor versehentlichem Überschreiben, *Lifecycle-Regeln* verschieben alte Daten in günstigere Klassen oder löschen sie. Davor CloudFront für Cache und TLS. **Haltbarkeit ist nicht Verfügbarkeit:** Haltbar heißt „geht nicht verloren“, verfügbar heißt „gerade erreichbar“.

| | **RDS (relational)** | **DynamoDB (NoSQL)** |
|---|---|---|
| Stark bei | Joins, SQL-Auswertungen, Transaktionen über Tabellen | bekannten Zugriffen per Schlüssel, großer schwankender Last |
| Skalierung | vor allem vertikal, Lesen über Read Replicas | horizontal über den Partition Key |
| Ausfallschutz | **Multi-AZ:** synchrone Standby-Kopie, Failover laut Folie 1–2 min | automatisch über drei AZs |
| Grenzen | Verbindungen, Instanzgröße | 400 KB je Eintrag, keine Joins, **Hot Partition** bei schlecht gewähltem Schlüssel |

**Klassische Verwechslung:** Die **Multi-AZ-Standby** dient der **Verfügbarkeit** und beantwortet (in der klassischen Variante) keine Lesezugriffe. Die **Read Replica** dient der **Leseleistung** und wird asynchron aktualisiert.

**Polyglot Persistence:** je Aufgabe die passende Datenbank, z. B. Bilder in S3, Buchungen in RDS, Speisekarte in DynamoDB.

---

## 17b. Kommunikationsmuster

**Drei Fragen vor jeder Entscheidung:** Wartet der Sender auf die Antwort? Wer soll empfangen (einer, viele)? Wer steuert den Ablauf?

| Situation | Muster | Dienst (Beispiel) |
|---|---|---|
| Nutzer wartet auf das Ergebnis | synchroner Aufruf über Gateway | API Gateway → Lambda |
| Arbeit darf später erledigt werden, genau ein Bearbeiter | **Queue** | SQS |
| ein Ereignis, viele Interessenten | **Publish/Subscribe** (Fan-out) | SNS, dahinter je eine SQS |
| Ereignisse nach Regeln verteilen | **Event Bus** | EventBridge |
| geordneter Datenstrom, mehrfach lesbar | **Streaming** | Kinesis |
| mehrere Schritte mit Fehlerbehandlung | **Orchestrierung** (Saga) | Step Functions |
| auf Datenänderung reagieren | **Change Data Capture** | DynamoDB Streams |

**Faustregel:** Synchron nur, wenn jemand sofort auf die Antwort wartet.

**Wichtige Begriffe:**
- **Idempotenz:** Queues liefern *mindestens einmal*. Doppelte Verarbeitung darf nichts kaputt machen.
- **Dead-Letter Queue:** fängt Nachrichten auf, die wiederholt scheitern.
- **Saga:** Statt einer verteilten Transaktion hat jeder Schritt eine **Kompensation** (Platz reserviert → Zahlung scheitert → Platz freigeben).
- **Dual Write vermeiden:** Nicht getrennt in Datenbank und Queue schreiben, eines von beiden kann scheitern. Besser das Ereignis aus der Datenbankänderung ableiten.
- **Circuit Breaker, Retry mit Backoff:** verhindern, dass ein langsamer Dienst alle anderen mitreißt.

---

## 18. Shared Responsibility und IAM

**Merksatz:** Der Provider ist für die Sicherheit **„of the cloud“** zuständig, der Kunde für die Sicherheit **„in the cloud“**. Die Grenze hängt vom **Servicemodell** ab (je höher die Abstraktion, desto mehr der Provider).

| Aufgabe | Wer |
|---|---|
| Gast-OS patchen (IaaS) | Kunde |
| DB-Engine patchen (PaaS/Managed DB) | Provider |
| Zugriffskontrolle / IAM | **immer Kunde** |
| physische Sicherheit, RZ | Provider |
| **Datenverantwortung / Klassifizierung** | **immer Kunde** (auch bei SaaS) |

**IAM — vier Fragen:** **Wer** (Principal)? Auf **welche Ressource**? **Welche Aktion**? Unter **welchen Bedingungen** (Quell-IP, MFA, Verschlüsselung)?

- **Authentifizierung** = „Wer bist du?“ (Identität); **Autorisierung** = „Was darfst du?“ (Befugnis). Angemeldet **ohne Policy** = darf nichts (bei AWS implizit **Deny**).
- **Benutzer** = dauerhafte Identität mit **langlebigen Credentials** (Mensch). **Rolle** = **keine dauerhaften Credentials**, wird **temporär übernommen**, kurzlebige Credentials — besser für Dienste (Lambda, EC2).
- **Federation** = **Vertrauensbeziehung** IdP ↔ Service Provider; Anwendung hält keine Passwörter, bekommt ein Token (SAML/OIDC), verbindet Sicherheitsdomänen. **SSO** = die **Nutzersicht** (einmal anmelden). Federation ist die Technik, SSO das Erlebnis.

---

## 18a. Pentests in der Cloud

- **Der Scope folgt der Shared Responsibility:** Testen darf man nur, was man selbst verantwortet, also eigene Anwendungen, Konfiguration und Rechte.
- **Erlaubt:** eigene Ressourcen scannen, Web- und API-Tests, IAM-Fehlkonfigurationen und Rechteausweitung, Prüfung der eigenen Erkennung.
- **Tabu:** DoS/DDoS (auch simuliert), Flooding, fremde Mandanten, Angriffe auf die Plattform des Providers.
- **Genehmigung:** Die großen Anbieter verlangen für gelistete Dienste keine Vorabgenehmigung mehr, aber ihre Regeln gelten **[veränderlich]**. Schriftliche Rules of Engagement mit dem eigenen Auftraggeber braucht man immer.

---

## 19. Verschlüsselung und Schlüsselverwaltung

| Zustand | Situation | Schutz |
|---|---|---|
| **at Rest** | persistenter Speicher (DB, Object Storage, Volume) | Verschlüsselung mit Provider- oder eigenen Schlüsseln (KMS) |
| **in Transit** | unterwegs zwischen Nutzer/Anwendung/Diensten | **TLS**, ggf. VPN, Zertifikate |
| **in Use** | in CPU/RAM verarbeitet, dort **unverschlüsselt** | **Confidential Computing** (hardwarebasierte TEE, Memory Encryption) |

**Bedrohung für Data in Use:** Zugriff auf unverschlüsselten RAM durch privilegierte Plattformzugriffe (**Memory Dumps durch Cloud-Admins**, kompromittierter Hypervisor) — auch bei verschlüsseltem Storage und TLS.

„**Verschlüsselt = sicher**“ ist unvollständig: Offen bleibt der **Zustand** und **wer die Schlüssel kontrolliert**. Verschlüsselung ohne kontrollierten Schlüsselzugriff verlagert das Problem nur von den Daten auf den Schlüssel.

**Schlüsselhoheit:**
- **BYOK** (Bring your own Key): eigener Schlüssel im Cloud-KMS → **operationale** Sicherheit (Admins **sollen** nicht zugreifen, könnten aber technisch).
- **KYOK** (Keep your own Key): eigenes HSM unter Kundenkontrolle → **technische** Sicherheit (Provider **kann nicht** zugreifen).
- **HYOK** (Hold your own Key): Schlüssel **vollständig außerhalb** der Cloud (externes KMS).

**HSM** = manipulationsgeschützte Hardware, erzeugt/speichert Schlüssel und rechnet darin; privates Material **verlässt das Modul nie im Klartext**; Manipulationsversuche → Löschung; zertifiziert nach **FIPS 140-2/140-3** (in regulierten Bereichen als Nachweis verlangt).

---

## 20. Infrastructure as Code und GitOps

- **Deklarativ** (Zielzustand, „was“): Terraform, CloudFormation/SAM, K8s-Manifeste. **Imperativ** (Befehlsfolge, „wie“): Skripte mit CLI-Aufrufen.
- **Terraform-Konzepte:** **Provider** (spricht die Anbieter-API), **Resource** (z. B. `aws_s3_bucket`), **State** (Terraforms „Gedächtnis“, Abgleich Code ↔ Realität), **Variables & Outputs**.
- **Idempotenz:** Mehrfaches `apply` mit unverändertem Code → „No changes“ (Soll = Ist).
- **GitOps:** **Git ist die einzige Quelle der Wahrheit**; Änderungen nur über **Pull Requests** (`plan` als PR-Kommentar, `apply` nach Merge) oder ein GitOps-Operator (Argo CD). **Drift** = manuelle Konsolenänderung weicht vom Code ab; der nächste `plan` zeigt/korrigiert sie.

---

**Terraform-Ablauf:** `init` (Provider laden) → `plan` (Änderungen anzeigen) → `apply` (umsetzen) → `destroy` (abbauen). Der **State** gehört geschützt in einen gemeinsamen Speicher mit Sperre, nicht ins Git, weil er Geheimnisse enthalten kann *(Zusatzwissen)*.

**Werkzeuge:** Anbietergebunden sind CloudFormation, CDK, Bicep; anbieterübergreifend Terraform, OpenTofu, Pulumi. „Übergreifend“ heißt gleiches Werkzeug, **nicht** gleicher Code: Die Ressourcen bleiben anbieterspezifisch.

**GitOps Push oder Pull:** *Push:* Die Pipeline hat Zugriff auf die Umgebung und rollt aus. *Pull:* Ein Operator im Cluster (Argo CD, Flux) holt sich den Sollzustand aus Git und korrigiert Drift laufend. Vorteil Pull: Die Pipeline braucht keine Produktionszugänge.

---

## 20a. DevOps und Betrieb

- **You build it, you run it:** Das Team, das entwickelt, betreibt auch. Weg vom *Projekt* (endet mit Übergabe) zum *Produkt* (dauerhafte Verantwortung).
- **CALMS:** Culture, Automation, Lean, Measurement, Sharing.
- **Rollen:** *DevOps* ist vor allem eine Arbeitsweise; *SRE* betreibt mit Softwaremethoden und Fehlerbudgets; *Platform Engineering* baut Selbstbedienungsplattformen für andere Teams.
- **DORA-Metriken** (nicht mit der EU-Verordnung DORA verwechseln!): Deployment-Frequenz, Lead Time for Changes, Change-Failure-Rate, Time to Restore. Die ersten zwei messen **Tempo**, die letzten zwei **Stabilität**.
- **SLI → SLO → SLA:** Messwert (SLI), internes Ziel (SLO), vertragliche Zusage (SLA). **Fehlerbudget** = 100 % − SLO. Bei 99,9 % sind das rund 43 Minuten im Monat. Ist es verbraucht, geht Stabilität vor neuen Funktionen.
- **Beobachtbarkeit:** Metriken (*wie viel?*), Logs (*was ist passiert?*), Traces (*wo unterwegs?*). Alarme nur auslösen, wenn jemand handeln muss, sonst droht Alarmmüdigkeit. Dazu Runbooks und Postmortems ohne Schuldzuweisung.
- **FinOps:** Kosten sichtbar machen (Tags, Budgets) und als Architekturkriterium behandeln.
- **Backups zählen erst, wenn der Restore geübt ist.**

---

# Teil E: Compliance und digitale Souveränität

> **Hinweis:** Die Folien nennen Regelwerke meist nur mit Namen. Artikel-/Paragraphenangaben sind **Zusatzwissen**, das Punkte sichert. Recht ändert sich — vor der Klausur gegen die aktuellen Fassungen prüfen (eur-lex.europa.eu, gesetze-im-internet.de).

## 21. Compliance vs. Souveränität, Regelwerke

| | **Cloud Compliance** | **Digitale Souveränität** |
|---|---|---|
| Leitfrage | „Erfüllen wir die Regeln?“ | „Wer hat faktisch **Zugriff und Kontrolle** — auch im Krisenfall?“ |
| Ziel | Konformität | Kontrolle, Wahlmöglichkeiten, Handlungsfähigkeit |
| Nachweis | Zertifikate, Audits, Verträge (anbieterunabhängig) | Architektur- und Anbieterentscheidungen (betrifft extraterritoriales Recht) |

**Merksatz:** „Compliance zeigt, dass man die Spielregeln einhält. Souveränität fragt, wer die Spielregeln (und den Stecker) in der Hand hat.“ Souveränität ist **nicht** vollständige Unabhängigkeit, sondern Kontrolle und Handlungsfähigkeit.

| Regelwerk | Art *(Zusatzwissen)* | Inhalt |
|---|---|---|
| **DSGVO** | EU-**Verordnung** (2016/679), gilt unmittelbar | Schutz personenbezogener Daten, auch für Nicht-EU-Anbieter mit EU-Bezug (Art. 3) |
| **BSI C5** | Kriterienkatalog, Wirtschaftsprüfer-**Testat** Typ 1 (Stichtag) / Typ 2 (Zeitraum) | deutscher Katalog für Cloud-Sicherheit, v. a. öffentlicher Sektor; verlangt Transparenz über Standort/Gerichtsbarkeit |
| **ISO/IEC 27001** | internationale Norm, **Zertifizierung** | ISMS; Cloud-Ergänzungen 27017/27018 |
| **SOC 2** | US-Prüfstandard (AICPA), Type I/II | Trust Services Criteria (Sicherheit, Verfügbarkeit, Vertraulichkeit …) |
| **NIS2** | EU-**Richtlinie** (2022/2555), national umzusetzen | Cybersicherheit wesentlicher/wichtiger Einrichtungen; Lieferkette (Art. 21), Meldefristen 24 h/72 h/1 Monat (Art. 23) |
| **DORA** | EU-**Verordnung** (2022/2554), seit 17.01.2025 | digitale Resilienz im **Finanzsektor**; IKT-Drittparteienrisiko inkl. Cloud (Art. 28–30) |
| **EU AI Act** | EU-**Verordnung** (2024/1689) | risikobasierte KI-Regulierung |

> **Merke:** **DORA ist eine Verordnung** (gilt unmittelbar), **NIS2 eine Richtlinie** (muss national umgesetzt werden). Die Folien vom 17.12. stellen das richtig dar; ein älterer Foliensatz nannte beide „EU-Richtlinien“.

**Was der Kunde selbst tun muss (sinngemäß nach den Folien vom 17.12.):** Anforderungen kennen → Daten klassifizieren → passende Region und Dienste wählen → sicher konfigurieren (IAM, Verschlüsselung) → Verträge schließen → Nachweise sammeln → laufend überwachen. Das Zertifikat des Providers deckt nur dessen Teil ab.

---

## 22. Extraterritoriales Recht

**Datenstandort ≠ Rechtsstandort.** Dass Daten in Frankfurt liegen, ist nur **Data Residency**; entscheidend ist, welcher Rechtsordnung der Anbieter/Mutterkonzern unterliegt.

- **US CLOUD Act** (2018, *Zusatzwissen* 18 U.S.C. § 2713): verpflichtet US-Anbieter, auf Anordnung Daten herauszugeben, die sie besitzen/kontrollieren — **weltweit**, auch in Frankfurt. Laut Folie: gezielte Herausgabe, keine Massenüberwachung.
- **FISA Section 702:** erlaubt US-Diensten die Überwachung von **Nicht-US-Personen** außerhalb der USA; US-Dienstleister können zur Mitwirkung verpflichtet werden. Befristet, mehrfach verlängert. **[veränderlich]**
- **Konflikt mit der DSGVO:** Drittlandübermittlung nur unter **Art. 44 ff.**; nach **Art. 48** nur auf Grundlage einer internationalen Übereinkunft (Rechtshilfe). Vertragliche Zusagen lösen den Konflikt **nicht** auf.
- **Schrems II** (EuGH 16.07.2020, C-311/18): **Privacy Shield ungültig**; **Standardvertragsklauseln** bleiben, aber mit **Transfer Impact Assessment** und ggf. **Zusatzmaßnahmen** (z. B. Verschlüsselung mit EU-kontrollierten Schlüsseln).
- **Data Privacy Framework** (Angemessenheitsbeschluss 10.07.2023, Art. 45): erlaubt Übermittlung an **zertifizierte** US-Unternehmen, **beseitigt den CLOUD-Act-Konflikt aber nicht vollständig**; umstritten („Schrems III“ möglich). **[veränderlich]**

„DSGVO-konform“ und ISO 27001 sagen **nichts** über Zugriffe fremder Rechtsordnungen. Abmilderung: **KYOK/HYOK/clientseitige Verschlüsselung** (Provider kann nur Chiffretext herausgeben), EU-Betrieb, souveräner/europäischer Anbieter.

---

## 23. Souveräne Cloud und Verträge

- **Data Residency** = **wo** liegen Daten (S3 in Frankfurt). **Data Boundary** = in welchem Bereich Daten **verarbeitet** werden dürfen — inkl. Metadaten, Logs, Telemetrie, Identitäts- und Control-Plane-Daten, Backups → **stärker** als der Speicherort. Merksatz: **Datenresidenz ≠ Datensouveränität.**
- **Souveränität = Kontrolle + Wahlmöglichkeiten + Handlungsfähigkeit**, nicht Autarkie. Drei Dimensionen: **Daten** (wo, wer hat Zugriff, wer hält Schlüssel) · **operativ und juristisch** (wer betreibt, welches Recht gilt) · **technologisch** (offene Standards, Austauschbarkeit).
- **Drei Anbietermodelle:** eigene EU-Einheit eines Hyperscalers (AWS European Sovereign Cloud) · **Partnermodell** (z. B. Delos Cloud, Bleu, Google mit T-Systems) · **europäischer Anbieter** (STACKIT, IONOS, OVHcloud, Open Telekom Cloud).
- **Gaia-X** ist ein **Rahmenwerk** für Regeln und Interoperabilität, **kein Cloud-Anbieter**.
- **„Europäisch“ ist nicht automatisch „souverän“:** Auch dort kann man in Abhängigkeit geraten. Der **Exit-Test** hilft: Könnten wir in vertretbarer Zeit wechseln, mit welchen Daten, welchem Code, welchen Kosten?
- **Souveränität ist ein Trade-off** gegen Funktionsumfang, Kosten und Tempo. Man wählt sie je Workload nach Schutzbedarf.
- **Vier Stufen:** (1) EU-Region (nur Residenz) → (2) Sovereign Controls → (3) Sovereign/Dedicated Cloud → (4) Private/air-gapped. Für Gesundheitsdaten mind. **Stufe 2–3**, Schlüssel per **KYOK/HYOK**.
- **Verträge:** **AVV nach Art. 28 DSGVO** (Weisungsgebundenheit, TOMs, Unterauftragsverarbeiter nur mit Genehmigung, Auditrechte); bei Drittlandzugriff **Art. 44 ff.** (DPF Art. 45 oder SVK Art. 46 + TIA); **TOMs Art. 32**, **DSFA Art. 35**, **Verzeichnis Art. 30**. *(Zusatzwissen Sozialrecht: § 80 SGB X, § 393 SGB V für Cloud im Gesundheitswesen — vor der Klausur prüfen.)*
- **Warum Zertifikate nicht reichen:** sie decken nur „Security **of** the cloud“ ab; die **regulatorische Verantwortung bleibt beim Kunden** (richtige Region, Datenklassifizierung, IAM/MFA/Least Privilege, Verschlüsselung, Backup, Incident Management 72 h nach Art. 33).
- **AWS European Sovereign Cloud:** **kein** europäischer Anbieter (AWS bleibt US-Hyperscaler), aber getrennte Partition, eigene Rechtsperson nach dt. Recht, EU-Betrieb, gleiche APIs. Laut Folie seit 15.01.2026, erste Region Brandenburg. **[veränderlich]** → **Anbieterherkunft und Souveränitätsgrad sind verschiedene Dimensionen.**

---

# Teil F: Cloud-native in der Praxis

## 24. Fallbeispiel Weinkeller

Durchgerechnetes Beispiel einer **serverlosen Cloud-native-App**. Eignet sich als Vorlage für Teil F (eigene App).

**Architektur:** Android-App → **Cognito** (OIDC + PKCE, JWT) → **API Gateway HTTP API** (JWT-Authorizer, Throttling, TLS) → 5 **Lambdas** (Python, arm64, keine VPC) → **DynamoDB** (Single-Table-Design, On-Demand, PITR 35 d) / **S3** (Fotos via Presigned URLs) → **Textract** per S3-Event (async, SQS-DLQ). Betrieb: CloudWatch, X-Ray, SNS. IaC **SAM**, CI/CD **GitHub Actions**. Region eu-central-1.

**Servicemodelle:** Lambda = **FaaS**; API Gateway/DynamoDB/S3/Cognito/Textract/SQS = **PaaS/BaaS**; GitHub Actions = SaaS. **Kein IaaS** (keine EC2/VPC). Bereitstellung: **Public Cloud**.

**Pflichtabwägungen (X statt Y, weil …):**
- **Lambda statt EC2/Fargate:** Scale-to-Zero, 0 USD im Free Tier, kein Patchen. Contra: Cold Start, 15-min-Limit, Lock-in.
- **DynamoDB statt RDS:** serverlos, keine VPC, kein NAT, atomare Transaktionen. Contra: Access Patterns vorab, keine Joins.
- **HTTP API statt REST:** nativer JWT-Authorizer, günstiger. REST nur für API Keys/WAF.
- **Cognito statt API Key:** echte Nutzeridentität, MFA, Token-Ablauf.
- **SAM statt Terraform/CDK:** kein Bootstrap, Serverless-Kurzschreibweise.

**Zustand (12-Faktor VI):** fachlicher Zustand in **DynamoDB**, Fotos in **S3**, Nutzer in **Cognito**. Lambda ist zustandslos; jede Anfrage bringt alles mit (JWT, IDs, Body); Schreibvorgänge **idempotent/atomar** (Idempotency-Key, Conditional Writes, `TransactWriteItems`). **Config (III):** Umgebungsvariablen aus SAM, Secrets im SSM Parameter Store, derselbe Code in dev/prod.

**Skalierung:** Lambda startet pro gleichzeitigem Request eine Umgebung (horizontal, bis null); DynamoDB On-Demand und API Gateway skalieren automatisch; Grenze: Concurrency-Quota/Throttling.

**Verfügbarkeit/DR:** Multi-AZ inklusive, seriell ≈ 99,89 % (Produkt der SLAs); PITR → RPO ≈ 5 min, RTO ≤ 2 h; Region weg → **Zero-Footprint-DR** (IaC in zweiter Region + CSV-Import). Global Tables verworfen (Last-Writer-Wins bricht die Bestandsinvariante).

**Sicherheit:** IAM — **eine Rolle pro Funktion**, keine Funktion hat `dynamodb:Scan`/`s3:DeleteObject`/`iam:*`; `dynamodb:LeadingKeys` begrenzt auf Präfixe. S3: Block Public Access, SSE-S3, TLS-Pflicht, Versionierung, Presigned POST (Valet Key). Secrets im SSM SecureString, **nie in Env-Variablen/Git**.

**Lock-in & Exit:** gebunden an DynamoDB/Cognito/API Gateway/Lambda/SAM/Textract. Portabel bleibt die **Geschäftslogik** (reine Module ohne SDK, **Ports & Adapters**), dünne Handler. Aufwendig: Single-Table-Design für PostgreSQL neu entwerfen, IaC neu bauen. Maßnahmen: hexagonale Architektur, **Standard-OIDC**, OpenAPI, **CSV/JSON-Export**, S3-kompatible API, dokumentierte **Exit-Strategie**. Fazit: Lock-in als **bewusster Tausch** gegen Betriebsfreiheit und Kosten ≈ 0 — „Souveränität ist auch eine Architekturentscheidung.“

---

## 24a. Fallstudie Medizintechnik

Beispiel aus der Vorlesung vom 17.12. für den [roten Faden](#0-klausur-und-roter-faden). Als **Muster für den Gedankengang** lernen, nicht als Musterarchitektur.

| Anforderung (Beispielwerte der Folien) | Prinzip | Pattern bzw. Entscheidung |
|---|---|---|
| 95 % der Anfragen unter 500 ms | Skalierbarkeit, Nähe zum Nutzer | CDN, horizontale Skalierung, Cache |
| Aufträge: RPO ≤ 5 min | Design for Failure | Multi-AZ-Datenbank, Replikation in zweite Region, **kein** reines Backup & Restore |
| Aufträge: RTO 1 h (AZ) / 4 h (Region) | Design for Failure, Kosten | **Warm Standby** in zweiter EU-Region |
| monatliche Releases ohne Ausfall | Automatisierung | CI/CD, Rolling Update, Health Checks |
| Daten in der EU | Compliance by Design | Region, Schlüsselhoheit, AVV |
| mehrere Kanäle (Web, App, Geräte) | lose Kopplung | API Gateway, **BFF** je Kanal, Event Bus |

**Zielbild von außen nach innen:** Edge (DNS, CDN, WAF, DDoS-Schutz) → API Gateway → Kubernetes über drei AZs (BFFs und Fachdienste) → Multi-AZ-Datenbank und Event Bus; Altsysteme per Direct Connect mit VPN als Ersatzweg; zweite Region als Warm Standby.

**Migration eines Altsystems:** **Strangler Fig**: neue Funktionen Stück für Stück daneben bauen und den Verkehr umleiten, bis das Alte leer läuft. **Bulkhead:** Ressourcen abschotten, damit ein überlasteter Teil die anderen nicht mitreißt.

---

# Anhang

## 25. Formeln und Merkwerte

| Größe | Formel / Wert |
|---|---|
| Over-Commitment-Ratio | Σ virtuelle Ressource / physische Ressource (RAM-Richtwert ≤ 1,5 : 1) |
| Verfügbarkeit seriell | A = a₁ · a₂ · … (schlechter als das schwächste Glied) |
| Verfügbarkeit redundant | A = 1 − (1 − a)ⁿ |
| Ausfallzeit pro Jahr | (1 − A) · 8760 h |
| Quorum | ⌊n/2⌋ + 1 → ungerade Knotenzahl wählen |
| Adressen in /n | 2^(32 − n); bei AWS 5 reservierte pro Subnetz |
| VPC-Peering (Vollmesh) | n(n − 1)/2 (nicht transitiv) → TGW bei vielen VPCs |
| RPO / RTO | tolerierbarer **Datenverlust** / tolerierbare **Ausfallzeit** |
| Meldefristen | DSGVO 72 h (Art. 33) · NIS2 24 h/72 h/1 Monat |

## 26. Glossar

| Begriff | Bedeutung |
|---|---|
| **AVV** | Auftragsverarbeitungsvertrag (Art. 28 DSGVO) |
| **AZ** | Availability Zone (getrenntes RZ innerhalb einer Region) |
| **BYOK/KYOK/HYOK** | eigener Schlüssel im KMS / im eigenen HSM / außerhalb der Cloud |
| **CaaS/FaaS/IaaS/PaaS/SaaS** | Container-/Function-/Infrastructure-/Platform-/Software-as-a-Service |
| **cgroup** | Control Group: begrenzt Ressourcen eines Prozesses |
| **CIDR** | Classless Inter-Domain Routing (z. B. /16, /24) |
| **Cloud-native** | verteilt, elastisch, beobachtbar, horizontal skalierbar (Kratzke) |
| **Drift** | Abweichung der realen Infrastruktur vom IaC-Code |
| **Elastizität** | automatische, dynamische Lastanpassung (hoch und runter) |
| **HSM** | Hardware Security Module (FIPS 140-2/3) |
| **HA / DR** | Hochverfügbarkeit / Notfallwiederherstellung |
| **Hypervisor (VMM)** | Virtualisierungsschicht, stellt VMs Ressourcen bereit |
| **IaC** | Infrastructure as Code |
| **Idempotenz** | mehrfaches Anwenden → gleicher Zustand |
| **Lift & Shift** | cloud-enabled: Workload mit wenig Änderung verlagern |
| **NAT Gateway** | ausgehender Internetzugang für private Subnetze |
| **Namespace** | isoliert, was ein Prozess sieht (PID, Netz, Mount …) |
| **NIST** | US-Normungsinstitut; Cloud-Definition (5 Eigenschaften) |
| **OCI** | Open Container Initiative (Image/Runtime/Distribution) |
| **Over-Commitment** | mehr virtuelle als physische Ressourcen zusagen |
| **Pets vs. Cattle** | gepflegte Einzelserver vs. austauschbare Instanzen |
| **Quorum** | Mehrheit für Entscheidungsfähigkeit (⌊n/2⌋+1) |
| **RPO / RTO** | tolerierbarer Datenverlust / tolerierbare Ausfallzeit |
| **Shared Responsibility** | Provider „of the cloud“, Kunde „in the cloud“ |
| **Thin/Thick Provisioning** | bedarfsweise wachsende / sofort reservierte Platte |
| **TGW** | Transit Gateway (Hub-and-Spoke für VPCs) |
| **VPC** | Virtual Private Cloud (virtuelles, privates Netz) |

## 27. Kontrollfragen zum Selbsttest

*(Abschnittsverweise in Klammern.)*

**Virtualisierung**
1. Was ist ein Hypervisor, und wie mappt er Ressourcen? (1)
2. Vergleiche Typ 1 und Typ 2. Warum ist KVM nicht eindeutig einzuordnen? (1.1)
3. Nenne drei RZ-Vorteile und einen Nachteil der Virtualisierung. (1.2)
4. Berechne vCPU- und RAM-Ratio und beurteile sie. Warum ist RAM-Over-Commitment kritischer? (2)
5. Was passiert bei einem Hostausfall ohne HA-Reserve, und welche Abhilfen gibt es? (2)
6. Welches Problem löst Paravirtualisierung, und was ist der Preis? (3)
7. Unterscheide Internal, NAT, Bridged, Host-Only. (4)
8. Beschreibe P2V und den Weg in die Cloud. (5)
9. Thin vs. Thick — welches Risiko hat Thin? Warum ist ein Snapshot kein Backup? (5)

**Container und Orchestrierung**
10. Wie unterscheiden sich Container und VM in Isolation, Ressourcen und OS-Abhängigkeit? (6)
11. Was regeln Namespaces, was cgroups? Was zeigt `ps` im neuen PID-Namespace? (7)
12. Worauf achtet man bei der Container-Sicherheit? (7)
13. Erkläre `docker run -d --name web -p 8000:8080 image:tag`. (8.1)
14. Nenne den Container-Lebenszyklus. Was passiert nach `rm`? (8.2)
15. Was macht `compose up/down --volumes`? Was sind Registry und OCI? (8.3, 8.4)
16. Grenze Docker, Compose und Kubernetes ab. (9)
17. Berechne das Quorum für 3/4/5 Knoten. Warum ungerade? (9)

**Cloud-Grundlagen**
18. Nenne die fünf NIST-Eigenschaften. Warum ist ein VM-RZ allein keine Cloud? (10)
19. Unterscheide Public/Private/Hybrid/Multi/Community und On-/Off-Prem. (11)
20. Ordne Begriffe den Dimensionen WAS/WO/WER zu. (12)
21. Vergleiche Lambda, Fargate, Elastic Beanstalk. Warum ist „serverless“ irreführend? (12.2)
22. Definiere Cloud-native nach Kratzke. Grenze cloud-enabled ab. (13)
23. Nenne vier 12-Faktoren mit Bezug. (13)
24. Erkläre Pets vs. Cattle sowie Scale-up/-out und Elastizität vs. Skalierbarkeit. (14)
25. Ordne fünf Workloads einem Placement zu und begründe. (15)

**Infrastruktur, Netz, Security, Betrieb**
26. Unterscheide HA und DR sowie RTO und RPO. (16)
27. Berechne Verfügbarkeit seriell und redundant plus Ausfallzeit/Jahr. (16.1)
28. Erkläre Zero-Footprint vs. Standby und Canary vs. Blue/Green. (16.2)
29. Wie viele Adressen hat ein /24 bei AWS? Wo liegt das NAT Gateway und warum? (17)
30. Was leistet ein ALB, und warum mindestens zwei AZs? (17)
31. Was passiert bei überlappenden CIDR-Blöcken? Wann Transit Gateway? (17)
32. Wer ist für was zuständig (Shared Responsibility)? Was bleibt immer beim Kunden? (18)
33. Nenne die vier IAM-Fragen. Unterscheide Authentifizierung/Autorisierung und Benutzer/Rolle. (18)
34. Erkläre die drei Datenzustände und die Bedrohung für Data in Use. (19)
35. Unterscheide BYOK, KYOK, HYOK sowie operationale und technische Sicherheit. Was ist ein HSM? (19)
36. Deklarativ vs. imperativ, Idempotenz, GitOps und Drift. (20)

**Compliance und Souveränität**
37. Unterscheide Compliance und Souveränität. (21)
38. Ordne DSGVO, C5, ISO 27001, SOC 2, NIS2, DORA ein. Welches davon ist Verordnung, welches Richtlinie? (21)
39. Was besagen CLOUD Act, FISA 702, Schrems II und das DPF? (22)
40. Unterscheide Data Residency und Data Boundary. Nenne die vier Souveränitätsstufen. (23)
41. Welche Verträge braucht man, und warum reichen Zertifikate nicht? (23)
42. Ist die AWS European Sovereign Cloud eine „europäische Cloud“? (23)

**Eigene App**
- Leite für deine App eine Kette *Ziel → Prinzip → Pattern → Dienst* her. (0)
- Welche DR-Strategie passt zu RPO 5 min und RTO 4 h, und warum nicht die billigste? (16.2)
- Multi-AZ-Standby oder Read Replica: Wofür ist was? (17a)
- Wann Queue, wann Publish/Subscribe, wann synchron? (17b)
- Was darf ein Pentest in der Cloud nicht? (18a)
- Was messen die vier DORA-Metriken? Was ist ein Fehlerbudget? (20a)
- Warum ist „europäischer Anbieter“ nicht dasselbe wie „souverän“? (23)

43. Skizziere Datenfluss und Servicemodelle einer serverlosen App. (24)
44. Warum Lambda statt EC2, DynamoDB statt RDS? (24)
45. Wo liegt der Zustand, und warum sind die Funktionen zustandslos? (24)
46. Wie entsteht Lock-in, und wie begrenzt man ihn? (24)

---

*Viel Erfolg in der Klausur! Zum Üben: [Probeklausur](Probeklausur_Cloud.md) mit [Musterlösung](Probeklausur_Cloud_Loesung.md) · [Probeklausur 2](Probeklausur_Cloud_2.md) mit [Musterlösung](Probeklausur_Cloud_2_Loesung.md) · [weitere Übungsaufgaben](Uebungsaufgaben_Cloud.md) mit [Lösung](Uebungsaufgaben_Cloud_Loesung.md). Als erlaubtes Blatt: [Café-Spickzettel](CloudNativeCafe_Spickzettel.pdf).*
