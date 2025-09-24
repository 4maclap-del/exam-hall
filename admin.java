
package com.divyansh.examhall.admin;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class admin {
    Scanner sc = new Scanner(System.in);
    String userID;
    String pw;

    private HashMap<Integer, String> students = new HashMap<>();
    private HashMap<Integer, Integer> tables = new HashMap<>();

    public admin(String userID, String pw) {
        this.userID = userID;
        this.pw = pw;
    }

    public boolean login(String inputPw) {
        return this.pw.equals(inputPw);
    }

    public HashMap<Integer, String> getStudents() {
        return students;
    }

    public HashMap<Integer, Integer> getTables() {
        return tables;
    }

    public void showAdminDash() {
        while (true) {
            System.out.println("\n--- Admin Dashboard ---");
            System.out.println("1. Assign students");
            System.out.println("2. Allot tables");
            System.out.println("3. Logout");
            System.out.print("Enter choice: ");

            int ch = sc.nextInt();

            if (ch == 1) {
                addStudent();
            } else if (ch == 2) {
                allotTables();
            } else if (ch == 3) {
                System.out.println("Exiting Admin Dashboard...");
                break;
            } else {
                System.out.println("Invalid choice.");
            }
        }
    }

    public void addStudent() {
        System.out.println("Enter the roll numbers and names of 5 students:");
        for (int i = 0; i < 5; i++) {
            System.out.print("Roll number: ");
            int rollNo = sc.nextInt();
            System.out.print("Name: ");
            String name = sc.next();
            students.put(rollNo, name);
        }
        System.out.println("Students assigned: " + students);
    }

    public void allotTables() {
        if (students.isEmpty()) {
            System.out.println("No students added yet. Please add students first.");
            return;
        }
        System.out.println("Allot table numbers to students:");
        for (Integer rollNo : students.keySet()) {
            System.out.print("Table number for roll no " + rollNo + ": ");
            int tableNo = sc.nextInt();
            tables.put(rollNo, tableNo);
        }
        System.out.println("Tables allotted: " + tables);
    }
}
