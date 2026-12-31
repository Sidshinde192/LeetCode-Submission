class Solution {
    public int findCenter(int[][] edges) {
        int n = edges.length;
       Map<Integer, Integer> map = new HashMap<>();

       for(int [] edge : edges){
           int u = edge[0];
           int v = edge[1];

           map.put(u, map.getOrDefault(u, 0) + 1);
           map.put(v, map.getOrDefault(v, 0) + 1);
       }

       for(int [] edge : edges){
         int u = edge[0];
         int v = edge[1];

         if(map.get(u) == n){
            return u;
         }

         if(map.get(v) == n){
            return v;
         }
       }

       return -1;
    }
}