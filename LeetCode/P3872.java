public class P3872 {
    public int longestArithmetic(int[] nums) {
        if(nums.length <= 3){
            return nums.length;
        }
        int[] suf = new int[nums.length + 1];
        int[] sufd = new int[nums.length + 1];
        suf[nums.length - 1] = 1;
        suf[nums.length - 2] = 2;
        sufd[nums.length - 2] = nums[nums.length - 1] - nums[nums.length - 2];
        for(int i = nums.length - 3;i >= 0;i--){
            if(nums[i + 1] - nums[i] == sufd[i + 1]){
                suf[i] = suf[i + 1] + 1;
                sufd[i] = sufd[i + 1];
            }else{
                suf[i] = 2;
                sufd[i] = nums[i + 1] - nums[i];
            }
        }
        int ans = Math.max(suf[2] + 1,suf[1] + 1);
        if(nums[2] - nums[0] == sufd[2] * 2){
            ans = Math.max(ans,suf[2] + 2);
        }
        int pre = 2;
        int pred = nums[1] - nums[0];
        for(int i = 2;i + 2 < nums.length;i++){
            if(pred == sufd[i + 1] && nums[i + 1] - nums[i - 1] == pred * 2){
                ans = Math.max(ans,pre + suf[i + 1] + 1);
            }else{
                ans = Math.max(ans,Math.max(pre + 1,suf[i + 1] + 1));
            }
            if(nums[i + 1] - nums[i - 1] == pred * 2){
                ans = Math.max(ans,pre + 2);
            }
            if(nums[i + 1] - nums[i - 1] == sufd[i + 1] * 2){
                ans = Math.max(ans,suf[i + 1] + 2);
            }
            if(nums[i] - nums[i - 1] == pred){
                pre++;
            }else{
                pre = 2;
                pred = nums[i] - nums[i - 1];
            }
        }
        if(nums[nums.length - 1] - nums[nums.length - 3] == pred * 2){
            ans = Math.max(ans,pre + 2);
        }
        ans = Math.max(ans,pre + 1);
        if(nums[nums.length - 2] - nums[nums.length - 3] == pred){
            pre++;
        }else{
            pre = 2;
            pred = nums[nums.length - 2] - nums[nums.length - 3];
        }
        ans = Math.max(ans,pre + 1);
        return ans;
    }
}
