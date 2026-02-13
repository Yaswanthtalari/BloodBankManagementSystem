package com.bloodbank.util;

import java.sql.Connection;

public class TestDB {
    public static void main(String[] args) {
        Connection con = DBConnection.getConnection();
        if (con != null) {
           System.out.println("JDBC connection test SUCCESS");

        } else {
           System.out.println("JDBC connection test FAILED");

        }
    }
}
