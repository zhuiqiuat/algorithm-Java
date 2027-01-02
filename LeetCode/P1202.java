import java.util.List;

public class P1202 {

    public class DSU {
        private final int N = 100001;
        private int[] dsu = new int[N];
        private int[][] dsusize = new int[N][26];

        public DSU(int n,String s) {
            for (int i = 0; i < n; i++) {
                dsu[i] = i;
                dsusize[i][s.charAt(i) - 'a']++;
            }
        }

        int[] st = new int[N];
        int r = 0;

        public int find(int x){
            while(x != dsu[x]){
                st[r++] = x;
                x = dsu[x];
            }
            while(r > 0){
                dsu[st[r - 1]] = x;
                r--;
            }
            return x;
        }

        public void merge(int x, int y){
            x = find(x);
            y = find(y);
            if (x == y) return;
            dsu[x] = y;
            for(int i = 0;i < 26;i++){
                dsusize[y][i] += dsusize[x][i];
            }
        }

        public boolean isSame(int x, int y){
            return find(x) == find(y);
        }
    }

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        DSU dsu = new DSU(s.length(),s);
        for(int i = 0;i < pairs.size();i++){
            dsu.merge(pairs.get(i).get(0),pairs.get(i).get(1));
        }
        String ans = "";
        for(int i = 0;i < s.length();i++){
            for(int j = 0;j < 26;j++){
                if(dsu.dsusize[dsu.find(i)][j] > 0){
                    ans += (char) ('a' + j);
                    dsu.dsusize[dsu.find(i)][j]--;
                    break;
                }
            }
        }
        return ans;
    }
}
