package java_oops;

// Calling Current Class Constructor Using this() in Java
class Student {

    Student() {

        this(20);
        System.out.println("Default Constructor");
    }

    Student(int age) {

        System.out.println("Age = " + age);
    }
}

public class example17 {
    public static void main(String[] args) {

        Student s = new Student();
    }
}
