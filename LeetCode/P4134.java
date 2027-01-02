public class P4134 {
    public int[] simulateArray(int[] nums, int k) {
        for(int i = 0;i < k;i++){
            int[] update = new int[nums.length];
            for(int j = 0;j < nums.length;j++){
                if(j > 0){
                    if(nums[j] > nums[j - 1]){
                        update[j]++;
                    }
                }
                if(j + 1 < nums.length){
                    if(nums[j] <= nums[j + 1]){
                        update[j]--;
                    }
                }
            }
            for(int j = 0;j < nums.length;j++){
                nums[j] += update[j];
            }
        }
        return nums;
    }
}
