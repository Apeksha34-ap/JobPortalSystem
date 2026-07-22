package com.jobportal.jobportalsystem.dto;

public class ApplicationResponseDTO {


    private Integer id;

    private String status;

    private Integer userId;

    private String userName;

    private String userEmail;

    private Integer jobId;

    private String jobTitle;



    public ApplicationResponseDTO() {
    }



    public ApplicationResponseDTO(
            Integer id,
            String status,
            Integer userId,
            String userName,
            String userEmail,
            Integer jobId,
            String jobTitle) {

        this.id = id;
        this.status = status;
        this.userId = userId;
        this.userName = userName;
        this.userEmail = userEmail;
        this.jobId = jobId;
        this.jobTitle = jobTitle;
    }



    public Integer getId() {
        return id;
    }


    public void setId(Integer id) {
        this.id = id;
    }



    public String getStatus() {
        return status;
    }


    public void setStatus(String status) {
        this.status = status;
    }



    public Integer getUserId() {
        return userId;
    }


    public void setUserId(Integer userId) {
        this.userId = userId;
    }



    public String getUserName() {
        return userName;
    }


    public void setUserName(String userName) {
        this.userName = userName;
    }



    public String getUserEmail() {
        return userEmail;
    }


    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }



    public Integer getJobId() {
        return jobId;
    }


    public void setJobId(Integer jobId) {
        this.jobId = jobId;
    }



    public String getJobTitle() {
        return jobTitle;
    }


    public void setJobTitle(String jobTitle) {
        this.jobTitle = jobTitle;
    }

}