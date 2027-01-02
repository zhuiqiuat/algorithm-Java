import java.util.*;

public class P332 {

    Map<String, ArrayList<String>> graph = new HashMap<>();

    String[] st = new String[310];
    int r = 0;

    void dfs(String now){
        while(!graph.getOrDefault(now, new ArrayList<>()).isEmpty()){
            String to = graph.get(now).getLast();
            graph.get(now).removeLast();
            dfs(to);
        }
        st[r++] = now;
    }

    public List<String> findItinerary(List<List<String>> tickets) {
        for(List<String> ticket : tickets){
            if(!graph.containsKey(ticket.get(0))){
                graph.put(ticket.getFirst(), new ArrayList<>());
            }
            graph.get(ticket.get(0)).add(ticket.get(1));
        }
        for(String k : graph.keySet()){
            graph.get(k).sort(Collections.reverseOrder());
        }
        dfs("JFK");
        List<String> ans = new ArrayList<>();
        for(int i = 0;i < r;i++){
            ans.add(st[r - i - 1]);
        }
        return ans;
    }
}
