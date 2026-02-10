package com.smartagri.controller;

import com.smartagri.util.DBConnection;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.view.JasperViewer;
import java.sql.Connection;
import java.util.HashMap;
import java.util.Map;
import javax.swing.JOptionPane;

public class ReportController {

    public void generateCropListReport() {
        generateReport("reports/CropListReport.jrxml", "Crop List");
    }

    public void generateUserListReport() {
        generateReport("reports/UserListReport.jrxml", "User List");
    }

    public void generateFarmerListReport() {
        generateReport("reports/FarmerListReport.jrxml", "Farmer List");
    }

    private void generateReport(String reportPath, String title) {
        try {
            Connection connection = DBConnection.getInstance().getConnection();
            
            JasperReport jasperReport = JasperCompileManager.compileReport(reportPath);
            
            Map<String, Object> parameters = new HashMap<>();
            parameters.put("ReportTitle", title);

            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, parameters, connection);
            
            JasperViewer.viewReport(jasperPrint, false); 
            
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error generating report: " + e.getMessage());
        }
    }
}
