package pe.edu.gestion.inventario;

import org.junit.jupiter.api.Test;
import pe.edu.gestion.common.EstadoEvent;
import pe.edu.gestion.common.PedidoEvent;

import java.math.BigDecimal;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class InventarioServiceTest {

    private final InventarioService service = new InventarioService();

    @Test
    void reservaStockParaUnPedidoValido() {
        UUID id = UUID.randomUUID();
        PedidoEvent pedido = PedidoEvent.creado(id, "Cliente", "Teclado", 2, new BigDecimal("99.80"));

        EstadoEvent estado = service.reservar(pedido);

        assertEquals(id, estado.pedidoId());
        assertEquals("STOCK_RESERVADO", estado.estado());
        assertNotNull(estado.eventId());
    }

    @Test
    void rechazaCantidadInvalida() {
        PedidoEvent pedido = PedidoEvent.creado(UUID.randomUUID(), "Cliente", "Mouse", 0, BigDecimal.TEN);
        assertThrows(IllegalArgumentException.class, () -> service.reservar(pedido));
    }

    @Test
    void rechazaEventoNulo() {
        assertThrows(IllegalArgumentException.class, () -> service.reservar(null));
    }
}
