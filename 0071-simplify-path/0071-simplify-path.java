class Solution {
    public String simplifyPath(String path) {
        Stack<String> st = new Stack<>();

        String[] part = path.split("/");

        for(String parts : part){
            if(parts.equals(".") || parts.equals("")){
                continue;

            }
            else if(parts.equals("..")){
                if(!st.isEmpty()){
                    st.pop();
                }

            }
            else{
                st.push(parts);
            }
        }

        StringBuilder ans = new StringBuilder();

        for(String s : st){
            ans.append("/").append(s);
        }

        return ans.length()==0 ? "/" : ans.toString();
    }
}