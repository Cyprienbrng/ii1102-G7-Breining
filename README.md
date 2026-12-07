 Système de Gestion Aérienne

Application Java de gestion d'une compagnie aérienne développée dans le cadre du module d'Algorithmicité et Programmation Java (ISEP). Le projet met en œuvre des concepts avancés de programmation orientée objet (POO) tels que l'héritage, l'encapsulation, les associations et la composition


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
Le projet utilise l'outil de gestion et d'automatisation Maven

1. Cloner le dépôt :

   git clone [https://github.com/Cyprienbrng/ii1102-G7-Breining.git](https://github.com/Cyprienbrng/ii1102-G7-Breining.git)
   cd ii1102-G7-Breining

 Limites connues et fonctionnalités non terminées

- **Persistance des données :** L'application fonctionne uniquement en mémoire vive (collections Java `ArrayList`). Aucune base de données ni sauvegarde automatique dans des fichiers externes (CSV/JSON) n'est implémentée ; les données sont réinitialisées à chaque redémarrage du programme.
- **Interface utilisateur :** L'interaction se fait exclusivement en ligne de commande (console) ou via l'exécution de scénarios de test ; aucune interface graphique (JavaFX/Swing) n'a été développée.
- **Gestion avancée des conflits horaires :** La vérification de disponibilité d'un avion ou d'un membre d'équipage contrôle les chevauchements directs, mais ne prend pas encore en compte les temps de rotation (escale technique) entre deux vols consécutifs.
- **Facturation et paiement :** Le système gère la création et l'annulation des réservations, mais n'intègre pas de module de paiement ni de calcul dynamique des tarifs selon la classe ou la période.