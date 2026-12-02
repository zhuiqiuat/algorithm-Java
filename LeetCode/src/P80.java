public class P80 {
    public int removeDuplicates(int[] nums) {
        int r = 0;
        boolean first = true;
        for(int l = 1;l < nums.length;l++){
            if(nums[l] != nums[r]){
                nums[++r] = nums[l];
                first = true;
            }else{
                if(first){
                    first = false;
                    nums[++r] = nums[l];
                }
            }
        }
        return r + 1;
    }
}
