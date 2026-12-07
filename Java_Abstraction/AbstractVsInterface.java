package Java_Abstraction;

// Combining Abstract Class and Interface in Java
abstract class Vehicle {

    abstract void start();

    void stop() {
        System.out.println("Vehicle Stopped");
    }
}

interface MusicSystem {

    void playMusic();
}

class Car extends Vehicle implements MusicSystem {

    @Override
    void start() {
        System.out.println("Car Started");
    }

    @Override
    public void playMusic() {
        System.out.println("Music Playing");
    }
}

public class AbstractVsInterface {

    public static void main(String[] args) {

        Car c = new Car();

        c.start();
        c.stop();
        c.playMusic();

    }
}
