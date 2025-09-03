package com.erick.customer_service.config;

import com.erick.customer_service.dto.CustomerWithAddressDTO;
import org.apache.kafka.clients.producer.ProducerConfig;
import org.apache.kafka.common.serialization.StringSerializer;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.core.DefaultKafkaProducerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.core.ProducerFactory;
import org.springframework.kafka.support.serializer.JsonSerializer;

import java.util.HashMap;
import java.util.Map;

/**
 * Kafka producer configuration for publishing CustomerWithAddressDTO.
 * We keep it explicit and minimal to avoid surprises.
 */
@Configuration
public class KafkaConfig {

    @Bean
    public Map<String, Object> producerConfigs(
            @Value("${spring.kafka.bootstrap-servers}") String bootstrap) {

        Map<String, Object> props = new HashMap<>();
        // Core bootstrap + serializers
        props.put(ProducerConfig.BOOTSTRAP_SERVERS_CONFIG, bootstrap);
        props.put(ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG, StringSerializer.class);
        props.put(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, JsonSerializer.class);

        // Do NOT add type info headers (safer with mixed consumers)
        props.put(JsonSerializer.ADD_TYPE_INFO_HEADERS, false);

        // Optional: better delivery semantics
        props.put(ProducerConfig.ACKS_CONFIG, "all");
        props.put(ProducerConfig.RETRIES_CONFIG, 3);

        return props;
    }

    @Bean
    public ProducerFactory<String, CustomerWithAddressDTO> producerFactory(
            Map<String, Object> producerConfigs) {

        return new DefaultKafkaProducerFactory<>(producerConfigs);
    }

    @Bean
    public KafkaTemplate<String, CustomerWithAddressDTO> kafkaTemplate(
            ProducerFactory<String, CustomerWithAddressDTO> producerFactory) {

        KafkaTemplate<String, CustomerWithAddressDTO> template =
                new KafkaTemplate<>(producerFactory);
        template.setObservationEnabled(true); // Micrometer tracing, optional
        return template;
    }
}
