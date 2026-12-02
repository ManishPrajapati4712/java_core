package java_oops;

// Method Without Parameters in Java
public class example3 {
    public static void main(String[] args) {

        Student s = new Student();

        s.study();
    }

}

class Student {

    void study() {

        System.out.println("Student is studying");
    }
}
