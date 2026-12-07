package java_Polymorphism;

// Instance Initializer Block Execution Before Constructor in Java
class Student {

    int marks;

    {
        marks = 90;
        System.out.println("Initializer Block");
    }

    Student() {
        System.out.println("Constructor");
    }

    void display() {
        System.out.println("Marks: " + marks);
    }
}

public class InstanceInitializerBlock {

    public static void main(String[] args) {

        Student s = new Student();

        s.display();

    }
}