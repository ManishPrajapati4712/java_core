package java_Polymorphism;

// Checking Object Type with 'instanceof' Operator in Java
class Animal {
}

class Dog extends Animal {
}

class Cat extends Animal {
}

public class InstanceofOperator {

    public static void main(String[] args) {

        Dog d = new Dog();

        System.out.println(d instanceof Dog);

        System.out.println(d instanceof Animal);

        //System.out.println(d instanceof Cat);

        System.out.println(d instanceof Object);

    }
}