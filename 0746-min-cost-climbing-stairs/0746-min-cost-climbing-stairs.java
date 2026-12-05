class Solution {
    public int minCostClimbingStairs(int[] arr) {
   int[] dp=new int[arr.length];
		Arrays.fill(dp, -1);
		int zero=Min_Cost(arr,0,dp);
		int one=Min_Cost(arr,1,dp);
		return Math.min(zero, one);
	}
	public static int Min_Cost(int[] arr,int i,int[] dp) {
		if(i>=arr.length) {
			return 0;
		}
		if(dp[i]!=-1) {
			return dp[i];
		}
		int f=Min_Cost(arr,i+1,dp);
		int s=Min_Cost(arr,i+2,dp);
		return dp[i]= arr[i]+Math.min(f, s);
	}
}
