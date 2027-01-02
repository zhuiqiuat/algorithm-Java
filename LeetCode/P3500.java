import java.util.Arrays;

public class P3500 {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] pre = new long[n + 1];
        long[] suf = new long[n + 2];
        for(int i = 1;i <= n;i++){
            pre[i] = pre[i - 1] + nums[i - 1];
        }
        for(int i = n;i >= 1;i--){
            suf[i] = suf[i + 1] + cost[i - 1];
        }
        long[] dp = new long[n + 1];
        Arrays.fill(dp,Long.MAX_VALUE);
        dp[0] = 0;
        for(int i = 0;i < n;i++){
            for(int j = i;j >= 0;j--){
                dp[i + 1] = Math.min(dp[i + 1],dp[j] + pre[i + 1] * (suf[j + 1] - suf[i + 2]) + suf[j + 1] * k);
            }
        }
        return dp[n];
    }
}
