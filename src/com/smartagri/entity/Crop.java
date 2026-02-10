package com.smartagri.entity;

import java.util.Date;

public class Crop {
    private int id;
    private int farmerId;
    private int seasonId;
    private String cropName;
    private double landArea;
    private Date expectedHarvestDate;
    private double expectedQuantity;

    public Crop() {}

    public Crop(int id, int farmerId, int seasonId, String cropName, double landArea, Date expectedHarvestDate, double expectedQuantity) {
        this.id = id;
        this.farmerId = farmerId;
        this.seasonId = seasonId;
        this.cropName = cropName;
        this.landArea = landArea;
        this.expectedHarvestDate = expectedHarvestDate;
        this.expectedQuantity = expectedQuantity;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getFarmerId() { return farmerId; }
    public void setFarmerId(int farmerId) { this.farmerId = farmerId; }
    public int getSeasonId() { return seasonId; }
    public void setSeasonId(int seasonId) { this.seasonId = seasonId; }
    public String getCropName() { return cropName; }
    public void setCropName(String cropName) { this.cropName = cropName; }
    public double getLandArea() { return landArea; }
    public void setLandArea(double landArea) { this.landArea = landArea; }
    public Date getExpectedHarvestDate() { return expectedHarvestDate; }
    public void setExpectedHarvestDate(Date expectedHarvestDate) { this.expectedHarvestDate = expectedHarvestDate; }
    public double getExpectedQuantity() { return expectedQuantity; }
    public void setExpectedQuantity(double expectedQuantity) { this.expectedQuantity = expectedQuantity; }
}
