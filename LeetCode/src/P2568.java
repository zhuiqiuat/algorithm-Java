import java.util.HashSet;
import java.util.Set;

public class P2568 {
    public int minImpossibleOR(int[] nums) {
        Set<Integer> st = new HashSet<>();
        for(int x : nums){
            st.add(x);
        }
        int ans = 1;
        while(st.contains(ans)){
            ans <<= 1;
        }
        return ans;
    }
}
