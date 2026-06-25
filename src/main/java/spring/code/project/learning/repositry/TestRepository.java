package spring.code.project.learning.repositry;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import spring.code.project.learning.entities.TestEntity;

@Repository
public interface TestRepository extends JpaRepository<TestEntity, Long> {
}
