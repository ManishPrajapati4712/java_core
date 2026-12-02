package java_oops;

// Class and Multiple Objects in Java
public class example2 {
    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student();

        s1.name = "Rahul";
        s1.age = 20;

        s2.name = "Amit";
        s2.age = 22;

        s1.display();
        s2.display();
    }
}

class Student {
    String name;
    int age;

    void display() {
        System.out.println(name + " " + age);
    }
}
