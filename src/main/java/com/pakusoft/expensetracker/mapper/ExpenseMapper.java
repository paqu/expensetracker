package com.pakusoft.expensetracker.mapper;

import com.pakusoft.expensetracker.dto.ExpenseCreateRequest;
import com.pakusoft.expensetracker.dto.ExpenseResponse;
import com.pakusoft.expensetracker.model.Expense;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ExpenseMapper {

  Expense toEntity(ExpenseCreateRequest request);

  ExpenseResponse toResponse(Expense expense);

  List<ExpenseResponse> toResponseList(List<Expense> expenses);
}


