package java_oops;

// Static Variable in Java
class Student {

    int rollNo;

    static String college = "Parul University";
}

public class example12 {
    public static void main(String[] args) {

        Student s1 = new Student();
        Student s2 = new Student();

        s1.rollNo = 101;
        s2.rollNo = 102;

        System.out.println(s1.rollNo);
        System.out.println(s2.rollNo);

        System.out.println(Student.college);
    }
}
