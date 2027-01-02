public class P1201 {
    public int nthUglyNumber(int n, int a, int b, int c) {
        int l = 1;
        int r = (int) 2e9;
        int ans = -1;
        while (l <= r){
            int m = l + (r - l) / 2;
            long cnt1 = m / a;
            long cnt2 = m / b;
            long cnt3 = m / c;
            long cnt4 = m / lcm(a,b);
            long cnt5 = m / lcm(a,c);
            long cnt6 = m / lcm(b,c);
            long cnt7 = m / lcm(lcm(a,b),c);
            long tot = cnt1 + cnt2 + cnt3 - cnt4 - cnt5 - cnt6 + cnt7;
            if(tot >= n){
                ans = m;
                r = m - 1;
            }else{
                l = m + 1;
            }
        }
        return ans;
    }

    private long lcm(long a, long b){
        return a * b / gcd(a, b);
    }

    private long gcd(long a, long b){
        return b == 0 ? a : gcd(b, a % b);
    }
}
