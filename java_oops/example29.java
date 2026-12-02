package java_oops;

// Aggregation (HAS-A Relationship) in Java
class Teacher {

    String name;

    Teacher(String name) {

        this.name = name;
    }
}

class College {

    String collegeName;
    Teacher teacher;

    College(String collegeName, Teacher teacher) {

        this.collegeName = collegeName;
        this.teacher = teacher;
    }

    void display() {

        System.out.println("College: " + collegeName);

        System.out.println("Teacher: " + teacher.name);
    }
}

public class example29 {
    public static void main(String[] args) {

        Teacher t = new Teacher("Rahul");

        College c = new College("ABC College", t);

        c.display();
    }
}
