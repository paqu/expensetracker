package com.pakusoft.expensetracker.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record ExpenseResponse(Long id, BigDecimal amount, String description, String category,
    LocalDateTime time) {
}

