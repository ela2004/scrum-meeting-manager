// Meeting (réponse)
{
  "id": 12, "title": "Daily Scrum - Équipe A", "type": "DAILY_SCRUM",
  "status": "OPEN", "date": "2026-12-20", "startTime": "09:30", "endTime": "09:45",
  "description": "Point quotidien", "deadline": "2026-12-20T09:00:00", "createdBy": 1,
  "participants": [
    { "memberId": 4, "name": "Sara", "hasResponded": false },
    { "memberId": 5, "name": "Ahmed", "hasResponded": true }
  ]
}

// MeetingInput (création / modification)
{ "title": "...", "type": "DAILY_SCRUM", "date": "2026-12-20", "startTime": "09:30",
  "endTime": "09:45", "description": "...", "deadline": "2026-12-20T09:00:00",
  "participantIds": [4, 5] }

// ContributionInput (envoi / modification)
{ "answers": { "done": "Écran de liste", "planned": "Formulaire" },
  "hasBlocker": true, "blockerDescription": "Accès à la base de test refusé" }

// Contribution (réponse)
{ "id": 30, "meetingId": 12, "memberId": 5, "memberName": "Ahmed",
  "answers": { "done": "...", "planned": "..." }, "hasBlocker": true,
  "blockerDescription": "...", "submittedAt": "2026-12-19T18:02:00", "updatedAt": null }

// Blocker
{ "id": 7, "meetingId": 12, "meetingTitle": "Daily Scrum - Équipe A",
  "memberId": 5, "memberName": "Ahmed", "description": "...", "reportedAt": "2026-12-19T18:02:00" }

// Member
{ "id": 4, "firstName": "Sara", "lastName": "Ben Ali", "email": "sara@demo.tn", "role": "DEVELOPER" }

// AppNotification
{ "id": 90, "memberId": 4, "type": "MEETING_OPENED", "title": "Réunion ouverte",
  "message": "« Daily Scrum - Équipe A » est ouverte, envoyez votre contribution.",
  "meetingId": 12, "read": false, "createdAt": "2026-12-20T08:00:00" }