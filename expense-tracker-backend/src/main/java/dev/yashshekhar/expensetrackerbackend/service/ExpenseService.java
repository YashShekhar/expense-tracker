package dev.yashshekhar.expensetrackerbackend.service;

import dev.yashshekhar.expensetrackerbackend.model.Category;
import dev.yashshekhar.expensetrackerbackend.model.Expense;
import dev.yashshekhar.expensetrackerbackend.model.User;
import dev.yashshekhar.expensetrackerbackend.repository.CategoryRepository;
import dev.yashshekhar.expensetrackerbackend.repository.ExpenseRepository;
import dev.yashshekhar.expensetrackerbackend.request.ExpenseRequest;
import dev.yashshekhar.expensetrackerbackend.response.ExpenseResponse;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class ExpenseService {
    private final ExpenseRepository expenseRepository;
    private final CategoryRepository categoryRepository;

    public ExpenseService(ExpenseRepository expenseRepository, CategoryRepository categoryRepository) {
        this.expenseRepository = expenseRepository;
        this.categoryRepository = categoryRepository;
    }

    public Expense create(User user, ExpenseRequest request) {
        Expense expense = new Expense();
        expense.setTitle(request.getTitle());
        expense.setDescription(request.getDescription());
        expense.setAmount(request.getAmount());
        expense.setDate(request.getData());
        Category category = categoryRepository.findById(request.getCategoryId()).orElseThrow();
        expense.setCategory(category);
        expense.setUser(user);
        return expenseRepository.save(expense);
    }

    public List<ExpenseResponse> getAll(User user) {
        List<Expense> expenses = expenseRepository.findByUserId(user.getId());
        List<ExpenseResponse> response = new ArrayList<>();
        for(Expense e: expenses) {
            ExpenseResponse er = new ExpenseResponse();
            er.setId(e.getId());
            er.setTitle(e.getTitle());
            er.setDescription(e.getDescription());
            response.add(er);
        }
        return response;
    }

    public Expense getById(UUID id) {
        return expenseRepository.findById(id).orElseThrow();
    }

    public Expense update(UUID id, ExpenseRequest request) {
        Expense expense = getById(id);
        expense.setTitle(request.getTitle());
        expense.setDescription(request.getDescription());
        expense.setAmount(request.getAmount());
        expense.setDate(request.getData());
        Category category = categoryRepository.findById(request.getCategoryId()).orElseThrow();
        expense.setCategory(category);
        return expenseRepository.save(expense);
    }

    public void delete(UUID id) {
        expenseRepository.deleteById(id);
    }

}
