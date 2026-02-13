package com.bloodbank.test;

import com.bloodbank.dao.BloodRequestDAO;
import com.bloodbank.model.BloodRequest;

public class AddRequestTest {
    public static void main(String[] args) {

        BloodRequest req = new BloodRequest(
            "Patient A",
            "O+",
            2
        );

        if (BloodRequestDAO.addRequest(req)) {
            System.out.println("Blood request added successfully");
        } else {
            System.out.println("Failed to add blood request");
        }
    }
}
