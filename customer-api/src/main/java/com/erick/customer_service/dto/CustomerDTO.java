package com.erick.customer_service.dto;
/** Lightweight customer view for paginated lists. */
public record CustomerDTO(
        Long customerSk,      // C_CUSTOMER_SK (NUMBER)
        String customerId,    // C_CUSTOMER_ID (VARCHAR)
        String firstName,     // C_FIRST_NAME (VARCHAR)
        String lastName       // C_LAST_NAME (VARCHAR)
) {}