package java_oops;
// Using super() to Call Parent Class Constructor in Java

class Parent {

    Parent() {

        System.out.println("Parent Constructor");
    }
}

class Child extends Parent {

    Child() {

        super();

        System.out.println("Child Constructor");
    }
}

public class example26 {

    public static void main(String[] args) {

        Child c = new Child();
    }
}