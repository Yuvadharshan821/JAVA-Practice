import java.util.Scanner;

class StudentChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter student name: ");
        String name = sc.nextLine();

        System.out.print("Enter marks (0-100): ");
        int marks = sc.nextInt();

        System.out.print("Enter age: ");
        int age = sc.nextInt();

        if (marks == 100) {
            System.out.println("Excellent! Perfect score!");
        }

        if (marks >= 40) {
            System.out.println("Status: Pass");
        } else {
            System.out.println("Status: Fail");
        }

        if (marks >= 90) {
            System.out.println("Grade: A+");
        } else if (marks >= 75) {
            System.out.println("Grade: A");
        } else if (marks >= 60) {
            System.out.println("Grade: B");
        } else if (marks >= 40) {
            System.out.println("Grade: C");
        } else {
            System.out.println("Grade: F");
        }

        if (age >= 18) {
            if (marks >= 50) {
                System.out.println(name + " is eligible to vote and has good marks.");
            } else {
                System.out.println(name + " is eligible to vote but needs to improve marks.");
            }
        } else {
            System.out.println(name + " is not eligible to vote due to age.");
        }

        if (marks % 2 == 0) {
            System.out.println("Your marks are an even number.");
        } else {
            System.out.println("Your marks are an odd number.");
        }

        sc.close();
    }
}
