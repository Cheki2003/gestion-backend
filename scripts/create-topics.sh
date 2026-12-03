#!/bin/sh
set -eu
BS="${KAFKA_BOOTSTRAP:-localhost:9092}"
for topic in gestion.pedidos gestion.estados; do
 kafka-topics --bootstrap-server "$BS" --create --if-not-exists --topic "$topic" --partitions 3 --replication-factor 3 --config retention.ms=604800000 --config cleanup.policy=delete
done
kafka-topics --bootstrap-server "$BS" --describe
