package com.Expenses.ExpenseTracker.Repository;

import com.Expenses.ExpenseTracker.Entity.Expense;
import com.Expenses.ExpenseTracker.DTOs.ExpenseDto;

import java.util.List;

public interface ExpenseService {


    Expense postExpense(ExpenseDto expenseDto);

    List<Expense> getAllExpenses();

    Expense getExpenseById(Long id);

    Expense updateExpense(Long id, ExpenseDto expenseDto);

    void deleteExpense(Long id);

    }
