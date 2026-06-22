// Student Information.java
import java.util.Scanner;

public class StudentInfo{
    public static void main(String[] args) {
        //  This is to create Scanner object for user input
        Scanner scanner = new Scanner(System.in);

        // Collect student information
        System.out.println("======== STUDENT INFORMATION SYSTEM ========");

        System.out.print("Enter Full Name: ");
        String fullName = scanner.nextLine();

        System.out.print("Enter Index Number: ");
        String indexNumber = scanner.nextLine();

        System.out.print("Enter Age: ");
        int age = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        System.out.print("Enter Gender (M/F): ");
        String gender = scanner.nextLine();

        System.out.print("Enter Department: ");
        String department = scanner.nextLine();

        System.out.print("Enter Level: ");
        int level = scanner.nextInt();

        System.out.print("Enter GPA: ");
        double gpa = scanner.nextDouble();

        // Determine adult status
        boolean isAdult = age >= 18;
        String adultStatus = isAdult ? "YES" : "NO";

        // Determine academic classification based on GPA
        String academicClass;
        if (gpa >= 3.5 && gpa <= 4.0) {
            academicClass = "First Class";
        } else if (gpa >= 3.0 && gpa < 3.5) {
            academicClass = "Second Class Upper";
        } else if (gpa >= 2.5 && gpa < 3.0) {
            academicClass = "Second Class Lower";
        } else if (gpa < 2.5 && gpa >= 0) {
            academicClass = "Pass";
        } else {
            academicClass = "Invalid GPA";
        }

        // Display formatted student profile
        System.out.println("\n======== STUDENT PROFILE ========");
        System.out.println("Name: " + fullName);
        System.out.println("Index: " + indexNumber);
        System.out.println("Age: " + age);
        System.out.println("Gender: " + gender);
        System.out.println("Department: " + department);
        System.out.println("Level: " + level);
        System.out.printf("GPA: %.2f\n", gpa);
        System.out.println();
        System.out.println("Adult Status: " + adultStatus);
        System.out.println("Academic Class: " + academicClass);
        System.out.println("================================");

        // Close scanner
        scanner.close();
    }
}