public class P278 {

    boolean isBadVersion(int version){
        return true;
    }

    public int firstBadVersion(int n) {
        long l = 1;
        long r = n;
        int ans = n;
        while(l <= r){
            long m = l + (r - l >> 1);
            if(isBadVersion((int) m)){
                r = m - 1;
                ans = (int) m;
            }else{
                l = m + 1;
            }
        }
        return ans;
    }
}
