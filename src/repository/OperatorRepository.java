package repository;
import model.*;
import java.util.List;
import java.util.ArrayList;
import java.sql.*;
import utils.DBConnection;

public class OperatorRepository {
    public void addOperator(Operator operator) {
        String sql = "INSERT IGNORE INTO Operators (operatorId, operatorName, shift, experience) VALUES (?,?,?,?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, operator.getOperatorId());
            ps.setString(2, operator.getOperatorName());
            ps.setString(3, operator.getShift());
            ps.setInt(4, operator.getExperience());

            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("✓ Operator added successfully: " + operator.getOperatorName());
            } else {
                System.out.println("⚠ Operator already exists");
            }

        } catch (SQLException e) {
            System.err.println("Error adding operator: " + e.getMessage());
        }
    }

    public List<Operator> getAllOperators() {
        List<Operator> operators = new ArrayList<>();
        String sql = "SELECT * FROM Operators ORDER BY operatorId";

        try (Connection con = DBConnection.getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                operators.add(new Operator(
                        rs.getInt("operatorId"),
                        rs.getString("operatorName"),
                        rs.getString("shift"),
                        rs.getInt("experience")
                ));
            }

        } catch (SQLException e) {
            System.err.println("Error fetching operators: " + e.getMessage());
        }
        return operators;
    }

    public Operator getOperatorById(int operatorId) {
        String sql = "SELECT * FROM Operators WHERE operatorId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, operatorId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Operator(
                        rs.getInt("operatorId"),
                        rs.getString("operatorName"),
                        rs.getString("shift"),
                        rs.getInt("experience")
                );
            }

        } catch (SQLException e) {
            System.err.println("Error fetching operator: " + e.getMessage());
        }
        return null;
    }
}
