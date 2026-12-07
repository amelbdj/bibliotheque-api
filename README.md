
# 📚 Bibliothèque API

API REST de gestion de livres, d'avis et de fiches descriptives, réalisée avec Spring Boot dans le cadre d'un projet d'évaluation.

L'application permet de gérer les livres, leurs avis et leurs fiches associées, avec une architecture en couches et une optimisation des requêtes SQL.

## 🛠️ Technologies

- Java 21, Spring Boot 4.1.2 et Maven
- Spring Data JPA / Hibernate
- Base de données H2 persistante
- DTO et records Java
- MapStruct et Lombok
- Bean Validation
- Gestion globale des exceptions
- Springdoc OpenAPI / Swagger UI

## 🚀 Lancer l'application

Depuis la racine du projet :

```bash
./mvnw spring-boot:run
```

Sous Windows :

```bash
mvnw.cmd spring-boot:run
```

L'API est accessible à l'adresse :

`http://localhost:8080`

### Documentation et base de données

- Swagger UI : http://localhost:8080/swagger-ui.html
- Contrat OpenAPI : http://localhost:8080/v3/api-docs
- Console H2 : http://localhost:8080/h2-console

### Configuration H2

La configuration utilisée pour les tests locaux est :

```properties
spring.datasource.url=jdbc:h2:file:./data/bibliotheque
spring.datasource.driver-class-name=org.h2.Driver
spring.datasource.username=livre
spring.datasource.password=livre
spring.jpa.hibernate.ddl-auto=update

spring.h2.console.enabled=true
spring.h2.console.path=/h2-console
```

Cette configuration permet de conserver les données après le redémarrage de l'application.

## 🏗️ Architecture

L'API suit une architecture en couches :

```mermaid
flowchart TD
    A["Client HTTP / Postman"]
    B["Controller"]
    C["Service"]
    D["Repository"]
    E[("Base H2")]
    F["DTO / Mapper"]
    G["Entités JPA"]

    A --> B
    B --> C
    C --> D
    D --> E
    C <--> F
    D <--> G
```

- **Controller** : reçoit les requêtes HTTP.
- **Service** : contient la logique métier.
- **Repository** : gère l'accès aux données avec Spring Data JPA.
- **DTO** : contrôle les données échangées avec le client.
- **MapStruct** : génère les conversions entre DTO et entités.
- **Entités JPA** : représentent les données persistées.

## 🌐 Endpoints REST

| Méthode | Route | Fonction |
| --- | --- | --- |
| GET | `/livres` | Récupérer tous les livres |
| GET | `/livres/{id}` | Récupérer un livre |
| POST | `/livres` | Créer un livre |
| PUT | `/livres/{id}` | Modifier un livre |
| DELETE | `/livres/{id}` | Supprimer un livre et ses avis associés |
| POST | `/livres/{livreId}/avis` | Créer un avis lié à un livre |
| PUT | `/avis/{id}/livre` | Modifier le livre associé à un avis |
| DELETE | `/avis/{id}/livre` | Détacher un avis sans le supprimer |
| POST | `/livres/{id}/fiche` | Créer ou modifier la fiche d'un livre |
| GET | `/livres/avec-fiches` | Récupérer les livres avec leurs fiches |

Le contrat OpenAPI est généré automatiquement par Springdoc.

## 📬 Exemples de requêtes

### Créer un livre

**POST** `/livres`

```json
{
  "title": "Dune",
  "author": "Frank Herbert",
  "price": 15.99
}
```

### Créer un avis

**POST** `/livres/1/avis`

```json
{
  "commentaire": "Excellent livre",
  "note": 5
}
```

### Modifier la liaison d'un avis

**PUT** `/avis/1/livre`

```json
{
  "livreId": 2
}
```

### Détacher un avis

**DELETE** `/avis/1/livre`

Cette opération conserve l'avis en base et met sa clé étrangère `livre_id` à `NULL`.

### Créer ou modifier une fiche

**POST** `/livres/1/fiche`

```json
{
  "resume": "Un roman de science-fiction passionnant",
  "langue": "Francais"
}
```

La création du livre et celle de sa fiche sont deux opérations distinctes.

## 🗃️ Modélisation de la base de données

Notre API repose sur trois entités :

- **Livre** : entité principale.
- **Avis** : commentaires et notes associés aux livres.
- **FicheLivre** : informations descriptives complémentaires.

Nous utilisons deux types de relations :

- `OneToMany / ManyToOne` entre Livre et Avis.
- `OneToOne` entre Livre et FicheLivre.

### 1. MCD : Modèle Conceptuel de Données

```mermaid
erDiagram
    LIVRE |o--o{ AVIS : "possede"
    LIVRE |o--o| FICHE_LIVRE : "possede"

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

    FICHE_LIVRE {
        Long id
        String resume
        String langue
    }
```

#### Cardinalités

- Un livre possède **0 à N avis**.
- Un avis est associé à **0 ou 1 livre**.
- Un livre possède **0 ou 1 fiche**.
- Une fiche appartient à **0 ou 1 livre**.

Ces associations sont facultatives : un avis peut être détaché et un livre peut ne pas avoir de fiche.

### 2. MLD : Modèle Logique de Données

```mermaid
erDiagram
    LIVRE |o--o{ AVIS : "livre_id"
    LIVRE |o--o| FICHE_LIVRE : "fiche_id"

    LIVRE {
        BIGINT id PK
        VARCHAR title
        VARCHAR author
        DOUBLE price
        BIGINT fiche_id FK,UK "nullable"
    }

    AVIS {
        BIGINT id PK
        VARCHAR commentaire
        INTEGER note
        BIGINT livre_id FK "nullable"
    }

    FICHE_LIVRE {
        BIGINT id PK
        VARCHAR resume
        VARCHAR langue
    }
```

#### Clés et relations

**Table LIVRE**
- `id` : clé primaire.
- `fiche_id` : clé étrangère vers `FICHE_LIVRE.id`.
- `fiche_id` est unique pour respecter la relation OneToOne.

**Table AVIS**
- `id` : clé primaire.
- `livre_id` : clé étrangère vers `LIVRE.id`.
- `livre_id` accepte `NULL` pour permettre le détachement.

**Table FICHE_LIVRE**
- `id` : clé primaire.

Aucune table de jointure n'est nécessaire dans ce modèle.

## 🔗 Gestion des relations JPA

### Livre et Avis : OneToMany / ManyToOne

Dans l'entité Livre :

```java
@OneToMany(
    mappedBy = "livre",
    cascade = CascadeType.REMOVE
)
private List<Avis> avis;
```

Dans l'entité Avis :

```java
@ManyToOne(fetch = FetchType.LAZY)
@JoinColumn(name = "livre_id", nullable = true)
private Livre livre;
```

`CascadeType.REMOVE` permet de supprimer les avis associés lorsqu'un livre est supprimé.

La relation peut également être détachée sans supprimer l'avis.

### Livre et FicheLivre : OneToOne

Dans l'entité Livre :

```java
@OneToOne(
    fetch = FetchType.LAZY,
    cascade = CascadeType.ALL
)
@JoinColumn(name = "fiche_id", unique = true)
private FicheLivre fiche;
```

- `OneToOne` : un livre possède au maximum une fiche.
- `LAZY` : la fiche est chargée lorsqu'elle est nécessaire.
- `CascadeType.ALL` : les opérations de persistance sont propagées à la fiche.
- `JoinColumn` : définit la clé étrangère `fiche_id` dans la table Livre.

La fiche est gérée depuis `LivreController` et `LivreService`, sans Repository dédié.

## ⚡ Optimisation des performances : N+1

### Problème rencontré

Lors de l'ajout de l'entité FicheLivre, nous avons constaté un problème N+1 sur l'endpoint :

**GET** `/livres/avec-fiches`

La méthode initiale utilisait :

```java
livreRepository.findAll();
```

Hibernate récupérait les livres, puis exécutait des requêtes supplémentaires pour charger les fiches utilisées dans la réponse.

Avec quatre livres associés à quatre fiches, nous avons observé :

- 1 SELECT pour récupérer les livres.
- 4 SELECT supplémentaires pour les fiches.
- **5 requêtes SQL au total.**

### Solution : LEFT JOIN FETCH

Nous avons ajouté cette méthode dans `LivreRepository` :

```java
@Query("""
    SELECT l FROM Livre l
    LEFT JOIN FETCH l.fiche
""")
List<Livre> findAllWithFiches();
```

Le Service utilise désormais :

```java
livreRepository.findAllWithFiches();
```

Cette requête permet de charger les livres et leurs fiches simultanément.

Le `LEFT JOIN` conserve également les livres ne possédant pas de fiche.

### Résultat de l'optimisation

| Avant | Après |
| --- | --- |
| `findAll()` | `findAllWithFiches()` |
| 5 requêtes SQL | 1 requête SQL |
| Chargements supplémentaires | Chargement par jointure |
| Risque N+1 | N+1 éliminé sur cette relation |

L'optimisation a été vérifiée grâce aux logs SQL Hibernate.

**La réponse JSON de l'API reste identique : seule la manière de récupérer les données change.**

## ✅ Validation et gestion des erreurs

Les DTO utilisent Bean Validation avec des annotations telles que :

- `@NotBlank`
- `@NotNull`
- `@Min`
- `@Max`

Les Controllers déclenchent la validation grâce à `@Valid`.

Les exceptions sont centralisées avec `@RestControllerAdvice` et `@ExceptionHandler`.

Les réponses d'erreur contiennent une clé `msg`.

### Tests réalisés

- Création, consultation et modification des livres.
- Création et modification de la liaison des avis.
- Détachement d'un avis sans suppression.
- Suppression en cascade des avis.
- Validation des données invalides : HTTP 400.
- Ressource inexistante : HTTP 404.
- Vérification du contrat OpenAPI avec Swagger.
- Analyse des requêtes Hibernate et correction du N+1.

Un GET a notamment été mesuré à **4 ms** lors des tests locaux, sous le seuil d'une seconde demandé.

## 🧪 Vérifier le projet

Exécuter depuis la racine :

```bash
./mvnw clean verify
```

L'API peut ensuite être testée avec Postman ou Swagger UI.

Les logs Hibernate permettent de contrôler les requêtes SQL et de détecter d'éventuels problèmes N+1.

## 🎓 Conclusion

Ce projet met en pratique les principes de développement d'une API REST avec Spring Boot :

- Architecture en couches.
- Persistance JPA et relations entre entités.
- Utilisation de DTO et de MapStruct.
- Validation des données et gestion des exceptions.
- Gestion du cycle de vie des entités avec les cascades.
- Optimisation des accès à la base de données grâce à LEFT JOIN FETCH.
- Documentation du contrat REST avec OpenAPI et Swagger UI.

L'application permet ainsi de gérer les livres, leurs avis et leurs fiches descriptives tout en limitant les chargements SQL inutiles.
