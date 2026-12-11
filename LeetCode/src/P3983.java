import java.util.Arrays;

public class P3983 {
    public boolean canMakeSubsequence(String s, String t) {
        if(s.length() == 1){
            return true;
        }
        if(s.length() > t.length()){
            return false;
        }
        int l = 0;
        int n = s.length();
        int m = t.length();
        int[] pre = new int[n];
        int[] suf = new int[n];
        Arrays.fill(pre,m);
        Arrays.fill(suf,-1);
        for(int i = 0;i < n && l < m;i++){
            while(l < m && t.charAt(l) != s.charAt(i)){
                l++;
            }
            pre[i] = l;
            l++;
        }
        int r = m - 1;
        for(int i = n - 1;i >= 0 && r >= 0;i--){
            while(r >= 0 && t.charAt(r) != s.charAt(i)){
                r--;
            }
            suf[i] = r;
            r--;
        }
        if(pre[n - 1] < m || suf[1] > 0 || pre[n - 2] < m - 1){
            return true;
        }
        for(int i = 1;i + 1 < n;i++){
            if(suf[i + 1] > pre[i - 1] + 1){
                return true;
            }
        }
        return false;
    }
}
