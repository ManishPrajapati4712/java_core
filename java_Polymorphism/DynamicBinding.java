package java_Polymorphism;

// Dynamic Binding (Runtime Method Dispatch) in Java
class Parent {

    void show() {
        System.out.println("Parent Method");
    }
}

class Child extends Parent {

    @Override
    void show() {
        System.out.println("Child Method");
    }
}

public class DynamicBinding {

    public static void main(String[] args) {

        Parent p = new Child();

        p.show();

    }
}