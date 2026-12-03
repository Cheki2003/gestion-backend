package pe.edu.gestion.inventario;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;
import pe.edu.gestion.common.EstadoEvent;
import pe.edu.gestion.common.PedidoEvent;

/** Adaptador de mensajería: recibe el evento, delega en InventarioService y publica el resultado. */
@Component
public class InventarioConsumer {

    private static final Logger log = LoggerFactory.getLogger(InventarioConsumer.class);

    private final InventarioService inventario;
    private final KafkaTemplate<String, EstadoEvent> kafka;
    private final RabbitTemplate rabbit;

    public InventarioConsumer(InventarioService inventario, KafkaTemplate<String, EstadoEvent> kafka, RabbitTemplate rabbit) {
        this.inventario = inventario;
        this.kafka = kafka;
        this.rabbit = rabbit;
    }

    @KafkaListener(topics = "gestion.pedidos", groupId = "inventario-service-pedidos")
    public void onPedido(PedidoEvent e) {
        EstadoEvent out = inventario.reservar(e);
        kafka.send("gestion.estados", out.pedidoId().toString(), out);
        rabbit.convertAndSend("gestion.topic", "pedido.stock", out);
        log.info("Pedido procesado {} -> {}", e.pedidoId(), out.estado());
    }
}
