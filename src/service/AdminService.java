package service;

import dao.DepartmentDAO;
import dao.OfficerDAO;
import dao.UserDAO;
import model.Department;
import model.User;

import java.util.List;

public class AdminService {
    private DepartmentDAO deptDAO = new DepartmentDAO();
    private OfficerDAO officerDAO = new OfficerDAO();
    private UserDAO userDAO = new UserDAO();

    public boolean addDepartment(String name, String desc) {
        return deptDAO.addDepartment(name, desc);
    }

    public List<Department> viewDepartments() {
        return deptDAO.getAllDepartments();
    }

    public boolean addOfficerByUserId(int userId, int deptId) {
        return officerDAO.addOfficer(userId, deptId);
    }

    public User getUser(String username) {
        return userDAO.getUserByUsername(username);
    }
}

