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
public class DeliveryAgents {
   
    // Database schema columns ku exact ah map aagura variables
    private int dId;
    private String dName;
    private String dEmail;
    private String dPhone;
    private String dVehicleDetails;
    private String dStatus; // tinyint format-ku perfect ah match aagum

    // Default Constructor
    public DeliveryAgents() {}

    // Main Constructor used by your button (dId is AUTO_INCREMENT, so skipped here)
    public DeliveryAgents(String dName, String dEmail, String dPhone, String dVehicleDetails, String dStatus) {
        this.dName = dName;
        this.dEmail = dEmail;
        this.dPhone = dPhone;
        this.dVehicleDetails = dVehicleDetails;
        this.dStatus = dStatus;
    }

    /**
     * Internal boolean method to search if the delivery agent name already exists
     */
    private boolean checkAgentExists() {
        boolean exists = false;
        // delivery_agents table la d_name unique ah irukka nu check pannuthu
        String query = "SELECT * FROM delivery_agents WHERE d_name = ?";
        
        try (Connection con = DBConnect.getConnection();
             PreparedStatement pst = con.prepareStatement(query)) {
            
            pst.setString(1, this.dName);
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
     * It checks if the agent exists, and adds it if it doesn't.
     */
    public boolean checkAndAddAgent(JFrame parentFrame) {
        // 1. Search the database first
        if (checkAgentExists()) {
            JOptionPane.showMessageDialog(parentFrame, 
                "Delivery Agent '" + this.dName + "' already exists in the database!", 
                "Duplicate Found", JOptionPane.WARNING_MESSAGE);
            return false; 
        }

        // 2. If it doesn't exist, execute the INSERT INTO statement (d_id is AUTO_INCREMENT)
        String insertQuery = "INSERT INTO delivery_agents (d_name, d_email, d_phone, d_vehicle_details, d_status) VALUES (?,?, ?, ?, ?)";
        
        try (Connection con = DBConnect.getConnection();
             PreparedStatement pst = con.prepareStatement(insertQuery)) {
            
            pst.setString(1, this.dName);
            pst.setString(2, this.dEmail);
            pst.setString(3, this.dPhone);
            pst.setString(4, this.dVehicleDetails);
            pst.setString(5, this.dStatus);
            
            int rows = pst.executeUpdate();
            if (rows > 0) {
                JOptionPane.showMessageDialog(parentFrame, 
                    "Delivery Agent '" + this.dName + "' added successfully!", 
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
    
    /**
 * Static method called by your button to fetch all details for a selected name.
 */
public static DeliveryAgents getAgentDetailsByName(String name) {
    DeliveryAgents agent = null;
    String query = "SELECT * FROM delivery_agents WHERE d_name = ?";
    
    try (java.sql.Connection con = DBConnect.getConnection();
         java.sql.PreparedStatement pst = con.prepareStatement(query)) {
        
        pst.setString(1, name);
        
        try (java.sql.ResultSet rs = pst.executeQuery()) {
            if (rs.next()) {
                agent = new DeliveryAgents();
                agent.dId = rs.getInt("d_id"); // Matches database primary key column
                agent.dName = rs.getString("d_name");
                agent.dEmail = rs.getString("d_email");
                agent.dPhone = rs.getString("d_phone");
                agent.dVehicleDetails = rs.getString("d_vehicle_details");
                agent.dStatus = rs.getString("d_status");
            }
        }
    } catch (Exception e) {
        System.out.println("Database error while fetching details: " + e.getMessage());
    }
    return agent;
}


}

