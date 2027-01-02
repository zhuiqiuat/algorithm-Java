import java.util.Arrays;

public class P462 {
    public int minMoves2(int[] nums) {
        int ans = 0;
        Arrays.sort(nums);
        for(int x : nums){
            ans += Math.abs(x - nums[nums.length / 2]);
        }
        return ans;
    }
}
