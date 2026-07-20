import java.util.ArrayList;
import java.util.Scanner;

class Student {
    String name;
    double grade;

    Student(String name, double grade) {
        this.name = name;
        this.grade = grade;
    }
}

public class StudentGradeTracker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        System.out.print("Enter the number of students: ");
        int n = sc.nextInt();
        sc.nextLine(); // Consume newline
        
        // FIX: Prevent crash if the user enters 0 or a negative number
        if (n <= 0) {
            System.out.println("No students entered. Exiting program.");
            sc.close();
            return; 
        }

        // Input student details
        for (int i = 1; i <= n; i++) {
            System.out.println("\nStudent " + i);

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Grade: ");
            double grade = sc.nextDouble();
            sc.nextLine(); // Consume newline

            students.add(new Student(name, grade));
        }

        // Calculate statistics
        double total = 0;
        double highest = students.get(0).grade;
        double lowest = students.get(0).grade;

        String highestStudent = students.get(0).name;
        String lowestStudent = students.get(0).name;

        for (Student s : students) {
            total += s.grade;

            if (s.grade > highest) {
                highest = s.grade;
                highestStudent = s.name;
            }

            if (s.grade < lowest) {
                lowest = s.grade;
                lowestStudent = s.name;
            }
        }

        double average = total / students.size();

        // Display summary
        System.out.println("\n========== STUDENT REPORT ==========");

        System.out.printf("%-20s %-10s\n", "Name", "Grade");
        System.out.println("-----------------------------------");

        for (Student s : students) {
            System.out.printf("%-20s %-10.2f\n", s.name, s.grade);
        }

        System.out.println("-----------------------------------");
        System.out.printf("Average Grade : %.2f\n", average);
        System.out.println("Highest Grade : " + highest + " (" + highestStudent + ")");
        System.out.println("Lowest Grade  : " + lowest + " (" + lowestStudent + ")");

        sc.close();
    }
}