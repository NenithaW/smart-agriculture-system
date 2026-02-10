package com.smartagri.view;

import com.smartagri.entity.User;
import javax.swing.*;
import java.awt.*;

public class DashboardUI extends JFrame {
    private User currentUser;

    public DashboardUI(User user) {
        this.currentUser = user;
        setTitle("Smart Agri - Dashboard");
        setSize(1000, 700);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Header
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(44, 62, 80)); // Cobalt Blue
        headerPanel.setPreferredSize(new Dimension(800, 70));
        headerPanel.setLayout(new FlowLayout(FlowLayout.LEFT, 20, 15));
        
        JLabel lblTitle = new JLabel("Smart Agriculture System");
        lblTitle.setForeground(Color.WHITE);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 28));
        headerPanel.add(lblTitle);
        add(headerPanel, BorderLayout.NORTH);

        // Sidebar
        JPanel sidebarPanel = new JPanel();
        sidebarPanel.setLayout(new GridLayout(6, 1, 5, 5));
        sidebarPanel.setPreferredSize(new Dimension(220, 0));
        sidebarPanel.setBackground(new Color(52, 73, 94)); // Dark Blue

        JButton btnHome = createSidebarButton("Home", new Color(52, 152, 219));
        JButton btnCrops = createSidebarButton("Crop Management", new Color(46, 204, 113));
        JButton btnUsers = createSidebarButton("User Management", new Color(155, 89, 182));
        JButton btnReports = createSidebarButton("Reports", new Color(230, 126, 34));
        JButton btnLogout = createSidebarButton("Logout", new Color(231, 76, 60));

        sidebarPanel.add(btnHome);
        sidebarPanel.add(btnCrops);
        if ("Administrator".equalsIgnoreCase(user.getRole()) || "admin".equalsIgnoreCase(user.getUsername())) {
             sidebarPanel.add(btnUsers);
        } else {
             sidebarPanel.add(new JLabel()); // Spacer
        }
        sidebarPanel.add(btnReports);
        sidebarPanel.add(new JLabel()); // Spacer
        sidebarPanel.add(btnLogout);
        add(sidebarPanel, BorderLayout.WEST);

        // Content Area
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new CardLayout());
        contentPanel.setBackground(new Color(236, 240, 241)); // Light Gray
        add(contentPanel, BorderLayout.CENTER);

        // Home Panel
        JPanel homePanel = new JPanel(new GridBagLayout());
        homePanel.setBackground(new Color(236, 240, 241));
        
        JPanel cardsPanel = new JPanel(new GridLayout(1, 3, 20, 20));
        cardsPanel.setOpaque(false);
        
        cardsPanel.add(createSummaryCard("Active Crops", "12", new Color(46, 204, 113)));
        cardsPanel.add(createSummaryCard("Pending Tasks", "5", new Color(241, 196, 15)));
        cardsPanel.add(createSummaryCard("System Users", "Active", new Color(52, 152, 219)));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0; gbc.gridy = 0;
        gbc.insets = new Insets(0, 0, 30, 0);
        JLabel welcomeLabel = new JLabel("Welcome back, " + user.getUsername() + "!");
        welcomeLabel.setFont(new Font("Segoe UI", Font.BOLD, 32));
        welcomeLabel.setForeground(new Color(44, 62, 80));
        homePanel.add(welcomeLabel, gbc);

        gbc.gridy = 1;
        homePanel.add(cardsPanel, gbc);

        contentPanel.add(homePanel, "Home");

        // Action Listeners
        btnHome.addActionListener(e -> {
            CardLayout cl = (CardLayout) contentPanel.getLayout();
            cl.show(contentPanel, "Home");
        });

        btnCrops.addActionListener(e -> new CropUI(currentUser).setVisible(true));
        
        btnUsers.addActionListener(e -> new UserManagementUI().setVisible(true));
        
        btnReports.addActionListener(e -> {
             String[] options = {"Crop Report", "User Report", "Farmer Report"};
             int choice = JOptionPane.showOptionDialog(this, "Select Report to Generate", "Reports",
                     JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, options, options[0]);

             if (choice == 0) {
                 new com.smartagri.controller.ReportController().generateCropListReport();
             } else if (choice == 1) {
                 new com.smartagri.controller.ReportController().generateUserListReport();
             } else if (choice == 2) {
                 new com.smartagri.controller.ReportController().generateFarmerListReport();
             }
        });

        btnLogout.addActionListener(e -> {
            dispose();
            new LoginUI().setVisible(true);
        });
    }

    private JButton createSidebarButton(String text, Color color) {
        JButton btn = new JButton(text);
        btn.setFocusPainted(false);
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        return btn;
    }

    private JPanel createSummaryCard(String title, String value, Color color) {
        JPanel card = new JPanel();
        card.setLayout(new BorderLayout());
        card.setBackground(color);
        card.setPreferredSize(new Dimension(200, 120));
        card.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel lblTitle = new JLabel(title);
        lblTitle.setForeground(Color.WHITE);
        lblTitle.setFont(new Font("Segoe UI", Font.PLAIN, 16));

        JLabel lblValue = new JLabel(value);
        lblValue.setForeground(Color.WHITE);
        lblValue.setFont(new Font("Segoe UI", Font.BOLD, 36));

        card.add(lblTitle, BorderLayout.NORTH);
        card.add(lblValue, BorderLayout.CENTER);
        
        return card;
    }
}
