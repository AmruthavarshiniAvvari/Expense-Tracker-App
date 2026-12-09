
package com.ammu.expensetracker.repository;

import com.ammu.expensetracker.entity.Expense;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {

    List<Expense> findByUserUsername(String username);

    List<Expense> findByUserUsernameAndCategory(
            String username, String category
    );

    Optional<Expense> findByIdAndUserUsername(
            Long id, String username
    );
}

