public class P26 {
    public int removeDuplicates(int[] nums) {
        int r = 0;
        for(int l = 0;l < nums.length;l++){
            if(nums[l] != nums[r]){
                nums[++r] = nums[l];
            }
        }
        return r + 1;
    }
}
