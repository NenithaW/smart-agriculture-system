package com.smartagri.controller;

import com.smartagri.dao.UserDAO;
import com.smartagri.entity.User;


public class LoginController {
    private UserDAO userDAO = new UserDAO();

    public User authenticate(String username, String password) throws Exception {
        if (username == null || username.isEmpty() || password == null || password.isEmpty()) {
            throw new IllegalArgumentException("Username and Password cannot be empty");
        }
        return userDAO.login(username, password);
    }
}
