package Practis;

public class bitCheck {
    public static void main(String[] args) {
        int a=10,b=8;
        a = a ^ b;
        b = b ^ a;
         a = a ^ b;
        System.out.println(a+" "+b);
    }
}
