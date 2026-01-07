package com.pakusoft.expensetracker.controller.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public class ExpenseCreateRequest {

  @NotNull(message = "Amount is required")
  @Positive(message = "Amount must be greater than 0")
  private BigDecimal amount;

  @NotBlank(message = "Description is required")
  @Size(max = 255, message = "Description must be at most 255 characters")
  private String description;

  @NotBlank(message = "Category is required")
  @Size(max = 100, message = "Category must be at most 100 characters")
  private String category;

  @NotNull(message = "Time is required")
  @PastOrPresent(message = "Time cannot be in the future")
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


