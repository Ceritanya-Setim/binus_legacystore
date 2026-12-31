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

  public void addItem(OrderItem item) {
    requirePending("add item");
    this.items.add(Objects.requireNonNull(item, "OrderItem must not be null"));
  }

  public boolean removeItem(OrderItem item) {
    requirePending("remove item");
    return this.items.remove(item);
  }

  public void applyDiscount(BigDecimal discount, String couponCode) {
    requirePending("apply discount");
    this.pricing.applyDiscount(discount, couponCode);
  }

  public void setShipping(BigDecimal shipping) {
    requirePending("set shipping");
    this.pricing.setShipping(shipping);
  }

  public void setTax(BigDecimal tax) {
    requirePending("set tax");
    this.pricing.setTax(tax);
  }

  public void markAsGift(GiftDetail giftDetail) {
    requirePending("set gift detail");
    this.giftDetail = Objects.requireNonNull(giftDetail, "GiftDetail must not be null");
  }

  public void clearGiftDetail() {
    requirePending("clear gift detail");
    this.giftDetail = null;
  }

  public boolean isGift() {
    return this.giftDetail != null;
  }

  public void markPaid() {
    if (this.status != OrderStatus.PENDING) {
      throw new IllegalStateException("Only PENDING orders can be marked paid, current status: " + this.status);
    }
    if (this.items.isEmpty()) {
      throw new IllegalStateException("Cannot mark an empty order as paid");
    }
    this.status = OrderStatus.PAID;
  }

  public void ship(ShippingInfo shippingInfo) {
    if (this.status != OrderStatus.PAID) {
      throw new IllegalStateException("Only PAID orders can be shipped, current status: " + this.status);
    }
    this.shippingInfo = Objects.requireNonNull(shippingInfo, "ShippingInfo must not be null");
    this.status = OrderStatus.SHIPPED;
  }

  public void markDelivered() {
    if (this.status != OrderStatus.SHIPPED || this.shippingInfo == null) {
      throw new IllegalStateException("Only SHIPPED orders with shipping info can be marked delivered");
    }
    this.status = OrderStatus.DELIVERED;
  }

  public void cancel() {
    if (!this.status.canCancel()) {
      throw new IllegalStateException("Cannot cancel order in status: " + this.status);
    }
    this.status = OrderStatus.CANCELLED;
  }

  public void setSalesPersonId(String salesPersonId) {
    this.salesPersonId = Objects.requireNonNullElse(salesPersonId, "").trim();
  }

  public void setInternalNotes(String internalNotes) {
    this.internalNotes = Objects.requireNonNullElse(internalNotes, "").trim();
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

  private void requirePending(String action) {
    if (this.status != OrderStatus.PENDING) {
      throw new IllegalStateException("Cannot " + action + " when order status is " + this.status);
    }
  }
}