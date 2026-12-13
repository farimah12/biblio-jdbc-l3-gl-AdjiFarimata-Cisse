# BiblioJDBCL3

**Application de gestion de bibliothèque développée en Java avec PostgreSQL.**

## Description

BiblioJDBCL3 est une application de gestion de bibliothèque permettant de gérer les livres, les auteurs, les catégories, les étudiants et les emprunts.

Ce projet a été réalisé dans le cadre de ma formation en Génie Logiciel.

## Fonctionnalités

- Gestion des livres (ajout, consultation, modification et suppression).
- Gestion des auteurs.
- Gestion des catégories.
- Gestion des étudiants.
- Gestion des emprunts.
- Consultation des statistiques de la bibliothèque.

## Technologies utilisées

- **Langage :** Java (JDK 25)
- **Base de données :** PostgreSQL
- **Accès aux données :** JDBC
- **IDE :** IntelliJ IDEA
- **Gestion de versions :** Git et GitHub

## Architecture du projet

```text
src/
└── sn/isi/biblio/
    ├── config/
    ├── dao/
    ├── exception/
    ├── impl/
    ├── model/
    ├── service/
    ├── ui/
    └── Main.java

sql/
├── data.sql
├── schema-mysql.sql
└── schema-postgres.sql
```

## Installation et configuration

### 1. Cloner le projet

```bash
git clone https://github.com/farimah12/biblio-jdbc-l3-gl-AdjiFarimata-Cisse.git
```

### 2. Ouvrir le projet

Ouvrir le dossier du projet dans IntelliJ IDEA.

### 3. Configurer PostgreSQL

- Créer une base de données nommée `BiblioJDBCL3_db`.
- Exécuter le script `sql/schema-postgres.sql`.
- Exécuter ensuite `sql/data.sql` pour insérer les données initiales.

### 4. Configurer la connexion

Configurer la variable d'environnement `BIBLIO_DB_PASSWORD` avec le mot de passe de votre utilisateur PostgreSQL.

### 5. Ajouter le pilote JDBC

Le pilote PostgreSQL est fourni dans le fichier `postgresql-42.7.7.jar`.

Vérifier qu'il est bien ajouté aux dépendances du projet dans IntelliJ IDEA.

### 6. Lancer l'application

Exécuter la classe :

`sn.isi.biblio.Main`

## Auteur

**Adji Farimata Cissé**

Étudiante en Licence 3 Génie Logiciel.

---

*Projet académique - BiblioJDBCL3*
