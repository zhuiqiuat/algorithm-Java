public class P878 {
    public int nthMagicalNumber(int n, int a, int b) {
        long ans = -1;
        long l = 1;
        long r = 10000000000000000L;
        while(l <= r){
            long m = (l + r) / 2;
            long cnt = m / a + m / b - m / lcm(a,b);
            if(cnt >= n){
                ans = m;
                r = m - 1;
            }else{
                l = m + 1;
            }
        }
        return (int) (ans % 1000000007L);
    }

    long lcm(long a,long b){
        return a * b / gcd(a,b);
    }

    long gcd(long a,long b){
        if(a < b){
            return gcd(b,a);
        }
        if(b == 0){
            return a;
        }
        return gcd(b,a % b);
    }
}
