public class P668 {
    public int findKthNumber(int m, int n, int k) {
        int l = 1;
        int r = 900000000;
        int ans = -1;
        while(l <= r){
            int md = (l + r) / 2;
            int cnt = 0;
            for(int i = 1;i <= m;i++){
                cnt += Math.min(n,md / i);
            }
            if(cnt >= k){
                ans = md;
                r = md - 1;
            }else{
                l = md + 1;
            }
        }
        return ans;
    }
}
