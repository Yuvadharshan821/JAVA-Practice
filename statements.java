import java.util.Scanner;

class ConditionalDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number to check if it is positive or negative: ");
        int number = sc.nextInt();
        if(number > 0) {
            System.out.println(number + " is positive.");
        } else if(number < 0) {
            System.out.println(number + " is negative.");
        } else {
            System.out.println("The number is zero.");
        }

        System.out.print("\nEnter a number to check if it is even or odd: ");
        int num = sc.nextInt();
        if(num % 2 == 0) {
            System.out.println(num + " is even.");
        } else {
            System.out.println(num + " is odd.");
        }

        System.out.print("\nEnter marks (0-100) to calculate grade: ");
        int marks = sc.nextInt();
        if(marks >= 90) {
            System.out.println("Grade: A+");
        } else if(marks >= 75) {
            System.out.println("Grade: A");
        } else if(marks >= 60) {
            System.out.println("Grade: B");
        } else if(marks >= 40) {
            System.out.println("Grade: C");
        } else {
            System.out.println("Grade: F");
        }

        sc.nextLine();
        System.out.print("\nEnter your name: ");
        String name = sc.nextLine();
        System.out.print("Enter your age: ");
        int age = sc.nextInt();
        System.out.print("Are you a citizen? (true/false): ");
        boolean isCitizen = sc.nextBoolean();

        if(age >= 18) {
            if(isCitizen) {
                System.out.println(name + " is eligible to vote.");
            } else {
                System.out.println(name + " is not eligible to vote (not a citizen).");
            }
        } else {
            System.out.println(name + " is not eligible to vote (too young).");
        }

        System.out.print("\nEnter your weight (kg): ");
        int weight = sc.nextInt();
        System.out.print("Do you have any disease? (true/false): ");
        boolean hasDisease = sc.nextBoolean();
        System.out.print("Had any surgery recently? (true/false): ");
        boolean hadSurgeryRecently = sc.nextBoolean();

        if(age >= 18) {
            if(weight >= 50) {
                if(!hasDisease && !hadSurgeryRecently) {
                    System.out.println(name + " is eligible to donate blood.");
                } else {
                    System.out.println(name + " is not eligible due to health reasons.");
                }
            } else {
                System.out.println(name + " is not eligible due to low weight.");
            }
        } else {
            System.out.println(name + " is not eligible due to age.");
        }

        System.out.println("\nAll checks completed.");
        sc.close();
    }
}
