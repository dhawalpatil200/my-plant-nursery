## GardeniaDreams API Flows (Sequence Diagrams)

This document shows how each public API in GardeniaDreams behaves from a high level, using simple sequence diagrams.

---

### Create plant – `POST /api/v1/plants`

```mermaid
sequenceDiagram
  participant User as User
  participant API as GardeniaDreams API
  participant Core as Business Rules
  participant DB as Plant Database

  User->>API: POST /api/v1/plants<br/>with plant details
  API->>Core: Ask to create plant
  Core->>DB: Save new plant
  DB-->>Core: Plant stored
  Core-->>API: Created plant id
  API-->>User: Response with new plant id
```

---

### List plants – `GET /api/v1/plants`

```mermaid
sequenceDiagram
  participant User as User
  participant API as GardeniaDreams API
  participant Core as Business Rules
  participant DB as Plant Database

  User->>API: GET /api/v1/plants
  API->>Core: Ask for all plants
  Core->>DB: Load all plants
  DB-->>Core: List of plants
  Core-->>API: Plants list
  API-->>User: Response with plants list
```

---

### Get plant by id – `GET /api/v1/plants/{id}`

```mermaid
sequenceDiagram
  participant User as User
  participant API as GardeniaDreams API
  participant Core as Business Rules
  participant DB as Plant Database

  User->>API: GET /api/v1/plants/{id}
  API->>Core: Ask for plant {id}
  Core->>DB: Load plant by id
  DB-->>Core: Plant details
  Core-->>API: Plant details
  API-->>User: Response with plant details
```

---

### Update plant – `PATCH /api/v1/plants/{id}`

```mermaid
sequenceDiagram
  participant User as User
  participant API as GardeniaDreams API
  participant Core as Business Rules
  participant DB as Plant Database

  User->>API: PATCH /api/v1/plants/{id}<br/>with updated fields
  API->>Core: Ask to update plant {id}
  Core->>DB: Load existing plant
  DB-->>Core: Existing plant
  Core->>Core: Apply updates
  Core->>DB: Save updated plant
  DB-->>Core: Updated plant stored
  Core-->>API: Updated plant details
  API-->>User: Response with updated plant
```

---

### Delete plant – `DELETE /api/v1/plants/{id}`

```mermaid
sequenceDiagram
  participant User as User
  participant API as GardeniaDreams API
  participant Core as Business Rules
  participant DB as Plant Database

  User->>API: DELETE /api/v1/plants/{id}
  API->>Core: Ask to delete plant {id}
  Core->>DB: Remove plant
  DB-->>Core: Deletion confirmed
  Core-->>API: Deletion result
  API-->>User: Response confirming deletion
```

---

### Water a plant – `POST /api/v1/plants/{id}/water`

```mermaid
sequenceDiagram
  participant User as User
  participant API as GardeniaDreams API
  participant Core as Business Rules
  participant DB as Plant Database

  User->>API: POST /api/v1/plants/{id}/water
  API->>Core: Ask to water plant {id}
  Core->>DB: Load plant information
  DB-->>Core: Plant details
  Core->>Core: Check watering rules
  alt Watering allowed
    Core->>DB: Update last watered time
    DB-->>Core: Updated plant stored
    Core-->>API: Updated plant
    API-->>User: Response with updated plant
  else Watering not allowed
    Core-->>API: Reason why watering is not allowed
    API-->>User: Response explaining why watering is rejected
  end
```

---

### Get plant price – `GET /api/v1/plants/{id}/price`

```mermaid
sequenceDiagram
  participant User as User
  participant API as GardeniaDreams API
  participant Core as Business Rules
  participant DB as Plant Database

  User->>API: GET /api/v1/plants/{id}/price
  API->>Core: Ask for price of plant {id}
  Core->>DB: Load plant information
  DB-->>Core: Plant details
  Core->>Core: Apply pricing rules
  Core-->>API: Calculated price
  API-->>User: Response with price
```

