package repository;

import model.*;
import utils.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MachineRepository {
    public void addMachine(Machine machine) {

        String sql = "INSERT IGNORE INTO machines (machineId,machineName,machineType,status) VALUES (?,?,?,?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, machine.getMachineId());
            ps.setString(2, machine.getMachineName());
            ps.setString(3, machine.getMachineType());
            ps.setString(4, machine.getStatus());
            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Machine added successfully: " + machine.getMachineName());
            } else {
                System.out.println("Machine already exists");
            }
        } catch (Exception e) {
            System.err.println("Error adding machine: " + e.getMessage());
        }
    }

    public List<Machine> getAllMachines() {
        List<Machine> machines = new ArrayList<>();
        String sql = "SELECT * FROM machines ORDER BY machineId";

        try (Connection con = DBConnection.getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Machine m = new Machine(
                        rs.getInt("machineId"),
                        rs.getString("machineName"),
                        rs.getString("machineType"));
                m.setStatus(rs.getString("status"));
                machines.add(m);
            }
        } catch (SQLException e) {
            System.err.println("Error fetching machines: " + e.getMessage());
        }

        return machines;
    }
    public Machine getMachineById(int machineId) {
        String sql = "SELECT * FROM Machine WHERE machineId = ?";

        try(Connection con =DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql))
        {
            ps.setInt(1,machineId);
            ResultSet rs = ps.executeQuery();

            if(rs.next())
            {
                Machine m = new Machine(
                        rs.getInt("machineId"),
                        rs.getString("machineName"),
                        rs.getString("machineType"));
                m.setStatus(rs.getString("status"));
                return m;
            }

        }
        catch (SQLException e) {
            System.err.println("Error fetching machine: " + e.getMessage());
        }
        return null;
    }
}

