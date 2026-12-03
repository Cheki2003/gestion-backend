#!/bin/sh
set -eu
printf 'Para crear un pedido usa token válido de Keycloak y el API Gateway.\n'
printf 'POST http://localhost:8080/api/pedidos\n'
printf 'Body: {"cliente":"Demo","producto":"Teclado","cantidad":2,"precioUnitario":49.90}\n'
printf 'Después revisa Kafka UI (gestion.pedidos/gestion.estados), consumer groups y lag.\n'
printf 'RabbitMQ: exchanges gestion.direct/gestion.topic y las 3 colas + DLQ.\n'
