class Solution {
    public int jump(int[] nums) {
        int jump=0;
        int currentend=0;//current jump boundary
        int farthestend=0; //maximum jump able to take
        for(int i=0;i<nums.length-1;i++){ //i=me
            farthestend=Math.max(farthestend,i+nums[i]);
            if(i==currentend){
                jump++;
                currentend=farthestend;
            }
        }
        return jump;
    }
}