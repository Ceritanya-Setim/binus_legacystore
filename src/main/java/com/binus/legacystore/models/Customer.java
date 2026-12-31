package com.binus.legacystore.models;

import java.math.BigDecimal;
import java.time.Year;
import java.util.ArrayList;
import java.util.List;

import com.binus.legacystore.contracts.CustomerType;

public class Customer {
  private final int id;
  private final String name;
  private CustomerType customerType;
  private final ContactInfo contactInfo;
  private final AccountStats accountStats;
  private CorporateProfile corporateProfile;
  private final List<Order> orderHistory = new ArrayList<>();

  private String notes;
  private String referralSource;

  public Customer(int id, String name, String email, CustomerType customerType) {
    this(id, name, email, customerType, Year.now().getValue());
  }

  public Customer(int id, String name, String email, CustomerType customerType, int yearJoined) {
    if (id < 0) {
      throw new IllegalArgumentException("Id must be greater than or equal to 0");
    }
    if (name == null || name.isBlank()) {
      throw new IllegalArgumentException("Name must not be empty");
    }
    if (customerType == null) {
      throw new IllegalArgumentException("CustomerType must not be null");
    }

    this.id = id;
    this.name = name.trim();
    this.customerType = customerType;
    this.contactInfo = new ContactInfo(email);
    this.accountStats = new AccountStats(yearJoined);
    this.notes = "";
    this.referralSource = "";
  }

  public int getId() {
    return this.id;
  }

  public String getName() {
    return this.name;
  }

  public CustomerType getCustomerType() {
    return this.customerType;
  }

  public String getCustomerTypeLabel() {
    return this.customerType.getName();
  }

  public ContactInfo getContactInfo() {
    return this.contactInfo;
  }

  public AccountStats getAccountStats() {
    return this.accountStats;
  }

  public CorporateProfile getCorporateProfile() {
    return this.corporateProfile;
  }

  public List<Order> getOrderHistory() {
    return List.copyOf(this.orderHistory);
  }

  public String getNotes() {
    return this.notes;
  }

  public String getReferralSource() {
    return this.referralSource;
  }

  public String getEmail() {
    return this.contactInfo.getEmail();
  }

  public String getPhoneNumber() {
    return this.contactInfo.getPhoneNumber();
  }

  public Address getAddress() {
    return this.contactInfo.getAddress();
  }

  public BigDecimal getTotalSpent() {
    return this.accountStats.getTotalSpent();
  }

  public int getYearJoined() {
    return this.accountStats.getYearJoined();
  }

  public boolean isActive() {
    return this.accountStats.isActive();
  }
}
