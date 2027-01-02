import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

public class P3551 {
    public int minSwaps(int[] nums) {
        int[][] a = new int[nums.length][2];
        for(int i = 0;i < nums.length;i++){
            int sum = 0;
            int x = nums[i];
            while(x > 0){
                sum += x % 10;
                x /= 10;
            }
            a[i][0] = sum;
            a[i][1] = nums[i];
        }
        Arrays.sort(a, new Comparator<int[]>() {
            @Override
            public int compare(int[] o1, int[] o2) {
                if(o1[0] != o2[0]){
                    return o1[0] - o2[0];
                }else{
                    return o1[1] - o2[1];
                }
            }
        });
        Map<Integer,Integer> idx = new HashMap<>();
        for(int i = 0;i < nums.length;i++){
            idx.put(nums[i],i);
        }
        int ans = 0;
        for(int i = 0;i < nums.length;i++){
            if(a[i][1] != nums[i]){
                int idx1 = idx.get(a[i][1]);
                int idx2 = i;
                ans++;
                int tmp = nums[idx1];
                nums[idx1] = nums[idx2];
                nums[idx2] = tmp;
                idx.put(nums[idx1],idx1);
                idx.put(nums[idx2],idx2);
            }
        }
        return ans;
    }
}
