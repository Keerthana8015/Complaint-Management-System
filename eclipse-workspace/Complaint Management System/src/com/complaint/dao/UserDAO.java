package com.complaint.dao;

import java.sql.Connection;

import java.sql.PreparedStatement;
import com.complaint.model.User;

public class UserDAO {

    public void addUser(User user) {

        try {

            Connection con = DBConnection.getConnection();                    
            String query = "INSERT INTO users(userId, name, email) VALUES (?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, user.getUserId());
            ps.setString(2, user.getName());
            ps.setString(3, user.getEmail());

            ps.executeUpdate();

            System.out.println("User added successfully");

            con.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}