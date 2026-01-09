package com.pakusoft.expensetracker.controller;


import jakarta.validation.Valid;

import com.pakusoft.expensetracker.controller.dto.ExpenseCreateRequest;
import com.pakusoft.expensetracker.controller.dto.ExpenseResponse;
import com.pakusoft.expensetracker.mapper.ExpenseMapper;
import com.pakusoft.expensetracker.model.Expense;
import com.pakusoft.expensetracker.service.ExpenseService;
import org.springframework.web.bind.annotation.*;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;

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
  public Page<ExpenseResponse> getExpenses(@PathVariable Long userId,
      @PageableDefault(size = 10, sort = "time") Pageable pageable) {
    return expenseService.getExpensesForUser(userId, pageable).map(expenseMapper::toResponse);
  }

  @GetMapping("/{userId}/{expenseId}")
  public ExpenseResponse getExpense(@PathVariable Long userId, @PathVariable Long expenseId) {
    Expense expense = expenseService.getExpense(userId, expenseId);
    return expenseMapper.toResponse(expense);
  }

  @PutMapping("/{userId}/{expenseId}")
  public ExpenseResponse updateExpense(@PathVariable Long userId, @PathVariable Long expenseId,
      @Valid @RequestBody ExpenseCreateRequest request) {
    Expense updated = expenseMapper.toEntity(request);
    Expense saved = expenseService.updateExpense(userId, expenseId, updated);
    return expenseMapper.toResponse(saved);
  }

  @DeleteMapping("/{userId}/{expenseId}")
  public void deleteExpense(@PathVariable Long userId, @PathVariable Long expenseId) {
    expenseService.deleteExpense(userId, expenseId);
  }
}


