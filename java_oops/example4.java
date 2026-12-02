package java_oops;

// Method With Parameters in Java
public class example4 {
    public static void main(String[] args) {

        Calculator c = new Calculator();

        c.add(10, 20);
        c.add(50, 30);
    }
}

class Calculator {

    void add(int a, int b) {

        int sum = a + b;

        System.out.println("Sum = " + sum);
    }
}
