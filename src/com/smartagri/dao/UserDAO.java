package com.smartagri.dao;

import com.smartagri.entity.User;
import com.smartagri.util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserDAO {

    public User login(String username, String password) throws SQLException, ClassNotFoundException {
        Connection connection = DBConnection.getInstance().getConnection();
        String sql = "SELECT * FROM users WHERE username = ? AND password = ?";
        PreparedStatement pstm = connection.prepareStatement(sql);
        pstm.setString(1, username);
        pstm.setString(2, password);
        ResultSet rst = pstm.executeQuery();

        if (rst.next()) {
            return new User(
                rst.getInt("id"),
                rst.getString("username"),
                rst.getString("password"),
                rst.getString("role")
            );
        }
        return null;
    }

    public boolean addUser(User user) throws SQLException, ClassNotFoundException {
        Connection connection = DBConnection.getInstance().getConnection();
        String sql = "INSERT INTO users (username, password, role) VALUES (?, ?, ?)";
        PreparedStatement pstm = connection.prepareStatement(sql);
        pstm.setString(1, user.getUsername());
        pstm.setString(2, user.getPassword());
        pstm.setString(3, user.getRole());
        return pstm.executeUpdate() > 0;
    }

    public List<User> getAllUsers() throws SQLException, ClassNotFoundException {
        Connection connection = DBConnection.getInstance().getConnection();
        String sql = "SELECT * FROM users";
        Statement stm = connection.createStatement();
        ResultSet rst = stm.executeQuery(sql);
        List<User> userList = new ArrayList<>();
        while (rst.next()) {
            userList.add(new User(
                rst.getInt("id"),
                rst.getString("username"),
                rst.getString("password"),
                rst.getString("role")
            ));
        }
        return userList;
    }

    public boolean deleteUser(int id) throws SQLException, ClassNotFoundException {
        Connection connection = DBConnection.getInstance().getConnection();
        String sql = "DELETE FROM users WHERE id = ?";
        PreparedStatement pstm = connection.prepareStatement(sql);
        pstm.setInt(1, id);
        return pstm.executeUpdate() > 0;
    }
}
