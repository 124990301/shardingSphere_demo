package com.example.sharding_sphere.service;

import com.example.sharding_sphere.entity.Student;
import com.example.sharding_sphere.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    public Student createStudent(Student student) {
        // 如果ID还没有设置，则生成一个
        if (student.getId() == null) {
            // ID已经在实体类构造函数中生成，这里作为额外保障
            student.setId(System.currentTimeMillis() * 1000 + (long) (Math.random() * 1000));
        }
        
        // 确保设置了创建和更新时间
        if (student.getCreatedAt() == null) {
            student.setCreatedAt(new Date());
        }
        student.setUpdatedAt(new Date());
        
        return studentRepository.save(student);
    }

    public Optional<Student> getStudentById(Long id) {
        return studentRepository.findById(id);
    }

    public List<Student> getStudentByStudentId(Integer studentId) {
        return studentRepository.findByStudentId(studentId);
    }

    public List<Student> findByClassNo(Integer classNo) {
        return studentRepository.findByClassNo(classNo);
    }

    public List<Student> findByClassNoAndStudentId(Integer classNo, Integer studentId) {
        return studentRepository.findByClassNoAndStudentId(classNo, studentId);
    }

    public List<Student> getStudentsByClassName(String className) {
        return studentRepository.findByClassName(className);
    }

    public Student updateStudent(Long id, Student studentDetails) {
        Optional<Student> optionalStudent = studentRepository.findById(id);
        if (optionalStudent.isPresent()) {
            Student student = optionalStudent.get();
            student.setStudentId(studentDetails.getStudentId());
            student.setName(studentDetails.getName());
            student.setClassName(studentDetails.getClassName());
            student.setUpdatedAt(new Date());
            return studentRepository.save(student);
        } else {
            throw new RuntimeException("Student not found with id: " + id);
        }
    }

    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }
}