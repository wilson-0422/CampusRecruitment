package com.recruit.repository;

import com.recruit.model.Offer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface OfferRepository extends JpaRepository<Offer, Long> {
    List<Offer> findByApplicationId(Long applicationId);
    List<Offer> findByStatus(String status);
    List<Offer> findByApplicationStudentId(Long studentId);
}