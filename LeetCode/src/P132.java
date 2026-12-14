import java.util.Arrays;

public class P132 {
    public int minCut(String S) {
        int n = S.length();
        S = " " + S;
        char[] s = S.toCharArray();
        boolean[][] ok = new boolean[n + 1][n + 1];
        for(int i = 1;i <= n;i++){
            ok[i][i] = true;
            if(i + 1 <= n && s[i] == s[i + 1]){
                ok[i][i + 1] = true;
            }
        }
        for(int i = 3;i <= n;i++){
            for(int j = 1;j + i - 1 <= n;j++){
                if(s[j] == s[j + i - 1]){
                    ok[j][j + i - 1] |= ok[j + 1][j + i - 2];
                }
            }
        }
        int[] dp = new int[n + 1];
        Arrays.fill(dp,Integer.MAX_VALUE);
        dp[0] = 0;
        for(int i = 1;i <= n;i++){
            for(int j = i;j >= 1;j--){
                if(ok[j][i]){
                    dp[i] = Math.min(dp[i],dp[j - 1] + 1);
                }
            }
        }
        return dp[n] - 1;
    }
}
