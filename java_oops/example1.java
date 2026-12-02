package java_oops;

// Class and Object in Java
class Student {

    String name;
    int age;
    int marks;

    void study() {
        System.out.println(name + " is studying");
    }
}

public class example1 {
    public static void main(String[] args) {

        Student s1 = new Student();

        s1.name = "Rahul";
        s1.age = 20;
        s1.marks = 85;

        System.out.println(s1.name);
        System.out.println(s1.age);
        System.out.println(s1.marks);

        s1.study();
    }
}
