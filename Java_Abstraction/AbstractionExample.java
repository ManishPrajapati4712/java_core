package Java_Abstraction;

// Abstraction Example Using Abstract Class (ATM and SBI) in Java
abstract class ATM {

    abstract void withdraw();

    void checkBalance() {
        System.out.println("Checking Balance");
    }
}

class SBI extends ATM {

    @Override
    void withdraw() {
        System.out.println("Money Withdrawn from SBI");
    }
}

public class AbstractionExample {

    public static void main(String[] args) {

        SBI s = new SBI();

        s.withdraw();
        s.checkBalance();

    }
}
