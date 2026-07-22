package com.jobportal.jobportalsystem.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.jobportal.jobportalsystem.dto.ApplicationResponseDTO;
import com.jobportal.jobportalsystem.entity.Application;
import com.jobportal.jobportalsystem.entity.Job;
import com.jobportal.jobportalsystem.entity.User;
import com.jobportal.jobportalsystem.repository.JobRepository;
import com.jobportal.jobportalsystem.repository.UserRepository;
import com.jobportal.jobportalsystem.service.ApplicationService;

@RestController
@RequestMapping("/applications")
public class ApplicationController {

    @Autowired
    private ApplicationService applicationService;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JobRepository jobRepository;

    // Apply For Job
    @PostMapping("/apply/{userId}/{jobId}")
    public Application applyJob(
            @PathVariable Integer userId,
            @PathVariable Integer jobId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Job job = jobRepository.findById(jobId)
                .orElseThrow(() -> new RuntimeException("Job not found"));

        Application application = new Application();
        application.setUser(user);
        application.setJob(job);

        return applicationService.applyJob(application);
    }

    // Get All Applications
    @GetMapping("/all")
    public List<ApplicationResponseDTO> getAllApplications() {
        return applicationService.getAllApplications();
    }

    // Get Application By Id
    @GetMapping("/{id}")
    public ApplicationResponseDTO getApplicationById(@PathVariable Integer id) {
        return applicationService.getApplicationById(id);
    }

    // Get Applications By User
    @GetMapping("/user/{userId}")
    public List<ApplicationResponseDTO> getApplicationsByUser(
            @PathVariable Integer userId) {

        return applicationService.getApplicationsByUser(userId);
    }

    // Get Applications By Job
    @GetMapping("/job/{jobId}")
    public List<ApplicationResponseDTO> getApplicationsByJob(
            @PathVariable Integer jobId) {

        return applicationService.getApplicationsByJob(jobId);
    }

    // Delete Application
    @DeleteMapping("/delete/{id}")
    public String deleteApplication(@PathVariable Integer id) {

        applicationService.deleteApplication(id);

        return "Application deleted successfully!";
    }
}