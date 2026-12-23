# Contrat Kafka : meeting-events

| Élément      | Valeur                                              |
| ------------ | --------------------------------------------------- |
| Topic        | `meeting-events`                                    |
| Clé          | `meetingId` (texte)                                 |
| Producteur   | Meeting Service                                     |
| Consommateur | Notification Service, groupe `notification-service` |

## Message

```json
{
  "eventId": "b7c1f0de-3c1e-4a53-9a7e-2f6b5e1c9d10",
  "eventType": "MEETING_OPENED",
  "meetingId": 12,
  "meetingTitle": "Daily Scrum",
  "memberIds": [4, 5],
  "occurredAt": "2026-12-20T08:00:00"
}
```

## Types d'événements

| eventType         | Émis quand           | Titre de la notification |
| ----------------- | -------------------- | ------------------------ |
| MEETING_INVITED   | DRAFT vers SCHEDULED | Invitation à une réunion |
| MEETING_OPENED    | ouverture            | Réunion ouverte          |
| MEETING_CLOSED    | clôture              | Réunion clôturée         |
| MEETING_CANCELLED | annulation           | Réunion annulée          |

## Règles

- Une notification est enregistrée pour chaque id de `memberIds`.
- Le couple (`eventId`, `memberId`) est unique : un événement rejoué ne crée pas de doublon.
- Le Notification Service n'appelle aucun autre service.

## Envoyer un message de test (Git Bash, à la racine du dépôt)

```bash
echo '{"eventId":"test-1","eventType":"MEETING_OPENED","meetingId":12,"meetingTitle":"Daily Scrum","memberIds":[4,5],"occurredAt":"2026-12-23T16:00:00"}' | MSYS_NO_PATHCONV=1 docker compose exec -T kafka /opt/kafka/bin/kafka-console-producer.sh --bootstrap-server localhost:9092 --topic meeting-events
```
