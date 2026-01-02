package com.pakusoft.expensetracker.repository;

import com.pakusoft.expensetracker.model.Expense;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Repository
public class ExpenseRepository {

  private final List<Expense> expenses = new ArrayList<>();

  public Expense save(Expense expense) {
    expenses.add(expense);
    return expense;
  }

  public List<Expense> findByUserId(Long userId) {
    return expenses.stream().filter(e -> e.getUserId().equals(userId)).collect(Collectors.toList());
  }
}

