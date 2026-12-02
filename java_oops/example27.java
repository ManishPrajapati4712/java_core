package java_oops;
// IS-A Relationship (Inheritance) in Java

class Vehicle {

    void start() {

        System.out.println("Vehicle Started");
    }
}

class Car extends Vehicle {

    void drive() {

        System.out.println("Car is Driving");
    }
}

public class example27 {

    public static void main(String[] args) {

        Car c = new Car();

        c.start();
        c.drive();
    }
}
