package com.pakusoft.expensetracker.repository;

import com.pakusoft.expensetracker.model.Expense;
import org.springframework.data.jpa.repository.JpaRepository;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {

  Page<Expense> findByUserId(Long userId, Pageable pageable);
}


