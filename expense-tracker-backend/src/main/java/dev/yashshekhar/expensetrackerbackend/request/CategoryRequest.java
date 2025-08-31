package dev.yashshekhar.expensetrackerbackend.request;

import dev.yashshekhar.expensetrackerbackend.model.CategoryType;

import java.util.Objects;

public class CategoryRequest {
    private String name;
    private CategoryType type;

    public CategoryRequest() {
    }

    public CategoryRequest(String name, CategoryType type) {
        this.name = name;
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public CategoryType getType() {
        return type;
    }

    public void setType(CategoryType type) {
        this.type = type;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof CategoryRequest that)) return false;
        return Objects.equals(name, that.name) && type == that.type;
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, type);
    }

    @Override
    public String toString() {
        return "CategoryRequest{" +
                "name='" + name + '\'' +
                ", type=" + type +
                '}';
    }
}
