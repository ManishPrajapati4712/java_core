package java_Polymorphism;

// Using 'super' Keyword for Parent Variable, Method, and Constructor in Java
class Animal {

    String name = "Animal";

    Animal() {
        System.out.println("Animal Constructor");
    }

    void sound() {
        System.out.println("Animal makes sound");
    }
}

class Dog extends Animal {

    String name = "Dog";

    Dog() {
        super();
        System.out.println("Dog Constructor");
    }

    void display() {

        System.out.println(super.name);

        super.sound();

        System.out.println(name);
    }
}

public class SuperKeyword {

    public static void main(String[] args) {

        Dog d = new Dog();

        d.display();

    }
}
