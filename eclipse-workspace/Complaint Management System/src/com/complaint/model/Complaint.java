package com.complaint.model;

public class Complaint {

    private int complaintId;
    private String description;
    private String status;
    private int userId;
    // Constructor
    public Complaint(int complaintId, String description, int userId) {
        this.complaintId = complaintId;
        this.description = description;
        this.userId = userId;
        this.status = "Pending";
    }
    // Getter methods
    public int getComplaintId() {
        return complaintId;
    }
    public String getDescription() {
        return description;
    }
    public String getStatus() {
        return status;
    }
    public int getUserId() {
        return userId;
    }
    // Setter method
    public void setStatus(String status) {
        this.status = status;
    }
}