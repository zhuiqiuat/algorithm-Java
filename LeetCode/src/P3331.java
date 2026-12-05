import java.util.HashSet;
import java.util.Set;
import java.util.Stack;

public class P3331 {
    void dfs(int now,int[] parent,String s,Set<Integer>[] tr,Stack<Integer>[] fa){
        char c = s.charAt(now);
        fa[c - 'a'].push(now);
        for(int to : new HashSet<>(tr[now])){
            dfs(to,parent,s,tr,fa);
        }
        if(now == 0){
            return;
        }
        fa[c - 'a'].pop();
        if(!fa[c - 'a'].isEmpty()){
            tr[parent[now]].remove(now);
            tr[fa[c - 'a'].peek()].add(now);
        }
    }

    void dfs2(int now,int[] sz,Set<Integer>[] tr){
        sz[now] = 1;
        for(int to : tr[now]){
            dfs2(to,sz,tr);
            sz[now] += sz[to];
        }
    }

    public int[] findSubtreeSizes(int[] parent, String s) {
        int n = parent.length;
        Set<Integer>[] tr = new Set[n];
        int[] sz = new int[n];
        Stack<Integer>[] fa = new Stack[26];
        for(int i = 0;i < 26;i++){
            fa[i] = new Stack<>();
        }
        for(int i = 0;i < n;i++){
            tr[i] = new HashSet<>();
        }
        for(int i = 1;i < n;i++){
            tr[parent[i]].add(i);
        }
        dfs(0,parent,s,tr,fa);
        dfs2(0,sz,tr);
        return sz;
    }
}
