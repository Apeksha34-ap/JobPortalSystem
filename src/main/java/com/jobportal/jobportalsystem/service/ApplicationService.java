package com.jobportal.jobportalsystem.service;

import java.util.List;

import com.jobportal.jobportalsystem.dto.ApplicationResponseDTO;
import com.jobportal.jobportalsystem.entity.Application;

public interface ApplicationService {

    // Apply for Job
    Application applyJob(Application application);

    // Get All Applications
    List<ApplicationResponseDTO> getAllApplications();

    // Get Application By Id
    ApplicationResponseDTO getApplicationById(Integer id);

    // Get Applications By User
    List<ApplicationResponseDTO> getApplicationsByUser(Integer userId);

    // Get Applications By Job
    List<ApplicationResponseDTO> getApplicationsByJob(Integer jobId);

    // Delete Application
    void deleteApplication(Integer id);
}