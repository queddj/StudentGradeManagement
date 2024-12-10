package uk.ac.rhul.cs2800.controller;

import java.util.HashMap;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import uk.ac.rhul.cs2800.model.Grade;
import uk.ac.rhul.cs2800.model.Module;
import uk.ac.rhul.cs2800.model.Student;
import uk.ac.rhul.cs2800.repository.GradeRepository;
import uk.ac.rhul.cs2800.repository.ModuleRepository;
import uk.ac.rhul.cs2800.repository.StudentRepository;

/**
 * GradeController.
 */
@RestController
public class GradeController {
  private final GradeRepository gradeRepository;
  private final StudentRepository studentRepository;
  private final ModuleRepository moduleRepository;

  /**
   * Constructor initialises repositories for Grade, Student, and Module.
   *
   * @param gradeRepository repository for Grade entity
   * @param studentRepository repository for Student entity
   * @param moduleRepository repository for Module entity
   */
  GradeController(GradeRepository gradeRepository, StudentRepository studentRepository,
      ModuleRepository moduleRepository) {
    this.gradeRepository = gradeRepository;
    this.studentRepository = studentRepository;
    this.moduleRepository = moduleRepository;

  }

  /**
   * Handles adding a new grade for a student in a specific module.
   *
   * @param params contains student_id, module_code, and score for the grade
   * @return ResponseEntity with the saved Grade object
   */
  @PostMapping(value = "/grades/addGrade")
  public ResponseEntity<Grade> addGrade(@RequestBody HashMap<String, String> params) {
    // Find the student by using student_id
    // Find the module by using the module_code
    // Create a Grade object and set all values
    // Save the Grade object.
    // Return the saved Grade object.
    Long studentId = Long.parseLong(params.get("student_id"));
    Student student = studentRepository.findById(studentId).orElseThrow();

    String moduleCode = params.get("module_code");
    Module module = moduleRepository.findById(moduleCode).orElseThrow();
    Grade grade = new Grade();
    grade.setScore(Integer.valueOf(params.get("score")));
    grade.setStudent(student);
    grade.setModule(module);

    grade = gradeRepository.save(grade);
    return ResponseEntity.ok(grade);
  }

}
