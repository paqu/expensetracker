package com.pakusoft.expensetracker.controller;


import jakarta.validation.Valid;

import com.pakusoft.expensetracker.controller.dto.ExpenseCreateRequest;
import com.pakusoft.expensetracker.controller.dto.ExpenseResponse;
import com.pakusoft.expensetracker.mapper.ExpenseMapper;
import com.pakusoft.expensetracker.model.Expense;
import com.pakusoft.expensetracker.service.ExpenseService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/expenses")
public class ExpenseController {

  private final ExpenseService expenseService;
  private final ExpenseMapper expenseMapper;

  public ExpenseController(ExpenseService expenseService, ExpenseMapper expenseMapper) {
    this.expenseService = expenseService;
    this.expenseMapper = expenseMapper;
  }

  @PostMapping("/{userId}")
  public ExpenseResponse addExpense(@PathVariable Long userId,
      @Valid @RequestBody ExpenseCreateRequest request) {
    Expense expense = expenseMapper.toEntity(request);
    Expense saved = expenseService.addExpense(userId, expense);
    return expenseMapper.toResponse(saved);
  }

  @GetMapping("/{userId}")
  public List<ExpenseResponse> getExpenses(@PathVariable Long userId) {
    return expenseMapper.toResponseList(expenseService.getExpensesForUser(userId));
  }
}

