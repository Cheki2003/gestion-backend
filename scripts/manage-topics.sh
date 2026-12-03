#!/bin/sh
set -eu
BS="${KAFKA_BOOTSTRAP:-localhost:9092}"
case "${1:-list}" in
 list) kafka-topics --bootstrap-server "$BS" --list ;;
 describe) kafka-topics --bootstrap-server "$BS" --describe --topic "$2" ;;
 retention) kafka-configs --bootstrap-server "$BS" --entity-type topics --entity-name "$2" --alter --add-config "retention.ms=$3" ;;
 delete) kafka-topics --bootstrap-server "$BS" --delete --topic "$2" ;;
 groups) kafka-consumer-groups --bootstrap-server "$BS" --list ;;
 lag) kafka-consumer-groups --bootstrap-server "$BS" --describe --group "$2" ;;
 *) echo "Uso: list | describe TOPIC | retention TOPIC MS | delete TOPIC | groups | lag GROUP"; exit 2;;
esac
