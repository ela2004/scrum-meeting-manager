# Scrum Meeting Manager

Backend de gestion de réunions Scrum : trois microservices Spring Boot (Java 21), REST, gRPC et Kafka. Sans interface : tout se teste avec Swagger ou Postman.

## Lancer le projet

Prérequis : Docker Desktop et Git.

```bash
git clone <url-du-depot>
cd scrum-meeting-manager
docker compose up -d --build   # le premier build peut être long
docker compose ps              # les 7 conteneurs doivent être "Up"
docker compose down            # arrêter (les données des bases sont conservées)
```

## URL

| Service                        | Adresse                                               |
| ------------------------------ | ----------------------------------------------------- |
| Meeting Service (Swagger)      | http://localhost:8181/swagger-ui.html                 |
| Notification Service (Swagger) | http://localhost:8083/swagger-ui.html                 |
| Member Service (gRPC)          | localhost:9091                                        |
| Kafka                          | localhost:9092                                        |
| Bases PostgreSQL               | meeting_db 5433, member_db 5434, notification_db 5435 |

## Comptes de démonstration

Mot de passe commun : `password123`

| id  | Nom            | E-mail          | Rôle         |
| --- | -------------- | --------------- | ------------ |
| 1   | Nour Trabelsi  | sm@demo.tn      | SCRUM_MASTER |
| 2   | Yassine Gharbi | yassine@demo.tn | DEVELOPER    |
| 3   | Ines Jlassi    | ines@demo.tn    | DEVELOPER    |
| 4   | Sara Ben Ali   | sara@demo.tn    | DEVELOPER    |
| 5   | Ahmed Mansour  | ahmed@demo.tn   | DEVELOPER    |

Les requêtes REST du Meeting Service (sauf le login) envoient l'en-tête `X-Member-Id`. Cette authentification simplifiée n'est pas sécurisée : elle est réservée au TP.

## Architecture

```text
Swagger / Postman
   |                              |
   v                              v
Meeting Service --gRPC--> Member Service
   |
   | Kafka (topic meeting-events)
   v
Notification Service --> notification_db
```

Chaque service a sa propre base et n'accède jamais à celle d'un autre.

## Statuts d'une réunion

`DRAFT -> SCHEDULED -> OPEN -> CLOSED`. Les trois premiers peuvent passer à `CANCELLED`. Toute autre transition renvoie 409. Les contributions ne sont acceptées que sur une réunion `OPEN`, de la part d'un membre invité.

## Tests unitaires

Les bases et Kafka doivent tourner pour les tests qui démarrent l'application.

```bash
docker compose up -d meeting-db member-db notification-db kafka
(cd backend/member-service && ./mvnw test)
(cd backend/notification-service && ./mvnw test)
(cd backend/meeting-service && ./mvnw test)
```

## Contrats

- gRPC : `contracts/grpc/`
- Kafka : `contracts/kafka/`
- REST : `contracts/rest/`

## Scénarios de bout en bout

| #   | Scénario                                              | Résultat (OK / KO) |
| --- | ----------------------------------------------------- | ------------------ |
| S1  | Login correct puis mauvais mot de passe               |                    |
| S2  | Créer, inviter et publier une réunion                 |                    |
| S3  | Ouvrir la réunion                                     |                    |
| S4  | Contribution avec blocage puis correction             |                    |
| S5  | Clôturer puis tenter de contribuer (409)              |                    |
| S6  | Annuler une réunion, accès d'un non-invité (403)      |                    |
| S7  | Marquer une notification comme lue                    |                    |
| S8  | Changer un statut avec le Notification Service arrêté |                    |
