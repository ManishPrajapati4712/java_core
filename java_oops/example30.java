package java_oops;
// Composition (Strong HAS-A Relationship) in Java

class Room {

    void display() {

        System.out.println("Room is available");
    }
}

class House {

    private Room room;

    House() {

        room = new Room();
    }

    void display() {

        room.display();

        System.out.println("House is available");
    }
}

public class example30 {
    public static void main(String[] args) {

        House h = new House();

        h.display();
    }
}
