class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int [] freq = new int[26];

        for(char ch : word.toCharArray()){
            freq[ch - 'a']++;
        }
        int ans =0;

        for(int i =0; i< limits.length;i++){
            char c = chars.charAt(i);
            if(freq[c - 'a'] <= limits[i]){
                ans += freq[c - 'a'];

            }
            else{
                ans += limits[i];
            }
        }

        return ans;
    }
}