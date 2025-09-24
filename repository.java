package com.divyansh.examhall.main;




import com.divyansh.examhall.admin.admin;
import com.divyansh.examhall.invigilator.invigilator;
import com.divyansh.examhall.student.student;
import com.divyansh.examhall.exceptions.InvalidStudentLoginException;

import java.util.HashMap;
import java.util.Scanner;

public class repository {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        admin admin = new admin("admin01", "trophy");
        invigilator invig = new invigilator("invig01", "secure");

        System.out.print("Enter admin password: ");
        String adminInput = sc.next();

        if (admin.login(adminInput)) {
            admin.showAdminDash();
        } else {
            System.out.println("Invalid admin credentials.");
        }

        System.out.print("Enter invigilator password: ");
        String invigInput = sc.next();

        if (invig.login(invigInput)) {
            invig.showInvigilatorDash(admin);
        } else {
            System.out.println("Invalid invigilator credentials.");
        }

        // Hardcoded students for demo; these roll numbers should match those added by Admin
        HashMap<Integer, student> studentMap = new HashMap<>();
        studentMap.put(1, new student("divyansh", 1));
        studentMap.put(2, new student("arpit", 2));
        studentMap.put(3, new student("isab", 3));
        studentMap.put(4, new student("bharat", 4));
        studentMap.put(5, new student("abhinaya", 5));

        System.out.println("\n=== Student Login Portal ===");
        System.out.print("Enter your account password (roll number): ");
        int inputPass = sc.nextInt();

        if (studentMap.containsKey(inputPass)) {
            student s = studentMap.get(inputPass);
            try {
                if (s.login(inputPass)) {
                    // Fetch elective assigned by invigilator, default to "" if none
                    String elective = invig.getElectives().getOrDefault(inputPass, "");
                    System.out.println("Login successful.");
                    s.studentDashboard(elective);
                }
            } catch (InvalidStudentLoginException e) {
                System.out.println("Login failed: " + e.getMessage());
            }
        } else {
            System.out.println("Invalid student ID.");
        }

        sc.close();
    }
}
