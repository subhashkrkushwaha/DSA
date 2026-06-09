package practis;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;

public class TestMulipition {
    public static void main(String[] args) throws IOException {

        /*HashMap<Character,Integer> map = new HashMap<>();
        map.put('I', 1);
        String s="GG";
        int a = s.length();
        System.out.println((-5)*(-6));*/
//        System.out.println("Enter number = ");
//        int num= System.in.read();
//        //It return Assic Value
//        System.out.println("Out "+(num - 48));
        System.out.println("Enter number for BufferReader = ");

        InputStreamReader isr = new InputStreamReader(System.in);
        BufferedReader bf=new BufferedReader(isr);
        int nu= Integer.parseInt(bf.readLine());
        System.out.println("number = "+nu);
        bf.close();
    }
}
