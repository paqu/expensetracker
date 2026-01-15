package com.pakusoft.expensetracker.dto;

import java.math.BigDecimal;
import java.util.Map;

public record MonthlyExpenseSummary(int year, int month, BigDecimal totalAmount, Long expenseCount,
    Map<String, BigDecimal> byCategory, BigDecimal averageExpense) {
}
