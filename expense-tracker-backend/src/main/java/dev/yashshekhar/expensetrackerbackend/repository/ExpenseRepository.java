package dev.yashshekhar.expensetrackerbackend.repository;

import dev.yashshekhar.expensetrackerbackend.model.Expense;
import dev.yashshekhar.expensetrackerbackend.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface ExpenseRepository extends JpaRepository<Expense, UUID> {
    List<Expense> findByUser(User user);

    List<Expense> findByUserId(UUID userId);

}
