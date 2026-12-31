package com.binus.legacystore.models;

import java.math.BigDecimal;
import java.time.Year;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import com.binus.legacystore.contracts.CustomerType;
import com.binus.legacystore.factory.CustomerTypeFactory;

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

  public static Builder builder(int id, String name, String email, String customerType) {
    return new Builder(id, name, email, customerType);
  }

  public void recordOrder(Order order) {
    Objects.requireNonNull(order, "Order must not be null");
    if (getOrderById(order.getId()) != null) {
      throw new IllegalStateException("Order id " + order.getId() + " already recorded");
    }
    this.orderHistory.add(order);
    this.accountStats.addSpent(order.getTotal());
  }

  public void reverseOrderAmount(BigDecimal amount) {
    this.accountStats.subtractSpent(amount);
  }

  public Order getOrderById(int id) {
    for (Order order : orderHistory) {
      if (order.getId() == id) {
        return order;
      }
    }
    return null;
  }

  public void changeCustomerType(CustomerType newType) {
    if (newType == null) {
      throw new IllegalArgumentException("CustomerType must not be null");
    }
    this.customerType = newType;
    if (!isCorporate()) {
      this.corporateProfile = null;
    }
  }

  public void setCorporateProfile(CorporateProfile corporateProfile) {
    if (corporateProfile != null && !isCorporate()) {
      throw new IllegalStateException("CorporateProfile is only allowed for CORPORATE customers");
    }
    this.corporateProfile = corporateProfile;
  }

  public void setPhoneNumber(String phoneNumber) {
    this.contactInfo.setPhoneNumber(phoneNumber);
  }

  public void setAddress(Address address) {
    this.contactInfo.setAddress(address);
  }

  public void setActive(boolean active) {
    this.accountStats.setActive(active);
  }

  public void setNotes(String notes) {
    this.notes = Objects.requireNonNullElse(notes, "").trim();
  }

  public void setReferralSource(String referralSource) {
    this.referralSource = Objects.requireNonNullElse(referralSource, "").trim();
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

  private boolean isCorporate() {
    return "CORPORATE".equalsIgnoreCase(this.customerType.getName());
  }

  public static class Builder {
    private final int id;
    private final String name;
    private final String email;
    private final CustomerType customerType;

    private int yearJoined = Year.now().getValue();
    private String phoneNumber = "";
    private Address address;
    private boolean active = true;
    private CorporateProfile corporateProfile;
    private String notes = "";
    private String referralSource = "";

    private Builder(int id, String name, String email, String customerType) {
      this.id = id;
      this.name = name;
      this.email = email;
      this.customerType = CustomerTypeFactory.getCustomerType(customerType);
    }

    public Builder yearJoined(int yearJoined) {
      this.yearJoined = yearJoined;
      return this;
    }

    public Builder phoneNumber(String phoneNumber) {
      this.phoneNumber = phoneNumber;
      return this;
    }

    public Builder address(Address address) {
      this.address = address;
      return this;
    }

    public Builder active(boolean active) {
      this.active = active;
      return this;
    }

    public Builder corporateProfile(CorporateProfile corporateProfile) {
      this.corporateProfile = corporateProfile;
      return this;
    }

    public Builder notes(String notes) {
      this.notes = notes;
      return this;
    }

    public Builder referralSource(String referralSource) {
      this.referralSource = referralSource;
      return this;
    }

    public Customer build() {
      Customer customer = new Customer(id, name, email, customerType, yearJoined);
      customer.setPhoneNumber(phoneNumber);
      customer.setAddress(address);
      customer.setActive(active);
      customer.setCorporateProfile(corporateProfile);
      customer.setNotes(notes);
      customer.setReferralSource(referralSource);
      return customer;
    }
  }
}