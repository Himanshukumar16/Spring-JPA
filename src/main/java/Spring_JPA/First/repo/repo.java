package Spring_JPA.First.repo;

import Spring_JPA.First.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface repo extends JpaRepository<Student , Integer> {

}
