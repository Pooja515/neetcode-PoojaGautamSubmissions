class Solution {
      private List<List<Integer>> adj;
        
    public int countComponents(int n, int[][] edges) {
       adj  = new ArrayList<>();

        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }

        for(int[] edge : edges){
             adj.get(edge[0]).add(edge[1]);
             adj.get(edge[1]).add(edge[0]);
        }

        boolean[] visited = new boolean[n];
        int connected =0;
        
        for(int i=0;i<n;i++){
             if(!visited[i]){
                dfs(i,visited);
                connected++;
             }
        }
        return connected;
    }

    void dfs(int node , boolean[] visited){
        visited[node] = true;
        for(int neigh : adj.get(node)){
            if(!visited[neigh]){
                dfs(neigh,visited);
            }
        }
    }
}
