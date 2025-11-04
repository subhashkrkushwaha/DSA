package Practis;

import java.util.Scanner;

public class some {

    public static int maximSep(int n) {
        int x = n, a = 0, b = 0, c = 1;
        while (x != 0) {
            a = x % 10;
            c *= a;
            x = x / 10;
        }
        return c;
    }
    public static void main(String args[]){
//        Scanner s  = new Scanner(System.in);
//        int n = s.nextInt();
//        char c = s.next().charAt(0);
//        System.out.println( maximSep(n));
        int n= Integer.MAX_VALUE;
        int ns= Integer.MIN_VALUE;
        System.out.println(n);
        System.out.println(ns);
    }
}
