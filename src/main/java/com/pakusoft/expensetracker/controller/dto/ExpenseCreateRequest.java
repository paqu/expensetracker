package com.pakusoft.expensetracker.controller.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class ExpenseCreateRequest {

  private BigDecimal amount;
  private String description;
  private String category;
  private LocalDateTime time;

  public ExpenseCreateRequest() {}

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

  public void setCategory(String category) {
    this.category = category;
  }

  public String getCategory() {
    return category;
  }

  public LocalDateTime getTime() {
    return time;
  }

  public void setTime(LocalDateTime time) {
    this.time = time;
  }

}

