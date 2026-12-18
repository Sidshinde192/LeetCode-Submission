class Solution {
    public String resultingString(String s) {
        StringBuilder ans = new StringBuilder();

        for(char ch : s.toCharArray()){
            if(ans.length() > 0){
                int distance = Math.abs(ans.charAt(ans.length() - 1) - ch);

                if(distance == 1 || distance == 25){
                    ans.deleteCharAt(ans.length() - 1);
                    continue;
                }
            }
            ans.append(ch);
        }

        return ans.toString();
    }
}