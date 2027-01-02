import java.util.Arrays;

public class P3530 {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int max = 1 << n;
        int[] dp = new int[max];
        Arrays.fill(dp,Integer.MIN_VALUE);
        dp[0] = 0;
        int[] bit = new int[n];
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            bit[v] |= 1 << u;
        }
        for(int i = 1;i < max;i++){
            int cnt = Integer.bitCount(i);
            for(int j = 0;j < n;j++){
                if((i >> j & 1) == 1){
                    int last = dp[i ^ (1 << j)];
                    if(last < 0){
                        continue;
                    }
                    if((i & bit[j]) == bit[j]){
                        dp[i] = Math.max(dp[i],last + cnt * score[j]);
                    }
                }
            }
        }
        return dp[max - 1];
    }
}
