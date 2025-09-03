package com.erick.kafka_consumer.persistance;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document("customers")
public class CustomerDocument {

    @Id
    private String id;           // _id de Mongo
    private Long customerSk;
    private String customerId;
    private String firstName;
    private String lastName;
    private AddressDocument address; // embebido

    public CustomerDocument() {}

    public CustomerDocument(Long customerSk, String customerId, String firstName, String lastName, AddressDocument address) {
        this.customerSk = customerSk;
        this.customerId = customerId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.address = address;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public Long getCustomerSk() { return customerSk; }
    public void setCustomerSk(Long customerSk) { this.customerSk = customerSk; }

    public String getCustomerId() { return customerId; }
    public void setCustomerId(String customerId) { this.customerId = customerId; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public AddressDocument getAddress() { return address; }
    public void setAddress(AddressDocument address) { this.address = address; }
}
