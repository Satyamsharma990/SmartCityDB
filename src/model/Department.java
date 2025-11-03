package model;

public class Department {
    private int deptId;
    private String deptName;
    private String description;
    public Department() {}
    public Department(int deptId, String deptName, String description){
        this.deptId = deptId; this.deptName = deptName; this.description = description;
    }
    // getters & setters
    public int getDeptId() { return deptId; }
    public void setDeptId(int deptId) { this.deptId = deptId; }
    public String getDeptName() { return deptName; }
    public void setDeptName(String deptName) { this.deptName = deptName; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}

