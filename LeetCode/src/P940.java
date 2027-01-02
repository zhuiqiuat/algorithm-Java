public class P940 {
    final long MOD = 1000000007;

    public int distinctSubseqII(String S) {
        char[] s = S.toCharArray();
        long ans = 1;
        long[] cnt = new long[26];
        for(char c : s){
            long now = ans - cnt[c - 'a'];
            ans += now;
            ans %= MOD;
            cnt[c - 'a'] += now;
            cnt[c - 'a'] %= MOD;
        }
        return (int) ((ans - 1 + MOD) % MOD);
    }
}
