# ShipFlow architecture

## Architectural decision

ShipFlow begins as a **modular monolith**. This preserves delivery speed and transactional consistency while enforcing bounded-context ownership that supports later service extraction.

## Module boundaries

| Module | Owns | Communicates through |
| --- | --- | --- |
| identity | users, credentials, roles | authentication contracts |
| tenant | tenant context and membership | tenant contract |
| shipment | shipments, legs, lifecycle | shipment contract and events |
| network | hubs, warehouses, routes, edges | network contract and events |
| carrier | carrier profiles and capacity | carrier contract and events |
| tracking | immutable tracking events and locations | tracking events |
| disruption | disruption records and lifecycle | disruption events |
| impact | blast-radius calculations | read contracts and impact events |
| recovery | plans, constraints, ranking | recovery events and contracts |
| simulation | isolated hypothetical scenarios | simulation contract |
| execution | tasks, workflow, compensation | execution events and adapters |
| audit | immutable critical-action history | audit contract |

A module reads and writes only data it owns. Cross-module collaboration uses application contracts, explicit interfaces, or domain events—not repository calls or arbitrary SQL joins.

## Data and event reliability

PostgreSQL is the system of record. Redis accelerates reads and coordinates short-lived work. Kafka distributes immutable business facts.

When a state change must emit an event, the domain write and outbox record are committed in one database transaction. A publisher later relays the outbox record to Kafka. Consumers treat delivery as at-least-once and record processed event IDs for idempotency.

## Tenant isolation

Month 1 uses a shared database. Every tenant-owned record carries `tenant_id`; all application queries are tenant-scoped. Tenant identity is resolved from the authenticated request, never trusted from arbitrary user input.

## Recovery lifecycle

```text
Disruption detected
  → impact calculated
  → recovery candidates generated
  → constraints applied and plans ranked
  → operator approval
  → dependency-aware execution
  → verified completion, compensation, or replan
```
