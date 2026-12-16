class Solution {
    public String minWindow(String s, String t) {
        int left=0,count=t.length();
        int start=0;
        int min=Integer.MAX_VALUE;
        int[] arr=new int[128];
        for(char ch:t.toCharArray()){
            arr[ch]++;
        }
        for(int right=0;right<s.length();right++){
            char ch=s.charAt(right);
            if(arr[ch]>0) count--;
            arr[ch]--;
            while(count==0){
                if(right-left+1<min){
                    min=right-left+1; 
                    start=left;
                }
            char c=s.charAt(left);
            arr[c]++;
            if(arr[c]>0) count++;
            left++;
            }
        }
        if(min==Integer.MAX_VALUE) return "";
        return s.substring(start,start+min);
    }
}