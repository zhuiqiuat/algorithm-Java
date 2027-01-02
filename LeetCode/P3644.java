public class P3644 {
    public int sortPermutation(int[] nums) {
        int ans = (1 << 30) - 1;
        for(int i = 0;i < nums.length;i++){
            if(nums[i] != i){
                ans &= nums[i];
            }
        }
        if(ans > nums.length){
            return 0;
        }
        return ans;
    }
}
