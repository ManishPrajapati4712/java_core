package java_oops;

// Returning Current Object Using 'this' Keyword in Java

class Student {

    Student getStudent() {

        return this;
    }

    void display() {

        System.out.println("Hello Student");
    }
}

public class example19 {

    public static void main(String[] args) {

        Student s = new Student();

        s.getStudent().display();
    }
}
