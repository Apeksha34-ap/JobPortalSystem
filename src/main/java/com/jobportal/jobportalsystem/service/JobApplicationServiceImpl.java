package com.jobportal.jobportalsystem.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jobportal.jobportalsystem.entity.JobApplication;
import com.jobportal.jobportalsystem.repository.JobApplicationRepository;

@Service
public class JobApplicationServiceImpl implements JobApplicationService {

    @Autowired
    private JobApplicationRepository repository;


    @Override
    public JobApplication applyJob(JobApplication application) {
        return repository.save(application);
    }


    @Override
    public List<JobApplication> getAllApplications() {
        return repository.findAll();
    }


    @Override
    public JobApplication getApplicationById(Integer id) {
        return repository.findById(id).orElse(null);
    }
}