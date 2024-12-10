package uk.ac.rhul.cs2800.repository;

import org.springframework.data.repository.CrudRepository;
import uk.ac.rhul.cs2800.model.Student;

/**
 * StudentRepository CRUD.
 */
public interface StudentRepository extends CrudRepository<Student, Long> {

}
