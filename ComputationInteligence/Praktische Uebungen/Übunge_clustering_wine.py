import pandas as pd
from sklearn.cluster import k_means, AgglomerativeClustering
from sklearn.metrics import silhouette_score
import matplotlib.pyplot as plt
import numpy as np
from sklearn.metrics.cluster import adjusted_rand_score

file = pd.read_csv("DataSets/wine.csv")
y=file["Wine"]
file = file.drop(columns=["Wine"])

inertia_value =[]
score = []
label = []

for i in range(3,16):
    centroid, labels, inertia = k_means(file, n_clusters=i, n_init="auto", random_state=0)
    inertia_value.append(round(inertia/1000,2))
    score.append(silhouette_score(file, labels, metric="euclidean"))

print("Ausgabe in Werten: Silhouettennkoeffizient:")
print(score, "\n")

plt.plot(range(3,16), inertia_value, marker='o')
plt.title('Ellebogenkriterium')
plt.xlabel('Number of clusters')
plt.ylabel('WSS')
#plt.show()

plt.plot(range(3,16), score, marker='o', color='red')
plt.title('Silhouetten-Koeffizient')
plt.xlabel('Number of clusters')
plt.ylabel('Score')
#plt.show()

#spezifische Auswertung für k=3
# Mapping-Ziel: Cluster-Nummern von KMeans auf das Label von wine.csv übersetzen, das je am häufigsten vorkommt
# Dafür Übersetzungstabelle erstellen: Erst Panda-Tabelle erstellen, dann nach vorhergesagtem Cluster-Label gruppieren, dann davon das true Label auswählen, das am häufigsten vorkommt und daraus ein Dictionary erstellen (Übersetzungstabelle)
# Achtung: Diese Zuweisung funktioniert wegen der Genauigkeit des Clustering, garantiert aber keine 1:1-Zuordnung der Cluster-Nummern zu den tatsächlichen Labels (keine Bijektivität).
centroid, label, inertia = k_means(file, n_clusters=3, n_init="auto", random_state=0)
predicted_labels = label
mapping = (pd.DataFrame({"Predicted Wine": predicted_labels, "Actual Wine": y}).groupby("Predicted Wine")["Actual Wine"]
           .agg(lambda s: s.mode().iat[0]).to_dict())
print("Mapping Häufigster Wert: ", mapping)

# Mit Übersetzungstabelle die vorhergesagten Labels in die gemappten echten Labels übersetzen und die Genauigkeit berechnen, indem das mapped Label mit dem tatsächlichen true Label verglichen wird
mapped_preds = np.array([mapping[p] for p in predicted_labels])
print("Übersetze Clusterzuordnung")
print(mapped_preds, "\n")
print("vorhergesagte Cluster:")
print(predicted_labels)
#mapped_accuracy = (mapped_preds == y).mean() #Alternative zu Zeile 53-56
value=0
for i in range(0,len(y)):
    if(mapped_preds[i] == y[i]): value = value+1
print("Mapped accuracy:", round((value/178)*100,2),"%")

# Adjusted Rand Index - bessere Metrik für Clustering-Evaluierung
ari = adjusted_rand_score(y, predicted_labels)
print("Adjusted Rand Index (ARI):", ari)

score1 = []
#Hierarchisches Clustering
for i in range(3,16):
    cluster = AgglomerativeClustering(n_clusters=i, linkage="complete").fit(file)
    labels = cluster.labels_
    score1.append(silhouette_score(file, labels, metric="euclidean"))

#cluster = AgglomerativeClustering(n_clusters=3, linkage="complete").fit(file)
#labels = cluster.labels_




