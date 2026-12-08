import java.util.TreeMap;

public class P3471 {
    public int largestInteger(int[] nums, int k) {
        TreeMap<Integer, Integer> cnt = new TreeMap<>();
        for(int x : nums){
            cnt.put(x, cnt.getOrDefault(x, 0) + 1);
        }
        if(k == nums.length){
            return cnt.lastKey();
        }else if(k == 1){
            int ans = -1;
            for(int x : cnt.keySet()){
                if(cnt.get(x) == 1){
                    ans = x;
                }
            }
            return ans;
        }else{
            if(nums[0] > nums[nums.length - 1]){
                if(cnt.get(nums[0]) == 1){
                    return nums[0];
                }else if(cnt.get(nums[nums.length - 1]) == 1){
                    return nums[nums.length - 1];
                }
            }
            if(nums[0] < nums[nums.length - 1]){
                if(cnt.get(nums[nums.length - 1]) == 1){
                    return nums[nums.length - 1];
                }else if(cnt.get(nums[0]) == 1){
                    return nums[0];
                }
            }
            return -1;
        }
    }
}
