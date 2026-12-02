package java_oops;
// IS-A Relationship Check Using 'instanceof' Operator in Java

class Animal {
}

class Dog extends Animal {
}

public class example28 {

    public static void main(String[] args) {

        Dog d = new Dog();

        System.out.println(d instanceof Dog);
        System.out.println(d instanceof Animal);
    }
}
