// Variables, Variable Scope (Local, Instance, Static), and Naming Rules in Java

public class simple {
    int r=5; // instance variable
    static String name="abc";  // static variable
    public static void main(String[] args) {
        int marks;       // Declaration
        marks = 80;      // Initialization
        marks = 90;      // Re-assignment
        System.out.println(marks);

        /* Local variable, instance variable, and static variable */
        int a=20;       // local variable    
        simple s=new simple();
        System.out.println(s.r);

        /* Variable Naming Rules */
        int age = 21; // valid
        int $age =21 ; // valid ('$' is allowed in variable names)
        // int 1age=21; // Invalid: variable names cannot start with a digit (kept commented so the file compiles)
        

    }
}
