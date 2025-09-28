package com.Expenses.ExpenseTracker.Stats;

import com.Expenses.ExpenseTracker.DTOs.GraphDto;
import com.Expenses.ExpenseTracker.DTOs.StatsDto;
import com.Expenses.ExpenseTracker.Entity.Expense;
import com.Expenses.ExpenseTracker.Entity.Income;
import com.Expenses.ExpenseTracker.Repository.ExpenseRepository;
import com.Expenses.ExpenseTracker.Repository.IncomeRepository;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.OptionalDouble;

@Service
@AllArgsConstructor

public class StatsServiceImpl implements StatsService {

    private final IncomeRepository incomeRepository;

    private  final ExpenseRepository expenseRepository;

    public GraphDto getChartData(){
        LocalDate endDate = LocalDate.now();
        LocalDate startDate = endDate.minusDays(30);

        GraphDto graphDto = new GraphDto();
        graphDto.setExpenseList(expenseRepository.findByDateBetween(startDate, endDate));
        graphDto.setIncomeList(incomeRepository.findByDateBetween(startDate, endDate));

return graphDto;
    }

    public StatsDto getStats() {
        Double totalIncome = incomeRepository.sumAllAmount();
        Double totalExpense = expenseRepository.sumALLAmount();

        Optional<Income> optionalIncome = incomeRepository.findFirstByOrderByDateDesc();
        Optional<Expense> optionalExpense = expenseRepository.findFirstByOrderByDateDesc();


        StatsDto statsDto = new StatsDto();
        statsDto.setExpense(totalExpense);
        statsDto.setIncome(totalIncome);

        optionalIncome.ifPresent(statsDto::setLatestIncome);
        optionalExpense.ifPresent(statsDto::setLatestExpense);


        statsDto.setBalance((totalIncome-totalExpense));

        List<Income> incomeList = incomeRepository.findAll();
        List<Expense> expenseList = expenseRepository.findAll();

        OptionalDouble minIncome = incomeList.stream().mapToDouble(Income::getAmount).min();
        OptionalDouble maxIncome = incomeList.stream().mapToDouble(Income::getAmount).max();

        OptionalDouble minExpense = expenseList.stream().mapToDouble(Expense::getAmount).min();
        OptionalDouble maxExpense = expenseList.stream().mapToDouble(Expense::getAmount).max();

        statsDto.setMaxExpense(maxExpense.isPresent() ? maxExpense.getAsDouble() : null);
        statsDto.setMinExpense(minExpense.isPresent() ? minExpense.getAsDouble() :null );


        statsDto.setMinIncome(minIncome.isPresent() ? minIncome.getAsDouble() : null);
        statsDto.setMaxIncome(maxIncome.isPresent() ? maxIncome.getAsDouble() :null );

        return statsDto;

    }
}
