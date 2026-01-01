package com.pakusoft.expensetracker.controller;

import com.pakusoft.expensetracker.model.Expense;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/expenses")
public class ExpenseController {

  private final List<Expense> expenses = new ArrayList<>();

  @GetMapping("/{userId}")
  public List<Expense> getExpenses(@PathVariable Long userId) {
    return expenses.stream().filter(e -> e.getUserId().equals(userId)).collect(Collectors.toList());
  }

  @PostMapping("/{userId}")
  public Expense addExpense(@PathVariable Long userId, @RequestBody Expense expense) {
    expense.setUserId(userId);

    if (expense.getTime() == null) {
      expense.setTime(LocalDateTime.now());
    }

    expenses.add(expense);
    return expense;
  }
}

