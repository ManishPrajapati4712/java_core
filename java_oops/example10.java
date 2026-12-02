package java_oops;

// Constructor Overloading in Java
class Student {

    String name;
    int age;

    Student() {

        name = "Unknown";
        age = 0;
    }

    Student(String n) {

        name = n;
        age = 18;
    }

    Student(String n, int a) {

        name = n;
        age = a;
    }

    void display() {

        System.out.println(name + " " + age);
    }
}

public class example10 {
    public static void main(String[] args) {

        Student s1 = new Student();

        Student s2 = new Student("Rahul");

        Student s3 = new Student("Amit", 22);

        s1.display();
        s2.display();
        s3.display();
    }
}
