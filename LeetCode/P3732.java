import java.util.Arrays;

public class P3732 {
    public long maxProduct(int[] nums) {
        for(int i = 0;i < nums.length;i++){
            if(nums[i] < 0){
                nums[i] *= -1;
            }
        }
        Arrays.sort(nums);
        long ans = 100000;
        ans *= nums[nums.length - 1];
        ans *= nums[nums.length - 2];
        return ans;
    }
}
