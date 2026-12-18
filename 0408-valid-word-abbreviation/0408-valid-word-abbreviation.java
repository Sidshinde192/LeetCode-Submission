class Solution {
    public boolean validWordAbbreviation(String word, String abbr) {
        int left =0;
        int right =0;
        int n = word.length();
        int m = abbr.length();


        while(left < n && right < m){
            if(word.charAt(left) == abbr.charAt(right)){
                left++;
                right++;
                continue;
            }
            else if(Character.isDigit(abbr.charAt(right))){
                if(abbr.charAt(right) == '0'){
                    return false;
                }

                int num =0;

                while(right < m && Character.isDigit(abbr.charAt(right))){
                    num = num * 10 + abbr.charAt(right) - '0';
                    right++;
                }

                left += num;
            }
            else{
                return false;
            }
        }

        return left == n && right == m;
    }
}