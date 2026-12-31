class Solution {
    public int minAddToMakeValid(String s) {
        int bracket = 0;
        int imbalance =0;

        for(int i =0; i< s.length();i++){
            char ch = s.charAt(i);

            if(ch == '('){
                bracket++;
            }
            else if(bracket > 0){
                bracket--;
            }
            else{
                imbalance++;
            }
        }

        return bracket + imbalance;
    }
}