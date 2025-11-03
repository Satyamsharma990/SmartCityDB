package model;

import java.sql.Timestamp;

public class Complaint {
    private int complaintId;
    private int userId;
    private int deptId;
    private String description;
    private String status;
    private Integer assignedOfficer;
    private Timestamp createdAt;
    private Timestamp resolvedAt;
    private Integer rating;
    private String resolutionNotes;

    public Complaint() {}

    // getters & setters for all fields
    public int getComplaintId() { return complaintId; }
    public void setComplaintId(int complaintId) { this.complaintId = complaintId; }
    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }
    public int getDeptId() { return deptId; }
    public void setDeptId(int deptId) { this.deptId = deptId; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public Integer getAssignedOfficer() { return assignedOfficer; }
    public void setAssignedOfficer(Integer assignedOfficer) { this.assignedOfficer = assignedOfficer; }
    public java.sql.Timestamp getCreatedAt() { return createdAt; }
    public void setCreatedAt(java.sql.Timestamp createdAt) { this.createdAt = createdAt; }
    public java.sql.Timestamp getResolvedAt() { return resolvedAt; }
    public void setResolvedAt(java.sql.Timestamp resolvedAt) { this.resolvedAt = resolvedAt; }
    public Integer getRating() { return rating; }
    public void setRating(Integer rating) { this.rating = rating; }
    public String getResolutionNotes() { return resolutionNotes; }
    public void setResolutionNotes(String resolutionNotes) { this.resolutionNotes = resolutionNotes; }
}

