class Solution {
    public List<Integer> eventualSafeNodes(int[][] graph) {
        int n=graph.length;
        int [] state=new int[n];
        List<Integer> result = new ArrayList<>();
        for(int i=0;i<n;i++){
            if(dfs(state,graph,i)){
                result.add(i);
            }
        }
        return result;
    }
    boolean dfs(int[] state,int [][] graph,int node){
        if(state[node]==1) return false;
        if(state[node]==2) return true;
        state[node]=1;
        for(int neighbour:graph[node]){
            if(!dfs(state,graph,neighbour)){
                return false;
            }
        }
        state[node]=2;
        return true;
    }
}