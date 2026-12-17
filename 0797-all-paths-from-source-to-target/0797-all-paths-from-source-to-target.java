class Solution {
    public List<List<Integer>> allPathsSourceTarget(int[][] graph) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> list = new ArrayList<>();
        boolean[] isV = new boolean[graph.length];
        dfs(0, ans, list, graph.length-1, isV, graph);
        return ans;
    }

    public void dfs(int src, List<List<Integer>> ans, List<Integer> list, int des, boolean[] isV, int[][] graph){
        
        if(src == des){
            list.add(des);
            ans.add(new ArrayList<>(list));
            list.remove(list.size()-1);
            return;
        }

        isV[src]= true;
        list.add(src);

        for(int x : graph[src]){
            if(!isV[x]){
                dfs(x, ans, list, des, isV, graph);
            }
        }

        list.remove(list.size()-1);
        isV[src] = false;

    }
}