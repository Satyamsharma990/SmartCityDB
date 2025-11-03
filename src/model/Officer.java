package model;

public class Officer {
    private int officerId;
    private int userId;
    private int deptId;
    public Officer() {}
    public Officer(int officerId, int userId, int deptId){
        this.officerId = officerId; this.userId = userId; this.deptId = deptId;
    }
    // getters & setters
    public int getOfficerId() { return officerId; }
    public void setOfficerId(int officerId) { this.officerId = officerId; }
    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }
    public int getDeptId() { return deptId; }
    public void setDeptId(int deptId) { this.deptId = deptId; }
}

