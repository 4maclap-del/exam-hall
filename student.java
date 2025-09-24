package com.divyansh.examhall.student;



import com.divyansh.examhall.exceptions.InvalidStudentLoginException;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class student {
    String name;
    int accountPass;
    int dataPrivacyScore = 0;
    int marketingScore = 0;

    Scanner sc = new Scanner(System.in);

    public student(String name, int accountPass) {
        this.name = name;
        this.accountPass = accountPass;
    }

    public boolean login(int pass) throws InvalidStudentLoginException {
        if (pass != accountPass) {
            throw new InvalidStudentLoginException("Incorrect password for student " + name);
        }
        return true;
    }

    public void studentDashboard(String electiveSubject) {
        while (true) {
            System.out.println("\n--- Welcome " + name + " ---");
            System.out.println("Your elective subject is: " + electiveSubject);
            System.out.println("1. Take test");
            System.out.println("2. View test score");
            System.out.println("3. Logout");
            System.out.print("Enter choice: ");

            int ch = sc.nextInt();

            switch (ch) {
                case 1:
                    if ("data privacy".equalsIgnoreCase(electiveSubject)) {
                        takeDataPrivacyTest();
                    } else if ("marketing".equalsIgnoreCase(electiveSubject)) {
                        takeMarketingTest();
                    } else {
                        System.out.println("No test assigned for your elective.");
                    }
                    break;
                case 2:
                    if ("data privacy".equalsIgnoreCase(electiveSubject)) {
                        System.out.println("Data Privacy Score: " + dataPrivacyScore + "/3");
                    } else if ("marketing".equalsIgnoreCase(electiveSubject)) {
                        System.out.println("Marketing Score: " + marketingScore + "/3");
                    } else {
                        System.out.println("No score available.");
                    }
                    break;
                case 3:
                    System.out.println("Logging out...");
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    public void takeDataPrivacyTest() {
        HashMap<String, String> questions = new HashMap<>();
        questions.put("GDPR", "Europe");
        questions.put("Encryption", "Data Protection");
        questions.put("Cookie Consent", "User Agreement");

        System.out.println("\nMatch the following for Data Privacy:");
        int count = 0;
        Scanner scanner = new Scanner(System.in);
        for (Map.Entry<String, String> entry : questions.entrySet()) {
            System.out.print("Match for \"" + entry.getKey() + "\": ");
            String answer = scanner.nextLine().trim();
            if (answer.equalsIgnoreCase(entry.getValue())) {
                count++;
            }
        }
        dataPrivacyScore = count;
        System.out.println("Test completed. Score: " + count + "/3");
    }

    public void takeMarketingTest() {
        HashMap<String, String> questions = new HashMap<>();
        questions.put("SEO", "Search Optimization");
        questions.put("KPI", "Performance Indicator");
        questions.put("CTR", "Click Rate");

        System.out.println("\nMatch the following for Marketing:");
        int count = 0;
        Scanner scanner = new Scanner(System.in);
        for (Map.Entry<String, String> entry : questions.entrySet()) {
            System.out.print("Match for \"" + entry.getKey() + "\": ");
            String answer = scanner.nextLine().trim();
            if (answer.equalsIgnoreCase(entry.getValue())) {
                count++;
            }
        }
        marketingScore = count;
        System.out.println("Test completed. Score: " + count + "/3");
    }
    
}
