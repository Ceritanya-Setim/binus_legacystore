package com.binus.legacystore.utils;

import java.util.Objects;

import com.binus.legacystore.enums.LogLevel;

public class Logger {
  private String prefix = "[LOG]";

  public Logger(String prefix) {
    this.prefix = prefix;
  }

  public void log(String message) {
    System.out.println(prefix + " " + Objects.requireNonNullElse(message, ""));
  }

  public void logWithLevel(LogLevel level, String message) {
    Objects.requireNonNull(level, "LogLevel must not be null");
    System.out.println(prefix + "[L" + level.getLabel() + "] " + Objects.requireNonNullElse(message, ""));
  }

  public void debug(String message) {
    logWithLevel(LogLevel.DEBUG, message);
  }

  public void warn(String message) {
    logWithLevel(LogLevel.WARN, message);
  }

  public void error(String message) {
    logWithLevel(LogLevel.ERROR, message);
  }

}