package com.example.studentapi.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.studentapi.entity.Student;
import com.example.studentapi.repository.StudentRepository;

@Service
public class StudentService {
  @Autowired
  StudentRepository studentRepository;

  /**
   * Retrieves a list of all students in the database
   * 
   * @return a list of all students
   */
  public List<Student> getAllStudents() {
    return studentRepository.findAll();
  }

  /**
   * Retrieves a student from the database by their ID
   * 
   * @param id the ID of the student to retrieve
   * @return an Optional containing the student with the given ID if they exist,
   *         otherwise an empty Optional
   */
  public Optional<Student> getStudentById(Long id) {
    return studentRepository.findById(id);
  }

  /**
   * Saves or updates a student in the database
   * 
   * @param student the student to save or update
   */
  public void saveOrUpdateStudent(Student student) {
    studentRepository.save(student);
  }

  /**
   * Deletes a student from the database by their ID
   * 
   * @param id the ID of the student to delete
   */
  public void deleteStudentById(Long id) {
    studentRepository.deleteById(id);
  }
}
