import java.util.Arrays;

public class P2086 {
    public int minimumBuckets(String hamsters) {
        String s1 = "H" + hamsters + "H";
        char[] s = s1.toCharArray();
        if(s1.contains("HHH")){
            return -1;
        }
        int n = hamsters.length();
        int last = -2;
        int ans = 0;
        for(int i = 1;i <= n;i++){
            if(s[i] == 'H'){
                if(last != i - 1){
                    ans++;
                    if(s[i + 1] == '.'){
                        last = i + 1;
                    }else{
                        last = i - 1;
                    }
                }
            }
        }
        return ans;
    }
}
