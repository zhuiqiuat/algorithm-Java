package Graph;

import java.util.List;

public class LCA {
    List<Integer>[] tr;
    int[][] st;
    int[] dep;

    public LCA(List<Integer>[] tr,int n,int root){
        this.tr = tr;
        st = new int[n + 1][21];
        dep = new int[n + 1];
        dfs(root,0);
    }

    void dfs(int now, int fa){
        dep[now] = dep[fa] + 1;
        st[now][0] = fa;
        for(int i = 1;i <= 20;i++){
            st[now][i] = st[st[now][i - 1]][i - 1];
        }
        for(int to : tr[now]){
            if(to == fa){
                continue;
            }
            dfs(to,now);
        }
    }

    int lca(int x, int y){
        if(dep[x] < dep[y]){
            return lca(y,x);
        }
        for(int i = 20;i >= 0;i--){
            if(dep[st[x][i]] >= dep[y]){
                x = st[x][i];
            }
        }
        if(x == y){
            return x;
        }
        for(int i = 20;i >= 0;i--){
            if(st[x][i] != st[y][i]){
                x = st[x][i];
                y = st[y][i];
            }
        }
        return st[x][0];
    }
}
