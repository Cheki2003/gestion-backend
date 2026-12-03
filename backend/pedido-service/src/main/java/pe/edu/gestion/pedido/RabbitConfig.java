package pe.edu.gestion.pedido;
import org.springframework.amqp.core.*;import org.springframework.context.annotation.*;
@Configuration public class RabbitConfig {public static final String DIRECT="gestion.direct",TOPIC="gestion.topic";
 @Bean DirectExchange directExchange(){return new DirectExchange(DIRECT,true,false);} @Bean TopicExchange topicExchange(){return new TopicExchange(TOPIC,true,false);}
 @Bean Queue notificacion(){return QueueBuilder.durable("pedidos.notificacion").withArgument("x-dead-letter-exchange","gestion.dlx").withArgument("x-dead-letter-routing-key","pedidos.notificacion.dlq").build();}
 @Bean Queue auditoria(){return QueueBuilder.durable("pedidos.auditoria").withArgument("x-dead-letter-exchange","gestion.dlx").withArgument("x-dead-letter-routing-key","pedidos.auditoria.dlq").build();}
 @Bean Queue analitica(){return QueueBuilder.durable("pedidos.analitica").withArgument("x-dead-letter-exchange","gestion.dlx").withArgument("x-dead-letter-routing-key","pedidos.analitica.dlq").build();}
 @Bean DirectExchange dlx(){return new DirectExchange("gestion.dlx",true,false);} @Bean Queue dlq1(){return QueueBuilder.durable("pedidos.notificacion.dlq").build();} @Bean Queue dlq2(){return QueueBuilder.durable("pedidos.auditoria.dlq").build();} @Bean Queue dlq3(){return QueueBuilder.durable("pedidos.analitica.dlq").build();}
 @Bean Binding b1(){return BindingBuilder.bind(notificacion()).to(directExchange()).with("pedido.creado");} @Bean Binding b2(){return BindingBuilder.bind(auditoria()).to(topicExchange()).with("pedido.*");} @Bean Binding b3(){return BindingBuilder.bind(analitica()).to(topicExchange()).with("pedido.#");}
 @Bean Binding d1(){return BindingBuilder.bind(dlq1()).to(dlx()).with("pedidos.notificacion.dlq");} @Bean Binding d2(){return BindingBuilder.bind(dlq2()).to(dlx()).with("pedidos.auditoria.dlq");} @Bean Binding d3(){return BindingBuilder.bind(dlq3()).to(dlx()).with("pedidos.analitica.dlq");}}
