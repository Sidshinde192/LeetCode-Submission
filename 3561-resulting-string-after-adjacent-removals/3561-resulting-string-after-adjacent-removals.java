class Solution {
    public String resultingString(String s) {
        StringBuilder ans = new StringBuilder();

        for(char ch : s.toCharArray()){
            if(ans.length() > 0){
                int dis = Math.abs(ans.charAt(ans.length() - 1) - ch);

                if(dis == 1 || dis == 25){
                    ans.deleteCharAt(ans.length() - 1);
                    continue;
                }
            }
            ans.append(ch);
        }

        return ans.toString();
    }
}