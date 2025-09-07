package ms.spring.pagination.repo;

import ms.spring.pagination.model.Person;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PersonRepository extends JpaRepository<Person, Integer> {
}
