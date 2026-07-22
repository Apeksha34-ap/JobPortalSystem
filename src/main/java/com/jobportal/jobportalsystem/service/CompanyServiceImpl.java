package com.jobportal.jobportalsystem.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jobportal.jobportalsystem.entity.Company;
import com.jobportal.jobportalsystem.repository.CompanyRepository;
import com.jobportal.jobportalsystem.service.CompanyService;

@Service
public class CompanyServiceImpl implements CompanyService {

    @Autowired
    private CompanyRepository companyRepository;

    @Override
    public Company addCompany(Company company) {
        return companyRepository.save(company);
    }

    @Override
    public List<Company> getAllCompanies() {
        return companyRepository.findAll();
    }

    @Override
    public Company getCompanyById(Integer id) {
        return companyRepository.findById(id).orElse(null);
    }

    @Override
    public Company updateCompany(Integer id, Company company) {

        Company existingCompany = companyRepository.findById(id).orElse(null);

        if (existingCompany != null) {
            existingCompany.setCompanyName(company.getCompanyName());
            existingCompany.setEmail(company.getEmail());
            existingCompany.setLocation(company.getLocation());
            existingCompany.setWebsite(company.getWebsite());

            return companyRepository.save(existingCompany);
        }

        return null;
    }

    @Override
    public void deleteCompany(Integer id) {
        companyRepository.deleteById(id);
    }
}