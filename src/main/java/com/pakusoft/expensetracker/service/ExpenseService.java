package com.pakusoft.expensetracker.service;

import org.springframework.transaction.annotation.Transactional;
import com.pakusoft.expensetracker.model.Expense;
import com.pakusoft.expensetracker.repository.ExpenseRepository;
import org.springframework.stereotype.Service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Service
public class ExpenseService {

  private final ExpenseRepository expenseRepository;

  public ExpenseService(ExpenseRepository expenseRepository) {
    this.expenseRepository = expenseRepository;
  }

  @Transactional
  public Expense addExpense(Long userId, Expense expense) {
    expense.setUserId(userId);
    return expenseRepository.save(expense);
  }

  public Page<Expense> getExpensesForUser(Long userId, Pageable pageable) {
    return expenseRepository.findByUserId(userId, pageable);
  }
}


