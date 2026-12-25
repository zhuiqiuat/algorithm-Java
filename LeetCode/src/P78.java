import java.util.ArrayList;
import java.util.List;

public class P78 {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        for(int i = 0;i < (1 << nums.length);i++){
            List<Integer> now = new ArrayList<>();
            for(int j = 0;j < nums.length;j++){
                if(((i >> j) & 1) == 1){
                    now.add(nums[j]);
                }
            }
            ans.add(now);
        }
        return ans;
    }
}
