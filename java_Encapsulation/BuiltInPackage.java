package java_Encapsulation;

// Using a Built-In Java Package (java.util.Scanner)
import java.util.Scanner;

public class BuiltInPackage {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your name: ");

        String name = sc.nextLine();

        System.out.println("Hello " + name);

        sc.close();
    }
}
