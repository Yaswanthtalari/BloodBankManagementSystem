package com.bloodbank.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.bloodbank.model.BloodRequest;
import com.bloodbank.util.DBConnection;

public class BloodRequestDAO {

    public static boolean addRequest(BloodRequest req) {

        String sql = "INSERT INTO blood_request (patient_name, blood_group, quantity, status) VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, req.getPatientName());
            ps.setString(2, req.getBloodGroup());
            ps.setInt(3, req.getQuantity());
            ps.setString(4, "PENDING"); // default status

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}
