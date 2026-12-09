
package com.ammu.expensetracker.controller;

import com.ammu.expensetracker.dto.ExpenseSummary;
import com.ammu.expensetracker.entity.Expense;
import com.ammu.expensetracker.service.ExpenseService;

import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/expenses")
public class ExpenseController {

    private final ExpenseService expenseService;

    public ExpenseController(ExpenseService expenseService) {
        this.expenseService = expenseService;
    }

    // ADD EXPENSE
    @PostMapping
    public Expense addExpense(
            @RequestBody Expense expense,
            Principal principal) {

        return expenseService.addExpense(
                expense, principal.getName());
    }

    // GET OWN EXPENSES
    @GetMapping("/user")
    public List<Expense> getUserExpenses(Principal principal) {

        return expenseService.getExpensesByUsername(
                principal.getName());
    }

    // ADMIN - ALL EXPENSES
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/admin")
    public List<Expense> getAdminExpenses() {
        return expenseService.getAllExpenses();
    }

    // DELETE OWN EXPENSE
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteExpense(
            @PathVariable Long id,
            Principal principal) {

        expenseService.deleteExpense(id, principal.getName());
    }

    // UPDATE OWN EXPENSE
    @PutMapping("/{id}")
    public Expense updateExpense(
            @PathVariable Long id,
            @RequestBody Expense expense,
            Principal principal) {

        return expenseService.updateExpense(
                id, expense, principal.getName());
    }

    // CATEGORY FILTER
    @GetMapping("/category/{category}")
    public List<Expense> getByCategory(
            @PathVariable String category,
            Principal principal) {

        return expenseService.getExpensesByCategory(
                category, principal.getName());
    }

    // SUMMARY
    @GetMapping("/summary")
    public ExpenseSummary getSummary(Principal principal) {

        return expenseService.getSummary(principal.getName());
    }
}
