class Solution {
    public boolean possibleBipartition(int n, int[][] dislikes) {
        List<List<Integer>> adj = new ArrayList<>();

        for(int i = 0; i<= n;i++){
            adj.add(new ArrayList<>());
        }

        for(int [] dis : dislikes){
            int u = dis[0];
            int v = dis[1];
            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        int [] color = new int[n+1];

        Arrays.fill(color, -1);

        for(int i =1; i<=n;i++){
            if(color[i] == -1){
                if(bfs(adj, i, color) == false){
                    return false;
                }
            }
        }

        return true;
        
    }

    public boolean bfs(List<List<Integer>> adj, int node, int [] color){
        Queue<Integer> q = new LinkedList<>();
        q.add(node);
        color[node] = 1;

        while(!q.isEmpty()){
            int curr = q.poll();

            for(int neigh : adj.get(curr)){
                if(color[neigh] == color[curr]){
                    return false;
                }

                if(color[neigh] == -1){
                    q.add(neigh);
                    color[neigh] = 1 - color[curr];
                }

            
            }
        }

        return true;


        
    }
}