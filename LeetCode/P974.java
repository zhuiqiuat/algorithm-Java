public class P974 {
    public int subarraysDivByK(int[] nums, int k) {
        int[] cnt = new int[k];
        cnt[0]++;
        int pre = 0;
        int ans = 0;
        for(int x : nums){
            pre += (x % k + k);
            pre %= k;
            ans += cnt[pre];
            cnt[pre]++;
        }
        return ans;
    }
}
