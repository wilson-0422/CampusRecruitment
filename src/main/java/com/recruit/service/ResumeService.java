package com.recruit.service;

import com.recruit.exception.ResourceNotFoundException;
import com.recruit.model.Resume;
import com.recruit.model.Student;
import com.recruit.repository.ResumeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class ResumeService {

    private final ResumeRepository resumeRepository;
    private final StudentService studentService;

    public ResumeService(ResumeRepository resumeRepository, StudentService studentService) {
        this.resumeRepository = resumeRepository;
        this.studentService = studentService;
    }

    public List<Resume> findAll() {
        return resumeRepository.findAll();
    }

    public Resume findById(Long id) {
        return resumeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Resume", id));
    }

    public List<Resume> findByStudentId(Long studentId) {
        return resumeRepository.findByStudentId(studentId);
    }

    public Resume create(Resume resume) {
        return resumeRepository.save(resume);
    }

    public Resume update(Long id, Resume resume) {
        Resume existing = findById(id);
        existing.setContent(resume.getContent());
        existing.setFileName(resume.getFileName());
        return resumeRepository.save(existing);
    }

    public void delete(Long id) {
        Resume resume = findById(id);
        resumeRepository.delete(resume);
    }
}