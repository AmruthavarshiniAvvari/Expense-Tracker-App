
package com.ammu.expensetracker.service;

import com.ammu.expensetracker.dto.ExpenseSummary;
import com.ammu.expensetracker.entity.Expense;
import com.ammu.expensetracker.entity.User;
import com.ammu.expensetracker.repository.ExpenseRepository;
import com.ammu.expensetracker.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExpenseService {

    private final ExpenseRepository expenseRepository;
    private final UserRepository userRepository;

    public ExpenseService(ExpenseRepository expenseRepository,
                          UserRepository userRepository) {
        this.expenseRepository = expenseRepository;
        this.userRepository = userRepository;
    }

    // ADD EXPENSE
    public Expense addExpense(Expense expense, String username) {

        User user = userRepository.findByUsername(username);

        if (user == null) {
            throw new RuntimeException("User not found");
        }

        expense.setId(null);
        expense.setUser(user);

        return expenseRepository.save(expense);
    }

    // GET LOGGED-IN USER'S EXPENSES
    public List<Expense> getExpensesByUsername(String username) {
        return expenseRepository.findByUserUsername(username);
    }

    // ADMIN - ALL EXPENSES
    public List<Expense> getAllExpenses() {
        return expenseRepository.findAll();
    }

    // DELETE OWN EXPENSE
    public void deleteExpense(Long id, String username) {

        Expense expense = expenseRepository
                .findByIdAndUserUsername(id, username)
                .orElseThrow(() ->
                        new RuntimeException("Expense not found"));

        expenseRepository.delete(expense);
    }

    // UPDATE OWN EXPENSE
    public Expense updateExpense(Long id,
                                 Expense updatedExpense,
                                 String username) {

        Expense expense = expenseRepository
                .findByIdAndUserUsername(id, username)
                .orElseThrow(() ->
                        new RuntimeException("Expense not found"));

        expense.setTitle(updatedExpense.getTitle());
        expense.setAmount(updatedExpense.getAmount());
        expense.setCategory(updatedExpense.getCategory());
        expense.setType(updatedExpense.getType());
        expense.setDate(updatedExpense.getDate());

        return expenseRepository.save(expense);
    }

    // CATEGORY FILTER - USER SPECIFIC
    public List<Expense> getExpensesByCategory(
            String category, String username) {

        return expenseRepository
                .findByUserUsernameAndCategory(username, category);
    }

    // SUMMARY - USER SPECIFIC
    public ExpenseSummary getSummary(String username) {

        List<Expense> expenses =
                expenseRepository.findByUserUsername(username);

        double income = 0;
        double expenseTotal = 0;

        for (Expense e : expenses) {

            if ("INCOME".equalsIgnoreCase(e.getType())) {
                income += e.getAmount();
            } else {
                expenseTotal += e.getAmount();
            }
        }

        double balance = income - expenseTotal;

        return new ExpenseSummary(income, expenseTotal, balance);
    }
}
