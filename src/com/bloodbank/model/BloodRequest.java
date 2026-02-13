package com.bloodbank.model;

public class BloodRequest {

    private String patientName;
    private String bloodGroup;
    private int quantity;

    public BloodRequest(String patientName, String bloodGroup, int quantity) {
        this.patientName = patientName;
        this.bloodGroup = bloodGroup;
        this.quantity = quantity;
    }

    public String getPatientName() {
        return patientName;
    }

    public String getBloodGroup() {
        return bloodGroup;
    }

    public int getQuantity() {
        return quantity;
    }
}
