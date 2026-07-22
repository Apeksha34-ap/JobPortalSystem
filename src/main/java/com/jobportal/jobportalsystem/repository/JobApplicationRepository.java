package com.jobportal.jobportalsystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.jobportal.jobportalsystem.entity.JobApplication;

public interface JobApplicationRepository extends JpaRepository<JobApplication, Integer> {

}