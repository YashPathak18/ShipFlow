# ShipFlow

> Model the network → capture events → understand impact → generate alternatives → optimize → execute → verify → recover.

ShipFlow is a disruption-recovery and orchestration platform for international freight forwarders, 3PLs, and logistics operators. It sits above existing logistics systems to help operators recover shipments after carrier, route, hub, capacity, customs, and vehicle disruptions.

## Product focus

ShipFlow solves one hard problem deeply: recovering international logistics networks from disruption. Every feature must strengthen that core loop:

`Detect → Analyze → Simulate → Optimize → Approve → Execute → Verify → Replan`

The first release is deliberately backend-first and uses a modular monolith. The modules have clear domain ownership and asynchronous contracts so they can be extracted only when scale and ownership justify it.

## Initial architecture

```text
HTTP / WebSocket API
        │
ShipFlow modular monolith
├── identity / tenant / audit
├── shipment / tracking
├── network / carrier
├── disruption / impact
├── recovery / simulation
└── execution / notification
        │
PostgreSQL + PostGIS · Redis · Kafka · MinIO
```

## Technology direction

- Java 21 and Spring Boot
- PostgreSQL with PostGIS, managed with Flyway
- Kafka with transactional outbox delivery
- Redis as cache and idempotency accelerator, never the source of truth
- Docker Compose for local infrastructure
- Testcontainers for integration testing

## Engineering commitments

- Tenant-scoped business data and role-based access control
- Explicit state machines; no arbitrary status mutation
- Immutable business events and idempotent event handling
- No cross-module database ownership violations
- DTOs at API boundaries, never persistence entities
- Human approval before high-impact recovery execution

## 15-day backend delivery

The project is being delivered as daily, independently useful increments. The target demo injects a Frankfurt hub disruption into a 10,000-shipment network, calculates blast radius, recommends recovery plans, accepts operator approval, and executes a dependency-aware workflow with retry and compensation.

See [the architecture overview](docs/architecture.md) and [the development roadmap](docs/roadmap.md).

## Status

Day 1 — repository and architecture baseline in progress.
