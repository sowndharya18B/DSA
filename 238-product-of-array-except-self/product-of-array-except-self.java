class Solution {
    public int[] productExceptSelf(int[] nums) {
       int[] result=new int[nums.length];
       int temp=1;//24
       for(int i=0;i<nums.length;i++){//i=4 4<4 condition fals 
        result[i]=temp;
        temp=temp*nums[i];//6*4=24 //result=[1,1,2,6]
       }
        temp =1;//24
        for(int i=nums.length-1;i>=0;i--){ //i=0
            result[i]=result[i]*temp;  //1*24=24
            temp=temp*nums[i]; //24*1 =24
            //result=[24,12,8,6]
        }
        return result;
    }
}