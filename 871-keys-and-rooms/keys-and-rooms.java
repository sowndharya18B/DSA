class Solution {
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        int n = rooms.size();
        boolean [] visited = new boolean[n];
        dfs(0,visited,rooms);
        for(boolean room:visited){
            if(!room){
                return false;
            }
        }
        return true;
    }
    public void dfs(int room,boolean[] visited,List<List<Integer>> rooms){
        visited[room]=true;
        for(int key:rooms.get(room)){
            if(!visited[key]){
                dfs(key,visited,rooms);
            }
        }
    }
}