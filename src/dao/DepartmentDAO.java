package dao;

import db.DBConnection;
import model.Department;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DepartmentDAO {
    public List<Department> getAllDepartments() {
        List<Department> list = new ArrayList<>();
        String sql = "SELECT dept_id, dept_name, description FROM departments";
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Department d = new Department(rs.getInt("dept_id"), rs.getString("dept_name"), rs.getString("description"));
                list.add(d);
            }
        } catch (SQLException e) {
            System.err.println("getAllDepartments error: " + e.getMessage());
        }
        return list;
    }

    public boolean addDepartment(String name, String desc) {
        String sql = "INSERT INTO departments (dept_name, description) VALUES (?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, name);
            ps.setString(2, desc);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.err.println("addDepartment error: " + e.getMessage());
            return false;
        }
    }
}

