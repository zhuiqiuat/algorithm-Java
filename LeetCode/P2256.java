public class P2256 {
    public int minimumAverageDifference(int[] nums) {
        long pre = 0;
        long[] suf = new long[nums.length + 1];
        for(int i = nums.length - 1;i >= 0;i--){
            suf[i] = suf[i + 1] + nums[i];
        }
        long min = Long.MAX_VALUE;
        int ans = -1;
        for(int i = 0;i < nums.length;i++){
            pre += nums[i];
            long avg1 = pre / (i + 1);
            long avg2 = suf[i + 1] / Math.max(1,nums.length - i - 1);
            if(Math.abs(avg1 - avg2) < min){
                min = Math.abs(avg1 - avg2);
                ans = i;
            }
        }
        return ans;
    }
}
