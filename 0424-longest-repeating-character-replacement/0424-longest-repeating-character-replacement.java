class Solution {
    public int characterReplacement(String s, int k) {
        int left =0;
        int right =0;
        int n = s.length();

        int maxf =0;
        int maxLength =0;

        int [] freq = new int[26];


        while(right < n){
            char ch = s.charAt(right);
            freq[ch - 'A']++;

            maxf = Math.max(maxf, freq[ch-'A']);

            if((right - left + 1) - maxf > k){
                char leftChar = s.charAt(left);
                freq[leftChar - 'A']--;
                left++;
            }

            if((right - left + 1) - maxf <= k){
                maxLength = Math.max(maxLength, right - left + 1);
                right++;
            }

        }

        return maxLength;
    }
}