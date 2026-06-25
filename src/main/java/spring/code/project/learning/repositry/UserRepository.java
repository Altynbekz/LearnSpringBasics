package spring.code.project.learning.repositry;

import org.springframework.data.jpa.repository.JpaRepository;
import spring.code.project.learning.entities.UserEntities;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<UserEntities, Long>
{
    Optional<UserEntities> findByBarcode(String barcode);
    List<UserEntities> findByName(String name);
}
