package practis.stirng;

public class ValidPalindrome {
    public static boolean isPalindrome(String s) {

        String p = s.toLowerCase().replaceAll("[^a-zA-Z]","");

        for(int i=0,j=p.length()-1;i<p.length();i++,j--){

               if(p.charAt(i) !=  p.charAt(j)){
                   return false;
               }
        }

                return true;
    }
    public static void main(String[] agr){
//        String s = "A man, a plan, a canal:  Panama";
        String s = "0P";
        System.out.println(isPalindrome(s));
    }
}
