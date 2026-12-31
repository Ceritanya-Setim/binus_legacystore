package com.binus.legacystore.models;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;

import com.binus.legacystore.contracts.PaymentType;
import com.binus.legacystore.contracts.ShippingMethod;
import com.binus.legacystore.enums.OrderStatus;

public class Order {

  private final int id;
  private final int customerId;
  private final Date date;
  private final List<OrderItem> items = new ArrayList<>();
  private final OrderPricing pricing = new OrderPricing();

  private final PaymentType paymentType;
  private final ShippingMethod shippingMethod;
  private OrderStatus status;

  private GiftDetail giftDetail;
  private ShippingInfo shippingInfo;

  private String salesPersonId;
  private String internalNotes;

  public Order(int id, int customerId, PaymentType paymentType, ShippingMethod shippingMethod) {
    this(id, customerId, paymentType, shippingMethod, new Date());
  }

  public Order(
      int id,
      int customerId,
      PaymentType paymentType,
      ShippingMethod shippingMethod,
      Date date) {
    if (id < 0) {
      throw new IllegalArgumentException("Id must be greater than or equal to 0");
    }
    if (customerId < 0) {
      throw new IllegalArgumentException("CustomerId must be greater than or equal to 0");
    }
    this.id = id;
    this.customerId = customerId;
    this.paymentType = Objects.requireNonNull(paymentType, "PaymentType must not be null");
    this.shippingMethod = Objects.requireNonNull(shippingMethod, "ShippingMethod must not be null");
    this.date = new Date(Objects.requireNonNull(date, "Date must not be null").getTime());
    this.status = OrderStatus.PENDING;
    this.salesPersonId = "";
    this.internalNotes = "";
  }

  public BigDecimal getSubtotal() {
    BigDecimal subtotal = BigDecimal.ZERO;
    for (OrderItem item : items) {
      subtotal = subtotal.add(item.getSubtotal());
    }
    return subtotal;
  }

  public BigDecimal getTotal() {
    return this.pricing.calculateTotal(getSubtotal());
  }

  public int getId() {
    return this.id;
  }

  public int getCustomerId() {
    return this.customerId;
  }

  public Date getDate() {
    return new Date(this.date.getTime());
  }

  public List<OrderItem> getOrderItems() {
    return List.copyOf(this.items);
  }

  public OrderPricing getPricing() {
    return this.pricing;
  }

  public BigDecimal getDiscount() {
    return this.pricing.getDiscount();
  }

  public BigDecimal getShipping() {
    return this.pricing.getShipping();
  }

  public BigDecimal getTax() {
    return this.pricing.getTax();
  }

  public PaymentType getPaymentType() {
    return this.paymentType;
  }

  public ShippingMethod getShippingMethod() {
    return this.shippingMethod;
  }

  public OrderStatus getStatus() {
    return this.status;
  }

  public GiftDetail getGiftDetail() {
    return this.giftDetail;
  }

  public ShippingInfo getShippingInfo() {
    return this.shippingInfo;
  }

  public String getSalesPersonId() {
    return this.salesPersonId;
  }

  public String getInternalNotes() {
    return this.internalNotes;
  }
}
