#!/bin/sh
set -eu
for u in http://localhost:8081/realms/gestion/.well-known/openid-configuration http://localhost:8090 http://localhost:15672; do echo "== $u"; curl -fsS -o /dev/null -w '%{http_code}\n' "$u" || true; done
echo 'Revisa Kafka UI: http://localhost:8090 y RabbitMQ: http://localhost:15672'
