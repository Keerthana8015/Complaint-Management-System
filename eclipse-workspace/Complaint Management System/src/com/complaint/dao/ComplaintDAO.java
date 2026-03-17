package com.complaint.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import com.complaint.model.Complaint;

public class ComplaintDAO {

    public void addComplaint(Complaint complaint) {

        try {

            Connection con = DBConnection.getConnection();

            String query = "INSERT INTO complaints(complaintId,description,status,userId) VALUES(?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, complaint.getComplaintId());
            ps.setString(2, complaint.getDescription());
            ps.setString(3, complaint.getStatus());
            ps.setInt(4, complaint.getUserId());

            ps.executeUpdate();

            System.out.println("Complaint added successfully");

            con.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void viewComplaints() {

        try {

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/complaintdb", "root", "root");

            String query = "SELECT * FROM complaints";

            PreparedStatement ps = con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                System.out.println(
                        rs.getInt("complaintId") + " " +
                        rs.getString("description") + " " +
                        rs.getString("status") + " " +
                        rs.getInt("userId"));
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void updateStatus(int complaintId, String status) {

        try {

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/complaintdb", "root", "root");

            String query = "UPDATE complaints SET status=? WHERE complaintId=?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, status);
            ps.setInt(2, complaintId);

            ps.executeUpdate();

            System.out.println("Complaint status updated");

            con.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}