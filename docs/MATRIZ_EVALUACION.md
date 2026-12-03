# Matriz de cobertura de las Evaluaciones 5 y 6

| Requisito de pauta | Implementación incluida | Evidencia pendiente |
|---|---|---|
| Backend Java Spring Boot, varios microservicios | pedido, inventario, kafka-admin, rabbit-admin, gateway | Compilar y ejecutar en equipo con Maven/Docker |
| Angular modular con login IDaaS/JWT | Angular standalone + OIDC PKCE + interceptor | Probar redirect URI y token en navegador |
| Persistencia cloud | PostgreSQL + JPA | Sustituir por instancia cloud institucional |
| Kafka producer/consumer DTO | PedidoEvent y EstadoEvent; productores y listeners | Prueba integrada con clúster levantado |
| Dos tópicos, 3 particiones, 3 réplicas | KafkaConfig y create-topics.sh | Captura Kafka UI real |
| Retención, cleanup, Admin CRUD | retention.ms, cleanup.policy; AdminClient REST | Probar operaciones autenticadas |
| Consumer groups, offsets, lag | grupos separados; endpoints offsets; scripts CLI | Captura de lag después de generar tráfico |
| RabbitMQ producers/consumers, DLQ | exchanges, colas y DLQ declaradas; RabbitTemplate | Completar listener de notificación con rechazo de mensaje y test de DLQ |
| Rabbit admin CRUD | RabbitAdminController | Pruebas CRUD en clúster |
| Docker Compose ZK/Kafka/Kafka UI | 3+3+UI | Validar en Docker Desktop |
| Rabbit cluster de 2 nodos | servicios rabbit1/rabbit2 + join script | Verificar cluster_status; el init container depende del tiempo de arranque |
| API Manager cloud | Gateway local valida JWT y enruta | Crear instancia/policies en proveedor cloud real |
| Tenant IDaaS cloud | Keycloak local realm/usuario demo | Tenant/usuarios reales del proveedor institucional |
| Despliegue cloud activo | No se inventa | Requiere cuenta, DNS, secretos y permisos cloud |

La pauta pide evidencias en plataforma cloud. El proyecto local sirve para desarrollar y demostrar flujos técnicos, pero no reemplaza capturas de un API Manager y un IDaaS institucionales.
