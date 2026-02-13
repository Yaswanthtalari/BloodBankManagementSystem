package com.bloodbank.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.bloodbank.util.DBConnection;

public class BloodStockDAO {

    // 🔹 Method 1: View blood stock
    public static void viewStock() {

        String sql = "SELECT * FROM blood_stock";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\nBlood Stock Available:");
            System.out.println("----------------------");

            while (rs.next()) {
                System.out.println(
                    rs.getString("blood_group") + " : " +
                    rs.getInt("quantity") + " units"
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 🔹 Method 2: Update blood stock (STEP 7.1)
    public static boolean updateStock(String bloodGroup, int units) {

        String sql = "UPDATE blood_stock SET quantity = quantity + ? WHERE blood_group = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, units);
            ps.setString(2, bloodGroup);

            int rows = ps.executeUpdate();
            return rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
}
