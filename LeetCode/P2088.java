import java.util.Arrays;

public class P2088 {
    public int countPyramids(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int[][] dp = new int[n][m];
        int ans = 0;
        for(int i = 0;i < n;i++){
            Arrays.fill(dp[i],Integer.MAX_VALUE);
            int pre = 0;
            for(int j = 0;j < m;j++){
                if(grid[i][j] == 0){
                    pre = 0;
                }else{
                    pre++;
                    int a = j - pre + (((pre & 1) == 1) ? 1 : 2);
                    if(i > 0 && j > 0){
                        dp[i][j] = Math.max(a,dp[i - 1][j - 1] - 1);
                        dp[i][j] = Math.min(j,dp[i][j]);
                    }else{
                        dp[i][j] = j;
                    }
                }
                int tot = j - dp[i][j] + 1;
                tot /= 2;
                ans += Math.max(0,tot);
            }
        }
        for(int i = n - 1;i >= 0;i--){
            Arrays.fill(dp[i],Integer.MAX_VALUE);
            int pre = 0;
            for(int j = 0;j < m;j++){
                if(grid[i][j] == 0){
                    pre = 0;
                }else{
                    pre++;
                    int a = j - pre + (((pre & 1) == 1) ? 1 : 2);
                    if(i + 1 < n && j > 0){
                        dp[i][j] = Math.max(a,dp[i + 1][j - 1] - 1);
                        dp[i][j] = Math.min(j,dp[i][j]);
                    }else{
                        dp[i][j] = j;
                    }
                }
                int tot = j - dp[i][j] + 1;
                tot /= 2;
                ans += Math.max(0,tot);
            }
        }
        return ans;
    }
}
