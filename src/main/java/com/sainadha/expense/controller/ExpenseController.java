package com.sainadha.expense.controller;

import com.sainadha.expense.model.Expense;
import com.sainadha.expense.service.ExpenseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.*;

@RestController
@RequestMapping("/api/expenses")
@RequiredArgsConstructor
public class ExpenseController {
    private final ExpenseService expenseService;

    @PostMapping
    public ResponseEntity<Expense> add(@Valid @RequestBody Expense expense,
                                       @RequestParam(required = false) Long categoryId) {
        return new ResponseEntity<>(expenseService.addExpense(expense, categoryId), HttpStatus.CREATED);
    }
    @GetMapping
    public ResponseEntity<List<Expense>> getAll() { return ResponseEntity.ok(expenseService.getAllExpenses()); }
    @GetMapping("/{id}")
    public ResponseEntity<Expense> getById(@PathVariable Long id) { return ResponseEntity.ok(expenseService.getExpenseById(id)); }
    @GetMapping("/category/{categoryId}")
    public ResponseEntity<List<Expense>> byCategory(@PathVariable Long categoryId) { return ResponseEntity.ok(expenseService.getExpensesByCategory(categoryId)); }
    @GetMapping("/range")
    public ResponseEntity<List<Expense>> byRange(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate start,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate end) {
        return ResponseEntity.ok(expenseService.getExpensesByDateRange(start, end));
    }
    @GetMapping("/monthly")
    public ResponseEntity<List<Expense>> byMonth(@RequestParam int year, @RequestParam int month) {
        return ResponseEntity.ok(expenseService.getExpensesByMonth(year, month));
    }
    @GetMapping("/summary")
    public ResponseEntity<Map<String, Object>> summary(@RequestParam int year, @RequestParam int month) {
        return ResponseEntity.ok(expenseService.getMonthlySummary(year, month));
    }
    @PutMapping("/{id}")
    public ResponseEntity<Expense> update(@PathVariable Long id, @Valid @RequestBody Expense expense,
                                          @RequestParam(required = false) Long categoryId) {
        return ResponseEntity.ok(expenseService.updateExpense(id, expense, categoryId));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) { expenseService.deleteExpense(id); return ResponseEntity.noContent().build(); }
}
