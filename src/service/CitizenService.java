package service;

import dao.ComplaintDAO;
import dao.DepartmentDAO;
import model.Complaint;
import model.Department;

import java.util.List;

public class CitizenService {
    private ComplaintDAO complaintDAO = new ComplaintDAO();
    private DepartmentDAO deptDAO = new DepartmentDAO();

    public boolean fileComplaint(int userId, int deptId, String desc) {
        return complaintDAO.fileComplaint(userId, deptId, desc);
    }

    public List<Complaint> viewMyComplaints(int userId) {
        return complaintDAO.getComplaintsByUser(userId);
    }

    public List<Department> listDepartments() {
        return deptDAO.getAllDepartments();
    }

    public boolean rateComplaint(int complaintId, int rating) {
        return complaintDAO.rateComplaint(complaintId, rating);
    }
}

