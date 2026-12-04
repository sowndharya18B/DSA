class Solution {
    public int lengthOfLastWord(String s) {
        String[] arr=s.trim().split("\\s+");
        String a=arr[arr.length-1];//World
        return a.length();//5
    }
}
//"    Hello World     " => s.trim remove space beginning and end 
//split("\\s+")=> arr[0]=> Hello
//                arr[1]=> World  arr=[Hello,World]