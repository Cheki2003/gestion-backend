package pe.edu.gestion.common;
import java.math.BigDecimal;import java.time.Instant;import java.util.UUID;
public record PedidoEvent(UUID eventId, UUID pedidoId, String cliente, String producto, int cantidad, BigDecimal total, String estado, Instant occurredAt) {
 public static PedidoEvent creado(UUID id,String cliente,String producto,int cantidad,BigDecimal total){return new PedidoEvent(UUID.randomUUID(),id,cliente,producto,cantidad,total,"CREADO",Instant.now());}
}
