package com.erick.kafka_consumer.model;

public class CustomerEvent {
    private Long customerSk;
    private String customerId;
    private String firstName;
    private String lastName;
    private AddressEvent address;

    public Long getCustomerSk() {
        return customerSk;
    }

    public void setCustomerSk(Long customerSk) {
        this.customerSk = customerSk;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public AddressEvent getAddress() {
        return address;
    }

    public void setAddress(AddressEvent address) {
        this.address = address;
    }
}
