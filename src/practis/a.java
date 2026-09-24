package practis;

import java.util.ArrayList;
import java.util.List;

public class a {
    public static List<Integer> findSubstring(String s, String[] words) {
        List<Integer> list=new ArrayList<>();
        int[] fre=new int[26];

        int f=0;
        for(String st : words){
            for(char c : st.toCharArray()){
                fre[c-'a']++;
                f++;
            }
        }

        int left=0;
        int match=0;
        for(int right=0;right<s.length();right++){

            char c = s.charAt(right);

            if(fre[c - 'a']>0){
                match++;
            }else{
               right= left++;
                match=0;
            }
                if(match == f  ){
                    list.add(left);
                    match=0;
                    right=left++;
                }
        }
        return list;
    }
    static void main(String[] args) {
        String s = "barfoothefoobarman", words[] = {"foo","bar"};
        System.out.println(findSubstring(s, words));
    }
}
