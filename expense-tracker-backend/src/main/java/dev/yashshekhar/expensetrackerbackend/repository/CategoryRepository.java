package dev.yashshekhar.expensetrackerbackend.repository;

import dev.yashshekhar.expensetrackerbackend.model.Category;
import dev.yashshekhar.expensetrackerbackend.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface CategoryRepository extends JpaRepository<Category, UUID> {
    List<Category> findByUser(User user);
//    List<Category> findByCategoryType(String categoryType);
}
