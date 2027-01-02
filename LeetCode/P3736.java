public class P3736 {
    public int minMoves(int[] nums) {
        int sum = 0;
        int max = 0;
        for(int x : nums){
            sum += x;
            max = Math.max(max,x);
        }
        return max * nums.length - sum;
    }
}
