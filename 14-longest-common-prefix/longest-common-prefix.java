class Solution {
    public String longestCommonPrefix(String[] strs) {
        Arrays.sort(strs);  //[flight,flow,flower]
        String first= strs[0]; //flight
        String last=  strs[strs.length-1]; //flower
        String ans ="";
        for(int i=0;i<first.length();i++){
            if(first.charAt(i)==last.charAt(i)){
                ans = ans+first.charAt(i);
            }
            else break;
        }
        return ans;
    }
}