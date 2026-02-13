package com.bloodbank.model;

import java.sql.Date;

public class Donor {

    private int donorId;   // NEW
    private String name;
    private int age;
    private String bloodGroup;
    private String phone;
    private String city;
    private Date lastDonation;

    // Constructor
    public Donor(String name, int age, String bloodGroup, String phone, String city) {
        this.name = name;
        this.age = age;
        this.bloodGroup = bloodGroup;
        this.phone = phone;
        this.city = city;
        this.lastDonation = null;
    }

    // GETTERS
    public int getDonorId() { return donorId; }   // NEW
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getBloodGroup() { return bloodGroup; }
    public String getPhone() { return phone; }
    public String getCity() { return city; }
    public Date getLastDonation() { return lastDonation; }

    // SETTERS
    public void setDonorId(int donorId) { this.donorId = donorId; }   // NEW
    public void setLastDonation(Date lastDonation) { this.lastDonation = lastDonation; }
}
