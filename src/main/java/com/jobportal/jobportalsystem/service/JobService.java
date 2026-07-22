package com.jobportal.jobportalsystem.service;

import java.util.List;

import com.jobportal.jobportalsystem.dto.JobResponseDTO;
import com.jobportal.jobportalsystem.entity.Job;

public interface JobService {


    Job addJob(Job job);


    List<JobResponseDTO> getAllJobs();


    JobResponseDTO getJobById(Integer id);


    Job updateJob(Integer id, Job job);


    void deleteJob(Integer id);


    List<JobResponseDTO> getJobsByLocation(String location);


    List<JobResponseDTO> getJobsByTitle(String title);

}