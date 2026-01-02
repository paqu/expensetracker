package com.pakusoft.expensetracker.controller;

import com.pakusoft.expensetracker.model.Expense;
import com.pakusoft.expensetracker.service.ExpenseService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/expenses")
public class ExpenseController {

  private final ExpenseService expenseService;

  public ExpenseController(ExpenseService expenseService) {
    this.expenseService = expenseService;
  }

  @GetMapping("/{userId}")
  public List<Expense> getExpenses(@PathVariable Long userId) {
    return expenseService.getExpensesForUser(userId);
  }

  @PostMapping("/{userId}")
  public Expense addExpense(@PathVariable Long userId, @RequestBody Expense expense) {
    return expenseService.addExpense(userId, expense);
  }
}


