package com.complaint.model;

public class Admin {

    private int adminId;
    private String name;
    private String email;
    // Constructor
    public Admin(int adminId, String name, String email) {
        this.adminId = adminId;
        this.name = name;
        this.email = email;
    }
    // Getter methods
    public int getAdminId() {
        return adminId;
    }
    public String getName() {
        return name;
    }
    public String getEmail() {
        return email;
    }
    // Setter methods
    public void setName(String name) {
        this.name = name;
    }
    public void setEmail(String email) {
        this.email = email;
    }
}