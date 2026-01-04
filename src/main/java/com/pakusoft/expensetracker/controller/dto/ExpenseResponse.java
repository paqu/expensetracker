package com.pakusoft.expensetracker.controller.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class ExpenseResponse {

  private Long id;
  private BigDecimal amount;
  private String description;
  private LocalDateTime time;
  private String category;

  public ExpenseResponse() {}

  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public BigDecimal getAmount() {
    return amount;
  }

  public void setAmount(BigDecimal amount) {
    this.amount = amount;
  }

  public String getDescription() {
    return description;
  }

  public void setDescription(String description) {
    this.description = description;
  }

  public String getCategory() {
    return category;
  }

  public void setCategory(String category) {
    this.category = category;
  }

  public LocalDateTime getTime() {
    return time;
  }

  public void setTime(LocalDateTime time) {
    this.time = time;
  }
}

