## GardeniaDreams Overview

GardeniaDreams is a small backend service for a plant nursery.  
It keeps track of plants, decides when they should be watered, and calculates how much each plant should cost based on simple business rules.

For detailed, per‑API visual flows, see `API_SEQUENCES.md`.

---

## Public APIs (what you can do)

All endpoints start with `/api/v1`.

### Plant management

- **Create plant**
  - **Method**: `POST`
  - **Path**: `/api/v1/plants`
  - **What it does**: Adds a new plant to the nursery with its basic details (name, age, watering interval, whether it bears fruit, etc.).

- **List plants**
  - **Method**: `GET`
  - **Path**: `/api/v1/plants`
  - **What it does**: Returns all plants currently stored by the system.

- **Get plant by id**
  - **Method**: `GET`
  - **Path**: `/api/v1/plants/{id}`
  - **What it does**: Shows the details for a single plant.

- **Update plant**
  - **Method**: `PATCH`
  - **Path**: `/api/v1/plants/{id}`
  - **What it does**: Updates one or more fields of a plant (for example, name or watering interval).

- **Delete plant**
  - **Method**: `DELETE`
  - **Path**: `/api/v1/plants/{id}`
  - **What it does**: Removes a plant from the system.

### Watering and pricing

- **Water a plant**
  - **Method**: `POST`
  - **Path**: `/api/v1/plants/{id}/water`
  - **What it does**: Asks the system to water the plant.  
    The system checks simple rules (for example, “has it been watered too recently?”) and either:
    - Accepts the watering and updates the last‑watered time, or
    - Rejects it with a clear message.

- **Get plant price**
  - **Method**: `GET`
  - **Path**: `/api/v1/plants/{id}/price`
  - **What it does**: Returns the current price for a plant, based on the type of plant and configured pricing rules.

---


