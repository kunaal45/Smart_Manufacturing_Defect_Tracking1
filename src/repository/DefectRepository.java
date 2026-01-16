package repository;

import model.*;
import utils.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DefectRepository {
    public void addDefect(Defect defect) {
        String sql = "INSERT INTO Defects (machineId, operatorId, defectType, severity, description, status) VALUES (?,?,?,?,?,?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, defect.getMachineId());
            ps.setInt(2, defect.getOperatorId());
            ps.setString(3, defect.getDefectType());
            ps.setString(4, defect.getSeverity());
            ps.setString(5, defect.getDescription());
            ps.setString(6, defect.getStatus());

            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                defect.setDefectId(rs.getInt(1));
                System.out.println("✓ Defect recorded successfully [ID: " + defect.getDefectId() + "]");
            }

        } catch (SQLException e) {
            System.err.println("Error adding defect: " + e.getMessage());
        }
    }

    public int getDefectCount(int machineId) {
        String sql = "SELECT COUNT(*) as total FROM Defects WHERE machineId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, machineId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt("total");
            }

        } catch (SQLException e) {
            System.err.println("Error counting defects: " + e.getMessage());
        }
        return 0;
    }

    public int getHighSeverityCount(int machineId) {
        String sql = "SELECT COUNT(*) as total FROM Defects WHERE machineId = ? AND severity = 'HIGH'";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, machineId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt("total");
            }

        } catch (SQLException e) {
            System.err.println("Error counting high severity defects: " + e.getMessage());
        }
        return 0;
    }
}
