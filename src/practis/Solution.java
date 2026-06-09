package practis;

import java.util.Arrays;

class Solution {
    public static String longestCommonPrefix(String[] strs) {
        String ans="";
//        Arrays.sort(strs);
        String first = strs[0];
        String last = strs[strs.length-1];
        for(int i=0;i<strs.length-1;i++){
            if(first.charAt(i) != last.charAt(i)){
                return ans.toString();
            }
            ans+= (first.charAt(i));
        }
        return ans.toString();
    }
    public static void main(String[] args) {
//        String[] strs = {"flower","flow","flight"};
        String[] strs = {"f"};
        System.out.println(longestCommonPrefix(strs));

    }
}