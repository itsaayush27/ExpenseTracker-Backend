package com.Expenses.ExpenseTracker.Stats;

import com.Expenses.ExpenseTracker.DTOs.GraphDto;
import com.Expenses.ExpenseTracker.DTOs.StatsDto;

public interface StatsService {
    GraphDto getChartData();

    StatsDto getStats();
}
