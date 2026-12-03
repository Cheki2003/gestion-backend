# Gestión Cloud Native — Sistema de pedidos

Proyecto académico de referencia para DSY1107 (Evaluaciones Parciales 5 y 6). Backend Java 17 + Spring Boot en microservicios, frontend Angular, Kafka, RabbitMQ, PostgreSQL, Keycloak (OIDC) y API Gateway.

## Arquitectura
- `pedido-service` (8082): API de pedidos, PostgreSQL, publica `gestion.pedidos` y `gestion.estados`; consume eventos de inventario y notifica por RabbitMQ.
- `inventario-service` (8083): consumidor de pedidos y productor de cambios de stock/estado.
- `kafka-admin-service` (8084): AdminClient para tópicos, configuración y consumer groups.
- `rabbit-admin-service` (8085): RabbitAdmin para exchanges, colas y bindings.
- `api-gateway` (8080): valida JWT firmado por Keycloak y enruta los endpoints.
- `frontend` (4200): Angular, login OIDC Authorization Code + PKCE y llamadas protegidas al gateway.

## Requisitos locales
Docker Desktop con Compose v2; Java 17 y Maven 3.9; Node 20 y npm. La infraestructura puede levantarse con Docker. No se incluyen secretos reales.

## Inicio rápido
1. `cp .env.example .env` y cambia las contraseñas de desarrollo.
2. `docker compose -f infra/docker-compose.yml up -d zk1 zk2 zk3 kafka1 kafka2 kafka3 kafka-ui rabbit1 rabbit2 postgres keycloak`
3. Importa `infra/keycloak/gestion-realm.json` en Keycloak (`http://localhost:8081`, admin/admin-dev).
4. Construye e inicia los microservicios: `docker compose -f infra/docker-compose.yml up -d --build pedido-service inventario-service kafka-admin-service rabbit-admin-service api-gateway` (cada imagen compila con Maven dentro de Docker).
5. Frontend: `cd frontend && npm install && npm start`.
6. Abre `http://localhost:4200`; consola Kafka UI: `http://localhost:8090`; RabbitMQ: `http://localhost:15672`.

## Endpoints principales
- `POST /api/pedidos` (gateway): crear pedido.
- `GET /api/pedidos` y `GET /api/pedidos/{id}`.
- `GET /admin/kafka/topics`, `POST /admin/kafka/topics`, `GET /admin/kafka/topics/{name}`, `PUT /admin/kafka/topics/{name}`, `DELETE /admin/kafka/topics/{name}`, `GET /admin/kafka/groups`.
- `GET /admin/rabbit/topology`, `POST /admin/rabbit/queues`, `DELETE /admin/rabbit/queues/{name}`, `POST /admin/rabbit/exchanges`, `DELETE /admin/rabbit/exchanges/{name}`, `POST /admin/rabbit/bindings`.

## Tópicos Kafka
`gestion.pedidos` y `gestion.estados`: 3 particiones, factor de replicación 3, `retention.ms=604800000`, `cleanup.policy=delete`. Se crean automáticamente por script y también pueden administrarse por API.

## RabbitMQ
Exchanges: `gestion.direct` (direct) y `gestion.topic` (topic). Colas: `pedidos.notificacion`, `pedidos.auditoria`, `pedidos.analitica`; cada una tiene DLQ dedicada. Mensajes fallidos se rechazan sin requeue, pasan a DLQ y se registran en logs. Para pruebas de reintento se usa backoff del listener y DLQ final.

## Seguridad
Keycloak implementa OIDC/OAuth2 local para demostración. El gateway y los servicios usan Resource Server JWT, validan el issuer público y consultan las claves JWKS mediante la red interna del Compose. El frontend usa Authorization Code + PKCE. Para la nube se deben reemplazar issuer, client IDs, dominios, certificados y secretos por los del IDaaS institucional y configurar el API Manager del proveedor.

## Verificación
`./scripts/verify.sh` revisa endpoints e infraestructura. `./scripts/demo.sh` publica eventos de prueba y muestra grupos/lag. Revisar `docs/GUIA_DEMO.md`.

> Importante: los requisitos de cloud real (instancia de API Manager, tenant IDaaS del proveedor, despliegue cloud y usuarios reales) requieren cuentas y credenciales institucionales. Se deja integración OIDC local reproducible; no se afirma que exista un despliegue cloud externo ni se inventan evidencias.
