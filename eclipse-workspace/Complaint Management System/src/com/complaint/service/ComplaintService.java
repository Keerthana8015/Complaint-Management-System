package com.complaint.service;

import com.complaint.dao.ComplaintDAO;
import com.complaint.model.Complaint;

public class ComplaintService {

    ComplaintDAO complaintDAO = new ComplaintDAO();

    public void registerComplaint(Complaint complaint) {

        complaintDAO.addComplaint(complaint);

        System.out.println("Complaint registered successfully");
    }

    public void viewComplaints() {

        complaintDAO.viewComplaints();
    }

    public void updateStatus(int complaintId, String status) {

        complaintDAO.updateStatus(complaintId, status);
    }
}