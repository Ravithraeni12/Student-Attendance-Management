package com.attendance;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        AttendanceManager manager = new AttendanceManager();
        Scanner scanner = new Scanner(System.in);

        System.out.println("📘 Welcome to Student Attendance System");

        while (true) {
            System.out.println("\nChoose an option:");
            System.out.println("1. Add Student");
            System.out.println("2. Mark Attendance (Present/Absent)");
            System.out.println("3. Show Full Attendance Report");
            System.out.println("4. Show Attendance by Student ID");
            System.out.println("5. Search Student by Name");
            System.out.println("6. Export Report to File");
            System.out.println("7. Exit");

            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter Student ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Enter Name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter Email: ");
                    String email = scanner.nextLine();
                    System.out.print("Enter Course: ");
                    String course = scanner.nextLine();
                    System.out.print("Enter Year: ");
                    int year = scanner.nextInt();
                    scanner.nextLine();
                    manager.addStudent(id, name, email, course, year);
                    break;

                case 2:
                    System.out.print("Enter Student ID: ");
                    int attendId = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Enter Date (YYYY-MM-DD): ");
                    String date = scanner.nextLine();
                    System.out.print("Enter Status (Present/Absent): ");
                    String status = scanner.nextLine();
                    manager.markAttendanceWithStatus(attendId, date, status);
                    break;

                case 3:
                    manager.showAttendanceReport();
                    break;

                case 4:
                    System.out.print("Enter Student ID: ");
                    int viewId = scanner.nextInt();
                    scanner.nextLine();
                    manager.showAttendanceById(viewId);
                    break;

                case 5:
                    System.out.print("Enter Name to Search: ");
                    String searchName = scanner.nextLine();
                    manager.searchStudentByName(searchName);
                    break;

                case 6:
                    System.out.print("Enter filename to export (e.g., report.txt): ");
                    String filename = scanner.nextLine();
                    manager.exportReportToFile(filename);
                    break;

                case 7:
                    System.out.println("👋 Exiting... Thank you!");
                    scanner.close();
                    return;

                default:
                    System.out.println("❌ Invalid choice. Please try again.");
            }
        }
    }
}