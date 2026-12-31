package com.binus.legacystore.models;

public class Address {
  private String street;
  private String city;
  private String postalCode;
  private String country;

  public Address(String street, String city, String postalCode, String country) {
    this.street = street;
    this.city = city;
    this.postalCode = postalCode;
    this.country = country;
  }

  public String getStreet() {
    return this.street;
  }

  public String getCity() {
    return this.city;
  }

  public String getPostalCode() {
    return this.postalCode;
  }

  public String getCountry() {
    return this.country;
  }
}
