class Solution {
    public int lengthOfLIS(int[] nums) {
        return LIS2(nums);
    }
    public static int LIS(int[] arr) {
		int[] dp=new int[arr.length];
		Arrays.fill(dp, 1);
		for (int i = 1; i < dp.length; i++) {
			for (int j = i-1; j>=0; j--) {
				if(arr[i]>arr[j]) {
					int x=dp[j];
					dp[i]=Math.max(dp[i], x+1);
					
				}
			}
		}
		return Arrays.stream(dp).max().getAsInt();
	}
    public static int LIS2(int[] arr) {
		int[] dp=new int[arr.length];
		dp[0]=arr[0];
		int len=1;
		for (int i = 1; i < arr.length; i++) {
			if(arr[i]>dp[len-1]) {
				dp[len]=arr[i];
				len++;
			}else {
				int idx=BinarySearch(dp,0,len-1,arr[i]);
				dp[idx]=arr[i];
			}
		}
		return len;
	}
	public static int BinarySearch(int[] dp,int si,int ei,int item) {
		int idx=-1;
		while(si<=ei) {
			int mid=si+(ei-si)/2;
			if(dp[mid]>=item) {
				idx=mid;
				ei=mid-1;
			}else {
				si=mid+1;
			}
		}
		return idx;
	}
}
