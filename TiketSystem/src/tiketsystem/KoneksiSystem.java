package tiketsystem;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class KoneksiSystem {
    public static Connection getConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(
    "jdbc:mysql://localhost:3306/tiketsystem?useSSL=false&allowPublicKeyRetrieval=true",
    "root",
    "@Misbah123"
);

        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
}