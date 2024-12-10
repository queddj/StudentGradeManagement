package uk.ac.rhul.cs2800.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import uk.ac.rhul.cs2800.model.Grade;
import uk.ac.rhul.cs2800.model.Module;
import uk.ac.rhul.cs2800.model.Student;
import uk.ac.rhul.cs2800.repository.ModuleRepository;
import uk.ac.rhul.cs2800.repository.StudentRepository;


/**
 * GradeControllerTest.
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.MOCK)
@AutoConfigureMockMvc
public class GradeControllerTest {

  @Autowired
  private MockMvc mockMvc;
  @Autowired
  private ObjectMapper objectMapper;

  @Autowired
  private StudentRepository studentRepository;

  @Autowired
  private ModuleRepository moduleRepository;

  Student student;

  Module module;

  /**
   * Sets up a student and module before each test.
   */

  @BeforeEach
  void beforeEach() {
    student = new Student();
    student.setFirstName("David");
    student.setLastName("John");
    student.setUsername("djohn");
    student.setEmail("djohn@hotmail.com");
    student = studentRepository.save(student);

    module = new Module();
    module.setCode("CS101");
    module.setName("Compu");
    module = moduleRepository.save(module);
  }


  /**
   * Test method for adding a grade to a student. Verifies that the grade is correctly added and the
   * response is as expected.
   */
  @Test
  void addGradeTest() throws JsonProcessingException, Exception {
    Map<String, String> params = new HashMap<>();
    params.put("student_id", "1");
    params.put("score", "4");
    params.put("module_code", "CS101");

    MvcResult action = mockMvc
        .perform(MockMvcRequestBuilders.post("/grades/addGrade")
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(params)).accept(MediaType.APPLICATION_JSON))
        .andReturn();

    assertEquals(HttpStatus.OK.value(), action.getResponse().getStatus());

    Grade grade = objectMapper.readValue(action.getResponse().getContentAsString(), Grade.class);
    assertEquals(student.getId(), grade.getStudent().getId());
    assertEquals(student.getFirstName(), grade.getStudent().getFirstName());
    assertEquals(student.getLastName(), grade.getStudent().getLastName());
    assertEquals(student.getUsername(), grade.getStudent().getUsername());
    assertEquals(student.getEmail(), grade.getStudent().getEmail());

    assertEquals(4, grade.getScore());
    assertNotNull(grade.getId());
  }
}
