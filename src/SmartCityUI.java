import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;
import model.*;
import service.*;
import com.formdev.flatlaf.FlatLightLaf;

public class SmartCityUI extends JFrame {
    private AuthService auth = new AuthService();
    private AdminService admin = new AdminService();
    private CitizenService citizen = new CitizenService();
    private OfficerService officer = new OfficerService();

    private User currentUser;
    private CardLayout layout = new CardLayout();
    private JPanel mainPanel = new JPanel(layout);

    private JTextField userField = new JTextField(15);
    private JPasswordField passField = new JPasswordField(15);
    private JButton loginBtn = new JButton("Login");
    private JButton regBtn = new JButton("Register");

    public SmartCityUI() {
        setTitle("SmartCity Service Portal");
        setSize(750, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // FlatLaf theme setup
        try { UIManager.setLookAndFeel(new FlatLightLaf()); } 
        catch (Exception e) { System.err.println("FlatLaf init failed"); }

        JPanel loginPanel = createLoginPanel();
        mainPanel.add(loginPanel, "Login");
        add(mainPanel);
        layout.show(mainPanel, "Login");
    }

    private JPanel createLoginPanel() {
        JPanel p = new JPanel(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(10, 10, 10, 10);

        JLabel title = new JLabel("🏙 SmartCity Service Portal");
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        title.setHorizontalAlignment(SwingConstants.CENTER);

        c.gridx = 0; c.gridy = 0; c.gridwidth = 2;
        p.add(title, c);
        c.gridwidth = 1;

        c.gridy++;
        p.add(new JLabel("Username:"), c);
        c.gridx = 1; p.add(userField, c);

        c.gridy++; c.gridx = 0;
        p.add(new JLabel("Password:"), c);
        c.gridx = 1; p.add(passField, c);

        c.gridy++; c.gridx = 0;
        p.add(loginBtn, c);
        c.gridx = 1;
        p.add(regBtn, c);

        loginBtn.addActionListener(e -> doLogin());
        regBtn.addActionListener(e -> doRegister());

        return p;
    }

    private void doLogin() {
        String u = userField.getText().trim();
        String p = new String(passField.getPassword()).trim();

        if (auth.login(u, p)) {
            currentUser = admin.getUser(u);
            JOptionPane.showMessageDialog(this, "Welcome, " + currentUser.getName());
            switch (currentUser.getRole()) {
                case "Admin" -> showAdminUI();
                case "Citizen" -> showCitizenUI();
                case "Officer" -> showOfficerUI();
            }
        } else JOptionPane.showMessageDialog(this, "Invalid login!");
    }

    private void doRegister() {
        JTextField username = new JTextField();
        JTextField password = new JTextField();
        JTextField name = new JTextField();
        JTextField contact = new JTextField();
        JComboBox<String> roleBox = new JComboBox<>(new String[]{"Citizen", "Officer"});

        JPanel regPanel = new JPanel(new GridLayout(0, 1, 5, 5));
        regPanel.add(new JLabel("Username:")); regPanel.add(username);
        regPanel.add(new JLabel("Password:")); regPanel.add(password);
        regPanel.add(new JLabel("Name:")); regPanel.add(name);
        regPanel.add(new JLabel("Contact:")); regPanel.add(contact);
        regPanel.add(new JLabel("Role:")); regPanel.add(roleBox);

        int result = JOptionPane.showConfirmDialog(this, regPanel, "Register", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            boolean ok = auth.register(username.getText(), password.getText(),
                    (String) roleBox.getSelectedItem(), name.getText(), contact.getText());
            JOptionPane.showMessageDialog(this, ok ? "Registration successful!" : "Registration failed.");
        }
    }

    // ---------------- Admin ----------------
    private void showAdminUI() {
        JPanel panel = new JPanel(new BorderLayout());
        JTextArea area = new JTextArea(); area.setEditable(false);
        JButton addDept = new JButton("Add Department");
        JButton viewDept = new JButton("View Departments");
        JButton addOfficer = new JButton("Link Officer");
        JButton logout = new JButton("Logout");

        JPanel top = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        top.add(addDept); top.add(viewDept); top.add(addOfficer); top.add(logout);
        panel.add(top, BorderLayout.NORTH);
        panel.add(new JScrollPane(area), BorderLayout.CENTER);

        addDept.addActionListener(e -> {
            String name = JOptionPane.showInputDialog(this, "Department name:");
            String desc = JOptionPane.showInputDialog(this, "Description:");
            if (admin.addDepartment(name, desc)) area.append("✅ Added: " + name + "\n");
        });
        viewDept.addActionListener(e -> {
            area.setText("Departments:\n");
            for (Department d : admin.viewDepartments())
                area.append(d.getDeptId() + " - " + d.getDeptName() + "\n");
        });
        addOfficer.addActionListener(e -> {
            int uid = Integer.parseInt(JOptionPane.showInputDialog(this, "User ID:"));
            int did = Integer.parseInt(JOptionPane.showInputDialog(this, "Dept ID:"));
            area.append(admin.addOfficerByUserId(uid, did) ? "Linked successfully.\n" : "Failed.\n");
        });
        logout.addActionListener(e -> layout.show(mainPanel, "Login"));
        mainPanel.add(panel, "Admin");
        layout.show(mainPanel, "Admin");
    }

    // ---------------- Citizen ----------------
    private void showCitizenUI() {
        JPanel panel = new JPanel(new BorderLayout());
        JTextArea area = new JTextArea(); area.setEditable(false);
        JButton file = new JButton("File Complaint");
        JButton view = new JButton("View Complaints");
        JButton rate = new JButton("Rate");
        JButton logout = new JButton("Logout");

        JPanel top = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        top.add(file); top.add(view); top.add(rate); top.add(logout);
        panel.add(top, BorderLayout.NORTH);
        panel.add(new JScrollPane(area), BorderLayout.CENTER);

        file.addActionListener(e -> {
            List<Department> deps = citizen.listDepartments();
            String[] opts = deps.stream().map(Department::getDeptName).toArray(String[]::new);
            String dep = (String) JOptionPane.showInputDialog(this, "Department:", "Choose",
                    JOptionPane.PLAIN_MESSAGE, null, opts, opts[0]);
            int depId = deps.stream().filter(d -> d.getDeptName().equals(dep)).findFirst().get().getDeptId();
            String desc = JOptionPane.showInputDialog(this, "Complaint details:");
            area.append(citizen.fileComplaint(currentUser.getUserId(), depId, desc) ?
                    "✅ Complaint filed.\n" : "❌ Failed.\n");
        });
        view.addActionListener(e -> {
            area.setText("My Complaints:\n");
            for (Complaint c : citizen.viewMyComplaints(currentUser.getUserId()))
                area.append("#" + c.getComplaintId() + " | " + c.getStatus() + "\n");
        });
        rate.addActionListener(e -> {
            int id = Integer.parseInt(JOptionPane.showInputDialog(this, "Complaint ID:"));
            int rating = Integer.parseInt(JOptionPane.showInputDialog(this, "Rating 1–5:"));
            area.append(citizen.rateComplaint(id, rating) ? "⭐ Rated.\n" : "Failed.\n");
        });
        logout.addActionListener(e -> layout.show(mainPanel, "Login"));
        mainPanel.add(panel, "Citizen");
        layout.show(mainPanel, "Citizen");
    }

    // ---------------- Officer ----------------
    private void showOfficerUI() {
        JPanel panel = new JPanel(new BorderLayout());
        JTextArea area = new JTextArea(); area.setEditable(false);
        JButton view = new JButton("View Dept Complaints");
        JButton assign = new JButton("Assign to Me");
        JButton resolve = new JButton("Resolve");
        JButton logout = new JButton("Logout");

        JPanel top = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        top.add(view); top.add(assign); top.add(resolve); top.add(logout);
        panel.add(top, BorderLayout.NORTH);
        panel.add(new JScrollPane(area), BorderLayout.CENTER);

        int deptId = Integer.parseInt(JOptionPane.showInputDialog(this, "Enter Dept ID:"));
        int officerId = Integer.parseInt(JOptionPane.showInputDialog(this, "Enter Officer ID:"));

        view.addActionListener(e -> {
            area.setText("Complaints in Dept " + deptId + ":\n");
            for (Complaint c : officer.viewDeptComplaints(deptId))
                area.append("#" + c.getComplaintId() + " | " + c.getStatus() + "\n");
        });
        assign.addActionListener(e -> {
            int id = Integer.parseInt(JOptionPane.showInputDialog(this, "Complaint ID:"));
            area.append(officer.assignToComplaint(id, officerId) ? "🧾 Assigned.\n" : "❌ Failed.\n");
        });
        resolve.addActionListener(e -> {
            int id = Integer.parseInt(JOptionPane.showInputDialog(this, "Complaint ID:"));
            String notes = JOptionPane.showInputDialog(this, "Resolution Notes:");
            area.append(officer.resolveComplaint(id, notes) ? "✅ Resolved.\n" : "❌ Failed.\n");
        });
        logout.addActionListener(e -> layout.show(mainPanel, "Login"));
        mainPanel.add(panel, "Officer");
        layout.show(mainPanel, "Officer");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new SmartCityUI().setVisible(true));
    }
}
