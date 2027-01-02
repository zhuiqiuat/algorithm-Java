import java.util.Arrays;
import java.util.TreeSet;

public class P945 {
    public int minIncrementForUnique(int[] nums) {
        Arrays.sort(nums);
        int l = nums[0];
        int ans = 0;
        for(int i = 0;i < nums.length;i++){
            if(nums[i] <= l){
                ans += l - nums[i];
                l++;
            }else{
                l = nums[i] + 1;
            }
        }
        return ans;
    }
}
