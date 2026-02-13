package com.bloodbank.model;

import java.sql.Date;

public class Donor {
    private String name;
    private int age;
    private String bloodGroup;
    private String phone;
    private String city;
    private Date lastDonation;

    // Constructor
    public Donor(String name, int age, String bloodGroup, String phone, String city, Date lastDonation) {
        this.name = name;
        this.age = age;
        this.bloodGroup = bloodGroup;
        this.phone = phone;
        this.city = city;
        this.lastDonation = lastDonation;
    }

    // Getters
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getBloodGroup() { return bloodGroup; }
    public String getPhone() { return phone; }
    public String getCity() { return city; }
    public Date getLastDonation() { return lastDonation; }
}
