package com.attendance;

import java.sql.*;
import java.util.*;
import java.io.FileWriter;
import java.time.LocalDate;

public class AttendanceManager {
    private Map<Integer, Student> students = new HashMap<>();
    private Map<Integer, AttendanceRecord> attendanceMap = new HashMap<>();

    private final String URL = "jdbc:mysql://localhost:3306/attendancemanagement";
    private final String USER = "root";
    private final String PASSWORD = "root";

    public AttendanceManager() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.out.println("❌ JDBC Driver not found.");
        }
    }

    public Map<Integer, Student> getStudents() {
        return students;
    }

    public void addStudent(int id, String name, String email, String course, int year) {
        if (students.containsKey(id)) {
            System.out.println("Student ID already exists.");
            return;
        }

        Student student = new Student(id, name, email, course, year);
        students.put(id, student);
        attendanceMap.put(id, new AttendanceRecord());
        saveStudentToDB(student);
        System.out.println("✅ Student added successfully.");
    }

    public void markAttendanceWithStatus(int id, String date, String status) {
        if (!students.containsKey(id)) {
            System.out.println("❌ Student ID not found.");
            return;
        }

        AttendanceRecord record = attendanceMap.get(id);
        boolean added = record.addAttendance(date.trim(), status.trim());

        if (!added) {
            System.out.println("⚠️ Attendance already marked for " + date);
        } else {
            saveAttendanceToDB(id, date, status);
            System.out.println("✅ Marked " + status + " for " + students.get(id).getName() + " on " + date);
        }
    }

    public void showAttendanceReport() {
        System.out.println("\n📋 --- Full Attendance Report ---");
        for (int id : students.keySet()) {
            Student student = students.get(id);
            AttendanceRecord record = attendanceMap.get(id);
            System.out.println(student + " | Attendance: " + record.getAttendanceStatus() + " | Total Present: " + record.getTotalPresentDays());
        }
    }

    public void showAttendanceById(int id) {
        if (!students.containsKey(id)) {
            System.out.println("❌ Student ID not found.");
            return;
        }

        Student student = students.get(id);
        AttendanceRecord record = attendanceMap.get(id);
        System.out.println(student + " | Attendance: " + record.getAttendanceStatus() + " | Total Present: " + record.getTotalPresentDays());
    }

    public void searchStudentByName(String name) {
        System.out.println("\n🔍 --- Search Results ---");
        for (Student student : students.values()) {
            if (student.getName().toLowerCase().contains(name.toLowerCase())) {
                System.out.println(student);
            }
        }
    }

    public void exportReportToFile(String filename) {
        try (FileWriter writer = new FileWriter(filename)) {
            for (int id : students.keySet()) {
                Student student = students.get(id);
                AttendanceRecord record = attendanceMap.get(id);
                writer.write(student + " | Attendance: " + record.getAttendanceStatus() + " | Total Present: " + record.getTotalPresentDays() + "\n");
            }
            System.out.println("✅ Report exported to " + filename);
        } catch (Exception e) {
            System.out.println("❌ Failed to export report.");
            e.printStackTrace();
        }
    }

    private void saveStudentToDB(Student student) {
        String sql = "INSERT INTO students (id, name, email, course, year) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, student.getId());
            stmt.setString(2, student.getName());
            stmt.setString(3, student.getEmail());
            stmt.setString(4, student.getCourse());
            stmt.setInt(5, student.getYear());
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("❌ Failed to save student to DB.");
            e.printStackTrace();
        }
    }

    private void saveAttendanceToDB(int id, String date, String status) {
        String sql = "INSERT INTO attendance (student_id, date, status) VALUES (?, ?, ?)";
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.setString(2, date);
            stmt.setString(3, status);
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("❌ Failed to save attendance to DB.");
            e.printStackTrace();
        }
    }
}
