package com.wipro.train.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBUtil {
    private static final String URL = "jdbc:mysql://localhost:3306/train_reservation?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";       
    private static final String PASS = "vish2006";   

    
    public static Connection getDBConnection() {
        Connection con = null;
        try {
            
            Class.forName("com.mysql.cj.jdbc.Driver");

            
            con = DriverManager.getConnection(URL, USER, PASS);
            System.out.println("Database connection established successfully.");
        } catch (ClassNotFoundException e) {
            System.out.println("MySQL Driver not found. Please add mysql-connector-j.jar to WEB-INF/lib.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("Database connection failed: " + e.getMessage());
            e.printStackTrace();
        }
        return con;
    }
}