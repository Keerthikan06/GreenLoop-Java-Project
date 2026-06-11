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
public class Products {
    
 
    private int productId;
    private String name;
    private String type;
    private float price;
    private int quantityOnHand;

    // Default Constructor
    public Products() {}

    // Main Constructor used by your button
    public Products(String name, String type, float price, int quantityOnHand) {
        this.name = name;
        this.type = type;
        this.price = price;
        this.quantityOnHand = quantityOnHand;
    }

    /**
     * Internal boolean method to search if the product name already exists
     */
    private boolean checkProductExists() {
        boolean exists = false;
        String query = "SELECT * FROM products WHERE name = ?";
        
        try (Connection con = DBConnect.getConnection();
             PreparedStatement pst = con.prepareStatement(query)) {
            
            pst.setString(1, this.name);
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
     * It checks if the product exists, and adds it if it doesn't.
     */
    public boolean checkAndAddProduct(JFrame parentFrame) {
        // 1. Search the database first
        if (checkProductExists()) {
            JOptionPane.showMessageDialog(parentFrame, 
                "Product '" + this.name + "' already exists in the database!", 
                "Duplicate Found", JOptionPane.WARNING_MESSAGE);
            return false; 
        }

        // 2. If it doesn't exist, execute the INSERT INTO statement
        String insertQuery = "INSERT INTO products (name, type, price, quantity_on_hand) VALUES (?, ?, ?, ?)";
        
        try (Connection con = DBConnect.getConnection();
             PreparedStatement pst = con.prepareStatement(insertQuery)) {
            
            pst.setString(1, this.name);
            pst.setString(2, this.type);
            pst.setFloat(3, this.price);
            pst.setInt(4, this.quantityOnHand);
            
            int rows = pst.executeUpdate();
            if (rows > 0) {
                JOptionPane.showMessageDialog(parentFrame, 
                    "Product '" + this.name + "' added successfully!", 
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
    

