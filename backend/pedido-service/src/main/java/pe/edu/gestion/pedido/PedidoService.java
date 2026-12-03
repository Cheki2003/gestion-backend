package pe.edu.gestion.pedido;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.gestion.common.PedidoEvent;

import java.math.BigDecimal;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.UUID;

@Service
public class PedidoService {

    private static final Logger log = LoggerFactory.getLogger(PedidoService.class);

    private final PedidoRepository repo;
    private final KafkaTemplate<String, PedidoEvent> kafka;
    private final RabbitTemplate rabbit;

    public PedidoService(PedidoRepository repo, KafkaTemplate<String, PedidoEvent> kafka, RabbitTemplate rabbit) {
        this.repo = repo;
        this.kafka = kafka;
        this.rabbit = rabbit;
    }

    @Transactional
    public Pedido crear(String cliente, String producto, int cantidad, BigDecimal precio) {
        if (cantidad < 1 || precio.signum() <= 0) {
            throw new IllegalArgumentException("Cantidad y precio deben ser positivos");
        }
        Pedido p = repo.save(new Pedido(cliente, producto, cantidad, precio.multiply(BigDecimal.valueOf(cantidad))));
        PedidoEvent ev = PedidoEvent.creado(p.getId(), cliente, producto, cantidad, p.getTotal());

        kafka.send("gestion.pedidos", p.getId().toString(), ev).whenComplete((result, error) -> {
            if (error != null) {
                log.error("Fallo al publicar en Kafka pedido={} causa={}", p.getId(), error.getMessage());
            } else {
                log.info("Evento publicado en Kafka pedido={}", p.getId());
            }
        });
        rabbit.convertAndSend("gestion.direct", "pedido.creado", ev);
        rabbit.convertAndSend("gestion.topic", "pedido.creado", ev);
        return p;
    }

    /** Aplica el estado informado por inventario (evento recibido desde gestion.estados). */
    @Transactional
    public void actualizarEstado(UUID pedidoId, String estado) {
        Pedido p = repo.findById(pedidoId)
                .orElseThrow(() -> new NoSuchElementException("Pedido no encontrado: " + pedidoId));
        p.setEstado(estado);
        repo.save(p);
        log.info("Pedido {} actualizado a estado {}", pedidoId, estado);
    }

    public List<Pedido> listar() {
        return repo.findAll();
    }

    public Pedido buscar(UUID id) {
        return repo.findById(id).orElseThrow(() -> new NoSuchElementException("Pedido no encontrado"));
    }
}
