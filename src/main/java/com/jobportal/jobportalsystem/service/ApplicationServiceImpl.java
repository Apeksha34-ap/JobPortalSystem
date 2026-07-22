package com.jobportal.jobportalsystem.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jobportal.jobportalsystem.dto.ApplicationResponseDTO;
import com.jobportal.jobportalsystem.entity.Application;
import com.jobportal.jobportalsystem.exception.ResourceNotFoundException;
import com.jobportal.jobportalsystem.repository.ApplicationRepository;

@Service
public class ApplicationServiceImpl implements ApplicationService {

    @Autowired
    private ApplicationRepository applicationRepository;

    @Override
    public Application applyJob(Application application) {

        Integer userId = application.getUser().getId();
        Integer jobId = application.getJob().getId();

        if (applicationRepository.findByUserIdAndJobId(userId, jobId).isPresent()) {
            throw new RuntimeException("You have already applied for this job.");
        }

        application.setStatus("APPLIED");

        return applicationRepository.save(application);
    }

    @Override
    public List<ApplicationResponseDTO> getAllApplications() {

        return applicationRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public ApplicationResponseDTO getApplicationById(Integer id) {

        Application application = applicationRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Application not found with id : " + id));

        return convertToDTO(application);
    }

    @Override
    public List<ApplicationResponseDTO> getApplicationsByUser(Integer userId) {

        return applicationRepository.findByUserId(userId)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<ApplicationResponseDTO> getApplicationsByJob(Integer jobId) {

        return applicationRepository.findByJobId(jobId)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteApplication(Integer id) {

        Application application = applicationRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Application not found with id : " + id));

        applicationRepository.delete(application);
    }

    private ApplicationResponseDTO convertToDTO(Application application) {

        return new ApplicationResponseDTO(
                application.getId(),
                application.getStatus(),
                application.getUser().getId(),
                application.getUser().getFullName(),
                application.getUser().getEmail(),
                application.getJob().getId(),
                application.getJob().getTitle()
        );
    }
}