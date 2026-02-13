package com.bloodbank.test;

import com.bloodbank.dao.BloodStockDAO;

public class UpdateStockTest {

    public static void main(String[] args) {

        boolean result = BloodStockDAO.updateStock("O+", 2);

        if (result) {
            System.out.println("Blood stock updated successfully");
        } else {
            System.out.println("Failed to update blood stock");
        }
    }
}
