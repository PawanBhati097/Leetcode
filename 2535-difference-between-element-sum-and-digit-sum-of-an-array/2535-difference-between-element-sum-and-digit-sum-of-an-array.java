class Solution {
    public int differenceOfSum(int[] nums) {
        int sum1=0;
        int sum2=0;
        for(int i=0;i<nums.length;i++){
            sum1+=nums[i];
            sum2+=sum(nums[i]);
        }
        return sum1-sum2;

    }
    public static int sum(int num){
        int a=0;
        while(num>0){
            int rem=num%10;
            a+=rem;
            num/=10;
        }
        return a;
    }
}