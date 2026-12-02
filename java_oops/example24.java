package java_oops;
// Using 'super' Keyword to Access Parent Class Variable in Java

class Parent {

    int number = 100;
}

class Child extends Parent {

    int number = 200;

    void display() {

        System.out.println(number);
        System.out.println(super.number);
    }
}

public class example24 {

    public static void main(String[] args) {

        Child c = new Child();

        c.display();
    }
}