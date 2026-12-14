# Smart Home REST API

![Java](https://img.shields.io/badge/Java-25-ED8B00?logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4-6DB33F?logo=springboot&logoColor=white)
![OpenAPI](https://img.shields.io/badge/OpenAPI-Swagger%20UI-85EA2D?logo=swagger&logoColor=black)


A home automation system made of **three independent RESTful microservices**: two simulated smart devices (a **smart bulb** and a **TV**) and a **central hub** that discovers them, groups them by room and controls them individually or all at once.

*Assignment 2 of the Distributed Systems course (STD29006), Telecommunications Engineering, IFSC São José.*

## Architecture

```mermaid
flowchart LR
    U[Client<br/>curl / Insomnia / Bruno] -->|REST| C
    subgraph Hub
      C[Central API<br/>:8080<br/>/dispositivos, /ambientes]
    end
    C -->|HTTP client| L[Smart bulb API<br/>:8081<br/>/lampada]
    C -->|HTTP client| T[TV API<br/>:8082<br/>/tv]
```

The hub talks to each device through Java's `HttpClient` (10 s connection timeout) and keeps a per-device-type table of supported operations. Commands sent to a device that cannot perform them are rejected before any request leaves the hub.

## Endpoints

### Device APIs

| Service | Method | Path | Body | Description |
|---|---|---|---|---|
| Smart bulb `:8081` | `GET` | `/lampada` | | Current state |
| | `PATCH` | `/lampada/estado` | `{"ligada": true}` | Turn on or off |
| | `PATCH` | `/lampada/brilho` | `{"brilho": 80}` | Brightness from 0 to 100 |
| TV `:8082` | `GET` | `/tv` | | Current state |
| | `PATCH` | `/tv/estado` | `{"ligada": true}` | Turn on or off |
| | `PATCH` | `/tv/volume` | `{"volume": 20}` | Set volume |
| | `PATCH` | `/tv/canal` | `{"canal": 12}` | Change channel |

### Central hub `:8080`

| Method | Path | Description |
|---|---|---|
| `GET` | `/dispositivos` | List registered devices (each gets an ID) |
| `PATCH` | `/dispositivos/{id}/{operation}` | Forward a command (`estado`, `brilho`, `volume`, `canal`) to one device |
| `GET` | `/ambientes` | List rooms |
| `POST` | `/ambientes` | Create a room: `{"nome": "quarto"}` |
| `DELETE` | `/ambientes/{name}` | Delete a room |
| `POST` / `DELETE` | `/ambientes/{name}/dispositivos/{id}` | Add a device to a room or remove it |
| `PATCH` | `/ambientes/{name}/estado` | Turn **every device in the room** on or off |

Interactive documentation is generated with **springdoc-openapi** at `http://localhost:<port>/swagger-ui.html` for each service.

### Error handling

Request bodies are validated with **Bean Validation** (`@Valid`, `@NotNull`), and domain errors map to meaningful HTTP status codes:

| Situation | Status |
|---|---|
| Room or device not found | `404 Not Found` |
| Room already exists | `409 Conflict` |
| Invalid value (brightness outside 0–100, invalid channel or volume) or operation not supported by the device | `422 Unprocessable Content` |
| Device offline or not responding | `503 Service Unavailable` |

## Running

Requirements: JDK 25 (Gradle wrapper included). Open one terminal per service:

```bash
cd lampada && ./gradlew bootRun   # smart bulb on :8081
cd tv      && ./gradlew bootRun   # TV on :8082
cd central && ./gradlew bootRun   # hub on :8080
```

Example: create a room, add both devices and turn everything on with one call.

```bash
curl -X POST  localhost:8080/ambientes -H 'Content-Type: application/json' -d '{"nome":"quarto"}'
curl -X POST  localhost:8080/ambientes/quarto/dispositivos/1
curl -X POST  localhost:8080/ambientes/quarto/dispositivos/2
curl -X PATCH localhost:8080/ambientes/quarto/estado -H 'Content-Type: application/json' -d '{"ligada":true}'
```

Ready-to-import request collections for **Insomnia** and **Bruno** are in [`colecao-api/`](colecao-api).

To simulate more devices, start another instance on a new port (`./gradlew bootRun --args='--server.port=8083'`) and register its URL in `DispositivoService` of the hub.

## Screenshots

| Devices registered in the hub | Room turned on in one call |
|---|---|
| ![Devices](pictures/central/central1.png) | ![Room on](pictures/central/central11.png) |

| Validation error (brightness out of range) | TV state |
|---|---|
| ![422](pictures/lampada/lampadaexececao.png) | ![TV](pictures/tv/tv1.png) |

---

Bernardo Muniz · Telecommunications Engineering student · IFSC São José, Brazil
