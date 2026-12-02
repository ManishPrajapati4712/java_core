package java_oops;
// Multilevel Inheritance in Java

class Grandfather {

    void house() {

        System.out.println("Grandfather has a house");
    }
}

class Father extends Grandfather {

    void car() {

        System.out.println("Father has a car");
    }
}

class Son extends Father {

    void bike() {

        System.out.println("Son has a bike");
    }
}

public class example22 {

    public static void main(String[] args) {

        Son s = new Son();

        s.house();
        s.car();
        s.bike();
    }
}
