package com.erick.customer_service.kafka;

import com.erick.customer_service.dto.CustomerWithAddressDTO;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

/**
 * Small adapter around KafkaTemplate so the service layer stays clean.
 * I keep the topic name externalized in application.yml -> app.kafka.topic
 */
@Component
public class CustomerKafkaProducer {

    private final KafkaTemplate<String, CustomerWithAddressDTO> kafkaTemplate;


    public CustomerKafkaProducer(
            KafkaTemplate<String, CustomerWithAddressDTO> kafkaTemplate,
            @Value("${app.kafka.topic}") String topic
    ) {
        this.kafkaTemplate = kafkaTemplate;
    }

    /**
     * Sends a CustomerWithAddressDTO to the Kafka topic.
     *
     * @param dto the customer payload to publish
     */
    public void send(CustomerWithAddressDTO dto) {
        // The topic name should come from application.yml (spring.kafka.topic)
        String topic = "customer-topic"; // hardcoded for now, can inject via @Value later
        kafkaTemplate.send(topic, dto);
    }
}
