import java.util.Arrays;

public class P3545 {
    public int minDeletion(String S, int k) {
        int[] cnt = new int[26];
        char[] s = S.toCharArray();
        for(char c : s){
            cnt[c - 'a']++;
        }
        Arrays.sort(cnt);
        int ans = 0;
        for(int i = 0;i < 26 - k;i++){
            ans += cnt[i];
        }
        return ans;
    }
}
