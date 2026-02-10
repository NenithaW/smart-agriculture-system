package com.smartagri.dao;

import com.smartagri.entity.Crop;
import com.smartagri.util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CropDAO {

    public boolean saveCrop(Crop crop) throws SQLException, ClassNotFoundException {
        Connection connection = DBConnection.getInstance().getConnection();
        String sql = "INSERT INTO crops (farmer_id, season_id, crop_name, land_area, expected_harvest_date, expected_quantity) VALUES (?, ?, ?, ?, ?, ?)";
        PreparedStatement pstm = connection.prepareStatement(sql);
        // Defaulting farmer_id and season_id for now as they might not be fully implemented in UI
        pstm.setInt(1, crop.getFarmerId() > 0 ? crop.getFarmerId() : 1); 
        pstm.setInt(2, crop.getSeasonId() > 0 ? crop.getSeasonId() : 1);
        pstm.setString(3, crop.getCropName());
        pstm.setDouble(4, crop.getLandArea());
        pstm.setDate(5, new java.sql.Date(crop.getExpectedHarvestDate().getTime()));
        pstm.setDouble(6, crop.getExpectedQuantity());
        return pstm.executeUpdate() > 0;
    }

    public List<Crop> getAllCrops() throws SQLException, ClassNotFoundException {
        Connection connection = DBConnection.getInstance().getConnection();
        String sql = "SELECT * FROM crops";
        Statement stm = connection.createStatement();
        ResultSet rst = stm.executeQuery(sql);
        List<Crop> cropList = new ArrayList<>();
        while (rst.next()) {
            cropList.add(new Crop(
                rst.getInt("id"),
                rst.getInt("farmer_id"),
                rst.getInt("season_id"),
                rst.getString("crop_name"),
                rst.getDouble("land_area"),
                rst.getDate("expected_harvest_date"),
                rst.getDouble("expected_quantity")
            ));
        }
        return cropList;
    }
}
