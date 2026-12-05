public class P3411 {
    int gcd(int a,int b){
        int c = a % b;
        while(b > 0){
            c = a % b;
            a = b;
            b = c;
        }
        return a;
    }

    public int maxLength(int[] nums) {
        int n = nums.length;
        int ans = 0;
        for(int i = 0;i < n;i++){
            int prod = 1;
            int gd = 0;
            int lcm = 1;
            for(int j = i;j < n;j++){
                prod *= nums[j];
                gd = gcd(gd,nums[j]);
                lcm = (lcm * nums[j]) / gcd(lcm,nums[j]);
                if(prod == gd * lcm){
                    ans = Math.max(ans,j - i + 1);
                }
            }
        }
        return ans;
    }
}
