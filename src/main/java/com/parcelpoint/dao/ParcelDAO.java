package com.parcelpoint.dao;

import com.parcelpoint.util.DBConnection;
import com.parcelpoint.model.Parcel;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ParcelDAO {

    public List<Parcel> getAllParcels() throws SQLException {

        List<Parcel> parcels = new ArrayList<>();

        String sql = "SELECT * FROM parcels ORDER BY parcel_id";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {

                Parcel parcel = new Parcel();

                parcel.setParcelId(resultSet.getInt("parcel_id"));
                parcel.setTrackingNo(resultSet.getString("tracking_no"));
                parcel.setSenderName(resultSet.getString("sender_name"));
                parcel.setSenderPhone(resultSet.getString("sender_phone"));
                parcel.setReceiverName(resultSet.getString("receiver_name"));
                parcel.setReceiverCity(resultSet.getString("receiver_city"));
                parcel.setWeightKg(resultSet.getBigDecimal("weight_kg"));
                parcel.setCharge(resultSet.getBigDecimal("charge"));
                parcel.setStatus(resultSet.getString("status"));
                parcel.setBookedOn(resultSet.getDate("booked_on").toLocalDate());

                parcels.add(parcel);
            }
        }

        return parcels;
    }
}