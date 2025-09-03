package com.erick.customer_service.web;

import com.erick.customer_service.dto.CustomerDTO;
import com.erick.customer_service.dto.CustomerWithAddressDTO;
import com.erick.customer_service.service.CustomerService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST API:
 * - GET /api/customers        -> paginated list from Snowflake
 * - GET /api/customers/fetch/{id} -> fetch from Snowflake and publish to Kafka
 */
@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final CustomerService service;

    public CustomerController(CustomerService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<CustomerDTO>> list(
            @RequestParam(defaultValue = "10") int limit,
            @RequestParam(defaultValue = "0") int offset) {
        return ResponseEntity.ok(service.listCustomers(limit, offset));
    }

    @GetMapping("/fetch/{id}")
    public ResponseEntity<CustomerWithAddressDTO> fetchAndPublish(@PathVariable("id") String id) {
        return ResponseEntity.ok(service.fetchAndPublishById(id));
    }
}
