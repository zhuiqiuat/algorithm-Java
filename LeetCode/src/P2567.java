import java.util.Arrays;

public class P2567 {
    public int minimizeSum(int[] nums) {
        int n = nums.length;
        Arrays.sort(nums);
        return Math.min(Math.min(nums[n - 2] - nums[1],nums[n - 3] - nums[0]),nums[n - 1] - nums[2]);
    }
}
