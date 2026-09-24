package String;

//question not under stand proper
public class Permutation {
public  static  boolean isFreSame(int[] fre,int[] win){
       for(int i=0;i<26;i++){
           if(fre[i]!=win[i]){
               return false;
           }
       }
       return true;
}
    public static boolean checkInclusion(String s1, String s2) {
        int[] fre = new int[26];
        for (int i = 0; i < s1.length(); i++) {
            int index = s1.charAt(i) - 'a';
            fre[index]++;
        }
        int windows = s1.length();
        for (int i = 0; i < s2.length(); i++) {
            int winIn = 0, idx = i;
            int[] wind = new int[26];
            while (winIn < windows && idx < s2.length()) {
                wind[s2.charAt(idx) - 'a']++;
                idx++;
                winIn++;
            }
            if (isFreSame(fre, wind)) {
                return true;
            }
        }

        return false;
    }
    public static void main(String[] args) {
          String s2 = "eidbaooo";
          String s1 = "ab";//permutation is exit or not
        System.out.println(checkInclusion(s1, s2));
    }
}
