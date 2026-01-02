package com.pakusoft.expensetracker.service;

import com.pakusoft.expensetracker.model.Expense;
import com.pakusoft.expensetracker.repository.ExpenseRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ExpenseService {

  private final ExpenseRepository expenseRepository;

  public ExpenseService(ExpenseRepository expenseRepository) {
    this.expenseRepository = expenseRepository;
  }

  public List<Expense> getExpensesForUser(Long userId) {
    return expenseRepository.findByUserId(userId);
  }

  public Expense addExpense(Long userId, Expense expense) {
    expense.setUserId(userId);

    if (expense.getTime() == null) {
      expense.setTime(LocalDateTime.now());
    }

    return expenseRepository.save(expense);
  }
}

