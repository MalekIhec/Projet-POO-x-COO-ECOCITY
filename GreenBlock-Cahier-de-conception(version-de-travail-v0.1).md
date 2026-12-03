# GreenBlock – Cahier de conception

**Version de travail v0.1 (brouillon à discuter en équipe)** · Projet intégré COO – POO · ECOCITY · 2BI · Livrable 1 : mercredi 9 décembre 2026

> Comment lire ce document : les passages marqués **\[À DISCUTER\]** sont des décisions à prendre ensemble. Les passages marqués **\[À COMPLÉTER\]** attendent une information (noms, sources, lien Git). Tout le reste est une proposition.

## 1. Présentation du projet et objectifs

### 1.1 Contexte

En Tunisie, l'étalement urbain, l'urbanisation peu planifiée et l'imperméabilisation croissante des sols dégradent l'environnement et la qualité de vie : émissions de CO₂, pression énergétique et recul des espaces verts.

Selon une étude de l'urbaniste Imen Zaâfrane Zhioua sur le Grand Tunis, relayée par La Presse (août 2025), la surface d'espaces verts ne dépasse pas 3 m² par habitant, alors que l'OMS recommande au moins 10 m².

[lapresse](https://www.lapresse.tn/?p=253424)[allafrica](https://fr.allafrica.com/stories/202508080637.html)

Côté énergie, d'après l'ANME, le bâtiment était en 2021 le premier secteur consommateur d'énergie finale (36 %), devant le transport (32 %) et l'industrie (26 %). Il reste le premier consommateur d'électricité, avec plus de 50 % de la consommation nationale.

Citoyens, étudiants et décideurs manquent d'outils simples pour comprendre l'effet de leurs choix d'aménagement sur l'environnement, le budget et le bien-être.

### 1.2 Problématique

> Comment permettre à des décideurs, des étudiants et des citoyens d'explorer, à travers une simulation interactive simple, l'impact de leurs choix d'aménagement sur le budget, l'environnement et le bien-être des habitants, afin de mieux comprendre les arbitrages d'une ville durable ?

### 1.3 Solution : GreenBlock

GreenBlock est un simulateur de quartier durable développé en Java avec une interface JavaFX, selon l'architecture MVC vue en cours (packages `models`, `control`, `view`).

L'utilisateur crée un quartier avec un budget de départ, puis place des bâtiments sur une grille (maisons, immeubles, usines, panneaux solaires, parcs). À chaque action, l'application recalcule :

| Indicateur | Ce qu'il mesure |
| --- | --- |
| CO₂ | La pollution produite par le quartier |
| Énergie | La production moins la consommation |
| Bonheur | La satisfaction des habitants |
| Budget | Les ressources restantes |

Un bilan final attribue au quartier un score de durabilité, exportable en fichier `.txt` ou `.csv`.

### 1.4 Objectifs

**Objectif général :** sensibiliser à la ville durable en rendant visibles et mesurables les compromis entre budget, écologie et bien-être.

**Objectifs spécifiques :**

1. Créer et aménager un quartier sur une grille interactive.
2. Calculer en temps réel les indicateurs (CO₂, énergie, bonheur, budget).
3. Empêcher les choix impossibles (budget insuffisant, emplacement occupé).
4. Consulter un bilan et l'exporter dans un fichier.

### 1.5 Hypothèses et limites

GreenBlock repose sur un modèle simplifié. Les valeurs de CO₂, d'énergie, de coût et de bonheur de chaque bâtiment sont des estimations pédagogiques. L'application est un outil de sensibilisation : elle ne remplace pas une étude d'urbanisme professionnelle et ne modélise ni les réseaux, ni le trafic, ni les inégalités sociales.

### 1.6 Équipe et dépôt

- Équipe : **\[À COMPLÉTER : 4 noms\]** (équipe de 4 : à confirmer auprès des enseignantes)
- Dépôt Git : **\[À COMPLÉTER : lien\]**

## 2. Analyse des besoins

### 2.1 Besoins fonctionnels

| Code | Besoin | CRUD |
| --- | --- | --- |
| BF1 | Créer un quartier (nom, budget de départ, taille de la grille) | Create |
| BF2 | Placer un bâtiment sur la grille (type, position) | Create |
| BF3 | Consulter la liste et le détail des bâtiments | Read |
| BF4 | Consulter les indicateurs en temps réel | Read |
| BF5 | Modifier un bâtiment (l'améliorer ou le déplacer) | Update |
| BF6 | Démolir un bâtiment (récupération d'une partie du budget) | Delete |
| BF7 | Calculer et consulter le bilan final | Read |
| BF8 | Exporter le bilan en `.txt` ou `.csv` | : |

**Règles de gestion :**

- Un placement est refusé si le budget est insuffisant.
- Un placement est refusé si la case est occupée ou hors grille.
- Un bâtiment inexistant ne peut être ni modifié, ni démoli.

### 2.2 Besoins non fonctionnels

| Code | Catégorie | Besoin |
| --- | --- | --- |
| BNF1 | Ergonomie | Interface claire, messages d'erreur compréhensibles |
| BNF2 | Performance | Indicateurs mis à jour en moins d'une seconde |
| BNF3 | Fiabilité | Aucune saisie invalide ne fait planter l'application |
| BNF4 | Maintenabilité | Architecture MVC ; ajout d'un type de bâtiment sans modifier le reste |
| BNF5 | Portabilité | Fonctionne sur tout poste avec Java |
| BNF6 | Interopérabilité | Fichier exporté lisible dans un éditeur de texte ou Excel |

## 3. Diagramme de cas d'utilisation

### 3.1 Acteurs

| Acteur | Type | Rôle |
| --- | --- | --- |
| Utilisateur | Principal | Utilise le simulateur |
| Système de fichiers du PC | Secondaire | Reçoit le fichier exporté (.txt / .csv) |

### 3.2 Cas d'utilisation

| Cas | Acteur(s) | Lien |
| --- | --- | --- |
| Créer un quartier | Utilisateur |  |
| Placer un bâtiment | Utilisateur | include : Vérifier budget et emplacement |
| Consulter le quartier | Utilisateur |  |
| Modifier un bâtiment | Utilisateur |  |
| Démolir un bâtiment | Utilisateur |  |
| Consulter le bilan | Utilisateur |  |
| Exporter le bilan | Utilisateur + Système de fichiers | include : Calculer le bilan |

### 3.3 Scénario : Placer un bâtiment

**Pré-condition :** un quartier est créé. **Post-condition :** le bâtiment est placé et les indicateurs sont recalculés.

1. L'utilisateur demande l'affichage de la grille.
2. Le système affiche la grille et les types de bâtiments disponibles.
3. L'utilisateur choisit un type de bâtiment, puis une case.
4. Le système vérifie le budget et l'emplacement.
5. Le système place le bâtiment, met à jour le budget et recalcule les indicateurs.
6. Le système affiche la confirmation et les nouveaux indicateurs.

**Alternatives :** 4a. budget insuffisant → message d'erreur, retour au choix du type. 4b. case occupée ou hors grille → message d'erreur, retour au choix de la case.

### 3.4 Scénario : Exporter le bilan

**Pré-condition :** au moins un bâtiment est placé. **Post-condition :** un fichier existe sur le PC.

1. L'utilisateur demande l'export du bilan.
2. Le système calcule le bilan.
3. L'utilisateur choisit le format (.txt ou .csv) et l'emplacement.
4. Le système écrit le fichier via le système de fichiers.
5. Le système confirme l'export.

**Alternative :** 4a. écriture impossible → message d'erreur, proposition d'un autre emplacement.

## 4. Architecture prévue (aperçu pour le diagramme de classes)

| Package | Contenu prévu |
| --- | --- |
| `models` | `Batiment` (abstraite), `Residentiel`, `Maison`, `Immeuble`, `Usine`, `PanneauSolaire`, `Parc`, interfaces `Polluant` et `ProducteurEnergie`, `Quartier`, `Score`, exceptions métier |
| `control` | Classe de gestion du CRUD avec validations, classe d'export du bilan |
| `view` | Écrans JavaFX (accueil, simulation, statistiques, bilan) et menu console de test |

## 5. Points à discuter en équipe

1. **\[À DISCUTER\]** Équipe de 4 : qui écrit aux enseignantes pour confirmer ? Quels seuils s'appliquent ?
2. **\[À DISCUTER\]** Types de bâtiments de la version de base : ceux du tableau ci-dessus, ou autres ?
3. **\[À DISCUTER\]** Indicateurs : CO₂, énergie, bonheur, budget. En ajoute-t-on ou en retire-t-on ?
4. **\[À DISCUTER\]** Format d'export : `.txt`, `.csv` ou les deux ? Quelles colonnes dans le `.csv` ?
5. **\[À DISCUTER\]** Les interfaces `Polluant` et `ProducteurEnergie` ont-elles assez d'implémenteurs pour être réellement utiles ?
6. **\[À DISCUTER\]** Que met-on en bonus seulement si le reste fonctionne ?
7. **\[À DISCUTER\]** Répartition des tâches : qui prend quoi, et date interne pour le diagramme de classes fusionné.
8. **\[À COMPLÉTER\]** Faits chiffrés sourcés pour la section 1.1.
