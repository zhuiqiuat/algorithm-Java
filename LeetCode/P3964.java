public class P3964 {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] pre = new int[n + 2];
        for(int i = 0;i < n;i++){
            if(lights[i] == 0){
                continue;
            }
            int l = Math.max(1,i - lights[i] + 1);
            int r = Math.min(n,i + lights[i] + 1);
            pre[l]++;
            pre[r + 1]--;
        }
        for(int i = 1;i <= n;i++){
            pre[i] += pre[i - 1];
        }
        int ans = 0;
        int cnt = 0;
        pre[n + 1] = -1;
        for(int i = 1;i <= n + 1;i++){
            if(pre[i] != 0){
                ans += (cnt + 2) / 3;
                cnt = 0;
            }else{
                cnt++;
            }
        }
        return ans;
    }
}
