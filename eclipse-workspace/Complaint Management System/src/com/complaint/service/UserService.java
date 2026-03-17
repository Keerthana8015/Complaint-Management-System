package com.complaint.service;

import com.complaint.dao.UserDAO;
import com.complaint.model.User;

public class UserService {

    UserDAO userDAO = new UserDAO();

    public void registerUser(User user) {

        userDAO.addUser(user);

        System.out.println("User registered successfully");
    }
}