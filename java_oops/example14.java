package java_oops;

// Static Block in Java
class Student {

    static {

        System.out.println("Static Block");
    }

    Student() {

        System.out.println("Constructor");
    }
}

public class example14 {
    public static void main(String[] args) {

        Student s1 = new Student();

        Student s2 = new Student();
    }
}
