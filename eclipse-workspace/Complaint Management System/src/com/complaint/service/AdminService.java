package com.complaint.service;

import com.complaint.dao.AdminDAO;

public class AdminService {

    AdminDAO adminDAO = new AdminDAO();

    public void viewComplaints() {

        adminDAO.viewComplaints();
    }

    public void updateComplaintStatus(int complaintId, String status) {

        adminDAO.updateComplaintStatus(complaintId, status);

   
    }
}
