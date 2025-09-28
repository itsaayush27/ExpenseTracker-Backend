package com.Expenses.ExpenseTracker.Controller;


import com.Expenses.ExpenseTracker.Entity.Expense;
import com.Expenses.ExpenseTracker.DTOs.ExpenseDto;
import com.Expenses.ExpenseTracker.Repository.ExpenseService;
import jakarta.persistence.EntityNotFoundException;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/expense")
@AllArgsConstructor
@NoArgsConstructor
@CrossOrigin("*")

public class ExpenseController {

    @Autowired
    ExpenseService expenseService;


    @PostMapping("/api/expense")
    public ResponseEntity<?> postExpense(@RequestBody ExpenseDto dto){
        Expense createdExpense = expenseService.postExpense(dto);
        if(createdExpense != null) {

            return ResponseEntity.status(HttpStatus.CREATED).body(createdExpense);

        }else{
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    @GetMapping("/all")
    public ResponseEntity<?> getAllExpenses(){
        return ResponseEntity.ok(expenseService.getAllExpenses());

    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getExpensesById(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(expenseService.getExpenseById(id));
        }catch (EntityNotFoundException ex){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
        }catch (Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Something went wrong");
        }

    }


    @PutMapping("/{id}")
    public ResponseEntity<?> updateExpense(@PathVariable Long id, @RequestBody ExpenseDto dto){
        try{
            return ResponseEntity.ok(expenseService.updateExpense(id, dto));

        }catch(EntityNotFoundException ex){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
        } catch(Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Something went wrong!!");

        }
    }

    @DeleteMapping("/{id}")
    public  ResponseEntity<?> deleteExpenses(@PathVariable Long id){
        try{
            expenseService.deleteExpense(id);
            return ResponseEntity.ok(null);
        }catch (EntityNotFoundException ex){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
        }catch(Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("something went wrong!!!");
        }
    }
}
