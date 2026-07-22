package com.jobportal.jobportalsystem.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.jobportal.jobportalsystem.entity.Company;
import com.jobportal.jobportalsystem.entity.Job;
import com.jobportal.jobportalsystem.repository.CompanyRepository;

@RestController
@RequestMapping("/companies")
public class CompanyController {

    @Autowired
    private CompanyRepository companyRepository;


    // Add Company
    @PostMapping("/add")
    public Company addCompany(@RequestBody Company company) {
        return companyRepository.save(company);
    }


    // Get All Companies
    @GetMapping("/all")
    public List<Company> getAllCompanies() {
        return companyRepository.findAll();
    }


    // Get Company By Id
    @GetMapping("/{id}")
    public Company getCompanyById(@PathVariable Integer id) {
        return companyRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Company not found"));
    }


    // Get Jobs By Company Id
    @GetMapping("/{companyId}/jobs")
    public List<Job> getJobsByCompany(@PathVariable Integer companyId) {

        Company company = companyRepository.findById(companyId)
                .orElseThrow(() -> new RuntimeException("Company not found"));

        return company.getJobs();
    }
}