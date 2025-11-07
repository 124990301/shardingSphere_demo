package com.example.sharding_sphere.controller;

import com.example.sharding_sphere.entity.Student;
import com.example.sharding_sphere.service.StudentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

import static jdk.nashorn.internal.runtime.regexp.joni.Config.log;

@RestController
@Slf4j
public class StudentController {

    @Autowired
    private StudentService studentService;

    @PostMapping("/create")
    public ResponseEntity<Student> createStudent(@RequestBody Student student) {
        try {
            Student createdStudent = studentService.createStudent(student);
            return new ResponseEntity<>(createdStudent, HttpStatus.CREATED);
        } catch (Exception e) {
            log.error("Error creating student: ", e);
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentById(@PathVariable Long id) {
        Optional<Student> student = studentService.getStudentById(id);
        if (student.isPresent()) {
            return new ResponseEntity<>(student.get(), HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/student-id/{studentId}")
    public ResponseEntity<List<Student>> getStudentByStudentId(@PathVariable Integer studentId) {
        return new ResponseEntity<>(studentService.getStudentByStudentId(studentId), HttpStatus.OK);
    }

    @GetMapping("/class-no/{classNo}")
    public ResponseEntity<List<Student>> findByClassNo(@PathVariable Integer classNo) {
        return new ResponseEntity<>(studentService.findByClassNo(classNo),HttpStatus.OK);
    }

    @PostMapping("/findByClassNoAndStudentId")
    public ResponseEntity<List<Student>> findByClassNoAndStudentId(@RequestBody Student student) {
        List<Student> list = studentService.findByClassNoAndStudentId(student.getClassNo(),student.getStudentId());
        return new ResponseEntity<>(list, HttpStatus.OK);
    }

    @GetMapping("/class/{className}")
    public ResponseEntity<List<Student>> getStudentsByClassName(@PathVariable String className) {
        List<Student> students = studentService.getStudentsByClassName(className);
        return new ResponseEntity<>(students, HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<List<Student>> getAllStudents() {
        List<Student> students = studentService.getAllStudents();
        return new ResponseEntity<>(students, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Student> updateStudent(@PathVariable Long id, @RequestBody Student studentDetails) {
        try {
            Student updatedStudent = studentService.updateStudent(id, studentDetails);
            return new ResponseEntity<>(updatedStudent, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<HttpStatus> deleteStudent(@PathVariable Long id) {
        try {
            studentService.deleteStudent(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}