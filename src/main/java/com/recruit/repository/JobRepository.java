package com.recruit.repository;

import com.recruit.model.Job;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface JobRepository extends JpaRepository<Job, Long> {
    List<Job> findByStatus(String status);
    List<Job> findByCompanyId(Long companyId);
    List<Job> findByTitleContaining(String title);
    List<Job> findByCategory(String category);
    List<Job> findByLocation(String location);
}