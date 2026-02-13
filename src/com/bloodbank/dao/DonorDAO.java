package com.bloodbank.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.bloodbank.model.Donor;
import com.bloodbank.util.DBConnection;

public class DonorDAO {

    // =========================
    // 1️ Add Donor
    // =========================
    public static boolean addDonor(Donor donor) {

        String sql = "INSERT INTO donor(name, age, blood_group, phone, city) VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, donor.getName());
            ps.setInt(2, donor.getAge());
            ps.setString(3, donor.getBloodGroup());
            ps.setString(4, donor.getPhone());
            ps.setString(5, donor.getCity());

            int rows = ps.executeUpdate();
            return rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Database Insert Failed: " + e.getMessage());
        }
    }

    // =========================
    // 2️ View All Donors
    // =========================
    public static List<Donor> getAllDonors() {

        List<Donor> list = new ArrayList<>();

        String sql = "SELECT * FROM donor";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Donor d = new Donor(
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getString("blood_group"),
                        rs.getString("phone"),
                        rs.getString("city")
                );

                d.setDonorId(rs.getInt("donor_id"));

                list.add(d);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // =========================
    // 3️ Search Donor by Blood Group
    // =========================
    public static List<Donor> searchByBloodGroup(String bloodGroup) {

        List<Donor> list = new ArrayList<>();

        String sql = "SELECT * FROM donor WHERE blood_group = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, bloodGroup);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Donor d = new Donor(
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getString("blood_group"),
                        rs.getString("phone"),
                        rs.getString("city")
                );

                d.setDonorId(rs.getInt("donor_id"));

                list.add(d);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // =========================
    // 4️ Delete Donor
    // =========================
    public static boolean deleteDonor(int donorId) {

        String sql = "DELETE FROM donor WHERE donor_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, donorId);

            int rows = ps.executeUpdate();
            return rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
}
