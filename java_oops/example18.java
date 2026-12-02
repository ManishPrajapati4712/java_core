package java_oops;
// Passing Current Object as Method Argument Using 'this' in Java
class Student {

    void display() {

        System.out.println("Student Object");
    }

    void show(Student s) {

        s.display();
    }

    void call() {

        show(this);
    }
}

public class example18 {

    public static void main(String[] args) {

        Student s = new Student();

        s.call();
    }
}
