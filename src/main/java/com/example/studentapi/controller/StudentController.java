package com.example.studentapi.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.studentapi.entity.Student;
import com.example.studentapi.service.StudentService;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping(path = "api/v1/students")
public class StudentController {
  @Autowired
  private StudentService studentService;

  /**
   * Retrieves a list of all students in the database
   * 
   * @return a list of all students
   */
  @GetMapping
  public List<Student> index() {
    return studentService.getAllStudents();
  }

  /**
   * Saves or updates a student in the database
   * 
   * @param student the student to save or update
   */
  @PostMapping
  public void store(@RequestBody Student student) {
    studentService.saveOrUpdateStudent(student);
  }

  /**
   * Retrieves a student from the database by their ID
   * 
   * @param studentId the ID of the student to retrieve
   * @return an Optional containing the student with the given ID if they exist,
   *         otherwise an empty Optional
   */
  @GetMapping("/{studentId}")
  public Optional<Student> get(@PathVariable("studentId") Long studentId) {
    return studentService.getStudentById(studentId);
  }

  /**
   * Updates a student in the database by their ID
   * 
   * @param student   the student to update
   * @param studentId the ID of the student to update
   */
  @PutMapping("/{studentId}")
  public void update(@RequestBody Student student, @PathVariable("studentId") Long studentId) {
    student.setId(studentId);
    studentService.saveOrUpdateStudent(student);
  }

  /**
   * Deletes a student from the database by their ID
   * 
   * @param studentId the ID of the student to delete
   */
  @DeleteMapping("/{studentId}")
  public void destroy(@PathVariable("studentId") Long studentId) {
    studentService.deleteStudentById(studentId);
  }
}
