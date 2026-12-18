class Solution {
    public int subtractProductAndSum(int n) {
        int sum=0;
        int a=n;
        int mul=1;
        while(a>0){
            int rem=a%10;
            sum+=rem;
            mul*=rem;
            a=a/10;
        }
        return mul-sum;
    }
}