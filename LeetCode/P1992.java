import java.util.ArrayList;
import java.util.List;

public class P1992 {

    int idx = 0;

    void dfs(int[][] land,int x,int y,int n,int m){
        if(x < 0 || x >= n || y < 0 || y >= m || land[x][y] <= 0){
            return;
        }
        land[x][y] = idx;
        dfs(land,x + 1,y,n,m);
        dfs(land,x - 1,y,n,m);
        dfs(land,x,y + 1,n,m);
        dfs(land,x,y - 1,n,m);
    }

    public int[][] findFarmland(int[][] land) {
        int n = land.length;
        int m = land[0].length;
        List<int[]> ans = new ArrayList<>();
        for(int i = 0;i < n;i++){
            for(int j = 0;j < m;j++){
                if(land[i][j] == 1){
                    idx--;
                    dfs(land,i,j,n,m);
                    ans.add(new int[] {i,j,i,j});
                }else if(land[i][j] < 0){
                    int now = Math.abs(land[i][j]) - 1;
                    ans.get(now)[2] = i;
                    ans.get(now)[3] = j;
                }
            }
        }
        return ans.toArray(int[][]::new);
    }
}
