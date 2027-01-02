public class P3738 {
    public int longestSubarray(int[] nums) {
        if(nums.length == 1){
            return 1;
        }
        int pre = 1;
        int[] suf = new int[nums.length];
        suf[nums.length - 1] = 1;
        for(int i = nums.length - 2;i >= 0;i--){
            if(nums[i] > nums[i + 1]){
                suf[i] = 1;
            }else{
                suf[i] = suf[i + 1] + 1;
            }
        }
        int ans = suf[1] + 1;
        for(int i = 1;i + 1 < nums.length;i++){
            if(nums[i - 1] <= nums[i + 1]){
                ans = Math.max(ans,pre + suf[i + 1] + 1);
            }else{
                ans = Math.max(ans,Math.max(pre,suf[i + 1]) + 1);
            }
            if(nums[i] < nums[i - 1]){
                pre = 1;
            }else{
                pre++;
            }
        }
        ans = Math.max(ans,pre + 1);
        return ans;
    }
}
