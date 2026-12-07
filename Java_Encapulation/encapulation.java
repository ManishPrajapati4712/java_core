package Java_Encapulation;

// Encapsulation with Constructor, Getters, Setters, and Validation in Java
public class encapulation {

    private int id;
    private String name;
    private double marks;

    public encapulation(int id, String name, double marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getMarks() {
        return marks;
    }

    public void setMarks(double marks) {
        if (marks >= 0 && marks <= 100) {
            this.marks = marks;
        } else {
            System.out.println("Invalid Marks!");
        }
    }

    public void displayDetails() {
        System.out.println("Student ID: " + id);
        System.out.println("Student Name: " + name);
        System.out.println("Student Marks: " + marks);
    }
    public static void main(String[] args) {
        encapulation s=new encapulation(101,"abcd", 75);
        s.displayDetails();
    }
}