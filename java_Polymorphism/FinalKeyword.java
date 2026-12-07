package java_Polymorphism;

// Using the 'final' Keyword on Class, Variable, and Method in Java
final class Parent {

    final int number = 100;

    final void display() {
        System.out.println("Final Method");
    }
}

public class FinalKeyword {

    public static void main(String[] args) {

        Parent p = new Parent();

        System.out.println(p.number);

        p.display();

    }
}