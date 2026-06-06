package com.recruit.service;

import com.recruit.exception.ResourceNotFoundException;
import com.recruit.model.Application;
import com.recruit.model.Interview;
import com.recruit.repository.InterviewRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class InterviewService {

    private final InterviewRepository interviewRepository;
    private final ApplicationService applicationService;

    public InterviewService(InterviewRepository interviewRepository, ApplicationService applicationService) {
        this.interviewRepository = interviewRepository;
        this.applicationService = applicationService;
    }

    public List<Interview> findAll() {
        return interviewRepository.findAll();
    }

    public Interview findById(Long id) {
        return interviewRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Interview", id));
    }

    public List<Interview> findByStudentId(Long studentId) {
        return interviewRepository.findByApplicationStudentId(studentId);
    }

    public List<Interview> findByApplicationId(Long applicationId) {
        return interviewRepository.findByApplicationId(applicationId);
    }

    public Interview create(Interview interview) {
        return interviewRepository.save(interview);
    }

    public Interview update(Long id, Interview interview) {
        Interview existing = findById(id);
        existing.setInterviewer(interview.getInterviewer());
        existing.setInterviewType(interview.getInterviewType());
        existing.setScheduledTime(interview.getScheduledTime());
        existing.setLocation(interview.getLocation());
        existing.setDescription(interview.getDescription());
        existing.setStatus(interview.getStatus());
        return interviewRepository.save(existing);
    }

    public void delete(Long id) {
        Interview interview = findById(id);
        interviewRepository.delete(interview);
    }
}