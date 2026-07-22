package com.jobportal.jobportalsystem.service;

import java.util.List;

import com.jobportal.jobportalsystem.entity.Company;

public interface CompanyService {

    Company addCompany(Company company);

    List<Company> getAllCompanies();

    Company getCompanyById(Integer id);

    Company updateCompany(Integer id, Company company);

    void deleteCompany(Integer id);

}