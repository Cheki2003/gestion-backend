package pe.edu.gestion.inventario;

import org.springframework.stereotype.Service;
import pe.edu.gestion.common.EstadoEvent;
import pe.edu.gestion.common.PedidoEvent;

import java.time.Instant;
import java.util.UUID;

/** Lógica de dominio de inventario, sin dependencias de mensajería. */
@Service
public class InventarioService {

    public EstadoEvent reservar(PedidoEvent pedido) {
        if (pedido == null || pedido.pedidoId() == null) {
            throw new IllegalArgumentException("Evento de pedido inválido");
        }
        if (pedido.cantidad() < 1) {
            throw new IllegalArgumentException("La cantidad debe ser positiva");
        }
        return new EstadoEvent(UUID.randomUUID(), pedido.pedidoId(), "STOCK_RESERVADO",
                "Reserva simulada para " + pedido.producto(), Instant.now());
    }
}
