package practis;

public class Reverese {
    public static int reverse(int x) {
        int count=0;
        while (x != 0) {

             int y = x % 10;
             if(count > Integer.MAX_VALUE/10 || count < Integer.MIN_VALUE/10){
                 return 0;
             }
            count = count * 10 +y;
            x = x / 10;
        }
        return count;
    }
    public static void main(String[] args) {
        System.out.println(Reverese.reverse(1534236469));
    }
}
