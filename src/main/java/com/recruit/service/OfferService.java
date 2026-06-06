package com.recruit.service;

import com.recruit.exception.ResourceNotFoundException;
import com.recruit.model.Offer;
import com.recruit.repository.OfferRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class OfferService {

    private final OfferRepository offerRepository;

    public OfferService(OfferRepository offerRepository) {
        this.offerRepository = offerRepository;
    }

    public List<Offer> findAll() {
        return offerRepository.findAll();
    }

    public Offer findById(Long id) {
        return offerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Offer", id));
    }

    public List<Offer> findByApplicationId(Long applicationId) {
        return offerRepository.findByApplicationId(applicationId);
    }

    public List<Offer> findByStudentId(Long studentId) {
        return offerRepository.findByApplicationStudentId(studentId);
    }

    public Offer create(Offer offer) {
        return offerRepository.save(offer);
    }

    public Offer update(Long id, Offer offer) {
        Offer existing = findById(id);
        existing.setSalary(offer.getSalary());
        existing.setPosition(offer.getPosition());
        existing.setDepartment(offer.getDepartment());
        existing.setStartDate(offer.getStartDate());
        existing.setDescription(offer.getDescription());
        existing.setStatus(offer.getStatus());
        return offerRepository.save(existing);
    }

    public void delete(Long id) {
        Offer offer = findById(id);
        offerRepository.delete(offer);
    }
}