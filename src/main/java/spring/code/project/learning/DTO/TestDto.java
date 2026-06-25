package spring.code.project.learning.DTO;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
public class TestDto {
    private Long id;
    private String name;
    private String surname;
    private int number;
    private String nation;
}
