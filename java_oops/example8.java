package java_oops;

// No-Argument Constructor in Java
class Student {

    String name;
    int age;

    Student() {

        name = "Rahul";
        age = 20;
    }

    void display() {

        System.out.println(name);
        System.out.println(age);
    }
}

public class example8 {
    public static void main(String[] args) {

        Student s = new Student();

        s.display();
    }
}
