import java.util.ArrayDeque;
import java.util.Queue;

public class P4135 {
    public int minStepsToTarget(int[][] grid, int[] target) {
        int[][] dir = {{-1,0},{0,1},{1,0},{0,-1}};
        int n = grid.length;
        int m = grid[0].length;
        Queue<int[]> q = new ArrayDeque<>();
        int step = 1;
        boolean[][] vist = new boolean[n][m];
        q.add(target);
        vist[target[0]][target[1]] = true;
        while(!q.isEmpty()){
            int sz = q.size();
            while(sz-- > 0){
                int[] now = q.poll();
                for(int i = 0;i < 4;i++){
                    if(((grid[now[0]][now[1]] >> i) & 1) == 1){
                        int nx = now[0] + dir[i][0];
                        int ny = now[1] + dir[i][1];
                        if(nx < 0 || nx >= n || ny < 0 || ny >= m){
                            return step;
                        }else{
                            if(!vist[nx][ny]){
                                vist[nx][ny] = true;
                                q.add(new int[]{nx,ny});
                            }
                        }
                    }
                }
            }
            step++;
        }
        return -1;
    }
}
