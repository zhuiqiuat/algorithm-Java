import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class P2449 {
    public long makeSimilar(int[] nums, int[] target) {
        long ans = 0;
        Arrays.sort(nums);
        Arrays.sort(target);
        List<Integer> j1 = new ArrayList<>();
        List<Integer> o1 = new ArrayList<>();
        List<Integer> j2 = new ArrayList<>();
        List<Integer> o2 = new ArrayList<>();
        for(int x : nums){
            if((x & 1) == 1){
                j1.add(x);
            }else{
                o1.add(x);
            }
        }
        for(int x : target){
            if((x & 1) == 1){
                j2.add(x);
            }else{
                o2.add(x);
            }
        }
        for(int i = 0;i < j1.size();i++){
            ans += Math.abs(j2.get(i) - j1.get(i));
        }
        for(int i = 0;i < o1.size();i++){
            ans += Math.abs(o2.get(i) - o1.get(i));
        }
        return ans / 4;
    }
}
