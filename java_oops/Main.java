package java_oops;
// Real-World OOP Example: Employee Management System in Java

class Department {

    String departmentName;

    Department(String departmentName) {

        this.departmentName = departmentName;
    }
}

class Employee {

    int id;
    String name;

    static String company = "ABC Technologies";

    Department department;

    Employee(int id, String name, Department department) {

        this.id = id;
        this.name = name;
        this.department = department;
    }

    void display() {

        System.out.println("ID: " + this.id);
        System.out.println("Name: " + this.name);
        System.out.println("Company: " + company);
        System.out.println("Department: " + department.departmentName);
    }
}

class Manager extends Employee {

    Manager(int id, String name, Department department) {

        super(id, name, department);
    }

    void manageTeam() {

        System.out.println("Manager is managing team");
    }
}

public class Main {

    public static void main(String[] args) {

        Department d = new Department("IT");

        Manager m = new Manager(101, "Rahul", d);

        m.display();

        m.manageTeam();
    }
}
