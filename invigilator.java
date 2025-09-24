package com.divyansh.examhall.invigilator;




import com.divyansh.examhall.admin.admin;
import com.divyansh.examhall.exceptions.InvalidRollNumberException;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class invigilator {
    Scanner sc = new Scanner(System.in);
    String userID;
    String pw;

    private HashMap<Integer, Boolean> attendance = new HashMap<>();
    private HashMap<Integer, String> electives = new HashMap<>();

    public invigilator(String userID, String pw) {
        this.userID = userID;
        this.pw = pw;
    }

    public boolean login(String inputPw) {
        return this.pw.equals(inputPw);
    }

    public void showInvigilatorDash(admin admin) {
        while (true) {
            System.out.println("\n--- Invigilator Dashboard ---");
            System.out.println("1. Mark attendance");
            System.out.println("2. Check seat allotment");
            System.out.println("3. Assign elective subjects");
            System.out.println("4. Logout");
            System.out.print("Enter choice: ");

            int ch = sc.nextInt();

            switch (ch) {
                case 1:
                    try {
                        markAttendance(admin.getStudents());
                    } catch (InvalidRollNumberException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
                case 2:
                    checkSeatAllotment(admin.getTables());
                    break;
                case 3:
                    assignElectives(admin.getStudents());
                    break;
                case 4:
                    System.out.println("Logging out from Invigilator Dashboard...");
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    public void markAttendance(HashMap<Integer, String> students) throws InvalidRollNumberException {
        attendance.clear();
        System.out.println("\nMark attendance (enter roll number and then 'p' for present, other key for absent):");
        for (int i = 0; i < students.size(); i++) {
            System.out.print("Enter roll number: ");
            int rollNo = sc.nextInt();
            if (!students.containsKey(rollNo)) {
                throw new InvalidRollNumberException("Roll number " + rollNo + " not found.");
            }
            System.out.print("Is " + students.get(rollNo) + " present? (p for present): ");
            String status = sc.next();
            attendance.put(rollNo, status.equalsIgnoreCase("p"));
        }

        System.out.println("\nAttendance Summary:");
        for (Map.Entry<Integer, Boolean> entry : attendance.entrySet()) {
            String status = entry.getValue() ? "Present" : "Absent";
            System.out.println("Roll No: " + entry.getKey() + " - " + status);
        }
    }

    public void checkSeatAllotment(HashMap<Integer, Integer> tables) {
        System.out.println("\nSeat Allotment Details:");
        for (Map.Entry<Integer, Integer> entry : tables.entrySet()) {
            System.out.println("Roll No: " + entry.getKey() + " -> Table No: " + entry.getValue());
        }
        System.out.println("Check complete. If any issues found, inform admin.");
    }

    public void assignElectives(HashMap<Integer, String> students) {
        electives.clear();
        System.out.println("\nAssign elective subjects to students:");
        for (Integer rollNo : students.keySet()) {
            System.out.print("Elective for " + students.get(rollNo) + " (Roll No: " + rollNo + "): ");
            String subject = sc.next();
            electives.put(rollNo, subject.toLowerCase()); // store lower case for consistency
        }

        System.out.println("\nElectives assigned successfully:");
        for (Map.Entry<Integer, String> entry : electives.entrySet()) {
            System.out.println("Roll No: " + entry.getKey() + " -> " + entry.getValue());
        }
    }

    public HashMap<Integer, String> getElectives() {
        return electives;
    }
}
