package com.Expenses.ExpenseTracker.Repository;

import com.Expenses.ExpenseTracker.DTOs.IncomeDto;
import com.Expenses.ExpenseTracker.Entity.Income;

import java.util.List;

public interface IncomeService {


    Income postIncome(IncomeDto incomeDto);

    List<IncomeDto> getAllIncomes();

    Income updateIncome(Long id, IncomeDto incomeDto);

    IncomeDto getIncomeById(Long id);

    void deleteExpense(Long id);

}
