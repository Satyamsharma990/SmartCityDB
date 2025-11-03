package dao;

import db.DBConnection;
import model.Officer;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class OfficerDAO {

    public boolean addOfficer(int userId, int deptId) {
        String sql = "INSERT INTO officers (user_id, dept_id) VALUES (?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ps.setInt(2, deptId);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.err.println("addOfficer error: " + e.getMessage());
            return false;
        }
    }

    public List<Officer> getOfficersByDept(int deptId) {
        List<Officer> list = new ArrayList<>();
        String sql = "SELECT officer_id, user_id, dept_id FROM officers WHERE dept_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, deptId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new Officer(rs.getInt("officer_id"), rs.getInt("user_id"), rs.getInt("dept_id")));
                }
            }
        } catch (SQLException e) {
            System.err.println("getOfficersByDept error: " + e.getMessage());
        }
        return list;
    }
}
