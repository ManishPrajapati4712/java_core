package Java_Regexp;

// Regular Expressions in Java (Password and Email Validation)
public class Main {
    public static void main(String[] args) {
        String password = "Java@1234";
        String email = "test@gmail.com";

        String passwordRegex = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,20}$";

        String emailRegex = "^[A-Za-z0-9]+([._%+-][A-Za-z0-9]+)*@[A-Za-z0-9-]+(\\.[A-Za-z0-9-]+)*\\.[A-Za-z]{2,}$";

        System.out.println(password.matches(passwordRegex));
        System.out.println(email.matches(emailRegex));
    }
}