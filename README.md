# Bibliothèque API

API REST de gestion de livres et d'avis, réalisée avec Spring Boot dans le cadre d'un projet d'évaluation.

## Technologies

- Java 21, Spring Boot 4.1.2 et Maven
- Spring Data JPA / Hibernate, base H2
- DTO, MapStruct, Lombok
- Bean Validation et gestion globale des exceptions
- Springdoc OpenAPI / Swagger UI

## Lancer l'application

Depuis la racine du projet :

```bash
./mvnw spring-boot:run
```

Sous Windows : `mvnw.cmd spring-boot:run`.

L'API est disponible à l'adresse `http://localhost:8080`.

- Swagger UI : http://localhost:8080/swagger-ui.html
- Contrat OpenAPI : http://localhost:8080/v3/api-docs
- Console H2 (si activée) : http://localhost:8080/h2-console

La base H2 et son mode de stockage dépendent des propriétés présentes dans `src/main/resources/application.properties`.

## Endpoints

| Méthode | Route | Fonction |
| --- | --- | --- |
| GET | `/livres` | Liste des livres |
| GET | `/livres/{id}` | Détail d'un livre |
| POST | `/livres` | Créer un livre |
| PUT | `/livres/{id}` | Modifier un livre |
| DELETE | `/livres/{id}` | Supprimer un livre et ses avis associés |
| POST | `/livres/{livreId}/avis` | Créer un avis lié à un livre |
| PUT | `/avis/{id}/livre` | Changer le livre associé à un avis |
| DELETE | `/avis/{id}/livre` | Détacher un avis sans le supprimer |

## Exemples de requêtes

Créer un livre :

```http
POST /livres
Content-Type: application/json
```

```json
{
  "title": "Dune",
  "author": "Frank Herbert",
  "price": 15.99
}
```

Créer un avis pour le livre d'identifiant `1` :

```http
POST /livres/1/avis
Content-Type: application/json
```

```json
{
  "commentaire": "Excellent livre",
  "note": 5
}
```

## Modèle de données

Un livre peut posséder plusieurs avis (`Livre` 1 → 0..N `Avis`). Un avis est associé à zéro ou un livre, car il peut être détaché. La suppression d'un livre entraîne la suppression de ses avis encore associés grâce à `CascadeType.REMOVE`.

Voir le fichier `schema_bibliotheque.dbml` pour importer le diagramme dans dbdiagram.io.

## Vérification

```bash
./mvnw clean verify
```

Les routes peuvent également être vérifiées dans Swagger UI ou Postman. Les réponses d'erreur sont centralisées et comportent une clé `msg`.



## Modélisation de la base de données

Notre API Bibliothèque repose sur deux entités : `Livre` et `Avis`.

Un livre peut posséder plusieurs avis, tandis qu'un avis peut être associé à un seul livre ou être détaché.

### 1. MCD : Modèle Conceptuel de Données

```mermaid
erDiagram
    LIVRE |o--o{ AVIS : "possede"

    LIVRE {
        Long id
        String title
        String author
        double price
    }

    AVIS {
        Long id
        String commentaire
        Integer note
    }
```

### 2. MLD : Modèle Logique de Données

```mermaid
erDiagram
    LIVRE |o--o{ AVIS : "est_reference_par"

    LIVRE {
        BIGINT id PK
        VARCHAR title
        VARCHAR author
        DOUBLE price
    }

    AVIS {
        BIGINT id PK
        VARCHAR commentaire
        INTEGER note
        BIGINT livre_id FK "nullable"
    }
```

### Explication de la relation

- **Cardinalité Livre → Avis :** 0,N
- **Cardinalité Avis → Livre :** 0,1
- **Clé primaire de Livre :** `id`
- **Clé primaire de Avis :** `id`
- **Clé étrangère :** `avis.livre_id`

La relation est de type **OneToMany / ManyToOne**.

Aucune table de jointure n'est nécessaire : la clé étrangère `livre_id` est directement stockée dans la table `avis`.

Cette clé peut être `NULL` afin de permettre le détachement d'un avis sans le supprimer.

La suppression d'un livre entraîne la suppression de ses avis encore associés grâce à `CascadeType.REMOVE`.
