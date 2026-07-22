package com.jobportal.jobportalsystem.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jobportal.jobportalsystem.entity.Application;

public interface ApplicationRepository extends JpaRepository<Application, Integer> {

    Optional<Application> findByUserIdAndJobId(Integer userId, Integer jobId);

    List<Application> findByUserId(Integer userId);

    List<Application> findByJobId(Integer jobId);
}