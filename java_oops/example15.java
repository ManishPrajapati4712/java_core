package java_oops;

// Instance Variable vs. Local Parameter Using 'this' Keyword in Java
class Student {

    String name;

    Student(String name) {

        this.name = name;
    }

    void display() {

        System.out.println(this.name);
    }
}

public class example15 {
    public static void main(String[] args) {

        Student s = new Student("Rahul");

        s.display();
    }
}
