class Solution {
    private int count =0;
    public int countArrangement(int n) {
        if(n <= 0){
            return count;
        }

        boolean [] visited = new boolean[n+1];

        helper(visited, 1, n);

        return count;
        

    }

    public void helper(boolean[] visited, int index, int n){
        if(index > n){
            count++;
            return;
        }

        for(int i =1; i<=n;i++){
            if(!visited[i] && (index % i == 0 || i % index == 0)){
                visited[i] = true;
                helper(visited, index+1, n);
                visited[i] = false;
            }
        }
    }
}