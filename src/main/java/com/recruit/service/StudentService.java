package com.recruit.service;

import com.recruit.exception.ResourceNotFoundException;
import com.recruit.model.Student;
import com.recruit.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public List<Student> findAll() {
        return studentRepository.findAll();
    }

    public Student findById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student", id));
    }

    public Student create(Student student) {
        return studentRepository.save(student);
    }

    public Student update(Long id, Student student) {
        Student existing = findById(id);
        existing.setName(student.getName());
        existing.setGender(student.getGender());
        existing.setUniversity(student.getUniversity());
        existing.setMajor(student.getMajor());
        existing.setEducation(student.getEducation());
        existing.setGraduationYear(student.getGraduationYear());
        existing.setPhone(student.getPhone());
        existing.setEmail(student.getEmail());
        existing.setStatus(student.getStatus());
        return studentRepository.save(existing);
    }

    public void delete(Long id) {
        Student student = findById(id);
        studentRepository.delete(student);
    }
}