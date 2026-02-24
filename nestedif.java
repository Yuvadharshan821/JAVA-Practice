import java.util.Scanner;

class BloodDonationChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter candidate name: ");
        String name = sc.nextLine();

        System.out.print("Enter age: ");
        int age = sc.nextInt();

        System.out.print("Enter weight (kg): ");
        int weight = sc.nextInt();

        System.out.print("Do you have any disease? (true/false): ");
        boolean hasDisease = sc.nextBoolean();

        System.out.print("Had any surgery recently? (true/false): ");
        boolean hadSurgeryRecently = sc.nextBoolean();

        System.out.println("----------------------------");

        if(age >= 18) {
            if(weight >= 50) {
                if(!hasDisease) {
                    if(!hadSurgeryRecently) {
                        System.out.println(name + " is eligible to donate blood.");
                    } else {
                        System.out.println(name + " is not eligible due to recent surgery.");
                    }
                } else {
                    System.out.println(name + " is not eligible due to health condition.");
                }
            } else {
                System.out.println(name + " is not eligible due to low weight.");
            }
        } else {
            System.out.println(name + " is not eligible due to age.");
        }

        if(age >= 18 && weight >= 50 && !hasDisease && !hadSurgeryRecently) {
            System.out.println("Additional Check: " + name + " can safely donate blood today.");
        } else {
            System.out.println("Additional Check: " + name + " cannot donate blood today.");
        }

        if(age < 18) {
            System.out.println("Advice: Wait until age 18 to donate blood.");
        } else if(weight < 50) {
            System.out.println("Advice: Increase weight before donating blood.");
        } else if(hasDisease || hadSurgeryRecently) {
            System.out.println("Advice: Consult doctor before donating blood.");
        }

        System.out.println("----------------------------");
        System.out.println("Eligibility Check Completed.");

        sc.close();
    }
}
