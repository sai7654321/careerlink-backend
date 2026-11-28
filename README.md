# CareerLink Backend

Distributed microservices backend for the **CareerLink Platform** (Spring Cloud / Spring Boot).

## Microservices

| Service | Port | Description |
|---------|------|-------------|
| `AUTH-SERVICE` | 8081 | Authentication & JWT security, user registration/login |
| `PROFILE-SERVICE` | 8082 | Candidate/employer profile management |
| `JOB-SERVICE` | 8083 | Job posting & search |
| `APPLICATION-SERVICE` | 8084 | Job applications (calls Job & Profile services via REST clients) |

## Structure

```
.
├── AUTH-SERVICE/
├── PROFILE-SERVICE/
├── JOB-SERVICE/
├── APPLICATION-SERVICE/
├── CareerLink_Postman_Collection.json
└── run-all.bat
```

## Running

Each service is a standard Spring Boot (Maven) project. You can start them individually:

```bash
cd AUTH-SERVICE
mvnw spring-boot:run
```

Or launch **all 4 services + the frontend** with the provided script:

```bash
run-all.bat
```

The Postman collection (`CareerLink_Postman_Collection.json`) contains ready-made requests for testing the APIs.
