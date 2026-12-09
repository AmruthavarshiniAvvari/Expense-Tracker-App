
package com.ammu.expensetracker.service;

import com.ammu.expensetracker.entity.Expense;
import com.ammu.expensetracker.entity.User;
import com.ammu.expensetracker.repository.ExpenseRepository;
import com.ammu.expensetracker.repository.UserRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ExpenseServiceTest {

    @Mock
    private ExpenseRepository expenseRepository;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private ExpenseService expenseService;

    @Test
    void testAddExpense() {

        // Arrange
        User user = new User();
        user.setUsername("jwtuser");

        Expense expense = new Expense();
        expense.setId(100L);
        expense.setTitle("Food");
        expense.setAmount(250.0);

        when(userRepository.findByUsername("jwtuser"))
                .thenReturn(user);

        when(expenseRepository.save(any(Expense.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        // Act
        Expense result = expenseService.addExpense(
                expense, "jwtuser");

        // Assert
        assertNotNull(result);
        assertNull(result.getId());
        assertEquals("Food", result.getTitle());
        assertEquals(250.0, result.getAmount());
        assertEquals(user, result.getUser());

        verify(expenseRepository, times(1))
                .save(expense);
    }

    @Test
    void testGetExpensesByUsername() {

        // Arrange
        String username = "jwtuser";

        Expense expense1 = new Expense();
        expense1.setTitle("Food");
        expense1.setAmount(250.0);

        Expense expense2 = new Expense();
        expense2.setTitle("Travel");
        expense2.setAmount(100.0);

        when(expenseRepository.findByUserUsername(username))
                .thenReturn(java.util.List.of(expense1, expense2));

        // Act
        java.util.List<Expense> result =
                expenseService.getExpensesByUsername(username);

        // Assert
        assertEquals(2, result.size());
        assertEquals("Food", result.get(0).getTitle());
        assertEquals("Travel", result.get(1).getTitle());

        verify(expenseRepository, times(1))
                .findByUserUsername(username);
    }

    @Test
    void testUserCannotDeleteAnotherUsersExpense() {

        // Arrange
        Long expenseId = 12L;
        String username = "userB";

        when(expenseRepository.findByIdAndUserUsername(
                expenseId, username))
                .thenReturn(java.util.Optional.empty());

        // Act and Assert
        assertThrows(RuntimeException.class, () -> {
            expenseService.deleteExpense(expenseId, username);
        });

        // Verify expense was NOT deleted
        verify(expenseRepository, never())
                .delete(any(Expense.class));
    }

    @Test
    void testUpdateExpense() {

        // Arrange
        Long expenseId = 12L;
        String username = "jwtuser";

        Expense existingExpense = new Expense();
        existingExpense.setId(expenseId);
        existingExpense.setTitle("Food");
        existingExpense.setAmount(250.0);
        existingExpense.setCategory("Food");
        existingExpense.setType("EXPENSE");

        Expense updatedExpense = new Expense();
        updatedExpense.setTitle("Dinner");
        updatedExpense.setAmount(350.0);
        updatedExpense.setCategory("Food");
        updatedExpense.setType("EXPENSE");

        when(expenseRepository.findByIdAndUserUsername(
                expenseId, username))
                .thenReturn(java.util.Optional.of(existingExpense));

        when(expenseRepository.save(any(Expense.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        // Act
        Expense result = expenseService.updateExpense(
                expenseId, updatedExpense, username);

        // Assert
        assertEquals("Dinner", result.getTitle());
        assertEquals(350.0, result.getAmount());
        assertEquals("Food", result.getCategory());

        verify(expenseRepository, times(1))
                .save(existingExpense);
    }

    @Test
    void testUserCannotUpdateAnotherUsersExpense() {

        // Arrange
        Long expenseId = 12L;
        String username = "userB";

        Expense updatedExpense = new Expense();
        updatedExpense.setTitle("New Title");
        updatedExpense.setAmount(500.0);

        when(expenseRepository.findByIdAndUserUsername(
                expenseId, username))
                .thenReturn(java.util.Optional.empty());

        // Act and Assert
        assertThrows(RuntimeException.class, () -> {
            expenseService.updateExpense(
                    expenseId, updatedExpense, username);
        });

        // Verify save was never called
        verify(expenseRepository, never())
                .save(any(Expense.class));
    }

    @Test
    void testGetExpensesByCategory() {

        // Arrange
        String username = "jwtuser";
        String category = "Food";

        Expense expense1 = new Expense();
        expense1.setTitle("Lunch");
        expense1.setCategory("Food");

        Expense expense2 = new Expense();
        expense2.setTitle("Dinner");
        expense2.setCategory("Food");

        when(expenseRepository.findByUserUsernameAndCategory(
                username, category))
                .thenReturn(java.util.List.of(expense1, expense2));

        // Act
        java.util.List<Expense> result =
                expenseService.getExpensesByCategory(category, username);

        // Assert
        assertEquals(2, result.size());
        assertEquals("Food", result.get(0).getCategory());

        verify(expenseRepository, times(1))
                .findByUserUsernameAndCategory(username, category);
    }

    @Test
    void testGetSummary() {

        // Arrange
        String username = "jwtuser";

        Expense income1 = new Expense();
        income1.setType("INCOME");
        income1.setAmount(5000.0);

        Expense income2 = new Expense();
        income2.setType("INCOME");
        income2.setAmount(2000.0);

        Expense expense1 = new Expense();
        expense1.setType("EXPENSE");
        expense1.setAmount(500.0);

        Expense expense2 = new Expense();
        expense2.setType("EXPENSE");
        expense2.setAmount(300.0);

        when(expenseRepository.findByUserUsername(username))
                .thenReturn(java.util.List.of(
                        income1, income2, expense1, expense2));

        // Act
        com.ammu.expensetracker.dto.ExpenseSummary result =
                expenseService.getSummary(username);

        // Assert
        assertEquals(7000.0, result.getTotalIncome());
        assertEquals(800.0, result.getTotalExpense());
        assertEquals(6200.0, result.getBalance());

        verify(expenseRepository, times(1))
                .findByUserUsername(username);
    }

    @Test
    void testAddExpenseWhenUserDoesNotExist() {

        // Arrange
        String username = "unknownUser";

        Expense expense = new Expense();
        expense.setTitle("Food");
        expense.setAmount(250.0);

        when(userRepository.findByUsername(username))
                .thenReturn(null);

        // Act & Assert
        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> expenseService.addExpense(expense, username)
        );

        assertEquals("User not found", exception.getMessage());

        // Verify expense is not saved
        verify(expenseRepository, never()).save(any(Expense.class));
    }

    @Test
    void testDeleteExpenseWhenExpenseDoesNotExist() {

        // Arrange
        Long expenseId = 999L;
        String username = "jwtuser";

        when(expenseRepository.findByIdAndUserUsername(expenseId, username))
                .thenReturn(java.util.Optional.empty());

        // Act & Assert
        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> expenseService.deleteExpense(expenseId, username)
        );

        assertEquals("Expense not found", exception.getMessage());

        // Verify delete is never called
        verify(expenseRepository, never()).delete(any(Expense.class));
    }

    @Test
    void testUpdateExpenseWhenExpenseDoesNotExist() {

        // Arrange
        Long expenseId = 999L;
        String username = "jwtuser";

        Expense updatedExpense = new Expense();
        updatedExpense.setTitle("Updated Food");
        updatedExpense.setAmount(500.0);

        when(expenseRepository.findByIdAndUserUsername(expenseId, username))
                .thenReturn(java.util.Optional.empty());

        // Act & Assert
        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> expenseService.updateExpense(
                        expenseId, updatedExpense, username
                )
        );

        assertEquals("Expense not found", exception.getMessage());

        // Verify save is never called
        verify(expenseRepository, never()).save(any(Expense.class));
    }

    @Test
    void testGetAllExpenses() {

        // Arrange
        Expense expense1 = new Expense();
        expense1.setTitle("Food");
        expense1.setAmount(250.0);

        Expense expense2 = new Expense();
        expense2.setTitle("Travel");
        expense2.setAmount(500.0);

        when(expenseRepository.findAll())
                .thenReturn(java.util.List.of(expense1, expense2));

        // Act
        java.util.List<Expense> result = expenseService.getAllExpenses();

        // Assert
        assertEquals(2, result.size());
        assertEquals("Food", result.get(0).getTitle());
        assertEquals("Travel", result.get(1).getTitle());

        verify(expenseRepository, times(1)).findAll();
    }

    @Test
    void testGetExpensesWhenUserHasNoExpenses() {

        // Arrange
        String username = "newUser";

        when(expenseRepository.findByUserUsername(username))
                .thenReturn(java.util.Collections.emptyList());

        // Act
        java.util.List<Expense> result =
                expenseService.getExpensesByUsername(username);

        // Assert
        assertNotNull(result);
        assertTrue(result.isEmpty());

        verify(expenseRepository, times(1))
                .findByUserUsername(username);
    }





}
