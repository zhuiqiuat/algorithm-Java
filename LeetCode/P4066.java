import java.util.HashMap;
import java.util.Map;

public class P4066 {
    public int maxEqualAdjacentPairs(int[] nums) {
        Map<Integer, Map<Integer,Integer>> mp = new HashMap<>();
        int now = 0;
        for(int i = 0;i < nums.length;i++){
            mp.putIfAbsent(nums[i],new HashMap<>());
            if(i > 0){
                if(nums[i - 1] == nums[i]){
                    now++;
                }else{
                    mp.get(nums[i]).put(nums[i - 1],mp.get(nums[i]).getOrDefault(nums[i - 1],0) + 1);
                }
            }
            if(i + 1 < nums.length){
                if(nums[i] != nums[i + 1]){
                    mp.get(nums[i]).put(nums[i + 1],mp.get(nums[i]).getOrDefault(nums[i + 1],0) + 1);
                }
            }
        }
        int ans = now;
        for(int i : mp.keySet()){
            for(int j : mp.get(i).keySet()){
                if(i == j){
                    continue;
                }
                ans = Math.max(ans,now + mp.get(i).get(j));
            }
        }
        return ans;
    }
}
