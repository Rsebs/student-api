package com.example.studentapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.studentapi.entity.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

}
