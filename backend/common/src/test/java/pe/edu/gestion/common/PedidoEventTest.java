package pe.edu.gestion.common;
import org.junit.jupiter.api.Test;import java.math.BigDecimal;import java.util.UUID;import static org.junit.jupiter.api.Assertions.*;
class PedidoEventTest {@Test void creadoGeneraIdentificadoresYEstado(){PedidoEvent e=PedidoEvent.creado(UUID.randomUUID(),"Cliente","Mouse",2,new BigDecimal("50.00"));assertNotNull(e.eventId());assertNotNull(e.occurredAt());assertEquals("CREADO",e.estado());assertEquals(2,e.cantidad());}}
