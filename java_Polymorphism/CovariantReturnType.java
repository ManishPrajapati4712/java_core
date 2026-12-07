package java_Polymorphism;

// Covariant Return Type in Method Overriding in Java
class Animal {

    Animal getAnimal() {
        return this;
    }
}

class Dog extends Animal {

    @Override
    Dog getAnimal() {
        return this;
    }

    void bark() {
        System.out.println("Dog is barking");
    }
}

public class CovariantReturnType {

    public static void main(String[] args) {

        Dog d = new Dog();

        Dog result = d.getAnimal();

        result.bark();

    }
}