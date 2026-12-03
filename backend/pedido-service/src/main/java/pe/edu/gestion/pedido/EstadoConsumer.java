package pe.edu.gestion.pedido;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import pe.edu.gestion.common.EstadoEvent;

@Component
public class EstadoConsumer {

    private static final Logger log = LoggerFactory.getLogger(EstadoConsumer.class);

    private final PedidoService pedidos;

    public EstadoConsumer(PedidoService pedidos) {
        this.pedidos = pedidos;
    }

    @KafkaListener(topics = "gestion.estados", groupId = "pedido-service-estados")
    public void procesar(EstadoEvent e) {
        if (e == null || e.pedidoId() == null || e.estado() == null || e.estado().isBlank()) {
            throw new IllegalArgumentException("Evento de estado inválido");
        }
        log.info("Estado recibido pedido={} estado={} detalle={}", e.pedidoId(), e.estado(), e.detalle());
        pedidos.actualizarEstado(e.pedidoId(), e.estado());
    }
}
