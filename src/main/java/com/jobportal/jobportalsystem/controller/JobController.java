package com.jobportal.jobportalsystem.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import com.jobportal.jobportalsystem.dto.JobResponseDTO;
import com.jobportal.jobportalsystem.entity.Company;
import com.jobportal.jobportalsystem.entity.Job;
import com.jobportal.jobportalsystem.repository.CompanyRepository;
import com.jobportal.jobportalsystem.service.JobService;

@RestController
@RequestMapping("/jobs")
public class JobController {


    @Autowired
    private JobService jobService;


    @Autowired
    private CompanyRepository companyRepository;



    // Add Job
    @PostMapping("/add")
    public Job addJob(@Valid @RequestBody Job job) {

        return jobService.addJob(job);
    }



    // Get All Jobs
    @GetMapping("/all")
    public List<JobResponseDTO> getAllJobs() {

        return jobService.getAllJobs();
    }



    // Get Job By Id
    @GetMapping("/{id}")
    public JobResponseDTO getJobById(
            @PathVariable Integer id) {

        return jobService.getJobById(id);
    }



    // Update Job
    @PutMapping("/update/{id}")
    public Job updateJob(
            @PathVariable Integer id,
            @Valid @RequestBody Job job) {

        return jobService.updateJob(id, job);
    }



    // Delete Job
    @DeleteMapping("/delete/{id}")
    public String deleteJob(
            @PathVariable Integer id) {

        jobService.deleteJob(id);

        return "Job Deleted Successfully";
    }



    // Add Job To Company
    @PostMapping("/company/{companyId}")
    public Job addJobToCompany(
            @PathVariable Integer companyId,
            @Valid @RequestBody Job job) {


        Company company = companyRepository.findById(companyId)
                .orElseThrow(() ->
                    new RuntimeException("Company not found"));


        job.setCompany(company);


        return jobService.addJob(job);
    }



    // Search Jobs By Location
    @GetMapping("/location/{location}")
    public List<JobResponseDTO> getJobsByLocation(
            @PathVariable String location) {

        return jobService.getJobsByLocation(location);
    }



    // Search Jobs By Title
    @GetMapping("/title/{title}")
    public List<JobResponseDTO> getJobsByTitle(
            @PathVariable String title) {

        return jobService.getJobsByTitle(title);
    }

}