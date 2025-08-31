package dev.yashshekhar.expensetrackerbackend.controller;

import dev.yashshekhar.expensetrackerbackend.model.Expense;
import dev.yashshekhar.expensetrackerbackend.model.User;
import dev.yashshekhar.expensetrackerbackend.request.ExpenseRequest;
import dev.yashshekhar.expensetrackerbackend.response.ExpenseResponse;
import dev.yashshekhar.expensetrackerbackend.security.CurrentUserService;
import dev.yashshekhar.expensetrackerbackend.service.ExpenseService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/expenses")
@SecurityRequirement(name = "bearerAuth")
public class ExpenseController {
    private final ExpenseService expenseService;
    private final CurrentUserService currentUserService;

    public ExpenseController(ExpenseService expenseService, CurrentUserService currentUserService) {
        this.expenseService = expenseService;
        this.currentUserService = currentUserService;
    }


    @PostMapping
    public Expense create(@RequestBody ExpenseRequest request, HttpServletRequest httpRequest) {
        User user = currentUserService.getCurrentUser(httpRequest);
        return expenseService.create(user, request);
    }

    @GetMapping
    public List<ExpenseResponse> getAll(HttpServletRequest httpRequest) {
        User user = currentUserService.getCurrentUser(httpRequest);
        return expenseService.getAll(user);
    }

    @GetMapping("/{id}")
    public Expense get(@PathVariable UUID id) {
        return expenseService.getById(id);
    }

    @PutMapping("/{id}")
    public Expense update(@PathVariable UUID id, @RequestBody ExpenseRequest request) {
        return expenseService.update(id, request);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable UUID id) {
        expenseService.delete(id);
    }
}
