class Solution {
    public int[] findBuildings(int[] heights) {
        Stack<Integer> st = new Stack<>();

        for(int i = heights.length-1;i>=0;i--){
            if(!st.isEmpty() && heights[i] <= heights[st.peek()]){
                continue;
            }

            st.push(i);
        }

        int [] res = new int[st.size()];
        int i =0;

        while(!st.isEmpty()){
            res[i++] = st.pop();
        }

        return res;
    }
}