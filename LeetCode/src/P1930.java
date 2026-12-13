public class P1930 {
    public int countPalindromicSubsequence(String s) {
        int n = s.length();
        s = " " + s + " ";
        char[] s1 = s.toCharArray();
        int[] suf = new int[n + 2];
        for(int i = n;i >= 1;i--){
            suf[i] = suf[i + 1];
            suf[i] |= 1 << (s1[i] - 'a');
        }
        int[] cnt = new int[26];
        int pre = 0;
        for(int i = 1;i <= n;i++){
            cnt[s1[i] - 'a'] |= (pre & suf[i + 1]);
            pre |= 1 << (s1[i] - 'a');
        }
        int ans = 0;
        for(int x : cnt){
            ans += Integer.bitCount(x);
        }
        return ans;
    }
}
