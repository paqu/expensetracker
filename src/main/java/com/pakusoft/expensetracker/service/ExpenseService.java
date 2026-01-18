package com.pakusoft.expensetracker.service;

import com.pakusoft.expensetracker.model.Expense;
import com.pakusoft.expensetracker.repository.ExpenseRepository;
import com.pakusoft.expensetracker.dto.MonthlyExpenseSummary;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.pakusoft.expensetracker.exception.ResourceNotFoundException;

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

  public Expense getExpense(Long userId, Long expenseId) {
    Expense expense = expenseRepository.findById(expenseId).orElseThrow(
        () -> new ResourceNotFoundException("Expense with id " + expenseId + " not found"));

    validateOwnership(userId, expense);
    return expense;
  }

  @Transactional
  public Expense updateExpense(Long userId, Long expenseId, Expense updated) {
    Expense existing = getExpense(userId, expenseId);

    existing.setAmount(updated.getAmount());
    existing.setCategory(updated.getCategory());
    existing.setDescription(updated.getDescription());
    existing.setTime(updated.getTime());

    return expenseRepository.save(existing);
  }

  public MonthlyExpenseSummary getMonthlySummary(Long userId, int year, int month) {
    MonthlyExpenseSummary summary = new MonthlyExpenseSummary();
    /* todo */
    return summary;
  }



  @Transactional
  public void deleteExpense(Long userId, Long expenseId) {
    Expense expense = getExpense(userId, expenseId);
    expenseRepository.delete(expense);
  }

  // SECURITY GUARD
  private void validateOwnership(Long userId, Expense expense) {
    if (!expense.getUserId().equals(userId)) {
      throw new EntityNotFoundException("Expense not found");
      // don't say "forbidden" - prevents user-enumeration
    }
  }

}


