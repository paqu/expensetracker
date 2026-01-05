package com.pakusoft.expensetracker.mapper;

import com.pakusoft.expensetracker.controller.dto.ExpenseCreateRequest;
import com.pakusoft.expensetracker.controller.dto.ExpenseResponse;
import com.pakusoft.expensetracker.model.Expense;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ExpenseMapper {

  Expense toEntity(ExpenseCreateRequest request);

  ExpenseResponse toResponse(Expense expense);

  List<ExpenseResponse> toResponseList(List<Expense> expenses);
}


