class Solution {
    public int[] findBuildings(int[] heights) {
        Stack<Integer> st = new Stack<>();


        st.push(0);

        for(int i = 1; i< heights.length;i++){

            while(!st.isEmpty() && heights[i] >= heights[st.peek()]){
                st.pop();
            }

            st.push(i);
        }

        int n = st.size();

        int [] res = new int[n];

        for(int i = n-1; i>=0 ;i--){
            res[i] = st.pop();
        }

        return res;
    }
}