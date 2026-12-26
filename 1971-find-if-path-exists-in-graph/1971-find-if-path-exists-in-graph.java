class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i = 0; i < n; i++){
            adj.add(new ArrayList<>());
        }
        for(int[] edge : edges){
            int u = edge[0];
            int v = edge[1];

            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        boolean[] isV = new boolean[adj.size()];
        
        return dfs(adj, source, destination, isV);
    }

    public boolean dfs(ArrayList<ArrayList<Integer>> adj, int curr, int d, boolean[] isV){
        if(curr == d){
            return true;
        }

        isV[curr] = true;

        for(int x : adj.get(curr)){
            if(!isV[x]){
                if(dfs(adj, x, d, isV)) return true;
            }
        }

        return false;
    }
}