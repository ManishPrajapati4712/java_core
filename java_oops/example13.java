package java_oops;

// Static Method in Java
class Calculator {

    static int add(int a, int b) {

        return a + b;
    }
}

public class example13 {
    public static void main(String[] args) {

        int result = Calculator.add(10, 20);

        System.out.println(result);
    }
}
