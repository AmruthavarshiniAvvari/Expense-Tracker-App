
package com.ammu.expensetracker.controller;

import com.ammu.expensetracker.entity.Expense;
import com.ammu.expensetracker.service.ExpenseService;
import com.ammu.expensetracker.dto.ExpenseSummary;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;

class ExpenseControllerTest {

    @Mock
    private ExpenseService expenseService;

    @InjectMocks
    private ExpenseController expenseController;

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        mockMvc = MockMvcBuilders
                .standaloneSetup(expenseController)
                .build();
    }

    @Test
    void testGetUserExpenses() throws Exception {

        Expense expense = new Expense();
        expense.setTitle("Food");
        expense.setAmount(250.0);
        expense.setCategory("Food");
        expense.setType("EXPENSE");

        when(expenseService.getExpensesByUsername("jwtuser"))
                .thenReturn(List.of(expense));

        mockMvc.perform(get("/expenses/user")
                        .principal(() -> "jwtuser"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].title").value("Food"))
                .andExpect(jsonPath("$[0].amount").value(250.0));

        verify(expenseService, times(1))
                .getExpensesByUsername("jwtuser");
    }

    @Test
    void testAddExpense() throws Exception {

        Expense expense = new Expense();
        expense.setId(1L);
        expense.setTitle("Food");
        expense.setAmount(250.0);
        expense.setCategory("Food");
        expense.setType("EXPENSE");

        when(expenseService.addExpense(
                any(Expense.class), eq("jwtuser")))
                .thenReturn(expense);

        mockMvc.perform(
                        org.springframework.test.web.servlet.request.MockMvcRequestBuilders
                                .post("/expenses")
                                .principal(() -> "jwtuser")
                                .contentType(
                                        org.springframework.http.MediaType.APPLICATION_JSON)
                                .content("""
                            {
                                "title": "Food",
                                "amount": 250.0,
                                "category": "Food",
                                "type": "EXPENSE"
                            }
                            """)
                )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.title").value("Food"))
                .andExpect(jsonPath("$.amount").value(250.0));

        verify(expenseService, times(1))
                .addExpense(any(Expense.class), eq("jwtuser"));
    }

    @Test
    void testUpdateExpense() throws Exception {

        Expense updatedExpense = new Expense();
        updatedExpense.setId(1L);
        updatedExpense.setTitle("Updated Food");
        updatedExpense.setAmount(500.0);
        updatedExpense.setCategory("Food");
        updatedExpense.setType("EXPENSE");

        when(expenseService.updateExpense(
                eq(1L), any(Expense.class), eq("jwtuser")))
                .thenReturn(updatedExpense);

        mockMvc.perform(
                        org.springframework.test.web.servlet.request.MockMvcRequestBuilders
                                .put("/expenses/1")
                                .principal(() -> "jwtuser")
                                .contentType(
                                        org.springframework.http.MediaType.APPLICATION_JSON)
                                .content("""
                            {
                                "title": "Updated Food",
                                "amount": 500.0,
                                "category": "Food",
                                "type": "EXPENSE"
                            }
                            """)
                )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Updated Food"))
                .andExpect(jsonPath("$.amount").value(500.0));

        verify(expenseService, times(1))
                .updateExpense(eq(1L), any(Expense.class), eq("jwtuser"));
    }

    @Test
    void testDeleteExpense() throws Exception {

        doNothing().when(expenseService)
                .deleteExpense(1L, "jwtuser");

        mockMvc.perform(
                        org.springframework.test.web.servlet.request.MockMvcRequestBuilders
                                .delete("/expenses/1")
                                .principal(() -> "jwtuser")
                )
                .andExpect(status().isNoContent());

        verify(expenseService, times(1))
                .deleteExpense(1L, "jwtuser");
    }

    @Test
    void testGetExpenseSummary() throws Exception {

        ExpenseSummary summary =
                new ExpenseSummary(7000.0, 800.0, 6200.0);

        when(expenseService.getSummary("jwtuser"))
                .thenReturn(summary);

        mockMvc.perform(
                        get("/expenses/summary")
                                .principal(() -> "jwtuser")
                )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.totalIncome").value(7000.0))
                .andExpect(jsonPath("$.totalExpense").value(800.0))
                .andExpect(jsonPath("$.balance").value(6200.0));

        verify(expenseService, times(1))
                .getSummary("jwtuser");
    }

    @Test
    void testGetExpensesByCategory() throws Exception {

        Expense expense = new Expense();
        expense.setTitle("Lunch");
        expense.setAmount(250.0);
        expense.setCategory("Food");
        expense.setType("EXPENSE");

        when(expenseService.getExpensesByCategory("Food", "jwtuser"))
                .thenReturn(List.of(expense));

        mockMvc.perform(
                        get("/expenses/category/Food")
                                .principal(() -> "jwtuser")
                )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].title").value("Lunch"))
                .andExpect(jsonPath("$[0].category").value("Food"));

        verify(expenseService, times(1))
                .getExpensesByCategory("Food", "jwtuser");
    }

    @Test
    void testGetAllExpensesForAdmin() throws Exception {

        Expense expense1 = new Expense();
        expense1.setTitle("Food");
        expense1.setAmount(250.0);

        Expense expense2 = new Expense();
        expense2.setTitle("Travel");
        expense2.setAmount(500.0);

        when(expenseService.getAllExpenses())
                .thenReturn(List.of(expense1, expense2));

        mockMvc.perform(
                        get("/expenses/admin")
                                .principal(() -> "admin")
                )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].title").value("Food"))
                .andExpect(jsonPath("$[1].title").value("Travel"));

        verify(expenseService, times(1)).getAllExpenses();
    }






}
