package model;

public class User {
    private int userId;
    private String username;
    private String name;
    private String role;
    private String contact;

    public User() {}
    public User(int userId, String username, String name, String role, String contact) {
        this.userId = userId; this.username = username; this.name = name; this.role = role; this.contact = contact;
    }

    // getters & setters
    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
    public String getContact() { return contact; }
    public void setContact(String contact) { this.contact = contact; }
}

