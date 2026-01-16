package service;

import java.util.*;
import java.sql.*;
import utils.DBConnection;
import model.*;
import repository.*;

public class AlertService {
    private AlertRepository alertRepo = new AlertRepository();
    private DefectRepository defectRepo = new DefectRepository();

    // Rule Thresholds
    private static final int DEFECT_THRESHOLD = 5;
    private static final int CRITICAL_THRESHOLD = 2;

    /**
     * Check all alert rules and generate alerts
     */
    public void checkAlerts() {
        System.out.println("\n🔍 Running Alert Checks...");
        checkDefectThreshold();
        checkCriticalDefects();
    }

    /**
     * Rule 1: Check if machine has too many defects
     */
    private void checkDefectThreshold() {
        String sql = "SELECT machineId, COUNT(*) as count FROM Defects " +
                "GROUP BY machineId HAVING count >= ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, DEFECT_THRESHOLD);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                int machineId = rs.getInt("machineId");
                int count = rs.getInt("count");

                Alert alert = new Alert(
                        machineId,
                        "HIGH_DEFECT_COUNT",
                        "CRITICAL",
                        "Machine has " + count + " defects (threshold: " + DEFECT_THRESHOLD + ")"
                );
                alertRepo.addAlert(alert);
            }

        } catch (SQLException e) {
            System.err.println("Error checking threshold: " + e.getMessage());
        }
    }

    /**
     * Rule 2: Check for critical severity defects
     */
    private void checkCriticalDefects() {
        String sql = "SELECT machineId, COUNT(*) as count FROM Defects " +
                "WHERE severity = 'HIGH' GROUP BY machineId HAVING count >= ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, CRITICAL_THRESHOLD);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                int machineId = rs.getInt("machineId");
                int count = rs.getInt("count");

                Alert alert = new Alert(
                        machineId,
                        "CRITICAL_DEFECTS",
                        "URGENT",
                        count + " HIGH severity defects detected - immediate action required"
                );
                alertRepo.addAlert(alert);
            }

        } catch (SQLException e) {
            System.err.println("Error checking critical defects: " + e.getMessage());
        }
    }

    /**
     * Display recent unacknowledged alerts
     */
    public void displayAlerts() {
        System.out.println("\n" + "═".repeat(70));
        System.out.println("🚨 ACTIVE ALERTS");
        System.out.println("═".repeat(70));

        List<Alert> alerts = alertRepo.getUnacknowledgedAlerts();

        if (alerts.isEmpty()) {
            System.out.println("✓ No active alerts - All systems operating normally");
        } else {
            for (Alert alert : alerts) {
                System.out.println(alert);
            }
        }
    }
}
