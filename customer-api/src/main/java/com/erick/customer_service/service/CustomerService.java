package com.erick.customer_service.service;
import com.erick.customer_service.dto.CustomerDTO;
import com.erick.customer_service.dto.CustomerWithAddressDTO;
import com.erick.customer_service.kafka.CustomerKafkaProducer;
import com.erick.customer_service.repository.SnowflakeCustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {

    private final SnowflakeCustomerRepository repository;
    private final CustomerKafkaProducer producer;

    public CustomerService(SnowflakeCustomerRepository repository,
                           CustomerKafkaProducer producer) {
        this.repository = repository;
        this.producer = producer;
    }

    // GET /api/customers?limit=&offset=
    public List<CustomerDTO> listCustomers(int limit, int offset) {
        // Snowflake pagination; repository already does the SQL with LIMIT/OFFSET
        return repository.findPage(limit, offset);
    }

    // GET /api/customers/fetch/{id}
    // 1) fetch from Snowflake (JOIN with address)
    // 2) publish to Kafka topic "customer-topic"
    public CustomerWithAddressDTO fetchAndPublishById(String customerId) {
        // 1) Fetch the customer (joined with address) from Snowflake
        CustomerWithAddressDTO dto = repository.findByCustomerId(customerId);
        // 2) Publish the DTO to Kafka topic (configured in application.yml)
        producer.send(dto);
        // 3) Return the payload back to the caller for visibility
        return dto;
    }
}