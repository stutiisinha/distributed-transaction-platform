# Distributed Transaction Platform

Tech: Java 17, Spring Boot 3, Kafka, HBase, Elasticsearch, Python (FastAPI), Docker, Linux-friendly scripts.

## Modules
- `common` — shared DTOs/config.
- `transaction-ingest` — REST → Kafka (transactional producer).
- `ledger-writer` — Kafka consumer → HBase (upsert) + Elasticsearch (index).
- `query-api` — Search/filter/aggregations from Elasticsearch.
- `python-services/anomaly-detector` — FastAPI microservice for simple anomaly detection (z-score).
- `deploy` — Docker Compose for local dev; scripts for Linux.

> Import the Maven root (`pom.xml`) into IntelliJ Community. Each module is a Spring Boot app.
> Java 17 recommended. macOS-friendly, Linux-ready.

## Quick start (local)
```bash
# 1) Start infra (Kafka, Zookeeper, HBase, Elasticsearch, Kibana)
cd deploy && docker compose up -d

# 2) Build everything
cd .. && ./mvnw -q -DskipTests package

# 3) Run services (separate shells)
./transaction-ingest/run-local.sh
./ledger-writer/run-local.sh
./query-api/run-local.sh

# Optional: run Python service
cd python-services/anomaly-detector && python3 -m venv .venv && source .venv/bin/activate
pip install -r requirements.txt && uvicorn app:app --host 0.0.0.0 --port 8085
```

## End-to-end flow
1. `POST /api/v1/transactions` → publishes JSON to Kafka topic `transactions` using a transactional producer.
2. `ledger-writer` consumes with `read_committed`, upserts to HBase (row key = `txnId`) and indexes ES (document id = `txnId`). Idempotent by design.
3. `query-api` exposes search/aggregate endpoints backed by Elasticsearch.


## Testing
- Unit tests with JUnit 5 + Mockito.
- Integration tests with Testcontainers (Kafka & Elasticsearch).

## Notes
- Docker images/version pins are conservative and may need adjustment based on your host CPU/RAM.
- HBase client uses the shaded client; update `hbase-site.xml` to match your cluster if not using Compose.
