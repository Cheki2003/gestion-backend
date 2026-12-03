package pe.edu.gestion.inventario;
import org.springframework.amqp.core.*;import org.springframework.context.annotation.*;
@Configuration public class RabbitTopologyConfig {
 @Bean DirectExchange inventoryDirect(){return new DirectExchange("gestion.direct",true,false);}
 @Bean TopicExchange inventoryTopic(){return new TopicExchange("gestion.topic",true,false);}
 @Bean DirectExchange inventoryDlx(){return new DirectExchange("gestion.dlx",true,false);}
 @Bean Queue inventoryNotification(){return QueueBuilder.durable("pedidos.notificacion").withArgument("x-dead-letter-exchange","gestion.dlx").withArgument("x-dead-letter-routing-key","pedidos.notificacion.dlq").build();}
 @Bean Queue inventoryAudit(){return QueueBuilder.durable("pedidos.auditoria").withArgument("x-dead-letter-exchange","gestion.dlx").withArgument("x-dead-letter-routing-key","pedidos.auditoria.dlq").build();}
 @Bean Queue inventoryAnalytics(){return QueueBuilder.durable("pedidos.analitica").withArgument("x-dead-letter-exchange","gestion.dlx").withArgument("x-dead-letter-routing-key","pedidos.analitica.dlq").build();}
 @Bean Queue inventoryDlq1(){return QueueBuilder.durable("pedidos.notificacion.dlq").build();}
 @Bean Queue inventoryDlq2(){return QueueBuilder.durable("pedidos.auditoria.dlq").build();}
 @Bean Queue inventoryDlq3(){return QueueBuilder.durable("pedidos.analitica.dlq").build();}
 @Bean Binding inventoryB1(){return BindingBuilder.bind(inventoryNotification()).to(inventoryDirect()).with("pedido.creado");}
 @Bean Binding inventoryB2(){return BindingBuilder.bind(inventoryAudit()).to(inventoryTopic()).with("pedido.*");}
 @Bean Binding inventoryB3(){return BindingBuilder.bind(inventoryAnalytics()).to(inventoryTopic()).with("pedido.#");}
 @Bean Binding inventoryD1(){return BindingBuilder.bind(inventoryDlq1()).to(inventoryDlx()).with("pedidos.notificacion.dlq");}
 @Bean Binding inventoryD2(){return BindingBuilder.bind(inventoryDlq2()).to(inventoryDlx()).with("pedidos.auditoria.dlq");}
 @Bean Binding inventoryD3(){return BindingBuilder.bind(inventoryDlq3()).to(inventoryDlx()).with("pedidos.analitica.dlq");}
}
