/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package code;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

/**
 *
 * @author workspace2
 */
public class Clients {
    
    // Database schema columns ku exact ah map aagura variables
    private int cId;
    private String cBusinessName;
    private String cContactName;
    private String cEmail;
    private String cPhone;
    private String cAddress;

    // Default Constructor
    public Clients() {}

    // Main Constructor used by your button (cId is AUTO_INCREMENT, so skipped here)
    public Clients(String cBusinessName, String cContactName, String cEmail, String cPhone, String cAddress) {
        this.cBusinessName = cBusinessName;
        this.cContactName = cContactName;
        this.cEmail = cEmail;
        this.cPhone = cPhone;
        this.cAddress = cAddress;
    }

    /**
     * Internal boolean method to search if the business name already exists
     */
    private boolean checkClientExists() {
        boolean exists = false;
        // clients table la business name unique ah irukka nu check pannuthu
        String query = "SELECT * FROM clients WHERE c_business_name = ?";
        
        try (Connection con = DBConnect.getConnection();
             PreparedStatement pst = con.prepareStatement(query)) {
            
            pst.setString(1, this.cBusinessName);
            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    exists = true; 
                }
            }
        } catch (Exception e) {
            System.out.println("Error searching database: " + e.getMessage());
        }
        return exists;
    }

    /**
     * Core control method called by your button.
     * It checks if the client exists, and adds it if it doesn't.
     */
    public boolean checkAndAddClient(JFrame parentFrame) {
        // 1. Search the database first
        if (checkClientExists()) {
            JOptionPane.showMessageDialog(parentFrame, 
                "Client Business '" + this.cBusinessName + "' already exists in the database!", 
                "Duplicate Found", JOptionPane.WARNING_MESSAGE);
            return false; 
        }

        // 2. If it doesn't exist, execute the INSERT INTO statement (c_id is AUTO_INCREMENT)
        String insertQuery = "INSERT INTO clients (c_business_name, c_contact_name, c_email, c_phone, c_address) VALUES (?, ?, ?, ?, ?)";
        
        try (Connection con = DBConnect.getConnection();
             PreparedStatement pst = con.prepareStatement(insertQuery)) {
            
            pst.setString(1, this.cBusinessName);
            pst.setString(2, this.cContactName);
            pst.setString(3, this.cEmail);
            pst.setString(4, this.cPhone);
            pst.setString(5, this.cAddress);
            
            int rows = pst.executeUpdate();
            if (rows > 0) {
                JOptionPane.showMessageDialog(parentFrame, 
                    "Client '" + this.cBusinessName + "' added successfully!", 
                    "Success", JOptionPane.INFORMATION_MESSAGE);
                return true;
            }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(parentFrame, 
                "Database error while saving: " + e.getMessage(), 
                "Database Error", JOptionPane.ERROR_MESSAGE);
        }
        
        return false;
    }

    
}
