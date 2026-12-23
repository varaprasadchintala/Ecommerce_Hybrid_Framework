package utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class DBUtils {

    public static String fetchOrderStatusFromDB(String dbUrl, String user, String pass, String orderId) {
        String status = "";
        String query = "SELECT order_status FROM orders WHERE order_id = ?";

        try (Connection conn = DriverManager.getConnection(dbUrl, user, pass);
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setString(1, orderId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                status = rs.getString("order_status");
            }
        } catch (Exception e) {
            System.out.println("DB Connection skipped in local demo: " + e.getMessage());
        }
        return status;
    }
}
