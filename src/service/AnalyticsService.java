package service;

import java.util.*;
import model.*;
import java.sql.*;
import repository.*;
import utils.DBConnection;

public class AnalyticsService {
    private DefectRepository defectRepo = new DefectRepository();
    private MachineRepository machineRepo = new MachineRepository();

    public void analyzeDefectPatterns() {
        System.out.println("\n"+ "=".repeat(70));
        System.out.println("DEFECT PATTERN ANALYSIS");
        System.out.println("=".repeat(70));

        String sql = "Select defectType, COUNT(*) as count,"+
                "SUM(CASE WHEN severity = 'HIGH' THEN 1 ELSE 0 END) as highCount, " +
                "SUM(CASE WHEN severity = 'MEDIUM' THEN 1 ELSE 0 END) as mediumCount, " +
                "SUM(CASE WHEN severity = 'LOW' THEN 1 ELSE 0 END) as lowCount " +
                "FROM Defects GROUP BY defectType ORDER BY count DESC";
        try(Connection con = DBConnection.getConnection();
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(sql))
        {
            System.out.printf("%-15s | %-8s | %-6s | %-8s | %-6s%n",
                    "Defect Type", "Total", "High", "Medium", "Low");
            System.out.println("─".repeat(70));

            while (rs.next()) {
                System.out.printf("%-15s | %-8d | %-6d | %-8d | %-6d%n",
                        rs.getString("defectType"),
                        rs.getInt("count"),
                        rs.getInt("highCount"),
                        rs.getInt("mediumCount"),
                        rs.getInt("lowCount")
                );
            }
        }
        catch (SQLException e) {
            System.err.println("Error analyzing patterns: " + e.getMessage());
        }
    }


    public void analyzeMachinePerformance() {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("Machine Performance Analysis");
        System.out.println("=".repeat(70));

        String sql = "SELECT m.machineId, m.machineName, m.machineType, " +
                "COUNT(d.defectId) as totalDefects, " +
                "SUM(CASE WHEN d.severity = 'HIGH' THEN 1 ELSE 0 END) as criticalDefects, " +
                "m.status " +
                "FROM Machines m " +
                "LEFT JOIN Defects d ON m.machineId = d.machineId " +
                "GROUP BY m.machineId, m.machineName, m.machineType, m.status " +
                "ORDER BY totalDefects DESC";

        try (Connection con = DBConnection.getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            System.out.printf("%-10s | %-15s | %-15s | %-8s | %-10s | %-8s%n",
                    "ID", "Name", "Type", "Defects", "Critical", "Status");
            System.out.println("─".repeat(70));

            while (rs.next()) {
                int defects = rs.getInt("totalDefects");
                String healthStatus = defects > 5 ? "⚠ NEEDS ATTENTION" : "✓ HEALTHY";

                System.out.printf("%-10d | %-15s | %-15s | %-8d | %-10d | %-8s%n",
                        rs.getInt("machineId"),
                        rs.getString("machineName"),
                        rs.getString("machineType"),
                        defects,
                        rs.getInt("criticalDefects"),
                        healthStatus
                );
            }

        } catch (SQLException e) {
            System.err.println("Error analyzing machines: " + e.getMessage());
        }
    }



        public void analyzeOperatorPerformance() {
            System.out.println("\n" + "═".repeat(70));
            System.out.println(" OPERATOR PERFORMANCE ANALYSIS");
            System.out.println("═".repeat(70));

            String sql = "SELECT o.operatorId, o.operatorName, o.shift, o.experience, " +
                    "COUNT(d.defectId) as defectsReported " +
                    "FROM Operators o " +
                    "LEFT JOIN Defects d ON o.operatorId = d.operatorId " +
                    "GROUP BY o.operatorId, o.operatorName, o.shift, o.experience " +
                    "ORDER BY defectsReported DESC";

            try (Connection con = DBConnection.getConnection();
                 Statement stmt = con.createStatement();
                 ResultSet rs = stmt.executeQuery(sql)) {

                System.out.printf("%-10s | %-20s | %-12s | %-10s | %-12s%n",
                        "ID", "Name", "Shift", "Experience", "Reported");
                System.out.println("─".repeat(70));

                while (rs.next()) {
                    System.out.printf("%-10d | %-20s | %-12s | %-10d | %-12d%n",
                            rs.getInt("operatorId"),
                            rs.getString("operatorName"),
                            rs.getString("shift"),
                            rs.getInt("experience"),
                            rs.getInt("defectsReported")
                    );
                }

            } catch (SQLException e) {
                System.err.println("Error analyzing operators: " + e.getMessage());
            }
        }


            public Map<String, Integer> getSummaryStats() {
                Map<String, Integer> stats = new HashMap<>();
                String sql = "SELECT " +
                        "COUNT(*) as total, " +
                        "SUM(CASE WHEN severity = 'HIGH' THEN 1 ELSE 0 END) as high, " +
                        "SUM(CASE WHEN severity = 'MEDIUM' THEN 1 ELSE 0 END) as medium, " +
                        "SUM(CASE WHEN severity = 'LOW' THEN 1 ELSE 0 END) as low, " +
                        "SUM(CASE WHEN status = 'OPEN' THEN 1 ELSE 0 END) as open " +
                        "FROM Defects";

                try (Connection con = DBConnection.getConnection();
                     Statement stmt = con.createStatement();
                     ResultSet rs = stmt.executeQuery(sql)) {

                    if (rs.next()) {
                        stats.put("TOTAL", rs.getInt("total"));
                        stats.put("HIGH", rs.getInt("high"));
                        stats.put("MEDIUM", rs.getInt("medium"));
                        stats.put("LOW", rs.getInt("low"));
                        stats.put("OPEN", rs.getInt("open"));
                    }

                } catch (SQLException e) {
                    System.err.println("Error getting stats: " + e.getMessage());
                }
                return stats;
            }
}
