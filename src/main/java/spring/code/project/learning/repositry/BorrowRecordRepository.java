package spring.code.project.learning.repositry;

import org.springframework.data.jpa.repository.JpaRepository;
import spring.code.project.learning.entities.BorrowRecordEntities;

import java.util.Optional;

public interface BorrowRecordRepository extends JpaRepository<BorrowRecordEntities, Long>
{
    Optional<BorrowRecordEntities> findByIdAndReturnDateIsNull(Long id);
}
