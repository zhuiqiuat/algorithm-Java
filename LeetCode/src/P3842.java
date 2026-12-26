import java.util.ArrayList;
import java.util.List;

public class P3842 {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] cnt = new int[101];
        bulbs.forEach(x -> cnt[x]++);
        List<Integer> ans = new ArrayList<>();
        for(int i = 1;i <= 100;i++){
            if((cnt[i] & 1) == 1){
                ans.add(i);
            }
        }
        return ans;
    }
}
