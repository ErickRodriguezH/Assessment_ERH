package com.erick.kafka_consumer.persistance;

public class AddressDocument {
    private Long addressSk;
    private String addressId;
    private String streetNumber;
    private String streetName;
    private String streetType;
    private String suiteNumber;
    private String city;
    private String state;
    private String zip;
    private String country;

    public AddressDocument() {}

    public AddressDocument(Long addressSk, String addressId, String streetNumber, String streetName,
                           String streetType, String suiteNumber, String city, String state,
                           String zip, String country) {
        this.addressSk = addressSk;
        this.addressId = addressId;
        this.streetNumber = streetNumber;
        this.streetName = streetName;
        this.streetType = streetType;
        this.suiteNumber = suiteNumber;
        this.city = city;
        this.state = state;
        this.zip = zip;
        this.country = country;
    }

    public Long getAddressSk() { return addressSk; }
    public void setAddressSk(Long addressSk) { this.addressSk = addressSk; }
    public String getAddressId() { return addressId; }
    public void setAddressId(String addressId) { this.addressId = addressId; }
    public String getStreetNumber() { return streetNumber; }
    public void setStreetNumber(String streetNumber) { this.streetNumber = streetNumber; }
    public String getStreetName() { return streetName; }
    public void setStreetName(String streetName) { this.streetName = streetName; }
    public String getStreetType() { return streetType; }
    public void setStreetType(String streetType) { this.streetType = streetType; }
    public String getSuiteNumber() { return suiteNumber; }
    public void setSuiteNumber(String suiteNumber) { this.suiteNumber = suiteNumber; }
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
    public String getState() { return state; }
    public void setState(String state) { this.state = state; }
    public String getZip() { return zip; }
    public void setZip(String zip) { this.zip = zip; }
    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }
}
