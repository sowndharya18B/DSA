class Solution {
    public int candy(int[] ratings) {
        if(ratings == null || ratings.length == 0){
            return 0;
        }
        int[] candies = new int [ratings.length];
         Arrays.fill(candies,1);
         //from letf to right
        for( int i=1;i<ratings.length;i++){
           if(ratings[i]>ratings[i-1]){  //ratings[1]=0  //ratings[0]=1
                candies[i]=candies[i-1]+1;
           }
        }
        //from right to left
        for(int i=ratings.length-2;i>=0;i--){//i=1
            if(ratings[i]>ratings[i+1]){
                candies[i]=Math.max(candies[i],candies[i+1]+1);
            }
        }
        int totalcandies=0;
        for(int i=0;i<candies.length;i++){
            totalcandies+=candies[i];
        }
        return totalcandies;
    }
}