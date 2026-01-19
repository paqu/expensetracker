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
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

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
    LocalDateTime startDate = LocalDateTime.of(year, month, 1, 0, 0);
    LocalDateTime endDate = startDate.plusMonths(1);

    List<Expense> expenses =
        expenseRepository.findByUserIdAndTimeBetween(userId, startDate, endDate);

    return calculateSummary(expenses, year, month);
  }

  private MonthlyExpenseSummary calculateSummary(List<Expense> expenses, int year, int month) {
    if (expenses.isEmpty()) {
      return new MonthlyExpenseSummary(year, month, BigDecimal.ZERO, 0L, Map.of(), BigDecimal.ZERO);
    }

    BigDecimal totalAmount =
        expenses.stream().map(Expense::getAmount).reduce(BigDecimal.ZERO, BigDecimal::add);

    Long expenseCount = (long) expenses.size();

    BigDecimal averageExpense =
        totalAmount.divide(BigDecimal.valueOf(expenseCount), 2, RoundingMode.HALF_UP);

    Map<String, BigDecimal> byCategory = expenses.stream()
        .collect(Collectors.groupingBy(
            expense -> expense.getCategory() != null ? expense.getCategory() : "Uncategorized",
            Collectors.reducing(BigDecimal.ZERO, Expense::getAmount, BigDecimal::add)));

    return new MonthlyExpenseSummary(year, month, totalAmount, expenseCount, byCategory,
        averageExpense);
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


