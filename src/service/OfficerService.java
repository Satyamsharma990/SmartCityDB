package service;

import dao.ComplaintDAO;
import model.Complaint;

import java.util.List;

public class OfficerService {
    private ComplaintDAO complaintDAO = new ComplaintDAO();

    public List<Complaint> viewDeptComplaints(int deptId) {
        return complaintDAO.getComplaintsByDept(deptId);
    }

    public boolean assignToComplaint(int complaintId, int officerId) {
        return complaintDAO.assignOfficer(complaintId, officerId);
    }

    public boolean resolveComplaint(int complaintId, String notes) {
        return complaintDAO.resolveComplaint(complaintId, notes);
    }
}
