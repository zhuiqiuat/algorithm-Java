import java.util.Arrays;

public class P2262 {
    public long appealSum(String S) {
        char[] s = S.toCharArray();
        int n = S.length();
        long ans = 0;
        int[] last = new int[26];
        Arrays.fill(last,-1);
        for(int i = 0;i < n;i++){
            ans += (long) (n - i) * (i - last[s[i] - 'a']);
            last[s[i] - 'a'] = i;
        }
        return ans;
    }
}
