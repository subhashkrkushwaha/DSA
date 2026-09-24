package practis.stirng;

public class LongestRepeatingCharacter {
    public static int characterReplacement(String s, int k) {
        int ans=0,n=s.length();


        int[] freq = new int[26];
        int left = 0;
        int maxFreq = 0;

        for(int right = 0; right < n; right++) {

            char ch = s.charAt(right);
            freq[ch - 'A']++;
            maxFreq = Math.max(maxFreq, freq[ch - 'A']);
            while( (right - left+1 ) - maxFreq > k) {
                freq[s.charAt(left) - 'A']--;
                left++;
            }
            ans = Math.max(ans, right - left + 1);
        }

        // brute force
//        for(int start=0;start<n;start++){//  starting substring
//            int[] freq=new int[26];
//             for(int end=start;end<n;end++){// ending of substring
//               char c=s.charAt(end);
//               freq[c-'A']++;
//               int len=end -start+1;
//                 int maxfreq=0;
//                 for( int i=0;i<26;i++){
//                     maxfreq=Math.max(maxfreq,freq[i]);
//                 }
//               int replacementsNeeded = len - maxfreq;
//                  if(replacementsNeeded <= k){
//                      ans=Math.max(ans,len);
//                  }
//             }
//        }

        return ans;
    }
    static void main(String[] args) {
       String s = "ABAB";
       int k = 2;
        System.out.println(characterReplacement(s,k));
    }
}
