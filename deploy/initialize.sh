#!/usr/bin/env bash
set -euo pipefail
docker compose up -d
echo "Waiting Elasticsearch..."; sleep 10
curl -s -X PUT http://localhost:9200/transactions -H 'Content-Type: application/json' -d '{
  "mappings": { "properties": {
    "accountId": {"type": "keyword"},
    "amount": {"type": "double"},
    "currency": {"type": "keyword"},
    "timestamp": {"type": "date"},
    "merchant": {"type": "keyword"},
    "category": {"type": "keyword"}
  }}
}' || true
echo "Infra ready."
