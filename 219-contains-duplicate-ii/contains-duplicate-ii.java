class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        Map<Integer,Integer> map = new HashMap<Integer,Integer>();//map=[1:0,2:1,3:2]
        for(int i=0;i<nums.length;i++){//i=3
            if(map.containsKey(nums[i])){//true
                if(i-map.get(nums[i])<=k){//i=3
                    return true;
                }//map.get(1)//num[3]=1
                //3-0=3<=3,
            }
            map.put(nums[i],i);
        }
        return false;
    }
}