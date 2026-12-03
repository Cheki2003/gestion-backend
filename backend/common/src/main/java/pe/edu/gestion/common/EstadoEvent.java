package pe.edu.gestion.common;
import java.time.Instant;import java.util.UUID;
public record EstadoEvent(UUID eventId,UUID pedidoId,String estado,String detalle,Instant occurredAt) { }
