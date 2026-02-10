package com.smartagri.controller;

import com.smartagri.dao.CropDAO;
import com.smartagri.entity.Crop;
import java.util.List;

public class CropController {
    private CropDAO cropDAO;

    public CropController() {
        this.cropDAO = new CropDAO();
    }

    public boolean addCrop(Crop crop) throws Exception {
        // Basic validation
        if (crop.getCropName() == null || crop.getCropName().isEmpty()) {
            throw new IllegalArgumentException("Crop name cannot be empty");
        }
        if (crop.getLandArea() <= 0) {
            throw new IllegalArgumentException("Land area must be greater than 0");
        }
        return cropDAO.saveCrop(crop);
    }

    public List<Crop> getAllCrops() throws Exception {
        return cropDAO.getAllCrops();
    }
}
