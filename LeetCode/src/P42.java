public class P42 {
    public int trap(int[] height) {
        int n = height.length;
        int[] suf = new int[n + 1];
        for(int i = n - 1;i >= 0;i--){
            suf[i] = Math.max(suf[i + 1],height[i]);
        }
        int pre = 0;
        int ans = 0;
        for(int i = 0;i < n;i++){
            ans += Math.max(0,Math.min(pre,suf[i + 1]) - height[i]);
            pre = Math.max(pre,height[i]);
        }
        return ans;
    }
}
