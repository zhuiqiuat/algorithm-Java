import java.util.HashMap;
import java.util.Map;

public class P560 {
    public int subarraySum(int[] nums, int k) {
        Map<Integer,Integer> cnt = new HashMap<>();
        int ans = 0;
        int pre = 0;
        cnt.put(0,1);
        for(int i = 0;i < nums.length;i++){
            pre += nums[i];
            ans += cnt.getOrDefault(pre - k,0);
            cnt.put(pre,cnt.getOrDefault(pre,0) + 1);
        }
        return ans;
    }
}
