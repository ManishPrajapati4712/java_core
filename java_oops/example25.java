package java_oops;

// Using 'super' Keyword to Call Parent Class Method in Java
class Parent {

    void display() {

        System.out.println("Parent Method");
    }
}

class Child extends Parent {

    void display() {

        System.out.println("Child Method");
    }

    void show() {

        super.display();
        display();
    }
}

public class example25 {
    public static void main(String[] args) {

        Child c = new Child();

        c.show();
    }

}
