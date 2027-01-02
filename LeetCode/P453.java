public class P453 {
    public int minMoves(int[] nums) {
        int min = Integer.MAX_VALUE;
        int sum = 0;
        for(int x : nums){
            sum += x;
            min = Math.min(min,x);
        }
        return sum - min * nums.length;
    }
}
