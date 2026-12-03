# Despliegue en una VM en la nube

1. Crear una VM Ubuntu (mínimo 8 GB de RAM) y abrir los puertos 22, 80, 8080, 8081 y 8090 en el firewall del proveedor.
2. Instalar Docker: `curl -fsSL https://get.docker.com | sh`
3. Copiar el proyecto a la VM (git clone o scp) y entrar a la carpeta.
4. `cp .env.example .env` y poner en `PUBLIC_HOST` la IP pública de la VM.
5. `docker compose --env-file .env -f infra/docker-compose.yml up -d --build` (tarda varios minutos).
6. Crear los tópicos: `docker compose -f infra/docker-compose.yml exec kafka1 kafka-topics --bootstrap-server kafka1:29092 --create --if-not-exists --topic gestion.pedidos --partitions 3 --replication-factor 3 --config retention.ms=604800000 --config cleanup.policy=delete` y lo mismo con `gestion.estados`.
7. Abrir `http://IP_PUBLICA` (frontend), `http://IP_PUBLICA:8090` (Kafka UI), `http://IP_PUBLICA:8081` (Keycloak). Usuario demo: estudiante / GestionDemo2026!
8. Comprobar el clúster RabbitMQ (sin interfaz pública): `docker compose -f infra/docker-compose.yml exec rabbit1 rabbitmqctl cluster_status`
