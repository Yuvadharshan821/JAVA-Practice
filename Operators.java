public class Operators {
    public static void main(String[] args) {
        int a = 10, b = 3;

        // Arithmetic
        System.out.println("Arithmetic Operators:");
        System.out.println("a + b = " + (a + b));
        System.out.println("a - b = " + (a - b));
        System.out.println("a * b = " + (a * b));
        System.out.println("a / b = " + (a / b));
        System.out.println("a % b = " + (a % b));
        System.out.println("a++ = " + (a++));
        System.out.println("++b = " + (++b));

        // Relational
        System.out.println("\nRelational Operators:");
        System.out.println("a == b: " + (a == b));
        System.out.println("a != b: " + (a != b));
        System.out.println("a > b: " + (a > b));
        System.out.println("a < b: " + (a < b));
        System.out.println("a >= b: " + (a >= b));
        System.out.println("a <= b: " + (a <= b));

        // Logical
        System.out.println("\nLogical Operators:");
        System.out.println("(a > 5 && b < 5): " + (a > 5 && b < 5));
        System.out.println("(a > 5 || b < 5): " + (a > 5 || b < 5));
        System.out.println("!(a > b): " + !(a > b));

        // Assignment
        System.out.println("\nAssignment Operators:");
        int c = 5;
        c += 2; System.out.println("c += 2 → " + c);
        c -= 1; System.out.println("c -= 1 → " + c);
        c *= 3; System.out.println("c *= 3 → " + c);
        c /= 2; System.out.println("c /= 2 → " + c);
        c %= 3; System.out.println("c %= 3 → " + c);

        // Ternary
        System.out.println("\nTernary Operator:");
        int max = (a > b) ? a : b;
        System.out.println("Max of a and b: " + max);

        // Bitwise
        System.out.println("\nBitwise Operators:");
        System.out.println("a & b = " + (a & b));
        System.out.println("a | b = " + (a | b));
        System.out.println("a ^ b = " + (a ^ b));
        System.out.println("~a = " + (~a));
        System.out.println("a << 1 = " + (a << 1));
        System.out.println("a >> 1 = " + (a >> 1));
        System.out.println("a >>> 1 = " + (a >>> 1));

        // instanceof
        System.out.println("\nInstanceof Operator:");
        String s = "Hello";
        System.out.println("s instanceof String: " + (s instanceof String));
    }
}
