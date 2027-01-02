package DataStructure;

public class DSU {
    private final int N = 100001;
    private int[] dsu = new int[N];
    private int[] dsusize = new int[N];

    public DSU(int n) {
        for (int i = 1; i <= n; i++) {
            dsu[i] = i;
            dsusize[i] = 1;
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
        if (dsusize[x] > dsusize[y]) {
            dsu[y] = x;
            dsusize[x] += dsusize[y];
        } else {
            dsu[x] = y;
            dsusize[y] += dsusize[x];
        }
    }

    public boolean isSame(int x, int y){
        return find(x) == find(y);
    }
}
