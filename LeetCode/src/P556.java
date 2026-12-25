import java.util.Arrays;

public class P556 {
    public int nextGreaterElement(int n) {
        String S = n + "";
        char[] s = S.toCharArray();
        for(int i = s.length - 1;i >= 0;i--){
            char min = '9' + 1;
            int idx = -1;
            for(int j = i + 1;j < s.length;j++){
                if(s[i] < s[j]){
                    if(min > s[j]){
                        idx = j;
                        min = s[j];
                    }
                }
            }
            if(min <= '9'){
                s[idx] = s[i];
                s[i] = min;
                Arrays.sort(s,i + 1,s.length);
                long ans = Long.parseLong(String.valueOf(s));
                if(ans > Integer.MAX_VALUE){
                    return -1;
                }
                return (int) ans;
            }
        }
        return -1;
    }
}
