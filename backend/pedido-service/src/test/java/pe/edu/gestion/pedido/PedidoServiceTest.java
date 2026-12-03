package pe.edu.gestion.pedido;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.kafka.core.KafkaTemplate;
import pe.edu.gestion.common.PedidoEvent;

import java.math.BigDecimal;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

@SuppressWarnings("unchecked")
class PedidoServiceTest {

    private PedidoRepository repo;
    private KafkaTemplate<String, PedidoEvent> kafka;
    private RabbitTemplate rabbit;
    private PedidoService service;

    @BeforeEach
    void setUp() {
        repo = mock(PedidoRepository.class);
        kafka = mock(KafkaTemplate.class);
        rabbit = mock(RabbitTemplate.class);
        service = new PedidoService(repo, kafka, rabbit);
        when(repo.save(any(Pedido.class))).thenAnswer(inv -> inv.getArgument(0));
        when(kafka.send(eq("gestion.pedidos"), anyString(), any(PedidoEvent.class)))
                .thenReturn(CompletableFuture.completedFuture(null));
    }

    @Test
    void creaPedidoCalculaTotalYPublicaEventos() {
        Pedido p = service.crear("Cliente", "Teclado", 2, new BigDecimal("49.90"));

        assertEquals(new BigDecimal("99.80"), p.getTotal());
        assertEquals("CREADO", p.getEstado());
        verify(kafka).send(eq("gestion.pedidos"), eq(p.getId().toString()), any(PedidoEvent.class));
        verify(rabbit).convertAndSend(eq("gestion.direct"), eq("pedido.creado"), any(PedidoEvent.class));
    }

    @Test
    void rechazaCantidadInvalida() {
        assertThrows(IllegalArgumentException.class, () -> service.crear("C", "P", 0, BigDecimal.TEN));
        verifyNoInteractions(kafka);
    }

    @Test
    void actualizaElEstadoDelPedido() {
        Pedido existente = new Pedido("C", "P", 1, BigDecimal.TEN);
        when(repo.findById(existente.getId())).thenReturn(Optional.of(existente));

        service.actualizarEstado(existente.getId(), "STOCK_RESERVADO");

        assertEquals("STOCK_RESERVADO", existente.getEstado());
        verify(repo).save(existente);
    }

    @Test
    void fallaSiElPedidoNoExiste() {
        UUID id = UUID.randomUUID();
        when(repo.findById(id)).thenReturn(Optional.empty());
        assertThrows(NoSuchElementException.class, () -> service.actualizarEstado(id, "X"));
    }
}
