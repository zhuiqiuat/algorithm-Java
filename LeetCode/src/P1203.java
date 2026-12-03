import java.util.*;

public class P1203 {

    int[] itemcnt = new int[30001];

    public List<Integer> topoSort(List<Integer>[] graph,Set<Integer> st) {
        Queue<Integer> q = new ArrayDeque<>();
        Iterator<Integer> it = st.iterator();
        while(it.hasNext()){
            int x = it.next();
            List<Integer> list = graph[x];
            for(int j = 0;j < list.size();j++){
                itemcnt[list.get(j)]++;
            }
        }
        it = st.iterator();
        while(it.hasNext()){
            int x = it.next();
            if(itemcnt[x] == 0){
                q.add(x);
            }
        }
        List<Integer> ans = new ArrayList<>();
        while(!q.isEmpty()){
            int cur = q.poll();
            if(st.contains(cur)){
                ans.add(cur);
                for(int i = 0;i < graph[cur].size();i++){
                    itemcnt[graph[cur].get(i)]--;
                    if(itemcnt[graph[cur].get(i)] == 0){
                        q.add(graph[cur].get(i));
                    }
                }
            }
        }
        return ans;
    }

    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        for(int i = 0;i < n;i++){
            if(group[i] == -1){
                group[i] = m++;
            }
        }
        List<Integer>[] graph1 = new List[n];
        List<Integer>[] graph2 = new List[m];
        Set<Integer>[] gp = new Set[m];
        int[] cnt = new int[m];
        for(int i = 0;i < m;i++){
            gp[i] = new HashSet<>();
            graph2[i] = new ArrayList<>();
        }
        for(int i = 0;i < n;i++){
            graph1[i] = new ArrayList<>();
            gp[group[i]].add(i);
        }
        for(int i = 0;i < n;i++){
            List<Integer> list = beforeItems.get(i);
            for(int j = 0;j < list.size();j++){
                if(group[i] == group[list.get(j)]){
                    graph1[list.get(j)].add(i);
                }else{
                    graph2[group[list.get(j)]].add(group[i]);
                    cnt[group[i]]++;
                }
            }
        }
        List<Integer>[] gpa = new List[m];
        for(int i = 0;i < m;i++){
            if(!gp[i].isEmpty()){
                gpa[i] = topoSort(graph1,gp[i]);
                if(gpa[i].size() != gp[i].size()){
                    return new int[0];
                }
            }
        }
        List<Integer> ans = new ArrayList<>();
        Queue<Integer> q = new ArrayDeque<>();
        for(int i = 0;i < m;i++){
            if(gp[i].size() > 0 && cnt[i] == 0){
                q.add(i);
            }
        }
        while(!q.isEmpty()){
            int cur = q.poll();
            ans.addAll(gpa[cur]);
            for(int i = 0;i < graph2[cur].size();i++){
                cnt[graph2[cur].get(i)]--;
                if(cnt[graph2[cur].get(i)] == 0){
                    q.add(graph2[cur].get(i));
                }
            }
        }
        if(ans.size() != n){
            return new int[0];
        }
        return ans.stream().mapToInt(Integer::intValue).toArray();
    }
}
