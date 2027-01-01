package com.binus.legacystore.utils;

public class BaseNotifier {

  private long deliveryDelayMs;

  public void notifyRecipient(String recipient, String content) {
    System.out.println("Notification to " + recipient + ": " + content);
  }

  public boolean sendThroughChannel(String channel, String message) {
    System.out.println("Sending via " + channel + ": " + message);
    return true;
  }

  public void scheduleDelivery(long delayMs) {
    if (delayMs <= 0) {
      throw new IllegalArgumentException("DelayMs must be more than 0 second");
    }
    this.deliveryDelayMs = delayMs;
  }

  public boolean isScheduled() {
    return deliveryDelayMs > 0;
  }
}