public class P2076 {
    public class DSU {
        private final int N = 1001;
        private int[] dsu = new int[N];
        private int[] rdsu = new int[N];

        public DSU(int n) {
            for (int i = 0; i < n; i++) {
                dsu[i] = i;
                rdsu[i] = i;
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

        public void merge(int x, int y) {
            x = find(x);
            y = find(y);
            if (x == y) return;
            for (int i = 0; i < N; i++) {
                rdsu[i] = dsu[i];
            }
            dsu[y] = x;
        }

        public boolean isSame(int x, int y){
            return find(x) == find(y);
        }

        public void rollback(){
            for (int i = 0; i < N; i++) {
                dsu[i] = rdsu[i];
            }
        }
    }

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        DSU dsu = new DSU(n);
        boolean[] res = new boolean[requests.length];
        for(int i = 0; i < requests.length; i++){
            int x = requests[i][0];
            int y = requests[i][1];
            dsu.merge(x, y);
            res[i] = true;
            for (int[] r : restrictions) {
                int a = r[0];
                int b = r[1];
                if (dsu.isSame(a, b)) {
                    dsu.rollback();
                    res[i] = false;
                    break;
                }
            }
        }
        return res;
    }
}
