/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tiketsystem;
import java.sql.*;
/**
 *
 * @author Guntur
 */
public class PurchaseSystem {
    private String buyerName;
    private String buyerEmail;
    private int ticketId;

    public PurchaseSystem(String buyerName, String buyerEmail, int ticketId) {
        this.buyerName = buyerName;
        this.buyerEmail = buyerEmail;
        this.ticketId = ticketId;
    
}
    public void insert() {
        String sql = "INSERT INTO purchase (buyer_name, buyer_email, ticket_id) VALUES (?, ?, ?)";
        try (Connection conn = KoneksiSystem.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1, buyerName);
            pst.setString(2, buyerEmail);
            pst.setInt(3, ticketId);
            pst.executeUpdate();

            javax.swing.JOptionPane.showMessageDialog(null, "Ticket purchased successfully!");

        } catch (SQLException e) {
            e.printStackTrace();
            javax.swing.JOptionPane.showMessageDialog(null, "Failed to purchase ticket: " + e.getMessage());
        }
    }
}