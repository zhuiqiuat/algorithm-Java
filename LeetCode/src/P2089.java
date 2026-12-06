import java.util.ArrayList;
import java.util.List;

public class P2089 {
    public List<Integer> targetIndices(int[] nums, int target) {
        int cnt1 = 0;
        int cnt2 = 0;
        for(int x : nums){
            if(x < target){
                cnt1++;
            }else if(x == target){
                cnt2++;
            }
        }
        List<Integer> ans = new ArrayList<>();
        for(int i = cnt1;i < cnt1 + cnt2;i++){
            ans.add(i);
        }
        return ans;
    }
}
