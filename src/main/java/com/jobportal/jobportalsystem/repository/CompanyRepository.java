package com.jobportal.jobportalsystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.jobportal.jobportalsystem.entity.Company;

public interface CompanyRepository extends JpaRepository<Company, Integer> {

}