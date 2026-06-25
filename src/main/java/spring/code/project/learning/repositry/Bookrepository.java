package spring.code.project.learning.repositry;

import org.springframework.data.jpa.repository.JpaRepository;
import spring.code.project.learning.entities.BookEntites;

public interface Bookrepository extends JpaRepository<BookEntites, Long>
{
}
