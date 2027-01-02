package Graph;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

public class TopoSort {
    public List<Integer> topoSort(List<Integer>[] graph) {
        Queue<Integer> q = new ArrayDeque<>();
        int[] cnt = new int[graph.length];
        for(int i = 0;i < graph.length;i++){
            List<Integer> list = graph[i];
            for(int j = 0;j < list.size();j++){
                cnt[list.get(j)]++;
            }
        }
        for(int i = 0;i < cnt.length;i++){
            if(cnt[i] == 0){
                q.add(i);
            }
        }
        List<Integer> ans = new ArrayList<>();
        while(!q.isEmpty()){
            int cur = q.poll();
            ans.add(cur);
            for(int i = 0;i < graph[cur].size();i++){
                cnt[graph[cur].get(i)]--;
                if(cnt[graph[cur].get(i)] == 0){
                    q.add(graph[cur].get(i));
                }
            }
        }
        return ans;
    }
}
