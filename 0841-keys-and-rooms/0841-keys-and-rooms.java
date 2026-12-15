class Solution {
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        int n = rooms.size();
        boolean[] isV = new boolean[n];

        dfs(0, rooms, isV);
        for(int i=0; i<isV.length; i++){
            if(!isV[i]) return false;
        }

        return true;
    }

    public void dfs(int n, List<List<Integer>> adj, boolean[] isV){
        isV[n] = true;
        
        for(int x : adj.get(n)){
            if(!isV[x]){
                dfs(x, adj, isV);
            }
        }
    }
}