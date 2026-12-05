class Solution {
    public int hIndex(int[] citations) {
        Arrays.sort(citations);//[0,1,3,5,6]
        int n=citations.length; //5
        for(int i=0;i<n;i++){//i=2
            int h=n-i; //3
            if(citations[i]>=h){ //3>=3
                return h;
            }
        }
        return 0;
    }
}
