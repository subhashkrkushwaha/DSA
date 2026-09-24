package practis.stirng;

public class RansomNote {
    public static boolean canConstruct(String ransomNote, String magazine) {
        if(ransomNote.length() > magazine.length()){
            return false;
        }
        int[] fre=new int[26];
        for(int i=0;i<ransomNote.length();i++){
            char c =ransomNote.charAt(i);
            fre[c-'a']++;
        }
        for(int i=0;i<magazine.length();i++){
            char c =magazine.charAt(i);
            if(fre[c-'a']>0){
                fre[c-'a']--;
            }
        }
        for (int i=0;i<ransomNote.length();i++) {
            // kya check karna hai?
            char c = ransomNote.charAt(i);
            if (fre[c-'a']>0) {
                return false;
            }
        }
        return true;
    }
    static void main(String[] args) {

        String  ransomNote = "aa", magazine = "aab";
        System.out.print(canConstruct( ransomNote, magazine));
    }
}
