import java.util.HashMap;
import java.util.Map;

public class P2295 {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer,Integer> mp = new HashMap<>();
        for(int i = 0;i < nums.length;i++){
            mp.put(nums[i],i);
        }
        for(int i = 0;i < operations.length;i++){
            int x = operations[i][0];
            int y = operations[i][1];
            int idx = mp.get(x);
            mp.remove(x);
            nums[idx] = y;
            mp.put(y,idx);
        }
        return nums;
    }
}
