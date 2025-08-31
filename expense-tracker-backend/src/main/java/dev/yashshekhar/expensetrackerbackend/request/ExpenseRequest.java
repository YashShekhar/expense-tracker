package dev.yashshekhar.expensetrackerbackend.request;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;
import java.util.UUID;

public class ExpenseRequest {
    private String title;
    private String description;
    private BigDecimal amount;
    private LocalDate data;
    private UUID categoryId;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public UUID getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(UUID categoryId) {
        this.categoryId = categoryId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ExpenseRequest that)) return false;
        return Objects.equals(title, that.title) && Objects.equals(description, that.description) && Objects.equals(amount, that.amount) && Objects.equals(data, that.data) && Objects.equals(categoryId, that.categoryId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, description, amount, data, categoryId);
    }

    @Override
    public String toString() {
        return "ExpenseRequest{" +
                "title='" + title + '\'' +
                ", description='" + description + '\'' +
                ", amount=" + amount +
                ", data=" + data +
                ", categoryId=" + categoryId +
                '}';
    }
}
