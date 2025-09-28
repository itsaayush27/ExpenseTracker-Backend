package com.Expenses.ExpenseTracker.DTOs;


import com.Expenses.ExpenseTracker.Entity.Expense;
import com.Expenses.ExpenseTracker.Entity.Income;
import lombok.Data;

import java.util.List;

@Data
public class GraphDto {

    private List<Expense> expenseList;

    private List<Income> incomeList;

}
