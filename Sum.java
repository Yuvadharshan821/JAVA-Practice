class Fact {
    long F = 1;

    Fact(int n) { 
        for (int i = 1; i <= n; i++) {
            F *= i;
        }
    }

    long getFactorial() {
        return F;
    }
}

class Addition {

    int add(int a, int b) {
        return a + b;
    }

    int sub(int a, int b) {
        return a - b;
    }
    
}

public class Sum {
    public static void main(String args[]) {

        Addition s = new Addition();
        Fact fa = new Fact(5); 

        int r = s.add(10, 20);
        int r1 = s.sub(30, 10);

        System.out.println("The Sum is : " + r);
        System.out.println("The Subtraction is : " + r1);
        System.out.println("Factorial is : " + fa.getFactorial());
    }
}
