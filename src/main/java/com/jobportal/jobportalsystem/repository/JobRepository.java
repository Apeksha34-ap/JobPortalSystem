package com.jobportal.jobportalsystem.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jobportal.jobportalsystem.entity.Job;

public interface JobRepository extends JpaRepository<Job, Integer> {

    // Search Jobs by Location
    List<Job> findByLocation(String location);

    // Search Jobs by Title
    List<Job> findByTitle(String title);

}