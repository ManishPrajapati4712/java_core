package Java_Abstraction;

// Interface Variables (Implicitly public, static, final) in Java
interface College {

    int fees = 50000;
}

public class InterfaceVariable {

    public static void main(String[] args) {

        System.out.println(College.fees);

    }
}
