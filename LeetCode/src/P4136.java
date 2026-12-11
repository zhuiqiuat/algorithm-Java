import java.util.HashMap;
import java.util.Map;

public class P4136 {

    public class DSU {
        Map<Integer,Integer> dsu = new HashMap<>();
        int[] st;
        int r = 0;

        public DSU(int n) {

        }

        public DSU(Map<Integer,Integer> mp){
            dsu = mp;
            st = new int[dsu.size()];
        }

        public int find(int x){
            while(x != dsu.get(x)){
                st[r++] = x;
                x = dsu.get(x);
            }
            while(r > 0){
                dsu.put(st[r - 1],x);
                r--;
            }
            return x;
        }

        public void merge(int x, int y){
            x = find(x);
            y = find(y);
            if (x == y) return;
            dsu.put(x,y);
        }

        public boolean isSame(int x, int y){
            return find(x) == find(y);
        }
    }

    public int minOperations(int[] nums) {
        Map<Integer,Integer> mp = new HashMap<>();
        for(int x : nums){
            mp.put(x,x);
        }
        DSU dsu = new DSU(mp);
        int l = 0;
        int r = nums.length - 1;
        int ans = 0;
        while(l <= r){
            if(!dsu.isSame(nums[l],nums[r])){
                dsu.merge(nums[l],nums[r]);
                ans++;
            }
            l++;
            r--;
        }
        return ans;
    }
}
