package com.eazydeals.helper;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConnectionProvider {

    private static Connection con = null;

    public static Connection getConnection() {

        try {

            if (con == null) {

                Class.forName("com.mysql.cj.jdbc.Driver");

                con = DriverManager.getConnection(
                        "jdbc:mysql://localhost:3306/eazydeals",
                        "root",
                        "Vindhya@8105981934"
                );

                System.out.println("Database Connected Successfully!");

            }

        } catch (Exception e) {

            e.printStackTrace();

        }

        return con;
    }
}