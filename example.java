// Character Shifting Using ASCII Values and Modulo Operator in Java

public class example {
    public static void main(String[] args) {
        char c='A';
        int k=2;
        int a=c;
        int r=c-2-65;
        int f=((r % 26) + 26) % 26;
        char b=(char)(f+65);
        //char R=(char)b
        System.out.println(b);
        
    }
}
