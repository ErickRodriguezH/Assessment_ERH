package com.erick.kafka_consumer.consumer;

import com.erick.kafka_consumer.model.AddressEvent;
import com.erick.kafka_consumer.model.CustomerEvent;
import com.erick.kafka_consumer.persistance.AddressDocument;
import com.erick.kafka_consumer.persistance.CustomerDocument;
import com.erick.kafka_consumer.persistance.CustomerRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class CustomerEventsListener {

    private static final Logger log = LoggerFactory.getLogger(CustomerEventsListener.class);

    private final CustomerRepository repository;

    public CustomerEventsListener(CustomerRepository repository) {
        this.repository = repository;
    }

    @KafkaListener(
            topics = "${kafka.topic:customer-topic}",
            groupId = "${kafka.group-id:smoke-test}"
    )
    public void onMessage(CustomerEvent event) {
        log.info("Kafka message received: {}", event);

        AddressDocument addr = null;
        AddressEvent a = event.getAddress();
        if (a != null) {
            addr = new AddressDocument(
                    a.getCaAddressSk(),
                    a.getCaAddressId(),
                    a.getCaStreetNumber(),
                    a.getCaStreetName(),
                    a.getCaStreetType(),
                    a.getCaSuiteNumber(),
                    a.getCaCity(),
                    a.getCaState(),
                    a.getCaZip(),
                    a.getCaCountry()
            );
        }

        CustomerDocument doc = new CustomerDocument(
                event.getCustomerSk(),
                event.getCustomerId(),
                event.getFirstName(),
                event.getLastName(),
                addr
        );

        // upsert por customerId (simple): si existe, preserva _id y actualiza campos
        repository.findByCustomerId(event.getCustomerId())
                .ifPresent(existing -> doc.setId(existing.getId()));

        repository.save(doc);
        log.info("Saved to MongoDB: customerId={}", event.getCustomerId());
    }
}
