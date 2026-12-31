package com.binus.legacystore.models;

import java.util.Objects;

public class Supplier {
  private String name;
  private String contact;
  private String address;

  public Supplier(String name, String contact, String address) {
    if (name == null || name.isBlank()) {
      throw new IllegalArgumentException("Supplier must not be empty");
    }
    this.name = name.trim();
    this.contact = Objects.requireNonNullElse(contact, "").trim();
    this.address = Objects.requireNonNullElse(address, "").trim();
  }

  public String getName() {
    return this.name;
  }

  public String getContact() {
    return this.contact;
  }

  public String getAddress() {
    return this.address;
  }
}
