# Projet Spring Boot - Gestion de Bibliothèque

Ce projet est une application Spring Boot simple réalisée selon les spécifications demandées.

## Fonctionnalités
- **Architecture 3-couches** : Controller, Service, Repository.
- **Accès aux données** : Utilisation de `JdbcTemplate` avec la librairie `SimpleFlatMapper` pour gérer les jointures de manière fluide.
- **Base de données** : MySQL (configurée pour `localhost:3306` avec la base `library_db`).
- **Opérations CRUD** : Implémentées pour les Livres, Auteurs et Catégories.
- **API REST** : Points d'accès disponibles sous `/api/books`, `/api/authors`, et `/api/categories`.

## Prérequis
- Java 17 ou supérieur.
- Maven.
- MySQL Server installé et en cours d'exécution.
- Créer une base de données nommée `library_db` (ou laisser l'application la créer si les privilèges le permettent).

## Installation et Exécution dans Spring Tools Suite (STS)
1. **Importer le projet** :
   - Ouvrez STS.
   - Allez dans `File` > `Import...`.
   - Choisissez `Maven` > `Existing Maven Projects`.
   - Sélectionnez le dossier racine du projet.
2. **Configuration MySQL** :
   - Vérifiez les informations dans `src/main/resources/application.properties` (utilisateur, mot de passe).
3. **Lancer l'application** :
   - Faites un clic droit sur le projet > `Run As` > `Spring Boot App`.
4. **Accéder à l'application** :
   - Ouvrez votre navigateur sur `http://localhost:8080`.

## Structure du Code
- `model/` : Entités (POJO).
- `repository/` : Interfaces et implémentations JDBC avec SimpleFlatMapper.
- `service/` : Logique métier.
- `controller/` : Contrôleurs REST et Web.
