import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class P3041 {
    public int maxSelectedElements(int[] nums) {
        Arrays.sort(nums);
        Map<Integer,Integer> dp = new HashMap<>();
        for(int x : nums){
            dp.put(x + 1,dp.getOrDefault(x,0) + 1);
            dp.put(x,dp.getOrDefault(x - 1,0) + 1);
        }
        return Collections.max(dp.values());
    }
}
