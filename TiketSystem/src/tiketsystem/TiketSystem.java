package tiketsystem;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TiketSystem {

    private int id;
    private String airline;
    private String origin;
    private String destination;
    private double price;

    // Constructor
    public TiketSystem(int id, String airline, String origin, String destination, double price) {
        this.id = id;
        this.airline = airline;
        this.origin = origin;
        this.destination = destination;
        this.price = price;
    }

    public TiketSystem(String airline, String origin, String destination, double price) {
        this.airline = airline;
        this.origin = origin;
        this.destination = destination;
        this.price = price;
    }

    // Getter
    public int getId() { return id; }
    public String getAirline() { return airline; }
    public String getOrigin() { return origin; }
    public String getDestination() { return destination; }
    public double getPrice() { return price; }

    // ================= CRUD =================

    // CREATE
public void insert() {
    String sql = "INSERT INTO ticket (airline, origin, destination, price) VALUES (?, ?, ?, ?)";
    
    // Use try-with-resources to always open and close the connection safely
    try (Connection conn = KoneksiSystem.getConnection();
         PreparedStatement pst = conn.prepareStatement(sql)) {

        if (conn == null || conn.isClosed()) {
            System.err.println("Cannot insert: Connection is closed or null!");
            return;
        }

        pst.setString(1, airline);
        pst.setString(2, origin);
        pst.setString(3, destination);
        pst.setDouble(4, price);
        pst.executeUpdate();
        System.out.println("Data saved!");
    } catch (SQLException e) {
        e.printStackTrace();
    }
}

    // READ
    public static List<TiketSystem> getAll() {
    List<TiketSystem> list = new ArrayList<>();
    String sql = "SELECT * FROM ticket";

    Connection conn = KoneksiSystem.getConnection();
    
    // Check if connection failed before trying to use it
    if (conn == null) {
        System.err.println("Error: Connection is null. Fix the driver/URL first.");
        return list; // Returns an empty list instead of crashing
    }

    try (Statement st = conn.createStatement();
         ResultSet rs = st.executeQuery(sql)) {

        while (rs.next()) {
            list.add(new TiketSystem(
                    rs.getInt("id"),
                    rs.getString("airline"),
                    rs.getString("origin"),
                    rs.getString("destination"),
                    rs.getDouble("price")
            ));
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return list;
}

    // UPDATE
    public void update() {
        String sql = "UPDATE ticket SET airline=?, origin=?, destination=?, price=? WHERE id=?";

        try (Connection conn = KoneksiSystem.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1, airline);
            pst.setString(2, origin);
            pst.setString(3, destination);
            pst.setDouble(4, price);
            pst.setInt(5, id);

            pst.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // DELETE
    public void delete() {
        String sql = "DELETE FROM ticket WHERE id=?";

        try (Connection conn = KoneksiSystem.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setInt(1, id);
            pst.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    
public static void deleteAll() {
    String sql = "DELETE FROM ticket";
    try (Connection conn = KoneksiSystem.getConnection();
         PreparedStatement pst = conn.prepareStatement(sql)) {
        pst.executeUpdate();
    } catch (SQLException e) {
        e.printStackTrace();
    }
}
    @Override
    public String toString() {
        return airline + " | " + origin + " → " + destination + " | Rp " + price;
    }
    
}
