# Backend delivery roadmap

This is an implementation sequence, not a promise to build every future ShipFlow module immediately.

| Day | Outcome |
| --- | --- |
| 1 | Repository baseline, architecture, conventions |
| 2 | Spring Boot foundation, health endpoint, error contract |
| 3 | Docker infrastructure, Flyway, PostgreSQL/PostGIS |
| 4 | Tenant context, JWT authentication, RBAC, audit |
| 5 | Shipment creation and validated state transitions |
| 6 | Multi-leg shipment, network graph, carrier capacity |
| 7 | PostGIS alternative-hub proximity queries |
| 8 | Tracking, Kafka, transactional outbox |
| 9 | Redis idempotency and disruption simulator |
| 10 | Impact and blast-radius analysis |
| 11 | Alternative routes and constraint validation |
| 12 | Recovery scoring, ranking, plan versioning |
| 13 | What-if simulation and approval workflow |
| 14 | Execution task graph, adapters, retries, compensation |
| 15 | Integration testing, metrics, demo runbook, deployment polish |

## Commit convention

Each daily increment should be validated before it is committed. Commit messages use Conventional Commit style, for example `feat(shipment): add guarded shipment lifecycle`.
