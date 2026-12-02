package java_oops;
// Parameterized Constructor in Java
class Student {

    String name;
    int age;

    Student(String n, int a) {

        name = n;
        age = a;
    }

    void display() {

        System.out.println(name + " " + age);
    }
}

public class example9 {

    public static void main(String[] args) {

        Student s1 = new Student("Rahul", 20);

        Student s2 = new Student("Amit", 22);

        s1.display();
        s2.display();
    }
}
