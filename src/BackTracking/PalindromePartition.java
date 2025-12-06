package BackTracking;

import java.util.ArrayList;

public class PalindromePartition {

    public static boolean isPlidrom(String s){
        String reverse= new StringBuilder(s).reverse().toString();
        return s.equals(reverse) ;
    }

    public  static void getAllPali(String s, ArrayList<String> com , ArrayList<ArrayList<String>> ans){

        if(s.length() == 0){
            ans.add(new ArrayList<>(com));
            return;
        }

        for(int i=0;i<s.length();i++){
            String part = s.substring(0,i+1);
            if(isPlidrom(part)){
                com.add(part);
                getAllPali(s.substring(i+1),com,ans);
                com.remove(com.size()-1);
            }
        }

    }

    public static void main(String[] args) {
       String s= "aab";
        ArrayList<ArrayList<String>> ans = new ArrayList<>();
        ArrayList<String> com = new ArrayList<>();
        getAllPali(s,com,ans);
        System.out.println(ans);
    }
}
