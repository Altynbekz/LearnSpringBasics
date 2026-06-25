package spring.code.project.learning.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserResponseDto {

    private Long id;
    private String barcode;
    private String name;
    private String surname;
    private Integer activeBarrowedBooks;
}
