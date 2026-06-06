package com.recruit.service;

import com.recruit.exception.ResourceNotFoundException;
import com.recruit.model.Application;
import com.recruit.model.Job;
import com.recruit.model.Resume;
import com.recruit.model.Student;
import com.recruit.repository.ApplicationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class ApplicationService {

    private final ApplicationRepository applicationRepository;
    private final JobService jobService;
    private final StudentService studentService;
    private final ResumeService resumeService;

    public ApplicationService(ApplicationRepository applicationRepository, JobService jobService,
                              StudentService studentService, ResumeService resumeService) {
        this.applicationRepository = applicationRepository;
        this.jobService = jobService;
        this.studentService = studentService;
        this.resumeService = resumeService;
    }

    public List<Application> findAll() {
        return applicationRepository.findAll();
    }

    public Application findById(Long id) {
        return applicationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Application", id));
    }

    public List<Application> findByStudentId(Long studentId) {
        return applicationRepository.findByStudentId(studentId);
    }

    public List<Application> findByCompanyId(Long companyId) {
        return applicationRepository.findByJobCompanyId(companyId);
    }

    public Application create(Long jobId, Long studentId, Long resumeId) {
        Job job = jobService.findById(jobId);
        Student student = studentService.findById(studentId);
        Resume resume = resumeService.findById(resumeId);

        Application application = new Application();
        application.setJob(job);
        application.setStudent(student);
        application.setResume(resume);
        application.setApplyTime(LocalDateTime.now());
        application.setStatus("SUBMITTED");
        return applicationRepository.save(application);
    }

    public Application updateStatus(Long id, String status) {
        Application application = findById(id);
        application.setStatus(status);
        return applicationRepository.save(application);
    }

    public void delete(Long id) {
        Application application = findById(id);
        applicationRepository.delete(application);
    }
}