package Recursion;

public class Fibonacci {
    public static int fibonacci(int n,int a,int b){
        if(n ==0 || n == 1){
            return n;
        }
         int c=a+b;
        System.out.print(c+" ");
            return fibonacci(n-1,b,c);
    }
    public static void main(String[] args) {
        System.out.print("0 1 ");
        fibonacci(10,0,1);

    }
}
