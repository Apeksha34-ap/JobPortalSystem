package com.jobportal.jobportalsystem.dto;

public class JobResponseDTO {


    private Integer id;

    private String title;

    private String description;

    private String location;

    private String salary;

    private String companyName;



    public JobResponseDTO() {
    }



    public JobResponseDTO(
            Integer id,
            String title,
            String description,
            String location,
            String salary,
            String companyName) {

        this.id = id;
        this.title = title;
        this.description = description;
        this.location = location;
        this.salary = salary;
        this.companyName = companyName;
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



    public String getCompanyName() {
        return companyName;
    }


    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

}