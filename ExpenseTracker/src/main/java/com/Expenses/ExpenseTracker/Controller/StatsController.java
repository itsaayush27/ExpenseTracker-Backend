package com.Expenses.ExpenseTracker.Controller;


import com.Expenses.ExpenseTracker.DTOs.GraphDto;
import com.Expenses.ExpenseTracker.Stats.StatsService;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/stats")
@AllArgsConstructor
@CrossOrigin("*")
public class StatsController {

    @Autowired
 private final StatsService statsService;

    @GetMapping("/chart")
    public ResponseEntity<GraphDto> getChartDetails(){
       return ResponseEntity.ok(statsService.getChartData());
    }

    @GetMapping
    public ResponseEntity<?> getStats(){
        return ResponseEntity.ok(statsService.getStats());
    }
}
