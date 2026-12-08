class Solution {
    public int distributeCandies(int[] candyType) {
        int count=0;
        HashSet<Integer> set = new HashSet<>();
        for(int i=0;i<candyType.length;i++){
            if(!set.contains(candyType[i])){
                set.add(candyType[i]);
            }
        }
        return Math.min(set.size(),candyType.length/2);
        //1,3 => 1
        //2,3 => 3
        //3,3 => 3
    }
}