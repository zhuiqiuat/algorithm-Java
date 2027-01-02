public class P53 {
    public int maxSubArray(int[] nums) {
        int ans = Integer.MIN_VALUE;
        int pre = 0;
        for(int x : nums){
            ans = Math.max(ans,pre + x);
            pre = Math.max(0,pre + x);
        }
        return ans;
    }
}
