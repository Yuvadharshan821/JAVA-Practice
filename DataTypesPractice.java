public class DataTypesPractice {
    public static void main(String[] args) {

        // 1. int (Integer numbers)
        int a = 10;
        int b = 5;
        System.out.println("Integer operations:");
        System.out.println("a = " + a + ", b = " + b);
        System.out.println("Sum: " + (a + b));
        System.out.println("Difference: " + (a - b));
        System.out.println("Product: " + (a * b));
        System.out.println("Quotient: " + (a / b));
        System.out.println();

        // 2. double (Decimal numbers)
        double length = 7.5;
        double width = 4.2;
        double area = length * width;
        System.out.println("Double operations:");
        System.out.println("Length = " + length + ", Width = " + width);
        System.out.println("Area of rectangle: " + area);
        System.out.println();

        // 3. boolean (true/false)
        int age = 20;
        boolean isAdult = age >= 18; // true if age >= 18
        System.out.println("Boolean operations:");
        System.out.println("Age: " + age);
        System.out.println("Is adult? " + isAdult);
        System.out.println();

        // 4. char (Single character)
        char grade = 'A';
        char middleInitial = 'N';
        System.out.println("Char operations:");
        System.out.println("Grade: " + grade);
        System.out.println("Middle Initial: " + middleInitial);
        System.out.println();

        // 5. String (Text)
        String name = "Yuvadharsan";
        String city = "Chennai";
        System.out.println("String operations:");
        System.out.println("Name: " + name);
        System.out.println("I live in " + city);
        System.out.println();

        // 6. Challenge: Combine all types in one message
        double height = 5.9;
        boolean isStudent = true;
        System.out.println("Combined message:");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Height: " + height);
        System.out.println("Student? " + isStudent);
        System.out.println("Middle Initial: " + middleInitial);
    }
}
