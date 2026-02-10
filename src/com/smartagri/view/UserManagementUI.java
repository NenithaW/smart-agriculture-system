package com.smartagri.view;

import com.smartagri.controller.UserController;
import com.smartagri.entity.User;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class UserManagementUI extends JFrame {
    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JComboBox<String> cmbRole;
    private JTable table;
    private DefaultTableModel tableModel;
    private UserController controller;

    public UserManagementUI() {
        this.controller = new UserController();
        setTitle("Smart Agri - User Management");
        setSize(800, 600);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Header
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(155, 89, 182)); // Amethyst
        JLabel lblTitle = new JLabel("User Management");
        lblTitle.setForeground(Color.WHITE);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 24));
        headerPanel.add(lblTitle);
        add(headerPanel, BorderLayout.NORTH);

        // Input Panel
        JPanel inputPanel = new JPanel(new GridLayout(4, 2, 10, 10));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Add New User"));
        inputPanel.setBackground(Color.WHITE);

        inputPanel.add(new JLabel("Username:"));
        txtUsername = new JTextField();
        inputPanel.add(txtUsername);

        inputPanel.add(new JLabel("Password:"));
        txtPassword = new JPasswordField();
        inputPanel.add(txtPassword);

        inputPanel.add(new JLabel("Role:"));
        cmbRole = new JComboBox<>(new String[]{"Administrator", "Farmer", "Viewer"});
        inputPanel.add(cmbRole);

        JButton btnAdd = new JButton("Add User");
        btnAdd.setBackground(new Color(46, 204, 113)); // Emerald
        btnAdd.setForeground(Color.WHITE);
        btnAdd.addActionListener(e -> addUser());
        inputPanel.add(btnAdd);

        add(inputPanel, BorderLayout.SOUTH);

        // Table Panel
        tableModel = new DefaultTableModel(new String[]{"ID", "Username", "Role", "Action"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(tableModel);
        table.setRowHeight(25);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        table.getTableHeader().setBackground(new Color(52, 152, 219)); // Peter River
        table.getTableHeader().setForeground(Color.WHITE);
        
        // Add Delete menu item
        JPopupMenu popupMenu = new JPopupMenu();
        JMenuItem deleteItem = new JMenuItem("Delete User");
        deleteItem.addActionListener(e -> deleteSelectedUser());
        popupMenu.add(deleteItem);
        table.setComponentPopupMenu(popupMenu);

        add(new JScrollPane(table), BorderLayout.CENTER);

        loadUsers();
    }

    private void addUser() {
        try {
            String username = txtUsername.getText();
            String password = new String(txtPassword.getPassword());
            String role = (String) cmbRole.getSelectedItem();

            if (controller.addUser(username, password, role)) {
                JOptionPane.showMessageDialog(this, "User Added Successfully!");
                loadUsers();
                clearFields();
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    private void deleteSelectedUser() {
        try {
            int selectedRow = table.getSelectedRow();
            if (selectedRow != -1) {
                int id = (int) tableModel.getValueAt(selectedRow, 0);
                if (id == 1) { // Prevent deleting default admin
                     JOptionPane.showMessageDialog(this, "Cannot delete default Administrator.");
                     return;
                }
                if (controller.deleteUser(id)) {
                    JOptionPane.showMessageDialog(this, "User Deleted Successfully!");
                    loadUsers();
                }
            } else {
                 JOptionPane.showMessageDialog(this, "Please select a user to delete.");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error deleting user: " + e.getMessage());
        }
    }

    private void loadUsers() {
        try {
            List<User> users = controller.getAllUsers();
            tableModel.setRowCount(0);
            for (User u : users) {
                tableModel.addRow(new Object[]{u.getId(), u.getUsername(), u.getRole(), "Right-click to Delete"});
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void clearFields() {
        txtUsername.setText("");
        txtPassword.setText("");
        cmbRole.setSelectedIndex(0);
    }
}
