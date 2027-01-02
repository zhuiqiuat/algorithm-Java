import java.util.Arrays;
import java.util.Comparator;
import java.util.PriorityQueue;

public class P502 {
    public int findMaximizedCapital(int k, int w, int[] profits, int[] capital) {
        int[][] projects = new int[profits.length][2];
        for(int i = 0;i < profits.length;i++){
            projects[i][0] = profits[i];
            projects[i][1] = capital[i];
        }
        Arrays.sort(projects, Comparator.comparingInt(a -> a[1]));
        int r = 0;
        PriorityQueue<Integer> pq = new PriorityQueue<>(new Comparator<Integer>() {
            @Override
            public int compare(Integer o1, Integer o2) {
                return o2 - o1;
            }
        });
        for(int i = 0;i < k;i++){
            while(r < profits.length && projects[r][1] <= w){
                pq.add(projects[r][0]);
                r++;
            }
            if(!pq.isEmpty()){
                w += pq.poll();
            }
        }
        return w;
    }
}
