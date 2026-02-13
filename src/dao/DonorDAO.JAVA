package com.bloodbank.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.bloodbank.model.Donor;
import com.bloodbank.util.DBConnection;

public class DonorDAO {

    public static boolean addDonor(Donor donor) {
        boolean status = false;

        String sql = "INSERT INTO donor (name, age, blood_group, phone, city, last_donation) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, donor.getName());
            ps.setInt(2, donor.getAge());
            ps.setString(3, donor.getBloodGroup());
            ps.setString(4, donor.getPhone());
            ps.setString(5, donor.getCity());
            ps.setDate(6, donor.getLastDonation());

            int rows = ps.executeUpdate();
            status = rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return status;
    }
}
