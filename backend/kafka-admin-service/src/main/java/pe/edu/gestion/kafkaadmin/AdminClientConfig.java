package pe.edu.gestion.kafkaadmin;

import org.apache.kafka.clients.admin.Admin;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Properties;

@Configuration
public class AdminClientConfig {

    @Bean
    Admin adminClient(@Value("${KAFKA_BOOTSTRAP:localhost:9092}") String servers) {
        Properties p = new Properties();
        p.put(org.apache.kafka.clients.admin.AdminClientConfig.BOOTSTRAP_SERVERS_CONFIG, servers);
        p.put(org.apache.kafka.clients.admin.AdminClientConfig.CLIENT_ID_CONFIG, "gestion-admin-api");
        return Admin.create(p);
    }
}
