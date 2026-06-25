package spring.code.project.learning.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BarrowRecordRequestDTO {

    private Long userId;
    private Long bookId;
    private String barrowDate;
    private String returnDate;
}


