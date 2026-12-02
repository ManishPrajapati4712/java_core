package java_oops;
// Method With Return Value in Java
public class example5 {
     public static void main(String[] args) {

        Calculator c = new Calculator();

        int result = c.add(10, 20);

        System.out.println(result);
    }
}
class Calculator {

    int add(int a, int b) {

        return a + b;
    }
}

