package tiketsystem;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PurchaseSystem {

    private String buyerName;
    private String buyerEmail;
    private int ticketId;

    // Constructor
    public PurchaseSystem(String buyerName, String buyerEmail, int ticketId) {
        this.buyerName = buyerName;
        this.buyerEmail = buyerEmail;
        this.ticketId = ticketId;
    }

    // ================= INSERT =================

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

    // ================= GET ALL =================

    public static List<PurchaseSystem> getAll() {
        List<PurchaseSystem> list = new ArrayList<>();

        String sql = "SELECT * FROM purchase";

        try (Connection conn = KoneksiSystem.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new PurchaseSystem(
                        rs.getString("buyer_name"),
                        rs.getString("buyer_email"),
                        rs.getInt("ticket_id")
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    // ================= GETTERS =================

    public String getBuyerName() {
        return buyerName;
    }

    public String getBuyerEmail() {
        return buyerEmail;
    }

    public int getTicketId() {
        return ticketId;
    }
}