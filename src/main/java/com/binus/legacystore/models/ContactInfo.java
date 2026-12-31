package com.binus.legacystore.models;

import java.util.Objects;

public class ContactInfo {
  private String email;
  private String phoneNumber;
  private Address address;

  public ContactInfo(String email) {
    if (email == null || email.isBlank() || !email.contains("@")) {
      throw new IllegalArgumentException("Email must not be empty and have a valid format");
    }
    this.email = email;
  }

  public void setPhoneNumber(String phoneNumber) {
    Objects.requireNonNullElse(phoneNumber, "");
    this.phoneNumber = phoneNumber;
  }

  public void setAddress(Address address) {
    if (address == null)
      throw new IllegalArgumentException("Address must not be null");
    this.address = address;
  }

  public String getEmail() {
    return this.email;
  }

  public String getPhoneNumber() {
    return this.phoneNumber;
  }

  public Address getAddress() {
    return this.address;
  }
}
