package com.erick.customer_service.dto;
/** Address portion returned from CUSTOMER_ADDRESS. */
public record AddressDTO(
        Long   addressSk,     // CA_ADDRESS_SK (NUMBER)
        String addressId,     // CA_ADDRESS_ID (VARCHAR)
        String streetNumber,  // CA_STREET_NUMBER
        String streetName,    // CA_STREET_NAME
        String streetType,    // CA_STREET_TYPE
        String suiteNumber,   // CA_SUITE_NUMBER
        String city,          // CA_CITY
        String state,         // CA_STATE
        String postalCode,    // CA_ZIP
        String country        // CA_COUNTRY
) {}
