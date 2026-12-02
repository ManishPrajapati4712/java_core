package java_oops;
// Calling Current Class Method Using 'this' Keyword in Java

class Student {

    void study() {

        System.out.println("Studying");
    }

    void display() {

        this.study();
    }
}

public class example16 {

    public static void main(String[] args) {

        Student s = new Student();

        s.display();
    }
}
