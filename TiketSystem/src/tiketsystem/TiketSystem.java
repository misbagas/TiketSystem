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

    // Constructor with ID
    public TiketSystem(int id, String airline, String origin, String destination, double price) {
        this.id = id;
        this.airline = airline;
        this.origin = origin;
        this.destination = destination;
        this.price = price;
    }

    // Constructor without ID
    public TiketSystem(String airline, String origin, String destination, double price) {
        this.airline = airline;
        this.origin = origin;
        this.destination = destination;
        this.price = price;
    }

    // ================= GETTERS =================

    public int getId() { return id; }
    public String getAirline() { return airline; }
    public String getOrigin() { return origin; }
    public String getDestination() { return destination; }
    public double getPrice() { return price; }

    // ================= CREATE =================

    public void insert() {
        String sql = "INSERT INTO ticket (airline, origin, destination, price) VALUES (?, ?, ?, ?)";

        try (Connection conn = KoneksiSystem.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1, airline);
            pst.setString(2, origin);
            pst.setString(3, destination);
            pst.setDouble(4, price);
            pst.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ================= READ ALL =================

    public static List<TiketSystem> getAll() {
        List<TiketSystem> list = new ArrayList<>();
        String sql = "SELECT * FROM ticket";

        try (Connection conn = KoneksiSystem.getConnection();
             Statement st = conn.createStatement();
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

    // ================= READ BY ID =================
public static TiketSystem getById(int id) {
    String sql = "SELECT * FROM ticket WHERE id = ?";

    try (Connection conn = KoneksiSystem.getConnection();
         PreparedStatement pst = conn.prepareStatement(sql)) {

        pst.setInt(1, id);
        ResultSet rs = pst.executeQuery();

        if (rs.next()) {
            return new TiketSystem(
                    rs.getInt("id"),
                    rs.getString("airline"),
                    rs.getString("origin"),
                    rs.getString("destination"),
                    rs.getDouble("price")
            );
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return null;
}

    // ================= UPDATE =================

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

    // ================= DELETE =================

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

    String formattedPrice = String.format("%,.0f", price);

    return "<html>"
            + "<table width='520'>"
            + "<tr>"
            + "<td width='150'><b>" + airline + "</b></td>"
            + "<td width='100'>" + origin + "</td>"
            + "<td width='30' align='center'>→</td>"
            + "<td width='100'>" + destination + "</td>"
            + "<td width='120' align='right'>Rp " + formattedPrice + "</td>"
            + "</tr>"
            + "</table>"
            + "</html>";
}
}