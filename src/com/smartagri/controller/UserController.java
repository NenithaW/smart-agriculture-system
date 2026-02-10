package com.smartagri.controller;

import com.smartagri.dao.UserDAO;
import com.smartagri.entity.User;
import java.util.List;

public class UserController {
    private UserDAO userDAO;

    public UserController() {
        this.userDAO = new UserDAO();
    }

    public boolean addUser(String username, String password, String role) throws Exception {
        if (username == null || username.isEmpty() || password == null || password.isEmpty()) {
            throw new IllegalArgumentException("Username and Password cannot be empty");
        }
        User user = new User();
        user.setUsername(username);
        user.setPassword(password);
        user.setRole(role);
        return userDAO.addUser(user);
    }

    public List<User> getAllUsers() throws Exception {
        return userDAO.getAllUsers();
    }

    public boolean deleteUser(int id) throws Exception {
        return userDAO.deleteUser(id);
    }
}
