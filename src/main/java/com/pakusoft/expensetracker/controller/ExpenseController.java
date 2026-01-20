package com.pakusoft.expensetracker.controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import com.pakusoft.expensetracker.dto.ExpenseCreateRequest;
import com.pakusoft.expensetracker.dto.ExpenseResponse;
import com.pakusoft.expensetracker.dto.MonthlyExpenseSummary;
import com.pakusoft.expensetracker.mapper.ExpenseMapper;
import com.pakusoft.expensetracker.model.Expense;
import com.pakusoft.expensetracker.service.ExpenseService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

@RestController
@RequestMapping("/api/expenses")
@Tag(name = "Expenses", description = "Expense management API")
public class ExpenseController {

  private final ExpenseService expenseService;
  private final ExpenseMapper expenseMapper;

  public ExpenseController(ExpenseService expenseService, ExpenseMapper expenseMapper) {
    this.expenseService = expenseService;
    this.expenseMapper = expenseMapper;
  }

  @PostMapping("/{userId}")
  @Operation(summary = "Add new expense",
      description = "Creates a new expense for the specified user")
  @ApiResponses(value = {
      @ApiResponse(responseCode = "201", description = "Expense created successfully",
          content = @Content(schema = @Schema(implementation = ExpenseResponse.class))),
      @ApiResponse(responseCode = "400", description = "Invalid input data"),
      @ApiResponse(responseCode = "404", description = "User not found")})
  public ResponseEntity<ExpenseResponse> addExpense(
      @Parameter(description = "User ID", required = true) @PathVariable Long userId,
      @Valid @RequestBody ExpenseCreateRequest request) {
    Expense expense = expenseMapper.toEntity(request);
    Expense saved = expenseService.addExpense(userId, expense);
    return ResponseEntity.status(HttpStatus.CREATED).body(expenseMapper.toResponse(saved));
  }

  @GetMapping("/{userId}")
  @Operation(summary = "Get user expenses",
      description = "Returns paginated list of expenses for the specified user")
  @ApiResponses(value = {
      @ApiResponse(responseCode = "200", description = "List of expenses",
          content = @Content(schema = @Schema(implementation = Page.class))),
      @ApiResponse(responseCode = "404", description = "User not found")})
  public ResponseEntity<Page<ExpenseResponse>> getExpenses(
      @Parameter(description = "User ID", required = true) @PathVariable Long userId,
      @Parameter(description = "Pagination parameters") @PageableDefault(size = 10,
          sort = "time") Pageable pageable) {
    Page<ExpenseResponse> expenses =
        expenseService.getExpensesForUser(userId, pageable).map(expenseMapper::toResponse);
    return ResponseEntity.ok(expenses);
  }

  @GetMapping("/{userId}/{expenseId}")
  @Operation(summary = "Get single expense",
      description = "Returns details of a specific user expense")
  @ApiResponses(value = {
      @ApiResponse(responseCode = "200", description = "Expense details",
          content = @Content(schema = @Schema(implementation = ExpenseResponse.class))),
      @ApiResponse(responseCode = "404", description = "Expense or user not found")})
  public ResponseEntity<ExpenseResponse> getExpense(
      @Parameter(description = "User ID", required = true) @PathVariable Long userId,
      @Parameter(description = "Expense ID", required = true) @PathVariable Long expenseId) {
    Expense expense = expenseService.getExpense(userId, expenseId);
    return ResponseEntity.ok(expenseMapper.toResponse(expense));
  }

  @PutMapping("/{userId}/{expenseId}")
  @Operation(summary = "Update expense", description = "Modifies an existing user expense")
  @ApiResponses(value = {
      @ApiResponse(responseCode = "200", description = "Expense updated successfully",
          content = @Content(schema = @Schema(implementation = ExpenseResponse.class))),
      @ApiResponse(responseCode = "400", description = "Invalid input data"),
      @ApiResponse(responseCode = "404", description = "Expense or user not found")})
  public ResponseEntity<ExpenseResponse> updateExpense(
      @Parameter(description = "User ID", required = true) @PathVariable Long userId,
      @Parameter(description = "Expense ID", required = true) @PathVariable Long expenseId,
      @Valid @RequestBody ExpenseCreateRequest request) {
    Expense updated = expenseMapper.toEntity(request);
    Expense saved = expenseService.updateExpense(userId, expenseId, updated);
    return ResponseEntity.ok(expenseMapper.toResponse(saved));
  }

  @DeleteMapping("/{userId}/{expenseId}")
  @Operation(summary = "Delete expense", description = "Deletes a specific user expense")
  @ApiResponses(
      value = {@ApiResponse(responseCode = "204", description = "Expense deleted successfully"),
          @ApiResponse(responseCode = "404", description = "Expense or user not found")})
  public ResponseEntity<Void> deleteExpense(
      @Parameter(description = "User ID", required = true) @PathVariable Long userId,
      @Parameter(description = "Expense ID", required = true) @PathVariable Long expenseId) {
    expenseService.deleteExpense(userId, expenseId);
    return ResponseEntity.noContent().build();
  }

  @GetMapping("/{userId}/summary")
  @Operation(summary = "Get monthly summary",
      description = "Returns expense summary for the specified month and year")
  @ApiResponses(value = {
      @ApiResponse(responseCode = "200", description = "Monthly expense summary",
          content = @Content(schema = @Schema(implementation = MonthlyExpenseSummary.class))),
      @ApiResponse(responseCode = "404", description = "User not found")})
  public ResponseEntity<MonthlyExpenseSummary> getMonthlySummary(
      @Parameter(description = "User ID", required = true) @PathVariable Long userId,
      @Parameter(description = "Year (e.g. 2024)", required = true) @RequestParam int year,
      @Parameter(description = "Month (1-12)",
          required = true) @RequestParam @Min(1) @Max(12) int month) {
    MonthlyExpenseSummary summary = expenseService.getMonthlySummary(userId, year, month);
    return ResponseEntity.ok(summary);
  }
}

