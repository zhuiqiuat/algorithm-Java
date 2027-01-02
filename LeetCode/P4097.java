public class P4097 {
    public int minMergedInteger(int[] nums) {
        int min = Integer.MAX_VALUE;
        for(int i = 0;i < nums.length;i += 2){
            String s1 = nums[i] + "";
            String s2 = nums[i + 1] + "";
            min = Math.min(min,Integer.parseInt(s1 + s2));
        }
        return min;
    }
}
