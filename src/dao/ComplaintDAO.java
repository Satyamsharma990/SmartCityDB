package dao;

import db.DBConnection;
import model.Complaint;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ComplaintDAO {

    public boolean fileComplaint(int userId, int deptId, String desc) {
        String sql = "INSERT INTO complaints (user_id, dept_id, description) VALUES (?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ps.setInt(2, deptId);
            ps.setString(3, desc);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.err.println("fileComplaint error: " + e.getMessage());
            return false;
        }
    }

    public List<Complaint> getComplaintsByUser(int userId) {
        List<Complaint> list = new ArrayList<>();
        String sql = "SELECT * FROM complaints WHERE user_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Complaint c = mapRow(rs);
                    list.add(c);
                }
            }
        } catch (SQLException e) {
            System.err.println("getComplaintsByUser error: " + e.getMessage());
        }
        return list;
    }

    public List<Complaint> getComplaintsByDept(int deptId) {
        List<Complaint> list = new ArrayList<>();
        String sql = "SELECT * FROM complaints WHERE dept_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, deptId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(mapRow(rs));
            }
        } catch (SQLException e) {
            System.err.println("getComplaintsByDept error: " + e.getMessage());
        }
        return list;
    }

    public Complaint getComplaintById(int id) {
        String sql = "SELECT * FROM complaints WHERE complaint_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapRow(rs);
            }
        } catch (SQLException e) {
            System.err.println("getComplaintById error: " + e.getMessage());
        }
        return null;
    }

    public boolean assignOfficer(int complaintId, int officerId) {
        String sql = "UPDATE complaints SET assigned_officer = ?, status = 'In Progress' WHERE complaint_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, officerId);
            ps.setInt(2, complaintId);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.err.println("assignOfficer error: " + e.getMessage());
            return false;
        }
    }

    public boolean resolveComplaint(int complaintId, String notes) {
        String sql = "UPDATE complaints SET status = 'Resolved', resolution_notes = ?, resolved_at = CURRENT_TIMESTAMP WHERE complaint_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, notes);
            ps.setInt(2, complaintId);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.err.println("resolveComplaint error: " + e.getMessage());
            return false;
        }
    }

    public boolean rateComplaint(int complaintId, int rating) {
        String sql = "UPDATE complaints SET rating = ? WHERE complaint_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, rating);
            ps.setInt(2, complaintId);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.err.println("rateComplaint error: " + e.getMessage());
            return false;
        }
    }

    private Complaint mapRow(ResultSet rs) throws SQLException {
        Complaint c = new Complaint();
        c.setComplaintId(rs.getInt("complaint_id"));
        c.setUserId(rs.getInt("user_id"));
        c.setDeptId(rs.getInt("dept_id"));
        c.setDescription(rs.getString("description"));
        c.setStatus(rs.getString("status"));
        int ao = rs.getInt("assigned_officer");
        if (rs.wasNull()) c.setAssignedOfficer(null); else c.setAssignedOfficer(ao);
        c.setCreatedAt(rs.getTimestamp("created_at"));
        c.setResolvedAt(rs.getTimestamp("resolved_at"));
        int r = rs.getInt("rating"); if (rs.wasNull()) c.setRating(null); else c.setRating(r);
        c.setResolutionNotes(rs.getString("resolution_notes"));
        return c;
    }
}

