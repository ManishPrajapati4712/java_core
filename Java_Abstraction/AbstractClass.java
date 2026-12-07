package Java_Abstraction;

// Abstract Class with Constructor, Abstract Method, and Concrete Method in Java
abstract class Animal {

    String name = "Dog";

    Animal() {
        System.out.println("Animal Constructor");
    }

    abstract void sound();

    void eat() {
        System.out.println("Animal is eating");
    }
}

class Dog extends Animal {

    @Override
    void sound() {
        System.out.println("Dog barks");
    }
}

public class AbstractClass {

    public static void main(String[] args) {

        Dog d = new Dog();

        System.out.println(d.name);

        d.sound();
        d.eat();

    }
}
