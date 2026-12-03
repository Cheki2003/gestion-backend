package pe.edu.gestion.inventario;
import org.springframework.amqp.rabbit.annotation.RabbitListener;import org.springframework.stereotype.Component;import org.slf4j.Logger;import org.slf4j.LoggerFactory;
@Component public class RabbitEventConsumer {private static final Logger log=LoggerFactory.getLogger(RabbitEventConsumer.class);
 @RabbitListener(queues="pedidos.analitica") public void onAnalitica(Object event){try{log.info("Evento recibido desde RabbitMQ para analítica: {}",event);}catch(RuntimeException ex){log.error("Error procesando mensaje RabbitMQ; se enviará a DLQ",ex);throw ex;}}
}
