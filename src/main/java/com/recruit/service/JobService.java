package com.recruit.service;

import com.recruit.exception.ResourceNotFoundException;
import com.recruit.model.Company;
import com.recruit.model.Job;
import com.recruit.repository.JobRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class JobService {

    private final JobRepository jobRepository;
    private final CompanyService companyService;

    public JobService(JobRepository jobRepository, CompanyService companyService) {
        this.jobRepository = jobRepository;
        this.companyService = companyService;
    }

    public List<Job> findAll() {
        return jobRepository.findAll();
    }

    public Job findById(Long id) {
        return jobRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Job", id));
    }

    public List<Job> findByStatus(String status) {
        return jobRepository.findByStatus(status);
    }

    public List<Job> findByCompanyId(Long companyId) {
        return jobRepository.findByCompanyId(companyId);
    }

    public Job create(Job job) {
        return jobRepository.save(job);
    }

    public Job update(Long id, Job job) {
        Job existing = findById(id);
        existing.setTitle(job.getTitle());
        existing.setDepartment(job.getDepartment());
        existing.setCategory(job.getCategory());
        existing.setLocation(job.getLocation());
        existing.setDescription(job.getDescription());
        existing.setRequirement(job.getRequirement());
        existing.setSalaryMin(job.getSalaryMin());
        existing.setSalaryMax(job.getSalaryMax());
        existing.setHeadcount(job.getHeadcount());
        existing.setEducation(job.getEducation());
        existing.setStatus(job.getStatus());
        return jobRepository.save(existing);
    }

    public void delete(Long id) {
        Job job = findById(id);
        jobRepository.delete(job);
    }

    public List<Job> search(String keyword, String category, String location) {
        if (keyword != null && !keyword.isEmpty()) {
            return jobRepository.findByTitleContaining(keyword);
        }
        if (category != null && !category.isEmpty()) {
            return jobRepository.findByCategory(category);
        }
        if (location != null && !location.isEmpty()) {
            return jobRepository.findByLocation(location);
        }
        return jobRepository.findAll();
    }
}