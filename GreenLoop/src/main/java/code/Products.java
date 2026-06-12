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
    private String eco_rating;

    // FIXED CONSTRUCTOR: Matches parameters cleanly with correct data types
    public Products(String name, String type, float price, int quantityOnHand, String eco_rating) {
        this.name = name;
        this.type = type;
        this.price = price;
        this.quantityOnHand = quantityOnHand;
        this.eco_rating = eco_rating; // This will hold your "⭐⭐⭐" string safely
    }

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

    public boolean checkAndAddProduct(JFrame parentFrame) {
        if (checkProductExists()) {
            JOptionPane.showMessageDialog(parentFrame, 
                "Product '" + this.name + "' already exists in the database!", 
                "Duplicate Found", JOptionPane.WARNING_MESSAGE);
            return false; 
        }

        // FIXED SQL query and parameter indices matching your exact table structure
        String insertQuery = "INSERT INTO products (name, type, price, quantity_on_hand, eco_rating) VALUES (?, ?, ?, ?, ?)";
        
        try (Connection con = DBConnect.getConnection();
             PreparedStatement pst = con.prepareStatement(insertQuery)) {
            
            pst.setString(1, this.name);
            pst.setString(2, this.type);
            pst.setFloat(3, this.price);
            pst.setInt(4, this.quantityOnHand);
            pst.setString(5, this.eco_rating); // Star emojis fit fine in your utf8mb4 VARCHAR(158)
            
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
    

