package java_oops;

// Constructor Chaining Using this() in Java
class Student {

    String name;
    int age;

    Student() {

        this("Unknown", 0);
    }

    Student(String name, int age) {

        this.name = name;
        this.age = age;
    }

    void display() {

        System.out.println(name + " " + age);
    }
}

public class example11 {
    public static void main(String[] args) {

        Student s = new Student();

        s.display();
    }
}
