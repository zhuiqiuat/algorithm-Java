import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class P2097 {

    Map<Integer, List<Integer>> graph = new HashMap<>();
    Map<Integer, Integer> indeg = new HashMap<>();
    Map<Integer, Integer> outdeg = new HashMap<>();

    int[] st = new int[100010];
    int r = 0;

    void dfs(int now){
        while(!graph.getOrDefault(now,new ArrayList<>()).isEmpty()){
            int to = graph.get(now).getLast();
            graph.get(now).removeLast();
            dfs(to);
        }
        st[r++] = now;
    }

    public int[][] validArrangement(int[][] pairs) {
        for(int i = 0;i < pairs.length;i++){
            if(!graph.containsKey(pairs[i][0])){
                graph.put(pairs[i][0], new ArrayList<>());
            }
            outdeg.put(pairs[i][0], outdeg.getOrDefault(pairs[i][0], 0) + 1);
            indeg.put(pairs[i][1], indeg.getOrDefault(pairs[i][1], 0) + 1);
            graph.get(pairs[i][0]).add(pairs[i][1]);
        }
        int start = graph.keySet().iterator().next();
        for(int i : graph.keySet()){
            if(outdeg.getOrDefault(i,0) - indeg.getOrDefault(i,0) == 1){
                start = i;
                break;
            }
        }
        dfs(start);
        int[][] ans = new int[r - 1][2];
        int l = 0;
        while(r > 1){
            ans[l][0] = st[--r];
            ans[l++][1] = st[r - 1];
        }
        return ans;
    }
}
