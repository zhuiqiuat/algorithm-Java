public class P367 {
    public boolean isPerfectSquare(int num) {
        long l = 1;
        long r = 100000;
        long ans = -1;
        while(l <= r){
            long m = (l + r) / 2;
            if(m * m <= num){
                ans = m;
                l = m + 1;
            }else{
                r = m - 1;
            }
        }
        return ans * ans == num;
    }
}
