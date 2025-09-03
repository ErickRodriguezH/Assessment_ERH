package com.erick.customer_service.dto;
/** Full customer view including embedded address. */
public record CustomerWithAddressDTO(
        Long customerSk,       // C_CUSTOMER_SK
        String customerId,     // C_CUSTOMER_ID
        String firstName,      // C_FIRST_NAME
        String lastName,       // C_LAST_NAME
        AddressDTO address     // Joined address
) {}
