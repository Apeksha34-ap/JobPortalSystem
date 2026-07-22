package com.jobportal.jobportalsystem.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

@Entity
public class Job {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;


    @NotBlank(message = "Job title is required")
    private String title;


    @NotBlank(message = "Job description is required")
    private String description;


    @NotBlank(message = "Job location is required")
    private String location;


    @NotBlank(message = "Salary is required")
    private String salary;



    @ManyToOne
    @JoinColumn(name = "company_id")
    private Company company;



    public Job() {
    }



    public Job(Integer id, String title, String description, String location, String salary, Company company) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.location = location;
        this.salary = salary;
        this.company = company;
    }



    public Integer getId() {
        return id;
    }


    public void setId(Integer id) {
        this.id = id;
    }



    public String getTitle() {
        return title;
    }


    public void setTitle(String title) {
        this.title = title;
    }



    public String getDescription() {
        return description;
    }


    public void setDescription(String description) {
        this.description = description;
    }



    public String getLocation() {
        return location;
    }


    public void setLocation(String location) {
        this.location = location;
    }



    public String getSalary() {
        return salary;
    }


    public void setSalary(String salary) {
        this.salary = salary;
    }



    public Company getCompany() {
        return company;
    }


    public void setCompany(Company company) {
        this.company = company;
    }

}