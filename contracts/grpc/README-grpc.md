# Contrat gRPC : MemberService

Source de vérité : `member.proto`. Il se modifie uniquement à deux.

- Serveur : Member Service, port 9091 (sans chiffrement, réflexion activée)
- Client : Meeting Service

## Appels

| Méthode         | Requête         | Réponse      | Cas particulier                     |
| --------------- | --------------- | ------------ | ----------------------------------- |
| Authenticate    | email, password | MemberReply  | identifiants faux : `found = false` |
| GetMember       | id              | MemberReply  | id inconnu : `found = false`        |
| GetMembersByIds | ids             | MembersReply | les ids inconnus sont ignorés       |
| ListMembers     | (vide)          | MembersReply | tous les membres                    |

Pour `GetMembersByIds`, le client doit comparer les ids reçus aux ids demandés.

## Exemples (Git Bash, Member Service lancé)

```bash
grpcurl() { docker run --rm fullstorydev/grpcurl -plaintext "$@"; }

grpcurl -d '{"email":"sara@demo.tn","password":"password123"}' host.docker.internal:9091 member.MemberService/Authenticate
grpcurl -d '{"id":4}' host.docker.internal:9091 member.MemberService/GetMember
grpcurl -d '{"ids":[4,5]}' host.docker.internal:9091 member.MemberService/GetMembersByIds
grpcurl host.docker.internal:9091 member.MemberService/ListMembers
```

Réponse type de `GetMember` :

```json
{
  "found": true,
  "id": "4",
  "firstName": "Sara",
  "lastName": "Ben Ali",
  "email": "sara@demo.tn",
  "role": "DEVELOPER"
}
```

grpcurl affiche les `int64` entre guillemets et masque les valeurs par défaut : `found = false` apparaît comme `{}`.
