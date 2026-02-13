package com.bloodbank.test;

import java.sql.Date;
import com.bloodbank.dao.DonorDAO;
import com.bloodbank.model.Donor;

public class AddDonorTest {
    public static void main(String[] args) {

        Donor donor = new Donor(
            "Rahul",
            25,
            "O+",
            "9876543210",
            "Hyderabad",
            Date.valueOf("2025-01-15")
        );

        boolean result = DonorDAO.addDonor(donor);

        if (result) {
            System.out.println("Donor added successfully");
        } else {
            System.out.println("Failed to add donor");
        }
    }
}
