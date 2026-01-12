package com.pakusoft.expensetracker.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public record ExpenseCreateRequest(

    @NotNull(message = "Amount is required") @Positive(
        message = "Amount must be greater than 0") BigDecimal amount,

    @NotBlank(message = "Description is required") @Size(max = 255,
        message = "Description must be at most 255 characters") String description,

    @NotBlank(message = "Category is required") @Size(max = 100,
        message = "Category must be at most 100 characters") String category,

    @NotNull(message = "Time is required") @PastOrPresent(
        message = "Time cannot be in the future") LocalDateTime time) {
}


