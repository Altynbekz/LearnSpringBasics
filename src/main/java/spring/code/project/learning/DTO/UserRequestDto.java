package spring.code.project.learning.DTO;


import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.validator.constraints.Length;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserRequestDto {


    @Positive(message = "Barcode must be a positive number")
    @Length(min = 6, max = 6, message = "Barcode must be exactly 6 digits")
    @NotNull(message = "Barcode cannot be null")
    @Pattern(regexp = "^(2[0-9])\\d{4}$", message = "Barcode must start with a valid admission year (20-29)" )
    private String barcode;

    @NotBlank(message = "Name cannot be blank")
    @Size(min = 1, max = 50, message = "Name must be between 1 and 50 characters")
    @NotNull(message = "Name cannot be null")
    private String name;

    @NotBlank(message = "Surname cannot be blank")
    @Size(min = 1, max = 50, message = "Surname must be between 1 and 50 characters")
    @NotNull(message = "Surname cannot be null")
    private String surname;

    @Positive(message = "Active borrowed books must be a positive number")
    @NotNull(message = "Active borrowed books cannot be null")
    @Max(value = 5, message = "Active borrowed books cannot exceed 5")
    private Integer activeBarrowedBooks;
}