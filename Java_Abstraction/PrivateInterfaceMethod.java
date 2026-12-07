package Java_Abstraction;

// Private Method Inside Java Interface
interface Message {

    private void display() {
        System.out.println("Private Method");
    }

    default void show() {
        display();
    }
}

public class PrivateInterfaceMethod {

    public static void main(String[] args) {

        Message m = new Message() {};

        m.show();

    }
}
