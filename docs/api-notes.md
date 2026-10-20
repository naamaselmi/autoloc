# API REST AutoLoc — Atelier 5

## A. Endpoints

Le préfixe `/api` est le context path configuré dans `application.properties`. Les contrôleurs utilisent uniquement les interfaces de service. Les opérations de création renvoient `201`, les suppressions `204`, et le gestionnaire global traduit les erreurs métier en `400` ou `404`.

| Contrôleur | Verbe et route | Service appelé | Succès | Erreurs |
|---|---|---|---:|---|
| AgenceRestController | GET `/api/agences` | `IAgenceService.findAll()` | 200 | — |
| AgenceRestController | GET `/api/agences/{id}` | `IAgenceService.findById(id)` | 200 | 404 |
| AgenceRestController | POST `/api/agences` | `IAgenceService.create(agence)` | 201 | 400 |
| AgenceRestController | PUT `/api/agences/{id}` | `IAgenceService.update(id, agence)` | 200 | 400, 404 |
| AgenceRestController | DELETE `/api/agences/{id}` | `IAgenceService.deleteById(id)` | 204 | 404 |
| VehiculeRestController | GET `/api/vehicules` | `IVehiculeService.findAll()` | 200 | — |
| VehiculeRestController | GET `/api/vehicules/{id}` | `IVehiculeService.findById(id)` | 200 | 404 |
| VehiculeRestController | POST `/api/vehicules` | `IVehiculeService.create(vehicule)` | 201 | 400 |
| VehiculeRestController | PUT `/api/vehicules/{id}` | `IVehiculeService.update(id, vehicule)` | 200 | 400, 404 |
| VehiculeRestController | DELETE `/api/vehicules/{id}` | `IVehiculeService.deleteById(id)` | 204 | 404 |
| ClientRestController | GET `/api/clients` | `IClientService.findAll()` | 200 | — |
| ClientRestController | GET `/api/clients/{id}` | `IClientService.findById(id)` | 200 | 404 |
| ClientRestController | POST `/api/clients` | `IClientService.create(client)` | 201 | 400 |
| ClientRestController | PUT `/api/clients/{id}` | `IClientService.update(id, client)` | 200 | 400, 404 |
| ClientRestController | DELETE `/api/clients/{id}` | `IClientService.deleteById(id)` | 204 | 404 |
| EmployeRestController | GET `/api/employes` | `IEmployeService.findAll()` | 200 | — |
| EmployeRestController | GET `/api/employes/{id}` | `IEmployeService.findById(id)` | 200 | 404 |
| EmployeRestController | POST `/api/employes` | `IEmployeService.create(employe)` | 201 | 400 |
| EmployeRestController | PUT `/api/employes/{id}` | `IEmployeService.update(id, employe)` | 200 | 400, 404 |
| EmployeRestController | DELETE `/api/employes/{id}` | `IEmployeService.deleteById(id)` | 204 | 404 |
| EquipementRestController | GET `/api/equipements` | `IEquipementService.findAll()` | 200 | — |
| EquipementRestController | GET `/api/equipements/{id}` | `IEquipementService.findById(id)` | 200 | 404 |
| EquipementRestController | POST `/api/equipements` | `IEquipementService.create(equipement)` | 201 | 400 |
| EquipementRestController | PUT `/api/equipements/{id}` | `IEquipementService.update(id, equipement)` | 200 | 400, 404 |
| EquipementRestController | DELETE `/api/equipements/{id}` | `IEquipementService.deleteById(id)` | 204 | 404 |
| ReservationRestController | GET `/api/reservations` | `IReservationService.findAll()` | 200 | — |
| ReservationRestController | GET `/api/reservations/{id}` | `IReservationService.findById(id)` | 200 | 404 |
| ReservationRestController | POST `/api/reservations` | `IReservationService.create(reservation)` | 201 | 400 |
| ReservationRestController | PUT `/api/reservations/{id}` | `IReservationService.update(id, reservation)` | 200 | 400, 404 |
| ReservationRestController | DELETE `/api/reservations/{id}` | `IReservationService.deleteById(id)` | 204 | 404 |
| ContratRestController | GET `/api/contrats` | `IContratService.findAll()` | 200 | — |
| ContratRestController | GET `/api/contrats/{id}` | `IContratService.findById(id)` | 200 | 404 |
| ContratRestController | POST `/api/contrats` | `IContratService.create(contrat)` | 201 | 400 |
| ContratRestController | PUT `/api/contrats/{id}` | `IContratService.update(id, contrat)` | 200 | 400, 404 |
| ContratRestController | DELETE `/api/contrats/{id}` | `IContratService.deleteById(id)` | 204 | 404 |
| MaintenanceRestController | GET `/api/maintenances` | `IMaintenanceService.findAll()` | 200 | — |
| MaintenanceRestController | GET `/api/maintenances/{id}` | `IMaintenanceService.findById(id)` | 200 | 404 |
| MaintenanceRestController | POST `/api/maintenances` | `IMaintenanceService.create(maintenance)` | 201 | 400 |
| MaintenanceRestController | PUT `/api/maintenances/{id}` | `IMaintenanceService.update(id, maintenance)` | 200 | 400, 404 |
| MaintenanceRestController | DELETE `/api/maintenances/{id}` | `IMaintenanceService.deleteById(id)` | 204 | 404 |
| PaiementRestController | GET `/api/paiements` | `IPaiementService.findAll()` | 200 | — |
| PaiementRestController | GET `/api/paiements/{id}` | `IPaiementService.findById(id)` | 200 | 404 |
| PaiementRestController | POST `/api/paiements` | Non exposé : les paiements sont créés avec leur contrat | — | 405 |

## B. Annotations Jackson

| Association | Annotation | Justification |
|---|---|---|
| `Contrat.paiements` / `Paiement.contrat` | `@JsonManagedReference("contrat-paiements")` / `@JsonBackReference("contrat-paiements")` | Le contrat contient ses paiements ; la référence inverse est omise du JSON pour empêcher la boucle et permettre la création en cascade. |
| Collections inverses (`Agence.vehicules`, `Agence.employes`, `Client.reservations`, `Equipement.vehicules`, `Vehicule.maintenances`, `Reservation.contrat`) | `@JsonIgnore` | Évite les cycles sans ignorer les références propriétaires utilisées pour les corps JSON imbriqués. |

`@JsonBackReference` fait partie d'une paire : Jackson sérialise la collection gérée et ne sérialise pas la référence retour de l'enfant ; il peut aussi rétablir ce lien lors de la désérialisation. `@JsonIgnore` ignore directement une propriété dans les deux sens. On l'utilise ici sur les côtés inverses qui ne doivent pas être renvoyés, et non sur les références propriétaires comme `Vehicule.agence` ou `Reservation.client`.

## C. Postman et Swagger

Postman envoie les requêtes HTTP et vérifie les statuts et les réponses. La collection `postman/AutoLoc-Atelier-5.postman_collection.json` contient des scénarios CRUD, des cas `400` et `404`, le cas `405` de paiement en lecture seule et le scénario de cascade Contrat/Paiement. Elle utilise `http://localhost:8081` et doit être exécutée dans l'ordre sur la base de démonstration.

SpringDoc génère le contrat OpenAPI depuis les contrôleurs et leurs annotations `@Tag`, `@Operation` et `@ApiResponse`. Swagger UI permet de consulter ce contrat et d'essayer les routes : `/api/swagger-ui.html`. Le document JSON est disponible à `/api/v3/api-docs`.

## D. Anomalies SonarQube for IDE

Les anomalies ci-dessous sont celles relevées et consignées dans les notes du dépôt lors du travail sur ces couches :

| Anomalie | Explication | Correction |
|---|---|---|
| `java:S1128` — import inutilisé | Un import non utilisé complique la lecture et peut masquer les dépendances réelles. | Supprimer les imports inutilisés. |
| `@Repository` superflu sur une interface Spring Data | Spring Data détecte automatiquement les interfaces de repository. | Retirer l'annotation inutile. |
| `@Data` sur une entité JPA | `toString`, `equals` ou `hashCode` peuvent parcourir des associations bidirectionnelles et provoquer une récursion. | Utiliser `@Getter` et `@Setter` ciblés. |

## E. Questions de compréhension

1. `DispatcherServlet` reçoit les requêtes HTTP. Spring MVC associe le chemin et le verbe aux méthodes annotées du contrôleur, puis le contrôleur appelle le service.
2. Le contrôleur dépend de `IContratService` pour rester découplé de l'implémentation et du repository. La logique métier et l'accès aux données restent dans leurs couches respectives.
3. `201 Created` signale la création d'une ressource. `204 No Content` confirme une suppression sans corps de réponse. Une ressource absente est une erreur métier attendue (`ResourceNotFoundException`), traduite en `404`, et non une erreur serveur `500`.
4. Un paiement appartient à un contrat et la cascade crée ou supprime les paiements avec celui-ci. Le service Paiement ne fournit que la consultation ; un POST direct n'a donc pas de route et renvoie `405`.
5. L'exposition directe des entités JPA lie le contrat de l'API au modèle interne et peut révéler des champs, déclencher des cycles JSON ou exposer des proxys LAZY. La paire managed/back gère la composition Contrat/Paiement ; `@JsonIgnore` retire seulement le côté inverse d'autres associations sans casser les références propriétaires reçues dans les requêtes.
