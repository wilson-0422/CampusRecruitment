package com.recruit.service;

import com.recruit.exception.ResourceNotFoundException;
import com.recruit.model.Company;
import com.recruit.repository.CompanyRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class CompanyService {

    private final CompanyRepository companyRepository;

    public CompanyService(CompanyRepository companyRepository) {
        this.companyRepository = companyRepository;
    }

    public List<Company> findAll() {
        return companyRepository.findAll();
    }

    public Company findById(Long id) {
        return companyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Company", id));
    }

    public Company create(Company company) {
        return companyRepository.save(company);
    }

    public Company update(Long id, Company company) {
        Company existing = findById(id);
        existing.setName(company.getName());
        existing.setIndustry(company.getIndustry());
        existing.setScale(company.getScale());
        existing.setAddress(company.getAddress());
        existing.setDescription(company.getDescription());
        existing.setContactPhone(company.getContactPhone());
        existing.setContactEmail(company.getContactEmail());
        existing.setStatus(company.getStatus());
        return companyRepository.save(existing);
    }

    public void delete(Long id) {
        Company company = findById(id);
        companyRepository.delete(company);
    }
}