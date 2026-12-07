 Système de Gestion Aérienne

Application Java de gestion d'une compagnie aérienne développée dans le cadre du module d'Algorithmicité et Programmation Java (ISEP). Le projet met en œuvre des concepts avancés de programmation orientée objet (POO) tels que l'héritage, l'encapsulation, les associations et la composition[cite: 2, 3].

 👥 Membres du Groupe
* **Cyprien Breining** (Identifiant GitHub : `Cyprienbrng`)

 🚀 Fonctionnalités Réalisées
Modélisation du Domaine (POO) :
   * Hiérarchie des classes autour de `Personne` (`Employe`, `Pilote`, `PersonnelCabine`, `Passager`)[cite: 3].
   * Classes métier : `Vol`, `Avion`, `Aeroport`, `Reservation`[cite: 3]. 
   * Gestion des Réservations et des Vols :
   * Implémentation des relations bidirectionnelles (ex. méthode `reserverVol` liant `Passager` et `Reservation`).
   * Méthodes CRUD pour la gestion des objets et des entités du système[cite: 4].
Gestion Git & Collaboration :
   * Utilisation d'un workflow structuré par branches (`feat/`, `docs/`) avec validation par Pull Requests (PR) sur `main`.
   * Traçabilité de l'assistance IA documentée dans le fichier `JOURNAL_IA.md`[cite: 2, 3].

⚙️ Instructions de Compilation et d'Exécution
Le projet utilise l'outil de gestion et d'automatisation **Maven**[cite: 2].

1. Cloner le dépôt :
   ```bash
   git clone [https://github.com/Cyprienbrng/ii1102-G7-Breining.git](https://github.com/Cyprienbrng/ii1102-G7-Breining.git)
   cd ii1102-G7-Breining