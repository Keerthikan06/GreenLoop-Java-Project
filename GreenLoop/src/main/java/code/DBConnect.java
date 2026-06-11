/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package code;

import java.sql.Connection;
import java.sql.DriverManager;

/**
 *
 * @author workspace2
 */
public class DBConnect {
    
    public static Connection getConnection() {
        Connection con = null;

        String url = "jdbc:mysql://localhost:3306/GreenLoop";
        String user = "root";
        String pass = "";   // XAMPP default

        try {
            con = DriverManager.getConnection(url, user, pass);
            System.out.println("Connected to MySQL!");
        } catch (Exception e) {
            System.out.println("Connection error: " + e.getMessage());
        }

        return con;
    }

    public static void main(String[] args) {
        getConnection();
        
        
    }
    
}
