package spring.code.project.learning.DTO;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;





public record BookRequestDTO (
        @NotNull(message = "Name cannot be null")
    String name,
    @NotNull(message = "Author cannot be null")
    String author,
    @NotNull(message = "Available books cannot be null")
    int availableBooks
){}
