# Guion de demostración (5–10 minutos)

1. **Arquitectura (45 s):** tres nodos ZooKeeper y tres brokers Kafka; ZooKeeper coordina metadatos del clúster en esta versión de Kafka. Los brokers alojan particiones. Dos nodos RabbitMQ se agrupan; PostgreSQL almacena pedidos.
2. **Tópicos (60 s):** en Kafka UI abrir `gestion.pedidos` y `gestion.estados`; mostrar 3 particiones y factor de réplica 3. Explicar paralelismo y disponibilidad; `min.insync.replicas=2` evita confirmar escrituras con una sola réplica sincronizada.
3. **Frontend y OIDC (60 s):** iniciar sesión en Angular con usuario demo; mostrar redirección Keycloak, token y petición autenticada al API Gateway.
4. **Flujo (90 s):** crear pedido. Pedido-service guarda en PostgreSQL, publica DTO `PedidoEvent` a `gestion.pedidos` y notifica por RabbitMQ. Inventario-service consume, simula reserva y publica `EstadoEvent` en `gestion.estados`.
5. **Kafka observabilidad (60 s):** mostrar consumer groups `inventario-service-pedidos` y `pedido-service-estados`, offsets y lag. Usar `scripts/manage-topics.sh lag inventario-service-pedidos` si está instalado Kafka CLI.
6. **RabbitMQ (60 s):** mostrar exchanges direct/topic, las tres colas y DLQ correspondientes. Explicar dead-letter exchange y rechazo sin requeue cuando el consumidor detecta payload inválido.
7. **Administración (60 s):** llamar endpoints de Kafka Admin y Rabbit Admin con Bearer token: listar/crear/describir/alterar/eliminar tópico, listar grupos/offsets, crear/eliminar cola/exchange y binding.
8. **Cloud (30 s):** explicar qué debe configurarse con la cuenta institucional: tenant IDaaS real, issuer, client, instancia API Manager, políticas JWT, despliegue frontend/backend y URLs TLS. No simular una cuenta cloud inexistente.

## Evidencias que se deben capturar en la ejecución real
- `docker compose ps` mostrando 3 ZooKeeper, 3 Kafka, 2 RabbitMQ, PostgreSQL, Keycloak y microservicios.
- Kafka UI con los dos tópicos, 3 particiones y 3 réplicas.
- Kafka UI/CLI con grupos, offsets y lag.
- RabbitMQ Management con cluster de dos nodos, exchanges, tres colas y tres DLQ.
- Login OIDC y respuesta 401/403 sin JWT / 200 con JWT.
- Pedido creado y evento derivado de inventario.
- Panel del API Manager cloud y tenant IDaaS real, una vez configurados.
