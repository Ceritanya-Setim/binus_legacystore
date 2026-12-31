package com.binus.legacystore.enums;

public enum LogLevel {
  DEBUG(0, "DEBUG"),
  INFO(1, "INFO"),
  WARN(2, "WARN"),
  ERROR(3, "ERROR");

  private final int code;
  private final String label;

  LogLevel(int code, String label) {
    this.code = code;
    this.label = label;
  }

  public int getCode() {
    return this.code;
  }

  public String getLabel() {
    return this.label;
  }

  public static LogLevel fromCode(int code) {
    for (LogLevel level : values()) {
      if (level.code == code) {
        return level;
      }
    }

    throw new IllegalArgumentException("Log Level not valid for code: " + code);
  }

}
