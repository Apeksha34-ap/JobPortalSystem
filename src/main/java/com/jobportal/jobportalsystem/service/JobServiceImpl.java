package com.jobportal.jobportalsystem.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jobportal.jobportalsystem.dto.JobResponseDTO;
import com.jobportal.jobportalsystem.entity.Job;
import com.jobportal.jobportalsystem.exception.ResourceNotFoundException;
import com.jobportal.jobportalsystem.repository.JobRepository;

@Service
public class JobServiceImpl implements JobService {


    @Autowired
    private JobRepository jobRepository;



    @Override
    public Job addJob(Job job) {

        return jobRepository.save(job);
    }



    @Override
    public List<JobResponseDTO> getAllJobs() {

        return jobRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }



    @Override
    public JobResponseDTO getJobById(Integer id) {

        Job job = jobRepository.findById(id)
                .orElseThrow(() ->
                    new ResourceNotFoundException(
                        "Job not found with id : " + id
                    )
                );

        return convertToDTO(job);
    }



    @Override
    public Job updateJob(Integer id, Job job) {

        Job existingJob = jobRepository.findById(id)
                .orElseThrow(() ->
                    new ResourceNotFoundException(
                        "Job not found with id : " + id
                    )
                );


        existingJob.setTitle(job.getTitle());
        existingJob.setDescription(job.getDescription());
        existingJob.setLocation(job.getLocation());
        existingJob.setSalary(job.getSalary());


        return jobRepository.save(existingJob);
    }



    @Override
    public void deleteJob(Integer id) {

        Job existingJob = jobRepository.findById(id)
                .orElseThrow(() ->
                    new ResourceNotFoundException(
                        "Job not found with id : " + id
                    )
                );


        jobRepository.delete(existingJob);
    }



    @Override
    public List<JobResponseDTO> getJobsByLocation(String location) {

        return jobRepository.findByLocation(location)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }



    @Override
    public List<JobResponseDTO> getJobsByTitle(String title) {

        return jobRepository.findByTitle(title)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }



    private JobResponseDTO convertToDTO(Job job) {


        String companyName = null;

        if (job.getCompany() != null) {
            companyName = job.getCompany().getCompanyName();
        }


        return new JobResponseDTO(

                job.getId(),

                job.getTitle(),

                job.getDescription(),

                job.getLocation(),

                job.getSalary(),

                companyName
        );
    }

}