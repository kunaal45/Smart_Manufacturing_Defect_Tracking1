package repository;

import model.*;
import java.sql.*;
import utils.DBConnection;
import java.util.ArrayList;
import java.util.List;

public class AlertRepository {
    public void addAlert(Alert alert) {
        String sql = "INSERT INTO Alerts (machineId, alertType, severity, message) VALUES (?,?,?,?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, alert.getMachineId());
            ps.setString(2, alert.getAlertType());
            ps.setString(3, alert.getSeverity());
            ps.setString(4, alert.getMessage());

            ps.executeUpdate();
            System.out.println(alert);

        } catch (SQLException e) {
            System.err.println("Error adding alert: " + e.getMessage());
        }
    }

    public List<Alert> getUnacknowledgedAlerts() {
        List<Alert> alerts = new ArrayList<>();
        String sql = "SELECT * FROM Alerts WHERE acknowledged = FALSE ORDER BY generatedAt DESC LIMIT 5";

        try (Connection con = DBConnection.getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                alerts.add(new Alert(
                        rs.getInt("machineId"),
                        rs.getString("alertType"),
                        rs.getString("severity"),
                        rs.getString("message")
                ));
            }

        } catch (SQLException e) {
            System.err.println("Error fetching alerts: " + e.getMessage());
        }
        return alerts;
    }
}
