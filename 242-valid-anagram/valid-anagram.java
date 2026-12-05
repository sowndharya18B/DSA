class Solution {
    public boolean isAnagram(String s, String t) {
       char[] sArray = s.toCharArray();
       Arrays.sort(sArray);
       char[] tArray = t.toCharArray();
       Arrays.sort(tArray);
       if(s.length()!=t.length()){
        return false;
       }
       int i=0;
       while(i<s.length()){
        if(sArray[i]==tArray[i]){
            i++;
        }
        else return false;
       }
       return true;
    }
}