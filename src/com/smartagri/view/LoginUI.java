package com.smartagri.view;

import com.smartagri.controller.LoginController;
import com.smartagri.entity.User;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class LoginUI extends JFrame {
    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JButton btnLogin;
    private LoginController controller;

    public LoginUI() {
        controller = new LoginController();
        setTitle("Smart Agri - Login");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0; gbc.gridy = 0;
        add(new JLabel("Username:"), gbc);

        gbc.gridx = 1;
        txtUsername = new JTextField(15);
        add(txtUsername, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        add(new JLabel("Password:"), gbc);

        gbc.gridx = 1;
        txtPassword = new JPasswordField(15);
        add(txtPassword, gbc);

        gbc.gridx = 1; gbc.gridy = 2;
        btnLogin = new JButton("Login");
        btnLogin.setBackground(new Color(46, 204, 113));
        btnLogin.setForeground(Color.WHITE);
        btnLogin.addActionListener(this::performLogin);
        add(btnLogin, gbc);
    }

    private void performLogin(ActionEvent e) {
        String username = txtUsername.getText();
        String password = new String(txtPassword.getPassword());

        try {
            User user = controller.authenticate(username, password);
            if (user != null) {
                JOptionPane.showMessageDialog(this, "Login Successful! Role: " + user.getRole());
                new DashboardUI(user).setVisible(true);
                this.dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Invalid Username or Password", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception ex) {
            if (ex.getMessage().contains("MySQL JDBC Driver not found")) {
                int choice = JOptionPane.showConfirmDialog(this, 
                    "Database Driver Missing!\n\nThe application needs 'mysql-connector-j.jar' to connect to the database.\n" +
                    "I can try to download it for you automatically.\n\n" +
                    "Do you want to run the 'install_dependencies.bat' script now?",
                    "Missing Dependency", JOptionPane.YES_NO_OPTION, JOptionPane.ERROR_MESSAGE);
                
                if (choice == JOptionPane.YES_OPTION) {
                    try {
                        Runtime.getRuntime().exec("cmd /c start install_dependencies.bat");
                        JOptionPane.showMessageDialog(this, "Installer started! Please wait for it to finish, then restart the application.");
                        System.exit(0);
                    } catch (Exception ex2) {
                        JOptionPane.showMessageDialog(this, "Failed to run installer: " + ex2.getMessage());
                    }
                }
            } else {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(), "System Error", JOptionPane.ERROR_MESSAGE);
                ex.printStackTrace();
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LoginUI().setVisible(true));
    }
}
