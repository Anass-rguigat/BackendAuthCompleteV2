# Projet Spring Boot avec Authentification Spring Security

Ce projet est une application backend Java Spring Boot qui implémente un système d’authentification utilisateur avec gestion des rôles, encodage des mots de passe, et sécurisation des endpoints via Spring Security.

---

## Fonctionnalités principales

- Inscription d’utilisateurs (`/api/register`) avec mot de passe encodé (BCrypt).  
- Authentification avec formulaire login Spring Security (`/api/login`).  
- Gestion des rôles utilisateur simples (stockés en base).  
- Protection des endpoints REST :  
  - `/api/register`, `/api/login`, `/error` accessibles à tous.  
  - Toutes les autres requêtes nécessitent une authentification.  
- Logout sécurisé via `/logout`.  
- Exemple d’endpoint protégé `/api/hi` accessible uniquement après authentification.

---

## Technologies utilisées

- Java 17+  
- Spring Boot 3.x  
- Spring Security  
- Spring Data JPA  
- Hibernate / JPA  
- Base de données relationnelle (ex: MySQL, H2, PostgreSQL…)  
- BCryptPasswordEncoder pour l’encodage des mots de passe

---

## Structure du projet

- `entities/User.java` : Entité utilisateur implémentant `UserDetails`.  
- `repositories/UserRepository.java` : Repository JPA pour accéder aux utilisateurs.  
- `services/UserServiceSec.java` : Service implémentant `UserDetailsService` pour Spring Security.  
- `config/AuthConfig.java` : Configuration Spring Security avec filter chain, password encoder et authentication provider.  
- `controllers/UserController.java` : API REST pour inscription, login (simple page), récupération utilisateurs.

---

## Prérequis

- Java 17 ou supérieur  
- Maven ou Gradle  
- Base de données configurée (MySQL, H2, PostgreSQL…)  
- Configuration `application.properties` ou `application.yml` pour la connexion à la BDD

---

## Comment lancer le projet

1. Cloner le dépôt  
2. Configurer la base de données dans `application.properties`  
3. Construire le projet avec Maven ou Gradle  
4. Lancer l’application Spring Boot  
5. Utiliser Postman ou curl pour tester les endpoints :  
   - `POST /api/register` avec JSON `{ "username": "user1", "password": "pass", "role": "USER" }`  
   - `GET /api/login` (renvoie une simple chaîne, à adapter pour un vrai formulaire)  
   - `POST /login` (Spring Security form login)  
   - `GET /api/hi` accessible uniquement après login

---

## Exemple JSON inscription

```json
POST /api/register
Content-Type: application/json

{
  "username": "anass",
  "password": "123456",
  "role": "USER"
}
