package Java_Abstraction;

// Static Method Inside Java Interface
interface Calculator {

    static void add() {
        System.out.println(10 + 20);
    }
}

public class StaticInterface {

    public static void main(String[] args) {

        Calculator.add();

    }
}
