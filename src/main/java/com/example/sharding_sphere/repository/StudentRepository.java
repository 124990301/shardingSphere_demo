package com.example.sharding_sphere.repository;

import com.example.sharding_sphere.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    List<Student> findByStudentId(Integer studentId);
    List<Student> findByClassName(String className);
    List<Student> findByClassNo(Integer classNo);
    List<Student> findByClassNoAndStudentId(Integer classNo, Integer studentId);

}