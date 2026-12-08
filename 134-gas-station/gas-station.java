class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int total_length=0;
        for(int i=0;i<gas.length;i++){
            total_length=total_length+gas[i]-cost[i];
        }
        if(total_length<0) return -1;
        int answer=0;
        int remaining=0;
        for(int i=0;i<gas.length;i++){
            int currentgas = remaining+gas[i];
            int currentcost= cost[i];
            remaining = currentgas - currentcost;
            if(remaining<0){
                remaining =0;
                answer=i+1;
            }
        }
        return answer;
    }
}