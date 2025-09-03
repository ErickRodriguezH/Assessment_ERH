package com.erick.kafka_consumer.model;

public class AddressEvent {
    private Long caAddressSk;
    private String caAddressId;
    private String caStreetNumber;
    private String caStreetName;
    private String caStreetType;
    private String caSuiteNumber;
    private String caCity;
    private String caState;
    private String caZip;
    private String caCountry;

    // getters y setters

    public Long getCaAddressSk() {
        return caAddressSk;
    }

    public void setCaAddressSk(Long caAddressSk) {
        this.caAddressSk = caAddressSk;
    }

    public String getCaStreetNumber() {
        return caStreetNumber;
    }

    public void setCaStreetNumber(String caStreetNumber) {
        this.caStreetNumber = caStreetNumber;
    }

    public String getCaStreetType() {
        return caStreetType;
    }

    public void setCaStreetType(String caStreetType) {
        this.caStreetType = caStreetType;
    }

    public String getCaCity() {
        return caCity;
    }

    public void setCaCity(String caCity) {
        this.caCity = caCity;
    }

    public String getCaAddressId() {
        return caAddressId;
    }

    public void setCaAddressId(String caAddressId) {
        this.caAddressId = caAddressId;
    }

    public String getCaStreetName() {
        return caStreetName;
    }

    public void setCaStreetName(String caStreetName) {
        this.caStreetName = caStreetName;
    }

    public String getCaSuiteNumber() {
        return caSuiteNumber;
    }

    public void setCaSuiteNumber(String caSuiteNumber) {
        this.caSuiteNumber = caSuiteNumber;
    }

    public String getCaState() {
        return caState;
    }

    public void setCaState(String caState) {
        this.caState = caState;
    }

    public String getCaZip() {
        return caZip;
    }

    public void setCaZip(String caZip) {
        this.caZip = caZip;
    }

    public String getCaCountry() {
        return caCountry;
    }

    public void setCaCountry(String caCountry) {
        this.caCountry = caCountry;
    }
}
