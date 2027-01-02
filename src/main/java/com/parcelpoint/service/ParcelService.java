package com.parcelpoint.service;

import com.parcelpoint.dao.ParcelDAO;
import com.parcelpoint.model.Parcel;

import java.sql.SQLException;
import java.util.List;

public class ParcelService {

    private final ParcelDAO parcelDAO = new ParcelDAO();

    public List<Parcel> getAllParcels() throws SQLException {
        return parcelDAO.getAllParcels();
    }
}