package com.sainadha.expense.service;

import com.sainadha.expense.exception.*;
import com.sainadha.expense.model.*;
import com.sainadha.expense.repository.ExpenseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;

@Service
@RequiredArgsConstructor
public class ExpenseService {

    private final ExpenseRepository expenseRepository;
    private final CategoryService categoryService;

    public Expense addExpense(Expense expense, Long categoryId) {
        if (categoryId != null) {
            Category category = categoryService.getCategoryById(categoryId);
            expense.setCategory(category);
        }
        if (expense.getExpenseDate() == null) expense.setExpenseDate(LocalDate.now());
        return expenseRepository.save(expense);
    }

    public List<Expense> getAllExpenses() { return expenseRepository.findAll(); }

    public Expense getExpenseById(Long id) {
        return expenseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Expense not found with id: " + id));
    }

    public List<Expense> getExpensesByCategory(Long categoryId) {
        return expenseRepository.findByCategoryId(categoryId);
    }

    public List<Expense> getExpensesByDateRange(LocalDate start, LocalDate end) {
        return expenseRepository.findByExpenseDateBetween(start, end);
    }

    public List<Expense> getExpensesByMonth(int year, int month) {
        return expenseRepository.findByYearAndMonth(year, month);
    }

    public Map<String, Object> getMonthlySummary(int year, int month) {
        BigDecimal total = expenseRepository.sumByYearAndMonth(year, month);
        List<Expense> expenses = expenseRepository.findByYearAndMonth(year, month);
        Map<String, Object> summary = new LinkedHashMap<>();
        summary.put("year", year);
        summary.put("month", month);
        summary.put("totalExpenses", total != null ? total : BigDecimal.ZERO);
        summary.put("numberOfTransactions", expenses.size());
        return summary;
    }

    public Expense updateExpense(Long id, Expense updated, Long categoryId) {
        Expense expense = getExpenseById(id);
        expense.setDescription(updated.getDescription());
        expense.setAmount(updated.getAmount());
        expense.setExpenseDate(updated.getExpenseDate());
        expense.setPaymentMethod(updated.getPaymentMethod());
        expense.setNotes(updated.getNotes());
        if (categoryId != null) expense.setCategory(categoryService.getCategoryById(categoryId));
        return expenseRepository.save(expense);
    }

    public void deleteExpense(Long id) {
        expenseRepository.delete(getExpenseById(id));
    }
}
