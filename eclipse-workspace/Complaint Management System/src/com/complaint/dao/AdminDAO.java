package com.complaint.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class AdminDAO {

    public void viewComplaints() {

        try {

            Connection con = DBConnection.getConnection();
           

            String query = "SELECT * FROM complaints";

            PreparedStatement ps = con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                int id = rs.getInt("complaintId");
                String description = rs.getString("description");
                String status = rs.getString("status");
                int userId = rs.getInt("userId");

                System.out.println(id + " " + description + " " + status + " " + userId);
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void updateComplaintStatus(int complaintId, String status) {

        try {

            Connection con = DBConnection.getConnection();
                    

            String query = "UPDATE complaints SET status=? WHERE complaintId=?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, status);
            ps.setInt(2, complaintId);

            ps.executeUpdate();

            System.out.println("Complaint status updated successfully");

            con.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}