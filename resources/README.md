🏙️ Smart City Management System (Java + JDBC + Swing + FlatLaf)
📘 Overview

The Smart City Management System is a Java-based desktop application built with Swing for GUI and MySQL as the backend database.
It allows Citizens, Officers, and Admins to interact via a common portal for managing complaints and department coordination in a smart city setup.

This project uses JDBC for database connectivity and FlatLaf for a modern, clean-looking user interface.

🧩 Features

👤 User Authentication (Admin / Officer / Citizen)

🏢 Department Management (Admin view)

💬 Complaint Registration and Status Tracking

🧾 Role-based Dashboard

⚡ MySQL + JDBC Integration

💠 FlatLaf Modern GUI

🗂️ Folder Structure
SmartCity/
│
├── src/
│   ├── db/
│   │   └── DBConnection.java
│   ├── model/
│   ├── dao/
│   ├── service/
│   ├── SmartCityMain.java
│   └── SmartCityUI.java
│
├── lib/
│   ├── mysql-connector-j-9.5.0.jar
│   └── flatlaf-3.4.1.jar
│
├── bin/                ← (auto-generated after compilation)
└── README.md

🛠️ Prerequisites

Java JDK 17+ (ensure javac and java work in terminal)

MySQL Server (running locally)

MySQL Workbench (optional, for database viewing)

PowerShell / VS Code terminal

🧱 Database Setup
1️⃣ Open MySQL CLI or Workbench and run:
CREATE DATABASE IF NOT EXISTS SmartCityDB;
USE SmartCityDB;

-- Users table
CREATE TABLE IF NOT EXISTS users (
    user_id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password_hash VARCHAR(256) NOT NULL,
    role ENUM('Citizen','Officer','Admin') NOT NULL,
    name VARCHAR(100),
    contact VARCHAR(20)
);

-- Departments
CREATE TABLE IF NOT EXISTS departments (
    dept_id INT AUTO_INCREMENT PRIMARY KEY,
    dept_name VARCHAR(100) NOT NULL UNIQUE,
    description VARCHAR(255)
);

-- Officers
CREATE TABLE IF NOT EXISTS officers (
    officer_id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT NOT NULL,
    dept_id INT NOT NULL,
    FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE,
    FOREIGN KEY (dept_id) REFERENCES departments(dept_id) ON DELETE CASCADE
);

-- Complaints
CREATE TABLE IF NOT EXISTS complaints (
    complaint_id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT NOT NULL,
    dept_id INT NOT NULL,
    description TEXT,
    status ENUM('Pending','In Progress','Resolved') DEFAULT 'Pending',
    assigned_officer INT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    resolved_at TIMESTAMP NULL,
    rating INT NULL,
    resolution_notes TEXT,
    FOREIGN KEY (user_id) REFERENCES users(user_id),
    FOREIGN KEY (dept_id) REFERENCES departments(dept_id),
    FOREIGN KEY (assigned_officer) REFERENCES officers(officer_id) ON DELETE SET NULL
);

-- Sample Data
INSERT INTO users (username, password_hash, role, name, contact)
VALUES
('admin', SHA2('admin123',256), 'Admin', 'City Admin', '9999999999'),
('citizen1', SHA2('pass123',256), 'Citizen', 'Rahul Kumar', '9876543210'),
('officer1', SHA2('off123',256), 'Officer', 'Officer A', '9123456780');

INSERT INTO departments (dept_name, description)
VALUES ('Electricity','Power supply and outages'),
       ('Water','Water supply and pipeline issues'),
       ('Roads','Road repair and potholes');

INSERT INTO officers (user_id, dept_id) VALUES (3, 1);

⚙️ Compilation Steps
1️⃣ Open PowerShell or VS Code terminal in the project folder
cd "C:\Users\<YourName>\Desktop\SmartCity"

2️⃣ Compile all source files
javac -d bin -cp "lib/*" src\db\DBConnection.java src\model\*.java src\dao\*.java src\service\*.java src\*.java


This will create a bin/ folder with compiled .class files.

🚀 Running the Application

Run the main GUI:

java -cp "bin;lib/*" SmartCityUI

👥 Default Login Credentials
Role	Username	Password
Admin	admin	admin123
Citizen	citizen1	pass123
Officer	officer1	off123
🧾 Example Screens

Login Page (FlatLaf Modern Look)

Admin Panel → View Departments & Officers

Citizen Panel → View Submitted Complaints

Officer Panel → View Assigned Complaints

💡 Notes

Modify DBConnection.java with your own MySQL credentials:

private static final String USER = "root";
private static final String PASSWORD = "your_password_here";


Works with MySQL 8+ and Java 17+

FlatLaf and MySQL connector JARs must remain in the lib/ folder

🧰 Tools Used

Java Swing (GUI)

JDBC (Database Connectivity)

MySQL (Backend)

FlatLaf (UI Framework)

VS Code / IntelliJ (IDE)