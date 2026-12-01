import java.util.PriorityQueue;
import java.util.TreeMap;

public class P1675 {
    public int minimumDeviation(int[] nums) {
        for(int i = 0;i < nums.length;i++){
            if((nums[i] & 1) != 0){
                nums[i] <<= 1;
            }
        }
        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> b - a);
        int ans = Integer.MAX_VALUE;
        int min = Integer.MAX_VALUE;
        for(int i = 0;i < nums.length;i++){
            pq.add(nums[i]);
            min = Math.min(min, nums[i]);
        }
        while(pq.peek() % 2 == 0){
            int x = pq.poll();
            pq.add(x / 2);
            min = Math.min(min, x / 2);
            ans = Math.min(ans, pq.peek() - min);
        }
        return ans;
    }
}
