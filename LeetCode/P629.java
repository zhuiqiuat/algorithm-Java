import java.util.Arrays;

public class P629 {

    static final int MOD = 1000000007;

    public int kInversePairs(int n, int k) {
        int[] dp = new int[k + 1];
        dp[0] = 1;
        int[] pre = new int[k + 1];
        Arrays.fill(pre,1);
        for(int i = 1;i <= n;i++){
            for(int j = 1;j <= k;j++){
                dp[j] = (pre[j] - (j >= i ? pre[j - i] : 0) + MOD) % MOD;
            }
            for(int j = 1;j <= k;j++){
                pre[j] = (pre[j - 1] + dp[j]) % MOD;
            }
        }
        return dp[k];
    }
}
