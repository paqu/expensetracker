package com.pakusoft.expensetracker.model;

import java.time.LocalDateTime;

public class Expense {

  private Long userId;
  private String category;
  private String description;
  private double amount;
  private LocalDateTime time;

  public Expense() {}

  public Expense(Long userId, String category, String description, double amount,
      LocalDateTime time) {
    this.userId = userId;
    this.category = category;
    this.description = description;
    this.amount = amount;
    this.time = time;
  }

  // getters & setters

  public Long getUserId() {
    return userId;
  }

  public void setUserId(Long userId) {
    this.userId = userId;
  }

  public String getCategory() {
    return category;
  }

  public void setCategory(String category) {
    this.category = category;
  }

  public String getDescription() {
    return description;
  }

  public void setDescription(String description) {
    this.description = description;
  }

  public double getAmount() {
    return amount;
  }

  public void setAmount(double amount) {
    this.amount = amount;
  }

  public LocalDateTime getTime() {
    return time;
  }

  public void setTime(LocalDateTime time) {
    this.time = time;
  }
}

