import service.*;
import model.*;
import java.util.List;
import java.util.Scanner;

public class SmartCityMain {
    private static AuthService auth = new AuthService();
    private static AdminService admin = new AdminService();
    private static CitizenService citizen = new CitizenService();
    private static OfficerService officer = new OfficerService();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== SmartCity Service Portal ===");
        while (true) {
            System.out.println("\n1. Register  2. Login  3. Exit");
            System.out.print("Choose: ");
            int ch = Integer.parseInt(sc.nextLine());
            if (ch == 1) doRegister();
            else if (ch == 2) doLogin();
            else {
                System.out.println("Exiting. Bye!");
                break;
            }
        }
    }

    private static void doRegister() {
        System.out.print("Enter username: "); String u = sc.nextLine();
        System.out.print("Enter password: "); String p = sc.nextLine();
        System.out.print("Enter name: "); String name = sc.nextLine();
        System.out.print("Enter contact: "); String contact = sc.nextLine();
        System.out.print("Role (Citizen/Officer): "); String role = sc.nextLine();
        boolean ok = auth.register(u, p, role, name, contact);
        System.out.println(ok ? "Registration success." : "Registration failed.");
    }

    private static void doLogin() {
        System.out.print("Username: "); String u = sc.nextLine();
        System.out.print("Password: "); String p = sc.nextLine();
        boolean ok = auth.login(u, p);
        if (!ok) { System.out.println("Login failed."); return; }
        System.out.println("Login successful.");
        User user = admin.getUser(u);
        if (user.getRole().equals("Admin")) adminMenu(user);
        else if (user.getRole().equals("Citizen")) citizenMenu(user);
        else if (user.getRole().equals("Officer")) officerMenu(user);
        else System.out.println("Unknown role.");
    }

    // Admin menu
    private static void adminMenu(User adminUser) {
        while (true) {
            System.out.println("\n-- Admin Menu --");
            System.out.println("1. Add Department  2. View Departments  3. Add Officer (by userId)  4. Logout");
            System.out.print("Choice: "); int c = Integer.parseInt(sc.nextLine());
            if (c==1) {
                System.out.print("Dept name: "); String n = sc.nextLine();
                System.out.print("Desc: "); String d = sc.nextLine();
                boolean ok = admin.addDepartment(n,d);
                System.out.println(ok ? "Department added." : "Failed.");
            } else if (c==2) {
                List<Department> dlist = admin.viewDepartments();
                System.out.println("Departments:");
                for (Department d : dlist) System.out.println(d.getDeptId() + " - " + d.getDeptName());
            } else if (c==3) {
                System.out.print("Enter existing userId (officer user): "); int uid = Integer.parseInt(sc.nextLine());
                System.out.print("Dept Id: "); int did = Integer.parseInt(sc.nextLine());
                boolean ok = admin.addOfficerByUserId(uid, did);
                System.out.println(ok ? "Officer added." : "Failed.");
            } else break;
        }
    }

    // Citizen menu
    private static void citizenMenu(User u) {
        while (true) {
            System.out.println("\n-- Citizen Menu --");
            System.out.println("1. File Complaint  2. View My Complaints  3. List Departments  4. Rate Complaint  5. Logout");
            System.out.print("Choice: "); int c = Integer.parseInt(sc.nextLine());
            if (c==1) {
                List<model.Department> depts = citizen.listDepartments();
                System.out.println("Departments:");
                for (model.Department d : depts) System.out.println(d.getDeptId() + " - " + d.getDeptName());
                System.out.print("Dept Id: "); int did = Integer.parseInt(sc.nextLine());
                System.out.print("Description: "); String desc = sc.nextLine();
                boolean ok = citizen.fileComplaint(u.getUserId(), did, desc);
                System.out.println(ok ? "Complaint filed." : "Failed.");
            } else if (c==2) {
                List<model.Complaint> cs = citizen.viewMyComplaints(u.getUserId());
                for (model.Complaint cpt : cs) {
                    System.out.println("ID:" + cpt.getComplaintId() + " Dept:" + cpt.getDeptId() + " Status:" + cpt.getStatus() + " Desc:" + cpt.getDescription());
                }
            } else if (c==3) {
                List<model.Department> depts = citizen.listDepartments();
                for (model.Department d : depts) System.out.println(d.getDeptId() + " - " + d.getDeptName());
            } else if (c==4) {
                System.out.print("Complaint ID to rate: "); int cid = Integer.parseInt(sc.nextLine());
                System.out.print("Rating (1-5): "); int r = Integer.parseInt(sc.nextLine());
                boolean ok = citizen.rateComplaint(cid, r);
                System.out.println(ok ? "Rated." : "Failed.");
            } else break;
        }
    }

    // Officer menu
    private static void officerMenu(User u) {
        // find officer details - simple approach: query officers table to get dept (omitted for brevity)
        System.out.println("Note: Officer operations assume you know deptId or assigned_officer id.");
        while (true) {
            System.out.println("\n-- Officer Menu --");
            System.out.println("1. View Dept Complaints  2. Assign to Complaint  3. Resolve Complaint  4. Logout");
            System.out.print("Choice: "); int c = Integer.parseInt(sc.nextLine());
            if (c==1) {
                System.out.print("Dept Id: "); int did = Integer.parseInt(sc.nextLine());
                List<model.Complaint> cs = officer.viewDeptComplaints(did);
                for (model.Complaint cp : cs) System.out.println("ID:" + cp.getComplaintId() + " Status:" + cp.getStatus() + " Desc:" + cp.getDescription());
            } else if (c==2) {
                System.out.print("Complaint ID: "); int cid = Integer.parseInt(sc.nextLine());
                System.out.print("Officer Id: "); int oid = Integer.parseInt(sc.nextLine());
                boolean ok = officer.assignToComplaint(cid, oid);
                System.out.println(ok ? "Assigned." : "Failed.");
            } else if (c==3) {
                System.out.print("Complaint ID: "); int cid = Integer.parseInt(sc.nextLine());
                System.out.print("Resolution Notes: "); String notes = sc.nextLine();
                boolean ok = officer.resolveComplaint(cid, notes);
                System.out.println(ok ? "Resolved." : "Failed.");
            } else break;
        }
    }
}
