package dev.yashshekhar.expensetrackerbackend.controller;

import dev.yashshekhar.expensetrackerbackend.model.Category;
import dev.yashshekhar.expensetrackerbackend.model.User;
import dev.yashshekhar.expensetrackerbackend.request.CategoryRequest;
import dev.yashshekhar.expensetrackerbackend.security.CurrentUserService;
import dev.yashshekhar.expensetrackerbackend.service.CategoryService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/categories")
@SecurityRequirement(name = "bearerAuth")
public class CategoryController {

    private final CategoryService categoryService;
    private final CurrentUserService currentUserService;

    public CategoryController(CategoryService categoryService, CurrentUserService currentUserService) {
        this.categoryService = categoryService;
        this.currentUserService = currentUserService;
    }

    @PostMapping
    public Category create(@RequestBody CategoryRequest request, HttpServletRequest httpRequest) {
        User user = currentUserService.getCurrentUser(httpRequest);
        return categoryService.create(user, request);
    }

    @GetMapping
    public List<Category> getAll(HttpServletRequest httpRequest) {
        User user = currentUserService.getCurrentUser(httpRequest);
        return categoryService.getAll(user);
    }

//    @GetMapping("/{type}")
//    public List<Category> getExpenseByType(@PathVariable String type) {
//        return categoryService.getExpenseByType(type);
//    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable UUID id) {
        categoryService.delete(id);
    }
}
