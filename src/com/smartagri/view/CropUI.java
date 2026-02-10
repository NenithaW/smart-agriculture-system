package com.smartagri.view;

import com.smartagri.controller.CropController;
import com.smartagri.entity.Crop;
import com.smartagri.entity.User;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.Date;
import java.util.List;

public class CropUI extends JFrame {
    private JTextField txtCropName;
    private JTextField txtLandArea;
    private JTextField txtQuantity;
    private JTable table;
    private DefaultTableModel tableModel;
    private CropController controller;
    private User currentUser;

    public CropUI(User user) {
        this.currentUser = user;
        this.controller = new CropController();
        setTitle("Smart Agri - Crop Management");
        setSize(800, 600);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE); // Close only this window
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Input Panel
        JPanel inputPanel = new JPanel(new GridLayout(4, 2, 10, 10));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Add New Crop"));
        
        inputPanel.add(new JLabel("Crop Name:"));
        txtCropName = new JTextField();
        inputPanel.add(txtCropName);

        inputPanel.add(new JLabel("Land Area (Acres):"));
        txtLandArea = new JTextField();
        inputPanel.add(txtLandArea);

        inputPanel.add(new JLabel("Expected Quantity (kg):"));
        txtQuantity = new JTextField();
        inputPanel.add(txtQuantity);

        JButton btnAdd = new JButton("Add Crop");
        btnAdd.addActionListener(e -> addCrop());
        inputPanel.add(btnAdd);

        add(inputPanel, BorderLayout.NORTH);

        // Table Panel
        tableModel = new DefaultTableModel(new String[]{"ID", "Crop Name", "Land Area", "Quantity", "Harvest Date"}, 0);
        table = new JTable(tableModel);
        add(new JScrollPane(table), BorderLayout.CENTER);

        loadCrops();
    }

    private void addCrop() {
        try {
            String name = txtCropName.getText();
            double area = Double.parseDouble(txtLandArea.getText());
            double quantity = Double.parseDouble(txtQuantity.getText());
            
            Crop crop = new Crop();
            crop.setCropName(name);
            crop.setLandArea(area);
            crop.setExpectedQuantity(quantity);
            crop.setExpectedHarvestDate(new Date()); // Default to now for simplicity, ideally use DatePicker
            crop.setFarmerId(1); // Hardcoded for demo, normally from currentUser check
            crop.setSeasonId(1); // Hardcoded for demo

            if(controller.addCrop(crop)) {
                JOptionPane.showMessageDialog(this, "Crop Added Successfully!");
                loadCrops();
                clearFields();
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter valid numbers for Area and Quantity.");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    private void loadCrops() {
        try {
            List<Crop> crops = controller.getAllCrops();
            tableModel.setRowCount(0);
            for (Crop c : crops) {
                tableModel.addRow(new Object[]{
                    c.getId(), c.getCropName(), c.getLandArea(), c.getExpectedQuantity(), c.getExpectedHarvestDate()
                });
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void clearFields() {
        txtCropName.setText("");
        txtLandArea.setText("");
        txtQuantity.setText("");
    }
}
