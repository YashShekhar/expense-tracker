package dev.yashshekhar.expensetrackerbackend.service;

import dev.yashshekhar.expensetrackerbackend.model.Category;
import dev.yashshekhar.expensetrackerbackend.model.User;
import dev.yashshekhar.expensetrackerbackend.repository.CategoryRepository;
import dev.yashshekhar.expensetrackerbackend.request.CategoryRequest;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public Category create(User user, CategoryRequest request) {
        Category category = new Category();
        category.setName(request.getName());
        category.setUser(user);
        category.setType(request.getType());
        return categoryRepository.save(category);
    }

    public List<Category> getAll(User user) {
        return categoryRepository.findByUser(user);
    }

    public void delete(UUID id) {
        categoryRepository.deleteById(id);
    }

//    public List<Category> getExpenseByType(String type) {
//        return categoryRepository.findByCategoryType(type);
//    }
}
