class Solution {
    public int rob(int[] arr) {
		int [] dp=new int[arr.length];
		
		Arrays.fill(dp, -1);
		//return Robber(arr, 0, dp);
        return Robber(arr);
	}
    public static int Robber(int[] arr) {
		if(arr.length==1) {
			return arr[0];
		}
		int[] dp=new int[arr.length];
		dp[0]=arr[0];
		dp[1]=Math.max(arr[0],arr[1]);
		for (int i = 2; i < dp.length; i++) {
			int rob=arr[i]+dp[i-2];
			int dont_rob=dp[i-1];
			dp[i]=Math.max(rob, dont_rob);
		}
		return dp[dp.length-1];
	}
	public static int Robber(int[] arr,int i,int[] dp) {
		if(i>=arr.length) {
			return 0;
		}
		if(dp[i]!=-1) {
			return dp[i];
		}
		
		int rob=arr[i]+Robber(arr,i+2,dp);
		int dont_rob=Robber(arr,i+1,dp);
		return dp[i] =Math.max(rob, dont_rob);
	}
}
