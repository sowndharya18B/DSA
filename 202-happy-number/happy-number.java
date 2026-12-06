class Solution {
    public boolean isHappy(int n) {
        HashSet<Integer> set=new HashSet<>();
        while(n!=0 && !set.contains(n)){
            set.add(n);
            int sum=0;
                while(n!=0){
                    int a=n%10; //1
                    int b=a*a;  //1
                    n=n/10;     //n=0
                    sum=sum+b;  //sum=82
                }
            n=sum;  //n=82
        }
        return n==1;
    }
}