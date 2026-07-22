package com.jobportal.jobportalsystem.service;

import java.util.List;

import com.jobportal.jobportalsystem.entity.JobApplication;

public interface JobApplicationService {

    JobApplication applyJob(JobApplication application);

    List<JobApplication> getAllApplications();

    JobApplication getApplicationById(Integer id);

}